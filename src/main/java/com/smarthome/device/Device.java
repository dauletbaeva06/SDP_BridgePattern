package com.smarthome.device;

import com.smarthome.control.Control;

public abstract class Device {
    protected Control control;
    protected String name;

    public Device(String name, Control control) {
        this.name = name;
        this.control = control;
    }

    public abstract void turnOn();
    public abstract void turnOff();
}
