package com.example.penjualanmobil;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class BerandaSActivity extends AppCompatActivity {
    Button btnMobil,btnPembeli,btnPaket,btnCash,btnKredit,btnCililan,btnLogout;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_berandas);

        btnMobil=findViewById(R.id.tombolmobil);
        btnPembeli=findViewById(R.id.tombolpembeli);
        btnPaket=findViewById(R.id.tombolpaket);
        btnCash=findViewById(R.id.tombolbeli);
        btnKredit=findViewById(R.id.tombolkredit);
        btnCililan=findViewById(R.id.tombolcicil);

        btnMobil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataMobilActivity.class);
                startActivity(intent);
            }
        });
        btnPembeli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataPembeliActivity.class);
                startActivity(intent);
            }
        });
        btnPaket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataPaketActivity.class);
                startActivity(intent);
            }
        });
        btnCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataCashActivity.class);
                startActivity(intent);
            }
        });
        btnKredit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataKreditActivity.class);
                startActivity(intent);
            }
        });
        btnCililan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, DataCicilActivity.class);
                startActivity(intent);
            }
        });
        btnLogout=findViewById(R.id.tombollogout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaSActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
