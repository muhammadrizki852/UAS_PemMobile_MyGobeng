package com.example.mygobang.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.mygobang.R;
import com.example.mygobang.model.RiwayatItem;

import java.util.List;

public class RiwayatAdapter extends RecyclerView.Adapter<RiwayatAdapter.ViewHolder> {

    private List<RiwayatItem> list;

    public RiwayatAdapter(List<RiwayatItem> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nama, harga, metode;

        public ViewHolder(View view) {
            super(view);
            nama = view.findViewById(R.id.txtNama);
            harga = view.findViewById(R.id.txtHarga);
            metode = view.findViewById(R.id.txtMetode);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_riwayat, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        RiwayatItem item = list.get(position);
        holder.nama.setText(item.namaService);
        holder.harga.setText(item.harga);
        holder.metode.setText(item.metode);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

