package com.healthtracker.service.impl;

import com.healthtracker.model.WorkoutRoutine;
import com.healthtracker.repository.RoutineRepository;
import com.healthtracker.service.RoutineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoutineServiceImpl implements RoutineService {

    private final RoutineRepository routineRepository;

    private final String USER_ID = "demoUser";

    @Override
    public WorkoutRoutine createRoutine(WorkoutRoutine routine) {

        routine.setUserId(USER_ID);
        return routineRepository.save(routine);
    }

    @Override
    public List<WorkoutRoutine> getUserRoutines() {

        return routineRepository.findByUserId(USER_ID);
    }

    @Override
    public void deleteRoutine(String id) {

        routineRepository.deleteById(id);
    }

    @Override
    public WorkoutRoutine updateRoutine(String id, WorkoutRoutine updated) {

        WorkoutRoutine routine =
                routineRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Routine not found"));

        routine.setRoutineName(updated.getRoutineName());
        routine.setExercises(updated.getExercises());

        return routineRepository.save(routine);
    }
}