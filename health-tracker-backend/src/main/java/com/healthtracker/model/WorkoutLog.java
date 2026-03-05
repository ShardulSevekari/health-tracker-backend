package com.healthtracker.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "workout_logs")
public class WorkoutLog {

    @Id
    private String id;

    private String userId;

    private String routineId;

    private LocalDate date;

    private List<WorkoutExercise> exercises;
}