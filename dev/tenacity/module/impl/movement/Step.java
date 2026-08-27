package dev.tenacity.module.impl.movement;


import dev.tenacity.event.impl.player.StepConfirmEvent;
import dev.tenacity.utils.client.addons.mobends.client.renderer.SwordTrail;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Step extends Module {
    private ModeSetting f1167;
    private NumberSetting f1168;
    private NumberSetting f1169;
    private boolean f1170;
    private TimerUtil f1171;
    public static boolean isStepping;
    private static int f1172;
    private transient int f1173;
    private static String f1174 = ByteBuffer.wrap(m1027()).asCharBuffer().toString();
    private static String[] f1175 = new String[13];

    public Step() {
        super("Step", Category.MOVEMENT, "step up blocks");
        int var54 = 2005359002 ^ 753417219;
        
        String var2 = "Step";
        Category var3 = Category.MOVEMENT;
        String var4 = "step up blocks";
        
        var54 = 497790193 ^ var54;
        var54 = 1047348308 ^ 349107506 ^ Integer.parseInt("1818720270");
        this.f1173 = 1303006448 ^ f1172;
        var54 = m1028(var54, 1603499241);
        var54 = 575648233 ^ var54;
        Step var11 = this;
        String var22 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 3;
        String[] var38 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var38[var7] = var8;
        byte var43 = 1;
        String var45 = "NCP";
        var38[var43] = var45;
        byte var44 = 2;
        String var46 = "Full Jump Packets";
        var38[var44] = var46;
        ModeSetting var16 = new ModeSetting(var22, var5, var38);
        var11.f1167 = var16;
        var54 = 400554735 ^ var54;
        Step var12 = this;
        String var23 = "Height";
        double var28 = 1.0;
        double var39 = 10.0;
        double var47 = 1.0;
        double var9 = 0.5;
        NumberSetting var17 = new NumberSetting(var23, var28, var39, var47, var9);
        var12.f1168 = var17;
        var54 = 541043668 ^ var54;
        Step var13 = this;
        String var24 = "Timer";
        double var30 = 1.0;
        double var41 = 2.0;
        double var49 = 0.1;
        double var51 = 0.1;
        NumberSetting var18 = new NumberSetting(var24, var30, var41, var49, var51);
        var13.f1169 = var18;
        var54 = 803302704 ^ var54;
        Step var14 = this;
        TimerUtil var19 = new TimerUtil();
        var14.f1171 = var19;
        var54 = 1059979618 ^ var54;
        Step var15 = this;
        byte var20 = 3;
        Setting[] var21 = new Setting[var20];
        byte var25 = 0;
        Step var32 = this;
        ModeSetting var33 = var32.f1167;
        var21[var25] = var33;
        byte var26 = 1;
        Step var34 = this;
        NumberSetting var35 = var34.f1168;
        var21[var26] = var35;
        byte var27 = 2;
        Step var36 = this;
        NumberSetting var37 = var36.f1169;
        var21[var27] = var37;
        var15.addSettings(var21);
        var54 = 704163088 ^ var54;
    }


    public void onMotionEvent(Location par0) {
        int var47;
        label218: {
            label217: {
                label216: {
                    label227: {
                        var47 = 871823543 ^ 1104955202 ^ 1555837112;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1957984873) {
                            var47 ^= 889443833;
                            Step var2 = this;
                            Step var3 = this;
                            ModeSetting var27 = var3.f1167;
                            String var28 = var27.getMode();
                            var2.setSuffix(var28);
                            label191:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -592783968) {
                                var47 = 977785771 ^ var47;
                                Minecraft var4 = mc;
                                EntityPlayerSP var5 = var4.thePlayer;
                                byte var6 = (byte)((var5.onGround) ? 1 : 0);
                                if (var6 != (567445791 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 244599033) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 244599033) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1405843147 ^ var47));

                                        int var53 = 298119146 ^ var47;
                                        throw new IllegalAccessException("double");
                                    }

                                    var47 = 1452271019 ^ var47;
                                    Minecraft var21 = mc;
                                    EntityPlayerSP var22 = var21.thePlayer;
                                    float var23 = var22.stepHeight;
                                    Step var34 = this;
                                    NumberSetting var35 = var34.f1168;
                                    Double var36 = var35.getValue();
                                    float var37 = var36.floatValue();
                                    float var67;
                                    int var24 = (var67 = var23 - var37) == 0.0F ? 0 : (var67 < 0.0F ? -1 : 1);
                                    if (var24 != (2002611380 ^ var47)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1158978141) {
                                            break label218;
                                        }

                                        var47 ^= 495358544;
                                        Minecraft var25 = mc;
                                        EntityPlayerSP var26 = var25.thePlayer;
                                        Step var38 = this;
                                        NumberSetting var39 = var38.f1168;
                                        Double var40 = var39.getValue();
                                        float var41 = var40.floatValue();
                                        var26.stepHeight = var41;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1457518371) {
                                            break label216;
                                        }

                                        label207:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                case 252335874:
                                                    var47 ^= 252368414;
                                                    break label207;
                                                case 1856602442:
                                                    break;
                                                case 1983973266:
                                                    break label207;
                                                case 2081232996:
                                                default:
                                                    break label218;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 88431285) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var45) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                case -467126311:
                                                    var47 = m1028(var47, 213081816);
                                                    break;
                                                case 780748755:
                                                    var47 = m1028(var47, 1441231065);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2118991591) {
                                            break label217;
                                        }

                                        var47 = m1028(var47, 918056710);
                                    } else {
                                        var47 = 1909676945 ^ var47;
                                    }
                                } else {
                                    var47 = m1028(var47, 1165014988);
                                    Minecraft var7 = mc;
                                    EntityPlayerSP var8 = var7.thePlayer;
                                    float var9 = var8.stepHeight;
                                    float var29 = 0.625F;
                                    float var68;
                                    int var10 = (var68 = var9 - var29) == 0.0F ? 0 : (var68 < 0.0F ? -1 : 1);
                                    if (var10 != (1688354515 ^ var47)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 621934235) {
                                            break label191;
                                        }

                                        var47 ^= 155387655;
                                        Minecraft var11 = mc;
                                        EntityPlayerSP var12 = var11.thePlayer;
                                        float var30 = 0.625F;
                                        var12.stepHeight = var30;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1862913699) {
                                            break label227;
                                        }

                                        var47 ^= 1802440433;
                                    } else {
                                        var47 = m1028(var47, 1647053302);
                                    }
                                }

                                Step var13 = this;
                                TimerUtil var14 = var13.f1171;
                                long var31 = 20L;
                                byte var15 = (byte)((var14.hasTimeElapsed(var31)) ? 1 : 0);
                                if (var15 != (109983525 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 879868200) {
                                        var47 = 2017958533 ^ var47;
                                        Step var16 = this;
                                        byte var17 = (byte)((var16.f1170) ? 1 : 0);
                                        if (var17 == (2127146400 ^ var47)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                    case 64262495:
                                                        break;
                                                    case 94813871:
                                                        var47 = 483060421 ^ var47;
                                                        return;
                                                    case 508744670:
                                                        return;
                                                    case 841611875:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 780748755
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                != (1513241377 ^ var47)
                                                        );

                                                        int var66 = 1916316952 ^ var47;
                                                        throw new IllegalAccessException("double");
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -162697981) {
                                            var47 = 2076117026 ^ var47;
                                            Step var18 = this;
                                            SwordTrail.release(var18);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 733293584) {
                                                var47 = 745921461 ^ var47;
                                                Step var19 = this;
                                                byte var33 = (byte)(688094775 ^ var47);
                                                var19.f1170 = (var33 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1209790905) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1209790905) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (392258847 ^ var47)
                                                    );

                                                    int var65 = 1780542194 ^ var47;
                                                    throw new IOException("double");
                                                }

                                                var47 = 919012683 ^ var47;
                                                byte var20 = (byte)(532970364 ^ var47);
                                                isStepping = (var20 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -31204384) {
                                                    var47 = 2110209049 ^ var47;
                                                    return;
                                                }
                                            }
                                            break label217;
                                        }
                                        break label216;
                                    }
                                    break label227;
                                }

                                label200:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                        case 103109948:
                                            var47 = 1686990912 ^ var47;
                                            return;
                                        case 954273134:
                                            break;
                                        case 1593611492:
                                        default:
                                            break label200;
                                        case 2045768861:
                                            return;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 621934235) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (286589617 ^ var47)) {
                                int var54 = 581908223 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1957984873
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1608469828 ^ var47)) {
                                    var54 = 606775152 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -592783968
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (212019 ^ var47)) {
                                        var54 = 460196267 ^ var47;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1862913699) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (918265568 ^ var47)) {
                            int var57 = 1938642127 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 879868200
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (338541345 ^ var47)) {
                                var57 = 1533156958 ^ var47;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -162697981) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (361930027 ^ var47)) {
                        int var59 = 67498996 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -467126311
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (413232673 ^ var47)) {
                            var59 = 1272325267 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1457518371
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (448058154 ^ var47)) {
                                var59 = 1341130723 ^ var47;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 733293584) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2132003995 ^ var47)) {
                    int var62 = 1378353730 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2118991591
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1705389981 ^ var47)) {
                        var62 = 1685873271 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -31204384
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2010084931 ^ var47)) {
                            var62 = 1406750030 ^ var47;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1158978141) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1805025784 ^ var47));

        int var10000 = 1316351280 ^ var47;
        throw new IllegalAccessException("double");
    }


    public void onStepConfirmEvent(StepConfirmEvent par0) {
        int var161;
        label553: {
            label600: {
                label548: {
                    label547: {
                        label592: {
                            label545: {
                                label544: {
                                    label543: {
                                        label566: {
                                            var161 = 525550944 ^ 1793524460 ^ 1555837112;
                                            label499:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 1212397985) {
                                                var161 ^= 1010086112;
                                                Minecraft var2 = mc;
                                                EntityPlayerSP var20 = var2.thePlayer;
                                                AxisAlignedBB var21 = var20.getEntityBoundingBox();
                                                double var22 = var21.minY;
                                                Minecraft var4 = mc;
                                                EntityPlayerSP var89 = var4.thePlayer;
                                                double var90 = var89.posY;
                                                double var24 = var22 - var90;
                                                double var11 = var24;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1444528480) {
                                                    break label566;
                                                }

                                                var161 ^= 1347918181;
                                                double var26 = var11;
                                                double var92 = 0.625;
                                                double var216;
                                                int var28 = (var216 = var26 - var92) == 0.0
                                                    ? 0
                                                    : (var216 < 0.0 ? -1 : 1);
                                                if (var28 <= (1164664497 ^ var161)) {
                                                    var161 = 1749848244 ^ var161;
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 727381386) {
                                                    break label543;
                                                }

                                                var161 ^= 199248416;
                                                double var29 = var11;
                                                double var94 = 1.5;
                                                double var217;
                                                int var31 = (var217 = var29 - var94) == 0.0
                                                    ? 0
                                                    : (var217 < 0.0 ? -1 : 1);
                                                if (var31 > (1317737617 ^ var161)) {
                                                    var161 = m1028(var161, 1672272532);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 1951966346) {
                                                    break label544;
                                                }

                                                var161 = 1243779608 ^ var161;
                                                Minecraft var32 = mc;
                                                EntityPlayerSP var33 = var32.thePlayer;
                                                byte var34 = (byte)((var33.onGround) ? 1 : 0);
                                                if (var34 == (78218889 ^ var161)) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                            case 73329289:
                                                                var161 = 697190540 ^ var161;
                                                                return;
                                                            case 736348743:
                                                            default:
                                                                break label545;
                                                            case 776379803:
                                                                break;
                                                            case 1834935183:
                                                                return;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 625751112) {
                                                    break label592;
                                                }

                                                var161 = 522898131 ^ var161;
                                                Step var35 = this;
                                                Step var3 = this;
                                                NumberSetting var77 = var3.f1169;
                                                Double var78 = var77.getValue();
                                                float var79 = var78.floatValue();
                                                byte var96 = (byte)(461589566 ^ var161);
                                                SwordTrail.request(var35, var79, var96);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -602250544) {
                                                    break label544;
                                                }

                                                var161 = 790857245 ^ var161;
                                                Step var36 = this;
                                                TimerUtil var37 = var36.f1171;
                                                var37.reset();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1526312391) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1526312391) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                            != (858225844 ^ var161)
                                                    );

                                                    int var198 = 1926166454 ^ var161;
                                                    throw new RuntimeException("double");
                                                }

                                                var161 = 621583409 ^ var161;
                                                Step var38 = this;
                                                byte var80 = (byte)(296506999 ^ var161);
                                                var38.f1170 = (var80 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1922911312) {
                                                    break label543;
                                                }

                                                var161 ^= 846647456;
                                                byte var39 = (byte)(601523927 ^ var161);
                                                isStepping = (var39 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 517224113) {
                                                    break label543;
                                                }

                                                byte var14;
                                                var161 ^= 1054919898;
                                                Step var40 = this;
                                                ModeSetting var41 = var40.f1167;
                                                String var42 = var41.getMode();
                                                String var13 = var42;
                                                byte var43 = (byte)(-490359309 ^ var161);
                                                var14 = var43;
                                                String var44 = var13;
                                                int var45 = var44.hashCode();
                                                int var163 = var45 ^ var161;
                                                label536:
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var163)) {
                                                    case 21564189:
                                                        var161 ^= 771135495;
                                                        String var46 = var13;
                                                        String var81 = tmvjoolftd(m1025(), var161);
                                                        byte var47 = (byte)((var46.equals(var81)) ? 1 : 0);
                                                        if (var47 != (818729483 ^ var161)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                != -2040098727) {
                                                                break label566;
                                                            }

                                                            var161 ^= 132086686;
                                                            byte var48 = (byte)(924035476 ^ var161);
                                                            var14 = var48;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                != -1197650775) {
                                                                break label543;
                                                            }

                                                            var161 ^= 372766215;
                                                        } else {
                                                            var161 ^= 300453273;
                                                        }
                                                        break;
                                                    case 144902849:
                                                        label534:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                case 144765517:
                                                                    var161 ^= 1767562159;
                                                                case 349931176:
                                                                    break label534;
                                                                case 667886273:
                                                                    break;
                                                                case 1093329157:
                                                                default:
                                                                    break label566;
                                                            }
                                                        }

                                                        String var74 = var13;
                                                        String var88 = tmvjoolftd(m1026(), var161);
                                                        byte var75 = (byte)((var74.equals(var88)) ? 1 : 0);
                                                        if (var75 != (1952485795 ^ var161)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                != -1559982821) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            != -1559982821
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        != (1790027962 ^ var161)
                                                                );

                                                                int var180 = 444365561 ^ var161;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var161 ^= 2018929474;
                                                            byte var76 = (byte)(204929761 ^ var161);
                                                            var14 = var76;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 1639438088
                                                                )
                                                             {
                                                                break label548;
                                                            }

                                                            label519:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                    case 128616997:
                                                                        var161 ^= 704761576;
                                                                    case 453701831:
                                                                        break label519;
                                                                    case 1095951859:
                                                                    default:
                                                                        break label553;
                                                                    case 1327732032:
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)
                                                                    != 168481510) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var166) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var161)) {
                                                                    case 498934051:
                                                                        var161 ^= 1548909434;
                                                                        break;
                                                                    case 834248777:
                                                                        var161 ^= 433253207;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    != -13698319) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                                != -13698319
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            != (1646372599 ^ var161)
                                                                    );

                                                                    int var10000 = 229592445 ^ var161;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                    case 198008611:
                                                                        var161 ^= 515997900;
                                                                        break label536;
                                                                    case 776644992:
                                                                    default:
                                                                        break label499;
                                                                    case 1525844201:
                                                                        break;
                                                                    case 2102064789:
                                                                        break label536;
                                                                }
                                                            }
                                                        } else {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                    case 24866379:
                                                                        var161 ^= 1430572593;
                                                                        break label536;
                                                                    case 42519376:
                                                                    default:
                                                                        break label544;
                                                                    case 1160057039:
                                                                        break;
                                                                    case 1415680745:
                                                                        break label536;
                                                                }
                                                            }
                                                        }
                                                    default:
                                                        var161 = m1028(var161, 1008604574);
                                                }

                                                byte var49 = var14;
                                                var163 = var49 ^ var161;
                                                label498:
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var163)) {
                                                    case 3561480:
                                                        var161 = m1028(var161, 893148028);
                                                        byte var62 = (byte)(337118438 ^ var161);
                                                        double[] var63 = new double[var62];
                                                        byte var99 = (byte)(337118446 ^ var161);
                                                        double var113 = 0.41999998688698;
                                                        var63[var99] = var113;
                                                        byte var100 = (byte)(337118447 ^ var161);
                                                        double var115 = 0.7531999805212;
                                                        var63[var100] = var115;
                                                        byte var101 = (byte)(337118444 ^ var161);
                                                        double var117 = 1.00133597911214;
                                                        var63[var101] = var117;
                                                        byte var102 = (byte)(337118445 ^ var161);
                                                        double var119 = 1.16610926093821;
                                                        var63[var102] = var119;
                                                        byte var103 = (byte)(337118442 ^ var161);
                                                        double var121 = 1.24918707874468;
                                                        var63[var103] = var121;
                                                        byte var104 = (byte)(337118443 ^ var161);
                                                        double var123 = 1.24918707874468;
                                                        var63[var104] = var123;
                                                        byte var105 = (byte)(337118440 ^ var161);
                                                        double var125 = 1.1707870772188;
                                                        var63[var105] = var125;
                                                        byte var106 = (byte)(337118441 ^ var161);
                                                        double var127 = 1.0155550727022;
                                                        var63[var106] = var127;
                                                        double[] var155 = var63;
                                                        double[] var64 = var155;
                                                        int var65 = var64.length;
                                                        int var156 = var65;
                                                        byte var66 = (byte)(337118446 ^ var161);
                                                        int var157 = var66;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1598019728) {
                                                            break label547;
                                                        }

                                                        var161 ^= 948016614;

                                                        while (true) {
                                                            int var67 = var157;
                                                            int var85 = var156;
                                                            if (var67 >= var85) {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                        case 22517790:
                                                                            return;
                                                                        case 107586662:
                                                                            var161 = 29253389 ^ var161;
                                                                            return;
                                                                        case 446223715:
                                                                        default:
                                                                            break label547;
                                                                        case 1258622407:
                                                                    }
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 1691125825
                                                                )
                                                             {
                                                                break label548;
                                                            }

                                                            var161 ^= 1787042907;
                                                            double[] var68 = var155;
                                                            int var86 = var157;
                                                            double var69 = var68[var86];
                                                            double var158 = var69;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 820800154) {
                                                                break label498;
                                                            }

                                                            var161 ^= 1949934506;
                                                            Minecraft var71 = mc;
                                                            EntityPlayerSP var72 = var71.thePlayer;
                                                            NetHandlerPlayClient var73 = var72.sendQueue;
                                                            Minecraft var129 = mc;
                                                            EntityPlayerSP var130 = var129.thePlayer;
                                                            double var131 = var130.posX;
                                                            Minecraft var138 = mc;
                                                            EntityPlayerSP var139 = var138.thePlayer;
                                                            double var140 = var139.posY;
                                                            double var148 = var158;
                                                            double var142 = var140 + var148;
                                                            Minecraft var150 = mc;
                                                            EntityPlayerSP var151 = var150.thePlayer;
                                                            double var152 = var151.posZ;
                                                            byte var154 = (byte)(841232121 ^ var161);
                                                            C03PacketPlayer.C04PacketPlayerPosition var87 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                var131, var142, var152, (var154 != 0)
                                                            );
                                                            var73.addToSendQueue(var87);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                != -1860077623) {
                                                                break label600;
                                                            }

                                                            var161 = 1843851422 ^ var161;
                                                            var157 += 1606606438 ^ var161;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -32050374) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            != -32050374
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        != (1093021211 ^ var161)
                                                                );

                                                                int var187 = 1543705165 ^ var161;
                                                                throw new IOException("double");
                                                            }

                                                            label382:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                    case 109308394:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var161
                                                                                    )
                                                                                    != 950967554
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                                != (1046590124 ^ var161)
                                                                        );

                                                                        int var186 = 622730017 ^ var161;
                                                                        throw new RuntimeException("double");
                                                                    case 160026917:
                                                                        var161 ^= 685636911;
                                                                    case 772648355:
                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var161
                                                                                )
                                                                                != 114041668) {
                                                                                throw null;
                                                                            }

                                                                            throw new IOException();
                                                                        } catch (IOException var165) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var161
                                                                            )) {
                                                                                case -1191634365:
                                                                                    var161 = 35423691 ^ var161;
                                                                                    break label382;
                                                                                case 950967554:
                                                                                    var161 = 840332579 ^ var161;
                                                                                    break label382;
                                                                                default:
                                                                                    throw new IllegalAccessException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }
                                                                    case 1154263284:
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                != -1474481125) {
                                                                break label592;
                                                            }

                                                            var161 = m1028(var161, 1503278987);
                                                        }
                                                    case 3561486:
                                                        var161 = m1028(var161, 1056749442);
                                                        byte var50 = (byte)(534308882 ^ var161);
                                                        double[] var51 = new double[var50];
                                                        byte var97 = (byte)(534308880 ^ var161);
                                                        double var5 = 0.41999998688698;
                                                        var51[var97] = var5;
                                                        byte var98 = (byte)(534308881 ^ var161);
                                                        double var107 = 0.7531999805212;
                                                        var51[var98] = var107;
                                                        double[] var15 = var51;
                                                        double[] var52 = var15;
                                                        int var53 = var52.length;
                                                        int var16 = var53;
                                                        byte var54 = (byte)(534308880 ^ var161);
                                                        int var17 = var54;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -20496256) {
                                                            var161 ^= 473942025;

                                                            while (true) {
                                                                int var55 = var17;
                                                                int var82 = var16;
                                                                if (var55 >= var82) {
                                                                    label417:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var161
                                                                        )) {
                                                                            case 61386224:
                                                                                var161 ^= 2052612513;
                                                                                break label417;
                                                                            case 205801254:
                                                                                break;
                                                                            case 1373135759:
                                                                                break label417;
                                                                            case 1960269009:
                                                                            default:
                                                                                break label600;
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        != -839250493) {
                                                                        break label553;
                                                                    }

                                                                    label409:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var161
                                                                        )) {
                                                                            case 199423723:
                                                                                var161 ^= 284211071;
                                                                                break label409;
                                                                            case 727355744:
                                                                            default:
                                                                                break label548;
                                                                            case 962935513:
                                                                                break;
                                                                            case 1896969888:
                                                                                break label409;
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)
                                                                            != 202016622) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var164) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                            var161
                                                                        )) {
                                                                            case -1651120720:
                                                                                var161 = m1028(var161, 2019903032);
                                                                                break;
                                                                            case 1249883707:
                                                                                var161 = m1028(var161, 43519049);
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        == 1589630067) {
                                                                        var161 = 1190147211 ^ var161;
                                                                        return;
                                                                    }
                                                                    break label547;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    != 523829448) {
                                                                    break label543;
                                                                }

                                                                var161 ^= 185858646;
                                                                double[] var56 = var15;
                                                                int var83 = var17;
                                                                double var57 = var56[var83];
                                                                double var18 = var57;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    != 1202115192) {
                                                                    break label543;
                                                                }

                                                                var161 ^= 244354137;
                                                                Minecraft var59 = mc;
                                                                EntityPlayerSP var60 = var59.thePlayer;
                                                                NetHandlerPlayClient var61 = var60.sendQueue;
                                                                Minecraft var109 = mc;
                                                                EntityPlayerSP var110 = var109.thePlayer;
                                                                double var111 = var110.posX;
                                                                Minecraft var7 = mc;
                                                                EntityPlayerSP var133 = var7.thePlayer;
                                                                double var134 = var133.posY;
                                                                double var8 = var18;
                                                                double var136 = var134 + var8;
                                                                Minecraft var144 = mc;
                                                                EntityPlayerSP var145 = var144.thePlayer;
                                                                double var146 = var145.posZ;
                                                                byte var10 = (byte)(107238934 ^ var161);
                                                                C03PacketPlayer.C04PacketPlayerPosition var84 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                    var111, var136, var146, (var10 != 0)
                                                                );
                                                                var61.addToSendQueue(var84);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    != 857911472) {
                                                                    break label543;
                                                                }

                                                                var161 = 2078255735 ^ var161;
                                                                var17 += 2109471840 ^ var161;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    != -304094453) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                                != 1249883707
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            == (1509144122 ^ var161)) {
                                                                            int var182 = 955928923 ^ var161;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var161
                                                                                    )
                                                                                    == 1461277571
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var161
                                                                                    )
                                                                                    == (1106103947 ^ var161)) {
                                                                                var182 = 128892176 ^ var161;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var161
                                                                                        )
                                                                                        == -304094453
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var161
                                                                                        )
                                                                                        == (54242749 ^ var161)) {
                                                                                    var182 = 384255691 ^ var161;
                                                                                    throw new IOException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                var161 = 519584449 ^ var161;

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)
                                                                        != 5452693) {
                                                                        throw null;
                                                                    }

                                                                    throw new IOException();
                                                                } catch (IOException var167) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var161)) {
                                                                        case 438187267:
                                                                            var161 = m1028(var161, 327112393);
                                                                            break;
                                                                        case 1461277571:
                                                                            var161 = 450869785 ^ var161;
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        != -2115730613) {
                                                                        break label545;
                                                                    }

                                                                    var161 = m1028(var161, 1943777392);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var161)) {
                                                                case 3561486:
                                                                    var161 = 201560471 ^ var161;
                                                                    return;
                                                                case 14733648:
                                                                default:
                                                                    break label543;
                                                                case 1563217001:
                                                                    return;
                                                                case 1861077639:
                                                            }
                                                        }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -20496256) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (524286449 ^ var161)) {
                                                    int var190 = 1365271720 ^ var161;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 820800154
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                            == (110581451 ^ var161)) {
                                                        var190 = 18557724 ^ var161;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 1212397985
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                == (610654812 ^ var161)) {
                                                            var190 = 230647410 ^ var161;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1444528480) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1991122305 ^ var161)) {
                                                int var214 = 349329335 ^ var161;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -2040098727
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                        == (429209975 ^ var161)) {
                                                    var214 = 317563584 ^ var161;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 517224113) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (2116998639 ^ var161)) {
                                            int var205 = 1473934799 ^ var161;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -1197650775
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1941625868 ^ var161)) {
                                                var205 = 1895449590 ^ var161;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 523829448
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                        == (1269645614 ^ var161)) {
                                                    var205 = 788436498 ^ var161;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 1202115192
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                            == (1662363929 ^ var161)) {
                                                        var205 = 302529812 ^ var161;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 727381386
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                == (160146041 ^ var161)) {
                                                            var205 = 1891597270 ^ var161;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 834248777
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                    == (1504609895 ^ var161)) {
                                                                var205 = 1886649931 ^ var161;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        == 857911472
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                        == (803819562 ^ var161)) {
                                                                    var205 = 653901031 ^ var161;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            == 1765699625
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                            == (356654902 ^ var161)) {
                                                                        var205 = 1258947579 ^ var161;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                                == -1922911312
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161)
                                                                                == (802794246 ^ var161)) {
                                                                            var205 = 1399172552 ^ var161;
                                                                            throw new IOException();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 1951966346) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (611016420 ^ var161)) {
                                        int var203 = 1121481711 ^ var161;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -602250544
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (993859853 ^ var161)) {
                                            var203 = 234589218 ^ var161;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -2115730613) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != (1356177065 ^ var161));

                            int var181 = 1055509167 ^ var161;
                            throw new RuntimeException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -372092832) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1301666345 ^ var161)) {
                                int var199 = 1158770024 ^ var161;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 153287825
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (2127222048 ^ var161)) {
                                    var199 = 360168096 ^ var161;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 625751112
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (296430931 ^ var161)) {
                                        var199 = 1549782604 ^ var161;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -1474481125
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1364994575 ^ var161)) {
                                            var199 = 1412963281 ^ var161;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 1589630067) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1460972714 ^ var161)) {
                            int var196 = 486924746 ^ var161;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -1598019728
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (178506185 ^ var161)) {
                                var196 = 1954164154 ^ var161;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != 498934051) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (97488748 ^ var161)) {
                        int var193 = 612262079 ^ var161;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 1691125825
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (6217343 ^ var161)) {
                            var193 = 444500337 ^ var161;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == 1639438088
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (2012574293 ^ var161)) {
                                var193 = 1486136185 ^ var161;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -1860077623) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1971094858 ^ var161)) {
                    int var188 = 1812829609 ^ var161;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == -1191634365
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) == (1710293893 ^ var161)) {
                        var188 = 1999057203 ^ var161;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != -839250493) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var161) != (1051199091 ^ var161));

        int var185 = 1188355707 ^ var161;
        throw new IllegalAccessException("double");
    }

    @Override
    public void onDisable() {
        int var7 = 490511534 ^ 2047874937 ^ 1555837112;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -595207303) {
            var7 ^= 1767527102;
            Minecraft var1 = mc;
            EntityPlayerSP var3 = var1.thePlayer;
            float var2 = 0.625F;
            var3.stepHeight = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1772663158) {
                var7 ^= 2115506103;
                Step var4 = this;
                var4.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1721185073) {
                    var7 = 1752101335 ^ var7;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1721185073) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1178795934 ^ var7)) {
                int var10000 = 725405481 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -595207303
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (39199270 ^ var7)) {
                    var10000 = 65490340 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1772663158
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2068126287 ^ var7)) {
                        var10000 = 973676125 ^ var7;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f1175[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1175[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1175[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1175[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1175[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1175[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1175[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1175[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1175[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1175[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1175[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1175[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1175[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(488987210755574527L).nextInt();
        f1172 = -1478919004 ^ var3;
    }

    public static String tmvjoolftd(byte[] par0, int par1) {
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
        String var29 = f1174;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m1025() {
        return new byte[]{0, 0, 0, 17, 0, 0, 0, 0};
    }

    private static byte[] m1026() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, 17};
    }

    private static byte[] m1027() {
        return new byte[]{
            56,
            119,
            56,
            66,
            50,
            85,
            52,
            84,
            51,
            24,
            49,
            114,
            55,
            71,
            57,
            89,
            56,
            67,
            56,
            17,
            56,
            103,
            50,
            88,
            52,
            91,
            51,
            83,
            49,
            93,
            55,
            70,
            57,
            71,
            49,
            119,
            53,
            113,
            52,
            104
        };
    }

    private static int m1028(int par0, int par1) {
        return par0 ^ par1;
    }
}
