package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SiteManager {

    private List<Location> locations = new ArrayList<>();
    private long nextId = 1;

    public Location createLocation(String name, String address) {
        Location location = new Location(nextId, name, address);
        nextId++;
        locations.add(location);
        return location;
    }

    public void updateLocationDetails(Long id) {
        // kommt in einer spaeteren Iteration
    }

    public Location findById(Long id) {
        for (Location l : locations) {
            if (l.getLocationId().equals(id)) {
                return l;
            }
        }
        return null;
    }

    public List<Location> getLocations() {
        return locations;
    }

    // 10 Stationen fix im Code
    public void initStations() {
        createLocation("Wien Zentrum", "Stephansplatz 1, 1010 Wien");
        createLocation("Wien Nord", "Floridsdorfer Hauptstrasse 10, 1210 Wien");
        createLocation("Wien Sued", "Triester Strasse 50, 1100 Wien");
        createLocation("Graz Hbf", "Europaplatz 4, 8020 Graz");
        createLocation("Linz Mitte", "Landstrasse 20, 4020 Linz");
        createLocation("Salzburg Nord", "Alpenstrasse 15, 5020 Salzburg");
        createLocation("Innsbruck Ost", "Innstrasse 8, 6020 Innsbruck");
        createLocation("Klagenfurt", "Villacher Strasse 3, 9020 Klagenfurt");
        createLocation("St. Poelten", "Kremser Landstrasse 12, 3100 St. Poelten");
        createLocation("Bregenz", "Seestrasse 7, 6900 Bregenz");
    }

    // Auswahl der Station nach dem Login
    public Location selectStation(Scanner scanner) {
        System.out.println("Bitte waehle eine Ladestation:");
        for (Location l : locations) {
            System.out.println(l.getLocationId() + ") " + l.getDetails());
        }
        System.out.print("Deine Auswahl: ");

        Location chosen = null;
        try {
            Long id = Long.parseLong(scanner.nextLine().trim());
            chosen = findById(id);
        } catch (NumberFormatException e) {
            // keine Zahl eingegeben
        }

        if (chosen == null) {
            System.out.println("Diese Station gibt es nicht.");
        } else {
            System.out.println("Du hast gewaehlt: " + chosen.getName());
        }
        return chosen;
    }
}
