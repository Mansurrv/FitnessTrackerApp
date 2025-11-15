package org.example.model;

import java.util.List;

public class WorkoutPlan {
    private String planName;
    private List<Exercise> exercises;
    private int totalDuration;
    private DifficultyLevel difficultyLevel;

    public WorkoutPlan(String planName, List<Exercise> exercises, DifficultyLevel difficultyLevel) {
        this.planName = planName;
        this.exercises = exercises;
        this.totalDuration = calculateTotalDuration(exercises);
        this.difficultyLevel = difficultyLevel;
    }

    public void setValues(String planName, List<Exercise> exercises, int totalDuration, DifficultyLevel difficultyLevel) {
        this.planName = planName;
        this.exercises = exercises;
        this.totalDuration = totalDuration;
        this.difficultyLevel = difficultyLevel;
    }

    private int calculateTotalDuration(List<Exercise> exercises) {
        return exercises.stream()
                .mapToInt(Exercise::getDurationSeconds)
                .sum();
    }

    public String getPlanName() {
        return planName;
    }
    public List<Exercise> getExercises() {
        return exercises;
    }
    public int getTotalDuration() {
        return totalDuration;
    }
    public DifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public static WorkoutPlanBuilder builder() {
        return new WorkoutPlanBuilder();
    }

    public static class WorkoutPlanBuilder {

    }
}
