package com.darkenderpower.alienized.foundation.ui.elements;

import com.darkenderpower.alienized.foundation.ui.elements.utils.IPositioned;
import com.darkenderpower.alienized.foundation.ui.render.drawables.IDrawable;
import com.darkenderpower.alienized.foundation.ui.utils.Area;

import javax.annotation.Nullable;
import java.util.function.Consumer;

public abstract class AbstractElement<E extends AbstractElement<E>>
    implements IPositioned<E> {

    protected final Area area = new Area();

    protected boolean init = false;

    protected int mouseX;
    protected int mouseY;

    protected Consumer<E> updateListener;

    protected AbstractElement<?> parent;
    protected boolean isChild = false;

    public final void render() {
        renderElement(getActualBounds());
    }

    protected abstract void renderElement(Area renderArea);

    public final void update(int mouseX, int mouseY) {
        if(!init) {
            buildElement();
            init = true;
        }

        this.mouseX = mouseX;
        this.mouseY = mouseY;

        if(updateListener != null) {
            updateListener.accept(getThis());
        }

        updateElement();
    }

    public E updateListener(Consumer<E> updateListener) {
        this.updateListener = updateListener;
        return getThis();
    }

    public E updateListener(Consumer<E> updateListener, boolean merge) {
        if(merge && updateListener != null) {
            this.updateListener = getThis().updateListener.andThen(updateListener);
        } else {
            this.updateListener = updateListener;
        }

        return getThis();
    }

    protected void updateElement() {}

    protected void buildElement() {}

    public void setParent(AbstractElement<?> parent) {
        this.parent = parent;
        isChild = true;
    }

    public boolean isChild() {
        return isChild;
    }

    @Override
    public Area getBounds() {
        return area;
    }

    public Area getActualBounds() {
        if(isChild) {
            Area a = new Area(area);
            a.translate(parent.getActualBounds().getLocation());
            return a;
        } else {
            return area;
        }
    }

    @Override
    public boolean isMouseOver() {
        return getActualBounds().contains(mouseX, mouseY);
    }

    @SuppressWarnings("unchecked")
    @Override
    public E getThis() {
        return (E) this;
    }

    protected void renderDrawable(IDrawable drawable) {
        drawable.draw(getActualBounds(), 0);
    }
}
