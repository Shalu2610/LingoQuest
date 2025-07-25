package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Sentence2Activity3 extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton, sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity2_sentence3);

        // Initialize TextToSpeech with default Hindi locale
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

        // Set click listeners for buttons to pronounce Hindi words
        rosePronounceButton.setOnClickListener(v -> speakHindi("വേപ്പ് മരം"));
        lotusPronounceButton.setOnClickListener(v -> speakHindi("തെങ്ങ്"));
        jasminePronounceButton.setOnClickListener(v -> speakHindi("ആൽമരം"));
        sunflowerPronounceButton.setOnClickListener(v -> speakHindi("പനമരം"));

        // Back button
        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish()); // Finish the current activity and go back
    }

    private void speakHindi(String text) {
        if (textToSpeech != null) {
            textToSpeech.setLanguage(Locale.forLanguageTag("hi-IN")); // Set Hindi language before speaking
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
