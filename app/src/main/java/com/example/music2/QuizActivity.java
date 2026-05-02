package com.example.music2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion;
    private Button[] optionButtons = new Button[4];
    private QuizManager quizManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        optionButtons[0] = findViewById(R.id.btnOption1);
        optionButtons[1] = findViewById(R.id.btnOption2);
        optionButtons[2] = findViewById(R.id.btnOption3);
        optionButtons[3] = findViewById(R.id.btnOption4);

        quizManager = new QuizManager();
        displayQuestion();

        for (int i = 0; i < 4; i++) {
            final int index = i;
            optionButtons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    quizManager.submitAnswer(index);
                    if (quizManager.isQuizFinished()) {
                        String finalMood = quizManager.getResultMood();
                        Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                        intent.putExtra("mood", finalMood);
                        startActivity(intent);
                        finish();
                    } else {
                        displayQuestion();
                    }
                }
            });
        }
    }

    private void displayQuestion() {
        Question currentQuestion = quizManager.getCurrentQuestion();
        if (currentQuestion != null) {
            tvQuestion.setText(currentQuestion.getQuestionText());
            String[] options = currentQuestion.getOptions();
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[i]);
            }
        }
    }
}
