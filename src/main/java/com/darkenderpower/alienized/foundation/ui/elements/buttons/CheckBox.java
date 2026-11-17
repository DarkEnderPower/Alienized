package com.darkenderpower.alienized.foundation.ui.elements.buttons;

import com.darkenderpower.alienized.foundation.ui.utils.Area;

public class CheckBox
    extends AbstractButton<CheckBox> {

    private boolean checked = false;

    @Override
    protected void renderElement(Area renderArea) {

    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }
}
