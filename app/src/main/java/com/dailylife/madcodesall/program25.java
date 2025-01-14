package com.dailylife.madcodesall;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program25 extends AppCompatActivity {
    DatePickerDialog dpd;
    Button bt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program25);

        bt = findViewById(R.id.disbtn);


        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dpd = new DatePickerDialog(program25.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        String str = "Selected Date: " + dayOfMonth + "/" + (month) + "/" + year;
                        Toast.makeText(program25.this, str, Toast.LENGTH_SHORT).show();
                    }
                }, 2024, 4, 4);
                dpd.show();
            }
        });
    }


}