package org.example.bridge;

import org.example.model.HealthData;
import java.util.Random;

public class GarminAPI implements DeviceAPI {
    private static final String DEVICE_NAME = "Garmin Forerunner 955";
    private static final String DEVICE_TYPE = "Sports Watch";
    private boolean connected = false;
    private final Random random = new Random();

    @Override
    public void connect() {
        if (connected) {
            throw new IllegalStateException("Garmin device is already connected");
        }
        System.out.println("Connecting to Garmin device...");
        simulateDelay(1500);
        connected = true;
        System.out.println("✅ Garmin device connected successfully");
    }

    @Override
    public void disconnect() {
        if (!connected) {
            throw new IllegalStateException("Garmin device is not connected");
        }
        System.out.println("Disconnecting Garmin device...");
        connected = false;
        System.out.println("✅ Garmin device disconnected");
    }

    @Override
    public boolean isConnected() {
        return connected;
    }

    @Override
    public HealthData fetchHealthData() {
        validateConnection();

        // Garmin-specific data simulation
        int heartRate = 55 + random.nextInt(110); // 55-165 bpm
        int steps = random.nextInt(300); // 0-300 steps
        int calories = random.nextInt(70); // 0-70 calories

        System.out.println("📊 Garmin: Fetched HR=" + heartRate + ", Steps=" + steps);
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
            throw new IllegalStateException("Cannot fetch data: Garmin device is not connected");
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