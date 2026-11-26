package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;

import java.util.Map;

public abstract class WidgetBase <W extends WidgetBase<W>>
    extends AbstractElement<W>
    implements IListener {

    private String uuid;
    private WidgetData widgetData;

    //TODO
    private String displayName;
    //private OverlayTab tab;

    /**
     * Called when widget is created via Widget creation Gui to define basic values, such as name, tab, etc.
     */
    public final void applyFields(Map<String, ValueField> fields) {
        //TODO Перед отправкой нужно установить базовые парамметры
        applyExtraFields(fields);
    }

    protected void applyExtraFields(Map<String, ValueField> fields) {}

    public void onCreation() {
        bounds(
            widgetData.getIntData(Alienized.asName("x")),
            widgetData.getIntData(Alienized.asName("y")),
            widgetData.getIntData(Alienized.asName("width")),
            widgetData.getIntData(Alienized.asName("height"))
        );
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setWidgetData(WidgetData widgetData) {
        this.widgetData = widgetData;
    }

    public WidgetData getWidgetData() {
        return widgetData;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override
    public WidgetData updateData() {
        return getWidgetData();
    }

}
