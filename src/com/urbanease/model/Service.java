package com.urbanease.model;

public abstract class Service {
    protected String serviceId;
    protected String name;
    protected String description;
    protected ServiceCategory category;
    protected double basePrice;

    public Service(String serviceId, String name, String description,
                   ServiceCategory category, double basePrice) {
        this.serviceId = serviceId;
        this.name = name;
        this.description = description;
        this.category = category;
        this.basePrice = basePrice;
    }

    public String getServiceId() { return serviceId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public ServiceCategory getCategory() { return category; }

    public abstract double calculatePrice();

    @Override
    public String toString() {
        return name + " (" + category + ") - base ₹" + basePrice;
    }
}

