package com.example.mygobang.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mygobang.R;
import com.example.mygobang.model.ServiceItem;
import java.util.List;
import android.content.Intent;
import android.content.Context;
import com.example.mygobang.ui.DetailServiceActivity;
import android.view.animation.AnimationUtils;


public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {

    private List<ServiceItem> list;

    private Context context;

    public ServiceAdapter(Context context, List<ServiceItem> list) {
        this.context = context;
        this.list = list;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nama, alamat, harga;

        public ViewHolder(View view) {
            super(view);
            nama = view.findViewById(R.id.txtNama);
            alamat = view.findViewById(R.id.txtAlamat);
            harga = view.findViewById(R.id.txtHarga);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ServiceItem item = list.get(position);

        holder.nama.setText(item.nama);
        holder.alamat.setText(item.alamat);
        holder.harga.setText(item.harga);

        holder.itemView.setOnClickListener(v -> {
            v.startAnimation(
                    AnimationUtils.loadAnimation(
                            context,
                            R.anim.scale_click
                    )
            );

            Intent intent = new Intent(context, DetailServiceActivity.class);
            intent.putExtra("nama", item.getNama());
            intent.putExtra("alamat", item.getAlamat());
            intent.putExtra("harga", item.getHarga());
            context.startActivity(intent);
        });


    }


    @Override
    public int getItemCount() {
        return list.size();
    }
}
