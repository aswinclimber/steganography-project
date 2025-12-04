package com.example.steganography;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DecodedMessageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_decoded_message);

        // Get the decoded message from the intent
        String decodedMessage = getIntent().getStringExtra("decodedMessage");

        // Find the TextView and set the decoded message
        TextView messageView = findViewById(R.id.messageView);
        messageView.setText(decodedMessage);
    }
}
