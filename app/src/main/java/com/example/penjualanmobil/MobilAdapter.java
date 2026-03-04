package com.example.penjualanmobil;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.HashMap;

public class MobilAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<HashMap<String, String>> data;

    public MobilAdapter(Context context, ArrayList<HashMap<String, String>> data) {
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_mobil, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imageMobil);
        TextView merk = convertView.findViewById(R.id.textMerk);
        TextView type = convertView.findViewById(R.id.textType);
        TextView warna = convertView.findViewById(R.id.textWarna);
        TextView harga = convertView.findViewById(R.id.textHarga);

        HashMap<String, String> item = data.get(position);
        merk.setText(item.get("merk"));
        type.setText("Tipe: " + item.get("type"));
        warna.setText("Warna: " + item.get("warna"));
        harga.setText("Harga: Rp " + item.get("harga"));

        Glide.with(context)
                .load(item.get("foto"))
                .placeholder(R.drawable.ic_launcher_background)
                .into(img);

        return convertView;
    }
}
