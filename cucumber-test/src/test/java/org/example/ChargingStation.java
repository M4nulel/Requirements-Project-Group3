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
}