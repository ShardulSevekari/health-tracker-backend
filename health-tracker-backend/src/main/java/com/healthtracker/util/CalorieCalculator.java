package com.healthtracker.util;

public class CalorieCalculator {

    public static int calculateCalories(int protein, int carbs, int fat) {

        return (protein * 4) + (carbs * 4) + (fat * 9);
    }
}