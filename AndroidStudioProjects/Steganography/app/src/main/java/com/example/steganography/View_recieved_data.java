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

public class View_recieved_data extends AppCompatActivity implements JsonResponse {

    ListView l1;

    String[] sname,sdid,tt,file,date,value;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_recieved_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        l1=findViewById(R.id.vsd);
        JsonReq JR = new JsonReq();
        JR.json_response=(JsonResponse) View_recieved_data.this;
        String q = "/view_rdata?sid="+Login.sid;
        JR.execute(q);

        l1.setOnItemClickListener((parent, view, position, id) -> {
            // Get the selected item's upid
            String sdi = sdid[position];
            String pt = file[position];


            // Show the dialog with options
            showOptionsDialog(sdi,pt);
        });
    }


    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");
            String method = jo.getString("method");

            Log.d("pearl", status);

            if (method.equalsIgnoreCase("view")) {
                handleViewResponse(status, jo);
            } else if (method.equalsIgnoreCase("send")) {
                handleSendResponse(status);
            }

        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    private void handleViewResponse(String status, JSONObject jo) {
        try {
            if (status.equalsIgnoreCase("success")) {
                JSONArray ja1 = jo.getJSONArray("data");

                sname = new String[ja1.length()];
                sdid = new String[ja1.length()];
                tt = new String[ja1.length()];
                file = new String[ja1.length()];
                date = new String[ja1.length()];
                value = new String[ja1.length()];

                for (int i = 0; i < ja1.length(); i++) {
                    sname[i] = ja1.getJSONObject(i).getString("soldier_name");
                    sdid[i] = ja1.getJSONObject(i).getString("share_data_id");
                    tt[i] = ja1.getJSONObject(i).getString("title");
                    file[i] = ja1.getJSONObject(i).getString("file");
                    date[i] = ja1.getJSONObject(i).getString("date");
                    value[i] = "\nSoldier_name : " + sname[i] + "\nFile : " + file[i] + "\nDate : " + date[i];
                }

//                ArrayAdapter<String> aa = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, value);
//                l1.setAdapter(aa);
                ReceivedDataAdapter adapter = new ReceivedDataAdapter(getApplicationContext(), sname, tt, date, file);
                l1.setAdapter(adapter);
            } else if (status.equalsIgnoreCase("failed")) {
                Toast.makeText(this, "No data to view", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    private void handleSendResponse(String status) {
        if (status.equalsIgnoreCase("success")) {
            Toast.makeText(getApplicationContext(), "Key Requested", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(getApplicationContext(), homepage.class));
        } else if (status.equalsIgnoreCase("requested")) {
            Toast.makeText(getApplicationContext(), "Already Key Requested", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(getApplicationContext(), homepage.class));
        } else {
            Toast.makeText(getApplicationContext(), "Failed to request key or already requested", Toast.LENGTH_SHORT).show();
        }
    }


    private void showOptionsDialog(final String sdi,String pt) {
        // Create the dialog with options
        String[] options = {"View Key request","Request For  Key","Decode"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose an option")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        Intent intent = new Intent(View_recieved_data.this, View_request.class);
                        intent.putExtra("sdi", sdi);  // Pass the selected upid
                        startActivity(intent);
                    }
                    if (which == 1) {
                        JsonReq JR = new JsonReq();
                        JR.json_response=(JsonResponse) View_recieved_data.this;
                        String q = "/request_key?sdi="+sdi;
                        JR.execute(q);
                    }
                    if (which == 2) {
                        Intent intent = new Intent(View_recieved_data.this, Decode.class);
                        intent.putExtra("sdi", sdi);
                        intent.putExtra("pt", pt);  // Pass the selected upid
                        // Pass the selected upid
                        startActivity(intent);
                    }
                })
                .show();
    }
}