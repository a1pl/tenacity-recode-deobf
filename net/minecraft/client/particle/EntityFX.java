package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFX extends Entity {
    protected int particleTextureIndexX;
    protected int particleTextureIndexY;
    protected float particleTextureJitterX;
    protected float particleTextureJitterY;
    protected int particleAge;
    protected int particleMaxAge;
    protected float particleScale;
    protected float particleGravity;
    protected float particleRed;
    protected float particleGreen;
    protected float particleBlue;
    protected float particleAlpha = 1.0F;
    protected TextureAtlasSprite particleIcon;
    public static double interpPosX;
    public static double interpPosY;
    public static double interpPosZ;

    protected EntityFX(World par0, double par1, double par2, double par3) {
        super(par0);
        this.setSize(0.2F, 0.2F);
        this.setPosition(par1, par3, par3);
        this.lastTickPosX = this.prevPosX = par1;
        this.lastTickPosY = this.prevPosY = par3;
        this.lastTickPosZ = this.prevPosZ = par3;
        this.particleRed = this.particleGreen = this.particleBlue = 1.0F;
        this.particleTextureJitterX = this.rand.nextFloat() * 3.0F;
        this.particleTextureJitterY = this.rand.nextFloat() * 3.0F;
        this.particleScale = (this.rand.nextFloat() * 0.5F + 0.5F) * 2.0F;
        this.particleMaxAge = (int)(4.0F / (this.rand.nextFloat() * 0.9F + 0.1F));
        this.particleAge = 0;
    }

    public EntityFX(World par0, double par1, double par2, double par3, double par4, double par5, double par6) {
        this(par0, par1, par3, par5);
        this.motionX = par4 + (Math.random() * 2.0 - 1.0) * 0.4F;
        this.motionY = par5 + (Math.random() * 2.0 - 1.0) * 0.4F;
        this.motionZ = par6 + (Math.random() * 2.0 - 1.0) * 0.4F;
        float var14 = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
        float var15 = MathHelper.sqrt_double(
            this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ
        );
        this.motionX = this.motionX / var15 * var14 * 0.4F;
        this.motionY = this.motionY / var15 * var14 * 0.4F + 0.1F;
        this.motionZ = this.motionZ / var15 * var14 * 0.4F;
    }

    public EntityFX multiplyVelocity(float par0) {
        this.motionX *= par0;
        this.motionY = (this.motionY - 0.1F) * par0 + 0.1F;
        this.motionZ *= par0;
        return this;
    }

    public EntityFX multipleParticleScaleBy(float par0) {
        this.setSize(0.2F * par0, 0.2F * par0);
        this.particleScale *= par0;
        return this;
    }

    public void setRBGColorF(float par0, float par1, float par2) {
        this.particleRed = par0;
        this.particleGreen = par1;
        this.particleBlue = par2;
    }

    public void setAlphaF(float par0) {
        if (this.particleAlpha == 1.0F && par0 < 1.0F) {
            Minecraft.getMinecraft().effectRenderer.moveToAlphaLayer(this);
        } else if (this.particleAlpha < 1.0F && par0 == 1.0F) {
            Minecraft.getMinecraft().effectRenderer.moveToNoAlphaLayer(this);
        }

        this.particleAlpha = par0;
    }

    public float getRedColorF() {
        return this.particleRed;
    }

    public float getGreenColorF() {
        return this.particleGreen;
    }

    public float getBlueColorF() {
        return this.particleBlue;
    }

    public float getAlpha() {
        return this.particleAlpha;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    @Override
    protected void entityInit() {
    }

    @Override
    public void onUpdate() {
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.particleAge++ >= this.particleMaxAge) {
            this.setDead();
        }

        this.motionY = this.motionY - 0.04 * this.particleGravity;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.98F;
        this.motionY *= 0.98F;
        this.motionZ *= 0.98F;
        if (this.onGround) {
            this.motionX *= 0.7F;
            this.motionZ *= 0.7F;
        }
    }

    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = this.particleTextureIndexX / 16.0F;
        float var10 = var9 + 0.0624375F;
        float var11 = this.particleTextureIndexY / 16.0F;
        float var12 = var11 + 0.0624375F;
        float var13 = 0.1F * this.particleScale;
        if (this.particleIcon != null) {
            var9 = this.particleIcon.getMinU();
            var10 = this.particleIcon.getMaxU();
            var11 = this.particleIcon.getMinV();
            var12 = this.particleIcon.getMaxV();
        }

        float var14 = (float)(this.prevPosX + (this.posX - this.prevPosX) * par2 - interpPosX);
        float var15 = (float)(this.prevPosY + (this.posY - this.prevPosY) * par2 - interpPosY);
        float var16 = (float)(this.prevPosZ + (this.posZ - this.prevPosZ) * par2 - interpPosZ);
        int var17 = this.getBrightnessForRender(par2);
        int var18 = var17 >> 16 & 65535;
        int var19 = var17 & 65535;
        par0.pos(var14 - par3 * var13 - par6 * var13, var15 - par4 * var13, var16 - par5 * var13 - par7 * var13)
            .tex(var10, var12)
            .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 - par3 * var13 + par6 * var13, var15 + par4 * var13, var16 - par5 * var13 + par7 * var13)
            .tex(var10, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * var13 + par6 * var13, var15 + par4 * var13, var16 + par5 * var13 + par7 * var13)
            .tex(var9, var11)
            .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
            .lightmap(var18, var19)
            .endVertex();
        par0.pos(var14 + par3 * var13 - par6 * var13, var15 - par4 * var13, var16 + par5 * var13 - par7 * var13)
            .tex(var9, var12)
            .color(this.particleRed, this.particleGreen, this.particleBlue, this.particleAlpha)
            .lightmap(var18, var19)
            .endVertex();
    }

    public int getFXLayer() {
        return 0;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound par0) {
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound par0) {
    }

    public void setParticleIcon(TextureAtlasSprite par0) {
        int var2 = this.getFXLayer();
        if (var2 == 1) {
            this.particleIcon = par0;
        } else {
            throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
        }
    }

    public void setParticleTextureIndex(int par0) {
        if (this.getFXLayer() != 0) {
            throw new RuntimeException("Invalid call to Particle.setMiscTex");
        }

        this.particleTextureIndexX = par0 % 16;
        this.particleTextureIndexY = par0 / 16;
    }

    public void nextTextureIndexX() {
        this.particleTextureIndexX++;
    }

    @Override
    public boolean canAttackWithItem() {
        return false;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName()
            + ", Pos ("
            + this.posX
            + ","
            + this.posY
            + ","
            + this.posZ
            + "), RGBA ("
            + this.particleRed
            + ","
            + this.particleGreen
            + ","
            + this.particleBlue
            + ","
            + this.particleAlpha
            + "), Age "
            + this.particleAge;
    }
}
