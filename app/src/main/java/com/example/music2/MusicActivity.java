package com.example.music2;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MusicActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private TextView tvMusicMood, tvSongTitle;
    private Button btnPlayPause, btnStop, btnRestart;
    private boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_music);

        tvMusicMood = findViewById(R.id.tvMusicMood);
        tvSongTitle = findViewById(R.id.tvSongTitle);
        btnPlayPause = findViewById(R.id.btnPlayPause);
        btnStop = findViewById(R.id.btnStop);
        btnRestart = findViewById(R.id.btnRestart);

        String mood = getIntent().getStringExtra("mood");
        if (mood == null) mood = "happy";

        setupMusicPlayer(mood);

        btnPlayPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                        btnPlayPause.setText("Play");
                    } else {
                        mediaPlayer.start();
                        btnPlayPause.setText("Pause");
                    }
                }
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    try {
                        mediaPlayer.prepare(); // Prepare for next play
                        mediaPlayer.seekTo(0);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    btnPlayPause.setText("Play");
                }
            }
        });

        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MusicActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        });
    }

    private void setupMusicPlayer(String mood) {
        int resId;
        String songName;

        tvMusicMood.setText("Mood: " + mood.toUpperCase());

        // Note: You need to add these mp3 files to res/raw folder
        // For example: happy_song.mp3, sad_song.mp3, etc.
        switch (mood) {
            case "happy":
                resId = getResources().getIdentifier("happy_song", "raw", getPackageName());
                songName = "Love you Zindagi(Happy)";
                break;
            case "sad":
                resId = getResources().getIdentifier("sad_song", "raw", getPackageName());
                songName = "Channa Mereya(Sad)";
                break;
            case "angry":
                resId = getResources().getIdentifier("angry_song", "raw", getPackageName());
                songName = "Aarambh(Angry)";
                break;
            case "relaxed":
                resId = getResources().getIdentifier("relaxed_song", "raw", getPackageName());
                songName = "Maahi Ve(Relaxed)";
                break;
            default:
                resId = getResources().getIdentifier("happy_song", "raw", getPackageName());
                songName = "Default Song";
                break;
        }

        tvSongTitle.setText("Playing: " + songName);

        if (resId != 0) {
            mediaPlayer = MediaPlayer.create(this, resId);
            if (mediaPlayer != null) {
                mediaPlayer.start();
                btnPlayPause.setText("Pause");
            }
        } else {
            Toast.makeText(this, "Song file not found in res/raw!", Toast.LENGTH_LONG).show();
            tvSongTitle.setText("Song file missing in res/raw");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
