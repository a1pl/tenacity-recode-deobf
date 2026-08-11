package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityAnimal extends EntityAgeable implements IAnimals {
    protected Block spawnableBlock = Blocks.grass;
    private int inLove;
    private EntityPlayer playerInLove;

    public EntityAnimal(World par0) {
        super(par0);
    }

    @Override
    protected void updateAITasks() {
        if (this.getGrowingAge() != 0) {
            this.inLove = 0;
        }

        super.updateAITasks();
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.getGrowingAge() != 0) {
            this.inLove = 0;
        }

        if (this.inLove > 0) {
            this.inLove--;
            if (this.inLove % 10 == 0) {
                double var1 = this.rand.nextGaussian() * 0.02;
                double var3 = this.rand.nextGaussian() * 0.02;
                double var5 = this.rand.nextGaussian() * 0.02;
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.HEART,
                        this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        this.posY + 0.5 + this.rand.nextFloat() * this.height,
                        this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        var1,
                        var3,
                        var5
                    );
            }
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        this.inLove = 0;
        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public float getBlockPathWeight(BlockPos par0) {
        return this.worldObj.getBlockState(par0.down()).getBlock() == Blocks.grass
            ? 10.0F
            : this.worldObj.getLightBrightness(par0) - 0.5F;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("InLove", this.inLove);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.inLove = par0.getInteger("InLove");
    }

    @Override
    public boolean getCanSpawnHere() {
        int var1 = MathHelper.floor_double(this.posX);
        int var2 = MathHelper.floor_double(this.getEntityBoundingBox().minY);
        int var3 = MathHelper.floor_double(this.posZ);
        BlockPos var4 = new BlockPos(var1, var2, var3);
        return this.worldObj.getBlockState(var4.down()).getBlock() == this.spawnableBlock
            && this.worldObj.getLight(var4) > 8
            && super.getCanSpawnHere();
    }

    @Override
    public int getTalkInterval() {
        return 120;
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }

    @Override
    protected int getExperiencePoints(EntityPlayer par0) {
        return 1 + this.worldObj.rand.nextInt(3);
    }

    public boolean isBreedingItem(ItemStack par0) {
        return par0 == null ? false : par0.getItem() == Items.wheat;
    }

    @Override
    public boolean interact(EntityPlayer par0) {
        ItemStack var2 = par0.inventory.getCurrentItem();
        if (var2 != null) {
            if (this.isBreedingItem(var2) && this.getGrowingAge() == 0 && this.inLove <= 0) {
                this.consumeItemFromStack(par0, var2);
                this.setInLove(par0);
                return true;
            }

            if (this.isChild() && this.isBreedingItem(var2)) {
                this.consumeItemFromStack(par0, var2);
                this.func_175501_a((int)(-this.getGrowingAge() / 20 * 0.1F), true);
                return true;
            }
        }

        return super.interact(par0);
    }

    protected void consumeItemFromStack(EntityPlayer par0, ItemStack par1) {
        if (!par0.capabilities.isCreativeMode) {
            par1.stackSize--;
            if (par1.stackSize <= 0) {
                par0.inventory.setInventorySlotContents(par0.inventory.currentItem, (ItemStack)null);
            }
        }
    }

    public void setInLove(EntityPlayer par0) {
        this.inLove = 600;
        this.playerInLove = par0;
        this.worldObj.setEntityState(this, (byte)18);
    }

    public EntityPlayer getPlayerInLove() {
        return this.playerInLove;
    }

    public boolean isInLove() {
        return this.inLove > 0;
    }

    public void resetInLove() {
        this.inLove = 0;
    }

    public boolean canMateWith(EntityAnimal par0) {
        return par0 == this ? false : (par0.getClass() != this.getClass() ? false : this.isInLove() && par0.isInLove());
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 18) {
            for (int var2 = 0; var2 < 7; var2++) {
                double var3 = this.rand.nextGaussian() * 0.02;
                double var5 = this.rand.nextGaussian() * 0.02;
                double var7 = this.rand.nextGaussian() * 0.02;
                this.worldObj
                    .spawnParticle(
                        EnumParticleTypes.HEART,
                        this.posX + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        this.posY + 0.5 + this.rand.nextFloat() * this.height,
                        this.posZ + this.rand.nextFloat() * this.width * 2.0F - this.width,
                        var3,
                        var5,
                        var7
                    );
            }
        } else {
            super.handleStatusUpdate(par0);
        }
    }
}
