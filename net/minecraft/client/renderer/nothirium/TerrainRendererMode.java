package net.minecraft.client.renderer.nothirium;

public enum TerrainRendererMode {
    LEGACY_OPTIFINE("legacy_optifine"),
    NOTHIRIUM("Nothirium");

    private final String displayName;

    TerrainRendererMode(String par2) {
        this.displayName = par2;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}
