package com.smarthome.control;

public class MobileApp implements Control {
        @Override
        public void sendCommand(String deviceName, String action) {
            System.out.println("[Mobile App] " + action + " command sent to " + deviceName);
        }
}
