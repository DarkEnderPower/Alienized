package com.darkenderpower.alienized.foundation.ui.utils;

public class Dimension {

    private int width;
    private int height;


    public Dimension(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Dimension() {
        this(0, 0);
    }

    public Dimension(Dimension d) {
        this(d.getWidth(), d.getHeight());}

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public Dimension getSize() {
        return new Dimension(this);
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setSize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setSize(Dimension d) {
        setSize(d.getWidth(), d.getHeight());
    }

    public void expand(int widthX, int heightX) {
        width += widthX;
        height += heightX;
    }

}
