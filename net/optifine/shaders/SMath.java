package net.optifine.shaders;

import java.nio.FloatBuffer;
import java.util.Arrays;

public class SMath {
    static void multiplyMat4xMat4(float[] par0, float[] par1, float[] par2) {
        for (int var3 = 0; var3 < 4; var3++) {
            for (int var4 = 0; var4 < 4; var4++) {
                par0[4 * var3 + var4] = par1[4 * var3 + 0] * par2[0 + var4]
                    + par1[4 * var3 + 1] * par2[4 + var4]
                    + par1[4 * var3 + 2] * par2[8 + var4]
                    + par1[4 * var3 + 3] * par2[12 + var4];
            }
        }
    }

    static void multiplyMat4xVec4(float[] par0, float[] par1, float[] par2) {
        par0[0] = par1[0] * par2[0] + par1[4] * par2[1] + par1[8] * par2[2] + par1[12] * par2[3];
        par0[1] = par1[1] * par2[0] + par1[5] * par2[1] + par1[9] * par2[2] + par1[13] * par2[3];
        par0[2] = par1[2] * par2[0] + par1[6] * par2[1] + par1[10] * par2[2] + par1[14] * par2[3];
        par0[3] = par1[3] * par2[0] + par1[7] * par2[1] + par1[11] * par2[2] + par1[15] * par2[3];
    }

    static void invertMat4(float[] par0, float[] par1) {
        par0[0] = par1[5] * par1[10] * par1[15]
            - par1[5] * par1[11] * par1[14]
            - par1[9] * par1[6] * par1[15]
            + par1[9] * par1[7] * par1[14]
            + par1[13] * par1[6] * par1[11]
            - par1[13] * par1[7] * par1[10];
        par0[1] = -par1[1] * par1[10] * par1[15]
            + par1[1] * par1[11] * par1[14]
            + par1[9] * par1[2] * par1[15]
            - par1[9] * par1[3] * par1[14]
            - par1[13] * par1[2] * par1[11]
            + par1[13] * par1[3] * par1[10];
        par0[2] = par1[1] * par1[6] * par1[15]
            - par1[1] * par1[7] * par1[14]
            - par1[5] * par1[2] * par1[15]
            + par1[5] * par1[3] * par1[14]
            + par1[13] * par1[2] * par1[7]
            - par1[13] * par1[3] * par1[6];
        par0[3] = -par1[1] * par1[6] * par1[11]
            + par1[1] * par1[7] * par1[10]
            + par1[5] * par1[2] * par1[11]
            - par1[5] * par1[3] * par1[10]
            - par1[9] * par1[2] * par1[7]
            + par1[9] * par1[3] * par1[6];
        par0[4] = -par1[4] * par1[10] * par1[15]
            + par1[4] * par1[11] * par1[14]
            + par1[8] * par1[6] * par1[15]
            - par1[8] * par1[7] * par1[14]
            - par1[12] * par1[6] * par1[11]
            + par1[12] * par1[7] * par1[10];
        par0[5] = par1[0] * par1[10] * par1[15]
            - par1[0] * par1[11] * par1[14]
            - par1[8] * par1[2] * par1[15]
            + par1[8] * par1[3] * par1[14]
            + par1[12] * par1[2] * par1[11]
            - par1[12] * par1[3] * par1[10];
        par0[6] = -par1[0] * par1[6] * par1[15]
            + par1[0] * par1[7] * par1[14]
            + par1[4] * par1[2] * par1[15]
            - par1[4] * par1[3] * par1[14]
            - par1[12] * par1[2] * par1[7]
            + par1[12] * par1[3] * par1[6];
        par0[7] = par1[0] * par1[6] * par1[11]
            - par1[0] * par1[7] * par1[10]
            - par1[4] * par1[2] * par1[11]
            + par1[4] * par1[3] * par1[10]
            + par1[8] * par1[2] * par1[7]
            - par1[8] * par1[3] * par1[6];
        par0[8] = par1[4] * par1[9] * par1[15]
            - par1[4] * par1[11] * par1[13]
            - par1[8] * par1[5] * par1[15]
            + par1[8] * par1[7] * par1[13]
            + par1[12] * par1[5] * par1[11]
            - par1[12] * par1[7] * par1[9];
        par0[9] = -par1[0] * par1[9] * par1[15]
            + par1[0] * par1[11] * par1[13]
            + par1[8] * par1[1] * par1[15]
            - par1[8] * par1[3] * par1[13]
            - par1[12] * par1[1] * par1[11]
            + par1[12] * par1[3] * par1[9];
        par0[10] = par1[0] * par1[5] * par1[15]
            - par1[0] * par1[7] * par1[13]
            - par1[4] * par1[1] * par1[15]
            + par1[4] * par1[3] * par1[13]
            + par1[12] * par1[1] * par1[7]
            - par1[12] * par1[3] * par1[5];
        par0[11] = -par1[0] * par1[5] * par1[11]
            + par1[0] * par1[7] * par1[9]
            + par1[4] * par1[1] * par1[11]
            - par1[4] * par1[3] * par1[9]
            - par1[8] * par1[1] * par1[7]
            + par1[8] * par1[3] * par1[5];
        par0[12] = -par1[4] * par1[9] * par1[14]
            + par1[4] * par1[10] * par1[13]
            + par1[8] * par1[5] * par1[14]
            - par1[8] * par1[6] * par1[13]
            - par1[12] * par1[5] * par1[10]
            + par1[12] * par1[6] * par1[9];
        par0[13] = par1[0] * par1[9] * par1[14]
            - par1[0] * par1[10] * par1[13]
            - par1[8] * par1[1] * par1[14]
            + par1[8] * par1[2] * par1[13]
            + par1[12] * par1[1] * par1[10]
            - par1[12] * par1[2] * par1[9];
        par0[14] = -par1[0] * par1[5] * par1[14]
            + par1[0] * par1[6] * par1[13]
            + par1[4] * par1[1] * par1[14]
            - par1[4] * par1[2] * par1[13]
            - par1[12] * par1[1] * par1[6]
            + par1[12] * par1[2] * par1[5];
        par0[15] = par1[0] * par1[5] * par1[10]
            - par1[0] * par1[6] * par1[9]
            - par1[4] * par1[1] * par1[10]
            + par1[4] * par1[2] * par1[9]
            + par1[8] * par1[1] * par1[6]
            - par1[8] * par1[2] * par1[5];
        float var2 = par1[0] * par0[0] + par1[1] * par0[4] + par1[2] * par0[8] + par1[3] * par0[12];
        if (var2 != 0.0) {
            for (int var3 = 0; var3 < 16; var3++) {
                par0[var3] /= var2;
            }
        } else {
            Arrays.fill(par0, 0.0F);
        }
    }

    static void invertMat4FBFA(FloatBuffer par0, FloatBuffer par1, float[] par2, float[] par3) {
        par1.get(par3);
        invertMat4(par2, par3);
        par0.put(par2);
    }
}
