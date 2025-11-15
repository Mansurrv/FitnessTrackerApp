package org.example.observer;

import org.example.model.HealthData;

public interface HealthDataSubject {
    void registerObserver(HealthDataObserver observer);
    void removeObserver(HealthDataObserver observer);
    void notifyObservers(HealthData healthData);
    int getObserverCount();
}


