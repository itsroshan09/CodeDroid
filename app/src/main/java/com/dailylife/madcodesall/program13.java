package com.dailylife.madcodesall;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ToggleButton;

public class program13 extends AppCompatActivity {


    ImageView iv;
    ToggleButton tb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program13);

      iv=findViewById(R.id.image);
      tb=findViewById(R.id.tb);

      tb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
          @Override
          public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
              if(isChecked)
                  iv.setImageResource(R.drawable.bulbon);
              else
                  iv.setImageResource(R.drawable.bulboff);
          }
      });
    }
}