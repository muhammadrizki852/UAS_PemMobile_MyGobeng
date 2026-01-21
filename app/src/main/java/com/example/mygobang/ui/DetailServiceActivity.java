package com.example.mygobang.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mygobang.DashboardActivity;
import com.example.mygobang.R;

public class DetailServiceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_service);

        TextView txtNama = findViewById(R.id.txtNama);
        TextView txtAlamat = findViewById(R.id.txtAlamat);
        TextView txtHarga = findViewById(R.id.txtHarga);
        Button btnPesan = findViewById(R.id.btnPesan);

        // Terima data
        txtNama.setText(getIntent().getStringExtra("nama"));
        txtAlamat.setText(getIntent().getStringExtra("alamat"));
        txtHarga.setText(getIntent().getStringExtra("harga"));

        btnPesan.setOnClickListener(v -> {
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra("open_pembayaran", true);
            intent.putExtra("nama", txtNama.getText().toString());
            intent.putExtra("harga", txtHarga.getText().toString());
            startActivity(intent);
            finish();
        });

    }
}