package net.optifine;

import java.nio.IntBuffer;
import net.minecraft.src.Config;
import org.lwjglx.LWJGLException;
import org.lwjgl.opengl.ARBDebugOutput;
import org.lwjgl.opengl.ARBDebugOutputCallback;
import org.lwjglx.opengl.ContextAttribs;
import org.lwjglx.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjglx.opengl.GLContext;
import org.lwjglx.opengl.PixelFormat;
import org.lwjgl.opengl.ARBDebugOutputCallback.Handler;

public class GlDebugHandler implements Handler {
    public static void createDisplayDebug() throws LWJGLException {
        boolean var0 = GLContext.getCapabilities().GL_ARB_debug_output;
        ContextAttribs var1 = new ContextAttribs().withDebug(true);
        Display.create(new PixelFormat().withDepthBits(24), var1);
        ARBDebugOutput.glDebugMessageCallbackARB(new ARBDebugOutputCallback(new GlDebugHandler()));
        ARBDebugOutput.glDebugMessageControlARB(4352, 4352, 4352, (IntBuffer)null, true);
        GL11.glEnable(33346);
    }

    public void handleMessage(int par0, int par1, int par2, int par3, String par4) {
        if (!par4.contains("glBindFramebuffer") && !par4.contains("Wide lines") && !par4.contains("shader recompiled")) {
            Config.dbg(
                "[LWJGL] source: "
                    + this.getSource(par0)
                    + ", type: "
                    + this.getType(par1)
                    + ", id: "
                    + par2
                    + ", severity: "
                    + this.getSeverity(par3)
                    + ", message: "
                    + par4
            );
            new Throwable("StackTrace").printStackTrace();
        }
    }

    public String getSource(int par0) {
        switch (par0) {
            case 33350:
                return "API";
            case 33351:
                return "WIN";
            case 33352:
                return "SHADER";
            case 33353:
                return "EXT";
            case 33354:
                return "APP";
            case 33355:
                return "OTHER";
            default:
                return this.getUnknown(par0);
        }
    }

    public String getType(int par0) {
        switch (par0) {
            case 33356:
                return "ERROR";
            case 33357:
                return "DEPRECATED";
            case 33358:
                return "UNDEFINED";
            case 33359:
                return "PORTABILITY";
            case 33360:
                return "PERFORMANCE";
            case 33361:
                return "OTHER";
            default:
                return this.getUnknown(par0);
        }
    }

    public String getSeverity(int par0) {
        switch (par0) {
            case 37190:
                return "HIGH";
            case 37191:
                return "MEDIUM";
            case 37192:
                return "LOW";
            default:
                return this.getUnknown(par0);
        }
    }

    private String getUnknown(int par0) {
        return "Unknown (0x" + Integer.toHexString(par0).toUpperCase() + ")";
    }
}
