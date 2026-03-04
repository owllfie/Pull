package com.example.penjualanmobil;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TambahMobilActivity extends AppCompatActivity {

    private static final int PICK_IMAGE = 1001;
    private EditText etKode, etMerk, etType, etWarna, etHarga;
    private ImageView ivFoto;
    private String encodedImage = "";
    private final String URL_TAMBAH = "http://192.168.0.20/penjualanmobil/Tambahmobil.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_mobil);

        etKode = findViewById(R.id.etKode);
        etMerk = findViewById(R.id.etMerk);
        etType = findViewById(R.id.etType);
        etWarna = findViewById(R.id.etWarna);
        etHarga = findViewById(R.id.etHarga);
        ivFoto = findViewById(R.id.ivFoto);
        Button btnPilih = findViewById(R.id.btnPilihFoto);
        Button btnSimpan = findViewById(R.id.btnSimpan);

        btnPilih.setOnClickListener(v -> {
            Intent pick = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(pick, PICK_IMAGE);
        });

        btnSimpan.setOnClickListener(v -> simpan());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK) {
            Uri uri = data.getData();
            try {
                Bitmap bmp = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                ivFoto.setImageBitmap(bmp);
                encodedImage = encode(bmp);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String encode(Bitmap bmp) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.JPEG, 80, baos);
        return Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);
    }

    private void simpan() {

        StringRequest req = new StringRequest(Request.Method.POST, URL_TAMBAH,
                res -> {
                    try {
                        JSONObject jo = new JSONObject(res);
                        Toast.makeText(this, jo.getString("message"), Toast.LENGTH_SHORT).show();
                        if (jo.getInt("success") == 1) finish();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                err -> Toast.makeText(this, "Error jaringan", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> p = new HashMap<>();
                p.put("kode_mobil", etKode.getText().toString());
                p.put("merk", etMerk.getText().toString());
                p.put("type", etType.getText().toString());
                p.put("warna", etWarna.getText().toString());
                p.put("harga", etHarga.getText().toString());
                if (!encodedImage.isEmpty()) p.put("foto", encodedImage);
                return p;
            }
        };

        Volley.newRequestQueue(this).add(req);
    }
}



