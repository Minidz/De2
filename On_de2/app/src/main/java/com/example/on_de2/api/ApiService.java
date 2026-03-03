package com.example.on_de2.api;

import com.example.on_de2.LoginActivity;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ApiService {
    String BASE_URL = "http://10.0.2.2/ON/De2/api/";

    @POST("login.php")
    Call<LoginActivity.LoginResponse> login(@Body LoginActivity.LoginRequest loginRequest);

    @Multipart
    @POST("upload_disease.php")
    Call<ResponseBody> uploadDisease(
            @Part MultipartBody.Part image,
            @Part("description") RequestBody description,
            @Part("id_disease") RequestBody idDisease
    );

    static ApiService get() {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService.class);
    }
}
