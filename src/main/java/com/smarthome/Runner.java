package com.smarthome;

import com.smarthome.device.*;
import com.smarthome.control.*;

public class Runner {
    public static void run() {
        Control mobileApp = new MobileApp();
        Control voiceAssistant = new VoiceAssistant();
        Control remoteControl = new RemoteControl();

        Device livingRoomLight = new Light("Living Room Light", mobileApp);
        Device bedroomThermostat = new Thermostat("Bedroom Thermostat", voiceAssistant);
        Device loungeTV = new SmartTV("Lounge Smart TV", remoteControl);

        livingRoomLight.turnOn();
        livingRoomLight.turnOff();

        bedroomThermostat.turnOn();
        bedroomThermostat.turnOff();

        loungeTV.turnOn();
        loungeTV.turnOff();
    }
}
