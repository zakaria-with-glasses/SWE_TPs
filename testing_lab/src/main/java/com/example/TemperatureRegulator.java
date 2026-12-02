package com.example;

public class TemperatureRegulator {
    public enum Action { HEAT, COOL, STANDBY }

    public Action compute(double current, double target) {
        final double TOL = 0.5;

        if (current < target - TOL) {
            return Action.HEAT;
        } else if (current > target + TOL) {
            return Action.COOL;
        } else {
            return Action.STANDBY;
        }
    }
}
