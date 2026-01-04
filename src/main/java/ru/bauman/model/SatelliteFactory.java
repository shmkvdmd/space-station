package ru.bauman.model;

public final class SatelliteFactory {
    private SatelliteFactory() {
    }

    public static Satellite createSatellite(String name,
                                            double charge,
                                            double bandwidth,
                                            boolean isComm,
                                            double resolution) {
        Satellite satellite;
        if (isComm) {
            satellite = new CommunicationSatellite(name, charge, bandwidth);
        } else {
            satellite = new ImagingSatellite(name, charge, resolution);
        }
        System.out.printf("Создан спутник: %s (заряд: %.0f%%)%n", name, charge * 100);
        return satellite;
    }
}
