package org.example.factory;

import org.example.model.Exercise;
import org.example.model.ExerciseType;
import java.util.Map;

public class ConcreteExerciseFactory implements ExerciseFactory {

    @Override
    public Exercise createExercise(String type, Map<String, Object> properties) {
        validateProperties(properties);

        return switch (type.toLowerCase()) {
            case "cardio" -> createCardioExercise(properties);
            case "strength" -> createStrengthExercise(properties);
            case "flexibility" -> createFlexibilityExercise(properties);
            default -> throw new IllegalArgumentException("Unknown exercise type: " + type);
        };
    }

    private Exercise createCardioExercise(Map<String, Object> properties) {
        return Exercise.builder()
                .name((String) properties.get("name"))
                .description((String) properties.getOrDefault("description", "Cardio exercise"))
                .targetMuscleGroup((String) properties.getOrDefault("targetMuscleGroup", "Cardiovascular System"))
                .durationSeconds((Integer) properties.get("duration"))
                .repetition(0)
                .type(ExerciseType.CARDIO)
                .build();
    }

    private Exercise createStrengthExercise(Map<String, Object> properties) {
        return Exercise.builder()
                .name((String) properties.get("name"))
                .description((String) properties.getOrDefault("description", "Strength training exercise"))
                .targetMuscleGroup((String) properties.get("targetMuscleGroup"))
                .durationSeconds((Integer) properties.getOrDefault("duration", 0))
                .repetition((Integer) properties.get("repetitions"))
                .type(ExerciseType.STRENGTH)
                .build();
    }

    private Exercise createFlexibilityExercise(Map<String, Object> properties) {
        return Exercise.builder()
                .name((String) properties.get("name"))
                .description((String) properties.getOrDefault("description", "Flexibility exercise"))
                .targetMuscleGroup((String) properties.get("targetMuscleGroup"))
                .durationSeconds((Integer) properties.get("duration"))
                .repetition((Integer) properties.getOrDefault("repetitions", 0))
                .type(ExerciseType.FLEXIBILITY)
                .build();
    }

    private void validateProperties(Map<String, Object> properties) {
        if (properties == null || properties.isEmpty()) {
            throw new IllegalArgumentException("Properties cannot be null or empty");
        }
        if (!properties.containsKey("name")) {
            throw new IllegalArgumentException("Exercise name is required");
        }
    }

    public static Exercise createRunningExercise(int durationMinutes) {
        return new ConcreteExerciseFactory().createExercise("cardio",
                Map.of("name", "Running", "duration", durationMinutes * 60));
    }

    public static Exercise createPushUpExercise(int repetitions) {
        return new ConcreteExerciseFactory().createExercise("strength",
                Map.of("name", "Push Up", "targetMuscleGroup", "Chest, Triceps", "repetitions", repetitions));
    }
}