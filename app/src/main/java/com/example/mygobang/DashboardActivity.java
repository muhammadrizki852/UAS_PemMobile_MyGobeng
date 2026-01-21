package com.example.mygobang;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.example.mygobang.ui.ServiceFragment;
import com.example.mygobang.ui.PembayaranFragment;
import com.example.mygobang.ui.RiwayatFragment;
import com.example.mygobang.ui.ProfilFragment;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        BottomNavigationView bottomNavigation =
                findViewById(R.id.bottomNavigation);

        // HALAMAN DEFAULT
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new ServiceFragment())
                .commit();
        if (getIntent().getBooleanExtra("open_pembayaran", false)) {

            Bundle bundle = new Bundle();
            bundle.putString("nama",
                    getIntent().getStringExtra("nama"));
            bundle.putString("harga",
                    getIntent().getStringExtra("harga"));

            PembayaranFragment fragment = new PembayaranFragment();
            fragment.setArguments(bundle);

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }



        bottomNavigation.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_service) {
                fragment = new ServiceFragment();
            } else if (item.getItemId() == R.id.nav_pembayaran) {
                fragment = new PembayaranFragment();
            } else if (item.getItemId() == R.id.nav_riwayat) {
                fragment = new RiwayatFragment();
            } else if (item.getItemId() == R.id.nav_profil) {
                fragment = new ProfilFragment();
            }

            if (fragment != null) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .commit();
            }

            return true;
        });
    }
}


