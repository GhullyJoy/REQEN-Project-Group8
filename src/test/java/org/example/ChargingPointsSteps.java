package org.example;

import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ChargingPointsSteps {

    private ElectricChargingStationNetwork network;
    private boolean lastAssignmentAccepted;
    private Location inspectedLocation;
    private int idCounter;

    @Before
    public void setUpScenario() {
        network = new ElectricChargingStationNetwork();
        lastAssignmentAccepted = false;
        inspectedLocation = null;
        idCounter = 1000;
    }

    private String nextEvseId() {
        idCounter++;
        return "EVSE-" + idCounter;
    }

    private void initSampleNetwork() {
        network = new ElectricChargingStationNetwork();

        // 10 Stationen mit jeweils 2 bis 5 Charging Points
        addSampleLocation(1L, "Station 1 - Wien Mitte", "Landstraßer Hauptstraße 1",
                List.of("AC", "DC"), List.of("available", "available"));
        addSampleLocation(2L, "Station 2 - Graz Süd", "Puntigamer Straße 10",
                List.of("AC", "DC", "DC"), List.of("available", "occupied", "available"));
        addSampleLocation(3L, "Station 3 - Linz West", "Unionstraße 25",
                List.of("AC", "AC", "DC", "DC"), List.of("available", "available", "out of order", "available"));
        addSampleLocation(4L, "Station 4 - Salzburg Nord", "Münchner Bundesstraße 40",
                List.of("AC", "AC", "DC", "DC", "DC"), List.of("available", "occupied", "available", "available", "available"));
        addSampleLocation(5L, "Station 5 - Innsbruck Ost", "Amraser Straße 12",
                List.of("AC", "DC"), List.of("available", "out of order"));
        addSampleLocation(6L, "Station 6 - Klagenfurt", "Völkermarkter Straße 88",
                List.of("AC", "AC", "DC"), List.of("available", "available", "occupied"));
        addSampleLocation(7L, "Station 7 - Villach", "Ossiacher Zeile 50",
                List.of("AC", "DC", "DC", "AC"), List.of("available", "available", "available", "occupied"));
        addSampleLocation(8L, "Station 8 - Bregenz", "Rheinstraße 33",
                List.of("AC", "AC", "AC", "DC", "DC"), List.of("available", "available", "occupied", "available", "out of order"));
        addSampleLocation(9L, "Station 9 - St. Pölten", "Kremser Landstraße 19",
                List.of("AC", "DC"), List.of("available", "available"));
        addSampleLocation(10L, "Station 10 - Eisenstadt", "Ruster Straße 7",
                List.of("AC", "AC", "DC", "DC"), List.of("available", "occupied", "available", "available"));

        // 5 registrierte Kunden
        network.registerCustomer("Anna Gruber");
        network.registerCustomer("Lukas Maier");
        network.registerCustomer("Miriam Bauer");
        network.registerCustomer("Tobias Wagner");
        network.registerCustomer("Elena Schmid");
    }

    private void addSampleLocation(Long id, String name, String address,
                                   List<String> types, List<String> statuses) {
        Location loc = new Location(id, name, address);
        network.addLocation(loc);
        for (int i = 0; i < types.size(); i++) {
            ChargingPoint cp = new ChargingPoint(nextEvseId(), types.get(i), statuses.get(i));
            network.assignChargingPoint(name, cp);
        }
    }

    @Given("the EV charging network is initialized with sample locations, charging points, and customers")
    public void theEVChargingNetworkIsInitializedWithSampleLocationsChargingPointsAndCustomers() {
        initSampleNetwork();
        assertThat(network.getLocations()).hasSize(10);
        assertThat(network.getCustomers()).hasSize(5);
    }

    @Given("a location {string} exists")
    public void aLocationExists(String locationName) {
        if (network.findLocationByName(locationName).isEmpty()) {
            network.addLocation(new Location((long) (network.getLocations().size() + 1), locationName, "Testadresse 1"));
        }
    }

    @When("{int} charging points of types {string}, {string}, and {string} with status {string} are assigned to {string}")
    public void chargingPointsOfTypesAndWithStatusAreAssignedTo(int count, String type1, String type2, String type3,
                                                                String status, String locationName) {
        List<String> types = List.of(type1, type2, type3).subList(0, Math.min(count, 3));
        boolean allAssigned = true;
        for (String type : types) {
            boolean assigned = network.assignChargingPoint(locationName, new ChargingPoint(nextEvseId(), type, status));
            if (!assigned) {
                allAssigned = false;
            }
        }
        lastAssignmentAccepted = allAssigned;
    }

    @Then("{string} has {int} charging points")
    public void hasChargingPoints(String locationName, int expectedCount) {
        Location loc = network.findLocationByName(locationName).orElseThrow();
        assertThat(loc.getChargingPoints()).hasSize(expectedCount);
    }

    @And("the charging point count at {string} is between {int} and {int}")
    public void theChargingPointCountAtIsBetweenAnd(String locationName, int min, int max) {
        Location loc = network.findLocationByName(locationName).orElseThrow();
        assertThat(loc.getChargingPoints().size()).isBetween(min, max);
    }

    @Given("a location {string} already has {int} charging points")
    public void aLocationAlreadyHasChargingPoints(String locationName, int count) {
        aLocationExists(locationName);
        Location loc = network.findLocationByName(locationName).orElseThrow();
        while (loc.getChargingPoints().size() < count) {
            network.assignChargingPoint(locationName, new ChargingPoint(nextEvseId(), "AC", "available"));
        }
        assertThat(loc.getChargingPoints()).hasSize(count);
    }

    @When("another charging point of type {string} with status {string} is added to {string}")
    public void anotherChargingPointOfTypeWithStatusIsAddedTo(String type, String status, String locationName) {
        lastAssignmentAccepted = network.assignChargingPoint(locationName, new ChargingPoint(nextEvseId(), type, status));
    }

    @Then("the assignment is rejected")
    public void theAssignmentIsRejected() {
        assertThat(lastAssignmentAccepted).isFalse();
    }

    @And("{string} still has {int} charging points")
    public void stillHasChargingPoints(String locationName, int expectedCount) {
        hasChargingPoints(locationName, expectedCount);
    }

    @Given("the sample network has {int} stations and {int} customers registered")
    public void theSampleNetworkHasStationsAndCustomersRegistered(int expectedStations, int expectedCustomers) {
        initSampleNetwork();
        assertThat(network.getLocations()).hasSize(expectedStations);
        assertThat(network.getCustomers()).hasSize(expectedCustomers);
    }

    @When("I inspect location {string}")
    public void iInspectLocation(String locationName) {
        inspectedLocation = network.findLocationByName(locationName).orElseThrow();
        assertThat(inspectedLocation).isNotNull();
    }

    @Then("it has {int} charging points")
    public void itHasChargingPoints(int expectedCount) {
        assertThat(inspectedLocation).isNotNull();
        assertThat(inspectedLocation.getChargingPoints()).hasSize(expectedCount);
    }

    @And("each charging point has a valid type in {string} or {string}")
    public void eachChargingPointHasAValidTypeInOr(String validType1, String validType2) {
        assertThat(inspectedLocation).isNotNull();
        assertThat(inspectedLocation.getChargingPoints())
                .extracting(ChargingPoint::getType)
                .allMatch(type -> type.equals(validType1) || type.equals(validType2));
    }

    @And("each charging point has a valid status in {string}, {string}, or {string}")
    public void eachChargingPointHasAValidStatusInOr(String s1, String s2, String s3) {
        assertThat(inspectedLocation).isNotNull();
        assertThat(inspectedLocation.getChargingPoints())
                .extracting(ChargingPoint::getStatus)
                .allMatch(status -> status.equals(s1) || status.equals(s2) || status.equals(s3));
    }

    @Given("a charging point {string} at {string} has status {string}")
    public void aChargingPointAtHasStatus(String evseId, String locationName, String status) {
        aLocationExists(locationName);
        ChargingPoint cp = network.findChargingPointById(evseId).orElseGet(() -> {
            ChargingPoint created = new ChargingPoint(evseId, "AC", status);
            network.assignChargingPoint(locationName, created);
            return created;
        });
        cp.setStatus(status);
        assertThat(cp.getStatus()).isEqualTo(status);
    }

    @When("the status of {string} is updated to {string}")
    public void theStatusOfIsUpdatedTo(String evseId, String newStatus) {
        ChargingPoint cp = network.findChargingPointById(evseId).orElseThrow();
        cp.setStatus(newStatus);
    }

    @Then("the status of {string} is {string}")
    public void theStatusOfIs(String evseId, String expectedStatus) {
        ChargingPoint cp = network.findChargingPointById(evseId).orElseThrow();
        assertThat(cp.getStatus()).isEqualTo(expectedStatus);
    }
}