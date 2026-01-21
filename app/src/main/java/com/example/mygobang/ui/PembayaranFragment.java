package com.example.mygobang.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mygobang.R;

import com.example.mygobang.data.RiwayatData;
import com.example.mygobang.model.RiwayatItem;


public class PembayaranFragment extends Fragment {

    public PembayaranFragment() {}

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_pembayaran, container, false);

        TextView txtService = view.findViewById(R.id.txtService);
        TextView txtHarga = view.findViewById(R.id.txtHarga);
        RadioGroup rgMetode = view.findViewById(R.id.rgMetode);
        Button btnBayar = view.findViewById(R.id.btnBayar);

        Bundle args = getArguments();
        if (args != null) {
            txtService.setText(args.getString("nama"));
            txtHarga.setText(args.getString("harga"));
        }


        btnBayar.setOnClickListener(v -> {

            if (rgMetode.getCheckedRadioButtonId() == -1) {
                Toast.makeText(getContext(),
                        "Pilih metode pembayaran",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = rgMetode.getCheckedRadioButtonId();
            String metode = selectedId == R.id.rbTransfer
                    ? "Transfer Bank"
                    : "E-Wallet";

            RiwayatData.list.add(
                    new RiwayatItem(
                            txtService.getText().toString(),
                            txtHarga.getText().toString(),
                            metode
                    )
            );

            Toast.makeText(getContext(),
                    "Pembayaran berhasil",
                    Toast.LENGTH_SHORT).show();


            // LANJUT KE RIWAYAT (STEP 7C)
        });

        return view;
    }
}


