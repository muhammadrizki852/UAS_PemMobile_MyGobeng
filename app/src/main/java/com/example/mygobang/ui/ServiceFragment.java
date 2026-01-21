package com.example.mygobang.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mygobang.R;
import com.example.mygobang.adapter.ServiceAdapter;
import com.example.mygobang.model.ServiceItem;

import java.util.ArrayList;
import java.util.List;

public class ServiceFragment extends Fragment {

    private RecyclerView recyclerView;
    private List<ServiceItem> serviceList;

    public ServiceFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_service, container, false);

        // 🔹 Tombol Pesan
        Button btnPesan = view.findViewById(R.id.btnPesan);
        btnPesan.setOnClickListener(v -> {
            Toast.makeText(getContext(),
                    "Pilih service dulu",
                    Toast.LENGTH_SHORT).show();
        });


        // 🔹 RecyclerView
        recyclerView = view.findViewById(R.id.rvService);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 🔹 Data dummy service
        serviceList = new ArrayList<>();
        serviceList.add(new ServiceItem(
                "Bengkel Jaya",
                "Jl. Raya Cikarang",
                "Rp 150.000"
        ));
        serviceList.add(new ServiceItem(
                "Auto Fix",
                "Jl. Industri",
                "Rp 200.000"
        ));
        serviceList.add(new ServiceItem(
                "MotoCare",
                "Jl. Ahmad Yani",
                "Rp 175.000"
        ));

        // 🔹 Set Adapter
        ServiceAdapter adapter =
                new ServiceAdapter(requireContext(), serviceList);

        recyclerView.setAdapter(adapter);



        return view;
    }
}

