package com.example.vocabo;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.model.Flashcard;
import com.example.vocabo.ui.FlashcardAdapter;
import com.example.vocabo.ui.LessonListActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.vocabo.data.SampleData;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FlashcardAdapter adapter;
    private TextToSpeech tts;
    private FloatingActionButton fabLessons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Setup RecyclerView
        recyclerView = findViewById(R.id.recyclerFlashcards);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FlashcardAdapter(card -> speakGerman(card.getTerm())) ;
        recyclerView.setAdapter(adapter);

        // Fab -> Lesson list
        fabLessons = findViewById(R.id.fabLessons);
        if (fabLessons != null) {
            fabLessons.setOnClickListener(v -> {
                Intent i = new Intent(this, LessonListActivity.class);
                startActivity(i);
            });
        }

        // Load expanded sample data (A1→B1)
        adapter.submit(SampleData.flashcards());

        // Init TTS
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.GERMAN);
                tts.setSpeechRate(0.95f);
            }
        });
    }

    private void speakGerman(String text) {
        if (tts != null) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "vocabo-tts");
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}