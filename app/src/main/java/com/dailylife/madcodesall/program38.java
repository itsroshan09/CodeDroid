package com.dailylife.madcodesall;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program38 extends AppCompatActivity {

    SharedPreferences spf;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program38);
        TextView tv = findViewById(R.id.tv);

        spf = getSharedPreferences("visits", Context.MODE_PRIVATE);
        SharedPreferences.Editor se = spf.edit();
        int visited = spf.getInt("count", 0);
        tv.setText("You Have Visited " + visited + " times to this activity");
        se.putInt("count", (visited + 1));
        se.commit();


    }
}