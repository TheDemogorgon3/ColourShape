package com.colourshape.colourshape;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        hideSystemUI();

        HighScore = findViewById(R.id.highscore);
        Info = findViewById(R.id.info);
        CloseInfo = findViewById(R.id.closeInfo);

        finalScore = getIntent().getStringExtra("FinalScore");
        Score = findViewById(R.id.score);
        SharedPreferences sharedPreferences = getSharedPreferences("values", 0);
        HIGHSCORE = sharedPreferences.getInt("highscore", 0);
        HighScore.setText("HIGHSCORE: " + HIGHSCORE);

        if (finalScore != null) {
            Score.setText("SCORE: " + finalScore);

            if(Integer.parseInt(finalScore) > HIGHSCORE) {
                HighScore.setText("HIGHSCORE: " + finalScore);
                HIGHSCORE = Integer.parseInt(finalScore);
                SharedPreferences sharedPreferences2 = getSharedPreferences("values", 0);
                SharedPreferences.Editor edit = sharedPreferences2.edit();
                edit.putInt("highscore", HIGHSCORE);
                edit.apply();
            }

        }
        else
            Score.setText("SCORE: 0");


    }

    String finalScore;
    TextView Score;
    TextView HighScore;
    int HIGHSCORE = 0;
    TextView Info;
    ImageView CloseInfo;

    private void hideSystemUI() {
        View decorView = getWindow().getDecorView();
        decorView.setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE
                        // Set the content to appear under the system bars so that the
                        // content doesn't resize when the system bars hide and show.
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        // Hide the status bar
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
    }


    public void onPlayClick(View view) {
        startActivity(new Intent(MainActivity.this, playing.class));
    }

    public void infoClick(View view) {
        Info.setVisibility(View.VISIBLE);
        CloseInfo.setVisibility(View.VISIBLE);
        Info.setMovementMethod(new ScrollingMovementMethod());
    }

    public void closeClick(View view) {
        Info.setVisibility(View.INVISIBLE);
        CloseInfo.setVisibility(View.INVISIBLE);
    }
}