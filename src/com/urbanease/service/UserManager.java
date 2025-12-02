package com.urbanease.service;

import com.urbanease.model.Customer;
import com.urbanease.model.ServiceCategory;
import com.urbanease.model.ServiceProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserManager {

    private List<Customer> customers = new ArrayList<>();
    private List<ServiceProvider> providers = new ArrayList<>();

    public void registerCustomer(Customer c) {
        customers.add(c);
    }

    public void registerProvider(ServiceProvider p) {
        providers.add(p);
    }

    public Customer loginCustomer(String email, String password) {
        return customers.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email)
                        && c.checkPassword(password))
                .findFirst()
                .orElse(null);
    }

    public ServiceProvider loginProvider(String email, String password) {
        return providers.stream()
                .filter(p -> p.getEmail().equalsIgnoreCase(email)
                        && p.checkPassword(password))
                .findFirst()
                .orElse(null);
    }

    public List<ServiceProvider> getProvidersForCategory(ServiceCategory category) {
        return providers.stream()
                .filter(p -> p.getCategories().contains(category))
                .collect(Collectors.toList());
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public List<ServiceProvider> getAllProviders() {
        return providers;
    }
}
