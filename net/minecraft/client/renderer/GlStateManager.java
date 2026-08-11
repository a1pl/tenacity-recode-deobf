package net.minecraft.client.renderer;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.src.Config;
import net.optifine.SmartAnimations;
import net.optifine.render.GlAlphaState;
import net.optifine.render.GlBlendState;
import net.optifine.shaders.Shaders;
import net.optifine.util.LockCounter;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class GlStateManager {
    private static GlStateManager.AlphaState alphaState = new GlStateManager.AlphaState();
    private static GlStateManager.BooleanState lightingState = new GlStateManager.BooleanState(2896);
    private static GlStateManager.BooleanState[] lightState = new GlStateManager.BooleanState[8];
    private static GlStateManager.ColorMaterialState colorMaterialState = new GlStateManager.ColorMaterialState();
    private static GlStateManager.BlendState blendState = new GlStateManager.BlendState();
    private static GlStateManager.DepthState depthState = new GlStateManager.DepthState();
    private static GlStateManager.FogState fogState = new GlStateManager.FogState();
    private static GlStateManager.CullState cullState = new GlStateManager.CullState();
    private static GlStateManager.PolygonOffsetState polygonOffsetState = new GlStateManager.PolygonOffsetState();
    private static GlStateManager.ColorLogicState colorLogicState = new GlStateManager.ColorLogicState();
    private static GlStateManager.TexGenState texGenState = new GlStateManager.TexGenState();
    private static GlStateManager.ClearState clearState = new GlStateManager.ClearState();
    private static GlStateManager.StencilState stencilState = new GlStateManager.StencilState();
    private static GlStateManager.BooleanState normalizeState = new GlStateManager.BooleanState(2977);
    private static int activeTextureUnit = 0;
    private static GlStateManager.TextureState[] textureState = new GlStateManager.TextureState[32];
    private static int activeShadeModel = 7425;
    private static GlStateManager.BooleanState rescaleNormalState = new GlStateManager.BooleanState(32826);
    private static GlStateManager.ColorMask colorMaskState = new GlStateManager.ColorMask();
    private static GlStateManager.Color colorState = new GlStateManager.Color();
    public static boolean clearEnabled = true;
    private static LockCounter alphaLock = new LockCounter();
    private static GlAlphaState alphaLockState = new GlAlphaState();
    private static LockCounter blendLock = new LockCounter();
    private static GlBlendState blendLockState = new GlBlendState();
    private static boolean creatingDisplayList = false;

    public static void pushAttrib() {
        GL11.glPushAttrib(8256);
    }

    public static void popAttrib() {
        GL11.glPopAttrib();
    }

    public static void disableAlpha() {
        if (alphaLock.isLocked()) {
            alphaLockState.setDisabled();
        } else {
            alphaState.alphaTest.setDisabled();
        }
    }

    public static void enableAlpha() {
        if (alphaLock.isLocked()) {
            alphaLockState.setEnabled();
        } else {
            alphaState.alphaTest.setEnabled();
        }
    }

    public static void alphaFunc(int par0, float par1) {
        if (alphaLock.isLocked()) {
            alphaLockState.setFuncRef(par0, par1);
        } else if (par0 != alphaState.func || par1 != alphaState.ref) {
            alphaState.func = par0;
            alphaState.ref = par1;
            GL11.glAlphaFunc(par0, par1);
        }
    }

    public static void enableLighting() {
        lightingState.setEnabled();
    }

    public static void disableLighting() {
        lightingState.setDisabled();
    }

    public static void enableLight(int par0) {
        lightState[par0].setEnabled();
    }

    public static void disableLight(int par0) {
        lightState[par0].setDisabled();
    }

    public static void enableColorMaterial() {
        colorMaterialState.colorMaterial.setEnabled();
    }

    public static void disableColorMaterial() {
        colorMaterialState.colorMaterial.setDisabled();
    }

    public static void colorMaterial(int par0, int par1) {
        if (par0 != colorMaterialState.face || par1 != colorMaterialState.mode) {
            colorMaterialState.face = par0;
            colorMaterialState.mode = par1;
            GL11.glColorMaterial(par0, par1);
        }
    }

    public static void disableDepth() {
        depthState.depthTest.setDisabled();
    }

    public static void enableDepth() {
        depthState.depthTest.setEnabled();
    }

    public static void depthFunc(int par0) {
        if (par0 != depthState.depthFunc) {
            depthState.depthFunc = par0;
            GL11.glDepthFunc(par0);
        }
    }

    public static void depthMask(boolean par0) {
        if (par0 != depthState.maskEnabled) {
            depthState.maskEnabled = par0;
            GL11.glDepthMask(par0);
        }
    }

    public static void disableBlend() {
        if (blendLock.isLocked()) {
            blendLockState.setDisabled();
        } else {
            blendState.blend.setDisabled();
        }
    }

    public static void enableBlend() {
        if (blendLock.isLocked()) {
            blendLockState.setEnabled();
        } else {
            blendState.blend.setEnabled();
        }
    }

    public static void blendFunc(int par0, int par1) {
        if (blendLock.isLocked()) {
            blendLockState.setFactors(par0, par1);
        } else if (par0 != blendState.srcFactor
            || par1 != blendState.dstFactor
            || par0 != blendState.srcFactorAlpha
            || par1 != blendState.dstFactorAlpha) {
            blendState.srcFactor = par0;
            blendState.dstFactor = par1;
            blendState.srcFactorAlpha = par0;
            blendState.dstFactorAlpha = par1;
            if (Config.isShaders()) {
                Shaders.uniform_blendFunc.setValue(par0, par1, par0, par1);
            }

            GL11.glBlendFunc(par0, par1);
        }
    }

    public static void tryBlendFuncSeparate(int par0, int par1, int par2, int par3) {
        if (blendLock.isLocked()) {
            blendLockState.setFactors(par0, par1, par2, par3);
        } else if (par0 != blendState.srcFactor
            || par1 != blendState.dstFactor
            || par2 != blendState.srcFactorAlpha
            || par3 != blendState.dstFactorAlpha) {
            blendState.srcFactor = par0;
            blendState.dstFactor = par1;
            blendState.srcFactorAlpha = par2;
            blendState.dstFactorAlpha = par3;
            if (Config.isShaders()) {
                Shaders.uniform_blendFunc.setValue(par0, par1, par2, par3);
            }

            OpenGlHelper.glBlendFunc(par0, par1, par2, par3);
        }
    }

    public static void enableFog() {
        fogState.fog.setEnabled();
    }

    public static void disableFog() {
        fogState.fog.setDisabled();
    }

    public static void setFog(int par0) {
        if (par0 != fogState.mode) {
            fogState.mode = par0;
            GL11.glFogi(2917, par0);
            if (Config.isShaders()) {
                Shaders.setFogMode(par0);
            }
        }
    }

    public static void setFogDensity(float par0) {
        if (par0 < 0.0F) {
            par0 = 0.0F;
        }

        if (par0 != fogState.density) {
            fogState.density = par0;
            GL11.glFogf(2914, par0);
            if (Config.isShaders()) {
                Shaders.setFogDensity(par0);
            }
        }
    }

    public static void setFogStart(float par0) {
        if (par0 != fogState.start) {
            fogState.start = par0;
            GL11.glFogf(2915, par0);
        }
    }

    public static void setFogEnd(float par0) {
        if (par0 != fogState.end) {
            fogState.end = par0;
            GL11.glFogf(2916, par0);
        }
    }

    public static void glFog(int par0, FloatBuffer par1) {
        GL11.glFog(par0, par1);
    }

    public static void glFogi(int par0, int par1) {
        GL11.glFogi(par0, par1);
    }

    public static void enableCull() {
        cullState.cullFace.setEnabled();
    }

    public static void disableCull() {
        cullState.cullFace.setDisabled();
    }

    public static void cullFace(int par0) {
        if (par0 != cullState.mode) {
            cullState.mode = par0;
            GL11.glCullFace(par0);
        }
    }

    public static void enablePolygonOffset() {
        polygonOffsetState.polygonOffsetFill.setEnabled();
    }

    public static void disablePolygonOffset() {
        polygonOffsetState.polygonOffsetFill.setDisabled();
    }

    public static void doPolygonOffset(float par0, float par1) {
        if (par0 != polygonOffsetState.factor || par1 != polygonOffsetState.units) {
            polygonOffsetState.factor = par0;
            polygonOffsetState.units = par1;
            GL11.glPolygonOffset(par0, par1);
        }
    }

    public static void enableColorLogic() {
        colorLogicState.colorLogicOp.setEnabled();
    }

    public static void disableColorLogic() {
        colorLogicState.colorLogicOp.setDisabled();
    }

    public static void colorLogicOp(int par0) {
        if (par0 != colorLogicState.opcode) {
            colorLogicState.opcode = par0;
            GL11.glLogicOp(par0);
        }
    }

    public static void enableTexGenCoord(GlStateManager.TexGen par0) {
        texGenCoord(par0).textureGen.setEnabled();
    }

    public static void disableTexGenCoord(GlStateManager.TexGen par0) {
        texGenCoord(par0).textureGen.setDisabled();
    }

    public static void texGen(GlStateManager.TexGen par0, int par1) {
        GlStateManager.TexGenCoord var2 = texGenCoord(par0);
        if (par1 != var2.param) {
            var2.param = par1;
            GL11.glTexGeni(var2.coord, 9472, par1);
        }
    }

    public static void texGen(GlStateManager.TexGen par0, int par1, FloatBuffer par2) {
        GL11.glTexGen(texGenCoord(par0).coord, par1, par2);
    }

    private static GlStateManager.TexGenCoord texGenCoord(GlStateManager.TexGen par0) {
        switch (par0) {
            case S:
                return texGenState.s;
            case T:
                return texGenState.t;
            case R:
                return texGenState.r;
            case Q:
                return texGenState.q;
            default:
                return texGenState.s;
        }
    }

    public static void setActiveTexture(int par0) {
        if (activeTextureUnit != par0 - OpenGlHelper.defaultTexUnit) {
            activeTextureUnit = par0 - OpenGlHelper.defaultTexUnit;
            OpenGlHelper.setActiveTexture(par0);
        }
    }

    public static void enableTexture2D() {
        textureState[activeTextureUnit].texture2DState.setEnabled();
    }

    public static void disableTexture2D() {
        textureState[activeTextureUnit].texture2DState.setDisabled();
    }

    public static int generateTexture() {
        return GL11.glGenTextures();
    }

    public static void deleteTexture(int par0) {
        if (par0 != 0) {
            GL11.glDeleteTextures(par0);

            for (GlStateManager.TextureState var4 : textureState) {
                if (var4.textureName == par0) {
                    var4.textureName = 0;
                }
            }
        }
    }

    public static void bindTexture(int par0) {
        if (par0 != textureState[activeTextureUnit].textureName) {
            textureState[activeTextureUnit].textureName = par0;
            GL11.glBindTexture(3553, par0);
            if (SmartAnimations.isActive()) {
                SmartAnimations.textureRendered(par0);
            }
        }
    }

    public static void enableNormalize() {
        normalizeState.setEnabled();
    }

    public static void disableNormalize() {
        normalizeState.setDisabled();
    }

    public static void shadeModel(int par0) {
        if (par0 != activeShadeModel) {
            activeShadeModel = par0;
            GL11.glShadeModel(par0);
        }
    }

    public static void enableRescaleNormal() {
        rescaleNormalState.setEnabled();
    }

    public static void disableRescaleNormal() {
        rescaleNormalState.setDisabled();
    }

    public static void viewport(int par0, int par1, int par2, int par3) {
        GL11.glViewport(par0, par1, par2, par3);
    }

    public static void colorMask(boolean par0, boolean par1, boolean par2, boolean par3) {
        if (par0 != colorMaskState.red
            || par1 != colorMaskState.green
            || par2 != colorMaskState.blue
            || par3 != colorMaskState.alpha) {
            colorMaskState.red = par0;
            colorMaskState.green = par1;
            colorMaskState.blue = par2;
            colorMaskState.alpha = par3;
            GL11.glColorMask(par0, par1, par2, par3);
        }
    }

    public static void clearDepth(double par0) {
        if (par0 != clearState.depth) {
            clearState.depth = par0;
            GL11.glClearDepth(par0);
        }
    }

    public static void clearColor(float par0, float par1, float par2, float par3) {
        if (par0 != clearState.color.red
            || par1 != clearState.color.green
            || par2 != clearState.color.blue
            || par3 != clearState.color.alpha) {
            clearState.color.red = par0;
            clearState.color.green = par1;
            clearState.color.blue = par2;
            clearState.color.alpha = par3;
            GL11.glClearColor(par0, par1, par2, par3);
        }
    }

    public static void clear(int par0) {
        if (clearEnabled) {
            GL11.glClear(par0);
        }
    }

    public static void matrixMode(int par0) {
        GL11.glMatrixMode(par0);
    }

    public static void loadIdentity() {
        GL11.glLoadIdentity();
    }

    public static void pushMatrix() {
        GL11.glPushMatrix();
    }

    public static void popMatrix() {
        GL11.glPopMatrix();
    }

    public static void getFloat(int par0, FloatBuffer par1) {
        GL11.glGetFloat(par0, par1);
    }

    public static void ortho(double par0, double par1, double par2, double par3, double par4, double par5) {
        GL11.glOrtho(par0, par2, par4, par3, par4, par5);
    }

    public static void rotate(float par0, float par1, float par2, float par3) {
        GL11.glRotatef(par0, par1, par2, par3);
    }

    public static void scale(float par0, float par1, float par2) {
        GL11.glScalef(par0, par1, par2);
    }

    public static void scale(double par0, double par1, double par2) {
        GL11.glScaled(par0, par2, par2);
    }

    public static void translate(float par0, float par1, float par2) {
        GL11.glTranslatef(par0, par1, par2);
    }

    public static void translate(double par0, double par1, double par2) {
        GL11.glTranslated(par0, par2, par2);
    }

    public static void multMatrix(FloatBuffer par0) {
        GL11.glMultMatrix(par0);
    }

    public static void color(float par0, float par1, float par2, float par3) {
        if (par0 != colorState.red || par1 != colorState.green || par2 != colorState.blue || par3 != colorState.alpha) {
            colorState.red = par0;
            colorState.green = par1;
            colorState.blue = par2;
            colorState.alpha = par3;
            GL11.glColor4f(par0, par1, par2, par3);
        }
    }

    public static void color(float par0, float par1, float par2) {
        color(par0, par1, par2, 1.0F);
    }

    public static void resetColor() {
        colorState.red = colorState.green = colorState.blue = colorState.alpha = -1.0F;
    }

    public static void glNormalPointer(int par0, int par1, ByteBuffer par2) {
        GL11.glNormalPointer(par0, par1, par2);
    }

    public static void glTexCoordPointer(int par0, int par1, int par2, int par3) {
        GL11.glTexCoordPointer(par0, par1, par2, par3);
    }

    public static void glTexCoordPointer(int par0, int par1, int par2, ByteBuffer par3) {
        GL11.glTexCoordPointer(par0, par1, par2, par3);
    }

    public static void glVertexPointer(int par0, int par1, int par2, int par3) {
        GL11.glVertexPointer(par0, par1, par2, par3);
    }

    public static void glVertexPointer(int par0, int par1, int par2, ByteBuffer par3) {
        GL11.glVertexPointer(par0, par1, par2, par3);
    }

    public static void glColorPointer(int par0, int par1, int par2, int par3) {
        GL11.glColorPointer(par0, par1, par2, par3);
    }

    public static void glColorPointer(int par0, int par1, int par2, ByteBuffer par3) {
        GL11.glColorPointer(par0, par1, par2, par3);
    }

    public static void glDisableClientState(int par0) {
        GL11.glDisableClientState(par0);
    }

    public static void glEnableClientState(int par0) {
        GL11.glEnableClientState(par0);
    }

    public static void glBegin(int par0) {
        GL11.glBegin(par0);
    }

    public static void glEnd() {
        GL11.glEnd();
    }

    public static void glDrawArrays(int par0, int par1, int par2) {
        GL11.glDrawArrays(par0, par1, par2);
        if (Config.isShaders() && !creatingDisplayList) {
            int var3 = Shaders.activeProgram.getCountInstances();
            if (var3 > 1) {
                for (int var4 = 1; var4 < var3; var4++) {
                    Shaders.uniform_instanceId.setValue(var4);
                    GL11.glDrawArrays(par0, par1, par2);
                }

                Shaders.uniform_instanceId.setValue(0);
            }
        }
    }

    public static void callList(int par0) {
        GL11.glCallList(par0);
        if (Config.isShaders() && !creatingDisplayList) {
            int var1 = Shaders.activeProgram.getCountInstances();
            if (var1 > 1) {
                for (int var2 = 1; var2 < var1; var2++) {
                    Shaders.uniform_instanceId.setValue(var2);
                    GL11.glCallList(par0);
                }

                Shaders.uniform_instanceId.setValue(0);
            }
        }
    }

    public static void callLists(IntBuffer par0) {
        GL11.glCallLists(par0);
        if (Config.isShaders() && !creatingDisplayList) {
            int var1 = Shaders.activeProgram.getCountInstances();
            if (var1 > 1) {
                for (int var2 = 1; var2 < var1; var2++) {
                    Shaders.uniform_instanceId.setValue(var2);
                    GL11.glCallLists(par0);
                }

                Shaders.uniform_instanceId.setValue(0);
            }
        }
    }

    public static void glDeleteLists(int par0, int par1) {
        GL11.glDeleteLists(par0, par1);
    }

    public static void glNewList(int par0, int par1) {
        GL11.glNewList(par0, par1);
        creatingDisplayList = true;
    }

    public static void glEndList() {
        GL11.glEndList();
        creatingDisplayList = false;
    }

    public static int glGetError() {
        return GL11.glGetError();
    }

    public static void glTexImage2D(
        int par0, int par1, int par2, int par3, int par4, int par5, int par6, int par7, IntBuffer par8
    ) {
        GL11.glTexImage2D(par0, par1, par2, par3, par4, par5, par6, par7, par8);
    }

    public static void glTexSubImage2D(
        int par0, int par1, int par2, int par3, int par4, int par5, int par6, int par7, IntBuffer par8
    ) {
        GL11.glTexSubImage2D(par0, par1, par2, par3, par4, par5, par6, par7, par8);
    }

    public static void glCopyTexSubImage2D(
        int par0, int par1, int par2, int par3, int par4, int par5, int par6, int par7
    ) {
        GL11.glCopyTexSubImage2D(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    public static void glGetTexImage(int par0, int par1, int par2, int par3, IntBuffer par4) {
        GL11.glGetTexImage(par0, par1, par2, par3, par4);
    }

    public static void glTexParameterf(int par0, int par1, float par2) {
        GL11.glTexParameterf(par0, par1, par2);
    }

    public static void glTexParameteri(int par0, int par1, int par2) {
        GL11.glTexParameteri(par0, par1, par2);
    }

    public static int glGetTexLevelParameteri(int par0, int par1, int par2) {
        return GL11.glGetTexLevelParameteri(par0, par1, par2);
    }

    public static int getActiveTextureUnit() {
        return OpenGlHelper.defaultTexUnit + activeTextureUnit;
    }

    public static void bindCurrentTexture() {
        GL11.glBindTexture(3553, textureState[activeTextureUnit].textureName);
    }

    public static int getBoundTexture() {
        return textureState[activeTextureUnit].textureName;
    }

    public static void checkBoundTexture() {
        if (Config.isMinecraftThread()) {
            int var0 = GL11.glGetInteger(34016);
            int var1 = GL11.glGetInteger(32873);
            int var2 = getActiveTextureUnit();
            int var3 = getBoundTexture();
            if (var3 > 0 && (var0 != var2 || var1 != var3)) {
                Config.dbg("checkTexture: act: " + var2 + ", glAct: " + var0 + ", tex: " + var3 + ", glTex: " + var1);
            }
        }
    }

    public static void deleteTextures(IntBuffer par0) {
        ((Buffer)par0).rewind();

        while (par0.position() < par0.limit()) {
            int var1 = par0.get();
            deleteTexture(var1);
        }

        ((Buffer)par0).rewind();
    }

    public static boolean isFogEnabled() {
        return fogState.fog.currentState;
    }

    public static void setFogEnabled(boolean par0) {
        fogState.fog.setState(par0);
    }

    public static void lockAlpha(GlAlphaState par0) {
        if (!alphaLock.isLocked()) {
            getAlphaState(alphaLockState);
            setAlphaState(par0);
            alphaLock.lock();
        }
    }

    public static void unlockAlpha() {
        if (alphaLock.unlock()) {
            setAlphaState(alphaLockState);
        }
    }

    public static void getAlphaState(GlAlphaState par0) {
        if (alphaLock.isLocked()) {
            par0.setState(alphaLockState);
        } else {
            par0.setState(alphaState.alphaTest.currentState, alphaState.func, alphaState.ref);
        }
    }

    public static void setAlphaState(GlAlphaState par0) {
        if (alphaLock.isLocked()) {
            alphaLockState.setState(par0);
        } else {
            alphaState.alphaTest.setState(par0.isEnabled());
            alphaFunc(par0.getFunc(), par0.getRef());
        }
    }

    public static void lockBlend(GlBlendState par0) {
        if (!blendLock.isLocked()) {
            getBlendState(blendLockState);
            setBlendState(par0);
            blendLock.lock();
        }
    }

    public static void unlockBlend() {
        if (blendLock.unlock()) {
            setBlendState(blendLockState);
        }
    }

    public static void getBlendState(GlBlendState par0) {
        if (blendLock.isLocked()) {
            par0.setState(blendLockState);
        } else {
            par0.setState(
                blendState.blend.currentState,
                blendState.srcFactor,
                blendState.dstFactor,
                blendState.srcFactorAlpha,
                blendState.dstFactorAlpha
            );
        }
    }

    public static void setBlendState(GlBlendState par0) {
        if (blendLock.isLocked()) {
            blendLockState.setState(par0);
        } else {
            blendState.blend.setState(par0.isEnabled());
            if (!par0.isSeparate()) {
                blendFunc(par0.getSrcFactor(), par0.getDstFactor());
            } else {
                tryBlendFuncSeparate(
                    par0.getSrcFactor(), par0.getDstFactor(), par0.getSrcFactorAlpha(), par0.getDstFactorAlpha()
                );
            }
        }
    }

    public static void glMultiDrawArrays(int par0, IntBuffer par1, IntBuffer par2) {
        GL14.glMultiDrawArrays(par0, par1, par2);
        if (Config.isShaders() && !creatingDisplayList) {
            int var3 = Shaders.activeProgram.getCountInstances();
            if (var3 > 1) {
                for (int var4 = 1; var4 < var3; var4++) {
                    Shaders.uniform_instanceId.setValue(var4);
                    GL14.glMultiDrawArrays(par0, par1, par2);
                }

                Shaders.uniform_instanceId.setValue(0);
            }
        }
    }

    static {
        for (int var0 = 0; var0 < 8; var0++) {
            lightState[var0] = new GlStateManager.BooleanState(16384 + var0);
        }

        for (int var1 = 0; var1 < textureState.length; var1++) {
            textureState[var1] = new GlStateManager.TextureState();
        }
    }

    static class AlphaState {
        public GlStateManager.BooleanState alphaTest = new GlStateManager.BooleanState(3008);
        public int func = 519;
        public float ref = -1.0F;

        private AlphaState() {
        }
    }

    static class BlendState {
        public GlStateManager.BooleanState blend = new GlStateManager.BooleanState(3042);
        public int srcFactor = 1;
        public int dstFactor = 0;
        public int srcFactorAlpha = 1;
        public int dstFactorAlpha = 0;

        private BlendState() {
        }
    }

    static class BooleanState {
        private final int capability;
        private boolean currentState = false;

        public BooleanState(int par0) {
            this.capability = par0;
        }

        public void setDisabled() {
            this.setState(false);
        }

        public void setEnabled() {
            this.setState(true);
        }

        public void setState(boolean par0) {
            if (par0 != this.currentState) {
                this.currentState = par0;
                if (par0) {
                    GL11.glEnable(this.capability);
                } else {
                    GL11.glDisable(this.capability);
                }
            }
        }
    }

    static class ClearState {
        public double depth = 1.0;
        public GlStateManager.Color color = new GlStateManager.Color(0.0F, 0.0F, 0.0F, 0.0F);
        public int field_179204_c = 0;

        private ClearState() {
        }
    }

    static class Color {
        public float red = 1.0F;
        public float green = 1.0F;
        public float blue = 1.0F;
        public float alpha = 1.0F;

        public Color() {
        }

        public Color(float par0, float par1, float par2, float par3) {
            this.red = par0;
            this.green = par1;
            this.blue = par2;
            this.alpha = par3;
        }
    }

    static class ColorLogicState {
        public GlStateManager.BooleanState colorLogicOp = new GlStateManager.BooleanState(3058);
        public int opcode = 5379;

        private ColorLogicState() {
        }
    }

    static class ColorMask {
        public boolean red = true;
        public boolean green = true;
        public boolean blue = true;
        public boolean alpha = true;

        private ColorMask() {
        }
    }

    static class ColorMaterialState {
        public GlStateManager.BooleanState colorMaterial = new GlStateManager.BooleanState(2903);
        public int face = 1032;
        public int mode = 5634;

        private ColorMaterialState() {
        }
    }

    static class CullState {
        public GlStateManager.BooleanState cullFace = new GlStateManager.BooleanState(2884);
        public int mode = 1029;

        private CullState() {
        }
    }

    static class DepthState {
        public GlStateManager.BooleanState depthTest = new GlStateManager.BooleanState(2929);
        public boolean maskEnabled = true;
        public int depthFunc = 513;

        private DepthState() {
        }
    }

    static class FogState {
        public GlStateManager.BooleanState fog = new GlStateManager.BooleanState(2912);
        public int mode = 2048;
        public float density = 1.0F;
        public float start = 0.0F;
        public float end = 1.0F;

        private FogState() {
        }
    }

    static class PolygonOffsetState {
        public GlStateManager.BooleanState polygonOffsetFill = new GlStateManager.BooleanState(32823);
        public GlStateManager.BooleanState polygonOffsetLine = new GlStateManager.BooleanState(10754);
        public float factor = 0.0F;
        public float units = 0.0F;

        private PolygonOffsetState() {
        }
    }

    static class StencilFunc {
        public int field_179081_a = 519;
        public int field_179079_b = 0;
        public int field_179080_c = -1;

        private StencilFunc() {
        }
    }

    static class StencilState {
        public GlStateManager.StencilFunc field_179078_a = new GlStateManager.StencilFunc();
        public int field_179076_b = -1;
        public int field_179077_c = 7680;
        public int field_179074_d = 7680;
        public int field_179075_e = 7680;

        private StencilState() {
        }
    }

    public enum TexGen {
        S,
        T,
        R,
        Q;
    }

    static class TexGenCoord {
        public GlStateManager.BooleanState textureGen;
        public int coord;
        public int param = -1;

        public TexGenCoord(int par0, int par1) {
            this.coord = par0;
            this.textureGen = new GlStateManager.BooleanState(par1);
        }
    }

    static class TexGenState {
        public GlStateManager.TexGenCoord s = new GlStateManager.TexGenCoord(8192, 3168);
        public GlStateManager.TexGenCoord t = new GlStateManager.TexGenCoord(8193, 3169);
        public GlStateManager.TexGenCoord r = new GlStateManager.TexGenCoord(8194, 3170);
        public GlStateManager.TexGenCoord q = new GlStateManager.TexGenCoord(8195, 3171);

        private TexGenState() {
        }
    }

    static class TextureState {
        public GlStateManager.BooleanState texture2DState = new GlStateManager.BooleanState(3553);
        public int textureName = 0;

        private TextureState() {
        }
    }
}
