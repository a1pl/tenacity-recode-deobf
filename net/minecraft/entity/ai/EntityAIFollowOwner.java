package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAIFollowOwner extends EntityAIBase {
    private EntityTameable thePet;
    private EntityLivingBase theOwner;
    World theWorld;
    private double followSpeed;
    private PathNavigate petPathfinder;
    private int field_75343_h;
    float maxDist;
    float minDist;
    private boolean field_75344_i;

    public EntityAIFollowOwner(EntityTameable par0, double par1, float par2, float par3) {
        this.thePet = par0;
        this.theWorld = par0.worldObj;
        this.followSpeed = par1;
        this.petPathfinder = par0.getNavigator();
        this.minDist = par3;
        this.maxDist = par3;
        this.setMutexBits(3);
        if (!(par0.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityLivingBase var1 = this.thePet.getOwner();
        if (var1 == null) {
            return false;
        }

        if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).isSpectator()) {
            return false;
        }

        if (this.thePet.isSitting()) {
            return false;
        }

        if (this.thePet.getDistanceSqToEntity(var1) < this.minDist * this.minDist) {
            return false;
        }

        this.theOwner = var1;
        return true;
    }

    @Override
    public boolean continueExecuting() {
        return !this.petPathfinder.noPath()
            && this.thePet.getDistanceSqToEntity(this.theOwner) > this.maxDist * this.maxDist
            && !this.thePet.isSitting();
    }

    @Override
    public void startExecuting() {
        this.field_75343_h = 0;
        this.field_75344_i = ((PathNavigateGround)this.thePet.getNavigator()).getAvoidsWater();
        ((PathNavigateGround)this.thePet.getNavigator()).setAvoidsWater(false);
    }

    @Override
    public void resetTask() {
        this.theOwner = null;
        this.petPathfinder.clearPathEntity();
        ((PathNavigateGround)this.thePet.getNavigator()).setAvoidsWater(true);
    }

    private boolean func_181065_a(BlockPos par0) {
        IBlockState var2 = this.theWorld.getBlockState(par0);
        Block var3 = var2.getBlock();
        return var3 == Blocks.air ? true : !var3.isFullCube();
    }

    @Override
    public void updateTask() {
        this.thePet.getLookHelper().setLookPositionWithEntity(this.theOwner, 10.0F, this.thePet.getVerticalFaceSpeed());
        if (!this.thePet.isSitting() && --this.field_75343_h <= 0) {
            this.field_75343_h = 10;
            if (!this.petPathfinder.tryMoveToEntityLiving(this.theOwner, this.followSpeed)
                && !this.thePet.getLeashed()
                && this.thePet.getDistanceSqToEntity(this.theOwner) >= 144.0) {
                int var1 = MathHelper.floor_double(this.theOwner.posX) - 2;
                int var2 = MathHelper.floor_double(this.theOwner.posZ) - 2;
                int var3 = MathHelper.floor_double(this.theOwner.getEntityBoundingBox().minY);

                for (int var4 = 0; var4 <= 4; var4++) {
                    for (int var5 = 0; var5 <= 4; var5++) {
                        if ((var4 < 1 || var5 < 1 || var4 > 3 || var5 > 3)
                            && World.doesBlockHaveSolidTopSurface(
                                this.theWorld, new BlockPos(var1 + var4, var3 - 1, var2 + var5)
                            )
                            && this.func_181065_a(new BlockPos(var1 + var4, var3, var2 + var5))
                            && this.func_181065_a(new BlockPos(var1 + var4, var3 + 1, var2 + var5))) {
                            this.thePet
                                .setLocationAndAngles(
                                    var1 + var4 + 0.5F,
                                    var3,
                                    var2 + var5 + 0.5F,
                                    this.thePet.rotationYaw,
                                    this.thePet.rotationPitch
                                );
                            this.petPathfinder.clearPathEntity();
                            return;
                        }
                    }
                }
            }
        }
    }
}
