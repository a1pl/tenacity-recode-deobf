package dev.tenacity;

public enum C16 {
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
    private final C434 f64 = new C434();
    private final C358 f65;
    public int posY = 20;

    C16(String par2, String par3) {
        this.name = par2;
        this.icon = par3;
        this.posX = 20 + C73.categoryCount * 120;
        this.f65 = new C358(this.posX, this.posY);
        this.expanded = true;
        C73.categoryCount++;
    }

    public C434 getScroll() {
        return this.f64;
    }

    public C358 getDrag() {
        return this.f65;
    }
}
