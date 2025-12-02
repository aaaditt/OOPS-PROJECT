package com.urbanease.service;

import com.urbanease.model.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ServiceCatalog {

    private List<Service> services = new ArrayList<>();

    public void addService(Service service) {
        services.add(service);
    }

    public List<Service> getAllServices() {
        return services;
    }

    public List<Service> searchServices(String query) {
        String q = query.toLowerCase().trim();
        return services.stream()
                .filter(s -> s.getName().toLowerCase().contains(q)
                        || s.getDescription().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }
}
