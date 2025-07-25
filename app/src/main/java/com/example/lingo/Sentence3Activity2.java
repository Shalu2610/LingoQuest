package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Sentence3Activity2 extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton,sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity3_2sentence);

        // Initialize TextToSpeech
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.forLanguageTag("ta-IN")); // Tamil language
            }
        });

        // Initialize buttons
        rosePronounceButton = findViewById(R.id.rose_pronounce_button);
        lotusPronounceButton = findViewById(R.id.lotus_pronounce_button);
        jasminePronounceButton = findViewById(R.id.jasmine_pronounce_button);

        sunflowerPronounceButton = findViewById(R.id.sunflower_pronounce_button);

        // Set click listeners for buttons
        rosePronounceButton.setOnClickListener(v -> speakTamil("வேப்ப மரம்"));
        lotusPronounceButton.setOnClickListener(v -> speakTamil("தென்னை மரம்"));
        jasminePronounceButton.setOnClickListener(v -> speakTamil("ஆலமரம்"));

        sunflowerPronounceButton.setOnClickListener(v -> speakTamil("பனை மரம்"));


        // Back button
        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish()); // Finish the current activity and go back
    }

    private void speakTamil(String text) {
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
