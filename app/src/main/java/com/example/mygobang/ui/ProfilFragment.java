package com.example.mygobang.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mygobang.R;
import com.example.mygobang.LoginActivity;



public class ProfilFragment extends Fragment {

    public ProfilFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_profil, container, false);

        TextView txtUsername = view.findViewById(R.id.txtUsername);
        Button btnLogout = view.findViewById(R.id.btnLogout);

        // Ambil session
        SharedPreferences sp = requireActivity()
                .getSharedPreferences("session",
                        requireActivity().MODE_PRIVATE);

        // (Optional) tampilkan nama user
        txtUsername.setText(
                sp.getString("username", "User")
        );

        // Logout
        btnLogout.setOnClickListener(v -> {

            sp.edit().clear().apply();

            Intent intent = new Intent(
                    getActivity(),
                    LoginActivity.class
            );
            startActivity(intent);

            requireActivity().finish();
        });

        return view;
    }
}
