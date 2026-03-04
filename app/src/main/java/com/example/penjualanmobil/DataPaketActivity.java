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

public class DataPaketActivity extends AppCompatActivity {
    Button btnTambah;
    ListView listView;
    ArrayList<String> itemList;
    ArrayList<String> idList;
    ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_paket_kredit);
        btnTambah=findViewById(R.id.tomboltambah);
        listView=findViewById(R.id.listpaket);
        itemList=new ArrayList<>();
        idList=new ArrayList<>();
        adapter=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listView.setAdapter(adapter);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(DataPaketActivity.this, TambahPaketActivity.class);
                startActivity(intent);
            }
        });

        new DataPaketActivity.TampilData().execute();

    }

    private class TampilData extends AsyncTask<Void, Void, String> {
        @Override
        protected String doInBackground(Void... voids){
            StringBuilder result= new StringBuilder();
            try{
                URL url = new URL("http://192.168.0.20/penjualanmobil/Tampilpaket.php");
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
                    String id= obj.getString("kode_paket");
                    String uangmuka= obj.getString("uang_muka");
                    String tenor=obj.getString("tenor");
                    String bunga=obj.getString("bunga_cicilan");

                    idList.add(id);
                    itemList.add("Kode Paket\t\t"+id+
                            "\nUang Muka\t\t"+uangmuka+"%"+
                            "\nTenor\t\t"+tenor+
                            "\nBunga\t\t"+bunga+"%"+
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
