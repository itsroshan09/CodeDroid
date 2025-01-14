package com.dailylife.madcodesall;


import static java.lang.System.exit;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

public class program19 extends AppCompatActivity {


    String[] str = {"", "", "", "", "", "", "", "", ""};

    GridView gv;
    TextView tv;
    int i = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program19);
        gv = findViewById(R.id.gridview);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.xotextview, str);
        gv.setAdapter(adapter);

        gv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                tv = (TextView) view;
                if (tv.getText().toString().equals("")) {
                    if (i % 2 == 0) {

                        tv.setText("O");
                    } else {
                        tv.setText("X");
                    }
                    i++;
                }
                if (i == 9) {
                    Toast.makeText(getApplicationContext(), "Game Over", Toast.LENGTH_SHORT).show();
                }
                if (i == 10) {
                    Toast.makeText(getApplicationContext(), "Game Already Over........Exiting The App", Toast.LENGTH_SHORT).show();
                    LayoutInflater inflater = LayoutInflater.from(getApplicationContext());
                    View v = inflater.inflate(R.layout.xotextview, parent, false);
                    TextView tv2 = v.findViewById(R.id.xobtn);
                    tv2.setText("");
                    System.exit(1);

                }
            }
        });

    }


}