package com.example.mygobang;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.content.Intent;




public class WelcomeActivity extends AppCompatActivity {
    Button btnMasuk = findViewById(R.id.btnMasuk);
    Button btnDaftar = findViewById(R.id.btnDaftar);

    View.OnClickListener clickAnim = v -> {
        v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.button_click));
    };

btnMasuk.setOnClickListener(v -> {
        v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.button_click));
        startActivity(new Intent(this, LoginActivity.class));
    });

btnDaftar.setOnClickListener(v -> {
        v.startAnimation(AnimationUtils.loadAnimation(this, R.anim.button_click));
        startActivity(new Intent(this, RegisterActivity.class));
    });



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
    }
}

