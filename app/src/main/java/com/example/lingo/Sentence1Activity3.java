package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Sentence1Activity3 extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton, sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity1_sentence3);

        // Initialize TextToSpeech with Hindi language
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(new Locale("hi", "IN")); // Hindi language
            }
        });

        // Initialize buttons
        rosePronounceButton = findViewById(R.id.rose_pronounce_button);
        lotusPronounceButton = findViewById(R.id.lotus_pronounce_button);
        jasminePronounceButton = findViewById(R.id.jasmine_pronounce_button);
        sunflowerPronounceButton = findViewById(R.id.sunflower_pronounce_button);

        // Set click listeners for buttons to speak Hindi words
        rosePronounceButton.setOnClickListener(v -> speakHindi("नीम"));
        lotusPronounceButton.setOnClickListener(v -> speakHindi("नारियल"));
        jasminePronounceButton.setOnClickListener(v -> speakHindi("बरगद"));
        sunflowerPronounceButton.setOnClickListener(v -> speakHindi("ताड़"));

        // Back button
        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish());
    }

    private void speakHindi(String text) {
        if (textToSpeech != null) {
            textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}
