package com.healthtracker.controller;

import com.healthtracker.model.Meal;
import com.healthtracker.service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    @PostMapping
    public Meal addMeal(@RequestBody Meal meal) {

        return mealService.addMeal(meal);
    }

    @GetMapping("/today")
    public List<Meal> getTodayMeals() {

        return mealService.getTodayMeals();
    }

    @PutMapping("/{id}")
    public Meal updateMeal(
            @PathVariable String id,
            @RequestBody Meal meal) {

        return mealService.updateMeal(id, meal);
    }

    @DeleteMapping("/{id}")
    public void deleteMeal(@PathVariable String id) {

        mealService.deleteMeal(id);
    }
}