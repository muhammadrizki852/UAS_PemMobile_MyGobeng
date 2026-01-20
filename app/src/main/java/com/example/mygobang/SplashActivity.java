package com.example.mygobang;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.location.Location;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import java.util.Locale;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.content.SharedPreferences;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class SplashActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_CODE = 100;
    ImageView btnLocation;
    FusedLocationProviderClient fusedLocationClient;
    TextView txtGreeting;
    ImageView imgKabupaten;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        SharedPreferences prefs =
                getSharedPreferences("MyGobangPrefs", MODE_PRIVATE);

        boolean isFirstRun = prefs.getBoolean("isFirstRun", true);

        if (!isFirstRun) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Animation fadeScale = AnimationUtils.loadAnimation(this, R.anim.fade_scale);

        btnLocation.startAnimation(fadeScale);
        txtGreeting.startAnimation(fadeScale);
        imgKabupaten.startAnimation(fadeScale);

        // 🔴 INI YANG SEBELUMNYA BELUM ADA
        btnLocation = findViewById(R.id.btnLocation);
        txtGreeting = findViewById(R.id.txtGreeting);
        imgKabupaten = findViewById(R.id.imgKabupaten);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        btnLocation.setOnClickListener(v -> {
            Toast.makeText(this, "Icon lokasi diklik", Toast.LENGTH_SHORT).show();
            checkLocationPermission();
        });
    }

    // ================= PERMISSION =================
    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_CODE
            );
        } else {
            getLocation();
        }
    }

    private void getLocation() {
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        showWelcomeUI(location);
                    } else {
                        Toast.makeText(this, "Lokasi tidak tersedia", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void showWelcomeUI(Location location) {
        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
        String kabupaten = "Indonesia";
        String greeting = "Halo";

        SharedPreferences.Editor editor =
                getSharedPreferences("MyGobangPrefs", MODE_PRIVATE).edit();
        editor.putBoolean("isFirstRun", false);
        editor.apply();


        try {
            List<Address> addresses =
                    geocoder.getFromLocation(
                            location.getLatitude(),
                            location.getLongitude(),
                            1
                    );

            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                kabupaten = address.getSubAdminArea(); // Kabupaten / Kota

                if (kabupaten != null) {

                    // === BAHASA DAERAH ===
                    if (kabupaten.contains("Indramayu")) {
                        greeting = "Halo Rek 👋";
                        imgKabupaten.setImageResource(R.drawable.logo_indramayu);

                    } else if (kabupaten.contains("Bandung")) {
                        greeting = "Wilujeng Sumping 🙏";
                        imgKabupaten.setImageResource(R.drawable.logo_bandung);

                    } else if (kabupaten.contains("Yogyakarta")) {
                        greeting = "Sugeng Rawuh 🙏";
                        imgKabupaten.setImageResource(R.drawable.logo_jogja);

                    } else {
                        greeting = "Halo 👋";
                        imgKabupaten.setImageResource(R.drawable.logo_indonesia);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        txtGreeting.setText(greeting + "\n" + kabupaten);
        txtGreeting.setVisibility(View.VISIBLE);
        imgKabupaten.setVisibility(View.VISIBLE);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, WelcomeActivity.class);
            startActivity(intent);
            finish();
        }, 6000);

    }



    // ================= HASIL PERMISSION =================
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                // IZIN DIBERIKAN → AMBIL GPS
                getLocation();

            } else {
                Toast.makeText(this, "Izin lokasi ditolak", Toast.LENGTH_SHORT).show();
            }
        }
    }
}

