package org.example;

public class ElectricChargingStationNetwork {
    public static void main(String[] args) {
        ChargingStationManager stations = new ChargingStationManager();
        stations.add("Nord", "Nordweg 1");
        System.out.println(stations.find("Nord").address());
        stations.add("Test", "Testweg 1");
        for (var s : stations.all()) {
            System.out.println(s.name());
        }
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
        var customers = new CustomerManager();
        customers.register("Anna Kern", "anna.kern@example.com");
        System.out.println(customers.find("anna.kern@example.com")
                .account().balanceInCents());
        for (var c : customers.all()) {
            System.out.println(c.name() + " " + c.email());
        }
        nord.setPricing(new StationPricing(40, 2, 60, 4));
        System.out.println(nord.pricing());
        nord.changePricing(new StationPricing(45, 3, 65, 5));
        System.out.println(nord.pricing());
        var view = new NetworkView(stations);
        view.details("Nord").forEach(System.out::println);
        System.out.println("Owner network status");
        view.forOwner().forEach(System.out::println);
        System.out.println("Customer network status");
        view.forCustomer().forEach(System.out::println);

    }
}
