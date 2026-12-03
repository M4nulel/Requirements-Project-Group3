package org.example;

public class ChargingPoint {
    public enum Mode { AC, DC }
    public enum Status { AVAILABLE, OUT_OF_ORDER, OCCUPIED }

    private final String id;
    private final Mode mode;
    private Status status = Status.AVAILABLE;

    public ChargingPoint(String id, Mode mode) {
        this.id = id;
        this.mode = mode;
    }
    public String id() { return id; }
    public Mode mode() { return mode; }
    public Status status() { return status; }
    public void setStatus(Status value) {
        throw new UnsupportedOperationException("US-09");
    }
}