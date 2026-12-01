package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.allWidgets;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.WidgetBase;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetRegistry.ValueField;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;

import java.awt.*;
import java.util.Map;


public class WidgetTest
    extends WidgetBase<WidgetTest>
    implements IInteractable {

    @Override
    protected void renderElement(Area renderArea) {
        renderDrawable(new DrawableColor(Color.GREEN));
    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
        if(isMouseOver()) {


            return true;
        }

        return false;
    }

    @Override
    protected void applyExtraFields(Map<String, ValueField> fields) {

    }

}
