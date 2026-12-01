package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import java.util.function.Supplier;

public record DataRegistryEntry <T> (String registryId, Supplier<IData<T>> dataSupplier) {

    public IData<T> get() {
        return dataSupplier.get();
    }

}
