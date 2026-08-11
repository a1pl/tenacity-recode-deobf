package net.minecraft.world.border;

public enum EnumBorderStatus {
    GROWING(4259712),
    SHRINKING(16724016),
    STATIONARY(2138367);

    private final int id;

    EnumBorderStatus(int par2) {
        this.id = par2;
    }

    public int getID() {
        return this.id;
    }
}
