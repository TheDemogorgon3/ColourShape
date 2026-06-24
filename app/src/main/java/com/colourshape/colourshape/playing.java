package com.colourshape.colourshape;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.snackbar.Snackbar;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class playing extends AppCompatActivity {
    Timer timer;
    int count = 20;
    Thread thread;
    ConstraintLayout back;
    int prevNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Random posNum = new Random();
        int PosNum = posNum.nextInt(6) + 1;
        prevNum = 0;

        switch (PosNum) {
            case 1: setContentView(R.layout.activity_playing);
                break;

            case 2: setContentView(R.layout.activity_playing2);
                break;

            case 3: setContentView(R.layout.activity_playing3);
                break;

            case 4: setContentView(R.layout.activity_playing4);
                break;

            case 5: setContentView(R.layout.activity_playing5);
                break;

            case 6: setContentView(R.layout.activity_playing6);
                break;
        }

        back = findViewById(R.id.back);

        Minus2 = findViewById(R.id.minus2);
        Plus2 = findViewById(R.id.plus2);
        hideSystemUI();
        Score = findViewById(R.id.score);

        final TextView Time = findViewById(R.id.time);

        thread = new Thread() {
            @Override
            public void run() {
                while (!isInterrupted()) {
                    try {
                        Thread.sleep(1000);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                count--;
                                if (count < 0) {
                                    Time.setText("" + 0);
                                } else {
                                    Time.setText(String.valueOf(count));
                                }

                                if ((count == 15 && c >= 5) || (count == 10 && c >= 10) || (count == 5 && c >= 15)) {
                                    c += 2;
                                    Score.setText("" + c);
                                    Plus2.setVisibility(View.VISIBLE);
                                    t = new Timer();
                                    t.schedule(new TimerTask() {

                                        @Override
                                        public void run() {
                                            Plus2.setVisibility(View.INVISIBLE);
                                        }
                                    }, 1000);
                                }
                            }
                        });

                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        thread.start();

        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                finalScore = Score.getText().toString();
                final Intent intent = new Intent(playing.this, MainActivity.class);
                intent.putExtra("FinalScore", finalScore);
                startActivity(intent);
                timer.cancel();
                finish();
            }
            }, 20000);

        task();

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (object.equals("Blue")) {
                    task();
                    c++;
                    Score.setText("" + c);
                } else {
                    c -= 2;
                    Score.setText("" + c);
                    Minus2.setVisibility(View.VISIBLE);
                    t = new Timer();
                    t.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Minus2.setVisibility(View.INVISIBLE);
                                }
                            });
                        }
                    }, 1000);
                }
            }
        });
    }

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

    String object = "Error";
    TextView Score;
    int c = 0;
    String finalScore = "0";
    TextView Minus2;
    TextView Plus2;
    Timer t;
    TextView task;

    public void task() {
        task = findViewById(R.id.task);
        Random number = new Random();
        int num = prevNum;
        while (num == prevNum) {
            num = number.nextInt(7) + 1;
        }
        prevNum = num;
        switch (num) {
            case 1:
                object = "Red";
                break;
            case 2:
                object = "Green";
                break;
            case 3:
                object = "Yellow";
                break;
            case 4:
                object = "the Circle";
                break;
            case 5:
                object = "the Triangle";
                break;
            case 6:
                object = "the Square";
                break;
            case 7:
                object = "Blue";
                break;
        }
        task.setText("Click on " + object);
    }



    public void circleClick(View view) {
        if (object.equals("the Circle") || object.equals("Red")) {
            task();
            c++;
            Score.setText("" + c);
        } else {
            c -= 2;
            Score.setText("" + c);
            Minus2.setVisibility(View.VISIBLE);
            t = new Timer();
            t.schedule(new TimerTask() {

                @Override
                public void run() {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Minus2.setVisibility(View.INVISIBLE);
                        }
                    });
                }
            }, 1000);
        }
    }

    public void squareClick(View view) {
        if (object.equals("the Square") || object.equals("Yellow")) {
            task();
            c++;
            Score.setText("" + c);
        } else {
            c -= 2;
            Score.setText("" + c);
            Minus2.setVisibility(View.VISIBLE);
            t = new Timer();
            t.schedule(new TimerTask() {

                @Override
                public void run() {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Minus2.setVisibility(View.INVISIBLE);
                        }
                    });
                }
            }, 1000);
        }
    }

    public void triangleClick(View view) {
        if (object.equals("the Triangle") || object.equals("Green")) {
            task();
            c++;
            Score.setText("" + c);
        } else {
            c -= 2;
            Score.setText("" + c);
            Minus2.setVisibility(View.VISIBLE);
            t = new Timer();
            t.schedule(new TimerTask() {

                @Override
                public void run() {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Minus2.setVisibility(View.INVISIBLE);
                        }
                    });
                }
            }, 1000);
        }
    }


    @Override
    public void onBackPressed() {
        Snackbar snackbar = Snackbar.make(findViewById(android.R.id.content), "You cannot go back at this stage", Snackbar.LENGTH_SHORT);
        View snackView = snackbar.getView();
        snackView.setBackgroundColor(Color.parseColor("#000000"));
        TextView textView = snackView.findViewById(R.id.snackbar_text);
        textView.setTextColor(Color.WHITE);
        snackbar.show();
    }
}