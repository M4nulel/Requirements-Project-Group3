package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;
import io.cucumber.datatable.DataTable;

public class PointSteps {
    private ChargingStationManager network = new ChargingStationManager();
    private ChargingStation station;
    private DataTable expected;
    @Given("an empty point inventory")
    public void empty() { network = new ChargingStationManager(); }
    @When("the owner installs these points at their stations")
    public void install(DataTable table) {
        expected = table;
        for (var row : table.asMaps()) {
            String name = row.get("station");
            network.add(name, name + " address");
            for (var mode : ChargingPoint.Mode.values()) {
                for (String id : row.get(mode.name()).split(",")) {
                    network.find(name).addPoint(new ChargingPoint(id, mode));
                }
            }
        }
    }
    @Then("all 33 points belong to the specified stations with the stated modes")
    public void inventory() {
        int total = 0;
        assertThat(network.all()).hasSize(10);
        for (var row : expected.asMaps()) {
            var points = network.find(row.get("station")).points();
            assertThat(points.size()).isBetween(2, 5);
            for (var mode : ChargingPoint.Mode.values()) {
                assertThat(points).filteredOn(p -> p.mode() == mode)
                        .extracting(ChargingPoint::id)
                        .containsExactlyInAnyOrder(row.get(mode.name()).split(","));
            }
            total += points.size();
        }
        assertThat(total).isEqualTo(33);
    }
    @Given("a station with points {string} and {string}")
    public void pair(String a, String b) {
        station = new ChargingStation("Park", "Parkweg 6");
        station.addPoint(new ChargingPoint(a, ChargingPoint.Mode.AC));
        station.addPoint(new ChargingPoint(b, ChargingPoint.Mode.DC));
    }
    @When("the owner sets {string} to {string}")
    public void set(String id, String status) {
        station.point(id).setStatus(ChargingPoint.Status.valueOf(status));
    }
    @Then("{string} shows {string} and {string} shows {string}")
    public void states(String a, String first, String b, String second) {
        assertThat(station.point(a).status().name()).isEqualTo(first);
        assertThat(station.point(b).status().name()).isEqualTo(second);
    }
    @When("the owner removes point {string}")
    public void remove(String id) { station.removePoint(id); }
    @Then("the station has only point {string}")
    public void remaining(String id) {
        assertThat(station.points()).extracting(ChargingPoint::id)
                .containsExactly(id);
    }
}