package com.example.vocabo.model;

public class Flashcard {
    private final String id;
    private final String term;      // German word
    private final String meaning;   // English meaning
    private final String exampleDe; // German example sentence
    private final String exampleEn; // English translation
    private final String audioUrl;  // optional, for native audio

    public Flashcard(String id, String term, String meaning, String exampleDe, String exampleEn, String audioUrl) {
        this.id = id;
        this.term = term;
        this.meaning = meaning;
        this.exampleDe = exampleDe;
        this.exampleEn = exampleEn;
        this.audioUrl = audioUrl;
    }

    public String getId() { return id; }
    public String getTerm() { return term; }
    public String getMeaning() { return meaning; }
    public String getExampleDe() { return exampleDe; }
    public String getExampleEn() { return exampleEn; }
    public String getAudioUrl() { return audioUrl; }
}
