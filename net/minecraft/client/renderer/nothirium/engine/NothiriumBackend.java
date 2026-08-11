package net.minecraft.client.renderer.nothirium.engine;

import java.nio.ByteBuffer;
import java.util.List;
import net.minecraft.util.EnumWorldBlockLayer;

interface NothiriumBackend {
    NothiriumBackendType getType();

    NothiriumBufferPart upload(EnumWorldBlockLayer par0, ByteBuffer par1);

    void render(EnumWorldBlockLayer par0, List<NothiriumRenderChunk> par1, double par2, double par3, double par4);

    void dispose();
}
