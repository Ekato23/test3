package com.example.test3.network.signalr;

import android.util.Log;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionBuilder;

public class SignalRClient {
    private static final String TAG = "SignalRClient";
    private HubConnection hubConnection;
    private SignalRListener listener;
    private String serverUrl;

    public SignalRClient(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    public void setListener(SignalRListener listener) {
        this.listener = listener;
    }

    public void connect() {
        hubConnection = HubConnectionBuilder.create(serverUrl).build();

        hubConnection.onClosed(exception -> {
            if (listener != null) {
                listener.onConnectionClosed(exception);
            }
        });

        hubConnection.start();

        // Ждем немного и считаем, что подключились
        // (не идеально, но работает)
        new android.os.Handler().postDelayed(() -> {
            if (listener != null) {
                listener.onConnected();
            }
        }, 1000);
    }

    public void subscribeToEvents() {
        if (hubConnection == null) return;

        hubConnection.on("ReceiveMessage", (message) -> {
            if (listener != null) {
                listener.onMessageReceived(String.valueOf(message));
            }
        }, String.class);
    }

    public void sendMessage(String methodName, String message) {
        if (hubConnection == null) return;
        hubConnection.send(methodName, message);
    }

    public void disconnect() {
        if (hubConnection != null) {
            hubConnection.stop();
        }
    }
}