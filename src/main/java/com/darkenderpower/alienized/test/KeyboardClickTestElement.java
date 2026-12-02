package com.darkenderpower.alienized.test;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.render.drawables.DrawableColor;
import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.ClickStage;
import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;
import com.darkenderpower.alienized.foundation.utils.Pair;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;

public class KeyboardClickTestElement
    extends AbstractElement<KeyboardClickTestElement>
    implements IInteractable {

    protected boolean active = true;
    protected IDrawable inactiveDrawable = IDrawable.BLANK;
    protected ClickStage clickStage = ClickStage.START;
    protected boolean following = false;

    //private BiPredicate<Integer, KeyboardClickTestElement> onClick;

    private final List<Pair<Integer, Runnable>> actions = new ArrayList<>();

    @Override
    protected void renderElement(Area renderArea) {
        renderDrawable(new DrawableColor(Color.RED));
    }

    @Override
    public boolean onKeyboardClick(char typedChar, int keycode) {
        if(clickStage == ClickStage.BOTH) {
            return handleClick(keycode);
        }

        return false;
    }

    @Override
    public boolean onKeyboardClickStart(char typedChar, int keycode) {
        if(clickStage == ClickStage.START) {
            return handleClick(keycode);
        }

        return false;
    }

    @Override
    public boolean onKeyboardClickEnd(char typedChar, int keycode) {
        if(clickStage == ClickStage.END) {
            return handleClick(keycode);
        }

        return false;
    }

    public boolean handleClick(int keycode) {
        boolean b = false;

        for(Pair<Integer, Runnable> pair : actions) {
            if(pair.first() == keycode) {
                pair.second().run();
                b = true;
            }
        }

        return b;
        //Test
        //return onClick.test(keycode, this);
    }

    public KeyboardClickTestElement onClick(int keycode, Runnable action) {
        actions.add(new Pair<>(keycode, action));
        return getThis();
    }

    public KeyboardClickTestElement clickStage(ClickStage clickStage) {
        this.clickStage = clickStage;
        return getThis();
    }

    //Just test. Dont need rn
//    private KeyboardClickTestElement onClickTesting(BiPredicate<Integer, KeyboardClickTestElement> onClick) {
//        this.onClick = onClick;
//        return getThis();
//    }
}
