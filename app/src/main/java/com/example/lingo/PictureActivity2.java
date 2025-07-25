package com.example.lingo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PictureActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_picture2);

        // Set click listener for the Alphabet section
        LinearLayout alphabetSection = findViewById(R.id.alphabet_section);
        alphabetSection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PictureActivity2.this, AlphabetActivity2.class);
                startActivity(intent);
            }
        });

        // Find the back button and set a click listener
        TextView backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to HomeActivity
                Intent intent = new Intent(PictureActivity2.this, HomeActivity2.class);
                startActivity(intent);
                finish(); // Optional: finish the current activity to prevent back navigation to MainActivity
            }
        });
        // Set click listener for the Basic section
        LinearLayout basicSection = findViewById(R.id.basic_section);
        basicSection.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PictureActivity2.this, BasicActivity2.class);
                startActivity(intent);
            }
        });

        // Set click listener for the Sentence section
        LinearLayout basicSentence = findViewById(R.id.basic_sentence);
        basicSentence.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PictureActivity2.this, Sentence2Activity.class);
                startActivity(intent);
            }
        });

        LinearLayout basicSentence2 = findViewById(R.id.basic_sentence2);
        basicSentence2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PictureActivity2.this, Sentence2Activity2.class);
                startActivity(intent);
            }
        });
        LinearLayout basicSentence3 = findViewById(R.id.basic_sentence3);
        basicSentence3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PictureActivity2.this, Sentence2Activity3.class);
                startActivity(intent);
            }
        });

    }
}
