package com.example.on_de2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.on_de2.api.ApiService;

import retrofit2.*;

public class LoginActivity extends AppCompatActivity {

    private EditText user, pass;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        user = findViewById(R.id.etUsername);
        pass = findViewById(R.id.etPassword);
        findViewById(R.id.btnLogin).setOnClickListener(v -> login());
    }

    private void login() {
        String u = user.getText().toString();
        String p = pass.getText().toString();
        if (u.isEmpty() || p.isEmpty()) return;

        ApiService.get().login(new LoginRequest(u, p))
                .enqueue(new Callback<LoginResponse>() {
                    @Override
                    public void onResponse(Call<LoginResponse> c, Response<LoginResponse> r) {
                        LoginResponse body = r.body();
                        if (r.isSuccessful() && body != null && body.success) {
                            startActivity(new Intent(LoginActivity.this, AddDiseaseActivity.class)
                                    .putExtra("USER_ID", body.user_id));
                            finish();
                        } else toast("Thất bại");
                    }

                    @Override public void onFailure(Call<LoginResponse> c, Throwable t) { toast("Lỗi kết nối"); }
                });
    }

    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }

    public static class LoginRequest {
        public String email, password;
        public LoginRequest(String e, String p) { email = e; password = p; }
    }

    public static class LoginResponse {
        public boolean success;
        public int user_id;
    }
}