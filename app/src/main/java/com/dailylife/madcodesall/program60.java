package com.dailylife.madcodesall;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program60 extends AppCompatActivity {


    EditText email, subject, body;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program60);

        email = findViewById(R.id.email);
        subject = findViewById(R.id.subject);
        body = findViewById(R.id.body);


    }


    public void sendmail(View v) {
        Intent i = new Intent();
        i.setData(Uri.parse("mailto:"));
        i.putExtra(Intent.EXTRA_EMAIL, email.getText().toString());
        i.putExtra(Intent.EXTRA_SUBJECT, subject.getText().toString());
        i.putExtra(Intent.EXTRA_TEXT, body.getText().toString());
        startActivity(i);


    }


}