package com.example.music2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvMoodResult = findViewById(R.id.tvMoodResult);
        Button btnGoToMusic = findViewById(R.id.btnGoToMusic);

        final String mood = getIntent().getStringExtra("mood");
        if (mood != null) {
            tvMoodResult.setText(mood.toUpperCase());
        }

        btnGoToMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResultActivity.this, MusicActivity.class);
                intent.putExtra("mood", mood);
                startActivity(intent);
            }
        });
    }
}
