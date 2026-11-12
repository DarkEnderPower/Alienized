package com.darkenderpower.alienized.foundation.ui.elements;

import com.darkenderpower.alienized.AllColors;
import com.darkenderpower.alienized.foundation.ui.elements.utils.IInteractable;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.GuiUtils;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;

import java.awt.*;

public class SimpleButton
    extends AbstractElement<SimpleButton>
    implements IInteractable {

    protected Runnable onClick = () -> {};

    protected boolean playSound = true;
    protected SoundEvent sound = SoundEvents.UI_BUTTON_CLICK;
    //todo timed
    protected Color color = AllColors.MOD_COLOR;

    @Override
    protected void renderElement(Area renderArea) {
        if(!isMouseOver()) {
            renderDrawable(new DrawableColor(color));
        } else {
            renderDrawable(new DrawableColor(AllColors.TEXT_COLOR));
        }
    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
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

    public SimpleButton onClick(Runnable onClick) {
        this.onClick = onClick;
        return getThis();
    }

    public SimpleButton playSound(boolean playSound) {
        this.playSound = playSound;
        return getThis();
    }

    public SimpleButton sound(SoundEvent sound) {
        this.sound = sound;
        return getThis();
    }

    public SimpleButton color(Color color) {
        this.color = color;
        return getThis();
    }
}
