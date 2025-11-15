package org.example.bridge;

import org.example.model.HealthData;

public interface DeviceAPI {
    void connect();
    void disconnect();
    boolean isConnected();
    HealthData fetchHealthData();
    String getDeviceName();
    String getDeviceType();
}