package org.example.bridge;

import org.example.model.HealthData;
import java.util.Random;

public class FitbitAPI implements DeviceAPI {
    private static final String DEVICE_NAME = "Fitbit Charge 5";
    private static final String DEVICE_TYPE = "Fitness Tracker";
    private boolean connected = false;
    private final Random random = new Random();

    @Override
    public void connect() {
        if (connected) {
            throw new IllegalStateException("Fitbit device is already connected");
        }
        System.out.println("Connecting to Fitbit device...");
        // Simulate connection delay
        simulateDelay(1000);
        connected = true;
        System.out.println("✅ Fitbit device connected successfully");
    }

    @Override
    public void disconnect() {
        if (!connected) {
            throw new IllegalStateException("Fitbit device is not connected");
        }
        System.out.println("Disconnecting Fitbit device...");
        connected = false;
        System.out.println("✅ Fitbit device disconnected");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public HealthData fetchHealthData() {
        validateConnection();

        // Simulate realistic health data
        int heartRate = 60 + random.nextInt(100); // 60-160 bpm
        int steps = random.nextInt(200); // 0-200 steps since last fetch
        int calories = random.nextInt(50); // 0-50 calories burned

        System.out.println("📊 Fitbit: Fetched HR=" + heartRate + ", Steps=" + steps);
        return HealthData.create(heartRate, steps, calories);
    }

    @Override
    public String getDeviceName() {
        return DEVICE_NAME;
    }

    @Override
    public String getDeviceType() {
        return DEVICE_TYPE;
    }

    private void validateConnection() {
        if (!connected) {
            throw new IllegalStateException("Cannot fetch data: Fitbit device is not connected");
        }
    }

    private void simulateDelay(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Connection interrupted", e);
        }
    }
}