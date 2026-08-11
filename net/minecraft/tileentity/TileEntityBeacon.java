package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ITickable;

public class TileEntityBeacon extends TileEntityLockable implements ITickable, IInventory {
    public static final Potion[][] effectsList = new Potion[][]{
        {Potion.moveSpeed, Potion.digSpeed},
        {Potion.resistance, Potion.jump},
        {Potion.damageBoost},
        {Potion.regeneration}
    };
    private final List<TileEntityBeacon.BeamSegment> beamSegments = Lists.newArrayList();
    private long beamRenderCounter;
    private float field_146014_j;
    private boolean isComplete;
    private int levels = -1;
    private int primaryEffect;
    private int secondaryEffect;
    private ItemStack payment;
    private String customName;

    @Override
    public void update() {
        if (this.worldObj.getTotalWorldTime() % 80L == 0L) {
            this.updateBeacon();
        }
    }

    public void updateBeacon() {
        this.updateSegmentColors();
        this.addEffectsToPlayers();
    }

    private void addEffectsToPlayers() {
        if (this.isComplete && this.levels > 0 && !this.worldObj.isRemote && this.primaryEffect > 0) {
            double var1 = this.levels * 10 + 10;
            byte var3 = 0;
            if (this.levels >= 4 && this.primaryEffect == this.secondaryEffect) {
                var3 = 1;
            }

            int var4 = this.pos.getX();
            int var5 = this.pos.getY();
            int var6 = this.pos.getZ();
            AxisAlignedBB var7 = new AxisAlignedBB(var4, var5, var6, var4 + 1, var5 + 1, var6 + 1)
                .expand(var1, var1, var1)
                .addCoord(0.0, this.worldObj.getHeight(), 0.0);
            List var8 = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, var7);

            for (EntityPlayer var10 : var8) {
                var10.addPotionEffect(new PotionEffect(this.primaryEffect, 180, var3, true, true));
            }

            if (this.levels >= 4 && this.primaryEffect != this.secondaryEffect && this.secondaryEffect > 0) {
                for (EntityPlayer var12 : var8) {
                    var12.addPotionEffect(new PotionEffect(this.secondaryEffect, 180, 0, true, true));
                }
            }
        }
    }

    private void updateSegmentColors() {
        int var1 = this.levels;
        int var2 = this.pos.getX();
        int var3 = this.pos.getY();
        int var4 = this.pos.getZ();
        this.levels = 0;
        this.beamSegments.clear();
        this.isComplete = true;
        TileEntityBeacon.BeamSegment var5 = new TileEntityBeacon.BeamSegment(EntitySheep.getDyeRgb(EnumDyeColor.WHITE));
        this.beamSegments.add(var5);
        boolean var6 = true;
        BlockPos.MutableBlockPos var7 = new BlockPos.MutableBlockPos();

        for (int var8 = var3 + 1; var8 < 256; var8++) {
            IBlockState var9 = this.worldObj.getBlockState(var7.set(var2, var8, var4));
            float[] var10;
            if (var9.getBlock() == Blocks.stained_glass) {
                var10 = EntitySheep.getDyeRgb(var9.getValue(BlockStainedGlass.COLOR));
            } else {
                if (var9.getBlock() != Blocks.stained_glass_pane) {
                    if (var9.getBlock().getLightOpacity() >= 15 && var9.getBlock() != Blocks.bedrock) {
                        this.isComplete = false;
                        this.beamSegments.clear();
                        break;
                    }

                    var5.incrementHeight();
                    continue;
                }

                var10 = EntitySheep.getDyeRgb(var9.getValue(BlockStainedGlassPane.COLOR));
            }

            if (!var6) {
                var10 = new float[]{
                    (var5.getColors()[0] + var10[0]) / 2.0F,
                    (var5.getColors()[1] + var10[1]) / 2.0F,
                    (var5.getColors()[2] + var10[2]) / 2.0F
                };
            }

            if (Arrays.equals(var10, var5.getColors())) {
                var5.incrementHeight();
            } else {
                var5 = new TileEntityBeacon.BeamSegment(var10);
                this.beamSegments.add(var5);
            }

            var6 = false;
        }

        if (this.isComplete) {
            for (int var14 = 1; var14 <= 4; this.levels = var14++) {
                int var16 = var3 - var14;
                if (var16 < 0) {
                    break;
                }

                boolean var18 = true;

                for (int var11 = var2 - var14; var11 <= var2 + var14 && var18; var11++) {
                    for (int var12 = var4 - var14; var12 <= var4 + var14; var12++) {
                        Block var13 = this.worldObj.getBlockState(new BlockPos(var11, var16, var12)).getBlock();
                        if (var13 != Blocks.emerald_block
                            && var13 != Blocks.gold_block
                            && var13 != Blocks.diamond_block
                            && var13 != Blocks.iron_block) {
                            var18 = false;
                            break;
                        }
                    }
                }

                if (!var18) {
                    break;
                }
            }

            if (this.levels == 0) {
                this.isComplete = false;
            }
        }

        if (!this.worldObj.isRemote && this.levels == 4 && var1 < this.levels) {
            for (EntityPlayer var17 : this.worldObj
                .getEntitiesWithinAABB(
                    EntityPlayer.class,
                    new AxisAlignedBB(var2, var3, var4, var2, var3 - 4, var4).expand(10.0, 5.0, 10.0)
                )) {
                var17.triggerAchievement(AchievementList.fullBeacon);
            }
        }
    }

    public List<TileEntityBeacon.BeamSegment> getBeamSegments() {
        return this.beamSegments;
    }

    public float shouldBeamRender() {
        if (!this.isComplete) {
            return 0.0F;
        }

        int var1 = (int)(this.worldObj.getTotalWorldTime() - this.beamRenderCounter);
        this.beamRenderCounter = this.worldObj.getTotalWorldTime();
        if (var1 > 1) {
            this.field_146014_j -= var1 / 40.0F;
            if (this.field_146014_j < 0.0F) {
                this.field_146014_j = 0.0F;
            }
        }

        this.field_146014_j += 0.025F;
        if (this.field_146014_j > 1.0F) {
            this.field_146014_j = 1.0F;
        }

        return this.field_146014_j;
    }

    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound var1 = new NBTTagCompound();
        this.writeToNBT(var1);
        return new S35PacketUpdateTileEntity(this.pos, 3, var1);
    }

    @Override
    public double getMaxRenderDistanceSquared() {
        return 65536.0;
    }

    private int func_183001_h(int par0) {
        if (par0 >= 0 && par0 < Potion.potionTypes.length && Potion.potionTypes[par0] != null) {
            Potion var2 = Potion.potionTypes[par0];
            return var2 != Potion.moveSpeed
                    && var2 != Potion.digSpeed
                    && var2 != Potion.resistance
                    && var2 != Potion.jump
                    && var2 != Potion.damageBoost
                    && var2 != Potion.regeneration
                ? 0
                : par0;
        } else {
            return 0;
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        this.primaryEffect = this.func_183001_h(par0.getInteger("Primary"));
        this.secondaryEffect = this.func_183001_h(par0.getInteger("Secondary"));
        this.levels = par0.getInteger("Levels");
    }

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        par0.setInteger("Primary", this.primaryEffect);
        par0.setInteger("Secondary", this.secondaryEffect);
        par0.setInteger("Levels", this.levels);
    }

    @Override
    public int getSizeInventory() {
        return 1;
    }

    @Override
    public ItemStack getStackInSlot(int par0) {
        return par0 == 0 ? this.payment : null;
    }

    @Override
    public ItemStack decrStackSize(int par0, int par1) {
        if (par0 != 0 || this.payment == null) {
            return null;
        } else if (par1 >= this.payment.stackSize) {
            ItemStack var3 = this.payment;
            this.payment = null;
            return var3;
        } else {
            this.payment.stackSize -= par1;
            return new ItemStack(this.payment.getItem(), par1, this.payment.getMetadata());
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int par0) {
        if (par0 == 0 && this.payment != null) {
            ItemStack var2 = this.payment;
            this.payment = null;
            return var2;
        } else {
            return null;
        }
    }

    @Override
    public void setInventorySlotContents(int par0, ItemStack par1) {
        if (par0 == 0) {
            this.payment = par1;
        }
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? this.customName : "container.beacon";
    }

    @Override
    public boolean hasCustomName() {
        return this.customName != null && this.customName.length() > 0;
    }

    public void setName(String par0) {
        this.customName = par0;
    }

    @Override
    public int getInventoryStackLimit() {
        return 1;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer par0) {
        return this.worldObj.getTileEntity(this.pos) != this
            ? false
            : par0.getDistanceSq(this.pos.getX() + 0.5, this.pos.getY() + 0.5, this.pos.getZ() + 0.5) <= 64.0;
    }

    @Override
    public void openInventory(EntityPlayer par0) {
    }

    @Override
    public void closeInventory(EntityPlayer par0) {
    }

    @Override
    public boolean isItemValidForSlot(int par0, ItemStack par1) {
        return par1.getItem() == Items.emerald
            || par1.getItem() == Items.diamond
            || par1.getItem() == Items.gold_ingot
            || par1.getItem() == Items.iron_ingot;
    }

    @Override
    public String getGuiID() {
        return "minecraft:beacon";
    }

    @Override
    public Container createContainer(InventoryPlayer par0, EntityPlayer par1) {
        return new ContainerBeacon(par0, this);
    }

    @Override
    public int getField(int par0) {
        switch (par0) {
            case 0:
                return this.levels;
            case 1:
                return this.primaryEffect;
            case 2:
                return this.secondaryEffect;
            default:
                return 0;
        }
    }

    @Override
    public void setField(int par0, int par1) {
        switch (par0) {
            case 0:
                this.levels = par1;
                break;
            case 1:
                this.primaryEffect = this.func_183001_h(par1);
                break;
            case 2:
                this.secondaryEffect = this.func_183001_h(par1);
        }
    }

    @Override
    public int getFieldCount() {
        return 3;
    }

    @Override
    public void clear() {
        this.payment = null;
    }

    @Override
    public boolean receiveClientEvent(int par0, int par1) {
        if (par0 == 1) {
            this.updateBeacon();
            return true;
        } else {
            return super.receiveClientEvent(par0, par1);
        }
    }

    public static class BeamSegment {
        private final float[] colors;
        private int height;

        public BeamSegment(float[] par0) {
            this.colors = par0;
            this.height = 1;
        }

        protected void incrementHeight() {
            this.height++;
        }

        public float[] getColors() {
            return this.colors;
        }

        public int getHeight() {
            return this.height;
        }
    }
}
