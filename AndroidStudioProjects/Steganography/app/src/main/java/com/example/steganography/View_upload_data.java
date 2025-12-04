package com.example.steganography;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class View_upload_data extends AppCompatActivity implements JsonResponse {

    ListView l1;

    String[] upid,sid,title,date,file,key,value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_upload_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        l1=findViewById(R.id.up);
        JsonReq JR = new JsonReq();
        JR.json_response=(JsonResponse) View_upload_data.this;
        String q = "/view_up_api?sid="+Login.sid;
        JR.execute(q);

        l1.setOnItemClickListener((parent, view, position, id) -> {
            // Get the selected item's upid
            String selectedUpid = upid[position];

            // Show the dialog with options
            showOptionsDialog(selectedUpid);
        });
    }

    @Override
    public void response(JSONObject jo) {
        try{
            String status = jo.getString("status");
            Log.d("pearl", status);



            if (status.equalsIgnoreCase("success")) {
                JSONArray ja1 = (JSONArray) jo.getJSONArray("data");

                upid=new String[ja1.length()];
                sid=new String[ja1.length()];
                title=new String[ja1.length()];
                date=new String[ja1.length()];

                file=new String[ja1.length()];
                key=new String[ja1.length()];
                value=new String[ja1.length()];




                for(int i=0;i<ja1.length();i++){
                    upid[i]=ja1.getJSONObject(i).getString("u_data_id");
                    sid[i]=ja1.getJSONObject(i).getString("soldier_id");
                    title[i]=ja1.getJSONObject(i).getString("title");
                    date[i]=ja1.getJSONObject(i).getString("date");

                    file[i]=ja1.getJSONObject(i).getString("file");
                    key[i]=ja1.getJSONObject(i).getString("key");



                    value[i]="\nTitle : "+title[i]+ "\nFile : "+file[i]+ "\nDate : "+date[i];
                }
            }

//            ArrayAdapter<String> aa=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,value);
//            l1.setAdapter(aa);

            CustomAdapter customAdapter = new CustomAdapter(getApplicationContext(), title, date, file);
            l1.setAdapter(customAdapter);
        }
        catch (Exception e){
            Toast.makeText(this, e.toString(), Toast.LENGTH_SHORT).show();

        }
    }
    private void showOptionsDialog(final String selectedUpid) {
        // Create the dialog with options
        String[] options = {"Share Data"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose an option")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        // When "Share Data" is clicked, go to ShareDataActivity
                        Intent intent = new Intent(View_upload_data.this, Share_datas.class);
                        intent.putExtra("upid", selectedUpid);  // Pass the selected upid
                        startActivity(intent);
                    }
                })
                .show();
    }
}