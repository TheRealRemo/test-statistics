package com.pluralsight;

import java.util.Arrays;

public class TestStatisticsApp {
    public static void main(String[] args) {
        int[] testScores = {70, 77, 80, 55, 83, 90, 96, 59, 76, 65};
        int sum = 0;

        for(int scores: testScores){
        sum += scores;
        }
        double average = (double) sum / testScores.length;
        System.out.println("Average score: " + average);
    }
}
