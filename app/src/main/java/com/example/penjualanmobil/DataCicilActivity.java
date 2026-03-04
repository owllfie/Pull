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

public class DataCicilActivity extends AppCompatActivity {

    Button btnTambah;
    ListView listBayar;
    ArrayList<String> listData = new ArrayList<>();

    private static final String URL_TAMPIL = "http://192.168.0.20/penjualanmobil/Tampilcicilan.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_pembayarancicilan);

        btnTambah = findViewById(R.id.tomboltambah);
        listBayar = findViewById(R.id.listbayarcicilan);

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(DataCicilActivity.this, TambahCicilanActivity.class);
            startActivity(intent);
        });

        loadData();
    }

    private void loadData() {
        StringRequest request = new StringRequest(Request.Method.GET, URL_TAMPIL, response -> {
            try {
                JSONArray arr = new JSONArray(response);
                listData.clear();

                for (int i = 0; i < arr.length(); i++) {
                    JSONObject obj = arr.getJSONObject(i);
                    String kodeKredit = obj.getString("kode_kredit");
                    String namaPembeli = obj.getString("nama_pembeli");
                    String tanggal = obj.getString("tanggal_cicilan");
                    String cicilKe = obj.getString("cicilanke");
                    String jumlah = obj.getString("jumlah_cicilan");
                    String sisa = obj.getString("sisa_cicilan");

                    String item = "Kode Kredit : " + kodeKredit +
                            "\nNama Pembeli : " + namaPembeli +
                            "\nTanggal Bayar : " + tanggal +
                            "\nCicilan ke-" + cicilKe +
                            "\nJumlah Bayar : Rp " + jumlah +
                            "\nSisa Cicilan : Rp " + sisa;

                    listData.add(item);
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1, listData);
                listBayar.setAdapter(adapter);

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Gagal memproses data!", Toast.LENGTH_SHORT).show();
            }
        }, error -> {
            Log.e("Volley", error.toString());
            Toast.makeText(this, "Gagal memuat data!", Toast.LENGTH_SHORT).show();
        });

        Volley.newRequestQueue(this).add(request);
    }
}
