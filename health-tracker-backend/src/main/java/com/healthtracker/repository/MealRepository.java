package com.healthtracker.repository;

import com.healthtracker.model.Meal;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.healthtracker.dto.*;
import java.time.LocalDate;
import java.util.List;

public interface MealRepository extends MongoRepository<Meal, String> {

    List<MealResponseDTO> findByUserIdAndDate(String userId, LocalDate date);

}