package com.dailylife.madcodesall;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program66 extends AppCompatActivity {

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program66);

        db = openOrCreateDatabase("employees", MODE_PRIVATE, null);
        db.execSQL("Create table if not exists emp(id vachar(10),name varchar(50),designation varchar(40));");
        db.execSQL("insert into emp values('E101','PQR','Developer')");

        Cursor cursor = db.rawQuery("select * from emp where id='E101'", null);
        StringBuilder sb1 = new StringBuilder();
        while (cursor.moveToNext()) {
            sb1.append(cursor.getString(0)).append("\n");
            sb1.append(cursor.getString(1)).append("\n");
            sb1.append(cursor.getString(2)).append("\n");
            sb1.append("\n\n---------------------\n\n");
        }

        findViewById(R.id.update).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.execSQL("update emp set name='XYZ' where id='E101';");
                Toast.makeText(getApplicationContext(), "Record Updated", Toast.LENGTH_LONG).show();

                Cursor cursor2 = db.rawQuery("select * from emp where id='E101'", null);
                StringBuilder sb2 = new StringBuilder();
                while (cursor2.moveToNext()) {
                    sb2.append(cursor2.getString(0)).append("\n");
                    sb2.append(cursor2.getString(1)).append("\n");
                    sb2.append(cursor2.getString(2)).append("\n");
                    sb2.append("\n\n---------------------\n\n").append("\n");
                }

                AlertDialog.Builder alert = new AlertDialog.Builder(program66.this);
                alert.setCancelable(true);
                alert.setTitle("Data From EMP Table");
                alert.setMessage("Old Record:\n" + sb1.toString() + "\n\nUpdated Record:\n" + sb2.toString());
                alert.show();


            }
        });


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();


        db.execSQL("delete from emp;");
    }
}