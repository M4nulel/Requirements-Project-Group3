package org.example;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

public class CustomerManager {
    private final Map<String, Customer> customers = new LinkedHashMap<>();

    public void register(String name, String email) {
        customers.put(email, new Customer(name, email, new CustomerAccount()));
    }

    public Customer find(String email) {
        return customers.get(email);
    }

    public List<Customer> all() {
        return List.copyOf(customers.values());
    }
}