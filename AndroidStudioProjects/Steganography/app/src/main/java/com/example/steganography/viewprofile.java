package com.example.steganography;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class viewprofile extends AppCompatActivity implements JsonResponse{


    TextView t1,t2,t3;


    String designationname,soldiername,departmentname;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viewprofile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        t1=findViewById(R.id.soldiername);
        t2=findViewById(R.id.designation);
        t3=findViewById(R.id.department);

        JsonReq JR = new JsonReq();
        JR.json_response=(JsonResponse) viewprofile.this;
        String q = "/soldier_viewprofile?id="+Login.loginid;
        JR.execute(q);

    }

    @Override
    public void response(JSONObject jo) {

        try {
            String status = jo.getString("status");
            Log.d("pearl", status);



            if (status.equalsIgnoreCase("success")) {
                JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                soldiername = ja1.getJSONObject(0).getString("soldier_name");
                designationname = ja1.getJSONObject(0).getString("designation_name");
                departmentname = ja1.getJSONObject(0).getString("department_name");


                t1.setText(soldiername);
                t2.setText(designationname);
                t3.setText(departmentname);



            }
        }
        catch(Exception e){
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }
}