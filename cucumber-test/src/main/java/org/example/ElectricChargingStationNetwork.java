package org.example;

public class ElectricChargingStationNetwork {
    public static void main(String[] args) {
        ChargingStationManager stations = new ChargingStationManager();
        stations.add("Nord", "Nordweg 1");
        System.out.println(stations.find("Nord").address());
        stations.add("Test", "Testweg 1");
        for (var s : stations.all()) { System.out.println(s.name()); }
        stations.remove("Test");
        System.out.println("Remaining stations: " + stations.all().size());
    }
}
