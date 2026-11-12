package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IInteractable;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;

import java.awt.*;

public class ListSlider
    extends AbstractElement<ListSlider>
    implements IInteractable {

    private ScrollValue scrollValue;
    private boolean vertical = true;
    private int size = 0;
    private final Area sliderArea = new Area();
    private boolean dragged = false;
    private int mouseOffset = 0;

    @Override
    protected void renderElement(Area renderArea) {
        //bg
        renderDrawable(new DrawableColor(Color.BLACK));


        Color sliderColor = (isSliderHovered()) ? Color.WHITE : Color.RED;
        //slider
        GuiRender.drawRect(sliderArea.getX(), sliderArea.getY(), sliderArea.getWidth(), sliderArea.getHeight(), 0, sliderColor);
    }

    @Override
    protected void updateElement() {
        if(dragged) {
            int a = mouseY - mouseOffset;

            if(a < getY()) {
                a = getY();
            }
            if(a > getY() + getHeight() - size) {
                a = getY() + getHeight() - size;
            }

            sliderArea.setY(a);
        }
    }

    @Override
    protected void buildElement() {
        sliderArea.setBounds(getX(), getY(), getWidth(), size);
    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
        if(isMouseOver() && mouseButton == 0) {
            if(isSliderHovered()) {
                dragged = true;
                mouseOffset = mouseY - getY();
            } else {
            //TODO MAKE TELEPORTATION

            }

            return true;
        }

        return false;
    }

    @Override
    public boolean onMouseClickEnd(int mouseButton) {
        if(dragged && mouseButton == 0) {
            dragged = false;
            return true;
        }

        return false;
    }

    public ListSlider size(int size) {
        this.size = size;
        return getThis();
    }

    public ListSlider vertical() {
        vertical = true;
        return getThis();
    }

    public ListSlider horizontal() {
        vertical = false;
        return getThis();
    }

    public ListSlider bindScrollValue(ScrollValue scrollValue) {
        this.scrollValue = scrollValue;
        return getThis();
    }

    private boolean isSliderHovered() {
        return sliderArea.contains(mouseX, mouseY);
    }
}
