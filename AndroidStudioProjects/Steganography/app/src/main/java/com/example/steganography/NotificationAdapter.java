package com.example.steganography;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class NotificationAdapter extends BaseAdapter {

    private Context context;
    private String[] titles, descriptions, dates;

    public NotificationAdapter(Context context, String[] titles, String[] descriptions, String[] dates) {
        this.context = context;
        this.titles = titles;
        this.descriptions = descriptions;
        this.dates = dates;
    }

    @Override
    public int getCount() {
        return titles.length;
    }

    @Override
    public Object getItem(int position) {
        return titles[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.notification_item, parent, false);
        }

        // Bind the data
        TextView titleTextView = convertView.findViewById(R.id.notification_title);
        TextView descTextView = convertView.findViewById(R.id.notification_desc);
        TextView dateTextView = convertView.findViewById(R.id.notification_date);

        titleTextView.setText(titles[position]);
        descTextView.setText(descriptions[position]);
        dateTextView.setText(dates[position]);

        return convertView;
    }
}
