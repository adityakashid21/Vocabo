package com.example.vocabo.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SRSManager {
    private final List<SRSItem> items = new ArrayList<>();

    public void addOrUpdate(SRSItem item) {
        int idx = indexOf(item.getTermId());
        if (idx >= 0) items.set(idx, item);
        else items.add(item);
    }

    public List<SRSItem> dueItems() {
        long now = System.currentTimeMillis();
        List<SRSItem> due = new ArrayList<>();
        for (SRSItem i : items) {
            if (i.getDueMillis() <= now) due.add(i);
        }
        Collections.sort(due, Comparator.comparingLong(SRSItem::getDueMillis));
        return due;
    }

    private int indexOf(String termId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getTermId().equals(termId)) return i;
        }
        return -1;
    }
}
