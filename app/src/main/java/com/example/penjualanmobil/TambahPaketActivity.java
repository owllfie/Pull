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

public class TambahPaketActivity extends AppCompatActivity {
    EditText etKode, etDepe, etTenor, etBunga;
    Button btnSimpan;

    private static final String URL = "http://192.168.0.20/penjualanmobil/Tambahpaket.php";
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_data_paket);
        etKode = findViewById(R.id.editkodepaket);
        etDepe = findViewById(R.id.editdp);
        etTenor = findViewById(R.id.edittenor);
        etBunga = findViewById(R.id.editbunga);

        btnSimpan = findViewById(R.id.tombolsimpan);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String kode = etKode.getText().toString().trim();
                String depe = etDepe.getText().toString().trim();
                String tenor = etTenor.getText().toString().trim();
                String bunga = etBunga.getText().toString().trim();



                if (kode.isEmpty() || depe.isEmpty() || tenor.isEmpty() || bunga.isEmpty() ) {
                    Toast.makeText(TambahPaketActivity.this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
                } else {
                    simpanData(kode,depe,tenor,bunga);
                }
            }
        });
    }
    private void simpanData(final String kode, final String depe,final String tenor, final String bunga) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL,
                new Response.Listener<String >(){
                    @Override
                    public void onResponse(String response){
                        Log.d("Response",response);
                        Toast.makeText(TambahPaketActivity.this,response, Toast.LENGTH_LONG).show();
                        if(response.contains("Data berhasil disimpan")){
                            startActivity(new Intent(TambahPaketActivity.this,DataPaketActivity.class));
                            finish();
                        }
                    }

                },
                new Response.ErrorListener(){
                    @Override
                    public void onErrorResponse(VolleyError error){
                        Toast.makeText(TambahPaketActivity.this,"Gagal Menyimpan Data!",Toast.LENGTH_SHORT).show();
                        Log.e("Volley Error",error.toString());
                    }
                })
        {
            @Override
            protected Map<String,String> getParams(){
                Map<String,String> params=new HashMap<>();
                params.put("kode_paket", kode);
                params.put("uang_muka", depe);
                params.put("tenor", tenor);
                params.put("bunga_cicilan", bunga);

                return params;
            }
        };
        RequestQueue requestQueue= Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

}
