package com.darkenderpower.alienized.foundation.ui.elements.utils;


import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.Point;

public interface IPositioned<E> {

    Area getBounds();

    boolean isMouseOver();

    default E bounds(Area area) {
        getBounds().setBounds(area);
        return getThis();
    }

    default E bounds(int x, int y, int width, int height) {
        getBounds().setBounds(x, y, width, height);
        return getThis();
    }

    default E x(int x) {
        getBounds().setX(x);
        return getThis();
    }

    default E y(int y) {
        getBounds().setY(y);
        return getThis();
    }

    default E width(int width) {
        getBounds().setWidth(width);
        return getThis();
    }

    default E height(int height) {
        getBounds().setHeight(height);
        return getThis();
    }

    default E pos(int x, int y) {
        getBounds().setLocation(x, y);
        return getThis();
    }

    default E pos(Point p) {
        getBounds().setLocation(p.getX(), p.getY());
        return getThis();
    }

    default E size(int width, int height) {
        getBounds().setSize(width, height);
        return getThis();
    }

    default int getX() {
        return getBounds().getX();
    }

    default int getY() {
        return getBounds().getY();
    }

    default int getWidth() {
        return getBounds().getWidth();
    }

    default int getHeight() {
        return getBounds().getHeight();
    }

    @SuppressWarnings("unckecked")
    E getThis();
}
