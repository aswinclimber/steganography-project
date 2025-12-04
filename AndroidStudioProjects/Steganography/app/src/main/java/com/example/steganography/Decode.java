package com.example.steganography;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

public class Decode extends AppCompatActivity implements JsonResponse {

    EditText e1;
    Button b1;

    String k;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_decode);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String sdi = getIntent().getStringExtra("sdi");
        String pt = getIntent().getStringExtra("pt");

        Toast.makeText(this, "pt : "+pt, Toast.LENGTH_SHORT).show();

        b1=findViewById(R.id.de);
        e1=findViewById(R.id.k);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                k=e1.getText().toString();
                JsonReq JR = new JsonReq();
                JR.json_response=(JsonResponse) Decode.this;
                String q = "/dec?sdi="+sdi+"&file="+pt+"&key="+k;
                JR.execute(q);
            }
        });


    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");

            if (status.equals("success")) {
                // Retrieve the decoded message
                String decodedMessage = jo.getString("message");

                // Start the new activity and pass the decoded message
                Intent intent = new Intent(Decode.this, DecodedMessageActivity.class);
                intent.putExtra("decodedMessage", decodedMessage);
                startActivity(intent);

            } else {
                // Handle errors from the server
                String errorMessage = jo.getString("message");
                runOnUiThread(() ->
                        Toast.makeText(Decode.this, "Error: " + errorMessage, Toast.LENGTH_LONG).show()
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
            runOnUiThread(() ->
                    Toast.makeText(Decode.this, "Error processing response: " + e.getMessage(), Toast.LENGTH_LONG).show()
            );
        }
    }

}