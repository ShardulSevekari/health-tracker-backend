package com.healthtracker.service;

import com.healthtracker.model.WorkoutLog;

import java.time.LocalDate;
import java.util.List;

public interface WorkoutService {

    WorkoutLog logWorkout(WorkoutLog workoutLog);

    List<WorkoutLog> getWorkoutsByDate(LocalDate date);
}