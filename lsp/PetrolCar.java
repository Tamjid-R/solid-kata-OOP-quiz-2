package com.codurance.lsp;

/**
 * LSP – PetrolCar implements Refuellable only.
 * It no longer throws UnsupportedOperationException for any method.
 */
public class PetrolCar extends Vehicle implements Refuellable {

    private static final int FUEL_TANK_FULL = 100;
    private int fuelTankLevel = 0;

    @Override
    public void fillUpWithFuel() {
        this.fuelTankLevel = FUEL_TANK_FULL;
    }

    public int fuelTankLevel() {
        return fuelTankLevel;
    }
}
