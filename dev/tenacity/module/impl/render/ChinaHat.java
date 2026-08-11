package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.ESPUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.impl.movement.Scaffold;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ChinaHat extends Module {
    private final BooleanSetting f787 = new BooleanSetting("Show in first person", false);
    private final BooleanSetting f788 = new BooleanSetting("All players", false);
    private final ModeSetting f789 = new ModeSetting("Color Mode", "Sync", "Sync", "Custom");
    private final ColorSetting f790 = new ColorSetting("Color", Color.WHITE);

    public ChinaHat() {
        super("ChinaHat", Category.RENDER, "epic hat");
        this.f790.addParent(this.f789, par0 -> par0.is("Custom"));
        this.addSettings(this.f787, this.f788, this.f789, this.f790);
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        if (mc.thePlayer != null && mc.theWorld != null) {
            float var2 = par0.getTicks();
            double var3 = mc.getRenderManager().renderPosX;
            double var5 = mc.getRenderManager().renderPosY;
            double var7 = mc.getRenderManager().renderPosZ;
            GL11.glShadeModel(7425);
            GlStateManager.enableBlend();
            GlStateManager.enableAlpha();
            GlStateManager.disableCull();
            GlStateManager.disableDepth();
            GlStateManager.disableLighting();
            GlStateManager.disableTexture2D();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            OpenGlHelper.glBlendFunc(770, 771, 1, 0);

            for (EntityPlayer var10 : mc.theWorld.playerEntities) {
                boolean var11 = var10 == mc.thePlayer;
                if ((this.f788.isEnabled() || var11)
                    && (!var11 || this.f787.isEnabled() || mc.gameSettings.thirdPersonView != 0)
                    && !var10.isDead
                    && !var10.isInvisible()
                    && (var11 || ESPUtil.isInView(var10) && mc.thePlayer.canEntityBeSeen(var10))) {
                    GL11.glPushMatrix();
                    double var12 = var10.lastTickPosX + (var10.posX - var10.lastTickPosX) * var2 - var3;
                    double var14 = var10.lastTickPosY + (var10.posY - var10.lastTickPosY) * var2 - var5;
                    double var16 = var10.lastTickPosZ + (var10.posZ - var10.lastTickPosZ) * var2 - var7;
                    AxisAlignedBB var18 = var10.getEntityBoundingBox();
                    boolean var19 = CustomModel.enabled && mc.gameSettings.thirdPersonView != 0;
                    double var20 = (var19 ? -CustomModel.getYOffset() : 0.0) + var18.maxY - var18.minY + 0.02;
                    double var22 = var18.maxX - var18.minX;
                    float var24 = (float)MathUtils.interpolate(var10.prevRotationYawHead, var10.rotationYawHead, var2);
                    if (Client.INSTANCE.isEnabled(KillAura.class) || Client.INSTANCE.isEnabled(Scaffold.class)) {
                        var24 = (float)MathUtils.interpolate(
                            MathHelper.wrapAngleTo180_float(var10.prevRotationYawHead),
                            MathHelper.wrapAngleTo180_float(var10.rotationYawHead),
                            var2
                        );
                    }

                    float var25 = (float)MathUtils.interpolate(var10.prevRotationPitchHead, var10.rotationPitchHead, var2);
                    GL11.glTranslated(0.0, var14 + var20, 0.0);
                    GL11.glEnable(2848);
                    GL11.glHint(3154, 4354);
                    if (var11) {
                        GL11.glRotated(var24, 0.0, -1.0, 0.0);
                    }

                    GL11.glRotated(var25 / 3.0, 1.0, 0.0, 0.0);
                    GL11.glTranslated(0.0, 0.0, var25 / 270.0);
                    GL11.glLineWidth(2.0F);
                    GL11.glBegin(2);

                    for (int var26 = 0; var26 <= 180; var26++) {
                        int var27 = this.m591(var26 * 4, 0.5F).getRGB();
                        RenderUtil.color(var27);
                        GL11.glVertex3d(
                            var12 - Math.sin(var26 * MathHelper.PI2 / 90.0F) * var22,
                            -(var10.isSneaking() ? 0.2 : 0.0) - 0.002,
                            var16 + Math.cos(var26 * MathHelper.PI2 / 90.0F) * var22
                        );
                    }

                    GL11.glEnd();
                    GL11.glBegin(6);
                    int var29 = this.m591(4, 0.7F).getRGB();
                    RenderUtil.color(var29);
                    GL11.glVertex3d(var12, 0.3 - (var10.isSneaking() ? 0.23 : 0.0), var16);

                    for (int var30 = 0; var30 <= 180; var30++) {
                        int var28 = this.m591(var30 * 4, 0.2F).getRGB();
                        RenderUtil.color(var28);
                        GL11.glVertex3d(
                            var12 - Math.sin(var30 * MathHelper.PI2 / 90.0F) * var22,
                            -(var10.isSneaking() ? 0.23F : 0.0F),
                            var16 + Math.cos(var30 * MathHelper.PI2 / 90.0F) * var22
                        );
                    }

                    GL11.glVertex3d(var12, 0.3 - (var10.isSneaking() ? 0.23 : 0.0), var16);
                    GL11.glEnd();
                    GL11.glPopMatrix();
                }
            }

            RenderUtil.resetColor();
            GlStateManager.enableCull();
            GlStateManager.enableDepth();
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
            GL11.glDisable(2848);
            GL11.glShadeModel(7424);
        }
    }

    private Color m591(int par0, float par1) {
        Color var3;
        if (this.f789.is("Custom")) {
            var3 = this.f790.isRainbow() ? this.f790.getRainbow().getColor(par0) : this.f790.getColor();
        } else {
            Pair var4 = HUDMod.getClientColors();
            if (HUDMod.isRainbowTheme()) {
                var3 = HUDMod.color1.getRainbow().getColor(par0);
            } else {
                var3 = ColorUtil.interpolateColorsBackAndForth(
                    7, par0, (Color)var4.getFirst(), (Color)var4.getSecond(), false
                );
            }
        }

        return ColorUtil.applyOpacity(var3, par1);
    }
}
