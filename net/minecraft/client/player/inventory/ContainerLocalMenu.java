package net.minecraft.client.player.inventory;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.LockCode;

public class ContainerLocalMenu extends InventoryBasic implements ILockableContainer {
    private String guiID;
    private Map<Integer, Integer> field_174895_b = Maps.newHashMap();
    public boolean realChest;

    public ContainerLocalMenu(String par0, IChatComponent par1, int par2) {
        super(par1, par2);
        this.realChest = par1.toString().contains("container.chest") || par1.getUnformattedText().trim().isEmpty();
        this.guiID = par0;
    }

    @Override
    public int getField(int par0) {
        return this.field_174895_b.containsKey(par0) ? this.field_174895_b.get(par0) : 0;
    }

    @Override
    public void setField(int par0, int par1) {
        this.field_174895_b.put(par0, par1);
    }

    @Override
    public int getFieldCount() {
        return this.field_174895_b.size();
    }

    @Override
    public boolean isLocked() {
        return false;
    }

    @Override
    public void setLockCode(LockCode par0) {
    }

    @Override
    public LockCode getLockCode() {
        return LockCode.EMPTY_CODE;
    }

    @Override
    public String getGuiID() {
        return this.guiID;
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        throw new UnsupportedOperationException();
    }
}
