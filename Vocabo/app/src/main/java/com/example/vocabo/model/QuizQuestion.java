package com.example.vocabo.model;

import java.util.List;

public class QuizQuestion {
    public enum Type { MULTIPLE_CHOICE, FILL_IN_THE_BLANK }

    private final String id;
    private final Type type;
    private final String prompt;
    private final List<String> options; // for MCQ
    private final String answer; // either exact string or correct option

    public QuizQuestion(String id, Type type, String prompt, List<String> options, String answer) {
        this.id = id;
        this.type = type;
        this.prompt = prompt;
        this.options = options;
        this.answer = answer;
    }

    public String getId() { return id; }
    public Type getType() { return type; }
    public String getPrompt() { return prompt; }
    public List<String> getOptions() { return options; }
    public String getAnswer() { return answer; }
}
