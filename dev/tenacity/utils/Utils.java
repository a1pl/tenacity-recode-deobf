package dev.tenacity.utils;

import dev.tenacity.utils.font.CustomFont;
import dev.tenacity.utils.font.FontUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public interface Utils {
    Minecraft mc = Minecraft.getMinecraft();
    IFontRenderer fr = mc.fontRendererObj;
    Tessellator tessellator = Tessellator.getInstance();
    WorldRenderer worldrenderer = tessellator.getWorldRenderer();
    FontUtil.FontType tenacityFont = FontUtil.FontType.DUCKSANS;
    FontUtil.FontType iconFont = FontUtil.FontType.ICON;
    FontUtil.FontType neverloseFont = FontUtil.FontType.NEVERLOSE;
    FontUtil.FontType tahomaFont = FontUtil.FontType.TAHOMA;
    FontUtil.FontType rubikFont = FontUtil.FontType.RUBIK;
    CustomFont tenacityFont12 = tenacityFont.size(12);
    CustomFont tenacityFont14 = tenacityFont.size(14);
    CustomFont tenacityFont16 = tenacityFont.size(16);
    CustomFont tenacityFont18 = tenacityFont.size(18);
    CustomFont tenacityFont20 = tenacityFont.size(20);
    CustomFont tenacityFont22 = tenacityFont.size(22);
    CustomFont tenacityFont24 = tenacityFont.size(24);
    CustomFont tenacityFont26 = tenacityFont.size(26);
    CustomFont tenacityFont28 = tenacityFont.size(28);
    CustomFont tenacityFont32 = tenacityFont.size(32);
    CustomFont tenacityFont40 = tenacityFont.size(40);
    CustomFont tenacityFont80 = tenacityFont.size(80);
    CustomFont tenacityBoldFont14 = tenacityFont14.getBoldFont();
    CustomFont tenacityBoldFont16 = tenacityFont16.getBoldFont();
    CustomFont tenacityBoldFont18 = tenacityFont18.getBoldFont();
    CustomFont tenacityBoldFont20 = tenacityFont20.getBoldFont();
    CustomFont tenacityBoldFont22 = tenacityFont22.getBoldFont();
    CustomFont tenacityBoldFont24 = tenacityFont24.getBoldFont();
    CustomFont tenacityBoldFont26 = tenacityFont26.getBoldFont();
    CustomFont tenacityBoldFont28 = tenacityFont28.getBoldFont();
    CustomFont tenacityBoldFont32 = tenacityFont32.getBoldFont();
    CustomFont tenacityBoldFont40 = tenacityFont40.getBoldFont();
    CustomFont tenacityBoldFont80 = tenacityFont80.getBoldFont();
    CustomFont iconFont16 = iconFont.size(16);
    CustomFont iconFont20 = iconFont.size(20);
    CustomFont iconFont26 = iconFont.size(26);
    CustomFont iconFont35 = iconFont.size(35);
    CustomFont iconFont40 = iconFont.size(40);

    static void setMotion(double par0) {
        int var19 = 1834931696 ^ 1459343098 ^ 956512464;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 355540688) {
            var19 = 1264289415 ^ var19;
            Minecraft var2 = mc;
            EntityPlayerSP var5 = var2.thePlayer;
            double var8 = var5.motionX;
            double var3 = par0;
            double var10 = var8 * var3;
            var5.motionX = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1340943082) {
                var19 ^= 143562973;
                Minecraft var6 = mc;
                EntityPlayerSP var7 = var6.thePlayer;
                double var12 = var7.motionZ;
                double var16 = par0;
                double var14 = var12 * var16;
                var7.motionZ = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 194636802) {
                    var19 = 1591296230 ^ var19;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1340943082) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (983201144 ^ var19)) {
                    int var22 = 612489524 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 194636802
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (480843326 ^ var19)) {
                        var22 = 301353546 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -44831952
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1251978851 ^ var19)) {
                            var22 = 1375764672 ^ var19;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 355540688) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1724279640 ^ var19));

            int var10000 = 362147631 ^ var19;
            throw new IOException("double");
        }
    }


    static String hrjjdugiat(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var11 = Integer.toString(var3);
        byte[] var12 = var11.getBytes();
        byte[] var9 = var12;
        byte var13 = 0;
        int var10 = var13;

        while (true) {
            int var14 = var10;
            byte[] var4 = par0;
            int var18 = var4.length;
            if (var14 >= var18) {
                byte[] var5 = par0;
                Charset var6 = StandardCharsets.UTF_16;
                return new String(var5, var6);
            }

            byte[] var16 = par0;
            int var19 = var10;
            byte var21 = var16[var19];
            byte[] var27 = var9;
            int var7 = var10;
            byte[] var8 = var9;
            int var34 = var8.length;
            int var31 = var7 % var34;
            byte var28 = var27[var31];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var16[var19] = var23;
            byte[] var17 = par0;
            int var20 = var10;
            byte var24 = var17[var20];
            byte[] var29 = par1;
            int var32 = var10;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var30 = var29[var33];
            int var25 = var24 ^ var30;
            byte var26 = (byte)var25;
            var17[var20] = var26;
            var10++;
        }
    }

    private static byte[] m2426() {
        return new byte[]{
            45,
            69,
            20,
            34,
            81,
            28,
            33,
            23,
            73,
            90,
            108,
            104,
            117,
            30,
            41,
            11,
            45,
            126,
            84,
            74,
            36,
            106,
            125,
            112,
            19,
            43,
            49,
            30,
            9,
            46,
            23,
            91,
            112,
            16,
            68,
            95,
            43,
            30,
            1,
            35,
            81,
            42,
            98,
            5,
            28,
            87,
            10
        };
    }
}
