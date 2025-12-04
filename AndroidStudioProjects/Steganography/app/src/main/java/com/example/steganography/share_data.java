package com.example.steganography;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class share_data extends AppCompatActivity implements JsonResponse {
    EditText t1, t2;
    Button b1;
    String title, file;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_share_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        t1 = findViewById(R.id.title);
        t2 = findViewById(R.id.file);
        b1 = findViewById(R.id.sub);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                title = t1.getText().toString();
                file = t2.getText().toString();


                if (title.equalsIgnoreCase("")){
                    t1.setError("Enter the title");
                } else if (file.equalsIgnoreCase("")) {
                    t2.setError("Enter the files");

                }else {

                    JsonReq JR = new JsonReq();
                    JR.json_response = (JsonResponse) share_data.this;
                    String q = "/soldier_upload_data?id=" + Login.loginid + "&title=" + title + "&file=" + file;
                    JR.execute(q);

                }

            }
        });


    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");
            Log.d("pearl", status);


            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(getApplicationContext(), "Complaint Successfully Submitted", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),share_data.class));
            } else {
                Toast.makeText(getApplicationContext(), "Complaint Failed To Submitted", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }
    }
}