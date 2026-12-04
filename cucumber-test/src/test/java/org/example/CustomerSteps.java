package org.example;

import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;
import io.cucumber.datatable.DataTable;
import java.util.HashSet;
import java.util.List;

public class CustomerSteps {
    private final CustomerManager manager = new CustomerManager();
    private DataTable people;
    private List<Customer> result;

    @Given("these five people want to register")
    public void people(DataTable table) { people = table; }

    @When("all five people register with their name and email")
    public void register() {
        for (var row : people.asMaps()) {
            manager.register(row.get("name"), row.get("email"));
        }
    }

    @Then("each person has their own account with a zero balance")
    public void accounts() {
        var accounts = new HashSet<CustomerAccount>();
        for (var row : people.asMaps()) {
            var customer = manager.find(row.get("email"));
            assertThat(customer.name()).isEqualTo(row.get("name"));
            assertThat(customer.email()).isEqualTo(row.get("email"));
            assertThat(customer.account().balanceInCents()).isZero();
            accounts.add(customer.account());
        }
        assertThat(accounts).hasSize(5);
    }

    @When("the owner lists all customers")
    public void list() { result = manager.all(); }

    @Then("the list contains exactly the five names and emails")
    public void details() {
        assertThat(result).hasSize(5);
        for (var row : people.asMaps()) {
            assertThat(result).anyMatch(c -> c.name().equals(row.get("name"))
                    && c.email().equals(row.get("email")));
        }
    }
}