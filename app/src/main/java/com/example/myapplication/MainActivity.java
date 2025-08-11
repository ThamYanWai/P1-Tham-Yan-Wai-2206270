package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    RadioGroup rgLevel;
    Button btnCounting, btnNumberRecog, btnMissing;
    String level = "easy"; // default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rgLevel = findViewById(R.id.rgLevel);
        btnCounting = findViewById(R.id.btnCounting);
        btnNumberRecog = findViewById(R.id.btnNumberRecog);
        btnMissing = findViewById(R.id.btnMissing);

        // default select easy
        rgLevel.check(R.id.rbEasy);
        rgLevel.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbEasy) level = "easy";
            else level = "hard";
        });

        View.OnClickListener goTopic = v -> {
            Intent i = null;
            if (v.getId() == R.id.btnCounting) i = new Intent(this, CountingActivity.class);
            else if (v.getId() == R.id.btnNumberRecog) i = new Intent(this, NumberRecognitionActivity.class);
            else if (v.getId() == R.id.btnMissing) i = new Intent(this, MissingNumberActivity.class);

            if (i != null) {
                i.putExtra("level", level);
                startActivity(i);
            }
        };

        btnCounting.setOnClickListener(goTopic);
        btnNumberRecog.setOnClickListener(goTopic);
        btnMissing.setOnClickListener(goTopic);
    }
}