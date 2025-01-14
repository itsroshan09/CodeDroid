package com.dailylife.madcodesall;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class program28 extends AppCompatActivity implements View.OnClickListener {


    EditText num1, num2;
    Button btn;
    TextView tv;

    ActivityResultLauncher<Intent> lcactivity = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {

                    if (o.getResultCode() == RESULT_OK) {
                        Intent i = o.getData();
                        int result = i.getIntExtra("result", 0);
                        tv.setText("Result : " + result);
                    }

                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_program28);


        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        btn = findViewById(R.id.operationbtn);
        tv = findViewById(R.id.resulttv);
        btn.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        Intent int2 = new Intent(this, actvityresult.class);
        int2.putExtra("num1", Integer.parseInt(num1.getText().toString().trim()));
        int2.putExtra("num2", Integer.parseInt(num2.getText().toString().trim()));
        lcactivity.launch(int2);


    }
}