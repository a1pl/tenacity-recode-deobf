package net.minecraft.util;

public enum EnumWorldBlockLayer {
    SOLID("Solid"),
    CUTOUT_MIPPED("Mipped Cutout"),
    CUTOUT("Cutout"),
    TRANSLUCENT("Translucent");

    private final String layerName;

    EnumWorldBlockLayer(String par2) {
        this.layerName = par2;
    }

    @Override
    public String toString() {
        return this.layerName;
    }
}
