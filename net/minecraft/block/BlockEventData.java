package net.minecraft.block;

import net.minecraft.util.BlockPos;

public class BlockEventData {
    private BlockPos position;
    private Block blockType;
    private int eventID;
    private int eventParameter;

    public BlockEventData(BlockPos par0, Block par1, int par2, int par3) {
        this.position = par0;
        this.eventID = par2;
        this.eventParameter = par3;
        this.blockType = par1;
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public int getEventID() {
        return this.eventID;
    }

    public int getEventParameter() {
        return this.eventParameter;
    }

    public Block getBlock() {
        return this.blockType;
    }

    @Override
    public boolean equals(Object par0) {
        if (!(par0 instanceof BlockEventData)) {
            return false;
        }

        BlockEventData var2 = (BlockEventData)par0;
        return this.position.equals(var2.position)
            && this.eventID == var2.eventID
            && this.eventParameter == var2.eventParameter
            && this.blockType == var2.blockType;
    }

    @Override
    public String toString() {
        return "TE(" + this.position + ")," + this.eventID + "," + this.eventParameter + "," + this.blockType;
    }
}
