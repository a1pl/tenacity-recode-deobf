package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntityMobSpawner;

public class TileEntityMobSpawnerRenderer extends TileEntitySpecialRenderer<TileEntityMobSpawner> {
    public void renderTileEntityAt(
        TileEntityMobSpawner par0, double par1, double par2, double par3, float par4, int par5
    ) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1 + 0.5F, (float)par3, (float)par5 + 0.5F);
        renderMob(par0.getSpawnerBaseLogic(), par1, par3, (double)par5, par4);
        GlStateManager.popMatrix();
    }

    public static void renderMob(MobSpawnerBaseLogic par0, double par1, double par2, double par3, float par4) {
        Entity var8 = par0.func_180612_a(par0.getSpawnerWorld());
        if (var8 != null) {
            float var9 = 0.4375F;
            GlStateManager.translate(0.0F, 0.4F, 0.0F);
            GlStateManager.rotate(
                (float)(par0.getPrevMobRotation() + (par0.getMobRotation() - par0.getPrevMobRotation()) * par4) * 10.0F,
                0.0F,
                1.0F,
                0.0F
            );
            GlStateManager.rotate(-30.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.translate(0.0F, -0.4F, 0.0F);
            GlStateManager.scale(var9, var9, var9);
            var8.setLocationAndAngles(par1, par3, par3, 0.0F, 0.0F);
            Minecraft.getMinecraft().getRenderManager().renderEntityWithPosYaw(var8, 0.0, 0.0, 0.0, 0.0F, par4);
        }
    }
}
