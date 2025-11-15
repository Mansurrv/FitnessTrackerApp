package org.example.observer;

import org.example.model.HealthData;

public class HeartRateDisplay implements HealthDataObserver {
    private static final String OBSERVER_NAME = "Heart Rate Display";
    private int currentHeartRate;
    private int minHeartRate = Integer.MAX_VALUE;
    private int maxHeartRate = Integer.MIN_VALUE;

    @Override
    public void update(HealthData healthData) {
        if (healthData == null) return;

        this.currentHeartRate = healthData.getHeartRate();
        updateMinMaxHeartRate(currentHeartRate);

        displayHeartRateInfo(healthData);
    }

    @Override
    public String getObserverName() {
        return OBSERVER_NAME;
    }

    private void updateMinMaxHeartRate(int heartRate) {
        if (heartRate < minHeartRate) minHeartRate = heartRate;
        if (heartRate > maxHeartRate) maxHeartRate = heartRate;
    }

    private void displayHeartRateInfo(HealthData healthData) {
        String heartRateZone = getHeartRateZone(currentHeartRate);
        String trend = getHeartRateTrend(healthData);

        System.out.println("\n❤️  HEART RATE DISPLAY:");
        System.out.println("   Current: " + currentHeartRate + " bpm " + trend);
        System.out.println("   Zone: " + heartRateZone);
        System.out.println("   Range: " + minHeartRate + " - " + maxHeartRate + " bpm");
        System.out.println("   Timestamp: " + healthData.getTimestamp());
    }

    private String getHeartRateZone(int heartRate) {
        if (heartRate < 60) return "Resting";
        else if (heartRate < 100) return "Fat Burn";
        else if (heartRate < 140) return "Cardio";
        else return "Peak";
    }

    private String getHeartRateTrend(HealthData healthData) {
        // In a real app, you'd compare with previous readings
        if (currentHeartRate > 100) return "↗️ High";
        else if (currentHeartRate < 60) return "↘️ Low";
        else return "→ Normal";
    }

    public int getCurrentHeartRate() {
        return currentHeartRate;
    }

    public int getMinHeartRate() {
        return minHeartRate == Integer.MAX_VALUE ? 0 : minHeartRate;
    }

    public int getMaxHeartRate() {
        return maxHeartRate == Integer.MIN_VALUE ? 0 : maxHeartRate;
    }

    public void resetStats() {
        minHeartRate = Integer.MAX_VALUE;
        maxHeartRate = Integer.MIN_VALUE;
    }
}