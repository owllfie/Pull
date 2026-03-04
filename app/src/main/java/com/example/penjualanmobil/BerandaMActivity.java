package com.example.penjualanmobil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class BerandaMActivity extends AppCompatActivity {
    Button btnCash,btnKredit,btnCililan, btnLogout;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_berandam);

        btnCash=findViewById(R.id.tombolbayarcash);
        btnKredit=findViewById(R.id.tombolbelikredit);
        btnCililan=findViewById(R.id.tombolbayarcicil);



        btnCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaMActivity.this, LaporanCashActivity.class);
                startActivity(intent);
            }
        });
        btnKredit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaMActivity.this, LaporanKreditActivity.class);
                startActivity(intent);
            }
        });
        btnCililan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaMActivity.this, LaproranBayarActivity.class);
                startActivity(intent);
            }
        });
        btnLogout=findViewById(R.id.tombollogout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(BerandaMActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
