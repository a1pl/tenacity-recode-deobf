package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemDye;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFirework {
    public static class Factory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(
            int par0,
            World par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            double par7,
            int... par8
        ) {
            EntityFirework.SparkFX var16 = new EntityFirework.SparkFX(
                par1, par2, par4, par6, (double)par8, par6, par7, Minecraft.getMinecraft().effectRenderer
            );
            var16.setAlphaF(0.99F);
            return var16;
        }
    }

    public static class OverlayFX extends EntityFX {
        protected OverlayFX(World par0, double par1, double par2, double par3) {
            super(par0, par1, par3, par3);
            this.particleMaxAge = 4;
        }

        @Override
        public void renderParticle(
            WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
        ) {
            float var9 = 0.25F;
            float var10 = 0.5F;
            float var11 = 0.125F;
            float var12 = 0.375F;
            float var13 = 7.1F * MathHelper.sin((this.particleAge + par2 - 1.0F) * 0.25F * (float) Math.PI);
            this.particleAlpha = 0.6F - (this.particleAge + par2 - 1.0F) * 0.25F * 0.5F;
            float var14 = (float)(this.prevPosX + (this.posX - this.prevPosX) * par2 - interpPosX);
            float var15 = (float)(this.prevPosY + (this.posY - this.prevPosY) * par2 - interpPosY);
            float var16 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * par2 - interpPosZ);
            int var17 = this.getBrightnessForRender(par2);
            int var18 = var17 >> 16 & 65535;
            int var19 = var17 & 65535;
            par0.pos(var14 - par3 * var13 - par6 * var13, var15 - par4 * var13, var16 - par5 * var13 - par7 * var13)
                .tex(0.5, 0.375)
                .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
                .lightmap(var18, var19)
                .endVertex();
            par0.pos(var14 - par3 * var13 + par6 * var13, var15 + par4 * var13, var16 - par5 * var13 + par7 * var13)
                .tex(0.5, 0.125)
                .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
                .lightmap(var18, var19)
                .endVertex();
            par0.pos(var14 + par3 * var13 + par6 * var13, var15 + par4 * var13, var16 + par5 * var13 + par7 * var13)
                .tex(0.25, 0.125)
                .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
                .lightmap(var18, var19)
                .endVertex();
            par0.pos(var14 + par3 * var13 - par6 * var13, var15 - par4 * var13, var16 + par5 * var13 - par7 * var13)
                .tex(0.25, 0.375)
                .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
                .lightmap(var18, var19)
                .endVertex();
        }
    }

    public static class SparkFX extends EntityFX {
        private int baseTextureIndex = 160;
        private boolean trail;
        private boolean twinkle;
        private final EffectRenderer field_92047_az;
        private float fadeColourRed;
        private float fadeColourGreen;
        private float fadeColourBlue;
        private boolean hasFadeColour;

        public SparkFX(
            World par0,
            double par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            EffectRenderer par7
        ) {
            super(par0, par1, par3, par5);
            this.motionX = (double)par7;
            this.motionY = par5;
            this.motionZ = par6;
            this.field_92047_az = par7;
            this.particleScale *= 0.75F;
            this.particleMaxAge = 48 + this.rand.nextInt(12);
            this.noClip = false;
        }

        public void setTrail(boolean par0) {
            this.trail = par0;
        }

        public void setTwinkle(boolean par0) {
            this.twinkle = par0;
        }

        public void setColour(int par0) {
            float var2 = ((par0 & 0xFF0000) >> 16) / 255.0F;
            float var3 = ((par0 & 0xFF00) >> 8) / 255.0F;
            float var4 = ((par0 & 0xFF) >> 0) / 255.0F;
            float var5 = 1.0F;
            this.setRBGColorF(var2 * var5, var3 * var5, var4 * var5);
        }

        public void setFadeColour(int par0) {
            this.fadeColourRed = ((par0 & 0xFF0000) >> 16) / 255.0F;
            this.fadeColourGreen = ((par0 & 0xFF00) >> 8) / 255.0F;
            this.fadeColourBlue = ((par0 & 0xFF) >> 0) / 255.0F;
            this.hasFadeColour = true;
        }

        @Override
        public AxisAlignedBB getCollisionBoundingBox() {
            return null;
        }

        @Override
        public boolean canBePushed() {
            return false;
        }

        @Override
        public void renderParticle(
            WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
        ) {
            if (!this.twinkle
                || this.particleAge < this.particleMaxAge / 3
                || (this.particleAge + this.particleMaxAge) / 3 % 2 == 0) {
                super.renderParticle(par0, par1, par2, par3, par4, par5, par6, par7);
            }
        }

        @Override
        public void onUpdate() {
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            if (this.particleAge++ >= this.particleMaxAge) {
                this.setDead();
            }

            if (this.particleAge > this.particleMaxAge / 2) {
                this.setAlphaF(1.0F - ((float)this.particleAge - this.particleMaxAge / 2) / this.particleMaxAge);
                if (this.hasFadeColour) {
                    this.particleRed = this.particleRed + (this.fadeColourRed - this.particleRed) * 0.2F;
                    this.particleGreen = this.particleGreen + (this.fadeColourGreen - this.particleGreen) * 0.2F;
                    this.particleBlue = this.particleBlue + (this.fadeColourBlue - this.particleBlue) * 0.2F;
                }
            }

            this.setParticleTextureIndex(this.baseTextureIndex + (7 - this.particleAge * 8 / this.particleMaxAge));
            this.motionY -= 0.004;
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.91F;
            this.motionY *= 0.91F;
            this.motionZ *= 0.91F;
            if (this.onGround) {
                this.motionX *= 0.7F;
                this.motionZ *= 0.7F;
            }

            if (this.trail
                && this.particleAge < this.particleMaxAge / 2
                && (this.particleAge + this.particleMaxAge) % 2 == 0) {
                EntityFirework.SparkFX var1 = new EntityFirework.SparkFX(
                    this.worldObj, this.posX, this.posY, this.posZ, 0.0, 0.0, 0.0, this.field_92047_az
                );
                var1.setAlphaF(0.99F);
                var1.setRBGColorF(this.particleRed, this.particleGreen, this.particleBlue);
                var1.particleAge = var1.particleMaxAge / 2;
                if (this.hasFadeColour) {
                    var1.hasFadeColour = true;
                    var1.fadeColourRed = this.fadeColourRed;
                    var1.fadeColourGreen = this.fadeColourGreen;
                    var1.fadeColourBlue = this.fadeColourBlue;
                }

                var1.twinkle = this.twinkle;
                this.field_92047_az.addEffect(var1);
            }
        }

        @Override
        public int getBrightnessForRender(float par0) {
            return 15728880;
        }

        @Override
        public float getBrightness(float par0) {
            return 1.0F;
        }
    }

    public static class StarterFX extends EntityFX {
        private int fireworkAge;
        private final EffectRenderer theEffectRenderer;
        private NBTTagList fireworkExplosions;
        boolean twinkle;

        public StarterFX(
            World par0,
            double par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            EffectRenderer par7,
            NBTTagCompound par8
        ) {
            super(par0, par1, par3, par5, 0.0, 0.0, 0.0);
            this.motionX = (double)par7;
            this.motionY = par5;
            this.motionZ = par6;
            this.theEffectRenderer = par7;
            this.particleMaxAge = 8;
            if (par8 != null) {
                this.fireworkExplosions = par8.getTagList("Explosions", 10);
                if (this.fireworkExplosions.tagCount() == 0) {
                    this.fireworkExplosions = null;
                } else {
                    this.particleMaxAge = this.fireworkExplosions.tagCount() * 2 - 1;

                    for (int var16 = 0; var16 < this.fireworkExplosions.tagCount(); var16++) {
                        NBTTagCompound var17 = this.fireworkExplosions.getCompoundTagAt(var16);
                        if (var17.getBoolean("Flicker")) {
                            this.twinkle = true;
                            this.particleMaxAge += 15;
                            break;
                        }
                    }
                }
            }
        }

        @Override
        public void renderParticle(
            WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
        ) {
        }

        @Override
        public void onUpdate() {
            if (this.fireworkAge == 0 && this.fireworkExplosions != null) {
                boolean var1 = this.func_92037_i();
                boolean var2 = false;
                if (this.fireworkExplosions.tagCount() >= 3) {
                    var2 = true;
                } else {
                    for (int var3 = 0; var3 < this.fireworkExplosions.tagCount(); var3++) {
                        NBTTagCompound var4 = this.fireworkExplosions.getCompoundTagAt(var3);
                        if (var4.getByte("Type") == 1) {
                            var2 = true;
                            break;
                        }
                    }
                }

                String var17 = "fireworks." + (var2 ? "largeBlast" : "blast") + (var1 ? "_far" : "");
                this.worldObj
                    .playSound(
                        this.posX, this.posY, this.posZ, var17, 20.0F, 0.95F + this.rand.nextFloat() * 0.1F, true
                    );
            }

            if (this.fireworkAge % 2 == 0
                && this.fireworkExplosions != null
                && this.fireworkAge / 2 < this.fireworkExplosions.tagCount()) {
                int var13 = this.fireworkAge / 2;
                NBTTagCompound var15 = this.fireworkExplosions.getCompoundTagAt(var13);
                byte var18 = var15.getByte("Type");
                boolean var19 = var15.getBoolean("Trail");
                boolean var5 = var15.getBoolean("Flicker");
                int[] var6 = var15.getIntArray("Colors");
                int[] var7 = var15.getIntArray("FadeColors");
                if (var6.length == 0) {
                    var6 = new int[]{ItemDye.dyeColors[0]};
                }

                if (var18 == 1) {
                    this.createBall(0.5, 4, var6, var7, var19, var5);
                } else if (var18 == 2) {
                    this.createShaped(
                        0.5,
                        new double[][]{
                            {0.0, 1.0},
                            {0.3455, 0.309},
                            {0.9511, 0.309},
                            {0.3795918367346939, -0.12653061224489795},
                            {0.6122448979591837, -0.8040816326530612},
                            {0.0, -0.35918367346938773}
                        },
                        var6,
                        var7,
                        var19,
                        var5,
                        false
                    );
                } else if (var18 == 3) {
                    this.createShaped(
                        0.5,
                        new double[][]{
                            {0.0, 0.2},
                            {0.2, 0.2},
                            {0.2, 0.6},
                            {0.6, 0.6},
                            {0.6, 0.2},
                            {0.2, 0.2},
                            {0.2, 0.0},
                            {0.4, 0.0},
                            {0.4, -0.6},
                            {0.2, -0.6},
                            {0.2, -0.4},
                            {0.0, -0.4}
                        },
                        var6,
                        var7,
                        var19,
                        var5,
                        true
                    );
                } else if (var18 == 4) {
                    this.createBurst(var6, var7, var19, var5);
                } else {
                    this.createBall(0.25, 2, var6, var7, var19, var5);
                }

                int var8 = var6[0];
                float var9 = ((var8 & 0xFF0000) >> 16) / 255.0F;
                float var10 = ((var8 & 0xFF00) >> 8) / 255.0F;
                float var11 = ((var8 & 0xFF) >> 0) / 255.0F;
                EntityFirework.OverlayFX var12 = new EntityFirework.OverlayFX(
                    this.worldObj, this.posX, this.posY, this.posZ
                );
                var12.setRBGColorF(var9, var10, var11);
                this.theEffectRenderer.addEffect(var12);
            }

            this.fireworkAge++;
            if (this.fireworkAge > this.particleMaxAge) {
                if (this.twinkle) {
                    boolean var14 = this.func_92037_i();
                    String var16 = "fireworks." + (var14 ? "twinkle_far" : "twinkle");
                    this.worldObj
                        .playSound(
                            this.posX, this.posY, this.posZ, var16, 20.0F, 0.9F + this.rand.nextFloat() * 0.15F, true
                        );
                }

                this.setDead();
            }
        }

        private boolean func_92037_i() {
            Minecraft var1 = Minecraft.getMinecraft();
            return var1 == null
                || var1.getRenderViewEntity() == null
                || var1.getRenderViewEntity().getDistanceSq(this.posX, this.posY, this.posZ) >= 256.0;
        }

        private void createParticle(
            double par0,
            double par1,
            double par2,
            double par3,
            double par4,
            double par5,
            int[] par6,
            int[] par7,
            boolean par8,
            boolean par9
        ) {
            EntityFirework.SparkFX var17 = new EntityFirework.SparkFX(
                this.worldObj, par0, par2, par4, (double)par6, (double)par8, par5, this.theEffectRenderer
            );
            var17.setAlphaF(0.99F);
            var17.setTrail(par8);
            var17.setTwinkle(par9);
            int var18 = this.rand.nextInt(par6.length);
            var17.setColour(par6[var18]);
            if (par7 != null && par7.length > 0) {
                var17.setFadeColour(par7[this.rand.nextInt(par7.length)]);
            }

            this.theEffectRenderer.addEffect(var17);
        }

        private void createBall(double par0, int par1, int[] par2, int[] par3, boolean par4, boolean par5) {
            double var8 = this.posX;
            double var10 = this.posY;
            double var12 = this.posZ;

            for (int var14 = -par2; var14 <= par2; var14++) {
                for (int var15 = -par2; var15 <= par2; var15++) {
                    for (int var16 = -par2; var16 <= par2; var16++) {
                        double var17 = var15 + (this.rand.nextDouble() - this.rand.nextDouble()) * 0.5;
                        double var19 = var14 + (this.rand.nextDouble() - this.rand.nextDouble()) * 0.5;
                        double var21 = var16 + (this.rand.nextDouble() - this.rand.nextDouble()) * 0.5;
                        double var23 = MathHelper.sqrt_double(var17 * var17 + var19 * var19 + var21 * var21) / par0
                            + this.rand.nextGaussian() * 0.05;
                        this.createParticle(
                            var8,
                            var10,
                            var12,
                            var17 / var23,
                            var19 / var23,
                            var21 / var23,
                            par3,
                            (int[])par4,
                            par5,
                            par5
                        );
                        if (var14 != -par2 && var14 != par2 && var15 != -par2 && var15 != par2) {
                            var16 += par2 * 2 - 1;
                        }
                    }
                }
            }
        }

        private void createShaped(
            double par0, double[][] par1, int[] par2, int[] par3, boolean par4, boolean par5, boolean par6
        ) {
            double var9 = (double)((Object[])par2[0])[0];
            double var11 = (double)((Object[])par2[0])[1];
            this.createParticle(
                this.posX, this.posY, this.posZ, var9 * par0, var11 * par0, 0.0, par3, (int[])par4, par5, par6
            );
            float var13 = this.rand.nextFloat() * (float) Math.PI;
            double var14 = par6 ? 0.034 : 0.34;

            for (int var16 = 0; var16 < 3; var16++) {
                double var17 = var13 + var16 * (float) Math.PI * var14;
                double var19 = var9;
                double var21 = var11;

                for (int var23 = 1; var23 < par2.length; var23++) {
                    double var24 = (double)((Object[])par2[var23])[0];
                    double var26 = (double)((Object[])par2[var23])[1];

                    for (double var28 = 0.25; var28 <= 1.0; var28 += 0.25) {
                        double var30 = (var19 + (var24 - var19) * var28) * par0;
                        double var32 = (var21 + (var26 - var21) * var28) * par0;
                        double var34 = var30 * Math.sin(var17);
                        var30 *= Math.cos(var17);

                        for (double var36 = -1.0; var36 <= 1.0; var36 += 2.0) {
                            this.createParticle(
                                this.posX,
                                this.posY,
                                this.posZ,
                                var30 * var36,
                                var32,
                                var34 * var36,
                                par3,
                                (int[])par4,
                                par5,
                                par6
                            );
                        }
                    }

                    var19 = var24;
                    var21 = var26;
                }
            }
        }

        private void createBurst(int[] par0, int[] par1, boolean par2, boolean par3) {
            double var5 = this.rand.nextGaussian() * 0.05;
            double var7 = this.rand.nextGaussian() * 0.05;

            for (int var9 = 0; var9 < 70; var9++) {
                double var10 = this.motionX * 0.5 + this.rand.nextGaussian() * 0.15 + var5;
                double var12 = this.motionZ * 0.5 + this.rand.nextGaussian() * 0.15 + var7;
                double var14 = this.motionY * 0.5 + this.rand.nextDouble() * 0.5;
                this.createParticle(this.posX, this.posY, this.posZ, var10, var14, var12, par0, par1, par2, par3);
            }
        }

        @Override
        public int getFXLayer() {
            return 0;
        }
    }
}
