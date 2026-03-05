package com.healthtracker.service.impl;

import com.healthtracker.model.WorkoutLog;
import com.healthtracker.repository.WorkoutLogRepository;
import com.healthtracker.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutServiceImpl implements WorkoutService {

    private final WorkoutLogRepository workoutLogRepository;

    private final String USER_ID = "demoUser";

    @Override
    public WorkoutLog logWorkout(WorkoutLog workoutLog) {

        workoutLog.setUserId(USER_ID);
        workoutLog.setDate(LocalDate.now());

        return workoutLogRepository.save(workoutLog);
    }

    @Override
    public List<WorkoutLog> getWorkoutsByDate(LocalDate date) {

        return workoutLogRepository.findByUserIdAndDate(USER_ID, date);
    }
}