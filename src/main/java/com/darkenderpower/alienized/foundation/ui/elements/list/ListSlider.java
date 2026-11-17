package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IInteractable;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;
import com.darkenderpower.alienized.foundation.utils.MathUtils;

import java.awt.*;

public class ListSlider
    extends AbstractElement<ListSlider>
    implements IInteractable {

    private final boolean vertical;
    private int size = 0;
    private final ListElement listElement;

    private final Area sliderArea = new Area();
    private boolean dragged = false;
    private int mouseOffset = 0;

    public ListSlider(boolean vertical, int size, ListElement listElement) {
        this.vertical = vertical;
        this.size = size;
        this.listElement = listElement;
        listElement.setListSlider(this);
    }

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

            int b = (sliderArea.getY()) - getY();
            listElement.getScrollValue().setScrollPercent(MathUtils.percentFromTwo(b, getHeight() - sliderArea.getHeight()));
            listElement.updateElementsPos();
        }
    }

    @Override
    protected void buildElement() {
        sliderArea.setBounds(getX(), getY(), getWidth(), size);
    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
        if(listElement.getScrollValue().canBeScrolled()) {
            return false;
        }

        if(isMouseOver() && mouseButton == 0) {
            dragged = true;

            if(isSliderHovered()) {
                mouseOffset = mouseY - sliderArea.getY();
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

    @Override
    public boolean onScroll(int scroll) {
        if(listElement.getScrollValue().canBeScrolled()) {
            return false;
        }

        if(isMouseOver()) {
            listElement.getScrollValue().onScroll(scroll);
            listElement.updateElementsPos();
            updatePercent(listElement.getScrollValue().getScrollPercent());


            return true;
        }

        return false;
    }

    //TODO RENAME
    public void updatePercent(int percent) {
        sliderArea.setY((int) (getY() + (((double)(getHeight() - sliderArea.getHeight()) / 100) * percent)));
    }

    //TODO SHOULD UPDATE SCROLL
    //TODO PROBABLE REMOVE
    public void setSize(int size) {
        this.size = size;
    }

    private boolean isSliderHovered() {
        return sliderArea.contains(mouseX, mouseY);
    }
}
