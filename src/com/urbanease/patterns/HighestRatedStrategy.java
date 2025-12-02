package com.urbanease.patterns;

import com.urbanease.model.ServiceProvider;

import java.util.Comparator;
import java.util.List;

public class HighestRatedStrategy implements ProviderSelectionStrategy {
    @Override
    public ServiceProvider selectProvider(List<ServiceProvider> providers) {
        return providers.stream()
                .max(Comparator.comparingDouble(ServiceProvider::getRating))
                .orElse(null);
    }
}
