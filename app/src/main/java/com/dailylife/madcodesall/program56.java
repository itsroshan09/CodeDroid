package com.dailylife.madcodesall;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class program56 extends AppCompatActivity {

    ToggleButton tb;
    EditText et;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program56);

        tb = findViewById(R.id.tb);
        et = findViewById(R.id.input);
        tv = findViewById(R.id.tv);

    }


    public void show(View v) {
        if (tb.isChecked()) {


            String str = "Celcius to Farenhite: " + (Integer.parseInt(et.getText().toString()) * 9 / 5 + 32 + "°F");
            tv.setText(str);
        } else {
            String str = "Farenhite  to Celcius : " + ((Integer.parseInt(et.getText().toString()) - 32) * 5 / 9) + "°C";
            tv.setText(str);
        }
    }

}