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

public class View_key_request_status extends AppCompatActivity implements JsonResponse {

    ListView l1;

    String[] k,kid,sdid,st,value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_key_request_status);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


            String sdi = getIntent().getStringExtra("sdi");

            l1=findViewById(R.id.key);


            JsonReq JR = new JsonReq();
            JR.json_response=(JsonResponse) View_key_request_status.this;
            String q = "/key_requests?sdi="+sdi;
            JR.execute(q);

            l1.setOnItemClickListener((parent, view, position, id) -> {
                // Get the selected item's upid
                String sddi = sdid[position];

                // Show the dialog with options
                showOptionsDialog(sddi);
            });
    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");
            String method = jo.getString("method");

            Log.d("pearl", "Status: " + status + ", Method: " + method);

            if (method.equalsIgnoreCase("view")) {
                if (status.equalsIgnoreCase("success")) {
                    JSONArray ja1 = jo.getJSONArray("data");

                    kid = new String[ja1.length()];
                    sdid = new String[ja1.length()];
                    k = new String[ja1.length()];
                    st = new String[ja1.length()];
                    value = new String[ja1.length()];

                    for (int i = 0; i < ja1.length(); i++) {
                        kid[i] = ja1.getJSONObject(i).getString("key_request_id");
                        sdid[i] = ja1.getJSONObject(i).getString("share_data_id");
                        k[i] = ja1.getJSONObject(i).getString("key_file");
                        st[i] = ja1.getJSONObject(i).getString("status");

                        value[i] = "\nKey : " + k[i] + "\nStatus : " + st[i];
                    }

                    ArrayAdapter<String> aa = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, value);
                    l1.setAdapter(aa);
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to retrieve key requests", Toast.LENGTH_SHORT).show();
                }
            } else if (method.equalsIgnoreCase("send")) {
                if (status.equalsIgnoreCase("success")) {
                    Toast.makeText(getApplicationContext(), "Key Submitted", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), homepage.class));
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to submit key or already submitted", Toast.LENGTH_SHORT).show();
                }
            }

        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }


    private void showOptionsDialog(final String sddi) {
        // Create the dialog with options
        String[] options = {"Send Key"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose an option")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        JsonReq JR = new JsonReq();
                        JR.json_response=(JsonResponse) View_key_request_status.this;
                        String q = "/send_key?sdi="+sddi;
                        JR.execute(q);
                    }
                })
                .show();
    }
}