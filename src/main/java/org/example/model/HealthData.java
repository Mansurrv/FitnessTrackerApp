package org.example.model;

import java.time.LocalDateTime;

public class HealthData {
    private int heartRate;
    private int steps;
    private int caloriesBurned;
    private LocalDateTime timestamp;

    private HealthData(int heartRate, int steps, int caloriesBurned, LocalDateTime timestamp) {
        this.heartRate = heartRate;
        this.steps = steps;
        this.caloriesBurned = caloriesBurned;
        this.timestamp = timestamp;
    }

    public void setValues(int heartRate, int steps, int caloriesBurned, LocalDateTime timestamp) {
        this.heartRate = heartRate;
        this.steps = steps;
        this.caloriesBurned = caloriesBurned;
        this.timestamp = timestamp;
    }

    public static HealthData create(int heartRate, int steps, int caloriesBurned) {
        return new HealthData(heartRate, steps, caloriesBurned, LocalDateTime.now());
    }

    public static HealthData createWithTimestamp(int heartRate, int steps, int caloriesBurned, LocalDateTime timestamp) {
        return new HealthData(heartRate, steps, caloriesBurned, timestamp);
    }

    public int getHeartRate() {
        return heartRate;
    }
    public int getSteps() {
        return steps;
    }
    public int getCaloriesBurned() {
        return caloriesBurned;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public HealthData withHeartRate(int newHeartRate) {
        return new HealthData(newHeartRate, steps, caloriesBurned, LocalDateTime.now());
    }

    public HealthData withSteps(int newSteps) {
        return new HealthData(heartRate, steps, caloriesBurned, LocalDateTime.now());
    }

    @Override
    public String toString() {
        return String.format("HealthData{heartRate=%d, steps=%d, caloriesBurned=%d, timestamp=%s}",
                heartRate, steps, caloriesBurned, timestamp);
    }
}
