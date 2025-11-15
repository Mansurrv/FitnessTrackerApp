package org.example.demo;

import org.example.adapter.AppleWatch;
import org.example.adapter.AppleWatchAdapter;
import org.example.bridge.FitbitAPI;
import org.example.bridge.GarminAPI;
import org.example.facade.WearableIntegrationFacade;
import org.example.model.HealthData;
import java.util.List;

public class WearableDevicesDemo {
    public static void main(String[] args) {
        System.out.println("🎯 FITNESS TRACKER - WEARABLE DEVICES INTEGRATION DEMO\n");

        // Create devices
        FitbitAPI fitbit = new FitbitAPI();
        GarminAPI garmin = new GarminAPI();
        AppleWatchAdapter appleWatch = new AppleWatchAdapter(new AppleWatch());

        // Create facade
        WearableIntegrationFacade wearableFacade = new WearableIntegrationFacade();

        try {
            // Demo 1: Connect all devices
            System.out.println("=== DEMO 1: CONNECTING ALL DEVICES ===");
            wearableFacade.connectAllDevices(List.of(fitbit, garmin, appleWatch));

            System.out.println("\nConnected devices: " + wearableFacade.getConnectedDeviceInfo());
            System.out.println("Active session: " + wearableFacade.isSessionActive());

            // Demo 2: Fetch aggregated data multiple times
            System.out.println("\n=== DEMO 2: FETCHING AGGREGATED HEALTH DATA ===");
            for (int i = 1; i <= 3; i++) {
                System.out.println("\n--- Reading #" + i + " ---");
                HealthData aggregatedData = wearableFacade.getAggregatedHealthData();
                System.out.println("📈 Final Aggregated Data: " + aggregatedData);

                // Simulate time between readings
                Thread.sleep(2000);
            }

            // Demo 3: Disconnect all devices
            System.out.println("\n=== DEMO 3: DISCONNECTING ALL DEVICES ===");
            wearableFacade.disconnectAllDevices();

        } catch (Exception e) {
            System.err.println("❌ Demo error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}