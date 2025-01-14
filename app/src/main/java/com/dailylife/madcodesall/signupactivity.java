package com.dailylife.madcodesall;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class signupactivity extends AppCompatActivity {

    EditText username, password;
    Button signup;
    TextView login;
    ImageView eye;
    DatabaseReference usersRef;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signupactivity);

        // Initialize Firebase database reference
        usersRef = FirebaseDatabase.getInstance().getReference().child("users");


        // Initialize EditText, Button, and TextView
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signup);
        login = findViewById(R.id.login);
        eye = findViewById(R.id.eye);


        eye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePasswordVisibility();
            }
        });


        findViewById(R.id.contact).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), contact_form.class));
            }
        });


        AlertDialog.Builder alert = new AlertDialog.Builder(this);
        alert.setTitle("Payment Successful ");
        alert.setMessage("\nYour Payment is Successful\n Now You can create your CodeDroid Account\n\nNote:-Don't leave application without creating Account\n\n");
        alert.setIcon(R.mipmap.logo2);
        alert.setCancelable(true);
        alert.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });
        //alert is disabled for now
       // alert.show();
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), loginactivity.class));
                finish();
            }
        });
        signup.setOnClickListener(view -> {
            // Get username and password input
            String usernameInput = username.getText().toString().trim();
            String passwordInput = password.getText().toString().trim();
            if (!(usernameInput.equals("") | passwordInput.equals(""))) {
                // Check if the username already exists
                usersRef.orderByChild("username").equalTo(usernameInput).get().addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                if (task.getResult().exists()) {
                                    // Username already exists, show toast message
                                    Toast.makeText(signupactivity.this, "Username already exists..Please select another", Toast.LENGTH_SHORT).show();
                                } else {
                                    // Username is new, add username and password to database
                                    Map<String, Object> userData = new HashMap<>();
                                    userData.put("username", usernameInput);
                                    userData.put("password", passwordInput);

                                    // Generate a unique key for the user
                                    String userId = usersRef.push().getKey();

                                    // Insert data under "users" node with the generated key
                                    usersRef.child(userId).setValue(userData).addOnCompleteListener(task1 -> {
                                        if (task1.isSuccessful()) {
                                            Toast.makeText(signupactivity.this, "Signup successful", Toast.LENGTH_SHORT).show();
                                            Intent intent = new Intent(this, loginactivity.class);
                                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the activity stack
                                            startActivity(intent);
                                        } else {
                                            Toast.makeText(signupactivity.this, "Error: " + task1.getException().getMessage(), Toast.LENGTH_SHORT).show();

                                        }
                                    });
                                }
                            } else {
                                Toast.makeText(signupactivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                            }

                        }
                );
            } else {
                Toast.makeText(getApplicationContext(), "Please Fill All Field", Toast.LENGTH_LONG).show();
            }
        });


        // Add your code for login TextView if needed
    }


    public void onBackPressed() {
        if (count == 1) {
            super.onBackPressed();
        } else {
            Toast.makeText(getApplicationContext(), "Press Again To Exit", Toast.LENGTH_SHORT).show();
            count++;

            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    count = 0;
                }
            }, 3000);
        }
    }

    private void togglePasswordVisibility() {
        int inputType = password.getInputType();
        if (inputType == (android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
            // If password is currently hidden, show it
            password.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            eye.setImageResource(R.drawable.eye2); // Change eye icon to closed
        } else {
            // If password is currently visible, hide it
            password.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            eye.setImageResource(R.drawable.eye1); // Change eye icon to open
        }

        // Move cursor to the end of the password field
        password.setSelection(password.getText().length());
    }
}
