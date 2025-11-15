package org.example.builder;

import org.example.model.Exercise;
import org.example.model.WorkoutPlan;
import org.example.model.DifficultyLevel;
import java.util.ArrayList;
import java.util.List;

public class ConcreteWorkoutPlanBuilder implements WorkoutPlanBuilder {
    private String planName;
    private final List<Exercise> exercises;
    private DifficultyLevel difficultyLevel;

    public ConcreteWorkoutPlanBuilder() {
        this.exercises = new ArrayList<>();
        this.difficultyLevel = DifficultyLevel.BEGINNER; // Default difficulty
    }

    @Override
    public WorkoutPlanBuilder setPlanName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Plan name cannot be null or empty");
        }
        this.planName = name.trim();
        return this;
    }

    @Override
    public WorkoutPlanBuilder addExercise(Exercise exercise) {
        if (exercise == null) {
            throw new IllegalArgumentException("Exercise cannot be null");
        }
        this.exercises.add(exercise);
        return this;
    }

    @Override
    public WorkoutPlanBuilder addExercises(Iterable<Exercise> exercises) {
        if (exercises == null) {
            throw new IllegalArgumentException("Exercises collection cannot be null");
        }
        exercises.forEach(this::addExercise);
        return this;
    }

    @Override
    public WorkoutPlanBuilder setDifficulty(DifficultyLevel level) {
        if (level == null) {
            throw new IllegalArgumentException("Difficulty level cannot be null");
        }
        this.difficultyLevel = level;
        return this;
    }

    @Override
    public WorkoutPlanBuilder clearExercises() {
        this.exercises.clear();
        return this;
    }

    @Override
    public WorkoutPlan build() {
        validateBuilderState();
        return new WorkoutPlan(planName, new ArrayList<>(exercises), difficultyLevel);
    }

    private void validateBuilderState() {
        if (planName == null) {
            throw new IllegalStateException("Plan name must be set before building");
        }
        if (exercises.isEmpty()) {
            throw new IllegalStateException("Workout plan must contain at least one exercise");
        }
    }

    // Convenience method to get current exercise count
    public int getExerciseCount() {
        return exercises.size();
    }

    // Convenience method to get estimated total duration
    public int getEstimatedDuration() {
        return exercises.stream().mapToInt(Exercise::getDurationSeconds).sum();
    }
}