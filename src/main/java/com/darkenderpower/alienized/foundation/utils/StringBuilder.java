package com.darkenderpower.alienized.foundation.utils;

import java.util.ArrayList;
import java.util.List;

public final class StringBuilder {

    private final List<String> strings = new ArrayList<>();

    private StringBuilder() {
    }

    public static StringBuilder start() {
        return new StringBuilder();
    }

    public StringBuilder text(String s) {
        strings.add(s);
        return this;
    }

    public StringBuilder nextLine() {
        return text("\n");
    }

    public StringBuilder toUpperCase() {
        String s = strings.getLast().toUpperCase();
        strings.removeLast();
        strings.add(s);

        return this;
    }

    public StringBuilder toUpperCaseAll() {
        List<String> newStrings = new ArrayList<>();

        for (String string : strings) {
            String s = string.toUpperCase();
            newStrings.add(s);
        }

        strings.clear();
        strings.addAll(newStrings);

        return this;
    }

    public StringBuilder toLowerCase() {
        String s = strings.getLast().toLowerCase();
        strings.removeLast();
        strings.add(s);

        return this;
    }

    public StringBuilder toLowerCaseAll() {
        List<String> newStrings = new ArrayList<>();

        for (String string : strings) {
            String s = string.toLowerCase();
            newStrings.add(s);
        }

        strings.clear();
        strings.addAll(newStrings);

        return this;
    }

    public String finish() {
        String s = "";

        for (String string : strings) {
            s += string;
        }

        return s;
    }
}
