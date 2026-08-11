package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform2f extends ShaderUniformBase {
    private float[][] programValues;
    private static final float VALUE_UNKNOWN = -Float.MAX_VALUE;

    public ShaderUniform2f(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(float par0, float par1) {
        int var3 = this.getProgram();
        float[] var4 = this.programValues[var3];
        if (var4[0] != par0 || var4[1] != par1) {
            var4[0] = par0;
            var4[1] = par1;
            int var5 = this.getLocation();
            if (var5 >= 0) {
                ARBShaderObjects.glUniform2fARB(var5, par0, par1);
                this.checkGLError();
            }
        }
    }

    public float[] getValue() {
        int var1 = this.getProgram();
        return this.programValues[var1];
    }

    @Override
    protected void onProgramSet(int par0) {
        if (par0 >= this.programValues.length) {
            float[][] var2 = this.programValues;
            float[][] var3 = new float[par0 + 10][];
            System.arraycopy(var2, 0, var3, 0, var2.length);
            this.programValues = var3;
        }

        if (this.programValues[par0] == null) {
            this.programValues[par0] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE};
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE}};
    }
}
