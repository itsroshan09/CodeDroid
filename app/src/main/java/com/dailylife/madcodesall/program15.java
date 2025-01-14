package com.dailylife.madcodesall;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class program15 extends AppCompatActivity {
    RadioGroup rg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program15);

        rg = findViewById(R.id.rg);

    }

    public void show3(View v) {
        int selectedId = rg.getCheckedRadioButtonId();

        if (selectedId != -1) {
            RadioButton selectedRadioButton = findViewById(selectedId);
            String gender = selectedRadioButton.getText().toString();
            Toast.makeText(this, "Gender: " + gender, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
        }
    }
}