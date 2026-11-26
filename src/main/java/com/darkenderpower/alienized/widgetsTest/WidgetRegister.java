package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.widgetsTest.widgetData.IData;
import com.darkenderpower.alienized.widgetsTest.widgetData.IntData;
import com.darkenderpower.alienized.widgetsTest.widgetData.StringData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class WidgetRegister {

    private static final Map<String, WidgetRegistryEntry<?>> widgetRegistryEntries = new HashMap<>();

    public static void init() {
        Map<String, IData<?>> dataList = new HashMap<>();
        dataList.put("aboba", new StringData("ABBA"));
        dataList.put("aboba2", new IntData(34512));

        register(Alienized.asName("widgetTest"),
            WidgetTest::new,
            List.of("Test Widget"),
            Map.of(),
            dataList);
    }

    public static WidgetRegistryEntry<?> getById(String registryId) {
        return widgetRegistryEntries.get(registryId);
    }

    /**
     *
     * @param registryId Unique id to register widget, ideal would be - mod id + name
     * @param widget Widget supplier
     * @param description Description what will be shown when creating widget
     * @param fields Fields for initial data what widget might need, shown when creating widget
     * @param dataList List of data for widget, will be saved on disk
     */
    public static <W extends WidgetBase<W>> void  register(
        String registryId,
        Supplier<W> widget,
        List<String> description,
        Map<String, ValueField> fields,
        Map<String, IData<?>> dataList) {
        widgetRegistryEntries.put(registryId, new WidgetRegistryEntry<>(widget, description, fields, dataList));
    }
}
