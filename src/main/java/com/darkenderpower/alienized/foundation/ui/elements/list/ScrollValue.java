package com.darkenderpower.alienized.foundation.ui.elements.list;

public class ScrollValue {

    private int value = 0;
    private int maxValue = 0;

    //TODO MAKE SMOOTH SCROLLING, ALSO CONFIG ENTRY FOR THIS
    public void update() {

    }

    public void onScroll(int scroll) {
        if(scroll < 0) {
            value -= 20;
        } else {
            value += 20;
        }

        if(value < 0) {
            value = 0;
        }

        if(value > maxValue) {
            value = maxValue;
        }
    }

    public void updateMaxValue(int maxValue) {
        this.maxValue = maxValue;
    }

    public int getValue() {
        return value;
    }

    public int getMaxValue() {
        return maxValue;
    }
}
