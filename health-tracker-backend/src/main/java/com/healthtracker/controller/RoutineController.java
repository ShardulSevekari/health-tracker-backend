package com.healthtracker.controller;

import com.healthtracker.model.WorkoutRoutine;
import com.healthtracker.service.RoutineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routines")
@RequiredArgsConstructor
public class RoutineController {

    private final RoutineService routineService;

    @PostMapping
    public WorkoutRoutine createRoutine(@RequestBody WorkoutRoutine routine) {
        return routineService.createRoutine(routine);
    }

    @GetMapping
    public List<WorkoutRoutine> getUserRoutines() {
        return routineService.getUserRoutines();
    }

    @PutMapping("/{id}")
    public WorkoutRoutine updateRoutine(
            @PathVariable String id,
            @RequestBody WorkoutRoutine routine) {

        return routineService.updateRoutine(id, routine);
    }

    @DeleteMapping("/{id}")
    public void deleteRoutine(@PathVariable String id) {
        routineService.deleteRoutine(id);
    }
}