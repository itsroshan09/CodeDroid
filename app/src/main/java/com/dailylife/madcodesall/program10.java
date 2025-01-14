package com.dailylife.madcodesall;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

public class program10 extends AppCompatActivity {


    String[] countries = {"India", "US", "UAE", "UK", "China", "Japan", "London", "New Zealand", "Australia"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program10);

        AutoCompleteTextView actv = findViewById(R.id.actv);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, countries);

        actv.setAdapter(adapter);
    }
}