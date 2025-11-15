package org.example.adapter;

import org.example.bridge.DeviceAPI;
import org.example.model.HealthData;
import java.util.Random;

public class AppleWatchAdapter implements DeviceAPI {
    private final AppleWatch appleWatch;
    private final Random random = new Random();
    private boolean connected = false;

    public AppleWatchAdapter(AppleWatch appleWatch) {
        this.appleWatch = appleWatch;
    }

    @Override
    public void connect() {
        if (connected) {
            throw new IllegalStateException("Apple Watch is already connected");
        }
        System.out.println("Connecting Apple Watch via adapter...");
        appleWatch.pairWithPhone();
        connected = true;
        System.out.println("✅ Apple Watch connected via adapter");
    }

    @Override
    public void disconnect() {
        if (!connected) {
            throw new IllegalStateException("Apple Watch is not connected");
        }
        System.out.println("Disconnecting Apple Watch via adapter...");
        appleWatch.unpairFromPhone();
        connected = false;
        System.out.println("✅ Apple Watch disconnected via adapter");
    }

    @Override
    public boolean isConnected() {
        return connected && appleWatch.isPaired();
    }

    @Override
    public HealthData fetchHealthData() {
        validateConnection();

        // Adapt the incompatible interface
        int heartRate = appleWatch.getHeartRate();
        int steps = appleWatch.getCurrentSteps();

        // Apple Watch doesn't provide calories directly, so we calculate
        int calories = calculateCalories(heartRate, steps);

        System.out.println("📊 Apple Watch Adapter: HR=" + heartRate + ", Steps=" + steps + ", Calories=" + calories);
        return HealthData.create(heartRate, steps, calories);
    }

    @Override
    public String getDeviceName() {
        return "Apple Watch Series 8 (via Adapter)";
    }

    @Override
    public String getDeviceType() {
        return "Smart Watch";
    }

    private void validateConnection() {
        if (!connected || !appleWatch.isPaired()) {
            throw new IllegalStateException("Cannot fetch data: Apple Watch is not connected");
        }
    }

    private int calculateCalories(int heartRate, int steps) {
        // Simple calorie calculation based on heart rate and steps
        return (heartRate - 60) / 10 + steps / 100;
    }
}