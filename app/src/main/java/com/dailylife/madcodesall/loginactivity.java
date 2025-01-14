package com.dailylife.madcodesall;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.database.sqlite.SQLiteDatabase;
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

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class loginactivity extends AppCompatActivity {

    EditText username, password;
    Button login;
    TextView signup;
    DatabaseReference usersRef, loginRef;
    SQLiteDatabase localDB;
    int count = 0;
    ImageView eye;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginactivity);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // Initialize Firebase database references
        usersRef = FirebaseDatabase.getInstance().getReference().child("users");
        loginRef = FirebaseDatabase.getInstance().getReference().child("login");

        // Initialize local SQLite database
        localDB = new DatabaseHelper(this).getWritableDatabase();

        // Initialize EditText, Button, and TextView
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);
        signup = findViewById(R.id.createaccount);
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

        login.setOnClickListener(view -> {
            String usernameInput = username.getText().toString().trim();
            String passwordInput = password.getText().toString().trim();

            if (!(usernameInput.equals("") | passwordInput.equals(""))) {
                // Check if the username and password exist in the Firebase database
                usersRef.orderByChild("username").equalTo(usernameInput).get().addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        DataSnapshot dataSnapshot = task.getResult();
                        if (dataSnapshot.exists()) {
                            for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                                // Get the password stored in the database
                                String dbPassword = userSnapshot.child("password").getValue(String.class);
                                if (dbPassword.equals(passwordInput)) {
                                    // Username and password match, check if user is already logged in
                                    loginRef.get().addOnCompleteListener(task1 -> {
                                        if (task1.isSuccessful()) {
                                            boolean isUserAlreadyLoggedIn = false;
                                            for (DataSnapshot loginSnapshot : task1.getResult().getChildren()) {
                                                String loginUsername = loginSnapshot.child("username").getValue(String.class);
                                                if (loginUsername != null && loginUsername.equals(usernameInput)) {
                                                    // User is already logged in
                                                    isUserAlreadyLoggedIn = true;
                                                    break;
                                                }
                                            }
                                            if (isUserAlreadyLoggedIn) {
                                                Toast.makeText(loginactivity.this, "User already logged in", Toast.LENGTH_SHORT).show();
                                            } else {
                                                // User is not logged in, proceed with login
                                                // Add username and password to "login" node in Firebase with random key
                                                String randomKey = generateRandomKey();
                                                Map<String, Object> loginData = new HashMap<>();
                                                loginData.put("username", usernameInput);
                                                loginData.put("password", passwordInput);
                                                loginRef.child(randomKey).setValue(loginData);

                                                // Add username and password to local SQLite database
                                                addToLocalDatabase(usernameInput, passwordInput);

                                                Toast.makeText(loginactivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                                                // Here you can navigate to another activity or perform any other action

                                                SharedPreferences spf = getSharedPreferences("record", MODE_PRIVATE);
                                                SharedPreferences.Editor spe = spf.edit();
                                                spe.putInt("login", 1);
                                                spe.commit();

                                                AlertDialog.Builder alert = new AlertDialog.Builder(loginactivity.this);
                                                alert.setTitle("Notice");
                                                alert.setIcon(R.mipmap.logo2);
                                                alert.setMessage("Remember to Logout your account before uninstalling app \n\n\n\nYou can send your review through contact us form");
                                                alert.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                                    @Override
                                                    public void onClick(DialogInterface dialog, int which) {
                                                        startActivity(new Intent(getApplicationContext(), MainActivity.class));
                                                        finish();
                                                    }
                                                });
                                                alert.setCancelable(false);
                                                alert.show();


                                            }
                                        } else {
                                            Toast.makeText(loginactivity.this, "Error: " + task1.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                    return;
                                }
                            }
                            // Password does not match
                            Toast.makeText(loginactivity.this, "Incorrect password", Toast.LENGTH_SHORT).show();
                        } else {
                            // Username not found
                            Toast.makeText(loginactivity.this, "Username not found", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(loginactivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }

                });
            } else {
                Toast.makeText(getApplicationContext(), "Please Fill All Fields", Toast.LENGTH_SHORT).show();
            }
        });


        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), signupactivity.class));
                finish();
            }
        });
    }

    private void addToLocalDatabase(String username, String password) {
        localDB.delete("users", null, null);
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        localDB.insert("users", null, values);

    }

    private String generateRandomKey() {
        String allowedChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder randomKey = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            randomKey.append(allowedChars.charAt(random.nextInt(allowedChars.length())));
        }
        return randomKey.toString();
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
