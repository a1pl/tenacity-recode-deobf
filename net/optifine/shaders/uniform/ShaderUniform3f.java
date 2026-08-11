package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform3f extends ShaderUniformBase {
    private float[][] programValues;
    private static final float VALUE_UNKNOWN = -Float.MAX_VALUE;

    public ShaderUniform3f(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(float par0, float par1, float par2) {
        int var4 = this.getProgram();
        float[] var5 = this.programValues[var4];
        if (var5[0] != par0 || var5[1] != par1 || var5[2] != par2) {
            var5[0] = par0;
            var5[1] = par1;
            var5[2] = par2;
            int var6 = this.getLocation();
            if (var6 >= 0) {
                ARBShaderObjects.glUniform3fARB(var6, par0, par1, par2);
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
            this.programValues[par0] = new float[]{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new float[][]{{-Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE}};
    }
}
