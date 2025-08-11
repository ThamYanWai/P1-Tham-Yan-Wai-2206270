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

public class MissingNumberActivity extends AppCompatActivity {
    TextView tvSequence, tvFeedback;
    Button btn1, btn2, btn3, btn4, btnNext;
    String level = "easy";
    int correctAnswer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_missing_number);

        tvSequence = findViewById(R.id.tvSequence);
        tvFeedback = findViewById(R.id.tvFeedback);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btnNext = findViewById(R.id.btnNext);

        // Back to home button
        Button btnBackHome = findViewById(R.id.btn_back_home);
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(MissingNumberActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        level = getIntent().getStringExtra("level");
        if (level == null) level = "easy";

        View.OnClickListener choose = v -> {
            Button b = (Button) v;
            int picked = Integer.parseInt(b.getText().toString());
            if (picked == correctAnswer) {
                tvFeedback.setText("Correct! 🎯");
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            } else {
                tvFeedback.setText("Try again. The right answer is " + correctAnswer);
            }
        };

        btn1.setOnClickListener(choose);
        btn2.setOnClickListener(choose);
        btn3.setOnClickListener(choose);
        btn4.setOnClickListener(choose);
        btnNext.setOnClickListener(v -> generateQuestion());

        generateQuestion();
    }

    private void generateQuestion() {
        tvFeedback.setText("");
        int min = 0;
        int max = level.equals("easy") ? 10 : 99;
        Random r = new Random();

        int length = 5; // sequence length
        int start = r.nextInt(max - length) + min;
        int missingIndex = r.nextInt(length);

        StringBuilder seq = new StringBuilder();
        for (int i = 0; i < length; i++) {
            if (i == missingIndex) {
                seq.append("?").append(" ");
                correctAnswer = start + i;
            } else {
                seq.append(start + i).append(" ");
            }
        }
        tvSequence.setText(seq.toString().trim());

        List<Integer> opts = GameEngine.generateNumericOptions(correctAnswer, min, max, 4);
        btn1.setText(String.valueOf(opts.get(0)));
        btn2.setText(String.valueOf(opts.get(1)));
        btn3.setText(String.valueOf(opts.get(2)));
        btn4.setText(String.valueOf(opts.get(3)));
    }
}