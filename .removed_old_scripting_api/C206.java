package dev.tenacity;


import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.settings.impl.BooleanSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import jdk.nashorn.api.scripting.JSObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Timer;
import org.lwjgl.opengl.GL11;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C206 implements C389 {
    private static int f1240;
    private transient int f1241;
    private static String f1242 = ByteBuffer.wrap(m1066()).asCharBuffer().toString();
    private static String[] f1243 = new String[17];

    public C206() {
        int var4 = 1643369094 ^ 293925286;
        C206 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();
        var4 = m1067(var4, 1842991465);
        var4 = 1694990197 ^ 2070658363 ^ Integer.parseInt("63057927");
        this.f1241 = 1244154319 ^ f1240;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 159574211:
                    var4 = 405924252 ^ var4;
                case 638141456:
                    return;
                case 260126938:
                    break;
                case 476322867:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    private C410 m1064() {
        int var7 = 484949430 ^ 1293634622 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1571467800) {
            var7 ^= 212111985;
            BooleanSetting var1 = HUDMod.customFont;
            byte var2 = var1.isEnabled();
            if (var2 == (418266060 ^ var7)) {
                var7 = m1067(var7, 1636161114);
                Minecraft var3 = mc;
                IFontRenderer var18 = var3.fontRendererObj;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -882938701) {
                    var7 = 933042398 ^ var7;
                    return var18;
                }
            } else if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -948838816) {
                var7 = 1297936352 ^ var7;
                C215 var4 = tenacityFont20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1382637214) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1382637214) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1107665692 ^ var7));

                    int var12 = 1892648774 ^ var7;
                    throw new IOException("double");
                }

                label97:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                        case 101330599:
                            var7 ^= 65086866;
                        case 616322782:
                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7) != 121827891) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var8) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7)) {
                                    case -1843291991:
                                        var7 = 1176195566 ^ var7;
                                        break;
                                    case -1298166286:
                                        var7 = m1067(var7, 571249477);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1560602661) {
                                var7 = m1067(var7, 984192947);
                                return var4;
                            }
                            break label97;
                        case 1046600045:
                            break;
                        case 1539539048:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 2008525378) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1803486175 ^ var7));

                            int var10000 = 214076128 ^ var7;
                            throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1571467800) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (618074022 ^ var7)) {
                int var13 = 1072173197 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -948838816
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (452116610 ^ var7)) {
                    var13 = 1731512538 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1560602661
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (562507129 ^ var7)) {
                        var13 = 699165542 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1843291991
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1421847599 ^ var7)) {
                            var13 = 1064220779 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -882938701
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (287224872 ^ var7)) {
                                var13 = 2005590404 ^ var7;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public void drawBoundingBox(EntityLivingBase par0, Color par1) {
        int var12 = 1762662370 ^ 646302080 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1360802488) {
            var12 ^= 1105596736;
            EntityLivingBase var3 = par0;
            Color var4 = par1;
            Color var5 = par1;
            int var7 = var5.getAlpha();
            float var8 = var7;
            float var6 = 255.0F;
            float var9 = var8 / var6;
            C335.renderBoundingBox(var3, var4, var9);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1579989178) {
                var12 = 1200893923 ^ var12;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1579989178) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2087004543 ^ var12)) {
                int var10000 = 790103784 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1360802488
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2120801386 ^ var12)) {
                    var10000 = 1045269414 ^ var12;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C267 createFramebuffer() {
        int var4 = 891523612 ^ 559961236 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1884490262) {
            var4 = 1070769970 ^ var4;
            return new C267();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1899613307) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (712612329 ^ var4)) {
                int var10000 = 1689496154 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1884490262
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1902641966 ^ var4)) {
                    var10000 = 518346585 ^ var4;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C459 newContinualAnimation() {
        int var4 = 422504070 ^ 33367381 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -349380814) {
            var4 = 1556176405 ^ var4;
            return new C459();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 220606360) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (830968573 ^ var4)) {
                int var10000 = 2045893902 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -349380814
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1165338838 ^ var4)) {
                    var10000 = 153408522 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Color applyOpacity(Color par0, float par1) {
        int var8 = 716142568 ^ 1135216427 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1704544177) {
            var8 = 1810313907 ^ var8;
            Color var3 = par0;
            float var4 = par1;
            return C132.applyOpacity(var3, var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 983618090) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (325908821 ^ var8)) {
                int var10000 = 1754133645 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1704544177
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1350565490 ^ var8)) {
                    var10000 = 801265873 ^ var8;
                    throw new RuntimeException();
                }
            }
        }
    }

    public Color interpolateColors(Color par0, Color par1, float par2) {
        int var10 = 1965562940 ^ 1116866123 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1872621037) {
            var10 = 735303692 ^ var10;
            Color var4 = par0;
            Color var5 = par1;
            float var6 = par2;
            return C132.interpolateColorC(var4, var5, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1872621037) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (959882 ^ var10)) {
                int var10000 = 1714729484 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -822291854
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1990543884 ^ var10)) {
                    var10000 = 196458244 ^ var10;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void drawGradientRect(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Color par7, Color par8
    ) {
        int var21 = 1675288116 ^ 1575856910 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -603363205) {
            var21 ^= 25297331;
            float var10 = par0;
            float var11 = par1;
            float var12 = par2;
            float var13 = par3;
            float var14 = par4;
            Color var15 = par5;
            Color var16 = par6;
            Color var17 = par7;
            Color var18 = par8;
            C478.drawGradient(var10, var11, var12, var13, var14, var15, var16, var17, var18);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -803641885) {
                var21 = 1861754121 ^ var21;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1478914648) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1659586466 ^ var21)) {
                int var10000 = 418783800 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -803641885
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (285349558 ^ var21)) {
                    var10000 = 82617433 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -603363205
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1530400361 ^ var21)) {
                        var10000 = 1820679063 ^ var21;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void drawGradientRectHorizontal(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        int var17 = 638507390 ^ 1002717257 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1008334830) {
            var17 = 1797756394 ^ var17;
            float var8 = par0;
            float var9 = par1;
            float var10 = par2;
            float var11 = par3;
            float var12 = par4;
            Color var13 = par5;
            Color var14 = par6;
            C478.drawGradientLR(var8, var9, var10, var11, var12, var13, var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1696946367) {
                var17 = 1738145390 ^ var17;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1696946367) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1887599472 ^ var17));

                int var21 = 1890903339 ^ var17;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1508551630) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2015083578 ^ var17)) {
                    int var10000 = 1543212994 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1008334830
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1754377682 ^ var17)) {
                        var10000 = 462950300 ^ var17;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void drawGradientRectVertical(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        int var17 = 1031841957 ^ 561528602 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -898204590) {
            var17 ^= 1928103189;
            float var8 = par0;
            float var9 = par1;
            float var10 = par2;
            float var11 = par3;
            float var12 = par4;
            Color var13 = par5;
            Color var14 = par6;
            C478.drawGradientTB(var8, var9, var10, var11, var12, var13, var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1561482489) {
                var17 = 1591453047 ^ var17;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1561482489) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2088354057 ^ var17)) {
                int var10000 = 1859561089 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -898204590
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (275301311 ^ var17)) {
                    var10000 = 788173325 ^ var17;
                    throw new IOException();
                }
            }
        }
    }

    public void applyGradient(
        float par0,
        float par1,
        float par2,
        float par3,
        float par4,
        Color par5,
        Color par6,
        Color par7,
        Color par8,
        JSObject par9
    ) {
        int var24 = 1310981771 ^ 749742173 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 959215385) {
            var24 = 1943988970 ^ var24;
            float var11 = par0;
            float var12 = par1;
            float var13 = par2;
            float var14 = par3;
            float var15 = par4;
            Color var16 = par5;
            Color var17 = par6;
            Color var18 = par7;
            Color var19 = par8;
            JSObject var20 = par9;
            Runnable var21 = () -> {
                int var8 = 635806884 ^ 749292040 ^ 262017530;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 915929776) {
                    var8 = 1574301342 ^ var8;
                    JSObject var1 = var20;
                    Object var2 = null;
                    byte var3 = (byte)(1527189960 ^ var8);
                    Object[] var5 = new Object[var3];
                    Object var4 = var1.call(var2, var5);
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 915929776) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1957787952 ^ var8)) {
                            int var10000x = 1303473459 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -667382206
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (750970534 ^ var8)) {
                                var10000x = 47064580 ^ var8;
                                throw new IOException();
                            }
                        }
                    }
                }
            };
            C478.applyGradient(var11, var12, var13, var14, var15, var16, var17, var18, var19, var21);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1478811574) {
                var24 = 1969054950 ^ var24;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1478811574) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (142317217 ^ var24));

                int var28 = 1963024901 ^ var24;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 221251449) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (2064370291 ^ var24)) {
                    int var10000 = 1281970278 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 959215385
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1904797669 ^ var24)) {
                        var10000 = 242245182 ^ var24;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void drawGradientRoundedRect(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6, Color par7, Color par8
    ) {
        int var21 = 1312740876 ^ 1741623474 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1648161883) {
            var21 = 519109046 ^ var21;
            float var10 = par0;
            float var11 = par1;
            float var12 = par2;
            float var13 = par3;
            float var14 = par4;
            Color var15 = par5;
            Color var16 = par6;
            Color var17 = par7;
            Color var18 = par8;
            C441.drawGradientRound(var10, var11, var12, var13, var14, var15, var16, var17, var18);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1782892053) {
                var21 = 1058247152 ^ var21;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1782892053) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (603705206 ^ var21));

                int var25 = 1949730406 ^ var21;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1831319146) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (977308085 ^ var21)) {
                    int var10000 = 744136409 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1648161883
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (674933526 ^ var21)) {
                        var10000 = 906876152 ^ var21;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void drawGradientRoundHorizontal(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        int var17 = 249905131 ^ 1998625407 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -476058359) {
            var17 ^= 1932426288;
            float var8 = par0;
            float var9 = par1;
            float var10 = par2;
            float var11 = par3;
            float var12 = par4;
            Color var13 = par5;
            Color var14 = par6;
            C441.drawGradientHorizontal(var8, var9, var10, var11, var12, var13, var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2062290058) {
                var17 = 919367269 ^ var17;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -863010909) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1811814077 ^ var17)) {
                int var10000 = 1009403398 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -476058359
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1713874033 ^ var17)) {
                    var10000 = 1421676434 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2062290058
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1335892567 ^ var17)) {
                        var10000 = 2049269717 ^ var17;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void drawGradientRoundVertical(
        float par0, float par1, float par2, float par3, float par4, Color par5, Color par6
    ) {
        int var17 = 1015337969 ^ 519758202 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1044600307) {
            var17 ^= 412571347;
            float var8 = par0;
            float var9 = par1;
            float var10 = par2;
            float var11 = par3;
            float var12 = par4;
            Color var13 = par5;
            Color var14 = par6;
            C441.drawGradientVertical(var8, var9, var10, var11, var12, var13, var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -84286613) {
                var17 = 1701881150 ^ var17;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -780350824) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1240455540 ^ var17)) {
                int var10000 = 1162213255 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -84286613
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (886770495 ^ var17)) {
                    var10000 = 1148253730 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1044600307
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (438573906 ^ var17)) {
                        var10000 = 1380839651 ^ var17;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void drawRoundedRect(float par0, float par1, float par2, float par3, float par4, Color par5) {
        int var15 = 1086469568 ^ 46036164 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1045481864) {
            var15 ^= 1283540895;
            float var7 = par0;
            float var8 = par1;
            float var9 = par2;
            float var10 = par3;
            float var11 = par4;
            Color var12 = par5;
            C441.drawRound(var7, var8, var9, var10, var11, var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1515910514) {
                var15 = 1490585807 ^ var15;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1515910514) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (45725213 ^ var15)) {
                int var10000 = 1785163221 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1045481864
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1824188852 ^ var15)) {
                    var10000 = 1805071709 ^ var15;
                    throw new IOException();
                }
            }
        }
    }

    public void drawRect(float par0, float par1, float par2, float par3, Color par4) {
        int var22 = 2115827837 ^ 1578705915 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 765205915) {
            var22 ^= 1684739517;
            float var6 = par0;
            double var11 = var6;
            float var7 = par1;
            double var13 = var7;
            float var8 = par2;
            double var15 = var8;
            float var9 = par3;
            double var17 = var9;
            Color var10 = par4;
            int var19 = var10.getRGB();
            Gui.drawRect2(var11, var13, var15, var17, var19);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 247771248) {
                var22 = 1322633194 ^ var22;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 765205915) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (966923330 ^ var22)) {
                int var10000 = 832093159 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2020249378
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (163849186 ^ var22)) {
                    var10000 = 677076918 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 247771248
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1950742036 ^ var22)) {
                        var10000 = 1277818961 ^ var22;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void renderItem(int par0, int par1, int par2) {
        int var18 = 2067355532 ^ 806446623 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1962102064) {
            var18 = 583370652 ^ var18;
            Minecraft var4 = mc;
            EntityPlayerSP var9 = var4.thePlayer;
            Container var10 = var9.inventoryContainer;
            int var5 = par0;
            Slot var11 = var10.getSlot(var5);
            ItemStack var12 = var11.getStack();
            ItemStack var8 = var12;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1658810833) {
                var18 ^= 1975794659;
                RenderHelper.enableGUIStandardItemLighting();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -855724342) {
                    var18 = 265603779 ^ var18;
                    Minecraft var13 = mc;
                    RenderItem var14 = var13.getRenderItem();
                    ItemStack var15 = var8;
                    int var6 = par1;
                    int var7 = par2;
                    var14.renderItemAndEffectIntoGUI(var15, var6, var7);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1302791982) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1302791982) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1393959418 ^ var18));

                        int var26 = 1582073376 ^ var18;
                        throw new IllegalAccessException("double");
                    }

                    var18 = 1209019182 ^ var18;
                    RenderHelper.disableStandardItemLighting();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -220618336) {
                        var18 = 1706600119 ^ var18;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -220618336) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (465766925 ^ var18)) {
                    int var23 = 2128562833 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1658810833
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (796503105 ^ var18)) {
                        var23 = 648995022 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -855724342
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (214283592 ^ var18)) {
                            var23 = 1606354848 ^ var18;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -551775205) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1426081583 ^ var18)) {
                    int var10000 = 1441122491 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1962102064
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1975982991 ^ var18)) {
                        var10000 = 868259246 ^ var18;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public float getPartialTicks() {
        int var6 = 1680269742 ^ 1687911088 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 677255514) {
            var6 = 1445606863 ^ var6;
            Minecraft var1 = mc;
            Timer var2 = var1.timer;
            return var2.renderPartialTicks;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1727023328) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (556644510 ^ var6)) {
                int var10000 = 1307519173 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 677255514
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1463788333 ^ var6)) {
                    var10000 = 2004588119 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void scissorStart(double par0, double par1, double par2, double par3) {
        int var18 = 118834489 ^ 1092001172 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 497812672) {
            var18 ^= 189084008;
            double var9 = par0;
            double var11 = par2;
            double var13 = par21;
            double var15 = par3;
            C335.scissorStart(var9, var11, var13, var15);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1199935360) {
                var18 = 1645373652 ^ var18;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 497812672) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (646979275 ^ var18)) {
                int var10000 = 215971560 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1199935360
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (392362390 ^ var18)) {
                    var10000 = 1520705443 ^ var18;
                    throw new IOException();
                }
            }
        }
    }

    public void scissorEnd() {
        int var3 = 1706288731 ^ 1864082402 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 2029055074) {
            var3 = 999314602 ^ var3;
            C335.scissorEnd();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == -1536014029) {
                var3 = 2031096441 ^ var3;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != -1536014029) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1174329846 ^ var3)) {
                        int var6 = 1793017194 ^ var3;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 1827855096
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (654180524 ^ var3)) {
                            var6 = 366159474 ^ var3;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != 2029055074) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != (455221544 ^ var3));

            int var10000 = 1267667782 ^ var3;
            throw new IOException("double");
        }
    }

    public void drawEntity3D(int par0, int par1, int par2, float par3, float par4, EntityLivingBase par5) {
        int var15 = 824438840 ^ 1571893346 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1227146105) {
            var15 = 383663040 ^ var15;
            int var7 = par0;
            int var8 = par1;
            int var9 = par2;
            float var10 = par3;
            float var11 = par4;
            EntityLivingBase var12 = par5;
            GuiInventory.drawEntityOnScreen(var7, var8, var9, var10, var11, var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2810503) {
                var15 = 530469798 ^ var15;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 52920393) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1675891523 ^ var15)) {
                        int var18 = 699875005 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2810503
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (944159062 ^ var15)) {
                            var18 = 1428775316 ^ var15;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1227146105) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1522512917 ^ var15));

            int var10000 = 1545836363 ^ var15;
            throw new IOException("double");
        }
    }

    public void drawEntity2D(float par0, float par1, float par2, float par3, EntityLivingBase par4) {
        int var30;
        label85: {
            label84: {
                var30 = 1435703987 ^ 1684082020 ^ 1169578037;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1574797549) {
                    var30 = 2022586520 ^ var30;
                    EntityLivingBase var6 = par4;
                    byte var16 = var6 instanceof AbstractClientPlayer;
                    if (var16 == (214595450 ^ var30)) {
                        var30 = 2135505119 ^ var30;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1716763600) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1716763600) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1919449243 ^ var30));

                        int var39 = 864693583 ^ var30;
                        throw new RuntimeException("double");
                    }

                    var30 = 1406102865 ^ var30;
                    Minecraft var17 = mc;
                    TextureManager var18 = var17.getTextureManager();
                    EntityLivingBase var7 = par4;
                    AbstractClientPlayer var22 = (AbstractClientPlayer)var7;
                    ResourceLocation var23 = var22.getLocationSkin();
                    var18.bindTexture(var23);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -131542694) {
                        break label84;
                    }

                    var30 = 688010352 ^ var30;
                    short var19 = (short)(1980179897 ^ var30);
                    GL11.glEnable(var19);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1338412325) {
                        break label85;
                    }

                    var30 = 571083835 ^ var30;
                    C335.resetColor();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1603726590) {
                        var30 = 1160661529 ^ var30;
                        float var20 = par0;
                        float var24 = par1;
                        float var8 = 8.0F;
                        float var9 = 8.0F;
                        float var10 = 8.0F;
                        float var11 = 8.0F;
                        float var12 = par2;
                        float var13 = par3;
                        float var14 = 64.0F;
                        float var15 = 64.0F;
                        Gui.drawScaledCustomSizeModalRect(
                            var20, var24, var8, var9, var10, var11, var12, var13, var14, var15
                        );
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1994701880) {
                            break label85;
                        }

                        var30 = 530739627 ^ var30;
                        short var21 = (short)(243339824 ^ var30);
                        GL11.glDisable(var21);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1946734224) {
                            var30 = 2097305207 ^ var30;
                            return;
                        }
                        break label84;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1603726590) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (260735826 ^ var30)) {
                        int var10000 = 1421455201 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1574797549
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (914575980 ^ var30)) {
                            var10000 = 1899158554 ^ var30;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1675985621) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1985530028 ^ var30)) {
                    int var36 = 2045253105 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -131542694
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (308028705 ^ var30)) {
                        var36 = 316792380 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1946734224
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (2111058751 ^ var30)) {
                            var36 = 1281574669 ^ var30;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1338412325) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1584163902 ^ var30)) {
                int var34 = 1867535588 ^ var30;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1994701880
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1258791049 ^ var30)) {
                    var34 = 490146296 ^ var30;
                    throw new IOException("double");
                }
            }
        }
    }

    public float getScaledWidth() {
        int var7 = 362434457 ^ 222142476 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -393364222) {
            var7 = 1044128063 ^ var7;
            Minecraft var2 = mc;
            ScaledResolution var1 = new ScaledResolution(var2);
            int var3 = var1.getScaledWidth();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 426554619) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (569044156 ^ var7)) {
                int var10000 = 1830062356 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -393364222
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2100666864 ^ var7)) {
                    var10000 = 236477475 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public float getScaledHeight() {
        int var7 = 1953215640 ^ 907067246 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1047174680) {
            var7 = 454812958 ^ var7;
            Minecraft var2 = mc;
            ScaledResolution var1 = new ScaledResolution(var2);
            int var3 = var1.getScaledHeight();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -424298776) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (30820592 ^ var7)) {
                int var10000 = 909316915 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1047174680
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2022308211 ^ var7)) {
                    var10000 = 107927895 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C233 createShaderUtil(String par0) {
        int var6 = 2035120856 ^ 1712853649 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -686193694) {
            var6 = 89486398 ^ var6;
            String var3 = par0;
            return new C233(var3);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -686193694) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (721124552 ^ var6)) {
                int var10000 = 1623704732 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -38657518
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (642696319 ^ var6)) {
                    var10000 = 129715437 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public void bindMinecraftFramebuffer() {
        int var6 = 248025604 ^ 1835976031 ^ 1169578037;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 813726577) {
            var6 ^= 875995451;
            Minecraft var1 = mc;
            Framebuffer var3 = var1.getFramebuffer();
            byte var2 = (byte)(304524885 ^ var6);
            var3.bindFramebuffer((boolean)var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1858768216) {
                var6 = 1838494239 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -40050093) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1324295570 ^ var6)) {
                int var10000 = 1061454833 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 813726577
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1848105268 ^ var6)) {
                    var10000 = 595898903 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1858768216
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (790055061 ^ var6)) {
                        var10000 = 844937713 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f1243[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1243[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1243[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1243[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1243[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1243[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1243[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1243[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1243[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1243[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1243[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1243[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1243[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1243[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1243[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1243[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1243[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-2411742453915593270L).nextInt();
        f1240 = 521274049 ^ var3;
    }

    public static String vlyrchchuk(byte[] par0, int par1) {
        int var2 = par1;
        String var13 = Integer.toString(var2);
        byte[] var14 = var13.getBytes();
        byte[] var8 = var14;
        byte[] var15 = par0;
        byte var3 = 0;
        byte var16 = var15[var3];
        short var36 = 255;
        int var17 = var16 & var36;
        byte var37 = 24;
        int var18 = var17 << var37;
        byte[] var38 = par0;
        byte var4 = 1;
        byte var39 = var38[var4];
        short var68 = 255;
        int var40 = var39 & var68;
        byte var69 = 16;
        int var41 = var40 << var69;
        int var19 = var18 | var41;
        byte[] var42 = par0;
        byte var70 = 2;
        byte var43 = var42[var70];
        short var71 = 255;
        int var44 = var43 & var71;
        byte var72 = 8;
        int var45 = var44 << var72;
        int var20 = var19 | var45;
        byte[] var46 = par0;
        byte var73 = 3;
        byte var47 = var46[var73];
        short var74 = 255;
        int var48 = var47 & var74;
        int var21 = var20 | var48;
        int var9 = var21;
        byte[] var22 = par0;
        byte var49 = 4;
        byte var23 = var22[var49];
        short var50 = 255;
        int var24 = var23 & var50;
        byte var51 = 24;
        int var25 = var24 << var51;
        byte[] var52 = par0;
        byte var75 = 5;
        byte var53 = var52[var75];
        short var76 = 255;
        int var54 = var53 & var76;
        byte var77 = 16;
        int var55 = var54 << var77;
        int var26 = var25 | var55;
        byte[] var56 = par0;
        byte var78 = 6;
        byte var57 = var56[var78];
        short var79 = 255;
        int var58 = var57 & var79;
        byte var80 = 8;
        int var59 = var58 << var80;
        int var27 = var26 | var59;
        byte[] var60 = par0;
        byte var81 = 7;
        byte var61 = var60[var81];
        short var82 = 255;
        int var62 = var61 & var82;
        int var28 = var27 | var62;
        int var10 = var28;
        String var29 = f1242;
        int var63 = var10;
        int var83 = var10;
        int var5 = var9;
        int var84 = var83 + var5;
        String var30 = var29.substring(var63, var84);
        Charset var64 = StandardCharsets.UTF_16BE;
        byte[] var31 = var30.getBytes(var64);
        byte[] var11 = var31;
        byte var32 = 0;
        int var12 = var32;

        while (true) {
            int var33 = var12;
            byte[] var65 = var11;
            int var66 = var65.length;
            if (var33 >= var66) {
                byte[] var85 = var11;
                Charset var89 = StandardCharsets.UTF_16BE;
                return new String(var85, var89);
            }

            byte[] var35 = var11;
            int var67 = var12;
            byte var86 = var35[var67];
            byte[] var90 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var91 = var90[var92];
            int var87 = var86 ^ var91;
            byte var88 = (byte)var87;
            var35[var67] = var88;
            var12++;
        }
    }

    private static byte[] m1066() {
        return new byte[0];
    }

    private static int m1067(int par0, int par1) {
        return par0 ^ par1;
    }
}
