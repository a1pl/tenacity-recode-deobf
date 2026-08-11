package net.minecraft.client.renderer.nothirium.engine;

public final class NothiriumVisibleSection {
    private final int sectionX;
    private final int sectionY;
    private final int sectionZ;

    NothiriumVisibleSection(int par0, int par1, int par2) {
        this.sectionX = par0;
        this.sectionY = par1;
        this.sectionZ = par2;
    }

    public int getSectionX() {
        return this.sectionX;
    }

    public int getSectionY() {
        return this.sectionY;
    }

    public int getSectionZ() {
        return this.sectionZ;
    }
}
