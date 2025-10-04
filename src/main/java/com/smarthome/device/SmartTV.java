package com.smarthome.device;

import com.smarthome.control.Control;

public class SmartTV extends Device {
    public SmartTV(String name, Control control) {
        super(name, control);
    }

    @Override
    public void turnOn() {
        control.sendCommand(name, "turn ON and open streaming app");
    }

    @Override
    public void turnOff() {
        control.sendCommand(name, "turn OFF and go to standby mode");
    }
}
