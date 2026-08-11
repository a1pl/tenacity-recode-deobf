package net.minecraft.tileentity;

import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class TileEntityNote extends TileEntity {
    public byte note;
    public boolean previousRedstoneState;

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        par0.setByte("note", this.note);
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        this.note = par0.getByte("note");
        this.note = (byte)MathHelper.clamp_int(this.note, 0, 24);
    }

    public void changePitch() {
        this.note = (byte)((this.note + 1) % 25);
        this.markDirty();
    }

    public void triggerNote(World par0, BlockPos par1) {
        if (par0.getBlockState(par1.up()).getBlock().getMaterial() == Material.air) {
            Material var3 = par0.getBlockState(par1.down()).getBlock().getMaterial();
            byte var4 = 0;
            if (var3 == Material.rock) {
                var4 = 1;
            }

            if (var3 == Material.sand) {
                var4 = 2;
            }

            if (var3 == Material.glass) {
                var4 = 3;
            }

            if (var3 == Material.wood) {
                var4 = 4;
            }

            par0.addBlockEvent(par1, Blocks.noteblock, var4, this.note);
        }
    }
}
