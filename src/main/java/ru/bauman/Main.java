package ru.bauman;

import ru.bauman.model.Satellite;
import ru.bauman.service.SatelliteConstellation;

import static ru.bauman.model.SatelliteFactory.createSatellite;
import static ru.bauman.utils.ConsoleUtil.*;

public class Main {
    public static void main(String[] args) {
        printHeader("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        printSubHeader("СОЗДАНИЕ СПЕЦИАЛИЗИРОВАННЫХ СПУТНИКОВ:");

        Satellite comm1 = createSatellite("Связь-1", 0.85, 500.0, true, 0.0);
        Satellite comm2 = createSatellite("Связь-2", 0.75, 1000.0, true, 0.0);
        Satellite img1 = createSatellite("ДЗЗ-1", 0.92, 0.0, false, 2.5);
        Satellite img2 = createSatellite("ДЗЗ-2", 0.45, 0.0, false, 1.0);
        Satellite img3 = createSatellite("ДЗЗ-3", 0.15, 0.0, false, 0.5);

        printDivider();

        System.out.println("Создана спутниковая группировка: RU Basic");
        SatelliteConstellation constellation = new SatelliteConstellation("RU Basic");

        printDivider();

        printSubHeader("ФОРМИРОВАНИЕ ГРУППИРОВКИ:");
        constellation.addSatellite(comm1);
        constellation.addSatellite(comm2);
        constellation.addSatellite(img1);
        constellation.addSatellite(img2);
        constellation.addSatellite(img3);
        printDivider();

        System.out.println(constellation.getSatellites());
        printDivider();

        printSubHeader("АКТИВАЦИЯ СПУТНИКОВ:");
        activateSatellite(comm1);
        activateSatellite(comm2);
        activateSatellite(img1);
        activateSatellite(img2);
        activateSatellite(img3);

        System.out.println("ВЫПОЛНЕНИЕ МИССИЙ ГРУППИРОВКИ RU BASIC");
        System.out.println("==================================================");
        constellation.executeAllMissions();

        System.out.println(constellation.getSatellites());
    }

    private static void activateSatellite(Satellite s) {
        if (s.activate()) {
            printSuccess(String.format("%s: Активация успешна", s.getName()));
        } else {
            printError(String.format("%s: Ошибка активации (заряд: %.0f%%)", s.getName(), s.getBatteryLevel() * 100));
        }
    }
}