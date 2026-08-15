package dev.tenacity.module;

import dev.tenacity.utils.objects.Drag;
import dev.tenacity.utils.objects.Scroll;

public enum Category {
    COMBAT("Combat", "c"),
    MOVEMENT("Movement", "f"),
    RENDER("Render", "d"),
    PLAYER("Player", "e"),
    EXPLOIT("Exploit", "a"),
    MISC("Misc", "b"),
    SCRIPTS("Scripts", "g");

    public final String name;
    public final String icon;
    public final int posX;
    public final boolean expanded;
    private final Scroll f64 = new Scroll();
    private final Drag f65;
    public int posY = 20;

    Category(String par2, String par3) {
        this.name = par2;
        this.icon = par3;
        this.posX = 20 + Module.categoryCount * 120;
        this.f65 = new Drag(this.posX, this.posY);
        this.expanded = true;
        Module.categoryCount++;
    }

    public Scroll getScroll() {
        return this.f64;
    }

    public Drag getDrag() {
        return this.f65;
    }
}
