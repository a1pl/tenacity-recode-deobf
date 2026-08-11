package dev.tenacity.utils.render;

import dev.tenacity.utils.render.ShaderUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public final class MotionBlurRenderer {
    private final Minecraft f1176 = Minecraft.getMinecraft();
    private final FloatBuffer f1177 = BufferUtils.createFloatBuffer(16);
    private final FloatBuffer f1178 = BufferUtils.createFloatBuffer(16);
    private final FloatBuffer f1179 = BufferUtils.createFloatBuffer(16);
    private final FloatBuffer f1180 = BufferUtils.createFloatBuffer(16);
    private final FloatBuffer f1181 = BufferUtils.createFloatBuffer(16);
    private final FloatBuffer f1182 = BufferUtils.createFloatBuffer(16);
    private MotionBlurFramebuffer f1183;
    private ShaderUtil f1184;
    private boolean f1185;
    private boolean f1186;
    private boolean f1187;
    private boolean f1188;
    private int f1189;
    private float f1190;
    private float f1191;
    private float f1192;
    private float f1193;
    private float f1194;
    private float f1195;

    public void startFrame() {
        if (this.f1189 != this.f1176.gameSettings.thirdPersonView) {
            this.f1189 = this.f1176.gameSettings.thirdPersonView;
            this.f1188 = false;
            this.f1187 = false;
        } else if (this.m1029()) {
            if (this.f1188) {
                m1033(this.f1177, this.f1181);
                m1033(this.f1179, this.f1182);
                this.f1193 = this.f1190;
                this.f1194 = this.f1191;
                this.f1195 = this.f1192;
            }

            if (this.m1030()) {
                this.f1183.bind();
                this.f1183.clear();
                this.f1187 = true;
            }
        }
    }

    public void captureCamera(float par0) {
        if (this.f1187) {
            Entity var2 = this.f1176.getRenderViewEntity();
            if (var2 != null) {
                this.f1190 = (float)(var2.lastTickPosX + (var2.posX - var2.lastTickPosX) * par0);
                this.f1191 = (float)(var2.lastTickPosY + (var2.posY - var2.lastTickPosY) * par0);
                this.f1192 = (float)(var2.lastTickPosZ + (var2.posZ - var2.lastTickPosZ) * par0);
                ((Buffer)this.f1177).position(0);
                GL11.glGetFloat(2983, this.f1177);
                invertMat4(this.f1177, this.f1178);
                ((Buffer)this.f1179).position(0);
                GL11.glGetFloat(2982, this.f1179);
                invertMat4(this.f1179, this.f1180);
                if (!this.f1188) {
                    m1033(this.f1177, this.f1181);
                    m1033(this.f1179, this.f1182);
                    this.f1193 = this.f1190;
                    this.f1194 = this.f1191;
                    this.f1195 = this.f1192;
                    this.f1188 = true;
                }
            }
        }
    }

    public void endFrame(float par0) {
        boolean var2 = this.f1187;
        this.f1187 = false;
        if (var2 && this.f1183 != null) {
            this.f1176.getFramebuffer().bindFramebuffer(false);
            if (this.m1029() && this.f1188 && this.m1031()) {
                this.f1184.init();
                GlStateManager.setActiveTexture(33985);
                GlStateManager.bindTexture(this.f1183.depthTexture);
                GlStateManager.setActiveTexture(33984);
                this.f1184.setUniformi("texture", 0);
                this.f1184.setUniformi("depthtex", 1);
                this.f1184.setUniformf("strength", par0 / 2.0F);
                this.f1184.setUniformMatrix4("modelViewInverse", this.f1180);
                this.f1184.setUniformMatrix4("projectionInverse", this.f1178);
                this.f1184.setUniformMatrix4("previousProjection", this.f1181);
                this.f1184.setUniformMatrix4("previousModelView", this.f1182);
                this.f1184.setUniformf("cameraPosition", this.f1190, this.f1191, this.f1192);
                this.f1184.setUniformf("previousCameraPosition", this.f1193, this.f1194, this.f1195);
                this.f1183.render();
                this.f1184.unload();
                GlStateManager.setActiveTexture(33985);
                GlStateManager.bindTexture(0);
                GlStateManager.setActiveTexture(33984);
            } else {
                this.f1183.render();
            }
        }
    }

    public void onFramebufferBound(Framebuffer par0) {
        if (this.f1187 && par0 == this.f1176.getFramebuffer() && this.f1183 != null) {
            this.f1183.bind();
        }
    }

    public void onResize() {
        this.m1032();
        this.f1188 = false;
        this.f1186 = false;
    }

    public void cleanup() {
        this.f1187 = false;
        this.f1188 = false;
        this.m1032();
        if (this.f1184 != null) {
            this.f1184.delete();
        }

        this.f1184 = null;
        this.f1185 = false;
        this.f1186 = false;
    }

    private boolean m1029() {
        return OpenGlHelper.shadersSupported
            && this.f1176.gameSettings.fboEnable
            && this.f1176.getRenderViewEntity() != null
            && !Config.isShaders();
    }

    private boolean m1030() {
        if (this.f1186) {
            return false;
        }

        if (this.f1183 != null
            && (this.f1183.width != this.f1176.displayWidth || this.f1183.height != this.f1176.displayHeight)) {
            this.m1032();
        }

        if (this.f1183 == null) {
            try {
                this.f1183 = new MotionBlurFramebuffer(this.f1176.displayWidth, this.f1176.displayHeight);
            } catch (RuntimeException var2) {
                this.f1186 = true;
                this.f1176.getFramebuffer().bindFramebuffer(true);
                Client.LOGGER.error("[MotionBlur] Failed to create Monkey Blur framebuffer", var2);
                return false;
            }
        }

        return true;
    }

    private boolean m1031() {
        if (this.f1184 != null) {
            return true;
        }

        if (this.f1185) {
            return false;
        }

        try {
            this.f1184 = new ShaderUtil(
                "Tenacity/Shaders/motionblur/monkeyblur.frag", "Tenacity/Shaders/motionblur/monkeyblur.vert"
            );
            return true;
        } catch (RuntimeException var2) {
            this.f1185 = true;
            Client.LOGGER.error("[MotionBlur] Failed to load Monkey Blur shader", var2);
            return false;
        }
    }

    private void m1032() {
        if (this.f1183 != null) {
            this.f1183.delete();
        }

        this.f1183 = null;
    }

    private static void m1033(FloatBuffer par0, FloatBuffer par1) {
        ((Buffer)par0).position(0);
        ((Buffer)par1).position(0);
        ((Buffer)par1.put(par0)).position(0);
        ((Buffer)par0).position(0);
    }

    public static void invertMat4(FloatBuffer par0, FloatBuffer par1) {
        float[] var2 = new float[16];
        float[] var3 = new float[16];
        ((Buffer)par0).position(0);
        ((Buffer)par0.get(var2)).position(0);
        var3[0] = var2[5] * var2[10] * var2[15]
            - var2[5] * var2[11] * var2[14]
            - var2[9] * var2[6] * var2[15]
            + var2[9] * var2[7] * var2[14]
            + var2[13] * var2[6] * var2[11]
            - var2[13] * var2[7] * var2[10];
        var3[4] = -var2[4] * var2[10] * var2[15]
            + var2[4] * var2[11] * var2[14]
            + var2[8] * var2[6] * var2[15]
            - var2[8] * var2[7] * var2[14]
            - var2[12] * var2[6] * var2[11]
            + var2[12] * var2[7] * var2[10];
        var3[8] = var2[4] * var2[9] * var2[15]
            - var2[4] * var2[11] * var2[13]
            - var2[8] * var2[5] * var2[15]
            + var2[8] * var2[7] * var2[13]
            + var2[12] * var2[5] * var2[11]
            - var2[12] * var2[7] * var2[9];
        var3[12] = -var2[4] * var2[9] * var2[14]
            + var2[4] * var2[10] * var2[13]
            + var2[8] * var2[5] * var2[14]
            - var2[8] * var2[6] * var2[13]
            - var2[12] * var2[5] * var2[10]
            + var2[12] * var2[6] * var2[9];
        var3[1] = -var2[1] * var2[10] * var2[15]
            + var2[1] * var2[11] * var2[14]
            + var2[9] * var2[2] * var2[15]
            - var2[9] * var2[3] * var2[14]
            - var2[13] * var2[2] * var2[11]
            + var2[13] * var2[3] * var2[10];
        var3[5] = var2[0] * var2[10] * var2[15]
            - var2[0] * var2[11] * var2[14]
            - var2[8] * var2[2] * var2[15]
            + var2[8] * var2[3] * var2[14]
            + var2[12] * var2[2] * var2[11]
            - var2[12] * var2[3] * var2[10];
        var3[9] = -var2[0] * var2[9] * var2[15]
            + var2[0] * var2[11] * var2[13]
            + var2[8] * var2[1] * var2[15]
            - var2[8] * var2[3] * var2[13]
            - var2[12] * var2[1] * var2[11]
            + var2[12] * var2[3] * var2[9];
        var3[13] = var2[0] * var2[9] * var2[14]
            - var2[0] * var2[10] * var2[13]
            - var2[8] * var2[1] * var2[14]
            + var2[8] * var2[2] * var2[13]
            + var2[12] * var2[1] * var2[10]
            - var2[12] * var2[2] * var2[9];
        var3[2] = var2[1] * var2[6] * var2[15]
            - var2[1] * var2[7] * var2[14]
            - var2[5] * var2[2] * var2[15]
            + var2[5] * var2[3] * var2[14]
            + var2[13] * var2[2] * var2[7]
            - var2[13] * var2[3] * var2[6];
        var3[6] = -var2[0] * var2[6] * var2[15]
            + var2[0] * var2[7] * var2[14]
            + var2[4] * var2[2] * var2[15]
            - var2[4] * var2[3] * var2[14]
            - var2[12] * var2[2] * var2[7]
            + var2[12] * var2[3] * var2[6];
        var3[10] = var2[0] * var2[5] * var2[15]
            - var2[0] * var2[7] * var2[13]
            - var2[4] * var2[1] * var2[15]
            + var2[4] * var2[3] * var2[13]
            + var2[12] * var2[1] * var2[7]
            - var2[12] * var2[3] * var2[5];
        var3[14] = -var2[0] * var2[5] * var2[14]
            + var2[0] * var2[6] * var2[13]
            + var2[4] * var2[1] * var2[14]
            - var2[4] * var2[2] * var2[13]
            - var2[12] * var2[1] * var2[6]
            + var2[12] * var2[2] * var2[5];
        var3[3] = -var2[1] * var2[6] * var2[11]
            + var2[1] * var2[7] * var2[10]
            + var2[5] * var2[2] * var2[11]
            - var2[5] * var2[3] * var2[10]
            - var2[9] * var2[2] * var2[7]
            + var2[9] * var2[3] * var2[6];
        var3[7] = var2[0] * var2[6] * var2[11]
            - var2[0] * var2[7] * var2[10]
            - var2[4] * var2[2] * var2[11]
            + var2[4] * var2[3] * var2[10]
            + var2[8] * var2[2] * var2[7]
            - var2[8] * var2[3] * var2[6];
        var3[11] = -var2[0] * var2[5] * var2[11]
            + var2[0] * var2[7] * var2[9]
            + var2[4] * var2[1] * var2[11]
            - var2[4] * var2[3] * var2[9]
            - var2[8] * var2[1] * var2[7]
            + var2[8] * var2[3] * var2[5];
        var3[15] = var2[0] * var2[5] * var2[10]
            - var2[0] * var2[6] * var2[9]
            - var2[4] * var2[1] * var2[10]
            + var2[4] * var2[2] * var2[9]
            + var2[8] * var2[1] * var2[6]
            - var2[8] * var2[2] * var2[5];
        ((Buffer)par1).position(0);
        ((Buffer)par1.put(var3)).position(0);
    }
}
