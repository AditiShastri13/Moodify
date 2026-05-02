package com.example.music2;

public class Question {
    private String questionText;
    private String[] options;
    private String[] moods; // happy, sad, angry, relaxed

    public Question(String questionText, String[] options, String[] moods) {
        this.questionText = questionText;
        this.options = options;
        this.moods = moods;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public String[] getMoods() {
        return moods;
    }
}
