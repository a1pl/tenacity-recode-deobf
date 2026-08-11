package net.optifine.shaders;

import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.util.MathHelper;

public class ClippingHelperShadow extends ClippingHelper {
    private static ClippingHelperShadow instance = new ClippingHelperShadow();
    float[] frustumTest = new float[6];
    float[][] shadowClipPlanes = new float[10][4];
    int shadowClipPlaneCount;
    float[] matInvMP = new float[16];
    float[] vecIntersection = new float[4];

    @Override
    public boolean isBoxInFrustum(double par0, double par1, double par2, double par3, double par4, double par5) {
        for (int var13 = 0; var13 < this.shadowClipPlaneCount; var13++) {
            float[] var14 = this.shadowClipPlanes[var13];
            if (this.dot4(var14, par0, par2, par4) <= 0.0
                && this.dot4(var14, par3, par2, par4) <= 0.0
                && this.dot4(var14, par0, par4, par4) <= 0.0
                && this.dot4(var14, par3, par4, par4) <= 0.0
                && this.dot4(var14, par0, par2, par5) <= 0.0
                && this.dot4(var14, par3, par2, par5) <= 0.0
                && this.dot4(var14, par0, par4, par5) <= 0.0
                && this.dot4(var14, par3, par4, par5) <= 0.0) {
                return false;
            }
        }

        return true;
    }

    private double dot4(float[] par0, double par1, double par2, double par3) {
        return par0[0] * par1 + par0[1] * par3 + par0[2] * par3 + par0[3];
    }

    private double dot3(float[] par0, float[] par1) {
        return (double)par0[0] * par1[0] + (double)par0[1] * par1[1] + (double)par0[2] * par1[2];
    }

    public static ClippingHelper getInstance() {
        instance.init();
        return instance;
    }

    private void normalizePlane(float[] par0) {
        float var2 = MathHelper.sqrt_float(par0[0] * par0[0] + par0[1] * par0[1] + par0[2] * par0[2]);
        par0[0] /= var2;
        par0[1] /= var2;
        par0[2] /= var2;
        par0[3] /= var2;
    }

    private void normalize3(float[] par0) {
        float var2 = MathHelper.sqrt_float(par0[0] * par0[0] + par0[1] * par0[1] + par0[2] * par0[2]);
        if (var2 == 0.0F) {
            var2 = 1.0F;
        }

        par0[0] /= var2;
        par0[1] /= var2;
        par0[2] /= var2;
    }

    private void assignPlane(float[] par0, float par1, float par2, float par3, float par4) {
        float var6 = (float)Math.sqrt(par1 * par1 + par2 * par2 + par3 * par3);
        par0[0] = par1 / var6;
        par0[1] = par2 / var6;
        par0[2] = par3 / var6;
        par0[3] = par4 / var6;
    }

    private void copyPlane(float[] par0, float[] par1) {
        par0[0] = par1[0];
        par0[1] = par1[1];
        par0[2] = par1[2];
        par0[3] = par1[3];
    }

    private void cross3(float[] par0, float[] par1, float[] par2) {
        par0[0] = par1[1] * par2[2] - par1[2] * par2[1];
        par0[1] = par1[2] * par2[0] - par1[0] * par2[2];
        par0[2] = par1[0] * par2[1] - par1[1] * par2[0];
    }

    private void addShadowClipPlane(float[] par0) {
        this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], par0);
    }

    private float length(float par0, float par1, float par2) {
        return (float)Math.sqrt(par0 * par0 + par1 * par1 + par2 * par2);
    }

    private float distance(float par0, float par1, float par2, float par3, float par4, float par5) {
        return this.length(par0 - par3, par1 - par4, par2 - par5);
    }

    private void makeShadowPlane(float[] par0, float[] par1, float[] par2, float[] par3) {
        this.cross3(this.vecIntersection, par1, par2);
        this.cross3(par0, this.vecIntersection, par3);
        this.normalize3(par0);
        float var5 = (float)this.dot3(par1, par2);
        float var6 = (float)this.dot3(par0, par2);
        float var7 = this.distance(par0[0], par0[1], par0[2], par2[0] * var6, par2[1] * var6, par2[2] * var6);
        float var8 = this.distance(par1[0], par1[1], par1[2], par2[0] * var5, par2[1] * var5, par2[2] * var5);
        float var9 = var7 / var8;
        float var10 = (float)this.dot3(par0, par1);
        float var11 = this.distance(par0[0], par0[1], par0[2], par1[0] * var10, par1[1] * var10, par1[2] * var10);
        float var12 = this.distance(par2[0], par2[1], par2[2], par1[0] * var5, par1[1] * var5, par1[2] * var5);
        float var13 = var11 / var12;
        par0[3] = par1[3] * var9 + par2[3] * var13;
    }

    public void init() {
        float[] var1 = this.projectionMatrix;
        float[] var2 = this.modelviewMatrix;
        float[] var3 = this.clippingMatrix;
        System.arraycopy(Shaders.faProjection, 0, var1, 0, 16);
        System.arraycopy(Shaders.faModelView, 0, var2, 0, 16);
        SMath.multiplyMat4xMat4(var3, var2, var1);
        this.assignPlane(this.frustum[0], var3[3] - var3[0], var3[7] - var3[4], var3[11] - var3[8], var3[15] - var3[12]);
        this.assignPlane(this.frustum[1], var3[3] + var3[0], var3[7] + var3[4], var3[11] + var3[8], var3[15] + var3[12]);
        this.assignPlane(this.frustum[2], var3[3] + var3[1], var3[7] + var3[5], var3[11] + var3[9], var3[15] + var3[13]);
        this.assignPlane(this.frustum[3], var3[3] - var3[1], var3[7] - var3[5], var3[11] - var3[9], var3[15] - var3[13]);
        this.assignPlane(
            this.frustum[4], var3[3] - var3[2], var3[7] - var3[6], var3[11] - var3[10], var3[15] - var3[14]
        );
        this.assignPlane(
            this.frustum[5], var3[3] + var3[2], var3[7] + var3[6], var3[11] + var3[10], var3[15] + var3[14]
        );
        float[] var4 = Shaders.shadowLightPositionVector;
        float var5 = (float)this.dot3(this.frustum[0], var4);
        float var6 = (float)this.dot3(this.frustum[1], var4);
        float var7 = (float)this.dot3(this.frustum[2], var4);
        float var8 = (float)this.dot3(this.frustum[3], var4);
        float var9 = (float)this.dot3(this.frustum[4], var4);
        float var10 = (float)this.dot3(this.frustum[5], var4);
        this.shadowClipPlaneCount = 0;
        if (var5 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0]);
            if (var5 > 0.0F) {
                if (var7 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[2], var4
                    );
                }

                if (var8 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[3], var4
                    );
                }

                if (var9 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[4], var4
                    );
                }

                if (var10 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[5], var4
                    );
                }
            }
        }

        if (var6 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1]);
            if (var6 > 0.0F) {
                if (var7 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[2], var4
                    );
                }

                if (var8 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[3], var4
                    );
                }

                if (var9 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[4], var4
                    );
                }

                if (var10 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[5], var4
                    );
                }
            }
        }

        if (var7 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2]);
            if (var7 > 0.0F) {
                if (var5 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[0], var4
                    );
                }

                if (var6 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[1], var4
                    );
                }

                if (var9 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[4], var4
                    );
                }

                if (var10 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[5], var4
                    );
                }
            }
        }

        if (var8 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3]);
            if (var8 > 0.0F) {
                if (var5 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[0], var4
                    );
                }

                if (var6 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[1], var4
                    );
                }

                if (var9 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[4], var4
                    );
                }

                if (var10 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[5], var4
                    );
                }
            }
        }

        if (var9 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4]);
            if (var9 > 0.0F) {
                if (var5 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[0], var4
                    );
                }

                if (var6 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[1], var4
                    );
                }

                if (var7 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[2], var4
                    );
                }

                if (var8 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[3], var4
                    );
                }
            }
        }

        if (var10 >= 0.0F) {
            this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5]);
            if (var10 > 0.0F) {
                if (var5 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[0], var4
                    );
                }

                if (var6 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[1], var4
                    );
                }

                if (var7 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[2], var4
                    );
                }

                if (var8 < 0.0F) {
                    this.makeShadowPlane(
                        this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[3], var4
                    );
                }
            }
        }
    }
}
