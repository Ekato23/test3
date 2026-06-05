package com.example.test3.network.datas.common;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenManager {
    private static final String PREF_NAME = "app_prefs";
    private static final String KEY_JWT_TOKEN = "jwt_token";
    private static SharedPreferences sharedPreferences;
    private static TokenManager instance;

    private TokenManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized TokenManager getInstance(Context context) {
        if (instance == null) {
            instance = new TokenManager(context.getApplicationContext());
        }
        return instance;
    }

    // Сохранить токен
    public void saveToken(String token) {
        sharedPreferences.edit().putString(KEY_JWT_TOKEN, token).apply();
    }

    // Получить токен
    public String getToken() {
        return sharedPreferences.getString(KEY_JWT_TOKEN, null);
    }

    // Удалить токен (при выходе)
    public void clearToken() {
        sharedPreferences.edit().remove(KEY_JWT_TOKEN).apply();
    }

    // Проверить, авторизован ли пользователь
    public boolean isLoggedIn() {
        return getToken() != null;
    }//
}