package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ElectricChargingStationNetwork {

    private final List<Location> locations = new ArrayList<>();
    private final List<String> customers = new ArrayList<>(); // kann spaeter durch eine Customer-Klasse ersetzt werden

    public void addLocation(Location location) {
        if (location != null && findLocationByName(location.getName()).isEmpty()) {
            locations.add(location);
        }
    }

    public Optional<Location> findLocationByName(String name) {
        return locations.stream()
                .filter(loc -> loc.getName().equals(name))
                .findFirst();
    }

    public Optional<ChargingPoint> findChargingPointById(String evseId) {
        return locations.stream()
                .flatMap(loc -> loc.getChargingPoints().stream())
                .filter(cp -> cp.getEvseId().equals(evseId))
                .findFirst();
    }

    public boolean assignChargingPoint(String locationName, ChargingPoint point) {
        Optional<Location> locationOpt = findLocationByName(locationName);
        if (locationOpt.isEmpty() || point == null) {
            return false;
        }

        Location location = locationOpt.get();
        if (location.getChargingPoints().size() >= 5) {
            return false; // maximal 5 Ladepunkte pro Station erlaubt
        }

        point.setLocation(location);
        location.addChargingPoint(point);
        return true;
    }

    public boolean hasValidChargingPointCount(String locationName) {
        return findLocationByName(locationName)
                .map(loc -> {
                    int count = loc.getChargingPoints().size();
                    return count >= 2 && count <= 5;
                })
                .orElse(false);
    }

    public void registerCustomer(String customerName) {
        if (customerName != null && !customerName.isBlank() && !customers.contains(customerName)) {
            customers.add(customerName);
        }
    }

    public List<Location> getLocations() {
        return locations;
    }

    public List<String> getCustomers() {
        return customers;
    }
}