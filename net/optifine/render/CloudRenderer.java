package net.optifine.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public class CloudRenderer {
    private Minecraft mc;
    private boolean updated = false;
    private boolean renderFancy = false;
    int cloudTickCounter;
    private Vec3 cloudColor;
    float partialTicks;
    private boolean updateRenderFancy = false;
    private int updateCloudTickCounter = 0;
    private Vec3 updateCloudColor = new Vec3(-1.0, -1.0, -1.0);
    private double updatePlayerX = 0.0;
    private double updatePlayerY = 0.0;
    private double updatePlayerZ = 0.0;
    private int glListClouds = -1;

    public CloudRenderer(Minecraft par0) {
        this.mc = par0;
        this.glListClouds = GLAllocation.generateDisplayLists(1);
    }

    public void prepareToRender(boolean par0, int par1, float par2, Vec3 par3) {
        this.renderFancy = par0;
        this.cloudTickCounter = par1;
        this.partialTicks = par2;
        this.cloudColor = par3;
    }

    public boolean shouldUpdateGlList() {
        if (!this.updated) {
            return true;
        }

        if (this.renderFancy != this.updateRenderFancy) {
            return true;
        }

        if (this.cloudTickCounter >= this.updateCloudTickCounter + 20) {
            return true;
        }

        if (Math.abs(this.cloudColor.xCoord - this.updateCloudColor.xCoord) > 0.003) {
            return true;
        }

        if (Math.abs(this.cloudColor.yCoord - this.updateCloudColor.yCoord) > 0.003) {
            return true;
        }

        if (Math.abs(this.cloudColor.zCoord - this.updateCloudColor.zCoord) > 0.003) {
            return true;
        }

        Entity var1 = this.mc.getRenderViewEntity();
        boolean var2 = this.updatePlayerY + var1.getEyeHeight() < 128.0 + this.mc.gameSettings.ofCloudsHeight * 128.0F;
        boolean var3 = var1.prevPosY + var1.getEyeHeight() < 128.0 + this.mc.gameSettings.ofCloudsHeight * 128.0F;
        return var3 != var2;
    }

    public void startUpdateGlList() {
        GL11.glNewList(this.glListClouds, 4864);
    }

    public void endUpdateGlList() {
        GL11.glEndList();
        this.updateRenderFancy = this.renderFancy;
        this.updateCloudTickCounter = this.cloudTickCounter;
        this.updateCloudColor = this.cloudColor;
        this.updatePlayerX = this.mc.getRenderViewEntity().prevPosX;
        this.updatePlayerY = this.mc.getRenderViewEntity().prevPosY;
        this.updatePlayerZ = this.mc.getRenderViewEntity().prevPosZ;
        this.updated = true;
        GlStateManager.resetColor();
    }

    public void renderGlList() {
        Entity var1 = this.mc.getRenderViewEntity();
        double var2 = var1.prevPosX + (var1.posX - var1.prevPosX) * this.partialTicks;
        double var4 = var1.prevPosY + (var1.posY - var1.prevPosY) * this.partialTicks;
        double var6 = var1.prevPosZ + (var1.posZ - var1.prevPosZ) * this.partialTicks;
        double var8 = this.cloudTickCounter - this.updateCloudTickCounter + this.partialTicks;
        float var10 = (float)(var2 - this.updatePlayerX + var8 * 0.03);
        float var11 = (float)(var4 - this.updatePlayerY);
        float var12 = (float)(var6 - this.updatePlayerZ);
        GlStateManager.pushMatrix();
        if (this.renderFancy) {
            GlStateManager.translate(-var10 / 12.0F, -var11, -var12 / 12.0F);
        } else {
            GlStateManager.translate(-var10, -var11, -var12);
        }

        GlStateManager.callList(this.glListClouds);
        GlStateManager.popMatrix();
        GlStateManager.resetColor();
    }

    public void reset() {
        this.updated = false;
    }
}
