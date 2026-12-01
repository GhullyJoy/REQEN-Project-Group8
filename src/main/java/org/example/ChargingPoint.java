package org.example;

import java.util.List;

public class ChargingPoint {

    private final String evseId;
    private final String type; // z. B. "AC" oder "DC"
    private String status;     // "available", "occupied" oder "out of order"
    private Location location;

    private static final List<String> VALID_TYPES = List.of("AC", "DC");
    private static final List<String> VALID_STATUSES = List.of("available", "occupied", "out of order");

    public ChargingPoint(String evseId, String type, String status) {
        if (!VALID_TYPES.contains(type)) {
            throw new IllegalArgumentException("Ungueltiger Charging-Point-Typ: " + type);
        }
        if (!VALID_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Ungueltiger Status: " + status);
        }
        this.evseId = evseId;
        this.type = type;
        this.status = status;
    }

    public void setStatus(String newStatus) {
        if (!VALID_STATUSES.contains(newStatus)) {
            throw new IllegalArgumentException("Ungueltiger Status: " + newStatus);
        }
        this.status = newStatus;
    }

    public String getEvseId() {
        return evseId;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}