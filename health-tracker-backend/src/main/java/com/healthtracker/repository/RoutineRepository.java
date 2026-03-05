package com.healthtracker.repository;

import com.healthtracker.model.WorkoutRoutine;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RoutineRepository extends MongoRepository<WorkoutRoutine, String> {

    List<WorkoutRoutine> findByUserId(String userId);

}