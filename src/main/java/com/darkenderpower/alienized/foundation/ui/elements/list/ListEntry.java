package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.utils.Area;

public class ListEntry {

    private AbstractElement<?> element;
    private int margin;
    private int size;

    public ListEntry(AbstractElement<?> element, int margin, int size) {
        this.element = element;
        this.margin = margin;
        this.size = size;
    }

    public void setElement(AbstractElement<?> element, Area area) {
        this.element = element;
        area.setBounds(area);
    }

    public AbstractElement<?> getElement() {
        return element;
    }

    public void setMargin(int margin) {
        this.margin = margin;
    }

    public int getMargin() {
        return margin;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
