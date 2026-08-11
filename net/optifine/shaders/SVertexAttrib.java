package net.optifine.shaders;

import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class SVertexAttrib {
    public int index;
    public int count;
    public VertexFormatElement.EnumType type;
    public int offset;

    public SVertexAttrib(int par0, int par1, VertexFormatElement.EnumType par2) {
        this.index = par0;
        this.count = par1;
        this.type = par2;
    }
}
