package org.example;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ChargingStationManager {
    private final Map<String, ChargingStation> stations = new LinkedHashMap<>();

    public void add(String name, String address) {
        stations.put(name, new ChargingStation(name, address));
    }

    public ChargingStation find(String name) { return stations.get(name); }

    public List<ChargingStation> all() {
        return List.copyOf(stations.values());
    }

    public void remove(String name) {
        stations.remove(name);
    }
}