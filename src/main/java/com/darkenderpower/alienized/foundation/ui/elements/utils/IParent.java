package com.darkenderpower.alienized.foundation.ui.elements.utils;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;

import java.util.List;

public interface IParent {

    List<AbstractElement<?>> getElements();

    List<IInteractable> getInteractable();
}
