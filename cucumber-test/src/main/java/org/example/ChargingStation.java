package org.example;

public class ChargingStation {
    private final String name;
    private final String address;

    public ChargingStation(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String name() { return name; }
    public String address() { return address; }
    
    private final java.util.List<ChargingPoint> points = new java.util.ArrayList<>();

    public void addPoint(ChargingPoint point) {
        points.add(point);
    }
    public java.util.List<ChargingPoint> points() {
        return java.util.List.copyOf(points);
    }
    public ChargingPoint point(String id) {
        return points.stream().filter(p -> p.id().equals(id))
                .findFirst().orElseThrow();
    }
    public void removePoint(String id) {
        points.removeIf(p -> p.id().equals(id));
    }

    private StationPricing pricing;
    public StationPricing pricing() { return pricing; }
    public void setPricing(StationPricing rates) {
        pricing = rates;    }
    public void changePricing(StationPricing rates) {
        setPricing(rates);    }
}