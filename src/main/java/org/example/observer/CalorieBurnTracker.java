package org.example.observer;

import org.example.model.HealthData;

public class CalorieBurnTracker implements HealthDataObserver {
    private static final String OBSERVER_NAME = "Calorie Burn Tracker";
    private int totalCaloriesBurned = 0;
    private int sessionStartCalories = 0;

    @Override
    public void update(HealthData healthData) {
        if (healthData == null) return;

        int currentCalories = healthData.getCaloriesBurned();
        int sessionCalories = currentCalories - sessionStartCalories;

        // Update total if we have a reasonable increase (not a reset)
        if (sessionCalories >= 0) {
            totalCaloriesBurned += sessionCalories;
        }

        sessionStartCalories = currentCalories;

        displayCalorieInfo(healthData, sessionCalories);
    }

    @Override
    public String getObserverName() {
        return OBSERVER_NAME;
    }

    private void displayCalorieInfo(HealthData healthData, int sessionCalories) {
        System.out.println("\n🔥 CALORIE BURN TRACKER:");
        System.out.println("   Current Reading: " + healthData.getCaloriesBurned() + " cal");
        System.out.println("   This Session: " + sessionCalories + " cal");
        System.out.println("   Total Burned: " + totalCaloriesBurned + " cal");
        System.out.println("   Steps: " + healthData.getSteps());

        // Estimate calories per step
        if (healthData.getSteps() > 0) {
            double caloriesPerStep = (double) healthData.getCaloriesBurned() / healthData.getSteps();
            System.out.println("   Efficiency: " + String.format("%.2f", caloriesPerStep) + " cal/step");
        }
    }

    public int getTotalCaloriesBurned() {
        return totalCaloriesBurned;
    }

    public void resetTotal() {
        totalCaloriesBurned = 0;
        sessionStartCalories = 0;
    }

    public void setSessionStartCalories(int startCalories) {
        this.sessionStartCalories = startCalories;
    }
}