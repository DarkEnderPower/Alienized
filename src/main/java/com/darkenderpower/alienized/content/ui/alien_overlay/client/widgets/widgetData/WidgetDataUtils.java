package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.allData.ListData;
import com.darkenderpower.alienized.foundation.utils.Registry;

import java.util.ArrayList;
import java.util.List;

public class WidgetDataUtils {

    public static <V> void putDataInList(ListData listData, DataRegistryEntry<V> entry, V value) {
        IData<V> data = entry.get();
        data.setData(value);

        listData.data.add(new Registry<>(entry.registryId(), data));
    }

    public static List<?> getListData(ListData listData) {
        List<Object> list = new ArrayList<>();
        listData.data.forEach(data -> list.add(data.entry().getData()));

        return list;
    }

}
