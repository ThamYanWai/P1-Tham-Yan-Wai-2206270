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

public class NumberRecognitionActivity extends AppCompatActivity {
    TextView tvNumber, tvFeedback;
    Button btnA, btnB, btnC, btnD, btnNext;
    String level = "easy";
    int correctNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_number_recognition);

        tvNumber = findViewById(R.id.tvNumber);
        tvFeedback = findViewById(R.id.tvFeedback);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);
        btnNext = findViewById(R.id.btnNext);

        // Back to home button
        Button btnBackHome = findViewById(R.id.btn_back_home);
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(NumberRecognitionActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        level = getIntent().getStringExtra("level");
        if (level == null) level = "easy";

        View.OnClickListener choose = v -> {
            Button b = (Button) v;
            String picked = b.getText().toString().trim().toLowerCase();
            String correctWord = GameEngine.numberToWords(correctNumber).toLowerCase();
            if (picked.equals(correctWord)) {
                tvFeedback.setText("Correct! 🎉");
                Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show();
            } else {
                tvFeedback.setText("Try again. It's '" + correctWord + "'");
            }
        };

        btnA.setOnClickListener(choose);
        btnB.setOnClickListener(choose);
        btnC.setOnClickListener(choose);
        btnD.setOnClickListener(choose);
        btnNext.setOnClickListener(v -> generateQuestion());

        generateQuestion();
    }

    private void generateQuestion() {
        tvFeedback.setText("");
        int min = 0;
        int max = level.equals("easy") ? 10 : 99;
        Random r = new Random();
        correctNumber = r.nextInt(max - min + 1) + min;

        tvNumber.setText(String.valueOf(correctNumber));

        // generate numeric distractors then convert to words
        List<Integer> opts = GameEngine.generateNumericOptions(correctNumber, min, max, 4);
        btnA.setText(GameEngine.numberToWords(opts.get(0)));
        btnB.setText(GameEngine.numberToWords(opts.get(1)));
        btnC.setText(GameEngine.numberToWords(opts.get(2)));
        btnD.setText(GameEngine.numberToWords(opts.get(3)));
    }
}