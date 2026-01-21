package com.example.mygobang;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.List;
import java.util.Locale;

public class SplashActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_CODE = 100;

    ImageView btnLocation, imgKabupaten;
    TextView txtGreeting;
    FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        btnLocation = findViewById(R.id.btnLocation);
        txtGreeting = findViewById(R.id.txtGreeting);
        imgKabupaten = findViewById(R.id.imgKabupaten);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        Animation fadeScale = AnimationUtils.loadAnimation(this, R.anim.fade_scale);
        btnLocation.startAnimation(fadeScale);
        txtGreeting.startAnimation(fadeScale);
        imgKabupaten.startAnimation(fadeScale);

        btnLocation.setOnClickListener(v -> checkLocationPermission());
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_CODE);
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
        String greeting = "Halo 👋";

        try {
            List<Address> addresses = geocoder.getFromLocation(
                    location.getLatitude(),
                    location.getLongitude(),
                    1
            );

            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                kabupaten = address.getSubAdminArea();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        txtGreeting.setText(greeting + "\n" + kabupaten);

        SharedPreferences sp =
                getSharedPreferences("session", MODE_PRIVATE);

        boolean isLogin = sp.getBoolean("isLogin", false);

        new Handler().postDelayed(() -> {
            if (isLogin) {
                startActivity(
                        new Intent(this, DashboardActivity.class));
            } else {
                startActivity(
                        new Intent(this, WelcomeActivity.class));
            }
            finish();
        }, 3000);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {

        if (requestCode == LOCATION_PERMISSION_CODE &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getLocation();
        } else {
            Toast.makeText(this, "Izin lokasi ditolak", Toast.LENGTH_SHORT).show();
        }
    }
}


