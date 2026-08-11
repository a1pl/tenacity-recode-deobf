package net.optifine;

import java.util.Properties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;

public class CustomLoadingScreen {
    private ResourceLocation locationTexture;
    private int scaleMode = 0;
    private int scale = 2;
    private boolean center;
    private static final int SCALE_DEFAULT = 2;
    private static final int SCALE_MODE_FIXED = 0;
    private static final int SCALE_MODE_FULL = 1;
    private static final int SCALE_MODE_STRETCH = 2;

    public CustomLoadingScreen(ResourceLocation par0, int par1, int par2, boolean par3) {
        this.locationTexture = par0;
        this.scaleMode = par1;
        this.scale = par2;
        this.center = par3;
    }

    public static CustomLoadingScreen parseScreen(String par0, int par1, Properties par2) {
        ResourceLocation var3 = new ResourceLocation(par0);
        int var4 = parseScaleMode(getProperty("scaleMode", par1, par2));
        int var5 = var4 == 0 ? 2 : 1;
        int var6 = parseScale(getProperty("scale", par1, par2), var5);
        boolean var7 = Config.parseBoolean(getProperty("center", par1, par2), false);
        return new CustomLoadingScreen(var3, var4, var6, var7);
    }

    private static String getProperty(String par0, int par1, Properties par2) {
        if (par2 == null) {
            return null;
        }

        String var3 = par2.getProperty("dim" + par1 + "." + par0);
        return var3 != null ? var3 : par2.getProperty(par0);
    }

    private static int parseScaleMode(String par0) {
        if (par0 == null) {
            return 0;
        }

        par0 = par0.toLowerCase().trim();
        if (par0.equals("fixed")) {
            return 0;
        }

        if (par0.equals("full")) {
            return 1;
        }

        if (par0.equals("stretch")) {
            return 2;
        }

        CustomLoadingScreens.warn("Invalid scale mode: " + par0);
        return 0;
    }

    private static int parseScale(String par0, int par1) {
        if (par0 == null) {
            return par1;
        } else {
            par0 = par0.trim();
            int var2 = Config.parseInt(par0, -1);
            if (var2 < 1) {
                CustomLoadingScreens.warn("Invalid scale: " + par0);
                return par1;
            } else {
                return var2;
            }
        }
    }

    public void drawBackground(int par0, int par1) {
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        Tessellator var3 = Tessellator.getInstance();
        WorldRenderer var4 = var3.getWorldRenderer();
        Config.getTextureManager().bindTexture(this.locationTexture);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        double var5 = 16 * this.scale;
        double var7 = par0 / var5;
        double var9 = par1 / var5;
        double var11 = 0.0;
        double var13 = 0.0;
        if (this.center) {
            var11 = (var5 - par0) / (var5 * 2.0);
            var13 = (var5 - par1) / (var5 * 2.0);
        }

        switch (this.scaleMode) {
            case 1:
                var5 = Math.max(par0, par1);
                var7 = this.scale * par0 / var5;
                var9 = this.scale * par1 / var5;
                if (this.center) {
                    var11 = this.scale * (var5 - par0) / (var5 * 2.0);
                    var13 = this.scale * (var5 - par1) / (var5 * 2.0);
                }
                break;
            case 2:
                var7 = this.scale;
                var9 = this.scale;
                var11 = 0.0;
                var13 = 0.0;
        }

        var4.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var4.pos(0.0, par1, 0.0).tex(var11, var13 + var9).color(255, 255, 255, 255).endVertex();
        var4.pos(par0, par1, 0.0).tex(var11 + var7, var13 + var9).color(255, 255, 255, 255).endVertex();
        var4.pos(par0, 0.0, 0.0).tex(var11 + var7, var13).color(255, 255, 255, 255).endVertex();
        var4.pos(0.0, 0.0, 0.0).tex(var11, var13).color(255, 255, 255, 255).endVertex();
        var3.draw();
    }
}
