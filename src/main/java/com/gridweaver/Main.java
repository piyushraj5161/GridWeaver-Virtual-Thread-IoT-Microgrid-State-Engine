package com.gridweaver;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       GRIDWEAVER ENGINE");
        System.out.println("================================");

        Thread virtualThread = Thread.startVirtualThread(() -> {

            System.out.println("Virtual Thread Started");
            System.out.println("GridWeaver State Engine Running");

        });

        try {
            virtualThread.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Execution Interrupted");
        }

        System.out.println("GridWeaver Execution Completed");
    }
}
