package net.optifine.shaders.uniform;

import java.nio.FloatBuffer;
import org.lwjgl.opengl.ARBShaderObjects;

public class ShaderUniformM4 extends ShaderUniformBase {
    private boolean transpose;
    private FloatBuffer matrix;

    public ShaderUniformM4(String par0) {
        super(par0);
    }

    public void setValue(boolean par0, FloatBuffer par1) {
        this.transpose = par0;
        this.matrix = par1;
        int var3 = this.getLocation();
        if (var3 >= 0) {
            ARBShaderObjects.glUniformMatrix4ARB(var3, par0, par1);
            this.checkGLError();
        }
    }

    public float getValue(int par0, int par1) {
        if (this.matrix == null) {
            return 0.0F;
        }

        int var3 = this.transpose ? par1 * 4 + par0 : par0 * 4 + par1;
        return this.matrix.get(var3);
    }

    @Override
    protected void onProgramSet(int par0) {
    }

    @Override
    protected void resetValue() {
        this.matrix = null;
    }
}
