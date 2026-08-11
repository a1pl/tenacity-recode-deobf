package net.minecraft.world;

import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;

public class NextTickListEntry implements Comparable<NextTickListEntry> {
    private static long nextTickEntryID;
    private final Block block;
    public final BlockPos position;
    public long scheduledTime;
    public int priority;
    private long tickEntryID;

    public NextTickListEntry(BlockPos par0, Block par1) {
        this.tickEntryID = nextTickEntryID++;
        this.position = par0;
        this.block = par1;
    }

    @Override
    public boolean equals(Object par0) {
        if (!(par0 instanceof NextTickListEntry)) {
            return false;
        }

        NextTickListEntry var2 = (NextTickListEntry)par0;
        return this.position.equals(var2.position) && Block.isEqualTo(this.block, var2.block);
    }

    @Override
    public int hashCode() {
        return this.position.hashCode();
    }

    public NextTickListEntry setScheduledTime(long par0) {
        this.scheduledTime = par0;
        return this;
    }

    public void setPriority(int par0) {
        this.priority = par0;
    }

    public int compareTo(NextTickListEntry par0) {
        return this.scheduledTime < par0.scheduledTime
            ? -1
            : (
                this.scheduledTime > par0.scheduledTime
                    ? 1
                    : (
                        this.priority != par0.priority
                            ? this.priority - par0.priority
                            : (this.tickEntryID < par0.tickEntryID ? -1 : (this.tickEntryID > par0.tickEntryID ? 1 : 0))
                    )
            );
    }

    @Override
    public String toString() {
        return Block.getIdFromBlock(this.block)
            + ": "
            + this.position
            + ", "
            + this.scheduledTime
            + ", "
            + this.priority
            + ", "
            + this.tickEntryID;
    }

    public Block getBlock() {
        return this.block;
    }
}
