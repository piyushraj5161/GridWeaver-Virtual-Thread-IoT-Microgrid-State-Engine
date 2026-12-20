package com.gridweaver;

public class SolarPanel extends MicrogridDevice {

    public SolarPanel(double powerWatts, boolean online) {
        super("Solar Panel", powerWatts, online);
    }

    public double generatePower() {

        if (isOnline()) {
            return getPowerWatts();
        }

        return 0;
    }

    public void displaySolarStatus() {
        displayStatus();
        System.out.println("Generated Power: " + generatePower() + " Watts");
    }
}
