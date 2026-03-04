package com.example.penjualanmobil;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class TambahPembeliActivity extends AppCompatActivity {
    EditText etKtp, etNama, etAlamat, etTelp;
    Button btnSimpan;

    private static final String URL = "http://192.168.0.20/penjualanmobil/Tambahpembeli.php";
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_data_pembeli);
        etKtp = findViewById(R.id.editktp);
        etNama = findViewById(R.id.editnama);
        etAlamat = findViewById(R.id.editalamat);
        etTelp = findViewById(R.id.editnohp);

        btnSimpan = findViewById(R.id.tombolsimpan);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ktp = etKtp.getText().toString().trim();
                String nama = etNama.getText().toString().trim();
                String alamat = etAlamat.getText().toString().trim();
                String telpon = etTelp.getText().toString().trim();



                if (ktp.isEmpty() || nama.isEmpty() || alamat.isEmpty() || telpon.isEmpty() ) {
                    Toast.makeText(TambahPembeliActivity.this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
                } else {
                    simpanData(ktp,nama,alamat,telpon);
                }
            }
        });
    }
    private void simpanData(final String ktp, final String nama,final String alamat, final String telpon) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL,
                new Response.Listener<String >(){
                    @Override
                    public void onResponse(String response){
                        Log.d("Response",response);
                        Toast.makeText(TambahPembeliActivity.this,response, Toast.LENGTH_LONG).show();
                        if(response.contains("Data berhasil disimpan")){
                            startActivity(new Intent(TambahPembeliActivity.this,DataPembeliActivity.class));
                            finish();
                        }
                    }

                },
                new Response.ErrorListener(){
                    @Override
                    public void onErrorResponse(VolleyError error){
                        Toast.makeText(TambahPembeliActivity.this,"Gagal Menyimpan Data!",Toast.LENGTH_SHORT).show();
                        Log.e("Volley Error",error.toString());
                    }
                })
        {
            @Override
            protected Map<String,String> getParams(){
                Map<String,String> params=new HashMap<>();
                params.put("ktp", ktp);
                params.put("nama_pembeli", nama);
                params.put("alamat_pembeli", alamat);
                params.put("telp_pembeli", telpon);

                return params;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

}
