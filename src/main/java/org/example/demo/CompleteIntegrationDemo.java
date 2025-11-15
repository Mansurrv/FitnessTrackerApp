package org.example.demo;

import org.example.adapter.AppleWatch;
import org.example.adapter.AppleWatchAdapter;
import org.example.bridge.FitbitAPI;
import org.example.bridge.GarminAPI;
import org.example.facade.WearableIntegrationFacade;
import org.example.observer.*;

import java.util.List;

public class CompleteIntegrationDemo {
    public static void main(String[] args) {
        System.out.println("🎯 FITNESS TRACKER - COMPLETE INTEGRATION DEMO\n");

        // Create devices and facade
        FitbitAPI fitbit = new FitbitAPI();
        GarminAPI garmin = new GarminAPI();
        AppleWatchAdapter appleWatch = new AppleWatchAdapter(new AppleWatch());

        WearableIntegrationFacade wearableFacade = new WearableIntegrationFacade();

        // Create observers
        HeartRateDisplay heartRateDisplay = new HeartRateDisplay();
        WorkoutIntensityAnalyzer intensityAnalyzer = new WorkoutIntensityAnalyzer();
        CalorieBurnTracker calorieTracker = new CalorieBurnTracker();

        // Create observable service
        ObservableHealthDataService healthDataService = new ObservableHealthDataService();

        try {
            // Register observers
            System.out.println("=== REGISTERING OBSERVERS ===");
            healthDataService.registerObserver(heartRateDisplay);
            healthDataService.registerObserver(intensityAnalyzer);
            healthDataService.registerObserver(calorieTracker);

            System.out.println("Total observers: " + healthDataService.getObserverCount());

            // Connect devices
            System.out.println("\n=== CONNECTING DEVICES ===");
            wearableFacade.connectAllDevices(List.of(fitbit, garmin, appleWatch));

            // Start real-time monitoring
            System.out.println("\n=== STARTING REAL-TIME MONITORING ===");
            healthDataService.startMonitoring(wearableFacade, 3000); // Update every 3 seconds

            // Let it run for some time
            Thread.sleep(15000); // Run for 15 seconds

            // Stop monitoring
            System.out.println("\n=== STOPPING MONITORING ===");
            healthDataService.stopMonitoring();

            // Show final stats
            System.out.println("\n=== FINAL STATISTICS ===");
            System.out.println("Max Heart Rate: " + heartRateDisplay.getMaxHeartRate() + " bpm");
            System.out.println("Time in Target Zone: " + intensityAnalyzer.getTimeInTargetZone() + " readings");
            System.out.println("Target Zone Percentage: " +
                    String.format("%.1f", intensityAnalyzer.getTargetZonePercentage()) + "%");
            System.out.println("Total Calories Burned: " + calorieTracker.getTotalCaloriesBurned() + " cal");

            // Disconnect devices
            System.out.println("\n=== CLEANUP ===");
            wearableFacade.disconnectAllDevices();
            healthDataService.shutdown();

        } catch (Exception e) {
            System.err.println("❌ Demo error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Ensure cleanup
            healthDataService.shutdown();
        }
    }
}