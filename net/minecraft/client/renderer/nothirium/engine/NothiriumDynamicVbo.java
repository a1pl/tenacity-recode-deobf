package net.minecraft.client.renderer.nothirium.engine;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.client.renderer.GLAllocation;
import org.lwjgl.opengl.GL15;

final class NothiriumDynamicVbo {
    private final int vertexStride;
    private final TreeMap<Integer, Integer> freeRanges = new TreeMap<>();
    private final List<Runnable> relocationListeners = new ArrayList<>();
    private int vbo;
    private int capacity;

    NothiriumDynamicVbo(int par0, int par1) {
        this.vertexStride = par0;
        this.capacity = this.align(Math.max(par1, par0 * 4));
        this.vbo = GL15.glGenBuffers();
        GL15.glBindBuffer(34962, this.vbo);
        GL15.glBufferData(34962, this.capacity, 35048);
        GL15.glBindBuffer(34962, 0);
        this.freeRanges.put(0, this.capacity);
    }

    int getVbo() {
        return this.vbo;
    }

    void addRelocationListener(Runnable par0) {
        this.relocationListeners.add(par0);
    }

    NothiriumBufferPart upload(ByteBuffer par0) {
        int var2 = par0.remaining();
        int var3 = this.align(var2);
        Entry var4 = this.findRange(var3);
        if (var4 == null) {
            this.grow(var3);
            var4 = this.findRange(var3);
        }

        int var5 = (Integer)var4.getKey();
        int var6 = (Integer)var4.getValue();
        this.freeRanges.remove(var5);
        if (var6 > var3) {
            this.freeRanges.put(var5 + var3, var6 - var3);
        }

        GL15.glBindBuffer(34962, this.vbo);
        GL15.glBufferSubData(34962, var5, par0);
        GL15.glBindBuffer(34962, 0);
        return new NothiriumBufferPart(this, var5, var2, this.vertexStride);
    }

    private Entry<Integer, Integer> findRange(int par0) {
        for (Entry var3 : this.freeRanges.entrySet()) {
            if ((Integer)var3.getValue() >= par0) {
                return var3;
            }
        }

        return null;
    }

    private void grow(int par0) {
        int var2 = this.capacity;
        int var3 = var2;

        while (var3 - var2 < par0) {
            var3 += Math.max(var3 >> 1, this.vertexStride * 4);
        }

        var3 = this.align(var3);
        ByteBuffer var4 = GLAllocation.createDirectByteBuffer(var2);
        GL15.glBindBuffer(34962, this.vbo);
        GL15.glGetBufferSubData(34962, 0L, var4);
        ((Buffer)var4).clear();
        int var5 = this.vbo;
        this.vbo = GL15.glGenBuffers();
        GL15.glBindBuffer(34962, this.vbo);
        GL15.glBufferData(34962, var3, 35048);
        GL15.glBufferSubData(34962, 0L, var4);
        GL15.glBindBuffer(34962, 0);
        GL15.glDeleteBuffers(var5);
        this.capacity = var3;
        this.free(var2, var3 - var2);

        for (Runnable var7 : this.relocationListeners) {
            var7.run();
        }
    }

    void free(int par0, int par1) {
        int var3 = this.align(par1);
        int var4 = par0;
        int var5 = var3;
        Entry var6 = this.freeRanges.floorEntry(var4);
        if (var6 != null && (Integer)var6.getKey() + (Integer)var6.getValue() == var4) {
            var4 = (Integer)var6.getKey();
            var5 += var6.getValue();
            this.freeRanges.remove(var6.getKey());
        }

        Entry var7 = this.freeRanges.ceilingEntry(var4);
        if (var7 != null && var4 + var5 == (Integer)var7.getKey()) {
            var5 += var7.getValue();
            this.freeRanges.remove(var7.getKey());
        }

        this.freeRanges.put(var4, var5);
    }

    void dispose() {
        if (this.vbo != 0) {
            GL15.glDeleteBuffers(this.vbo);
            this.vbo = 0;
        }

        this.freeRanges.clear();
        this.relocationListeners.clear();
    }

    private int align(int par0) {
        int var2 = par0 % this.vertexStride;
        return var2 == 0 ? par0 : par0 + this.vertexStride - var2;
    }
}
