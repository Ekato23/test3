package com.example.test3;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.test3.network.signalr.SignalRClient;
import com.example.test3.network.signalr.SignalRListener;
import com.example.test3.network.datas.common.Settings;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private SignalRClient signalRClient;
    private TextView statusTextView;
    private EditText messageEditText;
    private Button sendButton;
    private RecyclerView messagesRecyclerView;
    private MessageAdapter messageAdapter;
    private List<String> messageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация UI
        initViews();

        // Настройка RecyclerView для сообщений
        setupRecyclerView();

        // Инициализация SignalR клиента
        setupSignalRClient();
    }

    private void initViews() {
        statusTextView = findViewById(R.id.statusTextView);
        messageEditText = findViewById(R.id.messageEditText);
        sendButton = findViewById(R.id.sendButton);
        messagesRecyclerView = findViewById(R.id.messagesRecyclerView);
    }

    private void setupRecyclerView() {
        messageAdapter = new MessageAdapter(messageList);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messagesRecyclerView.setAdapter(messageAdapter);
    }

    private void setupSignalRClient() {
        signalRClient = new SignalRClient(Settings.SIGNALR_HUB_URL);
        signalRClient.setListener(new SignalRListener() {
            @Override
            public void onConnected() {
                runOnUiThread(() -> {
                    statusTextView.setText("Статус: Подключено ✅");
                    Toast.makeText(MainActivity.this, "Подключено к серверу!", Toast.LENGTH_SHORT).show();
                    addMessage("Система", "Вы подключены к чату");
                });
                signalRClient.subscribeToEvents();
            }

            @Override
            public void onMessageReceived(String message) {
                runOnUiThread(() -> {
                    addMessage("Сервер", message);
                });
            }

            @Override
            public void onConnectionError(String error) {
                runOnUiThread(() -> {
                    statusTextView.setText("Статус: Ошибка");
                    addMessage("Ошибка", error);
                });
            }

            @Override
            public void onConnectionClosed(Exception exception) {
                runOnUiThread(() -> {
                    statusTextView.setText("Статус: Отключено ");
                    addMessage("Система", "Соединение закрыто");
                });
            }

            @Override
            public void onReconnecting() {
                runOnUiThread(() -> {
                    statusTextView.setText("Статус: Переподключение... ");
                });
            }

            @Override
            public void onSendError(String error) {
                runOnUiThread(() -> {
                    Toast.makeText(MainActivity.this, "Ошибка: " + error, Toast.LENGTH_SHORT).show();
                });
            }
        });

        // Настройка кнопки отправки
        sendButton.setOnClickListener(v -> sendMessage());

        // Подключение к серверу
        signalRClient.connect();
    }

    private void sendMessage() {
        String message = messageEditText.getText().toString().trim();
        if (!TextUtils.isEmpty(message)) {
            signalRClient.sendMessage("SendMessage", message);
            addMessage("Я", message);
            messageEditText.setText("");
        }
    }

    private void addMessage(String sender, String message) {
        messageList.add(sender + ": " + message);
        messageAdapter.notifyItemInserted(messageList.size() - 1);
        messagesRecyclerView.scrollToPosition(messageList.size() - 1);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (signalRClient != null) {
            signalRClient.disconnect();
        }
    }
}