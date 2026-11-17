package com.darkenderpower.alienized.foundation.ui.elements.buttons;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;

public abstract class AbstractButton <E extends AbstractButton<E>>
    extends AbstractElement<E>
    implements IInteractable {

    protected boolean active = true;
    protected IDrawable inactiveDrawable = IDrawable.BLANK;

    protected boolean playSound = true;
    protected SoundEvent sound = SoundEvents.UI_BUTTON_CLICK;

    public E active(Boolean active) {
        this.active = active;
        return getThis();
    }

    public E inactiveDrawable(IDrawable drawable) {
        this.inactiveDrawable = drawable;
        return getThis();
    }

    public E playSound(boolean playSound) {
        this.playSound = playSound;
        return getThis();
    }

    public E sound(SoundEvent sound) {
        this.sound = sound;
        return getThis();
    }
}
