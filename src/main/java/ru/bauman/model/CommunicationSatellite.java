package ru.bauman.model;

public class CommunicationSatellite extends Satellite {
    private static final double ENERGY_CONSUMPTION_PER_MISSION = 0.05;

    private final double bandwidth;

    public CommunicationSatellite(String name, double batteryLevel, double bandwidth) {
        super(name, batteryLevel);
        this.bandwidth = bandwidth;
    }

    @Override
    public void performMission() {
        if (isActive) {
            sendData(bandwidth);
            consumeBattery(ENERGY_CONSUMPTION_PER_MISSION);
        }
    }

    private void sendData(double dataSize) {
        System.out.printf("%s: Передача данных со скоростью %.1f Мбит/с%n", name, bandwidth);
        System.out.printf("%s: Отправил %.1f Мбит данных!%n", name, dataSize);
    }

    public double getBandwidth() {
        return bandwidth;
    }

    @Override
    public String toString() {
        return "CommunicationSatellite{" +
                "bandwidth=" + bandwidth +
                ", name='" + name + '\'' +
                ", isActive=" + isActive +
                ", batteryLevel=" + batteryLevel +
                '}';
    }
}