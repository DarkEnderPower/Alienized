package com.darkenderpower.alienized.test.search_history;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

public class SearchHistoryManager {

    private final List<String> history = new ArrayList<>();
    //how many symbols needed to start searching xs
    private int startAt = 0;
    private boolean strictSearch = false;

    //todo in real situation было бы прикольно визуально выделить
    //todo в отфильтрованных словах текст фильра (ниже параметр - s)
    public List<String> getMatching(String s) {
        if(s.length() < startAt || history.isEmpty()) {
            return Collections.emptyList();
        }

        List<String> out = new ArrayList<>();

        history.forEach(str -> {
            String s1 = str;

            if(!strictSearch) {
                s1 = s1.toLowerCase();
            }

            if(s1.contains(s)) {
                out.add(s1);
            }
        });

        return out;
    }

    public void addToHistory(String entry) {
        history.add(entry);
    }

    public void clearHistory() {
        history.clear();
    }

    public void setStartAt(int startAt) {
        this.startAt = startAt;
    }

    public void setStrictSearch(boolean strictSearch) {
        this.strictSearch = strictSearch;
    }

}

