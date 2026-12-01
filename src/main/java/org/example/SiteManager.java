package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SiteManager {
    private List<Location> locations = new ArrayList<>();
    private long nextId = 1;

    public Location createLocation(String name, String address) {
        Location l = new Location(nextId++, name, address);
        locations.add(l);
        return l;
    }

    public void updateLocationDetails(Long id) { /* optional for MVP */ }

    public Location findById(Long id) {
        return locations.stream().filter(l -> l.getLocationId().equals(id))
                .findFirst().orElse(null);
    }

    public List<Location> getLocations() { return locations; }

    // 10 hard-coded stations
    public void initStations() {
        createLocation("Wien Zentrum", "Stephansplatz 1, 1010 Wien");
        createLocation("Wien Nord", "Floridsdorfer Hauptstr. 10, 1210 Wien");
        createLocation("Wien Sued", "Triester Str. 50, 1100 Wien");
        createLocation("Graz Hbf", "Europaplatz 4, 8020 Graz");
        createLocation("Linz Mitte", "Landstrasse 20, 4020 Linz");
        createLocation("Salzburg Nord", "Alpenstrasse 15, 5020 Salzburg");
        createLocation("Innsbruck Ost", "Innstrasse 8, 6020 Innsbruck");
        createLocation("Klagenfurt", "Villacher Str. 3, 9020 Klagenfurt");
        createLocation("St. Poelten", "Kremser Landstr. 12, 3100 St. Poelten");
        createLocation("Bregenz", "Seestrasse 7, 6900 Bregenz");
    }

    // Interaction after login
    public Location selectStation(Scanner scanner) {
        System.out.println("Choose a charging station:");
        for (Location l : locations) {
            System.out.println(l.getLocationId() + ") " + l.getDetails());
        }
        System.out.print("Your choice: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        Location chosen = findById(id);
        if (chosen == null) {
            System.out.println("Invalid station.");
        }
        return chosen;
    }
}
