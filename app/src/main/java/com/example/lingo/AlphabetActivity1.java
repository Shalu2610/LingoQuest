package com.example.lingo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class AlphabetActivity1 extends AppCompatActivity {

    private TextToSpeech textToSpeech;
    private Button rosePronounceButton, lotusPronounceButton, jasminePronounceButton, sunflowerPronounceButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alphabet1);

        // Init TTS with Hindi
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(new Locale("hi", "IN"));
            }
        });

        rosePronounceButton = findViewById(R.id.rose_pronounce_button);
        lotusPronounceButton = findViewById(R.id.lotus_pronounce_button);
        jasminePronounceButton = findViewById(R.id.jasmine_pronounce_button);
        sunflowerPronounceButton = findViewById(R.id.sunflower_pronounce_button);

        rosePronounceButton.setOnClickListener(v -> speakTamil("आम"));        // Mango
        lotusPronounceButton.setOnClickListener(v -> speakTamil("केला"));     // Banana
        jasminePronounceButton.setOnClickListener(v -> speakTamil("तरबूज"));  // Watermelon
        sunflowerPronounceButton.setOnClickListener(v -> speakTamil("कटहल")); // Jackfruit

        Button backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish());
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
