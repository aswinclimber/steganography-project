package com.example.steganography;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class View_notification extends AppCompatActivity implements JsonResponse{

    String[] tit,desc,date,value;
    ListView l1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_notification);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        l1=findViewById(R.id.not);
        JsonReq JR = new JsonReq();
        JR.json_response=(JsonResponse) View_notification.this;
        String q = "/soldier_viewnotification";
        JR.execute(q);

    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");
            Log.d("pearl", status);
            


                if (status.equalsIgnoreCase("success")) {
                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");

                    tit=new String[ja1.length()];
                    desc=new String[ja1.length()];
                    date=new String[ja1.length()];
                    value=new String[ja1.length()];


                    for(int i=0;i<ja1.length();i++){
                        tit[i]=ja1.getJSONObject(i).getString("title");
                        desc[i]=ja1.getJSONObject(i).getString("desc");
                        date[i]=ja1.getJSONObject(i).getString("date");
                        value[i]="\nTitle : "+tit[i]+ "\nDescription : "+desc[i]+"\n Date : "+date[i];
                    }
                }

//                ArrayAdapter<String> aa=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,value);
//                l1.setAdapter(aa);

            NotificationAdapter adapter = new NotificationAdapter(this, tit, desc, date);
            l1.setAdapter(adapter);




        }
        catch(Exception e){
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }
}