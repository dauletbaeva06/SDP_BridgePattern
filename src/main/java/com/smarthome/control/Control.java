package com.smarthome.control;

public interface Control {
    void sendCommand(String deviceName, String action);
}
