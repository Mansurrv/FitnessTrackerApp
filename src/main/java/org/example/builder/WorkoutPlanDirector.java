package org.example.builder;

import org.example.factory.ConcreteExerciseFactory;
import org.example.model.DifficultyLevel;
import java.util.Map;

public class WorkoutPlanDirector {
    private final WorkoutPlanBuilder builder;
    private final ConcreteExerciseFactory exerciseFactory;

    public WorkoutPlanDirector(WorkoutPlanBuilder builder, ConcreteExerciseFactory exerciseFactory) {
        this.builder = builder;
        this.exerciseFactory = exerciseFactory;
    }

    public void constructQuickWorkout() {
        builder.setPlanName("Quick 15-Minute Workout")
                .setDifficulty(DifficultyLevel.BEGINNER)
                .clearExercises();

        // Add exercises using factory
        builder.addExercise(exerciseFactory.createExercise("cardio",
                        Map.of("name", "Jumping Jacks", "duration", 180))) // 3 minutes
                .addExercise(exerciseFactory.createExercise("strength",
                        Map.of("name", "Bodyweight Squats", "targetMuscleGroup", "Legs", "repetitions", 15)))
                .addExercise(exerciseFactory.createExercise("strength",
                        Map.of("name", "Push Ups", "targetMuscleGroup", "Chest", "repetitions", 10)))
                .addExercise(exerciseFactory.createExercise("cardio",
                        Map.of("name", "High Knees", "duration", 180))); // 3 minutes
    }

    public void constructIntenseWorkout() {
        builder.setPlanName("Intense 45-Minute Workout")
                .setDifficulty(DifficultyLevel.ADVANCED)
                .clearExercises();

        // Add more challenging exercises
        builder.addExercise(ConcreteExerciseFactory.createRunningExercise(10)) // 10 minutes running
                .addExercise(exerciseFactory.createExercise("strength",
                        Map.of("name", "Pull Ups", "targetMuscleGroup", "Back, Biceps", "repetitions", 12)))
                .addExercise(exerciseFactory.createExercise("strength",
                        Map.of("name", "Deadlifts", "targetMuscleGroup", "Full Body", "repetitions", 8)))
                .addExercise(ConcreteExerciseFactory.createRunningExercise(5)); // 5 minutes running
    }
}