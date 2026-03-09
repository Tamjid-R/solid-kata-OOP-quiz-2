package com.codurance.lsp;

/**
 * LSP – FillingStation now works with capability interfaces, not
 * concrete types.  No instanceof checks are needed.
 */
public class FillingStation {

    public void refuel(Refuellable vehicle) {
        vehicle.fillUpWithFuel();
    }

    public void charge(Rechargeable vehicle) {
        vehicle.chargeBattery();
    }
}
