package com.codurance.lsp;

/**
 * LSP – ElectricCar implements Rechargeable only.
 * It no longer throws UnsupportedOperationException for any method.
 */
public class ElectricCar extends Vehicle implements Rechargeable {

    private static final int BATTERY_FULL = 100;
    private int batteryLevel = 0;

    @Override
    public void chargeBattery() {
        batteryLevel = BATTERY_FULL;
    }

    public int batteryLevel() {
        return batteryLevel;
    }
}
