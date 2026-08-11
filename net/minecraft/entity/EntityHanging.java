package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import org.apache.commons.lang3.Validate;

public abstract class EntityHanging extends Entity {
    private int tickCounter1;
    protected BlockPos hangingPosition;
    public EnumFacing facingDirection;

    public EntityHanging(World par0) {
        super(par0);
        this.setSize(0.5F, 0.5F);
    }

    public EntityHanging(World par0, BlockPos par1) {
        this(par0);
        this.hangingPosition = par1;
    }

    @Override
    protected void entityInit() {
    }

    protected void updateFacingWithBoundingBox(EnumFacing par0) {
        Validate.notNull(par0);
        Validate.isTrue(par0.getAxis().isHorizontal());
        this.facingDirection = par0;
        this.prevRotationYaw = this.rotationYaw = this.facingDirection.getHorizontalIndex() * 90;
        this.updateBoundingBox();
    }

    private void updateBoundingBox() {
        if (this.facingDirection != null) {
            double var1 = this.hangingPosition.getX() + 0.5;
            double var3 = this.hangingPosition.getY() + 0.5;
            double var5 = this.hangingPosition.getZ() + 0.5;
            double var7 = 0.46875;
            double var9 = this.func_174858_a(this.getWidthPixels());
            double var11 = this.func_174858_a(this.getHeightPixels());
            var1 -= this.facingDirection.getFrontOffsetX() * 0.46875;
            var5 -= this.facingDirection.getFrontOffsetZ() * 0.46875;
            var3 += var11;
            EnumFacing var13 = this.facingDirection.rotateYCCW();
            var1 += var9 * var13.getFrontOffsetX();
            var5 += var9 * var13.getFrontOffsetZ();
            this.posX = var1;
            this.posY = var3;
            this.posZ = var5;
            double var14 = this.getWidthPixels();
            double var16 = this.getHeightPixels();
            double var18 = this.getWidthPixels();
            if (this.facingDirection.getAxis() == EnumFacing.Axis.Z) {
                var18 = 1.0;
            } else {
                var14 = 1.0;
            }

            var14 /= 32.0;
            var16 /= 32.0;
            var18 /= 32.0;
            this.setEntityBoundingBox(
                new AxisAlignedBB(var1 - var14, var3 - var16, var5 - var18, var1 + var14, var3 + var16, var5 + var18)
            );
        }
    }

    private double func_174858_a(int par0) {
        return par0 % 32 == 0 ? 0.5 : 0.0;
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.tickCounter1++ == 100 && !this.worldObj.isRemote) {
            this.tickCounter1 = 0;
            if (!this.isDead && !this.onValidSurface()) {
                this.setDead();
                this.onBroken((Entity)null);
            }
        }
    }

    public boolean onValidSurface() {
        if (!this.worldObj.getCollidingBoundingBoxes(this, this.getEntityBoundingBox()).isEmpty()) {
            return false;
        }

        int var1 = Math.max(1, this.getWidthPixels() / 16);
        int var2 = Math.max(1, this.getHeightPixels() / 16);
        BlockPos var3 = this.hangingPosition.offset(this.facingDirection.getOpposite());
        EnumFacing var4 = this.facingDirection.rotateYCCW();

        for (int var5 = 0; var5 < var1; var5++) {
            for (int var6 = 0; var6 < var2; var6++) {
                BlockPos var7 = var3.offset(var4, var5).up(var6);
                Block var8 = this.worldObj.getBlockState(var7).getBlock();
                if (!var8.getMaterial().isSolid() && !BlockRedstoneDiode.isRedstoneRepeaterBlockID(var8)) {
                    return false;
                }
            }
        }

        for (Entity var10 : this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox())) {
            if (var10 instanceof EntityHanging) {
                return false;
            }
        }

        return true;
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean hitByEntity(Entity par0) {
        return par0 instanceof EntityPlayer
            ? this.attackEntityFrom(DamageSource.causePlayerDamage((EntityPlayer)par0), 0.0F)
            : false;
    }

    @Override
    public EnumFacing getHorizontalFacing() {
        return this.facingDirection;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (!this.isDead && !this.worldObj.isRemote) {
            this.setDead();
            this.setBeenAttacked();
            this.onBroken(par0.getEntity());
        }

        return true;
    }

    @Override
    public void moveEntity(double par0, double par1, double par2) {
        if (!this.worldObj.isRemote && !this.isDead && par0 * par0 + par2 * par2 + par2 * par2 > 0.0) {
            this.setDead();
            this.onBroken((Entity)null);
        }
    }

    @Override
    public void addVelocity(double par0, double par1, double par2) {
        if (!this.worldObj.isRemote && !this.isDead && par0 * par0 + par2 * par2 + par2 * par2 > 0.0) {
            this.setDead();
            this.onBroken((Entity)null);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        par0.setByte("Facing", (byte)this.facingDirection.getHorizontalIndex());
        par0.setInteger("TileX", this.getHangingPosition().getX());
        par0.setInteger("TileY", this.getHangingPosition().getY());
        par0.setInteger("TileZ", this.getHangingPosition().getZ());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        this.hangingPosition = new BlockPos(
            par0.getInteger("TileX"), par0.getInteger("TileY"), par0.getInteger("TileZ")
        );
        EnumFacing var2;
        if (par0.hasKey("Direction", 99)) {
            var2 = EnumFacing.getHorizontal(par0.getByte("Direction"));
            this.hangingPosition = this.hangingPosition.offset(var2);
        } else if (par0.hasKey("Facing", 99)) {
            var2 = EnumFacing.getHorizontal(par0.getByte("Facing"));
        } else {
            var2 = EnumFacing.getHorizontal(par0.getByte("Dir"));
        }

        this.updateFacingWithBoundingBox(var2);
    }

    public abstract int getWidthPixels();

    public abstract int getHeightPixels();

    public abstract void onBroken(Entity par0);

    @Override
    protected boolean shouldSetPosAfterLoading() {
        return false;
    }

    @Override
    public void setPosition(double par0, double par1, double par2) {
        this.posX = par0;
        this.posY = par2;
        this.posZ = par2;
        BlockPos var7 = this.hangingPosition;
        this.hangingPosition = new BlockPos(par0, par2, par2);
        if (!this.hangingPosition.equals(var7)) {
            this.updateBoundingBox();
            this.isAirBorne = true;
        }
    }

    public BlockPos getHangingPosition() {
        return this.hangingPosition;
    }
}
