package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform1i extends ShaderUniformBase {
    private int[] programValues;
    private static final int VALUE_UNKNOWN = Integer.MIN_VALUE;

    public ShaderUniform1i(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(int par0) {
        int var2 = this.getProgram();
        int var3 = this.programValues[var2];
        if (par0 != var3) {
            this.programValues[var2] = par0;
            int var4 = this.getLocation();
            if (var4 >= 0) {
                ARBShaderObjects.glUniform1iARB(var4, par0);
                this.checkGLError();
            }
        }
    }

    public int getValue() {
        int var1 = this.getProgram();
        return this.programValues[var1];
    }

    @Override
    protected void onProgramSet(int par0) {
        if (par0 >= this.programValues.length) {
            int[] var2 = this.programValues;
            int[] var3 = new int[par0 + 10];
            System.arraycopy(var2, 0, var3, 0, var2.length);

            for (int var4 = var2.length; var4 < var3.length; var4++) {
                var3[var4] = Integer.MIN_VALUE;
            }

            this.programValues = var3;
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new int[]{Integer.MIN_VALUE};
    }
}
