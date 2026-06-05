package com.example.test3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.example.test3.network.datas.common.TokenManager;
import com.example.test3.network.domains.apis.ApiService;
import com.example.test3.network.domains.models.LoginResponse;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Callback;

public class login extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private AppCompatButton btnLogin;
    private ProgressBar progressBar;
    private TextView tvError, tvForgotPassword, tvRegister;
    TokenManager tokenManager;
    private boolean useApiAuth = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tokenManager = TokenManager.getInstance(this);
        if (tokenManager.isLoggedIn()) {
            startActivity(new Intent(this, activity_news.class));
            finish();
        }

        initViews();
        setupListeners();
        configureForHackathon();
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressBar = findViewById(R.id.progressBar);
        tvError = findViewById(R.id.tvError);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvRegister = findViewById(R.id.tvRegister);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogin();
            }
        });

        // ПЕРЕХОД НА СТРАНИЦУ ВОССТАНОВЛЕНИЯ ПАРОЛЯ
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(login.this, forgot_password.class));
            }
        });

        // ПЕРЕХОД НА СТРАНИЦУ РЕГИСТРАЦИИ
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(login.this, register.class));
            }
        });
    }

    private void performLogin() {
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();

        if (!validateInputs(email, password)) {
            return;
        }

        setLoading(true);

        ApiService.login(email, password, new Callback<LoginResponse>() {
            @Override
            public void onResponse(LoginResponse response) {
                // ✅ СОХРАНЯЕМ ТОКЕН
                String jwtToken = response.getToken();
                tokenManager.saveToken(jwtToken);

                // Переходим к новостям
                Intent intent = new Intent(login.this, activity_news.class);
                startActivity(intent);
                finish();
            }






    private boolean validateInputs(String email, String password) {
        if (TextUtils.isEmpty(email)) {
            showError("Введите email");
            return false;
        }

        if (!isValidEmail(email)) {
            showError("Неверный формат email");
            return false;
        }

        if (TextUtils.isEmpty(password)) {
            showError("Введите пароль");
            return false;
        }

        if (password.length() < 6) {
            showError("Пароль должен быть не менее 6 символов");
            return false;
        }

        return true;
    }

    private boolean isValidEmail(String email) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private void performLocalValidation(String email, String password) {
        if (email.equalsIgnoreCase("test@example.com") && password.equals("password123")) {
            loginSuccess();
        } else if (email.equalsIgnoreCase("admin@example.com") && password.equals("admin123")) {
            loginSuccess();
        } else {
            loginFailed("Неверный email или пароль");
        }
    }

    private void performApiLogin(String email, String password) {
        // Сюда вставите API запрос на хакатоне
        setLoading(false);
        loginFailed("API не настроен");
    }

    private void loginSuccess() {
        Toast.makeText(this, "Вход выполнен!", Toast.LENGTH_SHORT).show();
        setLoading(false);
        // startActivity(new Intent(this, MainActivity.class));
        // finish();
    }

    private void loginFailed(String message) {
        showError(message);
    }

    private void setLoading(boolean isLoading) {
        progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
        btnLogin.setEnabled(!isLoading);
        btnLogin.setText(isLoading ? "Вход..." : "вход");
        etEmail.setEnabled(!isLoading);
        etPassword.setEnabled(!isLoading);

        if (!isLoading) {
            tvError.setVisibility(View.GONE);
        }
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(View.VISIBLE);
        setLoading(false);
    }

    private void configureForHackathon() {


        // Убрать "Забыли пароль?"
        // tvForgotPassword.setVisibility(View.GONE);

        // Убрать "Регистрация"
        // tvRegister.setVisibility(View.GONE);

        // Включить API
        // useApiAuth = true;

        // Изменить текст кнопки
        // btnLogin.setText("Авторизоваться");

        // Изменить заголовок
        // TextView tvTitle = findViewById(R.id.tvTitle);
        // tvTitle.setText("Добро пожаловать");
    }
}//