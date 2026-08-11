package net.minecraft.tileentity;

import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.util.ResourceLocation;

public class TileEntityFlowerPot extends TileEntity {
    private Item flowerPotItem;
    private int flowerPotData;

    public TileEntityFlowerPot() {
    }

    public TileEntityFlowerPot(Item par0, int par1) {
        this.flowerPotItem = par0;
        this.flowerPotData = par1;
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        ResourceLocation var2 = Item.itemRegistry.getNameForObject(this.flowerPotItem);
        par0.setString("Item", var2 == null ? "" : var2.toString());
        par0.setInteger("Data", this.flowerPotData);
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        if (par0.hasKey("Item", 8)) {
            this.flowerPotItem = Item.getByNameOrId(par0.getString("Item"));
        } else {
            this.flowerPotItem = Item.getItemById(par0.getInteger("Item"));
        }

        this.flowerPotData = par0.getInteger("Data");
    }

    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound var1 = new NBTTagCompound();
        this.writeToNBT(var1);
        var1.removeTag("Item");
        var1.setInteger("Item", Item.getIdFromItem(this.flowerPotItem));
        return new S35PacketUpdateTileEntity(this.pos, 5, var1);
    }

    public void setFlowerPotData(Item par0, int par1) {
        this.flowerPotItem = par0;
        this.flowerPotData = par1;
    }

    public Item getFlowerPotItem() {
        return this.flowerPotItem;
    }

    public int getFlowerPotData() {
        return this.flowerPotData;
    }
}
