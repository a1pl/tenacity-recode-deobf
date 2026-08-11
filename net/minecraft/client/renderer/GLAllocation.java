package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjglx.util.glu.GLU;

public class GLAllocation {
    public static synchronized int generateDisplayLists(int par0) {
        int var1 = GL11.glGenLists(par0);
        if (var1 == 0) {
            int var2 = GL11.glGetError();
            String var3 = "No error code reported";
            if (var2 != 0) {
                var3 = GLU.gluErrorString(var2);
            }

            throw new IllegalStateException(
                "glGenLists returned an ID of 0 for a count of " + par0 + ", GL error (" + var2 + "): " + var3
            );
        } else {
            return var1;
        }
    }

    public static synchronized void deleteDisplayLists(int par0, int par1) {
        GL11.glDeleteLists(par0, par1);
    }

    public static synchronized void deleteDisplayLists(int par0) {
        GL11.glDeleteLists(par0, 1);
    }

    public static synchronized ByteBuffer createDirectByteBuffer(int par0) {
        return ByteBuffer.allocateDirect(par0).order(ByteOrder.nativeOrder());
    }

    public static IntBuffer createDirectIntBuffer(int par0) {
        return createDirectByteBuffer(par0 << 2).asIntBuffer();
    }

    public static FloatBuffer createDirectFloatBuffer(int par0) {
        return createDirectByteBuffer(par0 << 2).asFloatBuffer();
    }
}
