package net.minecraft.entity.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class EntityItemFrame extends EntityHanging {
    private float itemDropChance = 1.0F;

    public EntityItemFrame(World par0) {
        super(par0);
    }

    public EntityItemFrame(World par0, BlockPos par1, EnumFacing par2) {
        super(par0, par1);
        this.updateFacingWithBoundingBox(par2);
    }

    @Override
    protected void entityInit() {
        this.getDataWatcher().addObjectByDataType(8, 5);
        this.getDataWatcher().addObject(9, (byte)0);
    }

    @Override
    public float getCollisionBorderSize() {
        return 0.0F;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (!par0.isExplosion() && this.getDisplayedItem() != null) {
            if (!this.worldObj.isRemote) {
                this.dropItemOrSelf(par0.getEntity(), false);
                this.setDisplayedItem((ItemStack)null);
            }

            return true;
        } else {
            return super.attackEntityFrom(par0, par1);
        }
    }

    @Override
    public int getWidthPixels() {
        return 12;
    }

    @Override
    public int getHeightPixels() {
        return 12;
    }

    @Override
    public boolean isInRangeToRenderDist(double par0) {
        double var3 = 16.0;
        var3 = var3 * 64.0 * this.renderDistanceWeight;
        return par0 < var3 * var3;
    }

    @Override
    public void onBroken(Entity par0) {
        this.dropItemOrSelf(par0, true);
    }

    public void dropItemOrSelf(Entity par0, boolean par1) {
        if (this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            ItemStack var3 = this.getDisplayedItem();
            if (par0 instanceof EntityPlayer) {
                EntityPlayer var4 = (EntityPlayer)par0;
                if (var4.capabilities.isCreativeMode) {
                    this.removeFrameFromMap(var3);
                    return;
                }
            }

            if (par1) {
                this.entityDropItem(new ItemStack(Items.item_frame), 0.0F);
            }

            if (var3 != null && this.rand.nextFloat() < this.itemDropChance) {
                var3 = var3.copy();
                this.removeFrameFromMap(var3);
                this.entityDropItem(var3, 0.0F);
            }
        }
    }

    private void removeFrameFromMap(ItemStack par0) {
        if (par0 != null) {
            if (par0.getItem() == Items.filled_map) {
                MapData var2 = ((ItemMap)par0.getItem()).getMapData(par0, this.worldObj);
                var2.mapDecorations.remove("frame-" + this.getEntityId());
            }

            par0.setItemFrame((EntityItemFrame)null);
        }
    }

    public ItemStack getDisplayedItem() {
        return this.getDataWatcher().getWatchableObjectItemStack(8);
    }

    public void setDisplayedItem(ItemStack par0) {
        this.setDisplayedItemWithUpdate(par0, true);
    }

    private void setDisplayedItemWithUpdate(ItemStack par0, boolean par1) {
        if (par0 != null) {
            par0 = par0.copy();
            par0.stackSize = 1;
            par0.setItemFrame(this);
        }

        this.getDataWatcher().updateObject(8, par0);
        this.getDataWatcher().setObjectWatched(8);
        if (par1 && this.hangingPosition != null) {
            this.worldObj.updateComparatorOutputLevel(this.hangingPosition, Blocks.air);
        }
    }

    public int getRotation() {
        return this.getDataWatcher().getWatchableObjectByte(9);
    }

    public void setItemRotation(int par0) {
        this.func_174865_a(par0, true);
    }

    private void func_174865_a(int par0, boolean par1) {
        this.getDataWatcher().updateObject(9, (byte)(par0 % 8));
        if (par1 && this.hangingPosition != null) {
            this.worldObj.updateComparatorOutputLevel(this.hangingPosition, Blocks.air);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        if (this.getDisplayedItem() != null) {
            par0.setTag("Item", this.getDisplayedItem().writeToNBT(new NBTTagCompound()));
            par0.setByte("ItemRotation", (byte)this.getRotation());
            par0.setFloat("ItemDropChance", this.itemDropChance);
        }

        super.writeEntityToNBT(par0);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        NBTTagCompound var2 = par0.getCompoundTag("Item");
        if (var2 != null && !var2.hasNoTags()) {
            this.setDisplayedItemWithUpdate(ItemStack.loadItemStackFromNBT(var2), false);
            this.func_174865_a(par0.getByte("ItemRotation"), false);
            if (par0.hasKey("ItemDropChance", 99)) {
                this.itemDropChance = par0.getFloat("ItemDropChance");
            }

            if (par0.hasKey("Direction")) {
                this.func_174865_a(this.getRotation() * 2, false);
            }
        }

        super.readEntityFromNBT(par0);
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        if (this.getDisplayedItem() == null) {
            ItemStack var2 = par0.getHeldItem();
            if (var2 != null && !this.worldObj.isRemote) {
                this.setDisplayedItem(var2);
                if (!par0.capabilities.isCreativeMode && --var2.stackSize <= 0) {
                    par0.inventory.setInventorySlotContents(par0.inventory.currentItem, (ItemStack)null);
                }
            }
        } else if (!this.worldObj.isRemote) {
            this.setItemRotation(this.getRotation() + 1);
        }

        return true;
    }

    public int func_174866_q() {
        return this.getDisplayedItem() == null ? 0 : this.getRotation() % 8 + 1;
    }
}
