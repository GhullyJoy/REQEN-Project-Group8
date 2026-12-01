package org.example;

import java.util.ArrayList;
import java.util.List;

public class Location {

    private Long locationId;
    private String name;
    private String address;
    private List<ChargingPoint> chargingPoints = new ArrayList<>();

    public Location(Long locationId, String name, String address) {
        this.locationId = locationId;
        this.name = name;
        this.address = address;
    }

    public void addChargingPoint(ChargingPoint point) {
        chargingPoints.add(point);
    }

    public String getDetails() {
        return "Station " + locationId + ": " + name + ", " + address;
    }

    public Long getLocationId() {
        return locationId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public List<ChargingPoint> getChargingPoints() {
        return chargingPoints;
    }
}
