package com.healthtracker.service.impl;

import com.healthtracker.model.Meal;
import com.healthtracker.repository.MealRepository;
import com.healthtracker.service.MealService;
import com.healthtracker.util.CalorieCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.healthtracker.dto.MealRequestDTO;
import com.healthtracker.dto.MealResponseDTO;
import java.time.LocalDate;
import java.util.List;
import com.healthtracker.exception.ResourceNotFoundException;
@Service
@RequiredArgsConstructor
public class MealServiceImpl implements MealService {

    private final MealRepository mealRepository;

    private final String USER_ID = "Shardul";

    @Override
    public MealResponseDTO addMeal(MealRequestDTO request) {

        Meal meal = new Meal();

        meal.setMealName(request.getMealName());
        meal.setProtein(request.getProtein());
        meal.setCarbs(request.getCarbs());
        meal.setFat(request.getFat());

        int calories = CalorieCalculator.calculateCalories(request.getProtein(),
                        request.getCarbs(),
                        request.getFat());

        meal.setCalories(calories);
        meal.setUserId(USER_ID);
        meal.setDate(LocalDate.now());

        Meal savedMeal = mealRepository.save(meal);

        return convertToDTO(savedMeal);
    }

    @Override
    public List<MealResponseDTO> getTodayMeals() {

        return mealRepository.findByUserIdAndDate(USER_ID, LocalDate.now());
    }

    @Override
    public void deleteMeal(String id) {

        mealRepository.deleteById(id);
    }

    @Override
    public MealResponseDTO updateMeal(String id, MealRequestDTO request) {

        Meal meal = mealRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Meal not found"));

        meal.setMealName(request.getMealName());
        meal.setProtein(request.getProtein());
        meal.setCarbs(request.getCarbs());
        meal.setFat(request.getFat());

        int calories =CalorieCalculator.calculateCalories(request.getProtein(),
                request.getCarbs(),
                request.getFat());

        meal.setCalories(calories);

        Meal updatedMeal = mealRepository.save(meal);

        return convertToDTO(updatedMeal);
    }

    private MealResponseDTO convertToDTO(Meal meal) {

        MealResponseDTO dto = new MealResponseDTO();

        dto.setId(meal.getId());
        dto.setMealName(meal.getMealName());
        dto.setProtein(meal.getProtein());
        dto.setCarbs(meal.getCarbs());
        dto.setFat(meal.getFat());
        dto.setCalories(meal.getCalories());
        dto.setDate(meal.getDate());

        return dto;
    }
}