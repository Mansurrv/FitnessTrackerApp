package org.example.adapter;

// This is a mock third-party class with incompatible interface
public class AppleWatch {
    private boolean paired = false;

    public void pairWithPhone() {
        System.out.println("📱 Pairing Apple Watch with iPhone...");
        simulateDelay(2000);
        paired = true;
        System.out.println("✅ Apple Watch paired successfully");
    }

    public void unpairFromPhone() {
        if (!paired) {
            throw new IllegalStateException("Apple Watch is not paired");
        }
        System.out.println("Unpairing Apple Watch...");
        paired = false;
        System.out.println("✅ Apple Watch unpaired");
    }

    public boolean isPaired() {
        return paired;
    }

    // Incompatible method - different name and return type
    public int getHeartRate() {
        if (!paired) {
            throw new IllegalStateException("Cannot get heart rate: Apple Watch not paired");
        }
        // Simulate heart rate reading
        int heartRate = 50 + (int) (Math.random() * 120); // 50-170 bpm
        System.out.println("📊 Apple Watch: Heart rate = " + heartRate + " bpm");
        return heartRate;
    }

    // Missing steps and calories methods
    public int getCurrentSteps() {
        if (!paired) {
            throw new IllegalStateException("Cannot get steps: Apple Watch not paired");
        }
        int steps = (int) (Math.random() * 400); // 0-400 steps
        System.out.println("📊 Apple Watch: Steps = " + steps);
        return steps;
    }

    private void simulateDelay(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}