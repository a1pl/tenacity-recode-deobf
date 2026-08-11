package dev.tenacity.module.impl.render;


import dev.tenacity.utils.Utils;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.module.Category;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class JumpCircle extends Module {
    private static final NumberSetting f1915 = new NumberSetting("Radius", 2.5, 10.0, 1.0, 0.25);
    private boolean f1916 = false;
    private final List<JumpCircle.Circle> f1917 = new ArrayList<>();
    private final List<JumpCircle.Circle> f1918 = new ArrayList<>();

    public JumpCircle() {
        super("JumpCircle", Category.RENDER, "Draws a circle when you land on the ground.");
        this.addSettings(f1915);
    }

    @Override
    public void onMotionEvent(Location par0) {
        if (par0.isPre()) {
            if (!par0.isOnGround()) {
                this.f1916 = true;
            } else if (par0.isOnGround() && this.f1916) {
                this.f1917.add(new JumpCircle.Circle(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
                this.f1916 = false;
            }
        }
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        for (JumpCircle.Circle var3 : this.f1917) {
            var3.drawCircle();
            if (var3.f2999 != null && var3.f2999.finished(Direction.BACKWARDS)) {
                this.f1918.add(var3);
            }
        }

        for (JumpCircle.Circle var5 : this.f1918) {
            this.f1917.remove(var5);
        }
    }

    private static class Circle {
        private final float f2995;
        private final float f2996;
        private final float f2997;
        private final Animation f2998;
        private final Animation f2999;

        public Circle(double par0, double par1, double par2) {
            this.f2995 = (float)par0;
            this.f2996 = (float)par2;
            this.f2997 = (float)par2;
            this.f2999 = new EaseOutExpo(600, 1.0);
            this.f2998 = new EaseOutExpo(1000, JumpCircle.f1915.getValue());
        }

        public void drawCircle() {
            Pair var1 = HUDMod.getClientColors();
            if (this.f2998.getOutput() > JumpCircle.f1915.getValue() * 0.7F) {
                this.f2999.setDirection(Direction.BACKWARDS);
            }

            GL11.glPushMatrix();
            RenderUtil.setAlphaLimit(0.0F);
            float var2 = this.f2998.getOutput().floatValue();
            float var3 = this.f2999.getOutput().floatValue();
            GLUtil.setup2DRendering();
            GL11.glDisable(2929);
            GL11.glDepthMask(false);
            GL11.glShadeModel(7425);
            double var4 = MathHelper.PI2;
            double var6 = this.f2995 - Utils.mc.getRenderManager().renderPosX;
            double var8 = this.f2996 - Utils.mc.getRenderManager().renderPosY;
            double var10 = this.f2997 - Utils.mc.getRenderManager().renderPosZ;
            GL11.glBegin(5);
            int var12 = ((Color)var1.getSecond()).getRGB();
            int var13 = ((Color)var1.getFirst()).getRGB();
            float var14 = (float)Math.max(0.0, var2 - 0.3F * (var2 / this.f2998.getEndPoint()));

            for (int var15 = 0; var15 <= 90; var15++) {
                float var16 = (float)Math.sin(var15 * 4 * (MathHelper.PI / 180.0F));
                int var17 = ColorUtil.interpolateColor(var12, var13, Math.abs(var16));
                RenderUtil.color(var17, var3 * 0.6F);
                GL11.glVertex3d(
                    var6 + var2 * Math.cos(var15 * var4 / 45.0), var8, var10 + var2 * Math.sin(var15 * var4 / 45.0)
                );
                RenderUtil.color(var17, var3 * 0.15F);
                GL11.glVertex3d(
                    var6 + var14 * Math.cos(var15 * var4 / 45.0), var8, var10 + var14 * Math.sin(var15 * var4 / 45.0)
                );
            }

            GL11.glEnd();
            GL11.glShadeModel(7424);
            GL11.glDepthMask(true);
            GL11.glEnable(2929);
            GLUtil.end2DRendering();
            GL11.glPopMatrix();
            RenderUtil.resetColor();
            RenderUtil.color(-1);
        }
    }
}
