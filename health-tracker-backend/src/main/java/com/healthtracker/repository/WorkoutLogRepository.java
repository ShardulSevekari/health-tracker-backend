package com.healthtracker.repository;

import com.healthtracker.model.WorkoutLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface WorkoutLogRepository extends MongoRepository<WorkoutLog, String> {

    List<WorkoutLog> findByUserIdAndDate(String userId, LocalDate date);

}