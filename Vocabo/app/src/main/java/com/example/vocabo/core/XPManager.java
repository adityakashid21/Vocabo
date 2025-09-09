package com.example.vocabo.core;

public class XPManager {
    private int xp;
    private int level;

    public XPManager() {
        this(0);
    }

    public XPManager(int xp) {
        this.xp = Math.max(0, xp);
        this.level = computeLevel(this.xp);
    }

    public int getXp() { return xp; }
    public int getLevel() { return level; }
    public int getXpForNextLevel() { return xpNeededForLevel(level + 1); }
    public int getXpIntoLevel() { return xp - xpNeededForLevel(level); }
    public int getXpRangeThisLevel() { return xpNeededForLevel(level + 1) - xpNeededForLevel(level); }

    public void addXp(int amount) {
        xp = Math.max(0, xp + amount);
        level = computeLevel(xp);
    }

    private int computeLevel(int xp) {
        // Simple progression curve: level n threshold ~ 50 * n^2
        int n = 1;
        while (xp >= xpNeededForLevel(n + 1)) n++;
        return n;
    }

    private int xpNeededForLevel(int n) {
        return 50 * n * n; // 50, 200, 450, 800, ...
    }
}
