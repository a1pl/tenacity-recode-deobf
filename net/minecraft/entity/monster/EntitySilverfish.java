package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntitySilverfish extends EntityMob {
    private EntitySilverfish.AISummonSilverfish summonSilverfish;

    public EntitySilverfish(World par0) {
        super(par0);
        this.setSize(0.4F, 0.3F);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(3, this.summonSilverfish = new EntitySilverfish.AISummonSilverfish(this));
        this.tasks.addTask(4, new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.0, false));
        this.tasks.addTask(5, new EntitySilverfish.AIHideInStone(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget<>(this, EntityPlayer.class, true));
    }

    @Override
    public double getYOffset() {
        return 0.2;
    }

    @Override
    public float getEyeHeight() {
        return 0.1F;
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(8.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(1.0);
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected String getLivingSound() {
        return "mob.silverfish.say";
    }

    @Override
    protected String getHurtSound() {
        return "mob.silverfish.hit";
    }

    @Override
    protected String getDeathSound() {
        return "mob.silverfish.kill";
    }

    @Override
    public boolean attackEntityFrom(DamageSource par0, float par1) {
        if (this.isEntityInvulnerable(par0)) {
            return false;
        }

        if (par0 instanceof EntityDamageSource || par0 == DamageSource.magic) {
            this.summonSilverfish.func_179462_f();
        }

        return super.attackEntityFrom(par0, par1);
    }

    @Override
    protected void playStepSound(BlockPos par0, Block par1) {
        this.playSound("mob.silverfish.step", 0.15F, 1.0F);
    }

    @Override
    protected Item getDropItem() {
        return null;
    }

    @Override
    public void onUpdate() {
        this.renderYawOffset = this.rotationYaw;
        super.onUpdate();
    }

    @Override
    public float getBlockPathWeight(BlockPos par0) {
        return this.worldObj.getBlockState(par0.down()).getBlock() == Blocks.stone
            ? 10.0F
            : super.getBlockPathWeight(par0);
    }

    @Override
    protected boolean isValidLightLevel() {
        return true;
    }

    @Override
    public boolean getCanSpawnHere() {
        if (super.getCanSpawnHere()) {
            EntityPlayer var1 = this.worldObj.getClosestPlayerToEntity(this, 5.0);
            return var1 == null;
        } else {
            return false;
        }
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.ARTHROPOD;
    }

    static class AIHideInStone extends EntityAIWander {
        private final EntitySilverfish silverfish;
        private EnumFacing facing;
        private boolean field_179484_c;

        public AIHideInStone(EntitySilverfish par0) {
            super(par0, 1.0, 10);
            this.silverfish = par0;
            this.setMutexBits(1);
        }

        @Override
        public boolean shouldExecute() {
            if (this.silverfish.getAttackTarget() != null) {
                return false;
            }

            if (!this.silverfish.getNavigator().noPath()) {
                return false;
            }

            Random var1 = this.silverfish.getRNG();
            if (var1.nextInt(10) == 0) {
                this.facing = EnumFacing.random(var1);
                BlockPos var2 = new BlockPos(this.silverfish.posX, this.silverfish.posY + 0.5, this.silverfish.posZ)
                    .offset(this.facing);
                IBlockState var3 = this.silverfish.worldObj.getBlockState(var2);
                if (BlockSilverfish.canContainSilverfish(var3)) {
                    this.field_179484_c = true;
                    return true;
                }
            }

            this.field_179484_c = false;
            return super.shouldExecute();
        }

        @Override
        public boolean continueExecuting() {
            return this.field_179484_c ? false : super.continueExecuting();
        }

        @Override
        public void startExecuting() {
            if (!this.field_179484_c) {
                super.startExecuting();
            } else {
                World var1 = this.silverfish.worldObj;
                BlockPos var2 = new BlockPos(this.silverfish.posX, this.silverfish.posY + 0.5, this.silverfish.posZ)
                    .offset(this.facing);
                IBlockState var3 = var1.getBlockState(var2);
                if (BlockSilverfish.canContainSilverfish(var3)) {
                    var1.setBlockState(
                        var2,
                        Blocks.monster_egg
                            .getDefaultState()
                            .withProperty(BlockSilverfish.VARIANT, BlockSilverfish.EnumType.forModelBlock(var3)),
                        3
                    );
                    this.silverfish.spawnExplosionParticle();
                    this.silverfish.setDead();
                }
            }
        }
    }

    static class AISummonSilverfish extends EntityAIBase {
        private EntitySilverfish silverfish;
        private int field_179463_b;

        public AISummonSilverfish(EntitySilverfish par0) {
            this.silverfish = par0;
        }

        public void func_179462_f() {
            if (this.field_179463_b == 0) {
                this.field_179463_b = 20;
            }
        }

        @Override
        public boolean shouldExecute() {
            return this.field_179463_b > 0;
        }

        @Override
        public void updateTask() {
            this.field_179463_b--;
            if (this.field_179463_b <= 0) {
                World var1 = this.silverfish.worldObj;
                Random var2 = this.silverfish.getRNG();
                BlockPos var3 = new BlockPos(this.silverfish);

                for (byte var4 = 0; var4 <= 5 && var4 >= -5; var4 = (byte)(var4 <= 0 ? 1 - var4 : 0 - var4)) {
                    for (byte var5 = 0; var5 <= 10 && var5 >= -10; var5 = (byte)(var5 <= 0 ? 1 - var5 : 0 - var5)) {
                        for (byte var6 = 0; var6 <= 10 && var6 >= -10; var6 = (byte)(var6 <= 0 ? 1 - var6 : 0 - var6)) {
                            BlockPos var7 = var3.add(var5, var4, var6);
                            IBlockState var8 = var1.getBlockState(var7);
                            if (var8.getBlock() == Blocks.monster_egg) {
                                if (var1.getGameRules().getBoolean("mobGriefing")) {
                                    var1.destroyBlock(var7, true);
                                } else {
                                    var1.setBlockState(var7, var8.getValue(BlockSilverfish.VARIANT).getModelBlock(), 3);
                                }

                                if (var2.nextBoolean()) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
