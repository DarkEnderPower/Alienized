package com.darkenderpower.alienized.foundation.ui.render.drawables;


import com.darkenderpower.alienized.foundation.ui.utils.Area;

public interface IDrawable {

    IDrawable BLANK = new DrawableBlank();

    void draw(int x, int y, int width, int height, int zLevel);

    default void draw(int x, int y, int width, int height) {
        draw(x, y, width, height, 0);
    }

    default void draw(Area area, int zLevel) {
        draw(area.getX(), area.getY(), area.getWidth(), area.getHeight(), zLevel);
    }

    default void draw(Area area) {
        draw(area.getX(), area.getY(), area.getWidth(), area.getHeight());
    }
}
