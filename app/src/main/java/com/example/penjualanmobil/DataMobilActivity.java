package com.example.penjualanmobil;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;

public class DataMobilActivity extends AppCompatActivity {
    Button btnTambah;
    ListView listView;
    ArrayList<HashMap<String, String>> dataMobil = new ArrayList<>();
    MobilAdapter mobilAdapter;
    private static final int REQUEST_EDIT = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_mobil);

        btnTambah = findViewById(R.id.tomboltambah);
        listView = findViewById(R.id.listmobil);

        mobilAdapter = new MobilAdapter(this, dataMobil);
        listView.setAdapter(mobilAdapter);

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(DataMobilActivity.this, TambahMobilActivity.class);
            startActivity(intent);
        });

        new TampilData().execute();

        listView.setOnItemClickListener((parent, view, position, id) -> {
            showOptionDialog(position);
        });
    }

    private class TampilData extends AsyncTask<Void, Void, String> {
        @Override
        protected String doInBackground(Void... voids) {
            StringBuilder result = new StringBuilder();
            try {
                URL url = new URL("http://192.168.0.20/penjualanmobil/Tampilmobil.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) result.append(line);

                reader.close();
                conn.disconnect();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return result.toString();
        }

        @Override
        protected void onPostExecute(String result) {
            try {
                JSONArray jsonArray = new JSONArray(result);
                dataMobil.clear();

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    HashMap<String, String> map = new HashMap<>();
                    map.put("kode_mobil", obj.getString("kode_mobil"));
                    map.put("merk", obj.getString("merk"));
                    map.put("type", obj.getString("type"));
                    map.put("warna", obj.getString("warna"));
                    map.put("harga", obj.getString("harga"));
                    map.put("foto", obj.getString("foto")); // pastikan field foto ada di JSON

                    dataMobil.add(map);
                }

                mobilAdapter.notifyDataSetChanged();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void showOptionDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pilihan Aksi")
                .setItems(new CharSequence[]{"Detail", "Edit", "Hapus"}, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            showDetail(position);
                            break;
                        case 1:
                            editItem(position);
                            break;
                        case 2:
                            confirmDelete(position);
                            break;
                    }
                });
        builder.show();
    }

    private void showDetail(int position) {
        HashMap<String, String> mobil = dataMobil.get(position);

        String detail =
                "Kode   : " + mobil.get("kode_mobil") + "\n" +
                        "Merk   : " + mobil.get("merk") + "\n" +
                        "Type   : " + mobil.get("type") + "\n" +
                        "Warna  : " + mobil.get("warna") + "\n" +
                        "Harga  : " + mobil.get("harga");

        new AlertDialog.Builder(this)
                .setTitle("Detail Mobil")
                .setMessage(detail)
                .setPositiveButton("OK", null)
                .show();
    }

    private void editItem(int position) {
        HashMap<String, String> mobil = dataMobil.get(position);

        Intent intent = new Intent(DataMobilActivity.this, EditMobilActivity.class);
        intent.putExtra("kode_mobil", mobil.get("kode_mobil"));
        intent.putExtra("merk", mobil.get("merk"));
        intent.putExtra("type", mobil.get("type"));
        intent.putExtra("warna", mobil.get("warna"));
        intent.putExtra("harga", mobil.get("harga"));
        intent.putExtra("foto", mobil.get("foto"));  // ★ kirim nama file foto

        startActivityForResult(intent, REQUEST_EDIT);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_EDIT && resultCode == RESULT_OK) {
            new TampilData().execute();
        }
    }

    private void confirmDelete(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage("Apakah Anda yakin untuk menghapus data ini?")
                .setPositiveButton("Hapus", (dialog, which) -> deleteItem(position))
                .setNegativeButton("Batal", null)
                .show();
    }

    private void deleteItem(int position) {
        String id = dataMobil.get(position).get("kode_mobil");
        new HapusDataMobil(position).execute(id);
    }

    private class HapusDataMobil extends AsyncTask<String, Void, String> {
        int positionToDelete;

        HapusDataMobil(int position) {
            this.positionToDelete = position;
        }

        @Override
        protected String doInBackground(String... params) {
            String id = params[0];

            try {
                URL url = new URL("http://192.168.0.20/penjualanmobil/hapusmobil.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                BufferedWriter writer = new BufferedWriter(new java.io.OutputStreamWriter(conn.getOutputStream(), "UTF-8"));
                writer.write("kode_mobil=" + java.net.URLEncoder.encode(id, "UTF-8"));
                writer.flush();
                writer.close();

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) sb.append(line);

                reader.close();
                return sb.toString();

            } catch (Exception e) {
                e.printStackTrace();
                return "{\"status\":0, \"message\":\"Error delete\"}";
            }
        }

        @Override
        protected void onPostExecute(String result) {
            try {
                JSONObject response = new JSONObject(result);
                int status = response.getInt("status");

                if (status == 1) {
                    dataMobil.remove(positionToDelete);
                    mobilAdapter.notifyDataSetChanged();
                    Toast.makeText(DataMobilActivity.this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DataMobilActivity.this, "Gagal menghapus data", Toast.LENGTH_SHORT).show();
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}


