package com.example.lingo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LanguageActivity extends AppCompatActivity {

    TextView welcomeText;
    Button englishBtn, tamilBtn, hindiBtn, backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language);

        welcomeText = findViewById(R.id.welcomeText);
        englishBtn = findViewById(R.id.englishBtn);
        tamilBtn = findViewById(R.id.tamilBtn);
        hindiBtn = findViewById(R.id.hindiBtn);
        backBtn = findViewById(R.id.backBtn);

        // Optional: Display username
        String username = getIntent().getStringExtra("username");
        if (username != null) {
            welcomeText.setText("Welcome " + username + ", choose a language");
        }

        // Button click listeners
        englishBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.putExtra("language", "English");
            startActivity(intent);
        });

        tamilBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity1.class);
            intent.putExtra("language", "Tamil");
            startActivity(intent);
        });

        hindiBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity2.class);
            intent.putExtra("language", "Hindi");
            startActivity(intent);
        });

        backBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    // Optional: Override device back button to go to login
    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
