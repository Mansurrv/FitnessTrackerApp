package org.example.observer;

import org.example.model.HealthData;

@FunctionalInterface
public interface HealthDataProvider {
    HealthData provideHealthData();
}