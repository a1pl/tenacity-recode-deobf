package net.optifine;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public enum BlockDir {
    DOWN(EnumFacing.DOWN),
    UP(EnumFacing.UP),
    NORTH(EnumFacing.NORTH),
    SOUTH(EnumFacing.SOUTH),
    WEST(EnumFacing.WEST),
    EAST(EnumFacing.EAST),
    NORTH_WEST(EnumFacing.NORTH, EnumFacing.WEST),
    NORTH_EAST(EnumFacing.NORTH, EnumFacing.EAST),
    SOUTH_WEST(EnumFacing.SOUTH, EnumFacing.WEST),
    SOUTH_EAST(EnumFacing.SOUTH, EnumFacing.EAST),
    DOWN_NORTH(EnumFacing.DOWN, EnumFacing.NORTH),
    DOWN_SOUTH(EnumFacing.DOWN, EnumFacing.SOUTH),
    UP_NORTH(EnumFacing.UP, EnumFacing.NORTH),
    UP_SOUTH(EnumFacing.UP, EnumFacing.SOUTH),
    DOWN_WEST(EnumFacing.DOWN, EnumFacing.WEST),
    DOWN_EAST(EnumFacing.DOWN, EnumFacing.EAST),
    UP_WEST(EnumFacing.UP, EnumFacing.WEST),
    UP_EAST(EnumFacing.UP, EnumFacing.EAST);

    private EnumFacing facing1;
    private EnumFacing facing2;

    BlockDir(EnumFacing par2) {
        this.facing1 = par2;
    }

    BlockDir(EnumFacing par2, EnumFacing par3) {
        this.facing1 = par2;
        this.facing2 = par3;
    }

    public EnumFacing getFacing1() {
        return this.facing1;
    }

    public EnumFacing getFacing2() {
        return this.facing2;
    }

    BlockPos offset(BlockPos par0) {
        par0 = par0.offset(this.facing1, 1);
        if (this.facing2 != null) {
            par0 = par0.offset(this.facing2, 1);
        }

        return par0;
    }

    public int getOffsetX() {
        int var1 = this.facing1.getFrontOffsetX();
        if (this.facing2 != null) {
            var1 += this.facing2.getFrontOffsetX();
        }

        return var1;
    }

    public int getOffsetY() {
        int var1 = this.facing1.getFrontOffsetY();
        if (this.facing2 != null) {
            var1 += this.facing2.getFrontOffsetY();
        }

        return var1;
    }

    public int getOffsetZ() {
        int var1 = this.facing1.getFrontOffsetZ();
        if (this.facing2 != null) {
            var1 += this.facing2.getFrontOffsetZ();
        }

        return var1;
    }

    public boolean isDouble() {
        return this.facing2 != null;
    }
}
