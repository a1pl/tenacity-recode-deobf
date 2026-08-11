package net.minecraft.client.renderer.nothirium.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.EnumFacing;

final class NothiriumChunkProvider {
    private final Map<Long, NothiriumRenderChunk> chunks = new HashMap<>();
    private int renderDistance;
    private int centerX;
    private int centerZ;

    NothiriumChunkProvider(int par0, int par1, int par2) {
        this.renderDistance = par0;
        this.centerX = par1;
        this.centerZ = par2;
    }

    void setRenderDistance(int par0) {
        this.renderDistance = par0;
    }

    List<NothiriumRenderChunk> reposition(int par0, int par1) {
        this.centerX = par0;
        this.centerZ = par1;
        ArrayList var3 = new ArrayList();
        Iterator var4 = this.chunks.entrySet().iterator();

        while (var4.hasNext()) {
            NothiriumRenderChunk var5 = (NothiriumRenderChunk)((Entry)var4.next()).getValue();
            if (!this.inRange(var5.getSectionX(), var5.getSectionZ())) {
                var4.remove();
                var3.add(var5);
            }
        }

        return var3;
    }

    NothiriumRenderChunk getOrCreate(int par0, int par1, int par2) {
        if (par1 >= 0 && par1 < 16 && this.inRange(par0, par2)) {
            long var4 = key(par0, par1, par2);
            NothiriumRenderChunk var6 = this.chunks.get(var4);
            if (var6 == null) {
                var6 = new NothiriumRenderChunk(par0, par1, par2);
                this.chunks.put(var4, var6);
            }

            return var6;
        } else {
            return null;
        }
    }

    NothiriumRenderChunk get(int par0, int par1, int par2) {
        return this.chunks.get(key(par0, par1, par2));
    }

    NothiriumRenderChunk getNeighbor(NothiriumRenderChunk par0, EnumFacing par1) {
        return this.getOrCreate(
            par0.getSectionX() + par1.getFrontOffsetX(),
            par0.getSectionY() + par1.getFrontOffsetY(),
            par0.getSectionZ() + par1.getFrontOffsetZ()
        );
    }

    void markDirty(int par0, int par1, int par2) {
        NothiriumRenderChunk var4 = this.get(par0, par1, par2);
        if (var4 != null) {
            var4.markDirty();
        }
    }

    int size() {
        return this.chunks.size();
    }

    List<NothiriumRenderChunk> removeAll() {
        ArrayList var1 = new ArrayList<>(this.chunks.values());
        this.chunks.clear();
        return var1;
    }

    private boolean inRange(int par0, int par1) {
        return Math.abs(par0 - this.centerX) <= this.renderDistance
            && Math.abs(par1 - this.centerZ) <= this.renderDistance;
    }

    private static long key(int par0, int par1, int par2) {
        return (par0 & 67108863L) << 38 | (par2 & 67108863L) << 12 | par1 & 4095L;
    }
}
