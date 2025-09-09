package com.example.vocabo.model;

import java.util.List;

public class Lesson {
    private final String id;
    private final String language; // e.g., "de"
    private final String title;
    private final String level; // A1..C2
    private final List<String> tags;
    private final int xpReward;

    public Lesson(String id, String language, String title, String level, List<String> tags, int xpReward) {
        this.id = id;
        this.language = language;
        this.title = title;
        this.level = level;
        this.tags = tags;
        this.xpReward = xpReward;
    }

    public String getId() { return id; }
    public String getLanguage() { return language; }
    public String getTitle() { return title; }
    public String getLevel() { return level; }
    public List<String> getTags() { return tags; }
    public int getXpReward() { return xpReward; }
}
