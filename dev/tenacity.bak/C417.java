package dev.tenacity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class C417 {
    static Minecraft mc = Minecraft.getMinecraft();

    public static void checkSetupFBO(Framebuffer par0) {
        if (par0 != null && par0.depthBuffer > -1) {
            setupFBO(par0);
            par0.depthBuffer = -1;
        }
    }

    public static void setupFBO(Framebuffer par0) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT(par0.depthBuffer);
        int var1 = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT(36161, var1);
        EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, mc.displayWidth, mc.displayHeight);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, var1);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, var1);
    }

    public static void initStencilToWrite() {
        mc.getFramebuffer().bindFramebuffer(false);
        checkSetupFBO(mc.getFramebuffer());
        GL11.glClear(1024);
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 1);
        GL11.glStencilOp(7681, 7681, 7681);
        GL11.glColorMask(false, false, false, false);
    }

    public static void readStencilBuffer(int par0) {
        GL11.glColorMask(true, true, true, true);
        GL11.glStencilFunc(514, par0, 1);
        GL11.glStencilOp(7680, 7680, 7680);
    }

    public static void uninitStencilBuffer() {
        GL11.glDisable(2960);
    }
}
