package com.darkenderpower.alienized.foundation.utils;

public class RegisterEntry <I,E> {

    private final I id;
    private final E entry;

    public RegisterEntry(I id, E entry) {
        this.id = id;
        this.entry = entry;
    }

    public I getId() {
        return id;
    }

    public E getEntry() {
        return entry;
    }
}
