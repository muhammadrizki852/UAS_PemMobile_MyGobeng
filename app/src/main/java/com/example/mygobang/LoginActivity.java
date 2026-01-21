package com.example.mygobang;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView txtToRegister = findViewById(R.id.txtToRegister);

        btnLogin.setOnClickListener(v -> {

            // Animasi klik
            v.startAnimation(
                    AnimationUtils.loadAnimation(
                            this,
                            R.anim.button_click
                    )
            );

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validasi
            if (email.isEmpty()) {
                etEmail.setError("Email wajib diisi");
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Password wajib diisi");
                return;
            }

            // Simpan session SEBELUM pindah halaman
            SharedPreferences sp =
                    getSharedPreferences("session", MODE_PRIVATE);

            sp.edit()
                    .putBoolean("isLogin", true)
                    .putString("username", email) // dipakai di Profil
                    .apply();

            Toast.makeText(this,
                    "Login berhasil",
                    Toast.LENGTH_SHORT).show();

            startActivity(
                    new Intent(this, DashboardActivity.class)
            );
            finish();
        });

        txtToRegister.setOnClickListener(v ->
                startActivity(
                        new Intent(this, RegisterActivity.class)
                )
        );
    }
}


