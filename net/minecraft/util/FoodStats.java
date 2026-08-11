package net.minecraft.util;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumDifficulty;

public class FoodStats {
    private int foodLevel = 20;
    private float foodSaturationLevel = 5.0F;
    private float foodExhaustionLevel;
    private int foodTimer;
    private int prevFoodLevel = 20;

    public void addStats(int par0, float par1) {
        this.foodLevel = Math.min(par0 + this.foodLevel, 20);
        this.foodSaturationLevel = Math.min(this.foodSaturationLevel + par0 * par1 * 2.0F, this.foodLevel);
    }

    public void addStats(ItemFood par0, ItemStack par1) {
        this.addStats(par0.getHealAmount(par1), par0.getSaturationModifier(par1));
    }

    public void onUpdate(EntityPlayer par0) {
        EnumDifficulty var2 = par0.worldObj.getDifficulty();
        this.prevFoodLevel = this.foodLevel;
        if (this.foodExhaustionLevel > 4.0F) {
            this.foodExhaustionLevel -= 4.0F;
            if (this.foodSaturationLevel > 0.0F) {
                this.foodSaturationLevel = Math.max(this.foodSaturationLevel - 1.0F, 0.0F);
            } else if (var2 != EnumDifficulty.PEACEFUL) {
                this.foodLevel = Math.max(this.foodLevel - 1, 0);
            }
        }

        if (par0.worldObj.getGameRules().getBoolean("naturalRegeneration") && this.foodLevel >= 18 && par0.shouldHeal()
            )
         {
            this.foodTimer++;
            if (this.foodTimer >= 80) {
                par0.heal(1.0F);
                this.addExhaustion(3.0F);
                this.foodTimer = 0;
            }
        } else if (this.foodLevel <= 0) {
            this.foodTimer++;
            if (this.foodTimer >= 80) {
                if (par0.getHealth() > 10.0F
                    || var2 == EnumDifficulty.HARD
                    || par0.getHealth() > 1.0F && var2 == EnumDifficulty.NORMAL) {
                    par0.attackEntityFrom(DamageSource.starve, 1.0F);
                }

                this.foodTimer = 0;
            }
        } else {
            this.foodTimer = 0;
        }
    }

    public void readNBT(NBTTagCompound par0) {
        if (par0.hasKey("foodLevel", 99)) {
            this.foodLevel = par0.getInteger("foodLevel");
            this.foodTimer = par0.getInteger("foodTickTimer");
            this.foodSaturationLevel = par0.getFloat("foodSaturationLevel");
            this.foodExhaustionLevel = par0.getFloat("foodExhaustionLevel");
        }
    }

    public void writeNBT(NBTTagCompound par0) {
        par0.setInteger("foodLevel", this.foodLevel);
        par0.setInteger("foodTickTimer", this.foodTimer);
        par0.setFloat("foodSaturationLevel", this.foodSaturationLevel);
        par0.setFloat("foodExhaustionLevel", this.foodExhaustionLevel);
    }

    public int getFoodLevel() {
        return this.foodLevel;
    }

    public int getPrevFoodLevel() {
        return this.prevFoodLevel;
    }

    public boolean needFood() {
        return this.foodLevel < 20;
    }

    public void addExhaustion(float par0) {
        this.foodExhaustionLevel = Math.min(this.foodExhaustionLevel + par0, 40.0F);
    }

    public float getSaturationLevel() {
        return this.foodSaturationLevel;
    }

    public void setFoodLevel(int par0) {
        this.foodLevel = par0;
    }

    public void setFoodSaturationLevel(float par0) {
        this.foodSaturationLevel = par0;
    }
}
