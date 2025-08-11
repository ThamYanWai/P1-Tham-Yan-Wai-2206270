package com.example.myapplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class GameEngine {

    public static List<Integer> generateNumericOptions(int correct, int min, int max, int total) {
        List<Integer> options = new ArrayList<>();
        options.add(correct);
        Random r = new Random();
        while (options.size() < total) {
            int num = r.nextInt(max - min + 1) + min;
            if (!options.contains(num)) {
                options.add(num);
            }
        }
        Collections.shuffle(options);
        return options;
    }

    public static String numberToWords(int num) {
        String[] units = {
                "zero","one","two","three","four","five","six","seven","eight","nine","ten",
                "eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen"
        };
        String[] tens = {
                "","","twenty","thirty","forty","fifty","sixty","seventy","eighty","ninety"
        };

        if (num < 20) return units[num];
        if (num < 100) {
            int t = num / 10;
            int u = num % 10;
            return tens[t] + (u > 0 ? "-" + units[u] : "");
        }
        return String.valueOf(num); // fallback
    }
}
