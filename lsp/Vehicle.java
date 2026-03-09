package com.codurance.lsp;

/**
 * LSP – Liskov Substitution Principle
 *
 * VIOLATION: The original Vehicle declared both fillUpWithFuel() and
 *            chargeBattery() as abstract methods. PetrolCar threw
 *            UnsupportedOperationException on chargeBattery(), and
 *            ElectricCar did the same on fillUpWithFuel().
 *            Substituting either subtype for Vehicle could cause runtime
 *            failures – a clear LSP violation.
 *
 * AFTER: Vehicle retains only behaviour common to ALL vehicles (engine
 *        start/stop). Refuelling behaviour is split into two interfaces:
 *        Refuellable and Rechargeable.  Each concrete vehicle implements
 *        only the interface that applies to it; no method throws
 *        UnsupportedOperationException.
 */
public abstract class Vehicle {

    private boolean engineStarted = false;

    public void startEngine()  { this.engineStarted = true;  }
    public void stopEngine()   { this.engineStarted = false; }
    public boolean engineIsStarted() { return engineStarted; }
}
