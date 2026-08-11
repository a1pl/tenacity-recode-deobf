package net.minecraft.client.renderer.vertex;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VertexFormatElement {
    private static final Logger LOGGER = LogManager.getLogger();
    private final VertexFormatElement.EnumType type;
    private final VertexFormatElement.EnumUsage usage;
    private int index;
    private int elementCount;

    public VertexFormatElement(
        int par0, VertexFormatElement.EnumType par1, VertexFormatElement.EnumUsage par2, int par3
    ) {
        if (!this.func_177372_a(par0, par2)) {
            LOGGER.warn(
                "Multiple vertex elements of the same type other than UVs are not supported. Forcing type to UV."
            );
            this.usage = VertexFormatElement.EnumUsage.UV;
        } else {
            this.usage = par2;
        }

        this.type = par1;
        this.index = par0;
        this.elementCount = par3;
    }

    private final boolean func_177372_a(int par0, VertexFormatElement.EnumUsage par1) {
        return par0 == 0 || par1 == VertexFormatElement.EnumUsage.UV;
    }

    public final VertexFormatElement.EnumType getType() {
        return this.type;
    }

    public final VertexFormatElement.EnumUsage getUsage() {
        return this.usage;
    }

    public final int getElementCount() {
        return this.elementCount;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override
    public String toString() {
        return this.elementCount + "," + this.usage.getDisplayName() + "," + this.type.getDisplayName();
    }

    public final int getSize() {
        return this.type.getSize() * this.elementCount;
    }

    public final boolean isPositionElement() {
        return this.usage == VertexFormatElement.EnumUsage.POSITION;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 != null && this.getClass() == par0.getClass()) {
            VertexFormatElement var2 = (VertexFormatElement)par0;
            return this.elementCount != var2.elementCount
                ? false
                : (this.index != var2.index ? false : (this.type != var2.type ? false : this.usage == var2.usage));
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        int var1 = this.type.hashCode();
        var1 = 31 * var1 + this.usage.hashCode();
        var1 = 31 * var1 + this.index;
        return 31 * var1 + this.elementCount;
    }

    public enum EnumType {
        FLOAT(4, "Float", 5126),
        UBYTE(1, "Unsigned Byte", 5121),
        BYTE(1, "Byte", 5120),
        USHORT(2, "Unsigned Short", 5123),
        SHORT(2, "Short", 5122),
        UINT(4, "Unsigned Int", 5125),
        INT(4, "Int", 5124);

        private final int size;
        private final String displayName;
        private final int glConstant;

        EnumType(int par2, String par3, int par4) {
            this.size = par2;
            this.displayName = par3;
            this.glConstant = par4;
        }

        public int getSize() {
            return this.size;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public int getGlConstant() {
            return this.glConstant;
        }
    }

    public enum EnumUsage {
        POSITION("Position"),
        NORMAL("Normal"),
        COLOR("Vertex Color"),
        UV("UV"),
        MATRIX("Bone Matrix"),
        BLEND_WEIGHT("Blend Weight"),
        PADDING("Padding");

        private final String displayName;

        EnumUsage(String par2) {
            this.displayName = par2;
        }

        public String getDisplayName() {
            return this.displayName;
        }
    }
}
