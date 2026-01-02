package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    private Button sendResetLinkButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        sendResetLinkButton = findViewById(R.id.button_send_reset_link);

        sendResetLinkButton.setOnClickListener(v -> {
            // In a real app, you would handle sending the email here.
            // For now, we just show a confirmation message and close the activity.
            Toast.makeText(ForgotPasswordActivity.this, "Reset link sent to your email.", Toast.LENGTH_LONG).show();
            finish(); // Go back to the login screen
        });
    }
}
