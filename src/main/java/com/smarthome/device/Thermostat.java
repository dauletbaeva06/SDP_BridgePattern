package com.smarthome.device;

import com.smarthome.control.Control;

public class Thermostat extends Device {
    public Thermostat(String name, Control control) {
        super(name, control);
    }

    @Override
    public void turnOn() {
        control.sendCommand(name, "start heating");
    }

    @Override
    public void turnOff() {
        control.sendCommand(name, "stop heating");
    }
}
