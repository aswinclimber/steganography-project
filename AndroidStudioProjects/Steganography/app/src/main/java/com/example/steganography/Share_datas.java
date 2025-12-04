package com.example.steganography;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class Share_datas extends AppCompatActivity implements JsonResponse {

    Spinner soldierSpinner;
    ArrayList<String> soldierNames;
    ArrayList<String> soldierIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share_datas);

        soldierSpinner = findViewById(R.id.soldier_spinner);
        soldierNames = new ArrayList<>();
        soldierIds = new ArrayList<>();

        // Add placeholder for Spinner
        soldierNames.add("Select Soldier");
        soldierIds.add("");  // Empty value for placeholder

        // Fetch soldiers data from API
        fetchSoldiersData();

        // Initialize the "Send Data" button and set its click listener
        Button sendDataButton = findViewById(R.id.send_data_button);
        sendDataButton.setOnClickListener(this::sendData);
    }

    private void fetchSoldiersData() {
        JsonReq JR = new JsonReq();
        JR.json_response = new JsonResponse() {
            @Override
            public void response(JSONObject jo) {
                try {
                    String status = jo.getString("status");
                    Log.d("pearl", status);

                    if (status.equalsIgnoreCase("success")) {
                        JSONArray soldiersArray = jo.getJSONArray("soldiers");

                        for (int i = 0; i < soldiersArray.length(); i++) {
                            JSONObject soldier = soldiersArray.getJSONObject(i);
                            String soldierId = soldier.getString("soldier_id");
                            String soldierName = soldier.getString("soldier_name");

                            // Add soldier data to lists
                            soldierIds.add(soldierId);
                            soldierNames.add(soldierName);
                        }

                        // Set adapter for Spinner
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(Share_datas.this, android.R.layout.simple_spinner_item, soldierNames);
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        soldierSpinner.setAdapter(adapter);
                    }

                } catch (Exception e) {
                    Toast.makeText(Share_datas.this, e.toString(), Toast.LENGTH_SHORT).show();
                }
            }
        };
        // Replace with the correct API endpoint for fetching soldiers
        JR.execute("/get_soldiers");
    }

    // Method to handle sharing the data (using selected soldier_id)
    public void sendData(View view) {
        int selectedPosition = soldierSpinner.getSelectedItemPosition();
        if (selectedPosition != -1 && selectedPosition > 0) {  // Ensure it's not the placeholder
            String selectedSoldierId = soldierIds.get(selectedPosition);

            // Now you can use this soldierId for your sharing logic
            // For example, sending it via a JSON request
            sendShareDataRequest(selectedSoldierId);
        } else {
            Toast.makeText(this, "Please select a soldier", Toast.LENGTH_SHORT).show();
        }
    }

    private void sendShareDataRequest(String soldierId) {
        // Logic to send the JSON request with soldierId to the server
        try {
            JSONObject data = new JSONObject();
            data.put("soldier_id", soldierId);
            data.put("upid", getIntent().getStringExtra("upid"));

            // Log the JSON request being sent
            Log.d("ShareData", "Sending data: " + data.toString());

            // Send a POST request to the Flask server
            String urlString = "http://"+IpSetting.text+"/share_data";  // Flask server URL

            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        // Setup HttpURLConnection
                        URL url = new URL(urlString);
                        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                        connection.setRequestMethod("POST");
                        connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                        connection.setDoOutput(true);

                        // Write the JSON data to the output stream
                        OutputStream os = connection.getOutputStream();
                        byte[] input = data.toString().getBytes("utf-8");
                        os.write(input, 0, input.length);

                        // Get the response code
                        int responseCode = connection.getResponseCode();
                        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                        String inputLine;
                        StringBuffer response = new StringBuffer();
                        while ((inputLine = in.readLine()) != null) {
                            response.append(inputLine);
                        }
                        in.close();

                        // Handle the response
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                try {
                                    JSONObject jsonResponse = new JSONObject(response.toString());
                                    String status = jsonResponse.getString("status");
                                    String message = jsonResponse.getString("message");

                                    if ("success".equalsIgnoreCase(status)) {
                                        Toast.makeText(Share_datas.this, "Data shared successfully!", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(getApplicationContext(),View_share_data.class));
                                    } else {
                                        Toast.makeText(Share_datas.this, "Failed to share data: " + message, Toast.LENGTH_SHORT).show();
                                    }
                                } catch (Exception e) {
                                    Toast.makeText(Share_datas.this, "Error parsing response: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }
                        });

                        connection.disconnect();
                    } catch (Exception e) {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                Toast.makeText(Share_datas.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                    }
                }
            }).start();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void response(JSONObject jo) {

    }
}
