package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.foundation.utils.MathUtils;

public class ScrollValue {

    public static final boolean smoothScroll = true;

    private int value = 0;
    private int maxValue = 0;
    private int scrollPercent = 0;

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

        scrollPercent = MathUtils.percentFromTwo(value, maxValue);
    }

    public boolean canBeScrolled() {
        return maxValue < 0;
    }

    public void setScrollPercent(int scrollPercent) {
        this.scrollPercent = scrollPercent;
    }

    public int getScrollPercent() {
        return scrollPercent;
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
