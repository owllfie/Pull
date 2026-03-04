package com.example.penjualanmobil;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class DataKreditActivity extends AppCompatActivity {

    ListView listView;
    Button btnTambah;
    ArrayList<String> listKredit = new ArrayList<>();

    private static final String URL_TAMPIL = "http://192.168.0.20/penjualanmobil/TampilKredit.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_belikredit);

        listView = findViewById(R.id.listkredit);
        btnTambah = findViewById(R.id.tomboltambah);

        btnTambah.setOnClickListener(v -> {
            startActivity(new Intent(this, TambahKreditActivity.class));
        });

        loadData();
    }

    private void loadData() {
        StringRequest request = new StringRequest(Request.Method.GET, URL_TAMPIL,
                response -> {
                    try {
                        JSONArray arr = new JSONArray(response);
                        listKredit.clear();

                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject obj = arr.getJSONObject(i);

                            String kode = obj.getString("kode_kredit");
                            String tgl = obj.getString("tanggal_kredit");
                            String cicilan = obj.getString("bayar_kredit");

                            String ktp = obj.getString("ktp");
                            String nama = obj.getString("nama_pembeli");

                            String mobil = obj.getString("merk") + " " + obj.getString("type") +
                                    " (" + obj.getString("warna") + ")";

                            String paket = "Paket " + obj.getString("kode_paket") +
                                    " | DP: " + obj.getString("uang_muka") + "%" +
                                    " | Tenor: " + obj.getString("tenor") + " bln" +
                                    " | Bunga: " + obj.getString("bunga_cicilan") + "%";

                            String item = "Kode Kredit: " + kode +
                                    "\nPembeli: " + ktp + " - " + nama +
                                    "\nMobil: " + mobil +
                                    "\n" + paket +
                                    "\nTanggal: " + tgl +
                                    "\nCicilan/bln: Rp" + cicilan+"\n\n";

                            listKredit.add(item);
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_list_item_1,
                                listKredit
                        );
                        listView.setAdapter(adapter);

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error parsing data!", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("Volley", error.toString());
                    Toast.makeText(this, "Gagal memuat data", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}
