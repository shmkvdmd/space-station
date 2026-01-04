package ru.bauman.model;

public class ImagingSatellite extends Satellite {
    private static final double ENERGY_CONSUMPTION_PER_MISSION = 0.08;

    private final double resolution;
    private int photosTaken;

    public ImagingSatellite(String name, double batteryLevel, double resolution) {
        super(name, batteryLevel);
        this.resolution = resolution;
        this.photosTaken = 0;
    }

    @Override
    public void performMission() {
        if (isActive) {
            takePhoto();
            consumeBattery(ENERGY_CONSUMPTION_PER_MISSION);
        }
    }

    private void takePhoto() {
        System.out.printf("%s: Съемка территории с разрешением %.1f м/пиксель%n", name, resolution);
        this.photosTaken++;
        System.out.printf("%s: Снимок #%d сделан!%n", name, photosTaken);
    }

    public double getResolution() {
        return resolution;
    }

    public int getPhotosTaken() {
        return photosTaken;
    }

    @Override
    public String toString() {
        return "ImagingSatellite{" +
                "resolution=" + resolution +
                ", photosTaken=" + photosTaken +
                ", name='" + name + '\'' +
                ", isActive=" + isActive +
                ", batteryLevel=" + batteryLevel +
                '}';
    }
}