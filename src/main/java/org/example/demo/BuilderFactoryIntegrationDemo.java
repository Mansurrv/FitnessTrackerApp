package org.example.demo;

import org.example.builder.ConcreteWorkoutPlanBuilder;
import org.example.builder.WorkoutPlanDirector;
import org.example.factory.ConcreteExerciseFactory;
import org.example.model.WorkoutPlan;
import java.util.Map;

public class BuilderFactoryIntegrationDemo {
    public static void main(String[] args) {
        // Initialize components
        ConcreteExerciseFactory exerciseFactory = new ConcreteExerciseFactory();
        ConcreteWorkoutPlanBuilder builder = new ConcreteWorkoutPlanBuilder();
        WorkoutPlanDirector director = new WorkoutPlanDirector(builder, exerciseFactory);

        // Demo 1: Using Director for predefined workouts
        System.out.println("=== DEMO 1: Using Director ===");
        director.constructQuickWorkout();
        WorkoutPlan quickWorkout = builder.build();
        printWorkoutPlan(quickWorkout);

        // Demo 2: Manual builder usage with factory
        System.out.println("\n=== DEMO 2: Manual Builder with Factory ===");
        WorkoutPlan customWorkout = new ConcreteWorkoutPlanBuilder()
                .setPlanName("Custom Full Body Workout")
                .addExercise(exerciseFactory.createExercise("strength",
                        Map.of("name", "Bench Press", "targetMuscleGroup", "Chest", "repetitions", 10)))
                .addExercise(exerciseFactory.createExercise("cardio",
                        Map.of("name", "Cycling", "duration", 600))) // 10 minutes
                .addExercise(ConcreteExerciseFactory.createPushUpExercise(15))
                .build();
        printWorkoutPlan(customWorkout);

        // Demo 3: Factory standalone usage
        System.out.println("\n=== DEMO 3: Factory Standalone ===");
        var runningExercise = ConcreteExerciseFactory.createRunningExercise(5);
        var pushUpExercise = ConcreteExerciseFactory.createPushUpExercise(20);
        System.out.println("Created: " + runningExercise.getName());
        System.out.println("Created: " + pushUpExercise.getName());
    }

    private static void printWorkoutPlan(WorkoutPlan plan) {
        System.out.println("Workout Plan: " + plan.getPlanName());
        System.out.println("Difficulty: " + plan.getDifficultyLevel());
        System.out.println("Total Duration: " + plan.getTotalDuration() + " seconds");
        System.out.println("Exercises:");
        plan.getExercises().forEach(exercise ->
                System.out.println("  - " + exercise.getName() + " (" + exercise.getType() + ")")
        );
    }
}