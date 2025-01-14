package com.dailylife.madcodesall;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class contact_form extends AppCompatActivity {

    private EditText editTextName, editTextMobileNumber, editTextMessage;
    private Button buttonSubmit;
    private DatabaseReference feedbackRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_form);

        editTextName = findViewById(R.id.editTextName);
        editTextMobileNumber = findViewById(R.id.editTextMobileNumber);
        editTextMessage = findViewById(R.id.editTextMessage);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        // Get a reference to the "feedback" node in Firebase
        feedbackRef = FirebaseDatabase.getInstance().getReference().child("feedback");

        // Set OnClickListener for the submit button
        buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the text from the EditText fields
                String name = editTextName.getText().toString().trim();
                String mobileNumber = editTextMobileNumber.getText().toString().trim();
                String message = editTextMessage.getText().toString().trim();

                // Check if all fields are filled
                if (!name.isEmpty() && !mobileNumber.isEmpty() && !message.isEmpty()) {
                    // Generate a unique key for the feedback entry
                    String feedbackId = feedbackRef.push().getKey();

                    // Create a Feedback object
                    messsage msg = new messsage(name, mobileNumber, message);

                    // Save the feedback to Firebase under the "feedback" node with the generated key
                    feedbackRef.child(feedbackId).setValue(msg);

                    // Show a success message
                    Toast.makeText(contact_form.this, "Feedback submitted successfully", Toast.LENGTH_SHORT).show();

                    // Clear the EditText fields
                    editTextName.setText("");
                    editTextMobileNumber.setText("");
                    editTextMessage.setText("");
                } else {
                    // Show an error message if any field is empty
                    Toast.makeText(contact_form.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}
