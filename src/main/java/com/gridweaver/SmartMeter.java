package com.gridweaver;

public class SmartMeter extends MicrogridDevice {

    public SmartMeter(double powerWatts, boolean online) {
        super("Smart Meter", powerWatts, online);
    }

    public double getPowerConsumption() {

        if (isOnline()) {
            return getPowerWatts();
        }

        return 0;
    }

    public void displayMeterStatus() {
        displayStatus();
        System.out.println("Power Consumption: " 
                + getPowerConsumption() + " Watts");
    }
}
