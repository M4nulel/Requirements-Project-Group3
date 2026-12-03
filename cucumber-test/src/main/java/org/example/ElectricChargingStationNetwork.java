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
        var nord = stations.find("Nord");
        nord.addPoint(new ChargingPoint("N01", ChargingPoint.Mode.AC));
        nord.addPoint(new ChargingPoint("N02", ChargingPoint.Mode.DC));
        System.out.println("Nord points: " + nord.points().size());
        var n02 = nord.point("N02");
        n02.setStatus(ChargingPoint.Status.OUT_OF_ORDER);
        System.out.println(n02.status());
        n02.setStatus(ChargingPoint.Status.AVAILABLE);
        System.out.println(n02.status());
        nord.addPoint(new ChargingPoint("TEMP", ChargingPoint.Mode.AC));
        nord.removePoint("TEMP");
        System.out.println("After removal: " + nord.points().size());
    }
}
