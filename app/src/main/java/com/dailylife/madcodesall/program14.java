package com.dailylife.madcodesall;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

public class program14 extends AppCompatActivity {
    CheckBox c1, c2, c3, c4;
    String str = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program14);

        c1 = findViewById(R.id.c);
        c2 = findViewById(R.id.c2);
        c3 = findViewById(R.id.c3);
        c4 = findViewById(R.id.c4);
    }

    public void show2(View v) {
        str = "You Have Selected: ";
        if (c1.isChecked())
            str += " C";
        if (c2.isChecked())
            str += " C++";
        if (c3.isChecked())
            str += " Java";
        if (c4.isChecked())
            str += " Python";

        Toast.makeText(getApplicationContext(), str, Toast.LENGTH_SHORT).show();
    }
}