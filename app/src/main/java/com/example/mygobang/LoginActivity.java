package com.example.mygobang;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;
import android.view.animation.AnimationUtils;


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
            v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.button_click));

            if (etEmail.getText().toString().isEmpty()) {
                etEmail.setError("Email wajib diisi");
                return;
            }

            if (etPassword.getText().toString().isEmpty()) {
                etPassword.setError("Password wajib diisi");
                return;
            }

            Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
            finish();

            txtToRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );

    }
}
