package com.example.lingo;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText usernameField, emailField, passwordField, confirmPasswordField;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize fields
        usernameField = findViewById(R.id.username);
        emailField = findViewById(R.id.email);
        passwordField = findViewById(R.id.password);
        confirmPasswordField = findViewById(R.id.confirmpassword);

        // Shared Preferences for saving user data
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // Apply window insets listener
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            WindowInsetsCompat windowInsetsCompat = insets;
            int left = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).left;
            int top = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).top;
            int right = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).right;
            int bottom = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
            v.setPadding(left, top, right, bottom);
            return insets;
        });

        // Set title of ActionBar (if present)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Register");
        }
    }

    // Register the user
    public void registerUser(View view) {
        String username = usernameField.getText().toString();
        String email = emailField.getText().toString();
        String password = passwordField.getText().toString();
        String confirmPassword = confirmPasswordField.getText().toString();

        // Validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if user already exists
        String existingUser = sharedPreferences.getString(username, null);
        if (existingUser != null) {
            Toast.makeText(this, "User already exists", Toast.LENGTH_SHORT).show();
            return;
        }

        // Register the new user
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(username, password);
        editor.apply();

        Toast.makeText(this, "User registered successfully", Toast.LENGTH_SHORT).show();

        // Redirect to login page
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
    }

    // Go to the previous screen (if required)
    public void goToPreviousScreen(View view) {
        finish(); // This will close the current activity and return to the previous one.
    }

    // Placeholder for the next screen (if required)
    public void goToNextScreen(View view) {
        // You can add logic here to move forward to another activity if needed.
        Toast.makeText(this, "Moving to the next screen", Toast.LENGTH_SHORT).show();
    }

    // This method will be triggered when the "Already Have an Account? Sign In" text is clicked
    public void goToLogin(View view) {
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
    }
}