package com.darkenderpower.alienized.foundation.ui.sem;

import com.darkenderpower.alienized.foundation.ui.elements.AbstractElement;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.foundation.ui.utils.ElementsUtils;
import com.darkenderpower.alienized.foundation.ui.utils.IInteractable;
import com.darkenderpower.alienized.foundation.ui.utils.IParent;

import java.util.ArrayList;
import java.util.List;

public final class RenderPanel
    extends AbstractElement<RenderPanel>
    implements IParent {

    private final List<AbstractElement<?>> elements = new ArrayList<>();

    private final SEM sem;

    RenderPanel(SEM sem) {
        this.sem = sem;
    }

    @Override
    protected void renderElement(Area renderArea) {
        elements.forEach(AbstractElement::render);
    }

    @Override
    protected void updateElement() {
        elements.forEach(e -> e.update(mouseX, mouseY));
    }

    public void handleMouseInput() {
        sem.getInputHandler().handleMouseInput(ElementsUtils.getInteractable(elements));
    }

    public void handleKeyboardInput() {
        sem.getInputHandler().handleKeyboardInput(ElementsUtils.getInteractable(elements));
    }

    public RenderPanel element(AbstractElement<?>...e) {
        elements.addAll(List.of(e));
        return getThis();
    }

    @Override
    public List<AbstractElement<?>> getElements() {
        return List.of();
    }

    @Override
    public List<IInteractable> getInteractable() {
        return List.of();
    }

    public void clearElements() {
        elements.clear();
    }
}
