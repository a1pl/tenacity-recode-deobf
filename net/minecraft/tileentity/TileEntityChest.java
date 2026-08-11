package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryLargeChest;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public class TileEntityChest extends TileEntityLockable implements ITickable, IInventory {
    private ItemStack[] chestContents = new ItemStack[27];
    public boolean adjacentChestChecked;
    public TileEntityChest adjacentChestZNeg;
    public TileEntityChest adjacentChestXPos;
    public TileEntityChest adjacentChestXNeg;
    public TileEntityChest adjacentChestZPos;
    public float lidAngle;
    public float prevLidAngle;
    public int numPlayersUsing;
    private int ticksSinceSync;
    private int cachedChestType;
    private String customName;

    public TileEntityChest() {
        this.cachedChestType = -1;
    }

    public TileEntityChest(int par0) {
        this.cachedChestType = par0;
    }

    @Override
    public int getSizeInventory() {
        return 27;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return this.chestContents[par0];
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (this.chestContents[par0] != null) {
            if (this.chestContents[par0].stackSize <= par1) {
                ItemStack var4 = this.chestContents[par0];
                this.chestContents[par0] = null;
                this.markDirty();
                return var4;
            }

            ItemStack var3 = this.chestContents[par0].splitStack(par1);
            if (this.chestContents[par0].stackSize == 0) {
                this.chestContents[par0] = null;
            }

            this.markDirty();
            return var3;
        } else {
            return null;
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (this.chestContents[par0] != null) {
            ItemStack var2 = this.chestContents[par0];
            this.chestContents[par0] = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        this.chestContents[par0] = par1;
        if (par1 != null && par1.stackSize > this.getInventoryStackLimit()) {
            par1.stackSize = this.getInventoryStackLimit();
        }

        this.markDirty();
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.customName : "container.chest";
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setCustomName(String par0) {
        this.customName = par0;
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        NBTTagList var2 = par0.getTagList("Items", 10);
        this.chestContents = new ItemStack[this.getSizeInventory()];
        if (par0.hasKey("CustomName", 8)) {
            this.customName = par0.getString("CustomName");
        }

        for (int var3 = 0; var3 < var2.tagCount(); var3++) {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            int var5 = var4.getByte("Slot") & 255;
            if (var5 >= 0 && var5 < this.chestContents.length) {
                this.chestContents[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.chestContents.length; var3++) {
            if (this.chestContents[var3] != null) {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.chestContents[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        par0.setTag("Items", var2);
        if (this.hasCustomName()) {
            par0.setString("CustomName", this.customName);
        }
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.worldObj.getTileEntity(this.pos) != this
            ? false
            : par0.getDistanceSq(this.pos.getX() + 0.5, this.pos.getY() + 0.5, this.pos.getZ() + 0.5) <= 64.0;
    }

    @Override
    public void updateContainingBlockInfo() {
        super.updateContainingBlockInfo();
        this.adjacentChestChecked = false;
    }

    private void func_174910_a(TileEntityChest par0, EnumFacing par1) {
        if (par0.isInvalid()) {
            this.adjacentChestChecked = false;
        } else if (this.adjacentChestChecked) {
            switch (par1) {
                case NORTH:
                    if (this.adjacentChestZNeg != par0) {
                        this.adjacentChestChecked = false;
                    }
                    break;
                case SOUTH:
                    if (this.adjacentChestZPos != par0) {
                        this.adjacentChestChecked = false;
                    }
                    break;
                case EAST:
                    if (this.adjacentChestXPos != par0) {
                        this.adjacentChestChecked = false;
                    }
                    break;
                case WEST:
                    if (this.adjacentChestXNeg != par0) {
                        this.adjacentChestChecked = false;
                    }
            }
        }
    }

    public void checkForAdjacentChests() {
        if (!this.adjacentChestChecked) {
            this.adjacentChestChecked = true;
            this.adjacentChestXNeg = this.getAdjacentChest(EnumFacing.WEST);
            this.adjacentChestXPos = this.getAdjacentChest(EnumFacing.EAST);
            this.adjacentChestZNeg = this.getAdjacentChest(EnumFacing.NORTH);
            this.adjacentChestZPos = this.getAdjacentChest(EnumFacing.SOUTH);
        }
    }

    protected TileEntityChest getAdjacentChest(EnumFacing par0) {
        BlockPos var2 = this.pos.offset(par0);
        if (this.isChestAt(var2)) {
            TileEntity var3 = this.worldObj.getTileEntity(var2);
            if (var3 instanceof TileEntityChest) {
                TileEntityChest var4 = (TileEntityChest)var3;
                var4.func_174910_a(this, par0.getOpposite());
                return var4;
            }
        }

        return null;
    }

    private boolean isChestAt(BlockPos par0) {
        if (this.worldObj == null) {
            return false;
        }

        Block var2 = this.worldObj.getBlockState(par0).getBlock();
        return var2 instanceof BlockChest && ((BlockChest)var2).chestType == this.getChestType();
    }

    @Override
    public void update() {
        this.checkForAdjacentChests();
        int var1 = this.pos.getX();
        int var2 = this.pos.getY();
        int var3 = this.pos.getZ();
        this.ticksSinceSync++;
        if (!this.worldObj.isRemote
            && this.numPlayersUsing != 0
            && (this.ticksSinceSync + var1 + var2 + var3) % 200 == 0) {
            this.numPlayersUsing = 0;
            float var4 = 5.0F;

            for (EntityPlayer var6 : this.worldObj
                .getEntitiesWithinAABB(
                    EntityPlayer.class,
                    new AxisAlignedBB(
                        var1 - var4, var2 - var4, var3 - var4, var1 + 1 + var4, var2 + 1 + var4, var3 + 1 + var4
                    )
                )) {
                if (var6.openContainer instanceof ContainerChest) {
                    IInventory var7 = ((ContainerChest)var6.openContainer).getLowerChestInventory();
                    if (var7 == this
                        || var7 instanceof InventoryLargeChest && ((InventoryLargeChest)var7).isPartOfLargeChest(this)) {
                        this.numPlayersUsing++;
                    }
                }
            }
        }

        this.prevLidAngle = this.lidAngle;
        float var11 = 0.1F;
        if (this.numPlayersUsing > 0
            && this.lidAngle == 0.0F
            && this.adjacentChestZNeg == null
            && this.adjacentChestXNeg == null) {
            double var12 = var1 + 0.5;
            double var15 = var3 + 0.5;
            if (this.adjacentChestZPos != null) {
                var15 += 0.5;
            }

            if (this.adjacentChestXPos != null) {
                var12 += 0.5;
            }

            this.worldObj
                .playSoundEffect(
                    var12, var2 + 0.5, var15, "random.chestopen", 0.5F, this.worldObj.rand.nextFloat() * 0.1F + 0.9F
                );
        }

        if (this.numPlayersUsing == 0 && this.lidAngle > 0.0F || this.numPlayersUsing > 0 && this.lidAngle < 1.0F) {
            float var13 = this.lidAngle;
            if (this.numPlayersUsing > 0) {
                this.lidAngle += var11;
            } else {
                this.lidAngle -= var11;
            }

            if (this.lidAngle > 1.0F) {
                this.lidAngle = 1.0F;
            }

            float var14 = 0.5F;
            if (this.lidAngle < var14
                && var13 >= var14
                && this.adjacentChestZNeg == null
                && this.adjacentChestXNeg == null) {
                double var16 = var1 + 0.5;
                double var9 = var3 + 0.5;
                if (this.adjacentChestZPos != null) {
                    var9 += 0.5;
                }

                if (this.adjacentChestXPos != null) {
                    var16 += 0.5;
                }

                this.worldObj
                    .playSoundEffect(
                        var16,
                        var2 + 0.5,
                        var9,
                        "random.chestclosed",
                        0.5F,
                        this.worldObj.rand.nextFloat() * 0.1F + 0.9F
                    );
            }

            if (this.lidAngle < 0.0F) {
                this.lidAngle = 0.0F;
            }
        }
    }

    @Override
    public boolean receiveClientEvent(int par0, int par1) {
        if (par0 == 1) {
            this.numPlayersUsing = par1;
            return true;
        } else {
            return super.receiveClientEvent(par0, par1);
        }
    }

    @Override
    public void openInventory(EntityPlayer par0) {
        if (!par0.isSpectator()) {
            if (this.numPlayersUsing < 0) {
                this.numPlayersUsing = 0;
            }

            this.numPlayersUsing++;
            this.worldObj.addBlockEvent(this.pos, this.getBlockType(), 1, this.numPlayersUsing);
            this.worldObj.notifyNeighborsOfStateChange(this.pos, this.getBlockType());
            this.worldObj.notifyNeighborsOfStateChange(this.pos.down(), this.getBlockType());
        }
    }

    @Override
    public void closeInventory(EntityPlayer par0) {
        if (!par0.isSpectator() && this.getBlockType() instanceof BlockChest) {
            this.numPlayersUsing--;
            this.worldObj.addBlockEvent(this.pos, this.getBlockType(), 1, this.numPlayersUsing);
            this.worldObj.notifyNeighborsOfStateChange(this.pos, this.getBlockType());
            this.worldObj.notifyNeighborsOfStateChange(this.pos.down(), this.getBlockType());
        }
    }

    @Override
    public boolean isItemValidForSlot(int par0, ItemStack par1) {
        return true;
    }

    @Override
    public void invalidate() {
        super.invalidate();
        this.updateContainingBlockInfo();
        this.checkForAdjacentChests();
    }

    public int getChestType() {
        if (this.cachedChestType == -1) {
            if (this.worldObj == null || !(this.getBlockType() instanceof BlockChest)) {
                return 0;
            }

            this.cachedChestType = ((BlockChest)this.getBlockType()).chestType;
        }

        return this.cachedChestType;
    }

    @Override
    public String getGuiID() {
        return "minecraft:chest";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerChest(par0, this, par1);
    }

    @Override
    public int getField(int par0) {
        return 0;
    }

    @Override
    public void setField(int par0, int par1) {
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    @Override
    public void clear() {
        for (int var1 = 0; var1 < this.chestContents.length; var1++) {
            this.chestContents[var1] = null;
        }
    }
}
