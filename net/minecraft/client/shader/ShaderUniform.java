package net.minecraft.client.shader;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjglx.util.vector.Matrix4f;

public class ShaderUniform {
    private static final Logger logger = LogManager.getLogger();
    private int uniformLocation;
    private final int uniformCount;
    private final int uniformType;
    private final IntBuffer uniformIntBuffer;
    private final FloatBuffer uniformFloatBuffer;
    private final String shaderName;
    private boolean dirty;
    private final ShaderManager shaderManager;

    public ShaderUniform(String par0, int par1, int par2, ShaderManager par3) {
        this.shaderName = par0;
        this.uniformCount = par2;
        this.uniformType = par1;
        this.shaderManager = par3;
        if (par1 <= 3) {
            this.uniformIntBuffer = BufferUtils.createIntBuffer(par2);
            this.uniformFloatBuffer = null;
        } else {
            this.uniformIntBuffer = null;
            this.uniformFloatBuffer = BufferUtils.createFloatBuffer(par2);
        }

        this.uniformLocation = -1;
        this.markDirty();
    }

    private void markDirty() {
        this.dirty = true;
        if (this.shaderManager != null) {
            this.shaderManager.markDirty();
        }
    }

    public static int parseType(String par0) {
        byte var1 = -1;
        if (par0.equals("int")) {
            var1 = 0;
        } else if (par0.equals("float")) {
            var1 = 4;
        } else if (par0.startsWith("matrix")) {
            if (par0.endsWith("2x2")) {
                var1 = 8;
            } else if (par0.endsWith("3x3")) {
                var1 = 9;
            } else if (par0.endsWith("4x4")) {
                var1 = 10;
            }
        }

        return var1;
    }

    public void setUniformLocation(int par0) {
        this.uniformLocation = par0;
    }

    public String getShaderName() {
        return this.shaderName;
    }

    public void set(float par0) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        this.uniformFloatBuffer.put(0, par0);
        this.markDirty();
    }

    public void set(float par0, float par1) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        this.uniformFloatBuffer.put(0, par0);
        this.uniformFloatBuffer.put(1, par1);
        this.markDirty();
    }

    public void set(float par0, float par1, float par2) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        this.uniformFloatBuffer.put(0, par0);
        this.uniformFloatBuffer.put(1, par1);
        this.uniformFloatBuffer.put(2, par2);
        this.markDirty();
    }

    public void set(float par0, float par1, float par2, float par3) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        this.uniformFloatBuffer.put(par0);
        this.uniformFloatBuffer.put(par1);
        this.uniformFloatBuffer.put(par2);
        this.uniformFloatBuffer.put(par3);
        ((Buffer)this.uniformFloatBuffer).flip();
        this.markDirty();
    }

    public void func_148092_b(float par0, float par1, float par2, float par3) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        if (this.uniformType >= 4) {
            this.uniformFloatBuffer.put(0, par0);
        }

        if (this.uniformType >= 5) {
            this.uniformFloatBuffer.put(1, par1);
        }

        if (this.uniformType >= 6) {
            this.uniformFloatBuffer.put(2, par2);
        }

        if (this.uniformType >= 7) {
            this.uniformFloatBuffer.put(3, par3);
        }

        this.markDirty();
    }

    public void set(int par0, int par1, int par2, int par3) {
        ((Buffer)this.uniformIntBuffer).position(0);
        if (this.uniformType >= 0) {
            this.uniformIntBuffer.put(0, par0);
        }

        if (this.uniformType >= 1) {
            this.uniformIntBuffer.put(1, par1);
        }

        if (this.uniformType >= 2) {
            this.uniformIntBuffer.put(2, par2);
        }

        if (this.uniformType >= 3) {
            this.uniformIntBuffer.put(3, par3);
        }

        this.markDirty();
    }

    public void set(float[] par0) {
        if (par0.length < this.uniformCount) {
            logger.warn(
                "Uniform.set called with a too-small value array (expected "
                    + this.uniformCount
                    + ", got "
                    + par0.length
                    + "). Ignoring."
            );
        } else {
            ((Buffer)this.uniformFloatBuffer).position(0);
            this.uniformFloatBuffer.put(par0);
            ((Buffer)this.uniformFloatBuffer).position(0);
            this.markDirty();
        }
    }

    public void set(
        float par0,
        float par1,
        float par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8,
        float par9,
        float par10,
        float par11,
        float par12,
        float par13,
        float par14,
        float par15
    ) {
        ((Buffer)this.uniformFloatBuffer).position(0);
        this.uniformFloatBuffer.put(0, par0);
        this.uniformFloatBuffer.put(1, par1);
        this.uniformFloatBuffer.put(2, par2);
        this.uniformFloatBuffer.put(3, par3);
        this.uniformFloatBuffer.put(4, par4);
        this.uniformFloatBuffer.put(5, par5);
        this.uniformFloatBuffer.put(6, par6);
        this.uniformFloatBuffer.put(7, par7);
        this.uniformFloatBuffer.put(8, par8);
        this.uniformFloatBuffer.put(9, par9);
        this.uniformFloatBuffer.put(10, par10);
        this.uniformFloatBuffer.put(11, par11);
        this.uniformFloatBuffer.put(12, par12);
        this.uniformFloatBuffer.put(13, par13);
        this.uniformFloatBuffer.put(14, par14);
        this.uniformFloatBuffer.put(15, par15);
        this.markDirty();
    }

    public void set(Matrix4f par0) {
        this.set(
            par0.m00,
            par0.m01,
            par0.m02,
            par0.m03,
            par0.m10,
            par0.m11,
            par0.m12,
            par0.m13,
            par0.m20,
            par0.m21,
            par0.m22,
            par0.m23,
            par0.m30,
            par0.m31,
            par0.m32,
            par0.m33
        );
    }

    public void upload() {
        if (!this.dirty) {
        }

        this.dirty = false;
        if (this.uniformType <= 3) {
            this.uploadInt();
        } else if (this.uniformType <= 7) {
            this.uploadFloat();
        } else {
            if (this.uniformType > 10) {
                logger.warn(
                    "Uniform.upload called, but type value (" + this.uniformType + ") is not a valid type. Ignoring."
                );
                return;
            }

            this.uploadFloatMatrix();
        }
    }

    private void uploadInt() {
        switch (this.uniformType) {
            case 0:
                OpenGlHelper.glUniform1(this.uniformLocation, this.uniformIntBuffer);
                break;
            case 1:
                OpenGlHelper.glUniform2(this.uniformLocation, this.uniformIntBuffer);
                break;
            case 2:
                OpenGlHelper.glUniform3(this.uniformLocation, this.uniformIntBuffer);
                break;
            case 3:
                OpenGlHelper.glUniform4(this.uniformLocation, this.uniformIntBuffer);
                break;
            default:
                logger.warn(
                    "Uniform.upload called, but count value ("
                        + this.uniformCount
                        + ") is  not in the range of 1 to 4. Ignoring."
                );
        }
    }

    private void uploadFloat() {
        switch (this.uniformType) {
            case 4:
                OpenGlHelper.glUniform1(this.uniformLocation, this.uniformFloatBuffer);
                break;
            case 5:
                OpenGlHelper.glUniform2(this.uniformLocation, this.uniformFloatBuffer);
                break;
            case 6:
                OpenGlHelper.glUniform3(this.uniformLocation, this.uniformFloatBuffer);
                break;
            case 7:
                OpenGlHelper.glUniform4(this.uniformLocation, this.uniformFloatBuffer);
                break;
            default:
                logger.warn(
                    "Uniform.upload called, but count value ("
                        + this.uniformCount
                        + ") is not in the range of 1 to 4. Ignoring."
                );
        }
    }

    private void uploadFloatMatrix() {
        switch (this.uniformType) {
            case 8:
                OpenGlHelper.glUniformMatrix2(this.uniformLocation, true, this.uniformFloatBuffer);
                break;
            case 9:
                OpenGlHelper.glUniformMatrix3(this.uniformLocation, true, this.uniformFloatBuffer);
                break;
            case 10:
                OpenGlHelper.glUniformMatrix4(this.uniformLocation, true, this.uniformFloatBuffer);
        }
    }
}
