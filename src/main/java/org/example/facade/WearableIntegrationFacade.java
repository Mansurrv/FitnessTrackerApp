package org.example.facade;

import org.example.bridge.DeviceAPI;
import org.example.model.HealthData;
import org.example.observer.HealthDataProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class WearableIntegrationFacade implements HealthDataProvider {
    private final List<DeviceAPI> connectedDevices;
    private boolean sessionActive = false;

    public WearableIntegrationFacade() {
        this.connectedDevices = new ArrayList<>();
    }

    public void connectAllDevices(List<DeviceAPI> devices) {
        if (devices == null || devices.isEmpty()) {
            throw new IllegalArgumentException("Device list cannot be null or empty");
        }

        System.out.println("🔄 Connecting to " + devices.size() + " devices...");

        for (DeviceAPI device : devices) {
            try {
                if (!device.isConnected()) {
                    device.connect();
                    connectedDevices.add(device);
                    System.out.println("✅ Successfully connected: " + device.getDeviceName());
                } else {
                    System.out.println("ℹ️ Already connected: " + device.getDeviceName());
                    connectedDevices.add(device);
                }
            } catch (Exception e) {
                System.out.println("❌ Failed to connect " + device.getDeviceName() + ": " + e.getMessage());
            }
        }

        sessionActive = true;
        System.out.println("🎯 All devices connected. Fitness session started.");
    }

    public HealthData getAggregatedHealthData() {
        validateSession();

        if (connectedDevices.isEmpty()) {
            throw new IllegalStateException("No devices connected");
        }

        System.out.println("📈 Fetching aggregated health data from " + connectedDevices.size() + " devices...");

        List<HealthData> allData = new ArrayList<>();
        for (DeviceAPI device : connectedDevices) {
            try {
                HealthData data = device.fetchHealthData();
                allData.add(data);
                System.out.println("📊 Data from " + device.getDeviceName() + ": " + data);
            } catch (Exception e) {
                System.out.println("⚠️ Failed to fetch data from " + device.getDeviceName() + ": " + e.getMessage());
            }
        }

        return aggregateHealthData(allData);
    }

    @Override
    public HealthData provideHealthData() {
        if (!sessionActive || connectedDevices.isEmpty()) {
            System.out.println("ℹ️ No active session or devices - returning default health data");
            return HealthData.create(0, 0, 0);
        }

        try {
            return getAggregatedHealthData();
        } catch (Exception e) {
            System.err.println("❌ Error providing health data: " + e.getMessage());
            return HealthData.create(0, 0, 0);
        }
    }

    public void disconnectAllDevices() {
        if (!sessionActive) {
            System.out.println("ℹ️ No active session to disconnect");
            return;
        }

        System.out.println("🔄 Disconnecting all devices...");

        for (DeviceAPI device : connectedDevices) {
            try {
                if (device.isConnected()) {
                    device.disconnect();
                    System.out.println("✅ Disconnected: " + device.getDeviceName());
                }
            } catch (Exception e) {
                System.out.println("❌ Error disconnecting " + device.getDeviceName() + ": " + e.getMessage());
            }
        }

        connectedDevices.clear();
        sessionActive = false;
        System.out.println("🏁 All devices disconnected. Fitness session ended.");
    }

    public List<String> getConnectedDeviceInfo() {
        return connectedDevices.stream()
                .map(device -> device.getDeviceName() + " (" + device.getDeviceType() + ")")
                .collect(Collectors.toList());
    }

    public int getConnectedDeviceCount() {
        return connectedDevices.size();
    }

    public boolean isSessionActive() {
        return sessionActive;
    }

    public List<DeviceAPI> getConnectedDevices() {
        return new ArrayList<>(connectedDevices); // Return defensive copy
    }

    private HealthData aggregateHealthData(List<HealthData> allData) {
        if (allData.isEmpty()) {
            throw new IllegalStateException("No health data available for aggregation");
        }

        int totalHeartRate = 0;
        int totalSteps = 0;
        int totalCalories = 0;
        int validReadings = 0;

        for (HealthData data : allData) {
            if (data != null) {
                totalHeartRate += data.getHeartRate();
                totalSteps += data.getSteps();
                totalCalories += data.getCaloriesBurned();
                validReadings++;
            }
        }

        if (validReadings == 0) {
            throw new IllegalStateException("No valid health data readings available");
        }

        int avgHeartRate = totalHeartRate / validReadings;

        System.out.println("📊 Aggregated from " + validReadings + " devices: " +
                "Avg HR=" + avgHeartRate + ", Total Steps=" + totalSteps +
                ", Total Calories=" + totalCalories);

        return HealthData.create(avgHeartRate, totalSteps, totalCalories);
    }

    private void validateSession() {
        if (!sessionActive) {
            throw new IllegalStateException("No active fitness session. Connect devices first.");
        }
    }

    // Additional utility methods
    public void addDevice(DeviceAPI device) {
        if (device == null) {
            throw new IllegalArgumentException("Device cannot be null");
        }

        if (!connectedDevices.contains(device)) {
            try {
                if (!device.isConnected()) {
                    device.connect();
                }
                connectedDevices.add(device);
                System.out.println("✅ Added device: " + device.getDeviceName());
            } catch (Exception e) {
                System.out.println("❌ Failed to add device " + device.getDeviceName() + ": " + e.getMessage());
            }
        }
    }

    public void removeDevice(DeviceAPI device) {
        if (device == null) {
            throw new IllegalArgumentException("Device cannot be null");
        }

        if (connectedDevices.remove(device)) {
            try {
                if (device.isConnected()) {
                    device.disconnect();
                }
                System.out.println("✅ Removed device: " + device.getDeviceName());
            } catch (Exception e) {
                System.out.println("⚠️ Error disconnecting removed device: " + e.getMessage());
            }
        }
    }

    public void restartSession() {
        disconnectAllDevices();
        sessionActive = false;
        System.out.println("🔄 Session restarted. Ready for new device connections.");
    }
}