package com.darkenderpower.alienized.widgetsTest.widgetData;

import java.util.function.Supplier;

public record DataRegistryEntry <T> (String registryId, Supplier<IData<T>> dataSupplier) {

    public IData<T> get() {
        return dataSupplier.get();
    }

}
