
package com.example.test3.network.domains.apis;
import android.content.Context;

import com.example.test3.network.datas.common.TokenManager;
import com.example.test3.network.domains.models.LoginRequest;
import com.example.test3.network.domains.models.LoginResponse;

import okhttp3.OkHttpClient;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;


public class ApiService {
    private static final String BASE_URL = "https://10.0.2.2:7088/";
    private static Retrofit retrofit;
    private static AuthApi authApi;

    public static void init(Context context) {
        // Добавляем логирование для отладки
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(new Interceptor() {
                    @Override
                    public Response intercept(Chain chain) throws IOException {
                        Request original = chain.request();
                        Request.Builder requestBuilder = original.newBuilder();

                        String token = TokenManager.getInstance(context).getToken();
                        if (token != null) {
                            requestBuilder.header("Authorization", "Bearer " + token);
                        }

                        return chain.proceed(requestBuilder.build());
                    }
                })
                .addInterceptor(logging)  // Добавляем логирование
                .build();

        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        authApi = retrofit.create(AuthApi.class);
    }

    public static void login(String email, String password, final LoginCallback callback) {
        LoginRequest request = new LoginRequest(email, password);

        // Здесь происходит ВСЯ МАГИЯ:
        // 1. Retrofit преобразует LoginRequest в JSON
        // 2. Отправляет POST запрос на https://10.0.2.2:7088/api/auth/login
        // 3. Получает JSON ответ
        // 4. Преобразует JSON в LoginResponse
        authApi.login(request).enqueue(new retrofit2.Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, retrofit2.Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Успешно - response.body() содержит token
                    callback.onSuccess(response.body());
                } else {
                    callback.onError(new Exception("Login failed: " + response.code()));
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                callback.onError(t);
            }
        });
    }

    public interface LoginCallback {
        void onSuccess(LoginResponse response);
        void onError(Throwable error);
        //
    }
}