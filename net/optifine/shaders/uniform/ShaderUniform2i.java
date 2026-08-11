package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform2i extends ShaderUniformBase {
    private int[][] programValues;
    private static final int VALUE_UNKNOWN = Integer.MIN_VALUE;

    public ShaderUniform2i(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(int par0, int par1) {
        int var3 = this.getProgram();
        int[] var4 = this.programValues[var3];
        if (var4[0] != par0 || var4[1] != par1) {
            var4[0] = par0;
            var4[1] = par1;
            int var5 = this.getLocation();
            if (var5 >= 0) {
                ARBShaderObjects.glUniform2iARB(var5, par0, par1);
                this.checkGLError();
            }
        }
    }

    public int[] getValue() {
        int var1 = this.getProgram();
        return this.programValues[var1];
    }

    @Override
    protected void onProgramSet(int par0) {
        if (par0 >= this.programValues.length) {
            int[][] var2 = this.programValues;
            int[][] var3 = new int[par0 + 10][];
            System.arraycopy(var2, 0, var3, 0, var2.length);
            this.programValues = var3;
        }

        if (this.programValues[par0] == null) {
            this.programValues[par0] = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE}};
    }
}
