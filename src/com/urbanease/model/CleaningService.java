package com.urbanease.model;

public class CleaningService extends Service {

    private int areaSqFt;

    public CleaningService(String serviceId, String name, String description,
                           double basePrice, int areaSqFt) {
        super(serviceId, name, description, ServiceCategory.CLEANING, basePrice);
        this.areaSqFt = areaSqFt;
    }

    @Override
    public double calculatePrice() {
        return basePrice + areaSqFt * 2;
    }
}

