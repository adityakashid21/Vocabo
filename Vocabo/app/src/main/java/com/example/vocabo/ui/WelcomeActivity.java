package com.example.vocabo.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vocabo.MainActivity;
import com.example.vocabo.R;

public class WelcomeActivity extends AppCompatActivity {
    private boolean started = false;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        Button btn = findViewById(R.id.btnStart);
        btn.setOnClickListener(v -> {
            navigateNext();
        });

        // Auto-forward after animation (~1.2s) + small delay buffer
        new Handler(Looper.getMainLooper()).postDelayed(this::navigateNext, 1700);
    }

    private void navigateNext() {
        if (started) return;
        started = true;
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
