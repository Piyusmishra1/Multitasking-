package com.example.multitasking;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class TextToSpeechActivity extends AppCompatActivity {

    EditText editTextInput;
    Button btnSpeak, btnBack;
    TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_to_speech);

        editTextInput = findViewById(R.id.editTextInput);
        btnSpeak = findViewById(R.id.btnSpeak);
        btnBack = findViewById(R.id.btnBack);

        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.ENGLISH);
                textToSpeech.setSpeechRate(0.9f);
            }
        });

        btnSpeak.setOnClickListener(v -> {
            String text = editTextInput.getText().toString().trim();
            if (!text.isEmpty()) {
                textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
            }
        });

        btnBack.setOnClickListener(v -> {
            Intent i = new Intent(TextToSpeechActivity.this, Allfunctionpage.class);
            startActivity(i);
            finish();
        });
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
