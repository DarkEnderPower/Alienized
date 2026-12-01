package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetRegistry;


import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.WidgetBase;

import java.util.List;
import java.util.function.Supplier;

public record WidgetRegistryEntry<W extends WidgetBase<W>> (
    Supplier<W> widget,
    List<String> description,
    List<ValueField> fields,
    WidgetData widgetData) {

}
