package com.healthtracker.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class MealResponseDTO {

    private String id;

    private String mealName;

    private int protein;

    private int carbs;

    private int fat;

    private int calories;

    private LocalDate date;
}