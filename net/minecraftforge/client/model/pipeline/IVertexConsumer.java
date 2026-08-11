package net.minecraftforge.client.model.pipeline;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;

public interface IVertexConsumer {
    VertexFormat getVertexFormat();

    void setQuadTint(int par0);

    void setQuadOrientation(EnumFacing par0);

    void setQuadColored();

    void put(int par0, float... par1);
}
