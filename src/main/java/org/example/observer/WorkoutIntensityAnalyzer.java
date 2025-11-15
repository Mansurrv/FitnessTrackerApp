package org.example.observer;

import org.example.model.HealthData;

public class WorkoutIntensityAnalyzer implements HealthDataObserver {
    private static final String OBSERVER_NAME = "Workout Intensity Analyzer";
    private static final int TARGET_ZONE_LOW = 110;
    private static final int TARGET_ZONE_HIGH = 150;

    private int readingCount = 0;
    private int timeInTargetZone = 0;
    private HealthData previousData;

    @Override
    public void update(HealthData healthData) {
        if (healthData == null) return;

        readingCount++;
        analyzeWorkoutIntensity(healthData);
        previousData = healthData;
    }

    @Override
    public String getObserverName() {
        return OBSERVER_NAME;
    }

    private void analyzeWorkoutIntensity(HealthData healthData) {
        int heartRate = healthData.getHeartRate();
        String intensityLevel = getIntensityLevel(heartRate);
        String recommendation = getWorkoutRecommendation(heartRate);

        if (isInTargetZone(heartRate)) {
            timeInTargetZone++;
        }

        System.out.println("\n💪 WORKOUT INTENSITY ANALYZER:");
        System.out.println("   Intensity: " + intensityLevel);
        System.out.println("   Heart Rate: " + heartRate + " bpm");
        System.out.println("   Target Zone: " + TARGET_ZONE_LOW + "-" + TARGET_ZONE_HIGH + " bpm");
        System.out.println("   Time in Zone: " + timeInTargetZone + " readings");
        System.out.println("   Recommendation: " + recommendation);
        System.out.println("   Total Readings: " + readingCount);
    }

    private String getIntensityLevel(int heartRate) {
        if (heartRate < 80) return "💤 Very Light";
        else if (heartRate < 110) return "🚶 Light";
        else if (heartRate < 140) return "🏃 Moderate";
        else if (heartRate < 170) return "🔥 Vigorous";
        else return "⚡ Extreme";
    }

    private String getWorkoutRecommendation(int heartRate) {
        if (heartRate < TARGET_ZONE_LOW) {
            return "Increase intensity to reach target zone";
        } else if (heartRate > TARGET_ZONE_HIGH) {
            return "Consider slowing down, heart rate is high";
        } else {
            return "Perfect! Maintain current intensity";
        }
    }

    private boolean isInTargetZone(int heartRate) {
        return heartRate >= TARGET_ZONE_LOW && heartRate <= TARGET_ZONE_HIGH;
    }

    public double getTargetZonePercentage() {
        return readingCount == 0 ? 0 : (double) timeInTargetZone / readingCount * 100;
    }

    public int getReadingCount() {
        return readingCount;
    }

    public int getTimeInTargetZone() {
        return timeInTargetZone;
    }

    public void resetAnalysis() {
        readingCount = 0;
        timeInTargetZone = 0;
        previousData = null;
    }
}