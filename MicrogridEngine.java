package com.gridweaver;

public class MicrogridEngine {

    private SolarPanel solarPanel;
    private Battery battery;
    private SmartMeter smartMeter;

    public MicrogridEngine(SolarPanel solarPanel,
                           Battery battery,
                           SmartMeter smartMeter) {

        this.solarPanel = solarPanel;
        this.battery = battery;
        this.smartMeter = smartMeter;
    }

    public void displayMicrogridStatus() {

        System.out.println("\n===== MICROGRID STATUS =====");

        solarPanel.displaySolarStatus();

        System.out.println();

        battery.displayBatteryStatus();

        System.out.println();

        smartMeter.displayMeterStatus();
    }
}
