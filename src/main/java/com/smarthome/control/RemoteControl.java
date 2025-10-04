package com.smarthome.control;

public class RemoteControl implements Control {
    @Override
    public void sendCommand(String deviceName, String action) {
        System.out.println("[Remote Control] Sending signal to " + deviceName + " to " + action);
    }
}
