package com.example.steganography;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

public class CustomAdapter extends BaseAdapter {

    private Context context;
    private String[] title;
    private String[] date;
    private String[] fileImages;  // Image URL

    public CustomAdapter(Context context, String[] title, String[] date, String[] fileImages) {
        this.context = context;
        this.title = title;
        this.date = date;
        this.fileImages = fileImages;
    }

    @Override
    public int getCount() {
        return title.length;
    }

    @Override
    public Object getItem(int position) {
        return title[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.list_item, parent, false);
        }

        // Bind views
        TextView titleTextView = convertView.findViewById(R.id.title);
        TextView dateTextView = convertView.findViewById(R.id.date);
        ImageView fileImageView = convertView.findViewById(R.id.file_image);

        // Set data to the views
        titleTextView.setText(title[position]);
        dateTextView.setText(date[position]);

        // Load image using Glide
        Glide.with(context)
                .load("http://"+IpSetting.text+"/"+fileImages[position])  // Load the image from the URL
                .into(fileImageView);

        return convertView;
    }
}
