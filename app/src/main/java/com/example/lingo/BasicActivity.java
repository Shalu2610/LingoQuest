package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BasicActivity extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton, sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basic1);

        // Initialize TextToSpeech with Hindi locale
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.forLanguageTag("hi-IN")); // Hindi language
            }
        });

        // Initialize buttons
        rosePronounceButton = findViewById(R.id.rose_pronounce_button);
        lotusPronounceButton = findViewById(R.id.lotus_pronounce_button);
        jasminePronounceButton = findViewById(R.id.jasmine_pronounce_button);
        sunflowerPronounceButton = findViewById(R.id.sunflower_pronounce_button);

        // Set click listeners for buttons - speak Hindi text from left TextView
        rosePronounceButton.setOnClickListener(v -> speakHindi("ரோஜா மலர்"));
        lotusPronounceButton.setOnClickListener(v -> speakHindi("தாமரை"));
        jasminePronounceButton.setOnClickListener(v -> speakHindi("மல்லிகைப் பூ"));
        sunflowerPronounceButton.setOnClickListener(v -> speakHindi("சூரியகாந்தி"));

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
