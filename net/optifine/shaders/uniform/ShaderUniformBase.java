package net.optifine.shaders.uniform;

import java.util.Arrays;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.ARBShaderObjects;

public abstract class ShaderUniformBase {
    private String name;
    private int program = 0;
    private int[] locations = new int[]{-1};
    private static final int LOCATION_UNDEFINED = -1;
    private static final int LOCATION_UNKNOWN = Integer.MIN_VALUE;

    public ShaderUniformBase(String par0) {
        this.name = par0;
    }

    public void setProgram(int par0) {
        if (this.program != par0) {
            this.program = par0;
            this.expandLocations();
            this.onProgramSet(par0);
        }
    }

    private void expandLocations() {
        if (this.program >= this.locations.length) {
            int[] var1 = new int[this.program * 2];
            Arrays.fill(var1, Integer.MIN_VALUE);
            System.arraycopy(this.locations, 0, var1, 0, this.locations.length);
            this.locations = var1;
        }
    }

    protected abstract void onProgramSet(int par0);

    public String getName() {
        return this.name;
    }

    public int getProgram() {
        return this.program;
    }

    public int getLocation() {
        if (this.program <= 0) {
            return -1;
        }

        int var1 = this.locations[this.program];
        if (var1 == Integer.MIN_VALUE) {
            var1 = ARBShaderObjects.glGetUniformLocationARB(this.program, this.name);
            this.locations[this.program] = var1;
        }

        return var1;
    }

    public boolean isDefined() {
        return this.getLocation() >= 0;
    }

    public void disable() {
        this.locations[this.program] = -1;
    }

    public void reset() {
        this.program = 0;
        this.locations = new int[]{-1};
        this.resetValue();
    }

    protected abstract void resetValue();

    protected void checkGLError() {
        if (Shaders.checkGLError(this.name) != 0) {
            this.disable();
        }
    }

    @Override
    public String toString() {
        return this.name;
    }
}
