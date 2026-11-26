package com.darkenderpower.alienized.widgetsTest;


import com.darkenderpower.alienized.widgetsTest.widgetData.IData;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public record WidgetRegistryEntry<W extends WidgetBase<W>> (
    Supplier<W> widget,
    List<String> description,
    Map<String, ValueField> fields,
    Map<String, IData<?>> dataList) {

}
