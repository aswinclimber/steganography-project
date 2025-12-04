package com.example.steganography;

import android.Manifest;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class Upload_data extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private EditText editTextMessage,title;
    private ImageView imageViewPreview;
    private Uri selectedImageUri;
    private Uri capturedImageUri;

    private OkHttpClient client;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_data);

        client = new OkHttpClient(); // Initialize OkHttpClient

        editTextMessage = findViewById(R.id.editTextMessage);
        title = findViewById(R.id.tit);

        imageViewPreview = findViewById(R.id.imageViewPreview);
        Button buttonSelectImage = findViewById(R.id.buttonSelectImage);
        Button buttonSubmit = findViewById(R.id.buttonSubmit);

        buttonSelectImage.setOnClickListener(v -> showImagePickerDialog());

        buttonSubmit.setOnClickListener(v -> {
            String message = editTextMessage.getText().toString().trim();
            String tt = title.getText().toString().trim();
            String sd=Login.sid;


            if (tt.isEmpty()) {
                Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
                return;
            }
            if (message.isEmpty()) {
                Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedImageUri == null && capturedImageUri == null) {
                Toast.makeText(this, "Please select or capture an image", Toast.LENGTH_SHORT).show();
                return;
            }

            // Use selectedImageUri for gallery images or capturedImageUri for camera images
            Uri imageUri = selectedImageUri != null ? selectedImageUri : capturedImageUri;

            try {
                // Convert image to Base64 string
                InputStream inputStream = getContentResolver().openInputStream(imageUri);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int len;
                while ((len = inputStream.read(buffer)) != -1) {
                    byteArrayOutputStream.write(buffer, 0, len);
                }
                inputStream.close();

                // Base64 encode the image
                String base64Image = Base64.encodeToString(byteArrayOutputStream.toByteArray(), Base64.DEFAULT);

                // Get the MIME type of the image
                ContentResolver contentResolver = getContentResolver();
                String mimeType = contentResolver.getType(imageUri);

                // Create JSON object with message, image data, and MIME type
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("title", tt);
                jsonObject.put("sid", sd);
                jsonObject.put("mes", message);
                jsonObject.put("img", base64Image);
                jsonObject.put("img_type", mimeType);

                // Send the data using OkHttp
                sendDataToServer(jsonObject);

            } catch (IOException | JSONException e) {
                Toast.makeText(this, "Failed to encode image: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showImagePickerDialog() {
        String[] options = {"Capture Image", "Select from Device"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose an option")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        requestCameraPermission();
                    } else {
                        selectImageFromDevice();
                    }
                })
                .show();
    }

    private void requestCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            captureImage();
        } else {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void captureImage() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            // Create an image file
            File imageFile = File.createTempFile("captured_image", ".jpg", getExternalCacheDir());
            capturedImageUri = FileProvider.getUriForFile(this, "com.example.steganography.provider", imageFile);

            intent.putExtra(MediaStore.EXTRA_OUTPUT, capturedImageUri);

            // Grant temporary permission to access the file
            intent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);

            // Launch the camera activity
            captureImageLauncher.launch(intent);
        } catch (IOException e) {
            Toast.makeText(this, "Failed to create image file", Toast.LENGTH_SHORT).show();
        }
    }


    private void selectImageFromDevice() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Select Image"), PICK_IMAGE_REQUEST);
    }

    private void sendDataToServer(JSONObject jsonObject) {
        // Create request body with JSON data
        MediaType JSON = MediaType.parse("application/json; charset=utf-8");
        RequestBody body = RequestBody.create(jsonObject.toString(), JSON);

        // Create POST request
        Request request = new Request.Builder()
                .url("http://"+IpSetting.text+"/upload_data") // Replace with your server URL
                .post(body)
                .build();

        // Execute the request asynchronously
        new Thread(() -> {
            try {
                Response response = client.newCall(request).execute();
                if (response.isSuccessful()) {
                    // Parse the response body
                    String responseData = response.body().string();
                    JSONObject responseObject = new JSONObject(responseData);

                    // Get the response status and message (provided by your Flask backend)
                    String status = responseObject.optString("status");
                    String message = responseObject.optString("message");

                    // Check if the response indicates success
                    if ("success".equals(status)) {
                        // Data uploaded successfully
                        String encodedImagePath = responseObject.optString("encoded_image");
                        String key = responseObject.optString("key");

                        // Handle success
                        runOnUiThread(() -> {
                            Toast.makeText(Upload_data.this, "Data uploaded successfully", Toast.LENGTH_SHORT).show();
                            // Optionally, store encodedImagePath and key for later use (e.g., decoding)
                            Log.d("UploadData", "Encoded Image Path: " + encodedImagePath);
                            Log.d("UploadData", "Key: " + key);
                        });

                        // Redirect to home activity (optional)
                        Intent intent = new Intent(Upload_data.this, homepage.class);  // Replace HomeActivity.class with the appropriate activity
                        startActivity(intent);
                        finish();  // Close the current activity
                    } else {
                        // Handle failure response (you can customize this based on the server message)
                        runOnUiThread(() -> {
                            Toast.makeText(Upload_data.this, "Failed to upload data: " + message, Toast.LENGTH_SHORT).show();
                        });
                    }
                } else {
                    // Handle failure response if the request was not successful
                    runOnUiThread(() -> {
                        Toast.makeText(Upload_data.this, "Failed to upload data", Toast.LENGTH_SHORT).show();
                    });
                }
            } catch (IOException | JSONException e) {
                // Handle any exceptions that occur during the network call
                runOnUiThread(() -> {
                    Toast.makeText(Upload_data.this, "Network error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    captureImage();
                } else {
                    Toast.makeText(this, "Camera permission is required", Toast.LENGTH_SHORT).show();
                }
            }
    );

    private final ActivityResultLauncher<Intent> captureImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && capturedImageUri != null) {
                    imageViewPreview.setImageURI(capturedImageUri);  // Display the captured image
                } else {
                    Toast.makeText(this, "Failed to capture image", Toast.LENGTH_SHORT).show();
                }
            }
    );


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            imageViewPreview.setImageURI(selectedImageUri);
        }
    }
}
