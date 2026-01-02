package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    private Button registerButton;
    private TextView loginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        registerButton = findViewById(R.id.button_register);
        loginLink = findViewById(R.id.textView_login_link);

        registerButton.setOnClickListener(v -> {
            // In a real app, you would save the new user's credentials here.
            // For now, we just show a confirmation message.
            Toast.makeText(RegistrationActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
            finish(); // Go back to the previous screen (Login)
        });

        loginLink.setOnClickListener(v -> {
            // Navigate back to the MainActivity
            Intent intent = new Intent(RegistrationActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Close this activity
        });
    }
}
