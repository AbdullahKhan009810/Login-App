package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Define the correct, hard-coded credentials
    private static final String CORRECT_USERNAME = "user";
    private static final String CORRECT_PASSWORD = "password123";

    // 2. Declare variables for your UI elements
    private EditText etName;
    private EditText etPassword;
    private TextView tvMessage;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Initialize the UI elements using their IDs from your XML
        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        tvMessage = findViewById(R.id.tvMessage);
        btnReset = findViewById(R.id.btnReset);

        // 4. Set an OnClickListener for your "Reset" button
        btnReset.setOnClickListener(v -> {
            // Clear the input fields and the message
            etName.setText("");
            etPassword.setText("");
            tvMessage.setText("");
        });
    }

    // 5. This method is called by the "Login" button's android:onClick="login" attribute
    public void login(View v) {
        // Get the text from the input fields
        String username = etName.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Check if the input fields are empty
        if (username.isEmpty() || password.isEmpty()) {
            tvMessage.setText("Username and Password cannot be empty.");
            return; // Stop the function here
        }

        // Check if the entered credentials match the correct ones
        if (username.equals(CORRECT_USERNAME) && password.equals(CORRECT_PASSWORD)) {
            // Login Successful: Navigate to the LandingActivity
            Intent intent = new Intent(MainActivity.this, LandingActivity.class);
            startActivity(intent);

            // Call finish() to close the MainActivity so the user cannot press "back" to return to it
            finish();

        } else {
            // Login Failed
            tvMessage.setText("Invalid Username or Password.");
        }
    }

    // --- VVV THIS IS THE NEW METHOD YOU NEED TO ADD VVV ---
    // This method is called by the "Forgot Password?" TextView's android:onClick attribute
    public void goToForgotPassword(View v) {
        // Create an Intent to start the ForgotPasswordActivity
        Intent intent = new Intent(MainActivity.this, ForgotPasswordActivity.class);
        startActivity(intent);
    }
    // --- ^^^ END OF NEW METHOD ^^^ ---

    // This method is called by the "Sign up" TextView's android:onClick="goToProfile"
    public void goToProfile(View v) {
        // Create an Intent to start the RegistrationActivity
        Intent intent = new Intent(MainActivity.this, RegistrationActivity.class);
        startActivity(intent);
    }
}
