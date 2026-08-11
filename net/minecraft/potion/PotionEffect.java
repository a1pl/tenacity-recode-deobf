package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PotionEffect {
    private static final Logger LOGGER = LogManager.getLogger();
    private int potionID;
    private int duration;
    private int amplifier;
    private boolean isSplashPotion;
    private boolean isAmbient;
    private boolean isPotionDurationMax;
    private boolean showParticles;

    public PotionEffect(int par0, int par1) {
        this(par0, par1, 0);
    }

    public PotionEffect(int par0, int par1, int par2) {
        this(par0, par1, par2, false, true);
    }

    public PotionEffect(int par0, int par1, int par2, boolean par3, boolean par4) {
        this.potionID = par0;
        this.duration = par1;
        this.amplifier = par2;
        this.isAmbient = par3;
        this.showParticles = par4;
    }

    public PotionEffect(PotionEffect par0) {
        this.potionID = par0.potionID;
        this.duration = par0.duration;
        this.amplifier = par0.amplifier;
        this.isAmbient = par0.isAmbient;
        this.showParticles = par0.showParticles;
    }

    public void combine(PotionEffect par0) {
        if (this.potionID != par0.potionID) {
            LOGGER.warn("This method should only be called for matching effects!");
        }

        if (par0.amplifier > this.amplifier) {
            this.amplifier = par0.amplifier;
            this.duration = par0.duration;
        } else if (par0.amplifier == this.amplifier && this.duration < par0.duration) {
            this.duration = par0.duration;
        } else if (!par0.isAmbient && this.isAmbient) {
            this.isAmbient = par0.isAmbient;
        }

        this.showParticles = par0.showParticles;
    }

    public int getPotionID() {
        return this.potionID;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getAmplifier() {
        return this.amplifier;
    }

    public void setSplashPotion(boolean par0) {
        this.isSplashPotion = par0;
    }

    public boolean getIsAmbient() {
        return this.isAmbient;
    }

    public boolean getIsShowParticles() {
        return this.showParticles;
    }

    public boolean onUpdate(EntityLivingBase par0) {
        if (this.duration > 0) {
            if (this.potionID < Potion.potionTypes.length) {
                if (Potion.potionTypes[this.potionID].isReady(this.duration, this.amplifier)) {
                    this.performEffect(par0);
                }

                this.deincrementDuration();
            } else {
                this.duration = 0;
            }
        }

        return this.duration > 0;
    }

    private int deincrementDuration() {
        return --this.duration;
    }

    public void performEffect(EntityLivingBase par0) {
        if (this.duration > 0) {
            Potion.potionTypes[this.potionID].performEffect(par0, this.amplifier);
        }
    }

    public String getEffectName() {
        return Potion.potionTypes[this.potionID].getName();
    }

    @Override
    public int hashCode() {
        return this.potionID;
    }

    @Override
    public String toString() {
        String var1 = "";
        if (this.getAmplifier() > 0) {
            var1 = this.getEffectName() + " x " + (this.getAmplifier() + 1) + ", Duration: " + this.getDuration();
        } else {
            var1 = this.getEffectName() + ", Duration: " + this.getDuration();
        }

        if (this.isSplashPotion) {
            var1 = var1 + ", Splash: true";
        }

        if (!this.showParticles) {
            var1 = var1 + ", Particles: false";
        }

        return Potion.potionTypes[this.potionID].isUsable() ? "(" + var1 + ")" : var1;
    }

    @Override
    public boolean equals(Object par0) {
        if (!(par0 instanceof PotionEffect)) {
            return false;
        }

        PotionEffect var2 = (PotionEffect)par0;
        return this.potionID == var2.potionID
            && this.amplifier == var2.amplifier
            && this.duration == var2.duration
            && this.isSplashPotion == var2.isSplashPotion
            && this.isAmbient == var2.isAmbient;
    }

    public NBTTagCompound writeCustomPotionEffectToNBT(NBTTagCompound par0) {
        par0.setByte("Id", (byte)this.getPotionID());
        par0.setByte("Amplifier", (byte)this.getAmplifier());
        par0.setInteger("Duration", this.getDuration());
        par0.setBoolean("Ambient", this.getIsAmbient());
        par0.setBoolean("ShowParticles", this.getIsShowParticles());
        return par0;
    }

    public static PotionEffect readCustomPotionEffectFromNBT(NBTTagCompound par0) {
        byte var1 = par0.getByte("Id");
        if (var1 >= 0 && var1 < Potion.potionTypes.length && Potion.potionTypes[var1] != null) {
            byte var2 = par0.getByte("Amplifier");
            int var3 = par0.getInteger("Duration");
            boolean var4 = par0.getBoolean("Ambient");
            boolean var5 = true;
            if (par0.hasKey("ShowParticles", 1)) {
                var5 = par0.getBoolean("ShowParticles");
            }

            return new PotionEffect(var1, var3, var2, var4, var5);
        } else {
            return null;
        }
    }

    public void setPotionDurationMax(boolean par0) {
        this.isPotionDurationMax = par0;
    }

    public boolean getIsPotionDurationMax() {
        return this.isPotionDurationMax;
    }
}
