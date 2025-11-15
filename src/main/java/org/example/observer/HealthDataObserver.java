package org.example.observer;

import org.example.model.HealthData;

public interface HealthDataObserver {
    void update(HealthData healthData);
    String getObserverName();
}



