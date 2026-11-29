package com.darkenderpower.alienized.foundation.ui.sem;

import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import java.util.List;


public class InputHandler {

    public boolean handleMouseInput(IInteractable interactable) {
        return handleMouseInput(List.of(interactable));
    }

    //todo all this code doesn't imply zLevel of element,
    // if multiple under mouse all will be activated
    public boolean handleMouseInput(List<IInteractable> list) {
        int mouseButton = Mouse.getEventButton();
        int scroll = Mouse.getEventDWheel();
        boolean keyState = Mouse.getEventButtonState();

        boolean b = false;

        if(scroll != 0) {
            for (IInteractable element : list) {
                b = element.onScroll(scroll);
            }
        }

        if(b) {
            return true;
        }

        for (IInteractable element : list) {
            if(element.onMouseClick(mouseButton)){
                b = true;
            }
        }

        if(b) {
            return true;
        }

        if(keyState) {
            for (IInteractable element : list) {
                if(element.onMouseClickStart(mouseButton)){
                    b = true;
                }

            }
        } else {
            for (IInteractable element : list) {
                if(element.onMouseClickEnd(mouseButton)){
                    b = true;
                }
            }
        }

        return b;
    }

    public boolean handleKeyboardInput(IInteractable interactable) {
        return handleKeyboardInput(List.of(interactable));
    }

    public boolean handleKeyboardInput(List<IInteractable> list) {
        char typedChar = Keyboard.getEventCharacter();
        int keyCode = Keyboard.getEventKey();
        boolean keyState = Keyboard.getEventKeyState();


        boolean b = false;

        for (IInteractable element : list) {
            if(element.onKeyboardClick(typedChar, keyCode)){
                b = true;
            }
        }

        if(b) {
            return true;
        }

        if(keyState) {
            for (IInteractable element : list) {
                if(element.onKeyboardClickStart(typedChar, keyCode)){
                    b = true;
                }
            }
        } else {
            for (IInteractable element : list) {
                if(element.onKeyboardClickEnd(typedChar, keyCode)){
                    b = true;
                }
            }
        }

        return b;
    }

}

