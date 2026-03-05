package com.healthtracker.service;

import com.healthtracker.model.WorkoutRoutine;

import java.util.List;

public interface RoutineService {

    WorkoutRoutine createRoutine(WorkoutRoutine routine);

    List<WorkoutRoutine> getUserRoutines();

    void deleteRoutine(String id);

    WorkoutRoutine updateRoutine(String id, WorkoutRoutine routine);
}