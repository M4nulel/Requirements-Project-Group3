package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;

public class PricingSteps {
    private final ChargingStationManager manager = new ChargingStationManager();

    @Given("pricing stations Nord and Sued exist")
    public void stations() {
        manager.add("Nord", "Nordweg 1");
        manager.add("Sued", "Suedweg 2");
    }

    @When("the owner sets tariffs for {string} to {int}, {int}, {int}, {int}")
    public void set(String name, int a, int b, int c, int d) {
        manager.find(name).setPricing(new StationPricing(a, b, c, d));
    }

    @When("the owner changes tariffs for {string} to {int}, {int}, {int}, {int}")
    public void change(String name, int a, int b, int c, int d) {
        manager.find(name).changePricing(new StationPricing(a, b, c, d));
    }

    @Then("{string} charges {int}, {int}, {int}, {int}")
    public void check(String name, int a, int b, int c, int d) {
        assertThat(manager.find(name).pricing())
                .isEqualTo(new StationPricing(a, b, c, d));
    }
}