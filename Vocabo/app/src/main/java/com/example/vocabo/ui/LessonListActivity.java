package com.example.vocabo.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;
import com.example.vocabo.data.SampleData;
import com.example.vocabo.model.Lesson;

public class LessonListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_list);

        RecyclerView rv = findViewById(R.id.recyclerLessons);
        rv.setLayoutManager(new LinearLayoutManager(this));
        LessonListAdapter adapter = new LessonListAdapter(this::openQuiz);
        rv.setAdapter(adapter);
        adapter.submit(SampleData.lessons());

        findViewById(R.id.btnLeaderboard).setOnClickListener(v -> {
            startActivity(new Intent(this, LeaderboardActivity.class));
        });
    }

    private void openQuiz(Lesson lesson) {
        Intent i = new Intent(this, QuizActivity.class);
        i.putExtra("lessonId", lesson.getId());
        i.putExtra("title", lesson.getTitle());
        startActivity(i);
    }
}
