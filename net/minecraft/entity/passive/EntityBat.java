package net.minecraft.entity.passive;

import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityBat extends EntityAmbientCreature {
    private BlockPos spawnPosition;

    public EntityBat(World par0) {
        super(par0);
        this.setSize(0.5F, 0.9F);
        this.setIsBatHanging(true);
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, new Byte((byte)0));
    }

    @Override
    protected float getSoundVolume() {
        return 0.1F;
    }

    @Override
    protected float getSoundPitch() {
        return super.getSoundPitch() * 0.95F;
    }

    @Override
    protected String getLivingSound() {
        return this.getIsBatHanging() && this.rand.nextInt(4) != 0 ? null : "mob.bat.idle";
    }

    @Override
    protected String getHurtSound() {
        return "mob.bat.hurt";
    }

    @Override
    protected String getDeathSound() {
        return "mob.bat.death";
    }

    @Override
    public boolean canBePushed() {
        return false;
    }

    @Override
    protected void collideWithEntity(Entity par0) {
    }

    @Override
    protected void collideWithNearbyEntities() {
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(6.0);
    }

    public boolean getIsBatHanging() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    public void setIsBatHanging(boolean par0) {
        byte var2 = this.dataWatcher.getWatchableObjectByte(16);
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(var2 | 1));
        } else {
            this.dataWatcher.updateObject(16, (byte)(var2 & -2));
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getIsBatHanging()) {
            this.motionX = this.motionY = this.motionZ = 0.0;
            this.posY = MathHelper.floor_double(this.posY) + 1.0 - this.height;
        } else {
            this.motionY *= 0.6F;
        }
    }

    @Override
    protected void updateAITasks() {
        super.updateAITasks();
        BlockPos var1 = new BlockPos(this);
        BlockPos var2 = var1.up();
        if (this.getIsBatHanging()) {
            if (!this.worldObj.getBlockState(var2).getBlock().isNormalCube()) {
                this.setIsBatHanging(false);
                this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1015, var1, 0);
            } else {
                if (this.rand.nextInt(200) == 0) {
                    this.rotationYawHead = this.rand.nextInt(360);
                }

                if (this.worldObj.getClosestPlayerToEntity(this, 4.0) != null) {
                    this.setIsBatHanging(false);
                    this.worldObj.playAuxSFXAtEntity((EntityPlayer)null, 1015, var1, 0);
                }
            }
        } else {
            if (this.spawnPosition != null
                && (!this.worldObj.isAirBlock(this.spawnPosition) || this.spawnPosition.getY() < 1)) {
                this.spawnPosition = null;
            }

            if (this.spawnPosition == null
                || this.rand.nextInt(30) == 0
                || this.spawnPosition.distanceSq((int)this.posX, (int)this.posY, (int)this.posZ) < 4.0) {
                this.spawnPosition = new BlockPos(
                    (int)this.posX + this.rand.nextInt(7) - this.rand.nextInt(7),
                    (int)this.posY + this.rand.nextInt(6) - 2,
                    (int)this.posZ + this.rand.nextInt(7) - this.rand.nextInt(7)
                );
            }

            double var3 = this.spawnPosition.getX() + 0.5 - this.posX;
            double var5 = this.spawnPosition.getY() + 0.1 - this.posY;
            double var7 = this.spawnPosition.getZ() + 0.5 - this.posZ;
            this.motionX = this.motionX + (Math.signum(var3) * 0.5 - this.motionX) * 0.1F;
            this.motionY = this.motionY + (Math.signum(var5) * 0.7F - this.motionY) * 0.1F;
            this.motionZ = this.motionZ + (Math.signum(var7) * 0.5 - this.motionZ) * 0.1F;
            float var9 = (float)(MathHelper.atan2(this.motionZ, this.motionX) * 180.0 / Math.PI) - 90.0F;
            float var10 = MathHelper.wrapAngleTo180_float(var9 - this.rotationYaw);
            this.moveForward = 0.5F;
            this.rotationYaw += var10;
            if (this.rand.nextInt(100) == 0 && this.worldObj.getBlockState(var2).getBlock().isNormalCube()) {
                this.setIsBatHanging(true);
            }
        }
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    public void fall(float par0, float par1) {
    }

    @Override
    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
    }

    @Override
    public boolean doesEntityNotTriggerPressurePlate() {
        return true;
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (!this.worldObj.isRemote && this.getIsBatHanging()) {
            this.setIsBatHanging(false);
        }

        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.dataWatcher.updateObject(16, par0.getByte("BatFlags"));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setByte("BatFlags", this.dataWatcher.getWatchableObjectByte(16));
    }

    @Override
    public boolean getCanSpawnHere() {
        BlockPos var1 = new BlockPos(this.posX, this.getEntityBoundingBox().minY, this.posZ);
        if (var1.getY() >= this.worldObj.getSeaLevel()) {
            return false;
        }

        int var2 = this.worldObj.getLightFromNeighbors(var1);
        byte var3 = 4;
        if (this.isDateAroundHalloween(this.worldObj.getCurrentDate())) {
            var3 = 7;
        } else if (this.rand.nextBoolean()) {
            return false;
        }

        return var2 > this.rand.nextInt(var3) ? false : super.getCanSpawnHere();
    }

    private boolean isDateAroundHalloween(Calendar par0) {
        return par0.get(2) + 1 == 10 && par0.get(5) >= 20 || par0.get(2) + 1 == 11 && par0.get(5) <= 3;
    }

    @Override
    public float getEyeHeight() {
        return this.height / 2.0F;
    }
}
