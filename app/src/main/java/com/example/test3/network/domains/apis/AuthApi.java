package com.example.test3.network.domains.apis;
import com.example.test3.network.domains.models.LoginRequest;
import com.example.test3.network.domains.models.LoginResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {
    @POST("api/auth/login")  // ← URL эндпоинта
    Call<LoginResponse> login(@Body LoginRequest request);  // ← тело запроса
}//