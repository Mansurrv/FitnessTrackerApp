package org.example.builder;

import org.example.model.Exercise;
import org.example.model.WorkoutPlan;
import org.example.model.DifficultyLevel;

public interface WorkoutPlanBuilder {
    WorkoutPlanBuilder setPlanName(String name);
    WorkoutPlanBuilder addExercise(Exercise exercise);
    WorkoutPlanBuilder setDifficulty(DifficultyLevel level);
    WorkoutPlanBuilder addExercises(Iterable<Exercise> exercises);
    WorkoutPlanBuilder clearExercises();
    WorkoutPlan build();
}