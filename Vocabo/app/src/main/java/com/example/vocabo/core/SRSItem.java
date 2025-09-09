package com.example.vocabo.core;

public class SRSItem {
    private final String termId;
    private String term;
    private String meaning;
    private double easeFactor = 2.5; // SM-2 default
    private int interval = 1; // days
    private int repetitions = 0;
    private long dueMillis = System.currentTimeMillis();

    public SRSItem(String termId, String term, String meaning) {
        this.termId = termId;
        this.term = term;
        this.meaning = meaning;
    }

    public String getTermId() { return termId; }
    public String getTerm() { return term; }
    public String getMeaning() { return meaning; }
    public double getEaseFactor() { return easeFactor; }
    public int getInterval() { return interval; }
    public int getRepetitions() { return repetitions; }
    public long getDueMillis() { return dueMillis; }

    public void setTerm(String term) { this.term = term; }
    public void setMeaning(String meaning) { this.meaning = meaning; }

    public void updateAfterReview(int grade) {
        // grade: 0..5
        double ef = easeFactor + (0.1 - (5 - grade) * (0.08 + (5 - grade) * 0.02));
        easeFactor = Math.max(1.3, ef);
        if (grade < 3) {
            repetitions = 0;
            interval = 1;
        } else {
            repetitions += 1;
            if (repetitions == 1) interval = 1;
            else if (repetitions == 2) interval = 6;
            else interval = Math.max(1, (int)Math.round(interval * easeFactor));
        }
        long dayMillis = 24L * 60L * 60L * 1000L;
        dueMillis = System.currentTimeMillis() + (long) interval * dayMillis;
    }
}
