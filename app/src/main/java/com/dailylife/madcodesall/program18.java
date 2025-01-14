package com.dailylife.madcodesall;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class program18 extends AppCompatActivity {

    String[] names = {"Aniket Vasane", "Kartik Suryawanshi", "Purvesh Mali", "Roshan Patil", "Yash Patil"};
    int[] images = {R.drawable.aniket, R.drawable.kartik, R.drawable.purvesh, R.drawable.roshan, R.drawable.yash};
    ListView lv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program18);
        lv = findViewById(R.id.listview);
        lv.setAdapter(new CustomAdapter());


    }

    public class CustomAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return names.length;
        }

        @Override
        public Object getItem(int position) {
            return names[position];
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater inflater = LayoutInflater.from(getApplicationContext());
            View v = inflater.inflate(R.layout.whatsapplist, parent, false);
            ImageView iv = v.findViewById(R.id.iv);
            TextView tv = v.findViewById(R.id.tv);

            iv.setImageResource(images[position]);
            tv.setText(names[position]);
            return v;

        }
    }
}