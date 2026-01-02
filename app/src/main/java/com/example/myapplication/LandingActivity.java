package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);
    }

    // This method is called by the "Logout" button's android:onClick="logout" attribute
    public void logout(View view) {
        // Create an Intent to go back to the MainActivity
        Intent intent = new Intent(this, MainActivity.class);

        // These flags are important to clear the activity stack
        // This prevents the user from pressing the "back" button and returning to the LandingActivity
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

        startActivity(intent);
        finish(); // This closes the LandingActivity
    }
}
