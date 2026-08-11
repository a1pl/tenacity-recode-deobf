package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C335 implements C389 {
    private static ScaledResolution f2120;
    private static int f2121 = -1;
    private static int f2122 = -1;
    private static int f2123 = -1;
    public static double ticks = 0.0;
    public static long lastFrame = 0L;

    public static ScaledResolution getScaledResolution() {
        int var0 = mc.gameSettings.guiScale;
        if (f2120 == null || mc.displayWidth != f2121 || mc.displayHeight != f2122 || var0 != f2123) {
            f2120 = new ScaledResolution(mc);
            f2121 = mc.displayWidth;
            f2122 = mc.displayHeight;
            f2123 = var0;
        }

        return f2120;
    }

    public static Framebuffer createFrameBuffer(Framebuffer par0) {
        return createFrameBuffer(par0, false);
    }

    public static Framebuffer createFrameBuffer(Framebuffer par0, boolean par1) {
        if (needsNewFramebuffer(par0)) {
            if (par0 != null) {
                par0.deleteFramebuffer();
            }

            return new Framebuffer(mc.displayWidth, mc.displayHeight, par1);
        } else {
            return par0;
        }
    }

    public static boolean needsNewFramebuffer(Framebuffer par0) {
        return par0 == null || par0.framebufferWidth != mc.displayWidth || par0.framebufferHeight != mc.displayHeight;
    }

    public static void drawTracerLine(Entity par0, float par1, Color par2, float par3) {
        float var4 = mc.timer.renderPartialTicks;
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        mc.entityRenderer.orientCamera(var4);
        double[] var5 = C169.getInterpolatedPos(par0);
        GL11.glDisable(2929);
        C261.setup2DRendering();
        double var6 = var5[1] + par0.height / 2.0F;
        GL11.glEnable(2848);
        GL11.glLineWidth(par1);
        GL11.glBegin(3);
        color(par2.getRGB(), par3);
        GL11.glVertex3d(var5[0], var6, var5[2]);
        GL11.glVertex3d(0.0, mc.thePlayer.getEyeHeight(), 0.0);
        GL11.glEnd();
        GL11.glDisable(2848);
        GL11.glEnable(2929);
        C261.end2DRendering();
        GL11.glPopMatrix();
    }

    public static void drawMicrosoftLogo(float par0, float par1, float par2, float par3, float par4) {
        float var5 = par2 / 2.0F - par3;
        int var6 = (int)(255.0F * par4);
        Gui.drawRect2(par0, par1, var5, var5, new Color(244, 83, 38, var6).getRGB());
        Gui.drawRect2(par0 + var5 + par3, par1, var5, var5, new Color(130, 188, 6, var6).getRGB());
        Gui.drawRect2(par0, par1 + par3 + var5, var5, var5, new Color(5, 166, 241, var6).getRGB());
        Gui.drawRect2(par0 + var5 + par3, par1 + par3 + var5, var5, var5, new Color(254, 186, 7, var6).getRGB());
    }

    public static void drawMicrosoftLogo(float par0, float par1, float par2, float par3) {
        drawMicrosoftLogo(par0, par1, par2, par3, 1.0F);
    }

    public static void drawImage(ResourceLocation par0, float par1, float par2, float par3, float par4) {
        C261.startBlend();
        mc.getTextureManager().bindTexture(par0);
        Gui.drawModalRectWithCustomSizedTexture(par1, par2, 0.0F, 0.0F, par3, par4, par3, par4);
        C261.endBlend();
    }

    public static void fixBlendIssues() {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.0F);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
    }

    public static void drawUnfilledCircle(double par0, double par1, float par2, float par3, int par4) {
        C261.setup2DRendering();
        color(par41);
        GL11.glLineWidth(par3);
        GL11.glEnable(2848);
        GL11.glBegin(2);

        for (int var7 = 0; var7 <= 360; var7++) {
            GL11.glVertex2d(
                par0 + Math.sin(var7 * 3.141526 / 180.0) * par4, par2 + Math.cos(var7 * 3.141526 / 180.0) * par4
            );
        }

        GL11.glEnd();
        GL11.glDisable(2848);
        C261.end2DRendering();
    }

    public static void drawCircle(Entity par0, float par1, double par2, int par3, float par4) {
        ticks = ticks + 0.004 * (System.currentTimeMillis() - lastFrame);
        lastFrame = System.currentTimeMillis();
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glShadeModel(7425);
        GlStateManager.disableCull();
        double var6 = C42.interpolate(par0.lastTickPosX, par0.posX, mc.timer.renderPartialTicks)
            - mc.getRenderManager().renderPosX;
        double var8 = C42.interpolate(par0.lastTickPosY, par0.posY, mc.timer.renderPartialTicks)
            - mc.getRenderManager().renderPosY
            + Math.sin(ticks)
            + 1.0;
        double var10 = C42.interpolate(par0.lastTickPosZ, par0.posZ, mc.timer.renderPartialTicks)
            - mc.getRenderManager().renderPosZ;
        GL11.glBegin(5);

        for (float var12 = 0.0F; var12 < Math.PI * 2; var12 = (float)(var12 + 0.09817477042468103)) {
            double var13 = var6 + par2 * Math.cos(var12);
            double var15 = var10 + par2 * Math.sin(var12);
            color((int)par4, 0.0F);
            GL11.glVertex3d(var13, var8 - Math.sin(ticks + 1.0) / 2.7F, var15);
            color((int)par4, 0.52F * par41);
            GL11.glVertex3d(var13, var8, var15);
        }

        GL11.glEnd();
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glLineWidth(1.5F);
        GL11.glBegin(3);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        color((int)par4, 0.5F * par41);

        for (int var17 = 0; var17 <= 180; var17++) {
            GL11.glVertex3d(
                var6 - Math.sin(var17 * MathHelper.PI2 / 90.0F) * par2,
                var8,
                var10 + Math.cos(var17 * MathHelper.PI2 / 90.0F) * par2
            );
        }

        GL11.glEnd();
        GL11.glShadeModel(7424);
        GL11.glDepthMask(true);
        GL11.glEnable(2929);
        GlStateManager.enableCull();
        GL11.glDisable(2848);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static void drawFilledCircleNoGL(int par0, int par1, double par2, int par3, int par4) {
        resetColor();
        setAlphaLimit(0.0F);
        C261.setup2DRendering();
        color(par4);
        GL11.glBegin(6);

        for (int var6 = 0; var6 <= 360 / par41; var6++) {
            double var7 = Math.sin(var6 * par41 * Math.PI / 180.0) * par2;
            double var9 = Math.cos(var6 * par41 * Math.PI / 180.0) * par2;
            GL11.glVertex2d(par0 + var7, par1 + var9);
        }

        GL11.glEnd();
        C261.end2DRendering();
    }

    public static void renderBoundingBox(EntityLivingBase par0, Color par1, float par2) {
        AxisAlignedBB var3 = C169.getInterpolatedBoundingBox(par0);
        GlStateManager.pushMatrix();
        C261.setup2DRendering();
        C261.enableCaps(3042, 2832, 2881, 2848);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glLineWidth(3.0F);
        float var4 = 0.3F * par2;
        GL11.glColor4f(par1.getRed(), par1.getGreen(), par1.getBlue(), var4);
        color(par1.getRGB(), var4);
        RenderGlobal.renderCustomBoundingBox(var3, true, true);
        GL11.glDepthMask(true);
        GL11.glEnable(2929);
        C261.disableCaps();
        C261.end2DRendering();
        GlStateManager.popMatrix();
    }

    public static void circleNoSmoothRGB(double par0, double par1, double par2, int par3) {
        par21 /= 2.0;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glDisable(2884);
        color(par3);
        GL11.glBegin(6);

        for (double var7 = 0.0; var7 <= 360.0; var7++) {
            double var9 = var7 * (Math.PI * 2) / 360.0;
            GL11.glVertex2d(par0 + par21 * Math.cos(var9) + par21, par2 + par21 * Math.sin(var9) + par21);
        }

        GL11.glEnd();
        GL11.glEnable(2884);
        GL11.glEnable(3553);
    }

    public static void drawBorderedRect(float par0, float par1, float par2, float par3, float par4, int par5, int par6) {
        Gui.drawRect2(par0, par1, par2, par3, par5);
        GL11.glEnable(2848);
        color(par6);
        C261.setup2DRendering();
        GL11.glLineWidth(par4);
        float var7 = (float)(par4 * 0.19);
        GL11.glBegin(1);
        GL11.glVertex2d(par0, par1 - var7);
        GL11.glVertex2d(par0, par1 + par3 + var7);
        GL11.glVertex2d(par0 + par2, par1 + par3 + var7);
        GL11.glVertex2d(par0 + par2, par1 - var7);
        GL11.glVertex2d(par0, par1);
        GL11.glVertex2d(par0 + par2, par1);
        GL11.glVertex2d(par0, par1 + par3);
        GL11.glVertex2d(par0 + par2, par1 + par3);
        GL11.glEnd();
        C261.end2DRendering();
        GL11.glDisable(2848);
    }

    public static void renderRoundedRect(float par0, float par1, float par2, float par3, float par4, int par5) {
        drawGoodCircle(par0 + par4, par1 + par4, par4, par5);
        drawGoodCircle(par0 + par2 - par4, par1 + par4, par4, par5);
        drawGoodCircle(par0 + par4, par1 + par3 - par4, par4, par5);
        drawGoodCircle(par0 + par2 - par4, par1 + par3 - par4, par4, par5);
        Gui.drawRect2(par0 + par4, par1, par2 - par4 * 2.0F, par3, par5);
        Gui.drawRect2(par0, par1 + par4, par2, par3 - par4 * 2.0F, par5);
    }

    public static void scaleStart(float par0, float par1, float par2) {
        GL11.glPushMatrix();
        GL11.glTranslatef(par0, par1, 0.0F);
        GL11.glScalef(par2, par2, 1.0F);
        GL11.glTranslatef(-par0, -par1, 0.0F);
    }

    public static void scaleEnd() {
        GL11.glPopMatrix();
    }

    public static void drawGoodCircle(double par0, double par1, float par2, int par3) {
        color(par3);
        C261.setup2DRendering();
        GL11.glEnable(2832);
        GL11.glHint(3153, 4354);
        GL11.glPointSize(par21 * (2 * mc.gameSettings.guiScale));
        GL11.glBegin(0);
        GL11.glVertex2d(par0, (double)par2);
        GL11.glEnd();
        C261.end2DRendering();
    }

    public static void fakeCircleGlow(float par0, float par1, float par2, Color par3, float par4) {
        setAlphaLimit(0.0F);
        GL11.glShadeModel(7425);
        C261.setup2DRendering();
        color(par3.getRGB(), par4);
        GL11.glBegin(6);
        GL11.glVertex2d(par0, par1);
        color(par3.getRGB(), 0.0F);

        for (int var5 = 0; var5 <= 100; var5++) {
            double var6 = var5 * 0.06283 + 3.1415;
            double var8 = Math.sin(var6) * par2;
            double var10 = Math.cos(var6) * par2;
            GL11.glVertex2d(par0 + var8, par1 + var10);
        }

        GL11.glEnd();
        C261.end2DRendering();
        GL11.glShadeModel(7424);
        setAlphaLimit(1.0F);
    }

    public static double animate(double par0, double par1, double par2) {
        boolean var6 = par0 > par2;
        if (par21 < 0.0) {
            par21 = 0.0;
        } else if (par21 > 1.0) {
            par21 = 1.0;
        }

        double var7 = Math.max(par0, par2) - Math.min(par0, par2);
        double var9 = var7 * par21;
        return par2 + (var6 ? var9 : -var9);
    }

    public static void rotateStart(float par0, float par1, float par2, float par3, float par4) {
        GL11.glPushMatrix();
        par0 += par2 / 2.0F;
        par1 += par3 / 3.0F;
        GL11.glTranslatef(par0, par1, 0.0F);
        GL11.glRotatef(par4, 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-par0, -par1, 0.0F);
    }

    public static void rotateStartReal(float par0, float par1, float par2, float par3, float par4) {
        GL11.glPushMatrix();
        GL11.glTranslatef(par0, par1, 0.0F);
        GL11.glRotatef(par4, 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-par0, -par1, 0.0F);
    }

    public static void rotateEnd() {
        GL11.glPopMatrix();
    }

    public static void drawClickGuiArrow(float par0, float par1, float par2, C148 par3, int par4) {
        GL11.glTranslatef(par0, par1, 0.0F);
        color(par4);
        C261.setup2DRendering();
        GL11.glBegin(5);
        double var5 = C42.interpolate(0.0, par2 / 2.0, par3.getOutput().floatValue());
        if (par3.getOutput().floatValue() >= 0.48) {
            GL11.glVertex2d(par2 / 2.0F, C42.interpolate(par2 / 2.0, 0.0, par3.getOutput().floatValue()));
        }

        GL11.glVertex2d(0.0, var5);
        if (par3.getOutput().floatValue() < 0.48) {
            GL11.glVertex2d(par2 / 2.0F, C42.interpolate(par2 / 2.0, 0.0, par3.getOutput().floatValue()));
        }

        GL11.glVertex2d(par2, var5);
        GL11.glEnd();
        C261.end2DRendering();
        GL11.glTranslatef(-par0, -par1, 0.0F);
    }

    public static void drawCircleNotSmooth(double par0, double par1, double par2, int par3) {
        par21 /= 2.0;
        C261.setup2DRendering();
        GL11.glDisable(2884);
        color(par3);
        GL11.glBegin(6);

        for (double var7 = 0.0; var7 <= 360.0; var7++) {
            double var9 = var7 * 0.01745;
            GL11.glVertex2d(par0 + par21 * Math.cos(var9) + par21, par2 + par21 * Math.sin(var9) + par21);
        }

        GL11.glEnd();
        GL11.glEnable(2884);
        C261.end2DRendering();
    }

    public static void scissor(double par0, double par1, double par2, double par3, Runnable par4) {
        GL11.glEnable(3089);
        scissor(par0, par2, (double)par4, par3);
        par41.run();
        GL11.glDisable(3089);
    }

    public static void scissor(double par0, double par1, double par2, double par3) {
        ScaledResolution var8 = getScaledResolution();
        double var9 = var8.getScaleFactor();
        double var11 = par3 * var9;
        double var13 = (var8.getScaledHeight() - par2) * var9;
        double var15 = par0 * var9;
        double var17 = par21 * var9;
        GL11.glScissor((int)var15, (int)(var13 - var11), (int)var17, (int)var11);
    }

    public static void scissorStart(double par0, double par1, double par2, double par3) {
        GL11.glEnable(3089);
        ScaledResolution var8 = getScaledResolution();
        double var9 = var8.getScaleFactor();
        double var11 = par3 * var9;
        double var13 = (var8.getScaledHeight() - par2) * var9;
        double var15 = par0 * var9;
        double var17 = par21 * var9;
        GL11.glScissor((int)var15, (int)(var13 - var11), (int)var17, (int)var11);
    }

    public static void scissorEnd() {
        GL11.glDisable(3089);
    }

    public static void setAlphaLimit(float par0) {
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, (float)(par0 * 0.01));
    }

    public static void color(int par0, float par1) {
        float var2 = (par0 >> 16 & 0xFF) / 255.0F;
        float var3 = (par0 >> 8 & 0xFF) / 255.0F;
        float var4 = (par0 & 0xFF) / 255.0F;
        GlStateManager.color(var2, var3, var4, par1);
    }

    public static void color(int par0) {
        color(par0, (par0 >> 24 & 0xFF) / 255.0F);
    }

    public static void bindTexture(int par0) {
        GL11.glBindTexture(3553, par0);
    }

    public static void resetColor() {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static boolean isHovered(float par0, float par1, float par2, float par3, float par4, float par5) {
        return par0 >= par2 && par1 >= par3 && par0 < par2 + par4 && par1 < par3 + par5;
    }

    public static void drawGradientRect(double par0, double par1, double par2, double par3, int par4, int par5) {
        C261.setup2DRendering();
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        color(par41);
        GL11.glVertex2d(par0, par2);
        GL11.glVertex2d(par0, par3);
        color(par5);
        GL11.glVertex2d((double)par4, par3);
        GL11.glVertex2d((double)par4, par2);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glDisable(2848);
        C261.end2DRendering();
        resetColor();
    }

    public static void drawGradientRectBordered(
        double par0, double par1, double par2, double par3, double par4, int par5, int par6, int par7, int par8
    ) {
        drawGradientRect(par0 + par8, par2 + par8, par4 - par8, (double)(par6 - par8), par5, par61);
        drawGradientRect(par0 + par8, par2, par4 - par8, par2 + par8, par7, par81);
        drawGradientRect(par0, par2, par0 + par8, (double)par6, par7, par81);
        drawGradientRect(par4 - par8, par2, par4, (double)par6, par7, par81);
        drawGradientRect(par0 + par8, (double)(par6 - par8), par4 - par8, (double)par6, par7, par81);
    }

    public static void drawEntityBox(EntityLivingBase par0, int par1, int par2, int par3) {
        renderBoundingBox(par0, new Color(par1, par2, par3), 1.0F);
    }

    public static void enableRenderState() {
        GL11.glPushMatrix();
        GL11.glEnable(2848);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(false);
    }

    public static void disableRenderState() {
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glPopMatrix();
        resetColor();
    }
}
