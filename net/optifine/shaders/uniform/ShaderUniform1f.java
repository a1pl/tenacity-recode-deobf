package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform1f extends ShaderUniformBase {
    private float[] programValues;
    private static final float VALUE_UNKNOWN = -Float.MAX_VALUE;

    public ShaderUniform1f(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(float par0) {
        int var2 = this.getProgram();
        float var3 = this.programValues[var2];
        if (par0 != var3) {
            this.programValues[var2] = par0;
            int var4 = this.getLocation();
            if (var4 >= 0) {
                ARBShaderObjects.glUniform1fARB(var4, par0);
                this.checkGLError();
            }
        }
    }

    public float getValue() {
        int var1 = this.getProgram();
        return this.programValues[var1];
    }

    @Override
    protected void onProgramSet(int par0) {
        if (par0 >= this.programValues.length) {
            float[] var2 = this.programValues;
            float[] var3 = new float[par0 + 10];
            System.arraycopy(var2, 0, var3, 0, var2.length);

            for (int var4 = var2.length; var4 < var3.length; var4++) {
                var3[var4] = -Float.MAX_VALUE;
            }

            this.programValues = var3;
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new float[]{-Float.MAX_VALUE};
    }
}
