package net.minecraft.client.resources.data;

public class FontMetadataSection implements IMetadataSection {
    private final float[] charWidths;
    private final float[] charLefts;
    private final float[] charSpacings;

    public FontMetadataSection(float[] par0, float[] par1, float[] par2) {
        this.charWidths = par0;
        this.charLefts = par1;
        this.charSpacings = par2;
    }
}
