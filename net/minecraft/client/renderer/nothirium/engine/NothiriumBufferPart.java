package net.minecraft.client.renderer.nothirium.engine;

final class NothiriumBufferPart {
    private final NothiriumDynamicVbo owner;
    private final int byteOffset;
    private final int byteSize;
    private final int firstVertex;
    private final int vertexCount;
    private boolean valid = true;

    NothiriumBufferPart(NothiriumDynamicVbo par0, int par1, int par2, int par3) {
        this.owner = par0;
        this.byteOffset = par1;
        this.byteSize = par2;
        this.firstVertex = par1 / par3;
        this.vertexCount = par2 / par3;
    }

    int getVbo() {
        return this.owner.getVbo();
    }

    int getByteOffset() {
        return this.byteOffset;
    }

    int getByteSize() {
        return this.byteSize;
    }

    int getFirstVertex() {
        return this.firstVertex;
    }

    int getVertexCount() {
        return this.vertexCount;
    }

    boolean isValid() {
        return this.valid;
    }

    void free() {
        if (this.valid) {
            this.valid = false;
            this.owner.free(this.byteOffset, this.byteSize);
        }
    }
}
