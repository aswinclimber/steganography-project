package com.example.steganography;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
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

public class Login extends AppCompatActivity implements JsonResponse{
    Button b;
    EditText e1,e2;

    String username,password;

    public static String loginid,usertype,sid;

    SharedPreferences sh;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        b=findViewById(R.id.bt);
        e1=findViewById(R.id.un);
        e2=findViewById(R.id.ps);

        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                username=e1.getText().toString();
                password=e2.getText().toString();



                JsonReq JR = new JsonReq();
                JR.json_response=(JsonResponse) Login.this;
                String q = "/soldier_login?uname="+username+"&pwd="+password;
                JR.execute(q);

            }
        });
    }

    @Override
    public void response(JSONObject jo) {

        try {
            String status = jo.getString("status");
            Log.d("pearl", status);



            if (status.equalsIgnoreCase("success")) {
                JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                loginid = ja1.getJSONObject(0).getString("login_id");
                usertype = ja1.getJSONObject(0).getString("usertype");
                sid = ja1.getJSONObject(0).getString("soldier_id");


                SharedPreferences.Editor e = sh.edit();
                e.putString("log_id", loginid);
                e.commit();


                if (usertype.equals("soldier")) {
                    Toast.makeText(getApplicationContext(), "Login Successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(),homepage.class));

                }
            }
        }
        catch(Exception e){
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }
//    @Override
//    public void onBackPressed() {
//        // Show a confirmation dialog before exiting
//        new android.app.AlertDialog.Builder(this)
//                .setTitle("Exit App")
//                .setMessage("Are you sure you want to exit?")
//                .setPositiveButton("Yes", (dialog, which) -> {
//                    finishAffinity(); // Close all activities and exit
//                })
//                .setNegativeButton("No", null)
//                .show();
//    }

    @Override
    public void onBackPressed() {
        // Navigate to the desired activity (e.g., MainActivity)
        Intent intent = new Intent(Login.this, IpSetting.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish(); // Finish the current Login activity
    }


}