package com.urbanease.patterns;

import com.urbanease.model.ServiceProvider;
import java.util.List;

public interface ProviderSelectionStrategy {
    ServiceProvider selectProvider(List<ServiceProvider> providers);
}
