package net.minecraft.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public abstract class TileEntityLockable extends TileEntity implements IInteractionObject, ILockableContainer {
    private LockCode code = LockCode.EMPTY_CODE;

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        this.code = LockCode.fromNBT(par0);
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        if (this.code != null) {
            this.code.toNBT(par0);
        }
    }

    @Override
    public boolean isLocked() {
        return this.code != null && !this.code.isEmpty();
    }

    @Override
    public LockCode getLockCode() {
        return this.code;
    }

    @Override
    public void setLockCode(LockCode par0) {
        this.code = par0;
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.hasCustomName()
            ? new ChatComponentText(this.getName())
            : new ChatComponentTranslation(this.getName());
    }
}
