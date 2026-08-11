package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.ARBMultitexture;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjglx.opengl.ContextCapabilities;
import org.lwjgl.opengl.EXTBlendFuncSeparate;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjglx.opengl.GLContext;
import oshi.SystemInfo;
import oshi.hardware.Processor;

public class OpenGlHelper {
    public static boolean nvidia;
    public static boolean ati;
    public static boolean intel;
    public static int GL_FRAMEBUFFER;
    public static int GL_RENDERBUFFER;
    public static int GL_COLOR_ATTACHMENT0;
    public static int GL_DEPTH_ATTACHMENT;
    public static int GL_FRAMEBUFFER_COMPLETE;
    public static int GL_FB_INCOMPLETE_ATTACHMENT;
    public static int GL_FB_INCOMPLETE_MISS_ATTACH;
    public static int GL_FB_INCOMPLETE_DRAW_BUFFER;
    public static int GL_FB_INCOMPLETE_READ_BUFFER;
    private static int framebufferType;
    public static boolean framebufferSupported;
    private static boolean shadersAvailable;
    private static boolean arbShaders;
    public static int GL_LINK_STATUS;
    public static int GL_COMPILE_STATUS;
    public static int GL_VERTEX_SHADER;
    public static int GL_FRAGMENT_SHADER;
    private static boolean arbMultitexture;
    public static int defaultTexUnit;
    public static int lightmapTexUnit;
    public static int GL_TEXTURE2;
    private static boolean arbTextureEnvCombine;
    public static int GL_COMBINE;
    public static int GL_INTERPOLATE;
    public static int GL_PRIMARY_COLOR;
    public static int GL_CONSTANT;
    public static int GL_PREVIOUS;
    public static int GL_COMBINE_RGB;
    public static int GL_SOURCE0_RGB;
    public static int GL_SOURCE1_RGB;
    public static int GL_SOURCE2_RGB;
    public static int GL_OPERAND0_RGB;
    public static int GL_OPERAND1_RGB;
    public static int GL_OPERAND2_RGB;
    public static int GL_COMBINE_ALPHA;
    public static int GL_SOURCE0_ALPHA;
    public static int GL_SOURCE1_ALPHA;
    public static int GL_SOURCE2_ALPHA;
    public static int GL_OPERAND0_ALPHA;
    public static int GL_OPERAND1_ALPHA;
    public static int GL_OPERAND2_ALPHA;
    private static boolean openGL14;
    public static boolean extBlendFuncSeparate;
    public static boolean openGL21;
    public static boolean shadersSupported;
    private static String logText = "";
    private static String cpu;
    public static boolean vboSupported;
    public static boolean vboSupportedAti;
    private static boolean arbVbo;
    public static int GL_ARRAY_BUFFER;
    public static int GL_STATIC_DRAW;
    public static float lastBrightnessX = 0.0F;
    public static float lastBrightnessY = 0.0F;
    public static boolean openGL31;
    public static boolean vboRegions;
    public static int GL_COPY_READ_BUFFER;
    public static int GL_COPY_WRITE_BUFFER;
    public static final int GL_QUADS = 7;
    public static final int GL_TRIANGLES = 4;

    public static void initializeTextures() {
        Config.initDisplay();
        ContextCapabilities var0 = GLContext.getCapabilities();
        arbMultitexture = var0.GL_ARB_multitexture && !var0.OpenGL13;
        arbTextureEnvCombine = var0.GL_ARB_texture_env_combine && !var0.OpenGL13;
        openGL31 = var0.OpenGL31;
        if (openGL31) {
            GL_COPY_READ_BUFFER = 36662;
            GL_COPY_WRITE_BUFFER = 36663;
        } else {
            GL_COPY_READ_BUFFER = 36662;
            GL_COPY_WRITE_BUFFER = 36663;
        }

        boolean var1 = openGL31 || var0.GL_ARB_copy_buffer;
        boolean var2 = var0.OpenGL14;
        vboRegions = var1 && var2;
        if (!vboRegions) {
            ArrayList var3 = new ArrayList();
            if (!var1) {
                var3.add("OpenGL 1.3, ARB_copy_buffer");
            }

            if (!var2) {
                var3.add("OpenGL 1.4");
            }

            String var4 = "VboRegions not supported, missing: " + Config.listToString(var3);
            Config.dbg(var4);
            logText = logText + var4 + "\n";
        }

        if (arbMultitexture) {
            logText = logText + "Using ARB_multitexture.\n";
            defaultTexUnit = 33984;
            lightmapTexUnit = 33985;
            GL_TEXTURE2 = 33986;
        } else {
            logText = logText + "Using GL 1.3 multitexturing.\n";
            defaultTexUnit = 33984;
            lightmapTexUnit = 33985;
            GL_TEXTURE2 = 33986;
        }

        if (arbTextureEnvCombine) {
            logText = logText + "Using ARB_texture_env_combine.\n";
            GL_COMBINE = 34160;
            GL_INTERPOLATE = 34165;
            GL_PRIMARY_COLOR = 34167;
            GL_CONSTANT = 34166;
            GL_PREVIOUS = 34168;
            GL_COMBINE_RGB = 34161;
            GL_SOURCE0_RGB = 34176;
            GL_SOURCE1_RGB = 34177;
            GL_SOURCE2_RGB = 34178;
            GL_OPERAND0_RGB = 34192;
            GL_OPERAND1_RGB = 34193;
            GL_OPERAND2_RGB = 34194;
            GL_COMBINE_ALPHA = 34162;
            GL_SOURCE0_ALPHA = 34184;
            GL_SOURCE1_ALPHA = 34185;
            GL_SOURCE2_ALPHA = 34186;
            GL_OPERAND0_ALPHA = 34200;
            GL_OPERAND1_ALPHA = 34201;
            GL_OPERAND2_ALPHA = 34202;
        } else {
            logText = logText + "Using GL 1.3 texture combiners.\n";
            GL_COMBINE = 34160;
            GL_INTERPOLATE = 34165;
            GL_PRIMARY_COLOR = 34167;
            GL_CONSTANT = 34166;
            GL_PREVIOUS = 34168;
            GL_COMBINE_RGB = 34161;
            GL_SOURCE0_RGB = 34176;
            GL_SOURCE1_RGB = 34177;
            GL_SOURCE2_RGB = 34178;
            GL_OPERAND0_RGB = 34192;
            GL_OPERAND1_RGB = 34193;
            GL_OPERAND2_RGB = 34194;
            GL_COMBINE_ALPHA = 34162;
            GL_SOURCE0_ALPHA = 34184;
            GL_SOURCE1_ALPHA = 34185;
            GL_SOURCE2_ALPHA = 34186;
            GL_OPERAND0_ALPHA = 34200;
            GL_OPERAND1_ALPHA = 34201;
            GL_OPERAND2_ALPHA = 34202;
        }

        extBlendFuncSeparate = var0.GL_EXT_blend_func_separate && !var0.OpenGL14;
        openGL14 = var0.OpenGL14 || var0.GL_EXT_blend_func_separate;
        framebufferSupported = openGL14
            && (var0.GL_ARB_framebuffer_object || var0.GL_EXT_framebuffer_object || var0.OpenGL30);
        if (framebufferSupported) {
            logText = logText + "Using framebuffer objects because ";
            if (var0.OpenGL30) {
                logText = logText + "OpenGL 3.0 is supported and separate blending is supported.\n";
                framebufferType = 0;
                GL_FRAMEBUFFER = 36160;
                GL_RENDERBUFFER = 36161;
                GL_COLOR_ATTACHMENT0 = 36064;
                GL_DEPTH_ATTACHMENT = 36096;
                GL_FRAMEBUFFER_COMPLETE = 36053;
                GL_FB_INCOMPLETE_ATTACHMENT = 36054;
                GL_FB_INCOMPLETE_MISS_ATTACH = 36055;
                GL_FB_INCOMPLETE_DRAW_BUFFER = 36059;
                GL_FB_INCOMPLETE_READ_BUFFER = 36060;
            } else if (var0.GL_ARB_framebuffer_object) {
                logText = logText + "ARB_framebuffer_object is supported and separate blending is supported.\n";
                framebufferType = 1;
                GL_FRAMEBUFFER = 36160;
                GL_RENDERBUFFER = 36161;
                GL_COLOR_ATTACHMENT0 = 36064;
                GL_DEPTH_ATTACHMENT = 36096;
                GL_FRAMEBUFFER_COMPLETE = 36053;
                GL_FB_INCOMPLETE_MISS_ATTACH = 36055;
                GL_FB_INCOMPLETE_ATTACHMENT = 36054;
                GL_FB_INCOMPLETE_DRAW_BUFFER = 36059;
                GL_FB_INCOMPLETE_READ_BUFFER = 36060;
            } else if (var0.GL_EXT_framebuffer_object) {
                logText = logText + "EXT_framebuffer_object is supported.\n";
                framebufferType = 2;
                GL_FRAMEBUFFER = 36160;
                GL_RENDERBUFFER = 36161;
                GL_COLOR_ATTACHMENT0 = 36064;
                GL_DEPTH_ATTACHMENT = 36096;
                GL_FRAMEBUFFER_COMPLETE = 36053;
                GL_FB_INCOMPLETE_MISS_ATTACH = 36055;
                GL_FB_INCOMPLETE_ATTACHMENT = 36054;
                GL_FB_INCOMPLETE_DRAW_BUFFER = 36059;
                GL_FB_INCOMPLETE_READ_BUFFER = 36060;
            }
        } else {
            logText = logText + "Not using framebuffer objects because ";
            logText = logText + "OpenGL 1.4 is " + (var0.OpenGL14 ? "" : "not ") + "supported, ";
            logText = logText
                + "EXT_blend_func_separate is "
                + (var0.GL_EXT_blend_func_separate ? "" : "not ")
                + "supported, ";
            logText = logText + "OpenGL 3.0 is " + (var0.OpenGL30 ? "" : "not ") + "supported, ";
            logText = logText
                + "ARB_framebuffer_object is "
                + (var0.GL_ARB_framebuffer_object ? "" : "not ")
                + "supported, and ";
            logText = logText
                + "EXT_framebuffer_object is "
                + (var0.GL_EXT_framebuffer_object ? "" : "not ")
                + "supported.\n";
        }

        openGL21 = var0.OpenGL21;
        shadersAvailable = openGL21
            || var0.GL_ARB_vertex_shader && var0.GL_ARB_fragment_shader && var0.GL_ARB_shader_objects;
        logText = logText + "Shaders are " + (shadersAvailable ? "" : "not ") + "available because ";
        if (shadersAvailable) {
            if (var0.OpenGL21) {
                logText = logText + "OpenGL 2.1 is supported.\n";
                arbShaders = false;
                GL_LINK_STATUS = 35714;
                GL_COMPILE_STATUS = 35713;
                GL_VERTEX_SHADER = 35633;
                GL_FRAGMENT_SHADER = 35632;
            } else {
                logText = logText + "ARB_shader_objects, ARB_vertex_shader, and ARB_fragment_shader are supported.\n";
                arbShaders = true;
                GL_LINK_STATUS = 35714;
                GL_COMPILE_STATUS = 35713;
                GL_VERTEX_SHADER = 35633;
                GL_FRAGMENT_SHADER = 35632;
            }
        } else {
            logText = logText + "OpenGL 2.1 is " + (var0.OpenGL21 ? "" : "not ") + "supported, ";
            logText = logText + "ARB_shader_objects is " + (var0.GL_ARB_shader_objects ? "" : "not ") + "supported, ";
            logText = logText + "ARB_vertex_shader is " + (var0.GL_ARB_vertex_shader ? "" : "not ") + "supported, and ";
            logText = logText
                + "ARB_fragment_shader is "
                + (var0.GL_ARB_fragment_shader ? "" : "not ")
                + "supported.\n";
        }

        shadersSupported = framebufferSupported && shadersAvailable;
        String var6 = GL11.glGetString(7936).toLowerCase();
        nvidia = var6.contains("nvidia");
        intel = var6.contains("intel");
        arbVbo = !var0.OpenGL15 && var0.GL_ARB_vertex_buffer_object;
        vboSupported = var0.OpenGL15 || arbVbo;
        logText = logText + "VBOs are " + (vboSupported ? "" : "not ") + "available because ";
        if (vboSupported) {
            if (arbVbo) {
                logText = logText + "ARB_vertex_buffer_object is supported.\n";
                GL_STATIC_DRAW = 35044;
                GL_ARRAY_BUFFER = 34962;
            } else {
                logText = logText + "OpenGL 1.5 is supported.\n";
                GL_STATIC_DRAW = 35044;
                GL_ARRAY_BUFFER = 34962;
            }
        }

        ati = var6.contains("ati");
        if (ati) {
            if (vboSupported) {
                vboSupportedAti = true;
            } else {
                GameSettings.Options.RENDER_DISTANCE.setValueMax(16.0F);
            }
        }

        if (intel && vboSupported) {
            vboSupported = false;
            logText = logText + "VBOs disabled for Intel GPU (workaround for GL error 1282 on Expand VBO).\n";
        }

        try {
            Processor[] var7 = new SystemInfo().getHardware().getProcessors();
            cpu = String.format("%dx %s", var7.length, var7[0]).replaceAll("\\s+", " ");
        } catch (Throwable var5) {
        }
    }

    public static boolean areShadersSupported() {
        return shadersSupported;
    }

    public static String getLogText() {
        return logText;
    }

    public static int glGetProgrami(int par0, int par1) {
        return arbShaders ? ARBShaderObjects.glGetObjectParameteriARB(par0, par1) : GL20.glGetProgrami(par0, par1);
    }

    public static void glAttachShader(int par0, int par1) {
        if (arbShaders) {
            ARBShaderObjects.glAttachObjectARB(par0, par1);
        } else {
            GL20.glAttachShader(par0, par1);
        }
    }

    public static void glDeleteShader(int par0) {
        if (arbShaders) {
            ARBShaderObjects.glDeleteObjectARB(par0);
        } else {
            GL20.glDeleteShader(par0);
        }
    }

    public static int glCreateShader(int par0) {
        return arbShaders ? ARBShaderObjects.glCreateShaderObjectARB(par0) : GL20.glCreateShader(par0);
    }

    public static void glShaderSource(int par0, ByteBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glShaderSourceARB(par0, par1);
        } else {
            GL20.glShaderSource(par0, par1);
        }
    }

    public static void glCompileShader(int par0) {
        if (arbShaders) {
            ARBShaderObjects.glCompileShaderARB(par0);
        } else {
            GL20.glCompileShader(par0);
        }
    }

    public static int glGetShaderi(int par0, int par1) {
        return arbShaders ? ARBShaderObjects.glGetObjectParameteriARB(par0, par1) : GL20.glGetShaderi(par0, par1);
    }

    public static String glGetShaderInfoLog(int par0, int par1) {
        return arbShaders ? ARBShaderObjects.glGetInfoLogARB(par0, par1) : GL20.glGetShaderInfoLog(par0, par1);
    }

    public static String glGetProgramInfoLog(int par0, int par1) {
        return arbShaders ? ARBShaderObjects.glGetInfoLogARB(par0, par1) : GL20.glGetProgramInfoLog(par0, par1);
    }

    public static void glUseProgram(int par0) {
        if (arbShaders) {
            ARBShaderObjects.glUseProgramObjectARB(par0);
        } else {
            GL20.glUseProgram(par0);
        }
    }

    public static int glCreateProgram() {
        return arbShaders ? ARBShaderObjects.glCreateProgramObjectARB() : GL20.glCreateProgram();
    }

    public static void glDeleteProgram(int par0) {
        if (arbShaders) {
            ARBShaderObjects.glDeleteObjectARB(par0);
        } else {
            GL20.glDeleteProgram(par0);
        }
    }

    public static void glLinkProgram(int par0) {
        if (arbShaders) {
            ARBShaderObjects.glLinkProgramARB(par0);
        } else {
            GL20.glLinkProgram(par0);
        }
    }

    public static int glGetUniformLocation(int par0, CharSequence par1) {
        return arbShaders
            ? ARBShaderObjects.glGetUniformLocationARB(par0, par1)
            : GL20.glGetUniformLocation(par0, par1);
    }

    public static void glUniform1(int par0, IntBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform1ARB(par0, par1);
        } else {
            GL20.glUniform1(par0, par1);
        }
    }

    public static void glUniform1i(int par0, int par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform1iARB(par0, par1);
        } else {
            GL20.glUniform1i(par0, par1);
        }
    }

    public static void glUniform1(int par0, FloatBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform1ARB(par0, par1);
        } else {
            GL20.glUniform1(par0, par1);
        }
    }

    public static void glUniform2(int par0, IntBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform2ARB(par0, par1);
        } else {
            GL20.glUniform2(par0, par1);
        }
    }

    public static void glUniform2(int par0, FloatBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform2ARB(par0, par1);
        } else {
            GL20.glUniform2(par0, par1);
        }
    }

    public static void glUniform3(int par0, IntBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform3ARB(par0, par1);
        } else {
            GL20.glUniform3(par0, par1);
        }
    }

    public static void glUniform3(int par0, FloatBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform3ARB(par0, par1);
        } else {
            GL20.glUniform3(par0, par1);
        }
    }

    public static void glUniform4(int par0, IntBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform4ARB(par0, par1);
        } else {
            GL20.glUniform4(par0, par1);
        }
    }

    public static void glUniform4(int par0, FloatBuffer par1) {
        if (arbShaders) {
            ARBShaderObjects.glUniform4ARB(par0, par1);
        } else {
            GL20.glUniform4(par0, par1);
        }
    }

    public static void glUniformMatrix2(int par0, boolean par1, FloatBuffer par2) {
        if (arbShaders) {
            ARBShaderObjects.glUniformMatrix2ARB(par0, par1, par2);
        } else {
            GL20.glUniformMatrix2(par0, par1, par2);
        }
    }

    public static void glUniformMatrix3(int par0, boolean par1, FloatBuffer par2) {
        if (arbShaders) {
            ARBShaderObjects.glUniformMatrix3ARB(par0, par1, par2);
        } else {
            GL20.glUniformMatrix3(par0, par1, par2);
        }
    }

    public static void glUniformMatrix4(int par0, boolean par1, FloatBuffer par2) {
        if (arbShaders) {
            ARBShaderObjects.glUniformMatrix4ARB(par0, par1, par2);
        } else {
            GL20.glUniformMatrix4(par0, par1, par2);
        }
    }

    public static int glGetAttribLocation(int par0, CharSequence par1) {
        return arbShaders ? ARBVertexShader.glGetAttribLocationARB(par0, par1) : GL20.glGetAttribLocation(par0, par1);
    }

    public static int glGenBuffers() {
        return arbVbo ? ARBVertexBufferObject.glGenBuffersARB() : GL15.glGenBuffers();
    }

    public static void glBindBuffer(int par0, int par1) {
        if (arbVbo) {
            ARBVertexBufferObject.glBindBufferARB(par0, par1);
        } else {
            GL15.glBindBuffer(par0, par1);
        }
    }

    public static void glBufferData(int par0, ByteBuffer par1, int par2) {
        if (arbVbo) {
            ARBVertexBufferObject.glBufferDataARB(par0, par1, par2);
        } else {
            GL15.glBufferData(par0, par1, par2);
        }
    }

    public static void glDeleteBuffers(int par0) {
        if (arbVbo) {
            ARBVertexBufferObject.glDeleteBuffersARB(par0);
        } else {
            GL15.glDeleteBuffers(par0);
        }
    }

    public static boolean useVbo() {
        return Config.isMultiTexture()
            ? false
            : (
                Config.isRenderRegions() && !vboRegions
                    ? false
                    : vboSupported && Minecraft.getMinecraft().gameSettings.useVbo
            );
    }

    public static void glBindFramebuffer(int par0, int par1) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glBindFramebuffer(par0, par1);
                    break;
                case 1:
                    ARBFramebufferObject.glBindFramebuffer(par0, par1);
                    break;
                case 2:
                    EXTFramebufferObject.glBindFramebufferEXT(par0, par1);
            }
        }
    }

    public static void glBindRenderbuffer(int par0, int par1) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glBindRenderbuffer(par0, par1);
                    break;
                case 1:
                    ARBFramebufferObject.glBindRenderbuffer(par0, par1);
                    break;
                case 2:
                    EXTFramebufferObject.glBindRenderbufferEXT(par0, par1);
            }
        }
    }

    public static void glDeleteRenderbuffers(int par0) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glDeleteRenderbuffers(par0);
                    break;
                case 1:
                    ARBFramebufferObject.glDeleteRenderbuffers(par0);
                    break;
                case 2:
                    EXTFramebufferObject.glDeleteRenderbuffersEXT(par0);
            }
        }
    }

    public static void glDeleteFramebuffers(int par0) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glDeleteFramebuffers(par0);
                    break;
                case 1:
                    ARBFramebufferObject.glDeleteFramebuffers(par0);
                    break;
                case 2:
                    EXTFramebufferObject.glDeleteFramebuffersEXT(par0);
            }
        }
    }

    public static int glGenFramebuffers() {
        if (!framebufferSupported) {
            return -1;
        }

        switch (framebufferType) {
            case 0:
                return GL30.glGenFramebuffers();
            case 1:
                return ARBFramebufferObject.glGenFramebuffers();
            case 2:
                return EXTFramebufferObject.glGenFramebuffersEXT();
            default:
                return -1;
        }
    }

    public static int glGenRenderbuffers() {
        if (!framebufferSupported) {
            return -1;
        }

        switch (framebufferType) {
            case 0:
                return GL30.glGenRenderbuffers();
            case 1:
                return ARBFramebufferObject.glGenRenderbuffers();
            case 2:
                return EXTFramebufferObject.glGenRenderbuffersEXT();
            default:
                return -1;
        }
    }

    public static void glRenderbufferStorage(int par0, int par1, int par2, int par3) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glRenderbufferStorage(par0, par1, par2, par3);
                    break;
                case 1:
                    ARBFramebufferObject.glRenderbufferStorage(par0, par1, par2, par3);
                    break;
                case 2:
                    EXTFramebufferObject.glRenderbufferStorageEXT(par0, par1, par2, par3);
            }
        }
    }

    public static void glFramebufferRenderbuffer(int par0, int par1, int par2, int par3) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glFramebufferRenderbuffer(par0, par1, par2, par3);
                    break;
                case 1:
                    ARBFramebufferObject.glFramebufferRenderbuffer(par0, par1, par2, par3);
                    break;
                case 2:
                    EXTFramebufferObject.glFramebufferRenderbufferEXT(par0, par1, par2, par3);
            }
        }
    }

    public static int glCheckFramebufferStatus(int par0) {
        if (!framebufferSupported) {
            return -1;
        }

        switch (framebufferType) {
            case 0:
                return GL30.glCheckFramebufferStatus(par0);
            case 1:
                return ARBFramebufferObject.glCheckFramebufferStatus(par0);
            case 2:
                return EXTFramebufferObject.glCheckFramebufferStatusEXT(par0);
            default:
                return -1;
        }
    }

    public static void glFramebufferTexture2D(int par0, int par1, int par2, int par3, int par4) {
        if (framebufferSupported) {
            switch (framebufferType) {
                case 0:
                    GL30.glFramebufferTexture2D(par0, par1, par2, par3, par4);
                    break;
                case 1:
                    ARBFramebufferObject.glFramebufferTexture2D(par0, par1, par2, par3, par4);
                    break;
                case 2:
                    EXTFramebufferObject.glFramebufferTexture2DEXT(par0, par1, par2, par3, par4);
            }
        }
    }

    public static void setActiveTexture(int par0) {
        if (arbMultitexture) {
            ARBMultitexture.glActiveTextureARB(par0);
        } else {
            GL13.glActiveTexture(par0);
        }
    }

    public static void setClientActiveTexture(int par0) {
        if (arbMultitexture) {
            ARBMultitexture.glClientActiveTextureARB(par0);
        } else {
            GL13.glClientActiveTexture(par0);
        }
    }

    public static void setLightmapTextureCoords(int par0, float par1, float par2) {
        if (arbMultitexture) {
            ARBMultitexture.glMultiTexCoord2fARB(par0, par1, par2);
        } else {
            GL13.glMultiTexCoord2f(par0, par1, par2);
        }

        if (par0 == lightmapTexUnit) {
            lastBrightnessX = par1;
            lastBrightnessY = par2;
        }
    }

    public static void glBlendFunc(int par0, int par1, int par2, int par3) {
        if (openGL14) {
            if (extBlendFuncSeparate) {
                EXTBlendFuncSeparate.glBlendFuncSeparateEXT(par0, par1, par2, par3);
            } else {
                GL14.glBlendFuncSeparate(par0, par1, par2, par3);
            }
        } else {
            GL11.glBlendFunc(par0, par1);
        }
    }

    public static boolean isFramebufferEnabled() {
        return !Config.isAntialiasing() && framebufferSupported && Minecraft.getMinecraft().gameSettings.fboEnable;
    }

    public static void glBufferData(int par0, long par1, int par2) {
        if (arbVbo) {
            ARBVertexBufferObject.glBufferDataARB(par0, par1, par2);
        } else {
            GL15.glBufferData(par0, par1, par2);
        }
    }

    public static void glBufferSubData(int par0, long par1, ByteBuffer par2) {
        if (arbVbo) {
            ARBVertexBufferObject.glBufferSubDataARB(par0, par1, par2);
        } else {
            GL15.glBufferSubData(par0, par1, par2);
        }
    }

    public static void glCopyBufferSubData(int par0, int par1, long par2, long par3, long par4) {
        if (openGL31) {
            GL31.glCopyBufferSubData(par0, par1, par2, par4, par4);
        } else {
            ARBCopyBuffer.glCopyBufferSubData(par0, par1, par2, par4, par4);
        }
    }

    public static String getCpu() {
        return cpu == null ? "<unknown>" : cpu;
    }
}
