package com.example.lingo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LanguageActivity1 extends AppCompatActivity {

    TextView languageDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language1);

        languageDisplay = findViewById(R.id.languageDisplay);

        String language = getIntent().getStringExtra("language");
        languageDisplay.setText("You selected: " + language);
    }
}
