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

public class EditMobilActivity extends AppCompatActivity {

    private EditText etKode, etMerk, etType, etWarna, etHarga;
    private ImageView ivFoto;
    private String encodedImage = "";
    private String fotoLama = "";
    private static final int PICK = 2001;

    private final String URL_EDIT = "http://192.168.0.20/penjualanmobil/editmobil.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_mobil);

        etKode = findViewById(R.id.etKode);
        etMerk = findViewById(R.id.etMerk);
        etType = findViewById(R.id.etType);
        etWarna = findViewById(R.id.etWarna);
        etHarga = findViewById(R.id.etHarga);
        ivFoto = findViewById(R.id.ivFoto);

        Intent i = getIntent();
        etKode.setText(i.getStringExtra("kode_mobil"));
        etMerk.setText(i.getStringExtra("merk"));
        etType.setText(i.getStringExtra("type"));
        etWarna.setText(i.getStringExtra("warna"));
        etHarga.setText(i.getStringExtra("harga"));

        fotoLama = i.getStringExtra("foto");
        if (fotoLama == null) fotoLama = "";

        Button pilih = findViewById(R.id.btnPilihFoto);
        pilih.setOnClickListener(v -> {
            Intent img = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(img, PICK);
        });

        Button update = findViewById(R.id.btnUpdate);
        update.setOnClickListener(v -> updateMobil());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == PICK && resultCode == Activity.RESULT_OK) {
            Uri uri = data.getData();
            try {
                Bitmap bmp = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                ivFoto.setImageBitmap(bmp);
                encodedImage = encode(bmp);
            } catch (IOException e) { e.printStackTrace(); }
        }
    }

    private String encode(Bitmap bmp) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.JPEG, 80, baos);
        return Base64.encodeToString(baos.toByteArray(), Base64.DEFAULT);
    }

    private void updateMobil() {

        StringRequest req = new StringRequest(Request.Method.POST, URL_EDIT,
                res -> {
                    try {
                        JSONObject jo = new JSONObject(res);
                        Toast.makeText(this, jo.getString("message"), Toast.LENGTH_SHORT).show();
                        if (jo.getInt("success") == 1) finish();
                    } catch (Exception e) { e.printStackTrace(); }
                },
                err -> Toast.makeText(this, "Error jaringan", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {

                Map<String,String> p = new HashMap<>();
                p.put("kode_mobil", etKode.getText().toString());
                p.put("merk", etMerk.getText().toString());
                p.put("type", etType.getText().toString());
                p.put("warna", etWarna.getText().toString());
                p.put("harga", etHarga.getText().toString());

                // Foto lama → kirim agar PHP hapus lama jika upload foto baru
                p.put("foto_lama", fotoLama);

                if (!encodedImage.isEmpty())
                    p.put("foto", encodedImage);

                return p;
            }
        };

        Volley.newRequestQueue(this).add(req);
    }
}




