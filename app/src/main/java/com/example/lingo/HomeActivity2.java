package com.example.lingo;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class HomeActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homee2);

        // Retrieve username from SharedPreferences
        SharedPreferences sharedpreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
        String username = sharedpreferences.getString("username", "");

        // Show a welcome message to the user
        Toast.makeText(getApplicationContext(), "Welcome " + username, Toast.LENGTH_SHORT).show();

        // Exit button functionality
        CardView exit = findViewById(R.id.cardExit);
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Clear shared preferences
                SharedPreferences.Editor editor = sharedpreferences.edit();
                editor.clear();
                editor.apply();

                // Redirect to LoginActivity
                Intent intent = new Intent(HomeActivity2.this, LanguageActivity.class);
                startActivity(intent);
                finish(); // Optionally, finish the current activity
            }
        });
// Story button functionality
        CardView home = findViewById(R.id.cardHome);
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to StoryActivity
                Intent intent = new Intent(HomeActivity2.this, PictureActivity2.class);
                startActivity(intent);
                finish(); // Optionally, finish the current activity
            }
        });
        // Story button functionality
        CardView story = findViewById(R.id.cardStory);
        story.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to StoryActivity
                Intent intent = new Intent(HomeActivity2.this, StoryActivity2.class);
                startActivity(intent);
                finish(); // Optionally, finish the current activity
            }
        });
        CardView game = findViewById(R.id.cardQuiz);
        game.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to StoryActivity
                Intent intent = new Intent(HomeActivity2.this, QuizActivity2.class);
                startActivity(intent);
                finish(); // Optionally, finish the current activity
            }
        });
        // Optionally, handle other buttons like Home here if necessary
        // For example, if you want to navigate to another activity (e.g., MainActivity)
        // CardView home = findViewById(R.id.cardHome);
        // home.setOnClickListener(new View.OnClickListener() {
        //     @Override
        //     public void onClick(View view) {
        //         Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        //         startActivity(intent);
        //         finish(); // Optionally, finish the current activity
        //     }
        // });
    }
}
