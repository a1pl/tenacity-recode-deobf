package net.minecraft.entity;

import net.minecraft.block.BlockFence;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntityLeashKnot extends EntityHanging {
    public EntityLeashKnot(World par0) {
        super(par0);
    }

    public EntityLeashKnot(World par0, BlockPos par1) {
        super(par0, par1);
        this.setPosition(par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5);
        float var3 = 0.125F;
        float var4 = 0.1875F;
        float var5 = 0.25F;
        this.setEntityBoundingBox(
            new AxisAlignedBB(
                this.posX - 0.1875,
                this.posY - 0.25 + 0.125,
                this.posZ - 0.1875,
                this.posX + 0.1875,
                this.posY + 0.25 + 0.125,
                this.posZ + 0.1875
            )
        );
    }

    @Override
    protected void entityInit() {
        super.entityInit();
    }

    @Override
    public void updateFacingWithBoundingBox(EnumFacing par0) {
    }

    @Override
    public int getWidthPixels() {
        return 9;
    }

    @Override
    public int getHeightPixels() {
        return 9;
    }

    @Override
    public float getEyeHeight() {
        return -0.0625F;
    }

    @Override
    public boolean isInRangeToRenderDist(double par0) {
        return par0 < 1024.0;
    }

    @Override
    public void onBroken(Entity par0) {
    }

    @Override
    public boolean writeToNBTOptional(NBTTagCompound par0) {
        return false;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        ItemStack var2 = par0.getHeldItem();
        boolean var3 = false;
        if (var2 != null && var2.getItem() == Items.lead && !this.worldObj.isRemote) {
            double var4 = 7.0;

            for (EntityLiving var7 : this.worldObj
                .getEntitiesWithinAABB(
                    EntityLiving.class,
                    new AxisAlignedBB(
                        this.posX - var4,
                        this.posY - var4,
                        this.posZ - var4,
                        this.posX + var4,
                        this.posY + var4,
                        this.posZ + var4
                    )
                )) {
                if (var7.getLeashed() && var7.getLeashedToEntity() == par0) {
                    var7.setLeashedToEntity(this, true);
                    var3 = true;
                }
            }
        }

        if (!this.worldObj.isRemote && !var3) {
            this.setDead();
            if (par0.capabilities.isCreativeMode) {
                double var8 = 7.0;

                for (EntityLiving var10 : this.worldObj
                    .getEntitiesWithinAABB(
                        EntityLiving.class,
                        new AxisAlignedBB(
                            this.posX - var8,
                            this.posY - var8,
                            this.posZ - var8,
                            this.posX + var8,
                            this.posY + var8,
                            this.posZ + var8
                        )
                    )) {
                    if (var10.getLeashed() && var10.getLeashedToEntity() == this) {
                        var10.clearLeashed(true, false);
                    }
                }
            }
        }

        return true;
    }

    @Override
    public boolean onValidSurface() {
        return this.worldObj.getBlockState(this.hangingPosition).getBlock() instanceof BlockFence;
    }

    public static EntityLeashKnot createKnot(World par0, BlockPos par1) {
        EntityLeashKnot var2 = new EntityLeashKnot(par0, par1);
        var2.forceSpawn = true;
        par0.spawnEntityInWorld(var2);
        return var2;
    }

    public static EntityLeashKnot getKnotForPosition(World par0, BlockPos par1) {
        int var2 = par1.getX();
        int var3 = par1.getY();
        int var4 = par1.getZ();

        for (EntityLeashKnot var6 : par0.getEntitiesWithinAABB(
            EntityLeashKnot.class,
            new AxisAlignedBB(var2 - 1.0, var3 - 1.0, var4 - 1.0, var2 + 1.0, var3 + 1.0, var4 + 1.0)
        )) {
            if (var6.getHangingPosition().equals(par1)) {
                return var6;
            }
        }

        return null;
    }
}
