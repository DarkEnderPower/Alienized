package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.elements.utils.ElementsUtils;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IInteractable;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IParent;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.GuiRender;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ListElement
    extends AbstractElement<ListElement>
    implements IInteractable, IParent {

    //TODO THIS
    private boolean vertical = true;
    private final List<ListEntry> entries = new ArrayList<>();
    private final ScrollValue scrollValue = new ScrollValue();
    @Nullable
    private ListSlider listSlider;

    @Override
    protected void renderElement(Area renderArea) {
        //GuiUtils.scissor(renderArea);
        entries.forEach(e -> e.getElement().render());
        //GL11.glDisable(GL11.GL_SCISSOR_TEST);

        GuiRender.drawBorder(renderArea, 4, 0, Color.BLACK);

        GuiRender.drawBorder(new Area(getX(), getY() + getSc(), getWidth(), getListHeight()), 1, 0, Color.RED);
    }

    @Override
    protected void updateElement() {
        scrollValue.update();

        //Sending fake mouse pos when List not hovered to prevent interactions with elements
        int x = -1;
        int y = -1;

        if(isMouseOver()) {
            x = mouseX;
            y = mouseY;
        }

        for(AbstractElement<?> e : getElements()) {
            e.update(x, y);
        }
    }

    @Override
    protected void buildElement() {
        updateElementsPos();
    }

    @Override
    public boolean onScroll(int scroll) {
        if(scrollValue.canBeScrolled()) {
            return false;
        }

        if(isMouseOver()) {
            scrollValue.onScroll(scroll);
            updateElementsPos();
            if(listSlider != null) {
                listSlider.updatePercent(scrollValue.getScrollPercent());
            }

            return true;
        }

        return false;
    }

    public ListElement vertical() {
        vertical = true;
        return getThis();
    }

    public ListElement horizontal() {
        vertical = false;
        return getThis();
    }

    public ListElement entry(AbstractElement<?> element, int margin, int height) {
        element.setParent(this);
        entries.add(new ListEntry(element, margin, height));

        updateScrollValue();

        return getThis();
    }

    private void updateScrollValue() {
        int v = getListHeight() - getHeight();
        if(v < 0) {
            v = 0;
        }

        scrollValue.updateMaxValue(v);
    }

    public void updateElementsPos() {
        int y = getSc();
//        System.out.println(getSc());
//        System.out.println(getListHeight() - getHeight());

        for (ListEntry entry : entries) {
            AbstractElement<?> element = entry.getElement();
            element.bounds(0, y, getWidth(), entry.getSize());
            y += element.getHeight() + entry.getMargin();
        }
    }

    //TODO RENAME
    private int getSc() {
        return (int) -(((double)(getListHeight() - getHeight()) / 100) * scrollValue.getScrollPercent());
    }

    @Override
    public List<AbstractElement<?>> getElements() {
        List<AbstractElement<?>> list = new ArrayList<>();
        entries.forEach(entry -> list.add(entry.getElement()));
        return list;
    }

    @Override
    public List<IInteractable> getInteractable() {
        return ElementsUtils.getInteractable(getWorkingElements());
    }

    public int getListHeight() {
        int listHeight = 0;

        for(ListEntry entry : entries) {
            listHeight += entry.getSize() + entry.getMargin();
        }

        if(entries.isEmpty()) {
            return 0;
        } else {
            return listHeight - entries.getLast().getMargin();
        }
    }

    /**
     * Get only elements what is visible on screen (inside List area)
     */
    private List<AbstractElement<?>> getWorkingElements() {
        List<AbstractElement<?>> out = new ArrayList<>();

        getElements().forEach(e -> {
            if(e.getActualBounds().interact(getActualBounds())) {
                out.add(e);
            }
        });

        return out;
    }

    public ScrollValue getScrollValue() {
        return scrollValue;
    }

    @Nullable
    public ListSlider getListSlider() {
        return listSlider;
    }

    public void setListSlider(@Nullable ListSlider listSlider) {
        this.listSlider = listSlider;
    }
}
