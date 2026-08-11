package net.minecraft.entity.item;

import net.minecraft.block.BlockFurnace;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityMinecartFurnace extends EntityMinecart {
    private int fuel;
    public double pushX;
    public double pushZ;

    public EntityMinecartFurnace(World par0) {
        super(par0);
    }

    public EntityMinecartFurnace(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    public EntityMinecart.EnumMinecartType getMinecartType() {
        return EntityMinecart.EnumMinecartType.FURNACE;
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, new Byte((byte)0));
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.fuel > 0) {
            this.fuel--;
        }

        if (this.fuel <= 0) {
            this.pushX = this.pushZ = 0.0;
        }

        this.setMinecartPowered(this.fuel > 0);
        if (this.isMinecartPowered() && this.rand.nextInt(4) == 0) {
            this.worldObj
                .spawnParticle(EnumParticleTypes.SMOKE_LARGE, this.posX, this.posY + 0.8, this.posZ, 0.0, 0.0, 0.0);
        }
    }

    @Override
    protected double getMaximumSpeed() {
        return 0.2;
    }

    @Override
    public void killMinecart(DamageSource par0) {
        super.killMinecart(par0);
        if (!par0.isExplosion() && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            this.entityDropItem(new ItemStack(Blocks.furnace, 1), 0.0F);
        }
    }

    @Override
    protected void func_180460_a(BlockPos par0, IBlockState par1) {
        super.func_180460_a(par0, par1);
        double var3 = this.pushX * this.pushX + this.pushZ * this.pushZ;
        if (var3 > 1.0E-4 && this.motionX * this.motionX + this.motionZ * this.motionZ > 0.001) {
            var3 = MathHelper.sqrt_double(var3);
            this.pushX /= var3;
            this.pushZ /= var3;
            if (this.pushX * this.motionX + this.pushZ * this.motionZ < 0.0) {
                this.pushX = 0.0;
                this.pushZ = 0.0;
            } else {
                double var5 = var3 / this.getMaximumSpeed();
                this.pushX *= var5;
                this.pushZ *= var5;
            }
        }
    }

    @Override
    protected void applyDrag() {
        double var1 = this.pushX * this.pushX + this.pushZ * this.pushZ;
        if (var1 > 1.0E-4) {
            var1 = MathHelper.sqrt_double(var1);
            this.pushX /= var1;
            this.pushZ /= var1;
            double var3 = 1.0;
            this.motionX *= 0.8F;
            this.motionY *= 0.0;
            this.motionZ *= 0.8F;
            this.motionX = this.motionX + this.pushX * var3;
            this.motionZ = this.motionZ + this.pushZ * var3;
        } else {
            this.motionX *= 0.98F;
            this.motionY *= 0.0;
            this.motionZ *= 0.98F;
        }

        super.applyDrag();
    }

    @Override
    public boolean interactFirst(EntityPlayer par0) {
        ItemStack var2 = par0.inventory.getCurrentItem();
        if (var2 != null && var2.getItem() == Items.coal) {
            if (!par0.capabilities.isCreativeMode && --var2.stackSize == 0) {
                par0.inventory.setInventorySlotContents(par0.inventory.currentItem, (ItemStack)null);
            }

            this.fuel += 3600;
        }

        this.pushX = this.posX - par0.posX;
        this.pushZ = this.posZ - par0.posZ;
        return true;
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setDouble("PushX", this.pushX);
        par0.setDouble("PushZ", this.pushZ);
        par0.setShort("Fuel", (short)this.fuel);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        this.pushX = par0.getDouble("PushX");
        this.pushZ = par0.getDouble("PushZ");
        this.fuel = par0.getShort("Fuel");
    }

    protected boolean isMinecartPowered() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 1) != 0;
    }

    protected void setMinecartPowered(boolean par0) {
        if (par0) {
            this.dataWatcher.updateObject(16, (byte)(this.dataWatcher.getWatchableObjectByte(16) | 1));
        } else {
            this.dataWatcher.updateObject(16, (byte)(this.dataWatcher.getWatchableObjectByte(16) & -2));
        }
    }

    @Override
    public IBlockState getDefaultDisplayTile() {
        return (this.isMinecartPowered() ? Blocks.lit_furnace : Blocks.furnace)
            .getDefaultState()
            .withProperty(BlockFurnace.FACING, EnumFacing.NORTH);
    }
}
