package net.minecraft.client.resources.data;

import java.util.Collections;
import java.util.List;

public class TextureMetadataSection implements IMetadataSection {
    private final boolean textureBlur;
    private final boolean textureClamp;
    private final List<Integer> listMipmaps;

    public TextureMetadataSection(boolean par0, boolean par1, List<Integer> par2) {
        this.textureBlur = par0;
        this.textureClamp = par1;
        this.listMipmaps = par2;
    }

    public boolean getTextureBlur() {
        return this.textureBlur;
    }

    public boolean getTextureClamp() {
        return this.textureClamp;
    }

    public List<Integer> getListMipmaps() {
        return Collections.unmodifiableList(this.listMipmaps);
    }
}
