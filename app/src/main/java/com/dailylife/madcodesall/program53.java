package com.dailylife.madcodesall;

import android.health.connect.datatypes.ExerciseRoute;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.util.List;

public class program53 extends AppCompatActivity {

    TextView tv;
    EditText et;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program53);

        tv = findViewById(R.id.tv1);
        et = findViewById(R.id.et1);
        btn = findViewById(R.id.btn1);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Geocoder gc = new Geocoder(getApplicationContext());
                try {
                    List<Address> lc = gc.getFromLocationName(et.getText().toString().trim(), 1);
                    for (Address ad : lc) {
                        tv.setText("Latitude: " + ad.getLatitude() + "\nLongitude: " + ad.getLongitude());
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }
        });


    }
}