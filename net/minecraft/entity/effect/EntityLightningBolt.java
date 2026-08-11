package net.minecraft.entity.effect;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityLightningBolt extends EntityWeatherEffect {
    private int lightningState;
    public long boltVertex;
    private int boltLivingTime;

    public EntityLightningBolt(World par0, double par1, double par2, double par3) {
        super(par0);
        this.setLocationAndAngles(par1, par3, par3, 0.0F, 0.0F);
        this.lightningState = 2;
        this.boltVertex = this.rand.nextLong();
        this.boltLivingTime = this.rand.nextInt(3) + 1;
        BlockPos var8 = new BlockPos(this);
        if (!par0.isRemote
            && par0.getGameRules().getBoolean("doFireTick")
            && (par0.getDifficulty() == EnumDifficulty.NORMAL || par0.getDifficulty() == EnumDifficulty.HARD)
            && par0.isAreaLoaded(var8, 10)) {
            if (par0.getBlockState(var8).getBlock().getMaterial() == Material.air
                && Blocks.fire.canPlaceBlockAt(par0, var8)) {
                par0.setBlockState(var8, Blocks.fire.getDefaultState());
            }

            for (int var9 = 0; var9 < 4; var9++) {
                BlockPos var10 = var8.add(this.rand.nextInt(3) - 1, this.rand.nextInt(3) - 1, this.rand.nextInt(3) - 1);
                if (par0.getBlockState(var10).getBlock().getMaterial() == Material.air
                    && Blocks.fire.canPlaceBlockAt(par0, var10)) {
                    par0.setBlockState(var10, Blocks.fire.getDefaultState());
                }
            }
        }
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.lightningState == 2) {
            this.worldObj
                .playSoundEffect(
                    this.posX,
                    this.posY,
                    this.posZ,
                    "ambient.weather.thunder",
                    10000.0F,
                    0.8F + this.rand.nextFloat() * 0.2F
                );
            this.worldObj
                .playSoundEffect(
                    this.posX, this.posY, this.posZ, "random.explode", 2.0F, 0.5F + this.rand.nextFloat() * 0.2F
                );
        }

        this.lightningState--;
        if (this.lightningState < 0) {
            if (this.boltLivingTime == 0) {
                this.setDead();
            } else if (this.lightningState < -this.rand.nextInt(10)) {
                this.boltLivingTime--;
                this.lightningState = 1;
                this.boltVertex = this.rand.nextLong();
                BlockPos var1 = new BlockPos(this);
                if (!this.worldObj.isRemote
                    && this.worldObj.getGameRules().getBoolean("doFireTick")
                    && this.worldObj.isAreaLoaded(var1, 10)
                    && this.worldObj.getBlockState(var1).getBlock().getMaterial() == Material.air
                    && Blocks.fire.canPlaceBlockAt(this.worldObj, var1)) {
                    this.worldObj.setBlockState(var1, Blocks.fire.getDefaultState());
                }
            }
        }

        if (this.lightningState >= 0) {
            if (this.worldObj.isRemote) {
                this.worldObj.setLastLightningBolt(2);
            } else {
                double var6 = 3.0;
                List var3 = this.worldObj
                    .getEntitiesWithinAABBExcludingEntity(
                        this,
                        new AxisAlignedBB(
                            this.posX - var6,
                            this.posY - var6,
                            this.posZ - var6,
                            this.posX + var6,
                            this.posY + 6.0 + var6,
                            this.posZ + var6
                        )
                    );

                for (int var4 = 0; var4 < var3.size(); var4++) {
                    Entity var5 = (Entity)var3.get(var4);
                    var5.onStruckByLightning(this);
                }
            }
        }
    }

    @Override
    protected void entityInit() {
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound par0) {
    }

    @Override
    protected void writeEntityToNBT(NBTTagCompound par0) {
    }
}
