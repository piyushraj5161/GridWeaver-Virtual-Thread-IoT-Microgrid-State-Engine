package com.gridweaver;

public class MicrogridDevice {

    private String deviceName;
    private double powerWatts;
    private boolean online;

    public MicrogridDevice(String deviceName, double powerWatts, boolean online) {
        this.deviceName = deviceName;
        this.powerWatts = powerWatts;
        this.online = online;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public boolean isOnline() {
        return online;
    }

    public void displayStatus() {
        System.out.println("Device: " + deviceName);
        System.out.println("Power: " + powerWatts + " Watts");
        System.out.println("Status: " + (online ? "Online" : "Offline"));
    }
}
