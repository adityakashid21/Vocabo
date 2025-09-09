package com.example.vocabo.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        RecyclerView rv = findViewById(R.id.recyclerLeaderboard);
        rv.setLayoutManager(new LinearLayoutManager(this));
        LeaderboardAdapter adapter = new LeaderboardAdapter();
        rv.setAdapter(adapter);

        // Sample data
        List<LeaderboardAdapter.Item> items = new ArrayList<>();
        items.add(new LeaderboardAdapter.Item("Anna", 1250, 12));
        items.add(new LeaderboardAdapter.Item("Ben", 980, 7));
        items.add(new LeaderboardAdapter.Item("Clara", 750, 4));
        adapter.submit(items);
    }
}
