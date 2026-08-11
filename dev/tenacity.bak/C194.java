package dev.tenacity;

import net.minecraft.block.Block;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;

public class C194 extends C121 {
    private final Block f1136;
    private final BlockPos f1137;
    private AxisAlignedBB f1138;

    public C194(Block par0, BlockPos par1, AxisAlignedBB par2) {
        this.f1136 = par0;
        this.f1137 = par1;
        this.f1138 = par2;
    }

    public final Block getBlock() {
        return this.f1136;
    }

    public final BlockPos getBlockPos() {
        return this.f1137;
    }

    public final AxisAlignedBB getBoundingBox() {
        return this.f1138;
    }

    public final void setBoundingBox(AxisAlignedBB par0) {
        this.f1138 = par0;
    }
}
