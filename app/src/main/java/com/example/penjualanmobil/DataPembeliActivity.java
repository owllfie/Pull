package com.example.penjualanmobil;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class DataPembeliActivity extends AppCompatActivity {
    Button btnTambah;
    ListView listView;
    ArrayList<String> itemList;
    ArrayList<String> idList;
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_pembeli);
        btnTambah=findViewById(R.id.tomboltambah);
        listView=findViewById(R.id.listpembeli);
        itemList=new ArrayList<>();
        idList=new ArrayList<>();
        adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(DataPembeliActivity.this, TambahPembeliActivity.class);
                startActivity(intent);
            }
        });

        new DataPembeliActivity.TampilData().execute();

    }

    private class TampilData extends AsyncTask<Void, Void, String> {
        @Override
        protected String doInBackground(Void... voids){
            StringBuilder result= new StringBuilder();
            try{
                URL url = new URL("http://192.168.0.20/penjualanmobil/Tampilpembeli.php");
                HttpURLConnection conn=(HttpURLConnection)  url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String line;
                while((line=reader.readLine())!=null){
                    result.append(line);
                }
                reader.close();
                conn.disconnect();
            }
            catch(Exception e){
                e.printStackTrace();
            }
            return result.toString();
        }
        @Override
        protected  void onPostExecute(String result){
            try{
                JSONArray jsonArray = new JSONArray(result);
                itemList.clear();
                idList.clear();

                for(int i=0;i<jsonArray.length();i++){
                    JSONObject obj= jsonArray.getJSONObject(i);
                    String id= obj.getString("ktp");
                    String nama= obj.getString("nama_pembeli");
                    String alamat=obj.getString("alamat_pembeli");
                    String telp=obj.getString("telp_pembeli");

                    idList.add(id);
                    itemList.add("NO KTP\t"+id+
                            "\nNama\t"+nama+
                            "\nAlamat\t"+alamat+
                            "\nNo HP\t"+telp+
                            "\n\n");
                }
                adapter.notifyDataSetChanged();
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
    }


}
