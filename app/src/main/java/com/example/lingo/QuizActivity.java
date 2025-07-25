package com.example.lingo;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {

    private ImageView wordImage;
    private Button wordOption1, wordOption2, wordOption3;
    private TextView scoreText, backButton;

    // Updated images array to match words array
    private final String[] words = {"ஆப்பிள்", "வாழைப்பழம்", "மாம்பழம்"};
    private final int[] images = {R.drawable.apple, R.drawable.banana, R.drawable.mango}; // Replace with your actual images

    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        wordImage = findViewById(R.id.wordImage);
        wordOption1 = findViewById(R.id.wordOption1);
        wordOption2 = findViewById(R.id.wordOption2);
        wordOption3 = findViewById(R.id.wordOption3);
        scoreText = findViewById(R.id.score);
        backButton = findViewById(R.id.backButton); // Initialize the back button

        // Set up the back button click listener
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to HomeActivity
                Intent intent = new Intent(QuizActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Optional: finish the current activity to prevent back navigation
            }
        });

        // Set up the game
        setupGame();
    }

    private void setupGame() {
        // Randomly select a correct word and image
        int correctAnswerIndex = new Random().nextInt(words.length);
        wordImage.setImageResource(images[correctAnswerIndex]);

        // Shuffle word options to randomize their position
        List<String> options = new ArrayList<>();
        options.add(words[correctAnswerIndex]);
        options.add(words[(correctAnswerIndex + 1) % words.length]);
        options.add(words[(correctAnswerIndex + 2) % words.length]);
        Collections.shuffle(options);

        // Assign shuffled options to the buttons
        wordOption1.setText(options.get(0));
        wordOption2.setText(options.get(1));
        wordOption3.setText(options.get(2));

        // Set up click listeners for the buttons
        wordOption1.setOnClickListener(v -> {
            animateButton(wordOption1);
            checkAnswer(wordOption1.getText().toString(), words[correctAnswerIndex]);
        });

        wordOption2.setOnClickListener(v -> {
            animateButton(wordOption2);
            checkAnswer(wordOption2.getText().toString(), words[correctAnswerIndex]);
        });

        wordOption3.setOnClickListener(v -> {
            animateButton(wordOption3);
            checkAnswer(wordOption3.getText().toString(), words[correctAnswerIndex]);
        });
    }

    private void checkAnswer(String selectedWord, String correctWord) {
        if (selectedWord.equals(correctWord)) {
            score++;
            Toast.makeText(this, getString(R.string.correct_message), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, getString(R.string.wrong_message), Toast.LENGTH_SHORT).show();
        }

        // Update score and set up the next round
        scoreText.setText(getString(R.string.score_text, score));
        setupGame(); // Start the next round
    }

    public void animateButton(Button button) {
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(button, "scaleX", 1f, 1.2f, 1f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(button, "scaleY", 1f, 1.2f, 1f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleX, scaleY);
        animatorSet.setDuration(300);
        animatorSet.start();
    }
}
