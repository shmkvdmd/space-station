package ru.bauman.service;

import ru.bauman.model.Satellite;

import java.util.ArrayList;
import java.util.List;

import static ru.bauman.utils.ConsoleUtil.printError;

public class SatelliteConstellation {
    private final String constellationName;
    private final List<Satellite> satellites;

    public SatelliteConstellation(String constellationName) {
        this.constellationName = constellationName;
        this.satellites = new ArrayList<>();
    }

    public void addSatellite(Satellite satellite) {
        satellites.add(satellite);
        System.out.printf("%s добавлен в группировку '%s'%n", satellite.getName(), constellationName);
    }

    public List<Satellite> getSatellites() {
        return new ArrayList<>(satellites);
    }

    public void executeAllMissions() {
        satellites.forEach(satellite -> {
            if (satellite.isActive()) {
                satellite.performMission();
            } else {
                printError(String.format("%s: Не может выполнить съемку - не активен", satellite.getName()));
            }
        });
    }
}