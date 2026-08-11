package net.minecraft.world;

import net.minecraft.util.MathHelper;

public class DifficultyInstance {
    private final EnumDifficulty worldDifficulty;
    private final float additionalDifficulty;

    public DifficultyInstance(EnumDifficulty par0, long par1, long par2, float par3) {
        this.worldDifficulty = par0;
        this.additionalDifficulty = this.calculateAdditionalDifficulty(par0, par1, (long)par3, par3);
    }

    public float getAdditionalDifficulty() {
        return this.additionalDifficulty;
    }

    public float getClampedAdditionalDifficulty() {
        return this.additionalDifficulty < 2.0F
            ? 0.0F
            : (this.additionalDifficulty > 4.0F ? 1.0F : (this.additionalDifficulty - 2.0F) / 2.0F);
    }

    private float calculateAdditionalDifficulty(EnumDifficulty par0, long par1, long par2, float par3) {
        if (par0 == EnumDifficulty.PEACEFUL) {
            return 0.0F;
        }

        boolean var7 = par0 == EnumDifficulty.HARD;
        float var8 = 0.75F;
        float var9 = MathHelper.clamp_float(((float)par1 + -72000.0F) / 1440000.0F, 0.0F, 1.0F) * 0.25F;
        var8 += var9;
        float var10 = 0.0F;
        var10 += MathHelper.clamp_float((float)par3 / 3600000.0F, 0.0F, 1.0F) * (var7 ? 1.0F : 0.75F);
        var10 += MathHelper.clamp_float(par3 * 0.25F, 0.0F, var9);
        if (par0 == EnumDifficulty.EASY) {
            var10 *= 0.5F;
        }

        var8 += var10;
        return par0.getDifficultyId() * var8;
    }
}
