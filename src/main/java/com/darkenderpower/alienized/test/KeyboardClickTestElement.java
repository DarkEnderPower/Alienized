package com.darkenderpower.alienized.test;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;

import java.awt.*;

public class KeyboardClickTestElement
    extends AbstractElement<KeyboardClickTestElement>
    implements IInteractable {

    @Override
    protected void renderElement(Area renderArea) {
        renderDrawable(new DrawableColor(Color.RED));
    }


    @Override
    public boolean onKeyboardClick(char typedChar, int keycode) {
        return IInteractable.super.onKeyboardClick(typedChar, keycode);
    }

    @Override
    public boolean onKeyboardClickStart(char typedChar, int keycode) {
        return IInteractable.super.onKeyboardClickStart(typedChar, keycode);
    }

    @Override
    public boolean onKeyboardClickEnd(char typedChar, int keycode) {
        return IInteractable.super.onKeyboardClickEnd(typedChar, keycode);
    }
}
