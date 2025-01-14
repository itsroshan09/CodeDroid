package com.dailylife.madcodesall;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class program69 extends AppCompatActivity {


    Button birth, current, calculate;
    int day, month, year, day2, month2, year2;
    TextView tv;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_program69);

        birth = findViewById(R.id.birth);
        current = findViewById(R.id.current);
        calculate = findViewById(R.id.calculate);
        tv = findViewById(R.id.tv);

        Calendar c = Calendar.getInstance();

        birth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DatePickerDialog dp = new DatePickerDialog(program69.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int y, int m, int d) {
                        day = d;
                        month = m;
                        year = y;
                        count++;
                    }
                }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));

                dp.show();
            }
        });


        current.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                DatePickerDialog dp = new DatePickerDialog(program69.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int y, int m, int d) {
                        day2 = d;
                        month2 = m;
                        year2 = y;
                        count++;
                    }
                }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));

                dp.show();
            }
        });


        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (count >= 2) {

                    tv.setText("Age: " + (year2 - year));
                } else {
                    Toast.makeText(getApplicationContext(), "Select Dates", Toast.LENGTH_SHORT).show();
                }
            }
        });


    }
}