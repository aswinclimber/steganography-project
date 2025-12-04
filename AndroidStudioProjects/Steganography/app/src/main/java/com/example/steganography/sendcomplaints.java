package com.example.steganography;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

public class sendcomplaints extends AppCompatActivity implements JsonResponse{
    Button s1;

    ListView l1;
    EditText t1;

    String complaint;
    SharedPreferences sh;

    String[] com,rep,date,value;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sendcomplaints);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        t1=findViewById(R.id.sendcomp);
        s1=findViewById(R.id.scsub);
        l1=findViewById(R.id.lview);

        s1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                complaint = t1.getText().toString();


                if (complaint.equalsIgnoreCase("")){
                    t1.setError("Enter the Complaints");
                    t1.setFocusable(true);
                }else {

                    JsonReq JR = new JsonReq();
                    JR.json_response=(JsonResponse) sendcomplaints.this;
                    String q = "/send_complaints?compl="+complaint+"&id="+sh.getString("log_id","");
                    JR.execute(q);

                }

            }
        });

        JsonReq JR = new JsonReq();
        JR.json_response=(JsonResponse) sendcomplaints.this;
        String q = "/user_view_complaints?id="+sh.getString("log_id"," ");
        JR.execute(q);
    }

    @Override
    public void response(JSONObject jo) {

        try {
            String status = jo.getString("status");

            String method = jo.getString("method");
            Log.d("pearl", status);



            if(method.equalsIgnoreCase("send")){
                if (status.equalsIgnoreCase("success")) {

                    Toast.makeText(getApplicationContext(), "Complaint Successfully Submitted", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(),sendcomplaints.class));


                }
            }
            if(method.equalsIgnoreCase("view")){
                if (status.equalsIgnoreCase("success")) {
                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");

                    com=new String[ja1.length()];
                    rep=new String[ja1.length()];
                    date=new String[ja1.length()];
                    value=new String[ja1.length()];


                    for(int i=0;i<ja1.length();i++){
                        com[i]=ja1.getJSONObject(i).getString("complaint_des");
                        rep[i]=ja1.getJSONObject(i).getString("reply");
                        date[i]=ja1.getJSONObject(i).getString("date");
                        value[i]="\nComplaint : "+com[i]+"\nReply : "+rep[i]+ "\ndate : "+date[i];
                    }
                }

                ArrayAdapter<String> aa=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,value);
                l1.setAdapter(aa);


            }

        }
        catch(Exception e){
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }
}