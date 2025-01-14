package com.dailylife.madcodesall;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.nfc.tech.NfcA;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program39 extends AppCompatActivity {

    Button save, update, delete, show;
    EditText name, city;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program39);

        db = openOrCreateDatabase("details", Context.MODE_PRIVATE, null);

        String createtablesql = "CREATE TABLE IF NOT EXISTS RECORDS (NAME VARCHAR(30),CITY VARCHAR(20));";
        db.execSQL(createtablesql);
        Log.d("db", "Table Created");


        name = findViewById(R.id.name);
        city = findViewById(R.id.city);

        save = findViewById(R.id.savebtn);
        update = findViewById(R.id.updatebtn);
        delete = findViewById(R.id.deletebtn);
        show = findViewById(R.id.showbtn);


        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveRecord();
                clearFields();

            }
        });

        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateRecord();
                clearFields();
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteRecord();
                clearFields();
            }
        });

        show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAlert();
                clearFields();
            }
        });

    }

    private void saveRecord() {

        if (name.getText().toString().equals("") | city.getText().toString().equals("")) {
            displayToast("Please Fill All Fields ");
        } else {
            String insertsql = "INSERT INTO RECORDS VALUES('" + name.getText().toString().trim() + "','" + city.getText().toString().trim() + "');";
            db.execSQL(insertsql);
            displayToast("Details Saved");
        }
    }


    private void updateRecord() {
        if (name.getText().toString().equals("") | city.getText().toString().equals("")) {
            displayToast("Please Fill All Fields ");
        } else {


            String updatesql = "UPDATE RECORDS SET CITY='" + city.getText().toString().trim() + "' WHERE NAME='" + name.getText().toString().trim() + "';";
            db.execSQL(updatesql);
            Log.d("db", "Update");
        }
    }


    private void deleteRecord() {
        if (name.getText().toString().equals("") | city.getText().toString().equals("")) {
            displayToast("Please Fill All Fields ");
        } else {
            String deletesql = "DELETE  FROM RECORDS WHERE NAME='" + name.getText().toString().trim() + "' and CITY='" + city.getText().toString().trim() + "';";
            db.execSQL(deletesql);
            Log.d("db", "Delete");
        }

    }


    public void displayToast(String msg) {
        Toast.makeText(getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
    }


    public void showAlert() {

        int i = 0;
        AlertDialog.Builder alert = new AlertDialog.Builder(program39.this);

        Cursor cursor = db.query("records", new String[]{"name", "city"}, null, null, null, null, null);

        StringBuffer sb = new StringBuffer();
        if (cursor.getCount() > 0) {

            while (cursor.moveToNext()) {
                i++;
                sb.append(i + ": ");
                sb.append(cursor.getString(0).toString());
                sb.append("\n" + cursor.getString(1).toString());
                sb.append("\n---------------------------\n\n\n");

            }
            alert.setTitle("All Records");
            alert.setMessage(sb.toString().trim());
            Log.d("db", sb.toString().trim());
            alert.show();

        } else {
            alert.setTitle("No Records");
            alert.setMessage("No Records Found");
            alert.show();
        }


    }


    public void clearFields() {
        name.setText("");
        city.setText("");
    }


}