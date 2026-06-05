package com.example.test3.network.domains.models;

public class LoginRequest {
    private String email;
    private String password;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Геттеры нужны для Gson (чтобы преобразовать в JSON)
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}//