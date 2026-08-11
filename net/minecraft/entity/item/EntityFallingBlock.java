package net.minecraft.entity.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityFallingBlock extends Entity {
    private IBlockState fallTile;
    public int fallTime;
    public boolean shouldDropItem = true;
    private boolean canSetAsBlock;
    private boolean hurtEntities;
    private int fallHurtMax = 40;
    private float fallHurtAmount = 2.0F;
    public NBTTagCompound tileEntityData;

    public EntityFallingBlock(World par0) {
        super(par0);
    }

    public EntityFallingBlock(World par0, double par1, double par2, double par3, IBlockState par4) {
        super(par0);
        this.fallTile = par4;
        this.preventEntitySpawning = true;
        this.setSize(0.98F, 0.98F);
        this.setPosition(par1, par3, par3);
        this.motionX = 0.0;
        this.motionY = 0.0;
        this.motionZ = 0.0;
        this.prevPosX = par1;
        this.prevPosY = par3;
        this.prevPosZ = par3;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public boolean canBeCollidedWith() {
        return !this.isDead;
    }

    @Override
    public void onUpdate() {
        Block var1 = this.fallTile.getBlock();
        if (var1.getMaterial() == Material.air) {
            this.setDead();
        } else {
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            if (this.fallTime++ == 0) {
                BlockPos var2 = new BlockPos(this);
                if (this.worldObj.getBlockState(var2).getBlock() == var1) {
                    this.worldObj.setBlockToAir(var2);
                } else if (!this.worldObj.isRemote) {
                    this.setDead();
                    return;
                }
            }

            this.motionY -= 0.04F;
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.98F;
            this.motionY *= 0.98F;
            this.motionZ *= 0.98F;
            if (!this.worldObj.isRemote) {
                BlockPos var8 = new BlockPos(this);
                if (this.onGround) {
                    this.motionX *= 0.7F;
                    this.motionZ *= 0.7F;
                    this.motionY *= -0.5;
                    if (this.worldObj.getBlockState(var8).getBlock() != Blocks.piston_extension) {
                        this.setDead();
                        if (!this.canSetAsBlock) {
                            if (this.worldObj
                                    .canBlockBePlaced(var1, var8, true, EnumFacing.UP, (Entity)null, (ItemStack)null)
                                && !BlockFalling.canFallInto(this.worldObj, var8.down())
                                && this.worldObj.setBlockState(var8, this.fallTile, 3)) {
                                if (var1 instanceof BlockFalling) {
                                    ((BlockFalling)var1).onEndFalling(this.worldObj, var8);
                                }

                                if (this.tileEntityData != null && var1 instanceof ITileEntityProvider) {
                                    TileEntity var3 = this.worldObj.getTileEntity(var8);
                                    if (var3 != null) {
                                        NBTTagCompound var4 = new NBTTagCompound();
                                        var3.writeToNBT(var4);

                                        for (String var6 : this.tileEntityData.getKeySet()) {
                                            NBTBase var7 = this.tileEntityData.getTag(var6);
                                            if (!var6.equals("x") && !var6.equals("y") && !var6.equals("z")) {
                                                var4.setTag(var6, var7.copy());
                                            }
                                        }

                                        var3.readFromNBT(var4);
                                        var3.markDirty();
                                    }
                                }
                            } else if (this.shouldDropItem && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                                this.entityDropItem(new ItemStack(var1, 1, var1.damageDropped(this.fallTile)), 0.0F);
                            }
                        }
                    }
                } else if (this.fallTime > 100 && !this.worldObj.isRemote && (var8.getY() < 1 || var8.getY() > 256)
                    || this.fallTime > 600) {
                    if (this.shouldDropItem && this.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                        this.entityDropItem(new ItemStack(var1, 1, var1.damageDropped(this.fallTile)), 0.0F);
                    }

                    this.setDead();
                }
            }
        }
    }

    @Override
    public void fall(float par0, float par1) {
        Block var3 = this.fallTile.getBlock();
        if (this.hurtEntities) {
            int var4 = MathHelper.ceiling_float_int(par0 - 1.0F);
            if (var4 > 0) {
                ArrayList var5 = Lists.newArrayList(
                    this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getEntityBoundingBox())
                );
                boolean var6 = var3 == Blocks.anvil;
                DamageSource var7 = var6 ? DamageSource.anvil : DamageSource.fallingBlock;

                for (Entity var9 : var5) {
                    var9.attackEntityFrom(
                        var7, Math.min(MathHelper.floor_float(var4 * this.fallHurtAmount), this.fallHurtMax)
                    );
                }

                if (var6 && this.rand.nextFloat() < 0.05F + var4 * 0.05) {
                    int var10 = this.fallTile.getValue(BlockAnvil.DAMAGE);
                    if (++var10 > 2) {
                        this.canSetAsBlock = true;
                    } else {
                        this.fallTile = this.fallTile.withProperty(BlockAnvil.DAMAGE, var10);
                    }
                }
            }
        }
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
        Block var2 = this.fallTile != null ? this.fallTile.getBlock() : Blocks.air;
        ResourceLocation var3 = Block.blockRegistry.getNameForObject(var2);
        par0.setString("Block", var3 == null ? "" : var3.toString());
        par0.setByte("Data", (byte)var2.getMetaFromState(this.fallTile));
        par0.setByte("Time", (byte)this.fallTime);
        par0.setBoolean("DropItem", this.shouldDropItem);
        par0.setBoolean("HurtEntities", this.hurtEntities);
        par0.setFloat("FallHurtAmount", this.fallHurtAmount);
        par0.setInteger("FallHurtMax", this.fallHurtMax);
        if (this.tileEntityData != null) {
            par0.setTag("TileEntityData", this.tileEntityData);
        }
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
        int var2 = par0.getByte("Data") & 255;
        if (par0.hasKey("Block", 8)) {
            this.fallTile = Block.getBlockFromName(par0.getString("Block")).getStateFromMeta(var2);
        } else if (par0.hasKey("TileID", 99)) {
            this.fallTile = Block.getBlockById(par0.getInteger("TileID")).getStateFromMeta(var2);
        } else {
            this.fallTile = Block.getBlockById(par0.getByte("Tile") & 255).getStateFromMeta(var2);
        }

        this.fallTime = par0.getByte("Time") & 255;
        Block var3 = this.fallTile.getBlock();
        if (par0.hasKey("HurtEntities", 99)) {
            this.hurtEntities = par0.getBoolean("HurtEntities");
            this.fallHurtAmount = par0.getFloat("FallHurtAmount");
            this.fallHurtMax = par0.getInteger("FallHurtMax");
        } else if (var3 == Blocks.anvil) {
            this.hurtEntities = true;
        }

        if (par0.hasKey("DropItem", 99)) {
            this.shouldDropItem = par0.getBoolean("DropItem");
        }

        if (par0.hasKey("TileEntityData", 10)) {
            this.tileEntityData = par0.getCompoundTag("TileEntityData");
        }

        if (var3 == null || var3.getMaterial() == Material.air) {
            this.fallTile = Blocks.sand.getDefaultState();
        }
    }

    public World getWorldObj() {
        return this.worldObj;
    }

    public void setHurtEntities(boolean par0) {
        this.hurtEntities = par0;
    }

    @Override
    public boolean canRenderOnFire() {
        return false;
    }

    @Override
    public void addEntityCrashInfo(CrashReportCategory par0) {
        super.addEntityCrashInfo(par0);
        if (this.fallTile != null) {
            Block var2 = this.fallTile.getBlock();
            par0.addCrashSection("Immitating block ID", Block.getIdFromBlock(var2));
            par0.addCrashSection("Immitating block data", var2.getMetaFromState(this.fallTile));
        }
    }

    public IBlockState getBlock() {
        return this.fallTile;
    }
}
