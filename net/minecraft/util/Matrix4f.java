package net.minecraft.util;

public class Matrix4f extends org.lwjglx.util.vector.Matrix4f {
    public Matrix4f(float[] par0) {
        this.m00 = par0[0];
        this.m01 = par0[1];
        this.m02 = par0[2];
        this.m03 = par0[3];
        this.m10 = par0[4];
        this.m11 = par0[5];
        this.m12 = par0[6];
        this.m13 = par0[7];
        this.m20 = par0[8];
        this.m21 = par0[9];
        this.m22 = par0[10];
        this.m23 = par0[11];
        this.m30 = par0[12];
        this.m31 = par0[13];
        this.m32 = par0[14];
        this.m33 = par0[15];
    }

    public Matrix4f() {
        this.m00 = this.m01 = this.m02 = this.m03 = this.m10 = this.m11 = this.m12 = this.m13 = this.m20 = this.m21 = this.m22 = this.m23 = this.m30 = this.m31 = this.m32 = this.m33 = 0.0F;
    }
}
