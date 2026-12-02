package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;
import io.cucumber.datatable.DataTable;
import java.util.ArrayList;
import java.util.List;

public class StationSteps {
    private ChargingStationManager manager = new ChargingStationManager();
    private final List<String> expected = new ArrayList<>();
    private List<ChargingStation> result;

    @Given("an empty station directory")
    public void empty() { manager = new ChargingStationManager(); }

    @When("the owner adds {string} at {string}")
    public void add(String name, String address) { manager.add(name, address); }

    @Then("the address of {string} is {string}")
    public void address(String name, String address) {
        assertThat(manager.find(name).address()).isEqualTo(address);
    }

    @Given("the following stations exist")
    public void stations(DataTable table) {
        for (var row : table.asMaps()) {
            manager.add(row.get("name"), row.get("address"));
            expected.add(row.get("name"));
        }
    }

    @When("the owner lists all stations")
    public void list() { result = manager.all(); }

    @Then("all listed station names match the ten examples")
    public void names() {
        assertThat(result).hasSize(10).extracting(ChargingStation::name)
                .containsExactlyInAnyOrderElementsOf(expected);
    }

    @When("the owner removes station {string}")
    public void remove(String name) { manager.remove(name); }

    @Then("the directory contains only {string}")
    public void only(String name) {
        assertThat(manager.all()).extracting(ChargingStation::name)
                .containsExactly(name);
    }
}
