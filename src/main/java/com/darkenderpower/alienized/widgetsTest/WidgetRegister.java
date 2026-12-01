package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.widgetsTest.widgetData.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class WidgetRegister {

    private static final Map<String, WidgetRegistryEntry<?>> widgetRegistryEntries = new HashMap<>();

    public static void init() {
        register(
            Alienized.asName("widgetTest"),
            WidgetTest::new,
            List.of("Test Widget"),
            List.of(),
            new WidgetData()
                .data("aboba", AllDataTypes.StringData, "ABBA")
                .data("aboba2", AllDataTypes.IntData, 34512)
        );
    }

    public static WidgetRegistryEntry<?> getById(String registryId) {
        return widgetRegistryEntries.get(registryId);
    }

    public static <W extends WidgetBase<W>> void  register(
        String registryId,
        Supplier<W> widget,
        List<String> description,
        //TODO
        List<ValueField> fields,
        WidgetData widgetData) {
        widgetRegistryEntries.put(registryId, new WidgetRegistryEntry<>(widget, description, fields, widgetData));
    }
}
