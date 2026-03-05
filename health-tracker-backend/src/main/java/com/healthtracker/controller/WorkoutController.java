package com.healthtracker.controller;

import com.healthtracker.model.WorkoutLog;
import com.healthtracker.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping
    public WorkoutLog logWorkout(@RequestBody WorkoutLog workoutLog) {
        return workoutService.logWorkout(workoutLog);
    }

    @GetMapping("/{date}")
    public List<WorkoutLog> getWorkouts(@PathVariable String date) {

        return workoutService.getWorkoutsByDate(LocalDate.parse(date));
    }
}