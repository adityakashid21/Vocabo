package com.example.vocabo.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;
import com.example.vocabo.data.SampleData;
import com.example.vocabo.model.QuizQuestion;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private TextView tvLessonTitle, tvQuestion, tvProgress;
    private RecyclerView recyclerOptions;
    private EditText etAnswer;
    private Button btnNext;

    private List<QuizQuestion> questions = new ArrayList<>();
    private int index = 0;
    private int score = 0;
    private String lastSelected = null;
    private QuizOptionAdapter optionAdapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvLessonTitle = findViewById(R.id.tvLessonTitle);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvProgress = findViewById(R.id.tvProgress);
        recyclerOptions = findViewById(R.id.recyclerOptions);
        etAnswer = findViewById(R.id.etAnswer);
        btnNext = findViewById(R.id.btnNext);

        String lessonId = getIntent().getStringExtra("lessonId");
        String title = getIntent().getStringExtra("title");
        tvLessonTitle.setText(title);

        questions = SampleData.quizForLesson(lessonId);

        recyclerOptions.setLayoutManager(new LinearLayoutManager(this));
        optionAdapter = new QuizOptionAdapter(v -> lastSelected = v);
        recyclerOptions.setAdapter(optionAdapter);

        btnNext.setOnClickListener(v -> onNext());
        bindQuestion();
    }

    private void bindQuestion() {
        lastSelected = null;
        if (index >= questions.size()) {
            Toast.makeText(this, "Completed! Score: " + score + "/" + questions.size(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        QuizQuestion q = questions.get(index);
        tvProgress.setText((index + 1) + "/" + questions.size());
        tvQuestion.setText(q.getPrompt());
        if (q.getType() == QuizQuestion.Type.MULTIPLE_CHOICE) {
            recyclerOptions.setVisibility(View.VISIBLE);
            etAnswer.setVisibility(View.GONE);
            optionAdapter.submit(q.getOptions());
        } else {
            recyclerOptions.setVisibility(View.GONE);
            etAnswer.setVisibility(View.VISIBLE);
            etAnswer.setText("");
        }
    }

    private void onNext() {
        if (index >= questions.size()) return;
        QuizQuestion q = questions.get(index);
        String correct = q.getAnswer();
        String user;
        if (q.getType() == QuizQuestion.Type.MULTIPLE_CHOICE) {
            user = lastSelected != null ? lastSelected : "";
        } else {
            user = etAnswer.getText().toString().trim();
        }
        if (normalize(user).equals(normalize(correct))) {
            score++;
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Answer: " + correct, Toast.LENGTH_SHORT).show();
        }
        index++;
        bindQuestion();
    }

    private String normalize(String s) {
        return (s == null ? "" : s).trim().toLowerCase();
    }
}
