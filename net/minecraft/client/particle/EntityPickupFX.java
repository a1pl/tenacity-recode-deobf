package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.world.World;
import net.optifine.shaders.Program;
import net.optifine.shaders.Shaders;

public class EntityPickupFX extends EntityFX {
    private Entity field_174840_a;
    private Entity field_174843_ax;
    private int age;
    private int maxAge;
    private float field_174841_aA;
    private RenderManager field_174842_aB = Minecraft.getMinecraft().getRenderManager();

    public EntityPickupFX(World par0, Entity par1, Entity par2, float par3) {
        super(par0, par1.posX, par1.posY, par1.posZ, par1.motionX, par1.motionY, par1.motionZ);
        this.field_174840_a = par1;
        this.field_174843_ax = par2;
        this.maxAge = 3;
        this.field_174841_aA = par3;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        Program var9 = null;
        if (Config.isShaders()) {
            var9 = Shaders.activeProgram;
            Shaders.nextEntity(this.field_174840_a);
        }

        float var10 = (this.age + par2) / this.maxAge;
        var10 *= var10;
        double var11 = this.field_174840_dev.tenacity.posX;
        double var13 = this.field_174840_dev.tenacity.posY;
        double var15 = this.field_174840_dev.tenacity.posZ;
        double var17 = this.field_174843_ax.lastTickPosX
            + (this.field_174843_ax.posX - this.field_174843_ax.lastTickPosX) * par2;
        double var19 = this.field_174843_ax.lastTickPosY
            + (this.field_174843_ax.posY - this.field_174843_ax.lastTickPosY) * par2
            + this.field_174841_aA;
        double var21 = this.field_174843_ax.lastTickPosZ
            + (this.field_174843_ax.posZ - this.field_174843_ax.lastTickPosZ) * par2;
        double var23 = var11 + (var17 - var11) * var10;
        double var25 = var13 + (var19 - var13) * var10;
        double var27 = var15 + (var21 - var15) * var10;
        int var29 = this.getBrightnessForRender(par2);
        int var30 = var29 % 65536;
        int var31 = var29 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var30 / 1.0F, var31 / 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        var23 -= interpPosX;
        var25 -= interpPosY;
        var27 -= interpPosZ;
        this.field_174842_aB
            .renderEntityWithPosYaw(
                this.field_174840_a, (float)var23, (float)var25, (float)var27, this.field_174840_dev.tenacity.rotationYaw, par2
            );
        if (Config.isShaders()) {
            Shaders.setEntityId((Entity)null);
            Shaders.useProgram(var9);
        }
    }

    @Override
    public void onUpdate() {
        this.age++;
        if (this.age == this.maxAge) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
    }
}
