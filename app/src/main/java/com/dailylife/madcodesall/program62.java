package com.dailylife.madcodesall;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;


public class program62 extends AppCompatActivity {

    SQLiteDatabase db;
    AlertDialog.Builder alert;
    EditText id, name, mobile, address, pin;
    String id2, name2, mobile2, address2, pin2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program62);


        db = openOrCreateDatabase("customer", MODE_PRIVATE, null);

        db.execSQL("CREATE TABLE IF NOT EXISTS RECORDS(ID VARCHAR(10),NAME VARCHAR(50),MOBILE VARCHAR(20),ADDRESS VARCHAR(500),PIN VARCHAR(6));");


        id = findViewById(R.id.id);
        name = findViewById(R.id.name);
        mobile = findViewById(R.id.mobile);
        address = findViewById(R.id.address);
        pin = findViewById(R.id.pin);
        findViewById(R.id.show).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show();
            }
        });

        findViewById(R.id.submit).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submit();
            }
        });


    }

    public void submit() {

        id2 = id.getText().toString().trim();
        name2 = name.getText().toString().trim();
        mobile2 = mobile.getText().toString().trim();
        address2 = address.getText().toString().trim();
        pin2 = pin.getText().toString().trim();
        if (id2.equals("") | name2.equals("") | mobile2.equals("") | address2.equals("") | pin2.equals("")) {
            displayToast("Please Fill All Fields");
        } else {
            String sql = "INSERT INTO RECORDS VALUES('" + id2 + "','" + name2 + "','" + mobile2 + "','" + address2 + "','" + pin2 + "');";
            db.execSQL(sql);
            displayToast("Data Added");
            clearfields();
        }
    }

    public void show() {
        id2 = id.getText().toString().trim();
        if (id2.equals("")) {
            displayToast("Please Fill ID Field");
        } else {
            String sql = "SELECT * FROM RECORDS WHERE ID='" + id2 + "';";
            Cursor cursor = db.rawQuery(sql, null);
            if (cursor != null && cursor.getCount() > 0) {
                StringBuilder sb = new StringBuilder();
                while (cursor.moveToNext()) {
                    sb.append("ID: ").append(cursor.getString(0)).append("\n");
                    sb.append("Name: ").append(cursor.getString(1)).append("\n");
                    sb.append("Mobile: ").append(cursor.getString(2)).append("\n");
                    sb.append("Address: ").append(cursor.getString(3)).append("\n");
                    sb.append("Pin Code: ").append(cursor.getString(4)).append("\n\n");
                }
                cursor.close();
                AlertDialog.Builder alertBuilder = new AlertDialog.Builder(program62.this);
                alertBuilder.setTitle("Customer Records");
                alertBuilder.setMessage(sb.toString());
                alertBuilder.show();
            } else {
                displayToast("No records found for the provided ID");
            }
        }
    }


    public void displayToast(String msg) {
        Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_LONG).show();
    }


    public void clearfields() {
        id.setText("");
        name.setText("");
        mobile.setText("");
        address.setText("");
        pin.setText("");
    }
}
