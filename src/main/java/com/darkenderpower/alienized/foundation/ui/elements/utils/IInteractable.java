package com.darkenderpower.alienized.foundation.ui.elements.utils;

public interface IInteractable {

    default boolean onMouseClick(int mouseButton) {
        return false;
    }

    default boolean onMouseClickStart(int mouseButton) {
        return false;
    }

    default boolean onMouseClickEnd(int mouseButton) {
        return false;
    }

    //TODO REMOVE?
    default void mouseClickMove(int mouseButton, long timeSinceLastClick) {}

    default boolean onScroll(int scroll) {
        return false;
    }

    default boolean onKeyboardClick(char typedChar, int keycode) {
        return false;
    }

    default boolean onKeyboardClickStart(char typedChar, int keycode) {
        return false;
    }

    default boolean onKeyboardClickEnd(char typedChar, int keycode) {
        return false;
    }
}
