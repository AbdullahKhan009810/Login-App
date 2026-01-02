package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    // 1. Declare UI elements
    private EditText newPasswordEditText;
    private EditText confirmNewPasswordEditText;
    private Button updatePasswordButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        // 2. Initialize UI elements from the layout
        newPasswordEditText = findViewById(R.id.editText_new_password);
        confirmNewPasswordEditText = findViewById(R.id.editText_confirm_new_password);
        updatePasswordButton = findViewById(R.id.button_update_password);

        // 3. Set a click listener for the "Update Password" button
        updatePasswordButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // In a real app, you would add validation logic here:
                // - Check if passwords are not empty.
                // - Check if the two password fields match.
                // - Check for password strength (e.g., minimum length).
                // - Then, save the new password.

                // For this project, we'll just show a confirmation message
                // and navigate the user back to the login screen.

                // Final password update confirmation.
                Toast.makeText(ResetPasswordActivity.this, "Your password has been updated successfully!", Toast.LENGTH_LONG).show();


                // Create an Intent to go back to the MainActivity (Login Screen)
                Intent intent = new Intent(ResetPasswordActivity.this, MainActivity.class);

                // These flags are important. They clear the entire task stack and start
                // MainActivity as a new task. This prevents the user from pressing "back"
                // and returning to the password reset or landing pages.
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);
                finish(); // Close the ResetPasswordActivity
            }
        });
    }
}
