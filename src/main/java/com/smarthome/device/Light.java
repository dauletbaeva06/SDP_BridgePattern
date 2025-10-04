package com.smarthome.device;

import com.smarthome.control.Control;

public class Light extends Device {
    public Light(String name, Control control) {
        super(name, control);
    }

    @Override
    public void turnOn() {
        control.sendCommand(name, "turn ON the light");
    }

    @Override
    public void turnOff() {
        control.sendCommand(name, "turn OFF the light");
    }
}
