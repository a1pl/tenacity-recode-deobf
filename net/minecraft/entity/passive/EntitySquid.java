package net.minecraft.entity.passive;

import net.minecraft.block.material.Material;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySquid extends EntityWaterMob {
    public float squidPitch;
    public float prevSquidPitch;
    public float squidYaw;
    public float prevSquidYaw;
    public float squidRotation;
    public float prevSquidRotation;
    public float tentacleAngle;
    public float lastTentacleAngle;
    private float randomMotionSpeed;
    private float rotationVelocity;
    private float field_70871_bB;
    private float randomMotionVecX;
    private float randomMotionVecY;
    private float randomMotionVecZ;

    public EntitySquid(World par0) {
        super(par0);
        this.setSize(0.95F, 0.95F);
        this.rand.setSeed(1 + this.getEntityId());
        this.rotationVelocity = 1.0F / (this.rand.nextFloat() + 1.0F) * 0.2F;
        this.tasks.addTask(0, new EntitySquid.AIMoveRandom(this));
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0);
    }

    @Override
    public float getEyeHeight() {
        return this.height * 0.5F;
    }

    @Override
    protected String getLivingSound() {
        return null;
    }

    @Override
    protected String getHurtSound() {
        return null;
    }

    @Override
    protected String getDeathSound() {
        return null;
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F;
    }

    @Override
    protected Item getDropItem() {
        return null;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected void dropFewItems(boolean par0, int par1) {
        int var3 = this.rand.nextInt(3 + par1) + 1;

        for (int var4 = 0; var4 < var3; var4++) {
            this.entityDropItem(new ItemStack(Items.dye, 1, EnumDyeColor.BLACK.getDyeDamage()), 0.0F);
        }
    }

    @Override
    public boolean isInWater() {
        return this.worldObj
            .handleMaterialAcceleration(this.getEntityBoundingBox().expand(0.0, -0.6F, 0.0), Material.water, this);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.prevSquidPitch = this.squidPitch;
        this.prevSquidYaw = this.squidYaw;
        this.prevSquidRotation = this.squidRotation;
        this.lastTentacleAngle = this.tentacleAngle;
        this.squidRotation = this.squidRotation + this.rotationVelocity;
        if (this.squidRotation > Math.PI * 2) {
            if (this.worldObj.isRemote) {
                this.squidRotation = (float) (Math.PI * 2);
            } else {
                this.squidRotation = (float)(this.squidRotation - (Math.PI * 2));
                if (this.rand.nextInt(10) == 0) {
                    this.rotationVelocity = 1.0F / (this.rand.nextFloat() + 1.0F) * 0.2F;
                }

                this.worldObj.setEntityState(this, (byte)19);
            }
        }

        if (this.inWater) {
            if (this.squidRotation < (float) Math.PI) {
                float var1 = this.squidRotation / (float) Math.PI;
                this.tentacleAngle = MathHelper.sin(var1 * var1 * (float) Math.PI) * (float) Math.PI * 0.25F;
                if (var1 > 0.75) {
                    this.randomMotionSpeed = 1.0F;
                    this.field_70871_bB = 1.0F;
                } else {
                    this.field_70871_bB *= 0.8F;
                }
            } else {
                this.tentacleAngle = 0.0F;
                this.randomMotionSpeed *= 0.9F;
                this.field_70871_bB *= 0.99F;
            }

            if (!this.worldObj.isRemote) {
                this.motionX = this.randomMotionVecX * this.randomMotionSpeed;
                this.motionY = this.randomMotionVecY * this.randomMotionSpeed;
                this.motionZ = this.randomMotionVecZ * this.randomMotionSpeed;
            }

            float var2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.renderYawOffset = this.renderYawOffset
                + (
                        -((float)MathHelper.atan2(this.motionX, this.motionZ)) * 180.0F / (float) Math.PI
                            - this.renderYawOffset
                    )
                    * 0.1F;
            this.rotationYaw = this.renderYawOffset;
            this.squidYaw = (float)(this.squidYaw + Math.PI * this.field_70871_bB * 1.5);
            this.squidPitch = this.squidPitch
                + (-((float)MathHelper.atan2(var2, this.motionY)) * 180.0F / (float) Math.PI - this.squidPitch) * 0.1F;
        } else {
            this.tentacleAngle = MathHelper.abs(MathHelper.sin(this.squidRotation)) * (float) Math.PI * 0.25F;
            if (!this.worldObj.isRemote) {
                this.motionX = 0.0;
                this.motionY -= 0.08;
                this.motionY *= 0.98F;
                this.motionZ = 0.0;
            }

            this.squidPitch = (float)(this.squidPitch + (-90.0F - this.squidPitch) * 0.02);
        }
    }

    @Override
    public void moveEntityWithHeading(float par0, float par1) {
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
    }

    @Override
    public boolean getCanSpawnHere() {
        return this.posY > 45.0 && this.posY < this.worldObj.getSeaLevel() && super.getCanSpawnHere();
    }

    @Override
    public void handleStatusUpdate(byte par0) {
        if (par0 == 19) {
            this.squidRotation = 0.0F;
        } else {
            super.handleStatusUpdate(par0);
        }
    }

    public void func_175568_b(float par0, float par1, float par2) {
        this.randomMotionVecX = par0;
        this.randomMotionVecY = par1;
        this.randomMotionVecZ = par2;
    }

    public boolean func_175567_n() {
        return this.randomMotionVecX != 0.0F || this.randomMotionVecY != 0.0F || this.randomMotionVecZ != 0.0F;
    }

    static class AIMoveRandom extends EntityAIBase {
        private EntitySquid squid;

        public AIMoveRandom(EntitySquid par0) {
            this.squid = par0;
        }

        @Override
        public boolean shouldExecute() {
            return true;
        }

        @Override
        public void updateTask() {
            int var1 = this.squid.getAge();
            if (var1 > 100) {
                this.squid.func_175568_b(0.0F, 0.0F, 0.0F);
            } else if (this.squid.getRNG().nextInt(50) == 0 || !this.squid.inWater || !this.squid.func_175567_n()) {
                float var2 = this.squid.getRNG().nextFloat() * (float) Math.PI * 2.0F;
                float var3 = MathHelper.cos(var2) * 0.2F;
                float var4 = -0.1F + this.squid.getRNG().nextFloat() * 0.2F;
                float var5 = MathHelper.sin(var2) * 0.2F;
                this.squid.func_175568_b(var3, var4, var5);
            }
        }
    }
}
