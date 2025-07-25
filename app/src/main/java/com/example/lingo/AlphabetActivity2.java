package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AlphabetActivity2 extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton, sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alphabet2);

        // Initialize TextToSpeech for Malayalam
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.forLanguageTag("ml-IN")); // Malayalam language
            }
        });

        // Initialize buttons
        rosePronounceButton = findViewById(R.id.rose_pronounce_button);
        lotusPronounceButton = findViewById(R.id.lotus_pronounce_button);
        jasminePronounceButton = findViewById(R.id.jasmine_pronounce_button);
        sunflowerPronounceButton = findViewById(R.id.sunflower_pronounce_button);

        // Set click listeners for Malayalam pronunciation
        rosePronounceButton.setOnClickListener(v -> speakMalayalam("മാമ്പഴം"));         // Mango
        lotusPronounceButton.setOnClickListener(v -> speakMalayalam("വാഴപ്പഴം"));     // Banana
        jasminePronounceButton.setOnClickListener(v -> speakMalayalam("തര്‍ഭൂസം"));     // Watermelon
        sunflowerPronounceButton.setOnClickListener(v -> speakMalayalam("ചക്ക"));       // Jackfruit

        // Back button
        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish()); // Finish current activity
    }

    private void speakMalayalam(String text) {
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
