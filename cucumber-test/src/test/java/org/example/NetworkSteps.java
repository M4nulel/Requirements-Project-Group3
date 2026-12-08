package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;
import io.cucumber.datatable.DataTable;
import java.util.List;

public class NetworkSteps {
    private final ChargingStationManager stations = new ChargingStationManager();
    private final NetworkView view = new NetworkView(stations);
    private List<String> result;

    @Given("the network view contains Nord and Sued with tariffs and points")
    public void network() {
        stations.add("Nord", "Nordweg 1");
        stations.add("Sued", "Suedweg 2");
        var nord = stations.find("Nord");
        var sued = stations.find("Sued");
        nord.setPricing(new StationPricing(40, 2, 60, 4));
        sued.setPricing(new StationPricing(42, 2, 62, 4));
        nord.addPoint(new ChargingPoint("N01", ChargingPoint.Mode.AC));
        nord.addPoint(new ChargingPoint("N02", ChargingPoint.Mode.DC));
        nord.point("N02").setStatus(ChargingPoint.Status.OUT_OF_ORDER);
        sued.addPoint(new ChargingPoint("S01", ChargingPoint.Mode.AC));
        sued.addPoint(new ChargingPoint("S02", ChargingPoint.Mode.DC));
        sued.addPoint(new ChargingPoint("S03", ChargingPoint.Mode.AC));
    }

    @When("the owner opens details for {string}")
    public void details(String name) { result = view.details(name); }

    @Then("the station details are")
    public void checkDetails(DataTable table) {
        assertThat(result).containsExactlyInAnyOrderElementsOf(table.asList());
    }

    @When("the owner requests the network status")
    public void owner() { result = view.forOwner(); }

    @When("a customer requests the network status")
    public void customer() { result = view.forCustomer(); }

    @Then("the network overview contains exactly")
    public void checkStatus(DataTable table) {
        assertThat(result).containsExactlyInAnyOrderElementsOf(table.asList());
    }
}

