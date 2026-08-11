package net.minecraft.client.player.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;

public class LocalBlockIntercommunication implements IInteractionObject {
    private String guiID;
    private IChatComponent displayName;

    public LocalBlockIntercommunication(String par0, IChatComponent par1) {
        this.guiID = par0;
        this.displayName = par1;
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String getName() {
        return this.displayName.getUnformattedText();
    }

    @Override
    public boolean hasCustomName() {
        return true;
    }

    @Override
    public String getGuiID() {
        return this.guiID;
    }

    @Override
    public IChatComponent getDisplayName() {
        return this.displayName;
    }
}
