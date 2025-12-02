package com.urbanease.patterns;

import com.urbanease.model.ServiceProvider;

import java.util.Comparator;
import java.util.List;

public class LowestPriceStrategy implements ProviderSelectionStrategy {
    @Override
    public ServiceProvider selectProvider(List<ServiceProvider> providers) {
        return providers.stream()
                .min(Comparator.comparingDouble(ServiceProvider::getBasePricePerJob))
                .orElse(null);
    }
}
