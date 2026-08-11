package net.minecraft.client.renderer;

import net.minecraft.util.BlockPos;

public class DestroyBlockProgress {
    private final int miningPlayerEntId;
    private final BlockPos position;
    private int partialBlockProgress;
    private int createdAtCloudUpdateTick;

    public DestroyBlockProgress(int par0, BlockPos par1) {
        this.miningPlayerEntId = par0;
        this.position = par1;
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public void setPartialBlockDamage(int par0) {
        if (par0 > 10) {
            par0 = 10;
        }

        this.partialBlockProgress = par0;
    }

    public int getPartialBlockDamage() {
        return this.partialBlockProgress;
    }

    public void setCloudUpdateTick(int par0) {
        this.createdAtCloudUpdateTick = par0;
    }

    public int getCreationCloudUpdateTick() {
        return this.createdAtCloudUpdateTick;
    }
}
