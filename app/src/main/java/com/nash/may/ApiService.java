package com.nash.may;

import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/auth/v3.1/user/sendVerifiyCode")
    @Headers({
            "Content-Type: application/json",
            "Cache-Control: public, max-age=3600" // Cache response for 1 hour
    })
    Call<String> sendVerifyCode(@Body String encryptedBody, @HeaderMap Map<String, String> headers);
}
