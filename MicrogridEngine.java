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

        double generatedPower = solarPanel.generatePower();
        double consumedPower = smartMeter.getPowerConsumption();

        double powerBalance = generatedPower - consumedPower;

        System.out.println("\n===== MICROGRID STATE =====");

        System.out.println("Generated Power: " + generatedPower + " Watts");
        System.out.println("Consumed Power: " + consumedPower + " Watts");
        System.out.println("Power Balance: " + powerBalance + " Watts");

        if (powerBalance > 0) {
            System.out.println("Grid Status: SURPLUS POWER");
        } else if (powerBalance < 0) {
            System.out.println("Grid Status: POWER DEFICIT");
        } else {
            System.out.println("Grid Status: BALANCED");
        }

        System.out.println("Battery Level: "
                + battery.getBatteryLevel() + "%");
    }
}
