package com.gridweaver;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       GRIDWEAVER ENGINE");
        System.out.println("================================");

        SolarPanel solar = new SolarPanel(500, true);

        Battery battery = new Battery(1000, 85, true);

        SmartMeter meter = new SmartMeter(300, true);

        MicrogridEngine engine = new MicrogridEngine(
                solar, battery, meter
        );

        Thread.startVirtualThread(() -> {
            solar.displaySolarStatus();
        });

        Thread.startVirtualThread(() -> {
            battery.displayBatteryStatus();
        });

        Thread.startVirtualThread(() -> {
            meter.displayMeterStatus();
        });

        engine.displayMicrogridStatus();

        System.out.println("\nGridWeaver Engine Completed");
    }
}
