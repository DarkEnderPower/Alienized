package com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData;


public abstract class AbstractData <T> implements IData<T> {

    protected T data;

    @Override
    public void setData(T data) {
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
