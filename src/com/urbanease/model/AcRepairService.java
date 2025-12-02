package com.urbanease.model;

public class AcRepairService extends Service {

    private boolean installation;

    public AcRepairService(String serviceId, String name, String description,
                           double basePrice, boolean installation) {
        super(serviceId, name, description, ServiceCategory.AC_REPAIR, basePrice);
        this.installation = installation;
    }

    @Override
    public double calculatePrice() {
        return installation ? basePrice + 500 : basePrice;
    }
}

