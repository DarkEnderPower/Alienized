package com.darkenderpower.alienized.foundation.ui.elements.list;

import com.darkenderpower.alienized.AlienizedConfig;
import com.darkenderpower.alienized.foundation.utils.MathUtils;

public class ScrollValue {

    public static final boolean smoothScroll = true;

    private int scroll = 0;
    private int maxScroll = 0;
    private int scrollPercent = 0;

    //TODO MAKE SMOOTH SCROLLING, ALSO CONFIG ENTRY FOR THIS
    public void update() {

    }

    public void onScroll(int scroll) {
        int a = 0;
        if(scroll < 0) {
            a -= 20;
        } else {
            a += 20;
        }

        if(AlienizedConfig.guiConfigs.generalGuiConfigs.inverseScrolling) {
            this.scroll -= a;
        } else {
            this.scroll += a;
        }

        if(this.scroll < 0) {
            this.scroll = 0;
        }

        if(this.scroll > maxScroll) {
            this.scroll = maxScroll;
        }

        scrollPercent = MathUtils.percentFromTwo(this.scroll, maxScroll);
    }

    public boolean canBeScrolled() {
        return maxScroll < 0;
    }

    public void setScrollPercent(int scrollPercent) {
        this.scrollPercent = scrollPercent;
    }

    public int getScrollPercent() {
        return scrollPercent;
    }

    public void updateMaxValue(int maxValue) {
        this.maxScroll = maxValue;
    }

    public int getScroll() {
        return scroll;
    }

    public int getMaxScroll() {
        return maxScroll;
    }
}
