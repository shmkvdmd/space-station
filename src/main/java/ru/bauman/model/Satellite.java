package ru.bauman.model;

public abstract class Satellite {
    private static final double MIN_BATTERY_FOR_ACTIVATION = 0.2;
    private static final double MAX_BATTERY_LEVEL = 1.0;
    private static final double MIN_BATTERY_LEVEL = 0.0;

    protected String name;
    protected boolean isActive;
    protected double batteryLevel;

    public Satellite(String name, double batteryLevel) {
        this.name = name;
        this.isActive = false;
        this.batteryLevel = Math.max(MIN_BATTERY_LEVEL, Math.min(batteryLevel, MAX_BATTERY_LEVEL));
    }

    public boolean activate() {
        if (batteryLevel > MIN_BATTERY_FOR_ACTIVATION) {
            this.isActive = true;
            return true;
        }
        return false;
    }

    public void deactivate() {
        this.isActive = false;
    }

    protected void consumeBattery(double amount) {
        if (batteryLevel - amount < MIN_BATTERY_LEVEL) {
            this.batteryLevel = MIN_BATTERY_LEVEL;
            deactivate();
        } else {
            this.batteryLevel -= amount;
        }
    }

    public abstract void performMission();

    public String getName() {
        return name;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public boolean isActive() {
        return isActive;
    }
}