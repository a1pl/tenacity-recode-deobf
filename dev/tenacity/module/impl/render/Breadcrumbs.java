package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class Breadcrumbs extends Module {
    private final ModeSetting f1744 = new ModeSetting("Mode", "Rise", "Rise", "Line");
    private final NumberSetting f1745 = new NumberSetting("Particle Amount", 15.0, 500.0, 1.0, 1.0);
    private final BooleanSetting f1746 = new BooleanSetting("Walls", true);
    private final ModeSetting f1747 = new ModeSetting("Color Mode", "Sync", "Sync", "Custom");
    private final ColorSetting f1748 = new ColorSetting("Color", Color.WHITE);
    private final List<Vec3> f1749 = new ArrayList<>();

    public Breadcrumbs() {
        super("Breadcrumbs", Category.RENDER, "shows where you've walked");
        this.f1748.addParent(this.f1747, par0 -> par0.is("Custom"));
        this.f1746.addParent(this.f1744, par0 -> par0.getMode().equals("Rise"));
        this.addSettings(this.f1744, this.f1745, this.f1746, this.f1747, this.f1748);
    }

    @Override
    public void onMotionEvent(Location par0) {
        if (par0.isPre()) {
            if (mc.thePlayer.lastTickPosX != mc.thePlayer.posX
                || mc.thePlayer.lastTickPosY != mc.thePlayer.posY
                || mc.thePlayer.lastTickPosZ != mc.thePlayer.posZ) {
                this.f1749.add(new Vec3(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
            }

            while (this.f1749.size() > this.f1745.getValue()) {
                this.f1749.remove(0);
            }
        }
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        int var2 = 0;
        Pair var3 = this.f1747.is("Custom")
            ? Pair.of(this.f1748.getColor(), this.f1748.getAltColor())
            : HUDMod.getClientColors();
        switch (this.f1744.getMode()) {
            case "Rise":
                if (this.f1746.isEnabled()) {
                    GlStateManager.disableDepth();
                }

                GL11.glEnable(3042);
                GL11.glDisable(3553);
                GL11.glEnable(2848);
                GL11.glBlendFunc(770, 771);

                for (Vec3 var7 : this.f1749) {
                    var2++;
                    boolean var8 = true;
                    double var9 = var7.xCoord - mc.getRenderManager().renderPosX;
                    double var11 = var7.yCoord - mc.getRenderManager().renderPosY;
                    double var13 = var7.zCoord - mc.getRenderManager().renderPosZ;
                    double var15 = mc.thePlayer.getDistance(var7.xCoord, var7.yCoord - 1.0, var7.zCoord);
                    int var17 = (int)(var15 * 4.0 + 10.0);
                    if (var17 > 350) {
                        var17 = 350;
                    }

                    if (var2 % 10 != 0 && var15 > 25.0) {
                        var8 = false;
                    }

                    if (var2 % 3 == 0 && var15 > 15.0) {
                        var8 = false;
                    }

                    if (var8) {
                        GL11.glPushMatrix();
                        GL11.glTranslated(var9, var11, var13);
                        float var18 = 0.06F;
                        GL11.glScalef(-0.06F, -0.06F, -0.06F);
                        GL11.glRotated(-mc.getRenderManager().playerViewY, 0.0, 1.0, 0.0);
                        GL11.glRotated(mc.getRenderManager().playerViewX, 1.0, 0.0, 0.0);
                        Color var19 = ColorUtil.interpolateColorsBackAndForth(
                            7, 3 + var2 * 20, (Color)var3.getFirst(), (Color)var3.getSecond(), false
                        );
                        if (this.f1747.is("Custom") && this.f1748.isRainbow()) {
                            var19 = this.f1748.getRainbow().getColor(3 + var2 * 20);
                        }

                        RenderUtil.drawFilledCircleNoGL(0, -2, 0.7, ColorUtil.applyOpacity(var19.getRGB(), 0.6F), var17);
                        if (var15 < 4.0) {
                            RenderUtil.drawFilledCircleNoGL(0, -2, 1.4, ColorUtil.applyOpacity(var19.getRGB(), 0.25F), var17);
                        }

                        if (var15 < 20.0) {
                            RenderUtil.drawFilledCircleNoGL(0, -2, 2.3, ColorUtil.applyOpacity(var19.getRGB(), 0.15F), var17);
                        }

                        GL11.glScalef(0.8F, 0.8F, 0.8F);
                        GL11.glPopMatrix();
                    }
                }

                GL11.glDisable(2848);
                GL11.glEnable(3553);
                GL11.glDisable(3042);
                if (this.f1746.isEnabled()) {
                    GlStateManager.enableDepth();
                }

                GL11.glColor3d(255.0, 255.0, 255.0);
                break;
            case "Line":
                this.renderLine(this.f1749, var3);
        }
    }

    @Override
    public void onEnable() {
        this.f1749.clear();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        this.f1749.clear();
        super.onDisable();
    }

    public void renderLine(List<Vec3> par0) {
        this.renderLine(par0, Pair.of(Color.WHITE));
    }

    public void renderLine(List<Vec3> par0, Pair<Color, Color> par1) {
        GlStateManager.disableDepth();
        RenderUtil.setAlphaLimit(0.0F);
        RenderUtil.resetColor();
        GLUtil.setup2DRendering();
        GLUtil.startBlend();
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glShadeModel(7425);
        GL11.glLineWidth(3.0F);
        GL11.glBegin(3);
        boolean var3 = this.f1747.is("Custom") && this.f1748.isRainbow();
        int var4 = 0;
        int var5 = 200;
        byte var6 = 15;

        for (Vec3 var8 : par0) {
            if (var6 > var4) {
                var5 = var4 * (200 / var6);
            }

            RenderUtil.resetColor();
            if (!var3 && !HUDMod.isRainbowTheme()) {
                RenderUtil.color(
                    ColorUtil.interpolateColorsBackAndForth(
                            15, var4 * 5, (Color)par1.getFirst(), (Color)par1.getSecond(), false
                        )
                        .getRGB(),
                    var5 / 255.0F
                );
            } else if (var3) {
                RenderUtil.color(this.f1748.getRainbow().getColor(var4 * 2).getRGB(), var5 / 255.0F);
            } else {
                RenderUtil.color(HUDMod.color1.getRainbow().getColor(var4 * 2).getRGB(), var5 / 255.0F);
            }

            double var9 = var8.xCoord - mc.getRenderManager().renderPosX;
            double var11 = var8.yCoord - mc.getRenderManager().renderPosY;
            double var13 = var8.zCoord - mc.getRenderManager().renderPosZ;
            GL11.glVertex3d(var9, var11, var13);
            var4++;
        }

        GL11.glEnd();
        GL11.glDisable(2848);
        GLUtil.end2DRendering();
        GlStateManager.enableDepth();
    }
}
