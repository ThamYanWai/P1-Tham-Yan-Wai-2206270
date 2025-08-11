package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Random;

public class CountingActivity extends AppCompatActivity {
    TextView tvObjects, tvFeedback;
    Button btnOption1, btnOption2, btnOption3, btnOption4, btnNext;
    String level = "easy";
    int correctAnswer = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counting);

        tvObjects = findViewById(R.id.tvObjects);
        tvFeedback = findViewById(R.id.tvFeedback);
        btnOption1 = findViewById(R.id.btnOption1);
        btnOption2 = findViewById(R.id.btnOption2);
        btnOption3 = findViewById(R.id.btnOption3);
        btnOption4 = findViewById(R.id.btnOption4);
        btnNext = findViewById(R.id.btnNext);

        // Back to home button
        Button btnBackHome = findViewById(R.id.btn_back_home);
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(CountingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        level = getIntent().getStringExtra("level");
        if (level == null) level = "easy";

        View.OnClickListener choose = v -> {
            Button b = (Button) v;
            int picked = Integer.parseInt(b.getText().toString());
            if (picked == correctAnswer) {
                tvFeedback.setText("Correct! 😊");
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            } else {
                tvFeedback.setText("Try again. The right answer is " + correctAnswer);
            }
        };

        btnOption1.setOnClickListener(choose);
        btnOption2.setOnClickListener(choose);
        btnOption3.setOnClickListener(choose);
        btnOption4.setOnClickListener(choose);
        btnNext.setOnClickListener(v -> generateQuestion());

        generateQuestion();
    }


    private void generateQuestion() {
        tvFeedback.setText("");
        int min = 0;
        int max = level.equals("easy") ? 10 : 99;
        Random r = new Random();
        correctAnswer = r.nextInt(max - min + 1) + min;

        // Build emoji objects (10 per line for readability)
        String emoji = "\uD83C\uDF4E"; // apple
        StringBuilder sb = new StringBuilder();
        if (correctAnswer == 0) {
            sb.append("(no apples)\n");
        } else {
            for (int i = 0; i < correctAnswer; i++) {
                sb.append(emoji).append(" ");
                if ((i + 1) % 10 == 0) sb.append("\n");
            }
        }
        tvObjects.setText(sb.toString());

        // options
        List<Integer> opts = GameEngine.generateNumericOptions(correctAnswer, min, max, 4);
        btnOption1.setText(String.valueOf(opts.get(0)));
        btnOption2.setText(String.valueOf(opts.get(1)));
        btnOption3.setText(String.valueOf(opts.get(2)));
        btnOption4.setText(String.valueOf(opts.get(3)));
    }
}