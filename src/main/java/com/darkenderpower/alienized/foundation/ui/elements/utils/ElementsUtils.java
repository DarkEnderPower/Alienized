package com.darkenderpower.alienized.foundation.ui.elements.utils;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;

import java.util.ArrayList;
import java.util.List;

public class ElementsUtils {

    public static List<IInteractable> getInteractable(List<AbstractElement<?>> elements) {
        List<IInteractable> list = new ArrayList<>();

        for (AbstractElement<?> e : elements) {

            if(e instanceof IParent) {
                list.addAll(((IParent) e).getInteractable());
            }

            if(e instanceof IInteractable) {
                list.add((IInteractable) e);
            }
        }

        return list;
    }
}
