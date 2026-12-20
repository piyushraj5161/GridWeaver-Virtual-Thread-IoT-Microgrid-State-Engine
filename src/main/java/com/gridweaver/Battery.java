package com.gridweaver;

public class Battery extends MicrogridDevice {

    private double batteryLevel;

    public Battery(double powerWatts, double batteryLevel, boolean online) {
        super("Battery", powerWatts, online);
        this.batteryLevel = batteryLevel;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void displayBatteryStatus() {
        displayStatus();
        System.out.println("Battery Level: " + batteryLevel + "%");
    }
}
