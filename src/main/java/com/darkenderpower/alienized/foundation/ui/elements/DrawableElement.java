package com.darkenderpower.alienized.foundation.ui.elements;

import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.Area;

public class DrawableElement
    extends AbstractElement<DrawableElement> {

    private IDrawable drawable = IDrawable.BLANK;

    @Override
    protected void renderElement(Area renderArea) {
        renderDrawable(drawable);
    }

    public DrawableElement onClick(IDrawable drawable) {
        this.drawable = drawable;
        return getThis();
    }
}
