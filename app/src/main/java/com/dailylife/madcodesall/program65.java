package com.dailylife.madcodesall;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program65 extends AppCompatActivity {

    SQLiteDatabase db;
    EditText name, roll, feedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program65);

        db = openOrCreateDatabase("studentfeedback", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS FEEDBACKS (NAME VARCHAR(20),ROLL INT,FEEDBACK VARCHAR(2000))");

        name = findViewById(R.id.name);
        roll = findViewById(R.id.roll);
        feedback = findViewById(R.id.feedback);

        findViewById(R.id.submit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name2 = name.getText().toString().trim();
                String roll2 = roll.getText().toString().trim();
                String feedback2 = feedback.getText().toString().trim();

                if (name2.equals("") | roll2.equals("") | feedback2.equals("")) {
                    displayToast("Please Fill All Fields");
                } else {
                    try {
                        String sql = "INSERT INTO FEEDBACKS VALUES('" + name2 + "'," + roll2 + ",'" + feedback2 + "');";
                        db.execSQL(sql);
                        name.getText().clear();
                        roll.getText().clear();
                        feedback.getText().clear();
                        displayToast("Feedback Submitted...");

                    } catch (Exception e) {
                        Log.d("roshan", e.toString());
                    }
                }
            }
        });


        findViewById(R.id.show).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show();
            }
        });

    }


    public void show() {

        Cursor cursor = db.rawQuery("select * from feedbacks;", null);
        AlertDialog.Builder alert = new AlertDialog.Builder(program65.this);
        StringBuilder sb = new StringBuilder();

        while (cursor.moveToNext()) {
            sb.append("\n\n--------------------------\n\n");
            sb.append("Name: " + cursor.getString(0)).append("\n");
            sb.append("Roll No: " + cursor.getString(1)).append("\n");
            sb.append("Feedback: " + cursor.getString(2)).append("\n");
        }
        if (cursor.getCount() > 0) {
            alert.setTitle("All FeedBacks");
            alert.setMessage(sb.toString().trim());
            alert.setCancelable(true);
        } else {
            alert.setTitle("All FeedBacks");
            alert.setMessage("No Records Founds");
            alert.setCancelable(true);
        }

        alert.show();
        cursor.close();


    }

    public void displayToast(String msg) {
        Toast.makeText(program65.this, msg, Toast.LENGTH_SHORT).show();
    }
}