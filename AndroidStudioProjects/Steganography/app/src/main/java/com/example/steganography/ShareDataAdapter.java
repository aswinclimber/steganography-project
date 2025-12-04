package com.example.steganography;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

public class ShareDataAdapter extends BaseAdapter {

    private Context context;
    private String[] soldierName, title, date, fileImages;

    public ShareDataAdapter(Context context, String[] soldierName, String[] title, String[] date, String[] fileImages) {
        this.context = context;
        this.soldierName = soldierName;
        this.title = title;
        this.date = date;
        this.fileImages = fileImages;
    }

    @Override
    public int getCount() {
        return soldierName.length;
    }

    @Override
    public Object getItem(int position) {
        return soldierName[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.item_layout_share_data, parent, false);
        }

        // Bind the views
        TextView soldierNameTextView = convertView.findViewById(R.id.soldier_name);
        TextView titleTextView = convertView.findViewById(R.id.title);
        TextView dateTextView = convertView.findViewById(R.id.date);
        ImageView fileImageView = convertView.findViewById(R.id.file_image);

        // Set data to the views
        soldierNameTextView.setText(soldierName[position]);
        titleTextView.setText(title[position]);
        dateTextView.setText(date[position]);

        // Load image using Glide (optional: can be used for file image if URL is available)
        Glide.with(context)
                .load("http://"+IpSetting.text+"/"+fileImages[position])  // Load the image dynamically
                .into(fileImageView);

        return convertView;
    }
}
