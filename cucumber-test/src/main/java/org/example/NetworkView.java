package org.example;

import java.util.ArrayList;
import java.util.List;

public class NetworkView {
    private final ChargingStationManager stations;

    public NetworkView(ChargingStationManager stations) {
        this.stations = stations;
    }

    public List<String> details(String name) {
        var station = stations.find(name);
        var lines = new ArrayList<String>();
        lines.add(station.name() + " at " + station.address());
        lines.add("AC " + rate(station.pricing(), ChargingPoint.Mode.AC)
                + " and DC " + rate(station.pricing(), ChargingPoint.Mode.DC));
        for (var point : station.points()) { lines.add(pointText(point)); }
        return lines;

    }
    public List<String> forOwner() {
        return networkStatus();
    }
    public List<String> forCustomer() {
        return networkStatus();
    }

    private List<String> networkStatus() {
        var lines = new ArrayList<String>();
        for (var station : stations.all()) {
            for (var point : station.points()) {
                lines.add(station.name() + " " + pointText(point) + " "
                        + rate(station.pricing(), point.mode()));
            }
        }
        return lines;
    }

    private String pointText(ChargingPoint point) {
        return point.id() + " " + point.mode() + " " + point.status();
    }
    private String rate(StationPricing pricing, ChargingPoint.Mode mode) {
        if (mode == ChargingPoint.Mode.AC) {
            return pricing.acEnergy() + "/" + pricing.acParking();
        }
        return pricing.dcEnergy() + "/" + pricing.dcParking();
    }
}
