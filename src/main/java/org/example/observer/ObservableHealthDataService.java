package org.example.observer;

import org.example.model.HealthData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ObservableHealthDataService implements HealthDataSubject {
    private final List<HealthDataObserver> observers;
    private final ScheduledExecutorService scheduler;
    private boolean isMonitoring;
    private HealthData currentHealthData;

    public ObservableHealthDataService() {
        this.observers = new ArrayList<>();
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        this.isMonitoring = false;
        this.currentHealthData = HealthData.create(0, 0, 0); // Initial data
    }

    @Override
    public void registerObserver(HealthDataObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null");
        }
        if (!observers.contains(observer)) {
            observers.add(observer);
            System.out.println("✅ Registered observer: " + observer.getObserverName());
        }
    }

    @Override
    public void removeObserver(HealthDataObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer cannot be null");
        }
        if (observers.remove(observer)) {
            System.out.println("❌ Removed observer: " + observer.getObserverName());
        }
    }

    @Override
    public void notifyObservers(HealthData healthData) {
        if (healthData == null) {
            throw new IllegalArgumentException("HealthData cannot be null");
        }

        this.currentHealthData = healthData;

        for (HealthDataObserver observer : observers) {
            try {
                observer.update(healthData);
            } catch (Exception e) {
                System.err.println("❌ Error notifying " + observer.getObserverName() + ": " + e.getMessage());
            }
        }
    }

    @Override
    public int getObserverCount() {
        return observers.size();
    }

    public void startMonitoring(HealthDataProvider dataProvider, long intervalMillis) {
        if (isMonitoring) {
            System.out.println("ℹ️ Monitoring is already active");
            return;
        }

        if (dataProvider == null) {
            throw new IllegalArgumentException("Data provider cannot be null");
        }

        isMonitoring = true;
        System.out.println("🎯 Starting health data monitoring (interval: " + intervalMillis + "ms)");

        scheduler.scheduleAtFixedRate(() -> {
            try {
                if (!isMonitoring) return;

                HealthData newData = dataProvider.provideHealthData();
                if (newData != null) {
                    notifyObservers(newData);
                }
            } catch (Exception e) {
                System.err.println("❌ Error in monitoring cycle: " + e.getMessage());
            }
        }, 0, intervalMillis, TimeUnit.MILLISECONDS);
    }

    public void stopMonitoring() {
        if (!isMonitoring) {
            System.out.println("ℹ️ Monitoring is not active");
            return;
        }

        isMonitoring = false;
        System.out.println("🛑 Stopped health data monitoring");
    }

    public HealthData getCurrentHealthData() {
        return currentHealthData;
    }

    public boolean isMonitoring() {
        return isMonitoring;
    }

    public void shutdown() {
        stopMonitoring();
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("🔴 Health data service shutdown complete");
    }
}