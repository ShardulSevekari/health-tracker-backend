package com.healthtracker.service;

import com.healthtracker.dto.MealRequestDTO;
import com.healthtracker.dto.MealResponseDTO;

import java.util.List;

public interface MealService {

    MealResponseDTO addMeal(MealRequestDTO mealRequest);

    List<MealResponseDTO> getTodayMeals();

    MealResponseDTO updateMeal(String id, MealRequestDTO mealRequest);

    void deleteMeal(String id);
}