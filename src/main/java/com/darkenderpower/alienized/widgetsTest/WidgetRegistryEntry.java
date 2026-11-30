package com.darkenderpower.alienized.widgetsTest;


import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;

import java.util.List;
import java.util.function.Supplier;

public record WidgetRegistryEntry<W extends WidgetBase<W>> (
    Supplier<W> widget,
    List<String> description,
    List<ValueField> fields,
    WidgetData widgetData) {

}
