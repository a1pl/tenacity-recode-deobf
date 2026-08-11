package net.minecraft.entity.item;

import net.minecraft.block.BlockRailBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class EntityMinecartTNT extends EntityMinecart {
    private int minecartTNTFuse = -1;

    public EntityMinecartTNT(World par0) {
        super(par0);
    }

    public EntityMinecartTNT(World par0, double par1, double par2, double par3) {
        super(par0, par1, par3, par3);
    }

    @Override
    public EntityMinecart.EnumMinecartType getMinecartType() {
        return EntityMinecart.EnumMinecartType.TNT;
    }

    @Override
    public IBlockState getDefaultDisplayTile() {
        return Blocks.tnt.getDefaultState();
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.minecartTNTFuse > 0) {
            this.minecartTNTFuse--;
            this.worldObj
                .spawnParticle(EnumParticleTypes.SMOKE_NORMAL, this.posX, this.posY + 0.5, this.posZ, 0.0, 0.0, 0.0);
        } else if (this.minecartTNTFuse == 0) {
            this.explodeCart(this.motionX * this.motionX + this.motionZ * this.motionZ);
        }

        if (this.isCollidedHorizontally) {
            double var1 = this.motionX * this.motionX + this.motionZ * this.motionZ;
            if (var1 >= 0.01F) {
                this.explodeCart(var1);
            }
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        Entity var3 = par0.getSourceOfDamage();
        if (var3 instanceof EntityArrow) {
            EntityArrow var4 = (EntityArrow)var3;
            if (var4.isBurning()) {
                this.explodeCart(
                    var4.motionX * var4.motionX + var4.motionY * var4.motionY + var4.motionZ * var4.motionZ
                );
            }
        }

        return super.attackEntityFrom(par0, par1);
    }

    @Override
    public void killMinecart(DamageSource par0) {
        super.killMinecart(par0);
        double var2 = this.motionX * this.motionX + this.motionZ * this.motionZ;
        if (!par0.isExplosion() && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            this.entityDropItem(new ItemStack(Blocks.tnt, 1), 0.0F);
        }

        if (par0.isFireDamage() || par0.isExplosion() || var2 >= 0.01F) {
            this.explodeCart(var2);
        }
    }

    protected void explodeCart(double par0) {
        if (!this.worldObj.isRemote) {
            double var3 = Math.sqrt(par0);
            if (var3 > 5.0) {
                var3 = 5.0;
            }

            this.worldObj
                .createExplosion(
                    this, this.posX, this.posY, this.posZ, (float)(4.0 + this.rand.nextDouble() * 1.5 * var3), true
                );
            this.setDead();
        }
    }

    @Override
    public void fall(float par0, float par1) {
        if (par0 >= 3.0F) {
            float var3 = par0 / 10.0F;
            this.explodeCart(var3 * var3);
        }

        super.fall(par0, par1);
    }

    @Override
    public void onActivatorRailPass(int par0, int par1, int par2, boolean par3) {
        if (par3 && this.minecartTNTFuse < 0) {
            this.ignite();
        }
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 10) {
            this.ignite();
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    public void ignite() {
        this.minecartTNTFuse = 80;
        if (!this.worldObj.isRemote) {
            this.worldObj.setEntityState(this, (byte)10);
            if (!this.isSilent()) {
                this.worldObj.playSoundAtEntity(this, "game.tnt.primed", 1.0F, 1.0F);
            }
        }
    }

    public int getFuseTicks() {
        return this.minecartTNTFuse;
    }

    public boolean isIgnited() {
        return this.minecartTNTFuse > -1;
    }

    @Override
    public float getExplosionResistance(Explosion par0, World par1, BlockPos par2, IBlockState par3) {
        return this.isIgnited() && (BlockRailBase.isRailBlock(par3) || BlockRailBase.isRailBlock(par1, par2.up()))
            ? 0.0F
            : super.getExplosionResistance(par0, par1, par2, par3);
    }

    @Override
    public boolean verifyExplosion(Explosion par0, World par1, BlockPos par2, IBlockState par3, float par4) {
        return this.isIgnited() && (BlockRailBase.isRailBlock(par3) || BlockRailBase.isRailBlock(par1, par2.up()))
            ? false
            : super.verifyExplosion(par0, par1, par2, par3, par4);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        super.readEntityFromNBT(par0);
        if (par0.hasKey("TNTFuse", 99)) {
            this.minecartTNTFuse = par0.getInteger("TNTFuse");
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        super.writeEntityToNBT(par0);
        par0.setInteger("TNTFuse", this.minecartTNTFuse);
    }
}
