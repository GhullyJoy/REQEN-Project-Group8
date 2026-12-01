package org.example;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class StationSteps {

    private SiteManager siteManager;
    private Location selectedStation;

    @Given("the station network is initialized")
    public void theStationNetworkIsInitialized() {
        siteManager = new SiteManager();
        siteManager.initStations();
    }

    @Then("there should be {int} stations")
    public void thereShouldBeStations(int expected) {
        assertThat(siteManager.getLocations().size()).isEqualTo(expected);
    }

    @Then("all station addresses should be unique")
    public void allStationAddressesShouldBeUnique() {
        Set<String> addresses = new HashSet<>();
        for (Location l : siteManager.getLocations()) {
            addresses.add(l.getAddress());
        }
        
        assertThat(addresses.size()).isEqualTo(siteManager.getLocations().size());
    }

    @When("the customer selects station {int}")
    public void theCustomerSelectsStation(int id) {
        selectedStation = siteManager.findById((long) id);
    }

    @Then("the selected station should be {string}")
    public void theSelectedStationShouldBe(String name) {
        assertThat(selectedStation).isNotNull();
        assertThat(selectedStation.getName()).isEqualTo(name);
    }
}
