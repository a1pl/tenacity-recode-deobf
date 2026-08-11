package net.optifine.render;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.Config;
import net.minecraft.util.EnumWorldBlockLayer;
import net.optifine.util.LinkedList;

public class VboRegion {
    private EnumWorldBlockLayer layer = null;
    private int glBufferId = OpenGlHelper.glGenBuffers();
    private int capacity = 4096;
    private int positionTop = 0;
    private int sizeUsed;
    private LinkedList<VboRange> rangeList = new LinkedList<>();
    private VboRange compactRangeLast = null;
    private IntBuffer bufferIndexVertex = Config.createDirectIntBuffer(this.capacity);
    private IntBuffer bufferCountVertex = Config.createDirectIntBuffer(this.capacity);
    private int drawMode = 7;
    private final int vertexBytes = DefaultVertexFormats.BLOCK.getNextOffset();

    public VboRegion(EnumWorldBlockLayer par0) {
        this.layer = par0;
        this.bindBuffer();
        long var2 = this.toBytes(this.capacity);
        OpenGlHelper.glBufferData(OpenGlHelper.GL_ARRAY_BUFFER, var2, OpenGlHelper.GL_STATIC_DRAW);
        this.unbindBuffer();
    }

    public void bufferData(ByteBuffer par0, VboRange par1) {
        int var3 = par1.getPosition();
        int var4 = par1.getSize();
        int var5 = this.toVertex(par0.limit());
        if (var5 <= 0) {
            if (var3 >= 0) {
                par1.setPosition(-1);
                par1.setSize(0);
                this.rangeList.remove(par1.getNode());
                this.sizeUsed -= var4;
            }
        } else {
            if (var5 > var4) {
                par1.setPosition(this.positionTop);
                par1.setSize(var5);
                this.positionTop += var5;
                if (var3 >= 0) {
                    this.rangeList.remove(par1.getNode());
                }

                this.rangeList.addLast(par1.getNode());
            }

            par1.setSize(var5);
            this.sizeUsed += var5 - var4;
            this.checkVboSize(par1.getPositionNext());
            long var6 = this.toBytes(par1.getPosition());
            this.bindBuffer();
            OpenGlHelper.glBufferSubData(OpenGlHelper.GL_ARRAY_BUFFER, var6, par0);
            this.unbindBuffer();
            if (this.positionTop > this.sizeUsed * 11 / 10) {
                this.compactRanges(1);
            }
        }
    }

    private void compactRanges(int par0) {
        if (!this.rangeList.isEmpty()) {
            VboRange var2 = this.compactRangeLast;
            if (var2 == null || !this.rangeList.contains(var2.getNode())) {
                var2 = this.rangeList.getFirst().getItem();
            }

            int var3 = var2.getPosition();
            VboRange var4 = var2.getPrev();
            if (var4 == null) {
                var3 = 0;
            } else {
                var3 = var4.getPositionNext();
            }

            int var5 = 0;

            while (var2 != null && var5 < par0) {
                var5++;
                if (var2.getPosition() == var3) {
                    var3 += var2.getSize();
                    var2 = var2.getNext();
                } else {
                    int var6 = var2.getPosition() - var3;
                    if (var2.getSize() <= var6) {
                        this.copyVboData(var2.getPosition(), var3, var2.getSize());
                        var2.setPosition(var3);
                        var3 += var2.getSize();
                        var2 = var2.getNext();
                    } else {
                        this.checkVboSize(this.positionTop + var2.getSize());
                        this.copyVboData(var2.getPosition(), this.positionTop, var2.getSize());
                        var2.setPosition(this.positionTop);
                        this.positionTop = this.positionTop + var2.getSize();
                        VboRange var7 = var2.getNext();
                        this.rangeList.remove(var2.getNode());
                        this.rangeList.addLast(var2.getNode());
                        var2 = var7;
                    }
                }
            }

            if (var2 == null) {
                this.positionTop = this.rangeList.getLast().getItem().getPositionNext();
            }

            this.compactRangeLast = var2;
        }
    }

    private void checkRanges() {
        int var1 = 0;
        int var2 = 0;

        for (VboRange var3 = this.rangeList.getFirst().getItem(); var3 != null; var3 = var3.getNext()) {
            var1++;
            var2 += var3.getSize();
            if (var3.getPosition() < 0 || var3.getSize() <= 0 || var3.getPositionNext() > this.positionTop) {
                throw new RuntimeException("Invalid range: " + var3);
            }

            VboRange var4 = var3.getPrev();
            if (var4 != null && var3.getPosition() < var4.getPositionNext()) {
                throw new RuntimeException("Invalid range: " + var3);
            }

            VboRange var5 = var3.getNext();
            if (var5 != null && var3.getPositionNext() > var5.getPosition()) {
                throw new RuntimeException("Invalid range: " + var3);
            }
        }

        if (var1 != this.rangeList.getSize()) {
            throw new RuntimeException("Invalid count: " + var1 + " <> " + this.rangeList.getSize());
        }

        if (var2 != this.sizeUsed) {
            throw new RuntimeException("Invalid size: " + var2 + " <> " + this.sizeUsed);
        }
    }

    private void checkVboSize(int par0) {
        if (this.capacity < par0) {
            this.expandVbo(par0);
        }
    }

    private void copyVboData(int par0, int par1, int par2) {
        long var4 = this.toBytes(par0);
        long var6 = this.toBytes(par1);
        long var8 = this.toBytes(par2);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, this.glBufferId);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_WRITE_BUFFER, this.glBufferId);
        OpenGlHelper.glCopyBufferSubData(
            OpenGlHelper.GL_COPY_READ_BUFFER, OpenGlHelper.GL_COPY_WRITE_BUFFER, var4, var6, var8
        );
        Config.checkGlError("Copy VBO range");
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_WRITE_BUFFER, 0);
    }

    private void expandVbo(int par0) {
        int var2 = this.capacity * 6 / 4;

        while (var2 < par0) {
            var2 = var2 * 6 / 4;
        }

        long var3 = this.toBytes(this.capacity);
        long var5 = this.toBytes(var2);
        int var7 = OpenGlHelper.glGenBuffers();
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, var7);
        OpenGlHelper.glBufferData(OpenGlHelper.GL_ARRAY_BUFFER, var5, OpenGlHelper.GL_STATIC_DRAW);
        Config.checkGlError("Expand VBO");
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, this.glBufferId);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_WRITE_BUFFER, var7);
        OpenGlHelper.glCopyBufferSubData(
            OpenGlHelper.GL_COPY_READ_BUFFER, OpenGlHelper.GL_COPY_WRITE_BUFFER, 0L, 0L, var3
        );
        Config.checkGlError("Copy VBO: " + var5);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_READ_BUFFER, 0);
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_COPY_WRITE_BUFFER, 0);
        OpenGlHelper.glDeleteBuffers(this.glBufferId);
        this.bufferIndexVertex = Config.createDirectIntBuffer(var2);
        this.bufferCountVertex = Config.createDirectIntBuffer(var2);
        this.glBufferId = var7;
        this.capacity = var2;
    }

    public void bindBuffer() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, this.glBufferId);
    }

    public void drawArrays(int par0, VboRange par1) {
        if (this.drawMode != par0) {
            if (this.bufferIndexVertex.position() > 0) {
                throw new IllegalArgumentException("Mixed region draw modes: " + this.drawMode + " != " + par0);
            }

            this.drawMode = par0;
        }

        this.bufferIndexVertex.put(par1.getPosition());
        this.bufferCountVertex.put(par1.getSize());
    }

    public void finishDraw(VboRenderList par0) {
        this.bindBuffer();
        par0.setupArrayPointers();
        int var2 = this.bufferIndexVertex.position();
        ((Buffer)this.bufferIndexVertex).flip();
        ((Buffer)this.bufferCountVertex).flip();
        GlStateManager.glMultiDrawArrays(this.drawMode, this.bufferIndexVertex, this.bufferCountVertex);
        ((Buffer)this.bufferIndexVertex).limit(this.bufferIndexVertex.capacity());
        ((Buffer)this.bufferCountVertex).limit(this.bufferCountVertex.capacity());
        if (this.positionTop > this.sizeUsed * 11 / 10) {
            this.compactRanges(1);
        }
    }

    public void unbindBuffer() {
        OpenGlHelper.glBindBuffer(OpenGlHelper.GL_ARRAY_BUFFER, 0);
    }

    public void deleteGlBuffers() {
        if (this.glBufferId >= 0) {
            OpenGlHelper.glDeleteBuffers(this.glBufferId);
            this.glBufferId = -1;
        }
    }

    private long toBytes(int par0) {
        return (long)par0 * this.vertexBytes;
    }

    private int toVertex(long par0) {
        return (int)(par0 / this.vertexBytes);
    }

    public int getPositionTop() {
        return this.positionTop;
    }
}
