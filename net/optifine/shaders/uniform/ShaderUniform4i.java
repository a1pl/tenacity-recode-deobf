package net.optifine.shaders.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniform4i extends ShaderUniformBase {
    private int[][] programValues;
    private static final int VALUE_UNKNOWN = Integer.MIN_VALUE;

    public ShaderUniform4i(String par0) {
        super(par0);
        this.resetValue();
    }

    public void setValue(int par0, int par1, int par2, int par3) {
        int var5 = this.getProgram();
        int[] var6 = this.programValues[var5];
        if (var6[0] != par0 || var6[1] != par1 || var6[2] != par2 || var6[3] != par3) {
            var6[0] = par0;
            var6[1] = par1;
            var6[2] = par2;
            var6[3] = par3;
            int var7 = this.getLocation();
            if (var7 >= 0) {
                ARBShaderObjects.glUniform4iARB(var7, par0, par1, par2, par3);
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
            this.programValues[par0] = new int[]{
                Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE
            };
        }
    }

    @Override
    protected void resetValue() {
        this.programValues = new int[][]{{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}};
    }
}
