package com.smarthome.control;

public class VoiceAssistant implements Control {
    @Override
    public void sendCommand(String deviceName, String action) {
        System.out.println("[Voice Assistant] " + deviceName + " will " + action + " as requested.");
    }
}