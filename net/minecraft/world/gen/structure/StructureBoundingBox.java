package net.minecraft.world.gen.structure;

import com.google.common.base.MoreObjects;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;

public class StructureBoundingBox {
    public int minX;
    public int minY;
    public int minZ;
    public int maxX;
    public int maxY;
    public int maxZ;

    public StructureBoundingBox() {
    }

    public StructureBoundingBox(int[] par0) {
        if (par0.length == 6) {
            this.minX = par0[0];
            this.minY = par0[1];
            this.minZ = par0[2];
            this.maxX = par0[3];
            this.maxY = par0[4];
            this.maxZ = par0[5];
        }
    }

    public static StructureBoundingBox getNewBoundingBox() {
        return new StructureBoundingBox(
            Integer.MAX_VALUE,
            Integer.MAX_VALUE,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE,
            Integer.MIN_VALUE,
            Integer.MIN_VALUE
        );
    }

    public static StructureBoundingBox getComponentToAddBoundingBox(
        int par0, int par1, int par2, int par3, int par4, int par5, int par6, int par7, int par8, EnumFacing par9
    ) {
        switch (par9) {
            case NORTH:
                return new StructureBoundingBox(
                    par0 + par3,
                    par1 + par4,
                    par2 - par8 + 1 + par5,
                    par0 + par6 - 1 + par3,
                    par1 + par7 - 1 + par4,
                    par2 + par5
                );
            case SOUTH:
                return new StructureBoundingBox(
                    par0 + par3,
                    par1 + par4,
                    par2 + par5,
                    par0 + par6 - 1 + par3,
                    par1 + par7 - 1 + par4,
                    par2 + par8 - 1 + par5
                );
            case WEST:
                return new StructureBoundingBox(
                    par0 - par8 + 1 + par5,
                    par1 + par4,
                    par2 + par3,
                    par0 + par5,
                    par1 + par7 - 1 + par4,
                    par2 + par6 - 1 + par3
                );
            case EAST:
                return new StructureBoundingBox(
                    par0 + par5,
                    par1 + par4,
                    par2 + par3,
                    par0 + par8 - 1 + par5,
                    par1 + par7 - 1 + par4,
                    par2 + par6 - 1 + par3
                );
            default:
                return new StructureBoundingBox(
                    par0 + par3,
                    par1 + par4,
                    par2 + par5,
                    par0 + par6 - 1 + par3,
                    par1 + par7 - 1 + par4,
                    par2 + par8 - 1 + par5
                );
        }
    }

    public static StructureBoundingBox func_175899_a(int par0, int par1, int par2, int par3, int par4, int par5) {
        return new StructureBoundingBox(
            Math.min(par0, par3),
            Math.min(par1, par4),
            Math.min(par2, par5),
            Math.max(par0, par3),
            Math.max(par1, par4),
            Math.max(par2, par5)
        );
    }

    public StructureBoundingBox(StructureBoundingBox par0) {
        this.minX = par0.minX;
        this.minY = par0.minY;
        this.minZ = par0.minZ;
        this.maxX = par0.maxX;
        this.maxY = par0.maxY;
        this.maxZ = par0.maxZ;
    }

    public StructureBoundingBox(int par0, int par1, int par2, int par3, int par4, int par5) {
        this.minX = par0;
        this.minY = par1;
        this.minZ = par2;
        this.maxX = par3;
        this.maxY = par4;
        this.maxZ = par5;
    }

    public StructureBoundingBox(Vec3i par0, Vec3i par1) {
        this.minX = Math.min(par0.getX(), par1.getX());
        this.minY = Math.min(par0.getY(), par1.getY());
        this.minZ = Math.min(par0.getZ(), par1.getZ());
        this.maxX = Math.max(par0.getX(), par1.getX());
        this.maxY = Math.max(par0.getY(), par1.getY());
        this.maxZ = Math.max(par0.getZ(), par1.getZ());
    }

    public StructureBoundingBox(int par0, int par1, int par2, int par3) {
        this.minX = par0;
        this.minZ = par1;
        this.maxX = par2;
        this.maxZ = par3;
        this.minY = 1;
        this.maxY = 512;
    }

    public boolean intersectsWith(StructureBoundingBox par0) {
        return this.maxX >= par0.minX
            && this.minX <= par0.maxX
            && this.maxZ >= par0.minZ
            && this.minZ <= par0.maxZ
            && this.maxY >= par0.minY
            && this.minY <= par0.maxY;
    }

    public boolean intersectsWith(int par0, int par1, int par2, int par3) {
        return this.maxX >= par0 && this.minX <= par2 && this.maxZ >= par1 && this.minZ <= par3;
    }

    public void expandTo(StructureBoundingBox par0) {
        this.minX = Math.min(this.minX, par0.minX);
        this.minY = Math.min(this.minY, par0.minY);
        this.minZ = Math.min(this.minZ, par0.minZ);
        this.maxX = Math.max(this.maxX, par0.maxX);
        this.maxY = Math.max(this.maxY, par0.maxY);
        this.maxZ = Math.max(this.maxZ, par0.maxZ);
    }

    public void offset(int par0, int par1, int par2) {
        this.minX += par0;
        this.minY += par1;
        this.minZ += par2;
        this.maxX += par0;
        this.maxY += par1;
        this.maxZ += par2;
    }

    public boolean isVecInside(Vec3i par0) {
        return par0.getX() >= this.minX
            && par0.getX() <= this.maxX
            && par0.getZ() >= this.minZ
            && par0.getZ() <= this.maxZ
            && par0.getY() >= this.minY
            && par0.getY() <= this.maxY;
    }

    public Vec3i func_175896_b() {
        return new Vec3i(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
    }

    public int getXSize() {
        return this.maxX - this.minX + 1;
    }

    public int getYSize() {
        return this.maxY - this.minY + 1;
    }

    public int getZSize() {
        return this.maxZ - this.minZ + 1;
    }

    public Vec3i getCenter() {
        return new BlockPos(
            this.minX + (this.maxX - this.minX + 1) / 2,
            this.minY + (this.maxY - this.minY + 1) / 2,
            this.minZ + (this.maxZ - this.minZ + 1) / 2
        );
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(this)
            .add("x0", this.minX)
            .add("y0", this.minY)
            .add("z0", this.minZ)
            .add("x1", this.maxX)
            .add("y1", this.maxY)
            .add("z1", this.maxZ)
            .toString();
    }

    public NBTTagIntArray toNBTTagIntArray() {
        return new NBTTagIntArray(new int[]{this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ});
    }
}
