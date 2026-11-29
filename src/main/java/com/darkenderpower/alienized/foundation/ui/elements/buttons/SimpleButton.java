package com.darkenderpower.alienized.foundation.ui.elements.buttons;

import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.ClickStage;
import com.darkenderpower.alienized.foundation.ui.utils.GuiUtils;


public class SimpleButton
    extends AbstractButton<SimpleButton> {

    protected Runnable onClick = () -> {};
    protected IDrawable drawable = IDrawable.BLANK;
    protected IDrawable hoveredDrawable;

    @Override
    protected void renderElement(Area renderArea) {
        if(!active) {
            renderDrawable(inactiveDrawable);
            return;
        }

        if(!isMouseOver()) {
            renderDrawable(drawable);
        } else {
            renderDrawable(hoveredDrawable);
        }
    }

    @Override
    public boolean onMouseClick(int mouseButton) {
        if(clickStage == ClickStage.BOTH) {
            return handleClick(mouseButton);
        }

        return false;
    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
        if(clickStage == ClickStage.END) {
            if(mouseButton == 0) {
                if(isMouseOver()) {
                    following = true;
                }
            }
        }

        if(clickStage == ClickStage.START) {
            return handleClick(mouseButton);
        }

        return false;
    }

    @Override
    public boolean onMouseClickEnd(int mouseButton) {
        if(following) {
            following = false;

            if(clickStage == ClickStage.END) {
                return handleClick(mouseButton);
            }
        }

        return false;
    }

    public boolean handleClick(int mouseButton) {
        if(!active) {
            return false;
        }

        if(isMouseOver()) {
            if(mouseButton == 0) {
                if(playSound) {
                    GuiUtils.playSound(sound, 1.0F);
                }

                onClick.run();
            }
        }

        return false;
    }

    @Override
    protected void buildElement() {
        if(hoveredDrawable == null) {
            hoveredDrawable = drawable;
        }
    }

    public SimpleButton onClick(Runnable onClick) {
        this.onClick = onClick;
        return getThis();
    }

    public SimpleButton drawable(IDrawable drawable) {
        this.drawable = drawable;
        return getThis();
    }

    public SimpleButton hoveredDrawable(IDrawable hoveredDrawable) {
        this.hoveredDrawable = hoveredDrawable;
        return getThis();
    }

}
