package com.dailylife.madcodesall;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class program70 extends AppCompatActivity {

    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_program70);

        btn = findViewById(R.id.alertbtn);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                establishAlert();
            }
        });
    }

    public void establishAlert() {
        AlertDialog.Builder alert = new AlertDialog.Builder(program70.this);

        alert.setIcon(R.mipmap.logo2);
        alert.setTitle("AlertBox");
        alert.setMessage("Hello,\nDear User this is alert box \n\n Do You Like our app ?");
        alert.setCancelable(false);
        alert.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(), "You Pressed NO\nPlease give feedback through contact form", Toast.LENGTH_SHORT).show();
            }
        });

        alert.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(), "You Pressed YES\nThank You", Toast.LENGTH_SHORT).show();
            }
        });

        alert.show();

    }


}