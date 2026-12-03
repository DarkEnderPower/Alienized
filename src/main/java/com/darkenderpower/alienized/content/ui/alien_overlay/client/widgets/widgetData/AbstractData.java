package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;

import org.jspecify.annotations.NonNull;

public abstract class AbstractData <T> implements IData<T> {

    protected T data;

    @Override
    public void setData(@NonNull T data) {
        this.data = data;
    }

    @Override
    public T getData() {
        return data;
    }

    @Override
    public boolean compare(T other) {
        return data.equals(other);
    }

}
