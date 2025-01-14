package com.dailylife.madcodesall;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class program9 extends AppCompatActivity {


    EditText name, age, roll;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program9);

        name = findViewById(R.id.name);
        age = findViewById(R.id.age);
        roll = findViewById(R.id.roll);
    }


    public void show(View v) {
        String name2, age2, roll2;
        name2 = name.getText().toString().trim();
        age2 = age.getText().toString().trim();
        roll2 = roll.getText().toString().trim();

        if (name2.equals("")| age2.equals("") | roll2.equals("")) {
            Toast.makeText(getApplicationContext(), "Fill All Fields Before Submitting", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(getApplicationContext(), "Form Submitted Successfully...!!", Toast.LENGTH_LONG).show();
        }
    }

}
