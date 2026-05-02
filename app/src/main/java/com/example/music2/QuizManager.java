package com.example.music2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuizManager {
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private Map<String, Integer> moodScores;

    public QuizManager() {
        questions = new ArrayList<>();
        moodScores = new HashMap<>();
        moodScores.put("happy", 0);
        moodScores.put("sad", 0);
        moodScores.put("angry", 0);
        moodScores.put("relaxed", 0);
        loadQuestions();
    }

    private void loadQuestions() {
        questions.add(new Question("How do you feel about the weather today?",
                new String[]{"Love it! ☀️", "It's gloomy ☁️", "Too hot/cold! 😤", "It's peaceful 🍃"},
                new String[]{"happy", "sad", "angry", "relaxed"}));

        questions.add(new Question("What's your ideal weekend?",
                new String[]{"Party with friends! 🥳", "Staying in bed 🛌", "Working out/Sports 🥊", "Reading a book 📖"},
                new String[]{"happy", "sad", "angry", "relaxed"}));

        questions.add(new Question("Pick a color:",
                new String[]{"Yellow 💛", "Blue 💙", "Red ❤️", "Green 💚"},
                new String[]{"happy", "sad", "angry", "relaxed"}));

        questions.add(new Question("How is your energy level right now?",
                new String[]{"Super high! ⚡", "Feeling low 📉", "Restless 😡", "Calm and steady 🌊"},
                new String[]{"happy", "sad", "angry", "relaxed"}));

        questions.add(new Question("What kind of movie do you want to watch?",
                new String[]{"Comedy 😂", "Drama 😢", "Action 💥", "Documentary 🎥"},
                new String[]{"happy", "sad", "angry", "relaxed"}));
    }

    public Question getCurrentQuestion() {
        if (currentQuestionIndex < questions.size()) {
            return questions.get(currentQuestionIndex);
        }
        return null;
    }

    public void submitAnswer(int optionIndex) {
        String mood = questions.get(currentQuestionIndex).getMoods()[optionIndex];
        moodScores.put(mood, moodScores.get(mood) + 1);
        currentQuestionIndex++;
    }

    public boolean isQuizFinished() {
        return currentQuestionIndex >= questions.size();
    }

    public String getResultMood() {
        String topMood = "happy";
        int maxScore = -1;

        for (Map.Entry<String, Integer> entry : moodScores.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                topMood = entry.getKey();
            }
        }
        return topMood;
    }
}
