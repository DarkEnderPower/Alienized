package com.darkenderpower.alienized.widgetsTest.widgetData.newData;

public abstract class AbstractValue <V>
    implements IValue<V> {

    protected V value;

    @Override
    public void setValue(V value) {
        this.value = value;
    }

    @Override
    public V getValue() {
        return value;
    }

    @Override
    public boolean compare(V other) {
        return value.equals(other);
    }

}
