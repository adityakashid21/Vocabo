package com.example.vocabo.data;

import com.example.vocabo.model.Flashcard;
import com.example.vocabo.model.Lesson;
import com.example.vocabo.model.QuizQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleData {
    public static List<Flashcard> flashcards() {
        List<Flashcard> list = new ArrayList<>();
        // Greetings
        list.add(new Flashcard("1", "Guten Morgen", "Good morning", "Guten Morgen! Wie geht's?", "Good morning! How are you?", null));
        list.add(new Flashcard("2", "Guten Abend", "Good evening", "Guten Abend, Herr Müller.", "Good evening, Mr. Müller.", null));
        list.add(new Flashcard("3", "Tschüss", "Bye", "Tschüss! Bis morgen!", "Bye! See you tomorrow!", null));
        // Food
        list.add(new Flashcard("4", "der Apfel", "apple", "Ich esse einen Apfel.", "I am eating an apple.", null));
        list.add(new Flashcard("5", "das Brot", "bread", "Das Brot ist frisch.", "The bread is fresh.", null));
        list.add(new Flashcard("6", "die Milch", "milk", "Die Milch ist kalt.", "The milk is cold.", null));
        // Verbs
        list.add(new Flashcard("7", "gehen", "to go", "Wir gehen nach Hause.", "We are going home.", null));
        list.add(new Flashcard("8", "haben", "to have", "Ich habe Zeit.", "I have time.", null));
        list.add(new Flashcard("9", "sein", "to be", "Er ist müde.", "He is tired.", null));
        // Articles
        list.add(new Flashcard("10", "der Tisch", "table", "Der Tisch ist groß.", "The table is big.", null));
        list.add(new Flashcard("11", "die Lampe", "lamp", "Die Lampe ist neu.", "The lamp is new.", null));
        list.add(new Flashcard("12", "das Auto", "car", "Das Auto ist schnell.", "The car is fast.", null));
        // A2/B1 supportive vocab
        list.add(new Flashcard("13", "weil", "because", "Ich bleibe zu Hause, weil ich krank bin.", "I stay at home because I am sick.", null));
        list.add(new Flashcard("14", "obwohl", "although", "Obwohl es kalt ist, geht er spazieren.", "Although it is cold, he goes for a walk.", null));
        list.add(new Flashcard("15", "müssen", "must / have to", "Ich muss lernen.", "I have to study.", null));
        list.add(new Flashcard("16", "ankommen", "to arrive (sep.)", "Der Zug kommt um 9 Uhr an.", "The train arrives at 9.", null));
        return list;
    }

    public static List<Lesson> lessons() {
        List<Lesson> list = new ArrayList<>();
        list.add(new Lesson("l1", "de", "Articles: der/die/das", "A1", Arrays.asList("articles"), 10));
        list.add(new Lesson("l2", "de", "Present tense verbs", "A1", Arrays.asList("verbs"), 12));
        list.add(new Lesson("l3", "de", "Cases: Nominative", "A1", Arrays.asList("cases"), 12));
        list.add(new Lesson("l4", "de", "Basic greetings", "A1", Arrays.asList("greetings"), 8));
        list.add(new Lesson("l5", "de", "Food vocabulary", "A1", Arrays.asList("food"), 10));
        // A2
        list.add(new Lesson("l6", "de", "Accusative case", "A2", Arrays.asList("cases", "accusative"), 14));
        list.add(new Lesson("l7", "de", "Dative case", "A2", Arrays.asList("cases", "dative"), 16));
        list.add(new Lesson("l8", "de", "Separable verbs", "A2", Arrays.asList("verbs", "separable"), 14));
        list.add(new Lesson("l9", "de", "Modal verbs (dürfen/können/müssen)", "A2", Arrays.asList("verbs", "modal"), 16));
        // B1
        list.add(new Lesson("l10", "de", "Past tense (Perfekt)", "B1", Arrays.asList("tenses", "perfekt"), 18));
        list.add(new Lesson("l11", "de", "Subordinate clauses (weil/obwohl)", "B1", Arrays.asList("grammar", "subordinate"), 18));
        list.add(new Lesson("l12", "de", "Adjective endings (basic)", "B1", Arrays.asList("adjectives"), 18));
        return list;
    }

    public static List<QuizQuestion> quizForLesson(String lessonId) {
        List<QuizQuestion> qs = new ArrayList<>();
        switch (lessonId) {
            case "l1":
                qs.add(new QuizQuestion("q1", QuizQuestion.Type.MULTIPLE_CHOICE, "Which article for 'Tisch' (table)?",
                        Arrays.asList("der", "die", "das"), "der"));
                qs.add(new QuizQuestion("q2", QuizQuestion.Type.FILL_IN_THE_BLANK, "____ Apfel ist rot.", null, "Der"));
                qs.add(new QuizQuestion("q3", QuizQuestion.Type.MULTIPLE_CHOICE, "Choose the correct article for 'Lampe'",
                        Arrays.asList("der", "die", "das"), "die"));
                break;
            case "l2":
                qs.add(new QuizQuestion("q4", QuizQuestion.Type.MULTIPLE_CHOICE, "Conjugate 'sein' for 'ich'",
                        Arrays.asList("bist", "bin", "ist"), "bin"));
                qs.add(new QuizQuestion("q5", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich ____ (gehen) nach Hause.", null, "gehe"));
                qs.add(new QuizQuestion("q6", QuizQuestion.Type.MULTIPLE_CHOICE, "Conjugate 'haben' for 'wir'",
                        Arrays.asList("habe", "habt", "haben"), "haben"));
                break;
            case "l3":
                qs.add(new QuizQuestion("q7", QuizQuestion.Type.MULTIPLE_CHOICE, "Which is Nominative?",
                        Arrays.asList("den Mann", "dem Mann", "der Mann"), "der Mann"));
                qs.add(new QuizQuestion("q8", QuizQuestion.Type.FILL_IN_THE_BLANK, "____ Tisch ist groß. (Nom.)", null, "Der"));
                break;
            case "l4":
                qs.add(new QuizQuestion("q9", QuizQuestion.Type.MULTIPLE_CHOICE, "'Good evening' in German is:",
                        Arrays.asList("Guten Morgen", "Guten Abend", "Gute Nacht"), "Guten Abend"));
                qs.add(new QuizQuestion("q10", QuizQuestion.Type.FILL_IN_THE_BLANK, "____! Bis morgen! (Bye)", null, "Tschüss"));
                break;
            case "l5":
                qs.add(new QuizQuestion("q11", QuizQuestion.Type.MULTIPLE_CHOICE, "Which word means 'bread'?",
                        Arrays.asList("die Milch", "das Brot", "der Apfel"), "das Brot"));
                qs.add(new QuizQuestion("q12", QuizQuestion.Type.FILL_IN_THE_BLANK, "Die ____ ist kalt. (milk)", null, "Milch"));
                break;
            case "l6": // Accusative
                qs.add(new QuizQuestion("q13", QuizQuestion.Type.MULTIPLE_CHOICE, "Accusative of 'der' is:",
                        Arrays.asList("der", "den", "dem"), "den"));
                qs.add(new QuizQuestion("q14", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich sehe ____ Mann.", null, "den"));
                break;
            case "l7": // Dative
                qs.add(new QuizQuestion("q15", QuizQuestion.Type.MULTIPLE_CHOICE, "Dative of 'die' (pl.) is:",
                        Arrays.asList("den", "der", "dem"), "den"));
                qs.add(new QuizQuestion("q16", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich helfe ____ Frau.", null, "der"));
                break;
            case "l8": // Separable verbs
                qs.add(new QuizQuestion("q17", QuizQuestion.Type.MULTIPLE_CHOICE, "Correct position of 'an' in 'ankommen'",
                        Arrays.asList("Ich ankomme um 9.", "Ich komme um 9 an.", "Ich komme an um 9."), "Ich komme um 9 an."));
                qs.add(new QuizQuestion("q18", QuizQuestion.Type.FILL_IN_THE_BLANK, "Er ____ morgen ____ (ankommen).", null, "kommt ... an"));
                break;
            case "l9": // Modal verbs
                qs.add(new QuizQuestion("q19", QuizQuestion.Type.MULTIPLE_CHOICE, "'We must learn' is:",
                        Arrays.asList("Wir müssen lernen", "Wir muss lernen", "Wir mussen lernen"), "Wir müssen lernen"));
                qs.add(new QuizQuestion("q20", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich ____ heute arbeiten (can).", null, "kann"));
                break;
            case "l10": // Perfekt
                qs.add(new QuizQuestion("q21", QuizQuestion.Type.MULTIPLE_CHOICE, "Perfekt of 'gehen' is:",
                        Arrays.asList("hat gegangen", "ist gegangen", "war gegangen"), "ist gegangen"));
                qs.add(new QuizQuestion("q22", QuizQuestion.Type.FILL_IN_THE_BLANK, "Er ____ nach Hause ____ (gehen).", null, "ist ... gegangen"));
                break;
            case "l11": // Subordinate clauses
                qs.add(new QuizQuestion("q23", QuizQuestion.Type.MULTIPLE_CHOICE, "Verb position in 'weil' clause is:",
                        Arrays.asList("position 2", "last", "first"), "last"));
                qs.add(new QuizQuestion("q24", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich bleibe zu Hause, weil ich ____ (sein) müde ____.", null, "müde bin"));
                break;
            case "l12": // Adjective endings
                qs.add(new QuizQuestion("q25", QuizQuestion.Type.MULTIPLE_CHOICE, "Correct ending: der ___ Hund (groß)",
                        Arrays.asList("groß", "große", "großer"), "große"));
                qs.add(new QuizQuestion("q26", QuizQuestion.Type.FILL_IN_THE_BLANK, "Ich sehe den ____ Mann (alt).", null, "alten"));
                break;
            default:
                qs.add(new QuizQuestion("q13", QuizQuestion.Type.MULTIPLE_CHOICE, "Select the correct answer:",
                        Arrays.asList("A", "B", "C"), "A"));
        }
        return qs;
    }
}
