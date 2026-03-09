package com.codurance.lsp;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class VehicleShould {

    // Minimal concrete Vehicle for testing base behaviour only
    private static class TestVehicle extends Vehicle {}

    @Test
    public void start_engine() {
        Vehicle v = new TestVehicle();
        v.startEngine();
        assertThat(v.engineIsStarted()).isTrue();
    }

    @Test
    public void stop_engine() {
        Vehicle v = new TestVehicle();
        v.startEngine();
        v.stopEngine();
        assertThat(v.engineIsStarted()).isFalse();
    }
}
