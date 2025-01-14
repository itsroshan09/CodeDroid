package com.dailylife.madcodesall;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class useraccount extends AppCompatActivity {


    TextView usernameTextView, passwordTextView;
    DatabaseHelper dbHelper;
    Button share,update;
    DatabaseReference loginRef; // Declare loginRef as a class-level variable
    SQLiteDatabase localDB;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_useraccount);


        getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);

        usernameTextView = findViewById(R.id.username);
        passwordTextView = findViewById(R.id.password);
        loginRef = FirebaseDatabase.getInstance().getReference().child("login");
        localDB = new DatabaseHelper(this).getWritableDatabase();
        share=findViewById(R.id.sharebtn);
        update=findViewById(R.id.updatebtn);

        mDatabase = FirebaseDatabase.getInstance().getReference().child("links").child("link");

        // Initialize database helper
        dbHelper = new DatabaseHelper(this);

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                retrieveLinkAndShare();
            }
        });


        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        if (dataSnapshot.exists()) {
                            String appLink = dataSnapshot.getValue(String.class);
                            if (appLink != null) {
                                Intent in=new Intent(Intent.ACTION_VIEW);
                                in.setData(Uri.parse(appLink));
                                startActivity(in);
                            } else {
                                Toast.makeText(getApplicationContext(), "Link not found", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(getApplicationContext(), "Link not found", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError databaseError) {
                        Toast.makeText(getApplicationContext(), "Failed to retrieve link: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
        // Retrieve the last inserted record from the database
        getLastInsertedRecord();

        Button logoutButton = findViewById(R.id.logout);
        logoutButton.setOnClickListener(view -> {
            // Delete the username and password from the "login" node in Firebase


            AlertDialog.Builder alert = new AlertDialog.Builder(this);
            alert.setPositiveButton("Log Out", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    deleteFromFirebaseLogin(usernameTextView.getText().toString().trim());

                    // Delete the username and password from the local SQLite database
                    deleteFromLocalDatabase(usernameTextView.getText().toString().trim());

                    // Return to loginactivity.class
                    Intent intent = new Intent(getApplicationContext(), loginactivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the activity stack
                    startActivity(intent);
                    // Finish the current activity to prevent the user from returning to it using the back button

                }
            });

            alert.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {

                }
            });

            alert.setTitle("Are You Sure ?");
            alert.setMessage("Your account will be logged out from this device");
            alert.setCancelable(false);
            alert.setIcon(R.mipmap.logo2);
            alert.show();

        });
    }

    private void getLastInsertedRecord() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // Define a projection that specifies which columns from the database you will actually use after this query.
        String[] projection = {
                DatabaseHelper.COLUMN_USERNAME,
                DatabaseHelper.COLUMN_PASSWORD
        };

        // Sort the results by the primary key in descending order (assuming your primary key is an auto-incrementing integer)
        String sortOrder = DatabaseHelper.COLUMN_ID + " DESC";

        // Perform a query on the database
        Cursor cursor = db.query(
                "users",   // The table to query
                projection,                  // The array of columns to return (pass null to get all)
                null,                        // The columns for the WHERE clause
                null,                        // The values for the WHERE clause
                null,                        // don't group the rows
                null,                        // don't filter by row groups
                sortOrder                    // The sort order
        );

        // Check if there is at least one record in the cursor
        if (cursor.moveToFirst()) {
            // Retrieve the data from the cursor
            String username = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_USERNAME));
            String password = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_PASSWORD));

            // Display the data in the TextViews
            usernameTextView.setText("" + username);
            passwordTextView.setText("" + password);
        }

        // Close the cursor and database
        cursor.close();
        db.close();
    }


    private void deleteFromFirebaseLogin(String username) {
        // Query the "login" node in Firebase to find the entry with the specified username
        loginRef.orderByChild("username").equalTo(username).get().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                for (DataSnapshot loginSnapshot : task.getResult().getChildren()) {
                    // Delete the entry from the "login" node
                    loginSnapshot.getRef().removeValue();
                }
            } else {
                Toast.makeText(getApplicationContext(), "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void deleteFromLocalDatabase(String username) {
        // Delete the entry from the "users" table in the local SQLite database
        localDB.delete("users", "username=?", new String[]{username});
        SharedPreferences spf = getSharedPreferences("record", MODE_PRIVATE);
        SharedPreferences.Editor spe = spf.edit();
        spe.putInt("login", 0);
        spe.commit();

    }



    private void shareAppLink(String link) {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this cool app: " + link);
        startActivity(Intent.createChooser(shareIntent, "Share via"));
    }

    private void retrieveLinkAndShare() {
        mDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    String appLink = dataSnapshot.getValue(String.class);
                    if (appLink != null) {
                        shareAppLink(appLink);
                    } else {
                        Toast.makeText(getApplicationContext(), "Link not found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(getApplicationContext(), "Link not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(getApplicationContext(), "Failed to retrieve link: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}