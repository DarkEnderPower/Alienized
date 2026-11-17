package com.darkenderpower.alienized.foundation.ui.elements.buttons;

import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.GuiUtils;

import java.util.ArrayList;
import java.util.List;

public class StateButton
    extends AbstractButton<StateButton> {

    private final List<State> states = new ArrayList<>();
    private State activeState;

    private int initStateIndex = 0;

    @Override
    protected void renderElement(Area renderArea) {
        if(!active) {
            renderDrawable(inactiveDrawable);
            return;
        }

        if(!isMouseOver()) {
            renderDrawable(activeState.hoveredDrawable);
        } else {
            renderDrawable(activeState.drawable);
        }

    }

    @Override
    public boolean onMouseClickStart(int mouseButton) {
        if(!active) {
            return false;
        }

        if(isMouseOver()) {
            if(mouseButton == 0) {
                if(playSound) {
                    GuiUtils.playSound(sound, 1.0F);
                }

                activeState.onClick.run();
                nextState();
            }
        }

        return false;
    }

    @Override
    protected void buildElement() {
        activeState = states.get(initStateIndex);
    }

    private void nextState() {
        if(states.size() == 1) {
            return;
        }

        int index = states.indexOf(activeState);

        if(index == states.size() - 1) {
            activeState = states.getFirst();
        } else {
            activeState = states.get(index + 1);
        }
    }

    public StateButton state(State state) {
        states.add(state);
        return getThis();
    }

    public StateButton initState(int initStateIndex) {
        this.initStateIndex = initStateIndex;
        return getThis();
    }

    public State getActiveState() {
        return activeState;
    }

    public static class State {

        private final IDrawable drawable;
        private final IDrawable hoveredDrawable;
        private final Runnable onClick;

        public State(IDrawable drawable, IDrawable hoveredDrawable, Runnable onClick) {
            this.drawable = drawable;
            this.hoveredDrawable = hoveredDrawable;
            this.onClick = onClick;
        }

        public State(IDrawable drawable, Runnable onClick) {
            this.drawable = drawable;
            this.hoveredDrawable = drawable;
            this.onClick = onClick;
        }
    }
}
