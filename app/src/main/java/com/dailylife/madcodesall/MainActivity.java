package com.dailylife.madcodesall;


import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView lv;

    AutoCompleteTextView ac;
    int count = 0;
    ArrayAdapter<String> adapter;
    String[] list = {
            "Hello World",
            "TextView (With All Attributes)",
            "Linear Layout",
            "Relative Layout",
            "Absolute Layout",
            "Frame Layout",
            "Table Layout",
            "EditText",
            "Login Form",
            "AutoComplete TextView",
            "Button",
            "ImageView",
            "Toggle Button",
            "CheckBox",
            "RadioButton",
            "Switch",
            "ProgressBar",
            "ListView",
            "GridView",
            "ScrollView",
            "Horizontal ScrollView",
            "Custom Toast",
            "Spinner",
            "DatePicker",
            "DatePicker Dialoge",
            "TimePicker",
            "TimePicker Dialoge",
            "Activity Result",
            "Explicit Intent",
            "Implicit Intent",
            "Camera",
            "Gallery",
            "Send Image Through Gallery",
            "Activity LifeCycle",
            "Broadcast Receiver",
            "Receive SMS",
            "Service",
            "Shared Preference",
            "Database",
            "Content Provider",
            "Fragments",
            "Async Task",
            "Song Player",
            "Video Player",
            "Audio Recorder",
            "Bluetooth",
            "Vibrator",
            "All Sensors",
            "Sensor Event",
            "Text To Speech",
            "Animation",
            "Location (Network Provider)",
            "Geocoding",
            "Reverse Geocoding",
            "Current Location",
            "Write a program to convert temperature from celcius to farenhite and vice versa using Toggle button",
            "Develop an application to send and receive SMS",
            "Design UI using table layout to display buttons with 0 9 numbers on it. Even display submit and clear button. When user clicks on particular buttons and later when clicks on submit button, it should display the numbers clicked",
            "Write a program to display a rectangular progress bar",
            "Develop a program to send Email",
            "Develop a program for providing bluetooth connectivity",
            "Develop an application to store customer's details like, customer-id, customer-name, mobile number, address, pin-code and retrieve customer information using customer-id in SQLite databases",
            "Develop a simple calculator using relative layout",
            "Design a employee registration form using UI component",
            "Develop an android application for taking student feedback with database connectivity",
            "Develop an application to update a record of an employee whose emp.id is ‘E101’ in SQlite database. Change employee name from “PQR” to “XYZ”. Also display the updated record",
            "Develop an android application using radio button",
            "Develop a program to add “Hello World” marker at (10,10) co-ordinates",
            "Develop an android application to calculate age (Use Date Picker)",
            "AlertDialog (AlertBox)"

    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lv = findViewById(R.id.mainlistview);
        lv.setAdapter(new customAdapter(list));

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                RelativeLayout layout = (RelativeLayout) view;
                TextView v = layout.findViewById(R.id.name);
                Intent i = new Intent(getApplicationContext(), showcode.class);
                String text = v.getText().toString().trim();
                i.putExtra("name", text);
                i.putExtra("prgname", "program" + (Arrays.asList(list).indexOf(text) + 1));
                startActivity(i);
            }
        });


        findViewById(R.id.tip).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                opentip();
            }
        });


        findViewById(R.id.account).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), useraccount.class));
            }
        });
        ac = findViewById(R.id.search);
        ArrayAdapter<String> adapter9 = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, list);

        ac.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String searchText = s.toString().trim();
                display_searched(searchText);
            }
        });


    }

    public void display_searched(String searchtext) {
        ArrayList<String> searched = new ArrayList<>();

        for (String item : list) {
            int index = searchText(item.toLowerCase(), searchtext.toLowerCase());
            if (index != -1) {
                searched.add(item);
            }
        }
        customAdapter searchedAdapter = new customAdapter(searched.toArray(new String[0]));
        lv.setAdapter(searchedAdapter);
        searchedAdapter.notifyDataSetChanged();
    }


    public static int searchText(String text, String searchTerm) {
        text = text.toLowerCase();
        searchTerm = searchTerm.toLowerCase();
        return text.indexOf(searchTerm);
    }

    public class customAdapter extends BaseAdapter {

        String[] marr;

        public customAdapter(String[] arr) {
            marr = arr;
        }

        @Override
        public int getCount() {
            return marr.length;
        }

        @Override
        public Object getItem(int position) {
            return marr[position];
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater inflater = LayoutInflater.from(getApplicationContext());
            View v = inflater.inflate(R.layout.customlistview, parent, false);
            TextView c = v.findViewById(R.id.count);
            TextView tv = v.findViewById(R.id.name);
            ImageView iv = v.findViewById(R.id.iv);
            iv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String str2 = "program" + (Arrays.asList(list).indexOf(marr[position]) + 1);
                    String className = "com.dailylife.madcodesall." + str2;
                    try {
                        Class<?> cls = Class.forName(className);
                        Intent intent = new Intent(getApplicationContext(), cls);
                        startActivity(intent);
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                    }

                }
            });
            c.setText(position + 1 + ". ");
            tv.setText(marr[position]);
            return v;

        }


    }

    @Override

    public void onBackPressed() {
        if (count == 1) {
            super.onBackPressed();
        } else {
            Toast.makeText(getApplicationContext(), "Press Again To Exit", Toast.LENGTH_SHORT).show();
            count++;
            ac.getText().clear();
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    count = 0;
                }
            }, 3000);
        }
    }

    public void opentip() {
        startActivity(new Intent(getApplicationContext(), tip_activity.class));
    }
}
