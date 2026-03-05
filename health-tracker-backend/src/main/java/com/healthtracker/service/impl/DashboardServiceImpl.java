package com.healthtracker.service.impl;

import com.healthtracker.model.Meal;
import com.healthtracker.repository.MealRepository;
import com.healthtracker.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final MealRepository mealRepository;

    private final String USER_ID = "demoUser";

    @Override
    public Map<String, Object> getTodaySummary() {

        List<Meal> meals =
                mealRepository.findByUserIdAndDate(USER_ID, LocalDate.now());

        int calories = 0;
        int protein = 0;
        int carbs = 0;
        int fat = 0;

        for (Meal meal : meals) {

            calories += meal.getCalories();
            protein += meal.getProtein();
            carbs += meal.getCarbs();
            fat += meal.getFat();
        }

        Map<String, Object> response = new HashMap<>();

        response.put("calories", calories);
        response.put("protein", protein);
        response.put("carbs", carbs);
        response.put("fat", fat);
        response.put("mealCount", meals.size());

        return response;
    }
}