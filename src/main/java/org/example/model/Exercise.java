package org.example.model;

public class Exercise {
    private String name;
    private String description;
    private String targetMuscleGroup;
    private int durationSeconds;
    private int repetition;
    private ExerciseType type;

    private Exercise(String name, String description, String targetMuscleGroup, int durationSeconds, int repetition, ExerciseType type) {
        this.name = name;
        this.description = description;
        this.targetMuscleGroup = targetMuscleGroup;
        this.durationSeconds = durationSeconds;
        this.repetition = repetition;
        this.type = type;
    }

    public void setValues() {
        this.name = name;
        this.description = description;
        this.targetMuscleGroup = targetMuscleGroup;
        this.durationSeconds = durationSeconds;
        this.repetition = repetition;
        this.type = type;
    }

    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public String getTargetMuscleGroup() {
        return targetMuscleGroup;
    }
    public int getDurationSeconds() {
        return durationSeconds;
    }
    public int getRepetition() {
        return repetition;
    }
    public ExerciseType getType() {
        return type;
    }

    public static ExerciseBuilder builder() {
        return new ExerciseBuilder();
    }

    public static class ExerciseBuilder {
        private String name;
        private String description;
        private String targetMuscleGroup;
        private int durationSeconds;
        private int repetition;
        private ExerciseType type;

        public ExerciseBuilder name(String name) {
            this.name = name;
            return this;
        }
        public ExerciseBuilder description(String description) {
            this.description = description;
            return this;
        }
        public ExerciseBuilder targetMuscleGroup(String targetMuscleGroup) {
            this.targetMuscleGroup = targetMuscleGroup;
            return this;
        }
        public ExerciseBuilder durationSeconds(int durationSeconds) {
            this.durationSeconds = durationSeconds;
            return this;
        }
        public ExerciseBuilder repetition(int repetition) {
            this.repetition = repetition;
            return this;
        }
        public ExerciseBuilder type(ExerciseType type) {
            this.type = type;
            return this;
        }

        public Exercise build() {
            return new Exercise(name, description, targetMuscleGroup, durationSeconds, repetition, type);
        }

    }
}
