package com.example.test3.network.domains.models;

public class LoginResponse {
    private String token;
    private String message;
    private int userId;
    private String email;

    // Конструкторы
    public LoginResponse() {}

    public LoginResponse(String token, String message, int userId, String email) {
        this.token = token;
        this.message = message;
        this.userId = userId;
        this.email = email;
    }

    // Геттеры (обязательно для Gson)
    public String getToken() {
        return token;
    }

    public String getMessage() {
        return message;
    }

    public int getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    // Сеттеры (если нужны)
    public void setToken(String token) {
        this.token = token;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}//