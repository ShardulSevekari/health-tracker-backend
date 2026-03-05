package com.healthtracker.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MealRequestDTO {

    @NotBlank(message = "Meal name cannot be empty")
    @Size(min = 2, max = 50, message = "Meal name must be between 2 and 50 characters")
    private String mealName;

    @Min(value = 0, message = "Protein cannot be negative")
    @Max(value = 500, message = "Protein value unrealistic")
    private int protein;

    @Min(value = 0, message = "Carbs cannot be negative")
    @Max(value = 1000, message = "Carbs value unrealistic")
    private int carbs;

    @Min(value = 0, message = "Fat cannot be negative")
    @Max(value = 200, message = "Fat value unrealistic")
    private int fat;
}