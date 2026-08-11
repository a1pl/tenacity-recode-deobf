package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityCaveSpider extends EntitySpider {
    public EntityCaveSpider(World par0) {
        super(par0);
        this.setSize(0.7F, 0.5F);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(12.0);
    }

    @Override
    public boolean attackEntityAsMob(Entity par0) {
        if (super.attackEntityAsMob(par0)) {
            if (par0 instanceof EntityLivingBase) {
                byte var2 = 0;
                if (this.worldObj.getDifficulty() == EnumDifficulty.NORMAL) {
                    var2 = 7;
                } else if (this.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                    var2 = 15;
                }

                if (var2 > 0) {
                    ((EntityLivingBase)par0).addPotionEffect(new PotionEffect(Potion.poison.id, var2 * 20, 0));
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public IEntityLivingData onInitialSpawn(DifficultyInstance par0, IEntityLivingData par1) {
        return par1;
    }

    @Override
    public float getEyeHeight() {
        return 0.45F;
    }
}
