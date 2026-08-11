package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C289 implements C389 {
    private static int f1769;
    private transient int f1770;
    private static String[] f1771 = new String[17];

    public C289() {
        super();
        int var4 = 1462812225 ^ 770868197;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 232271279:
                    var4 = 1732983380 ^ var4;
                case 611745880:
                    var4 = 1696631500 ^ 1932098467 ^ Integer.parseInt("193001119");
                    this.f1770 = 1392876996 ^ f1769;
                    var4 = m1563(var4, 951471874);
                    return;
                case 834503203:
                default:
                    throw new IllegalAccessException();
                case 1193537515:
            }
        }
    }

    public static boolean isMoving() {
        int var18 = 768117337 ^ 203861340 ^ 222650549;
        var18 = 1889488183 ^ var18;
        Minecraft var0 = mc;
        EntityPlayerSP var2 = var0.thePlayer;
        if (var2 == null) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -509586374) {
                var18 = 1275170765 ^ var18;
                return (boolean)((byte)(271942986 ^ var18));
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -509586374) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1171399066 ^ var18)) {
                    int var29 = 1343663333 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1244135011
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1503923181 ^ var18)) {
                        var29 = 131580037 ^ var18;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            label135:
            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                    case 44337233:
                        var18 ^= 255385434;
                    case 1115924010:
                        Minecraft var3 = mc;
                        EntityPlayerSP var4 = var3.thePlayer;
                        MovementInput var5 = var4.movementInput;
                        float var6 = var5.moveForward;
                        float var1 = 0.0F;
                        float var31;
                        int var7 = (var31 = var6 - var1) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
                        if (var7 == (1393350109 ^ var18)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1738101014) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1738101014) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (502922127 ^ var18));

                                int var25 = 322741951 ^ var18;
                                throw new IllegalAccessException("double");
                            }

                            var18 ^= 1036794149;
                            Minecraft var8 = mc;
                            EntityPlayerSP var9 = var8.thePlayer;
                            MovementInput var10 = var9.movementInput;
                            float var11 = var10.moveStrafe;
                            float var15 = 0.0F;
                            float var32;
                            int var12 = (var32 = var11 - var15) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                            if (var12 == (1858137336 ^ var18)) {
                                var18 = m1563(var18, 182680834);
                                byte var14 = (byte)(1680052730 ^ var18);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 555519955) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 555519955) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (142516964 ^ var18));

                                    int var10000 = 1655340595 ^ var18;
                                    throw new IllegalAccessException("double");
                                }

                                var18 = 224882230 ^ var18;
                                return (boolean)var14;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1980196803) {
                                break label135;
                            }

                            var18 ^= 1044676636;
                        } else {
                            var18 ^= 59291961;
                        }

                        byte var33 = (byte)(1350855909 ^ var18);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -2078054622) {
                            label129:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                                    case 201376381:
                                        var18 ^= 917252586;
                                    case 432259828:
                                        break label129;
                                    case 1480199314:
                                    default:
                                        break label135;
                                    case 1801232094:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var18) != 99509219) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var19) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var18)) {
                                    case 826419315:
                                        var18 ^= 1212391298;
                                        break;
                                    case 2072267946:
                                        var18 = m1563(var18, 1629180697);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1935594593) {
                                var18 = m1563(var18, 1194272064);
                                return (boolean)var33;
                            }
                        }
                    case 1065920189:
                    default:
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1935594593) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (453247721 ^ var18)) {
                                int var27 = 1154638860 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -2078054622
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1932067813 ^ var18)) {
                                    var27 = 462339387 ^ var18;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    case 1152555854:
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1980196803) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (805164978 ^ var18));

            int var26 = 2055686741 ^ var18;
            throw new IOException("double");
        }
    }

    public static boolean isMoving1() {
        int var20 = 1045080452 ^ 1002002952 ^ 222650549;
        var20 = 1350914650 ^ var20;
        Minecraft var0 = mc;
        GameSettings var1 = var0.gameSettings;
        KeyBinding var2 = var1.keyBindRight;
        byte var3 = var2.isKeyDown();
        if (var3 == (1479786851 ^ var20)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1046607078) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1046607078) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1616426371 ^ var20));

                int var30 = 1733495337 ^ var20;
                throw new RuntimeException("double");
            }

            var20 = 338339003 ^ var20;
            Minecraft var4 = mc;
            GameSettings var5 = var4.gameSettings;
            KeyBinding var6 = var5.keyBindLeft;
            byte var7 = var6.isKeyDown();
            if (var7 == (1276732888 ^ var20)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1623928514) {
                    var20 = 834046966 ^ var20;
                    Minecraft var8 = mc;
                    GameSettings var9 = var8.gameSettings;
                    KeyBinding var10 = var9.keyBindForward;
                    byte var11 = var10.isKeyDown();
                    if (var11 != (2108681774 ^ var20)) {
                        var20 = 2009983442 ^ var20;
                        return (boolean)((byte)(174196733 ^ var20));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -310414989) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -310414989) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (882421023 ^ var20));

                        int var29 = 102233108 ^ var20;
                        throw new IOException("double");
                    }

                    var20 = 834856147 ^ var20;
                    Minecraft var12 = mc;
                    GameSettings var13 = var12.gameSettings;
                    KeyBinding var14 = var13.keyBindBack;
                    byte var15 = var14.isKeyDown();
                    if (var15 == (1282214653 ^ var20)) {
                        var20 = 26901417 ^ var20;
                        return (boolean)((byte)(1308062036 ^ var20));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1667782634) {
                        var20 = 1175391489 ^ var20;
                        return (boolean)((byte)(174196733 ^ var20));
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1623928514) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (565785526 ^ var20)) {
                        int var10000 = 173853538 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1393573856
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (676953267 ^ var20)) {
                            var10000 = 123133274 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1874561698
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1286497503 ^ var20)) {
                                var10000 = 2088166103 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1667782634
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (383273825 ^ var20)) {
                                    var10000 = 1574687109 ^ var20;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            } else {
                var20 = 1182491172 ^ var20;
            }
        } else {
            var20 = 1381090975 ^ var20;
        }

        return (boolean)((byte)(174196733 ^ var20));
    }

    public static float getMoveYaw(float par0) {
        int var58 = 1587085751 ^ 757733151 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -139218709) {
            var58 = 247083331 ^ var58;
            Minecraft var1 = mc;
            EntityPlayerSP var7 = var1.thePlayer;
            double var8 = var7.posX;
            Minecraft var2 = mc;
            EntityPlayerSP var38 = var2.thePlayer;
            double var39 = var38.lastTickPosX;
            double var10 = var8 - var39;
            double var3 = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -2107491597) {
                var58 = 1486061900 ^ var58;
                Minecraft var12 = mc;
                EntityPlayerSP var13 = var12.thePlayer;
                double var14 = var13.posZ;
                Minecraft var41 = mc;
                EntityPlayerSP var42 = var41.thePlayer;
                double var43 = var42.lastTickPosZ;
                double var16 = var14 - var43;
                double var5 = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 1191063697) {
                    var58 ^= 1630360124;
                    double var18 = var3;
                    double var45 = 0.0;
                    double var71;
                    int var20 = (var71 = var18 - var45) == 0.0 ? 0 : (var71 < 0.0 ? -1 : 1);
                    if (var20 == (1240634414 ^ var58)) {
                        var58 = m1563(var58, 2012953145);
                        return par0;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 1335140722) {
                        var58 = 1595054811 ^ var58;
                        double var21 = var5;
                        double var47 = 0.0;
                        double var72;
                        int var23 = (var72 = var21 - var47) == 0.0 ? 0 : (var72 < 0.0 ? -1 : 1);
                        if (var23 == (383782645 ^ var58)) {
                            var58 = 686399714 ^ var58;
                            return par0;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -1224706136) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -263360327) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1008873857 ^ var58)) {
                                    int var69 = 278908110 ^ var58;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1224706136
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (639514233 ^ var58)) {
                                        var69 = 1946890890 ^ var58;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var58 = 897089017 ^ var58;
                        double var24 = var3;
                        double var26 = -var24;
                        double var49 = var5;
                        double var28 = Math.atan2(var26, var49);
                        float var51 = MathHelper.PI2;
                        double var52 = var51;
                        double var30 = var28 + var52;
                        float var54 = MathHelper.PI2;
                        double var55 = var54;
                        double var32 = var30 % var55;
                        double var34 = Math.toDegrees(var32);
                        float var36 = (float)var34;
                        par0 = var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 482580577) {
                            var58 = 496098587 ^ var58;
                            return par0;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 1191063697) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (842180327 ^ var58)) {
                        int var66 = 335220768 ^ var58;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 482580577
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (370907955 ^ var58)) {
                            var66 = 1436648872 ^ var58;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 1335140722
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1512235922 ^ var58)) {
                                var66 = 1826159462 ^ var58;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -2107491597) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (1192231361 ^ var58));

                int var65 = 911952984 ^ var58;
                throw new IllegalAccessException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -139218709) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (1998940312 ^ var58));

            int var10000 = 131424384 ^ var58;
            throw new IllegalAccessException("double");
        }
    }

    public static void setSpeed(double par0, float par1, double par2, double par3) {
        int var16 = 1588159028 ^ 1660439323 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2002629423) {
            var16 ^= 1591886980;
            Object var7 = null;
            double var8 = par0;
            float var10 = (float)par2;
            double var11 = par3;
            double var13 = par31;
            m1560((C195)var7, var8, var10, var11, var13);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 2142267635) {
                var16 = 576269933 ^ var16;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 2142267635) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1684202223 ^ var16)) {
                int var10000 = 556977261 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2002629423
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1808591671 ^ var16)) {
                    var10000 = 29183257 ^ var16;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static void setSpeedHypixel(C305 par0, float par1, float par2) {
        int var36;
        label130: {
            label129: {
                var36 = 295874732 ^ 1714474259 ^ 222650549;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -692524973) {
                    var36 = 1309994549 ^ var36;
                    float var3 = 1.0F;
                    float var4 = par2;
                    float var8 = var3 - var4;
                    float var7 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1507878407) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1507878407) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (2085435652 ^ var36));

                        int var51 = 1561606753 ^ var36;
                        throw new RuntimeException("double");
                    }

                    var36 = 159923103 ^ var36;
                    Minecraft var9 = mc;
                    EntityPlayerSP var10 = var9.thePlayer;
                    byte var11 = var10.onGround;
                    if (var11 == (1028376736 ^ var36)) {
                        var36 = 75117056 ^ var36;
                        Minecraft var15 = mc;
                        EntityPlayerSP var16 = var15.thePlayer;
                        double var20 = var16.motionX;
                        float var6 = par2;
                        double var30 = var6;
                        double var22 = var20 * var30;
                        var16.motionX = var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -913320703) {
                            var36 = 1011923908 ^ var36;
                            Minecraft var17 = mc;
                            EntityPlayerSP var18 = var17.thePlayer;
                            double var24 = var18.motionZ;
                            float var32 = par2;
                            double var33 = var32;
                            double var26 = var24 * var33;
                            var18.motionZ = var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 722078496) {
                                break label130;
                            }

                            var36 = 1625410081 ^ var36;
                            C305 var19 = par0;
                            float var28 = par1;
                            float var5 = var7;
                            float var29 = var28 * var5;
                            var19.setFriction(var29);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 738482731) {
                                var36 = 1946174919 ^ var36;
                                return;
                            }
                        }
                        break label129;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -362920703) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -362920703) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (672263947 ^ var36));

                        int var46 = 305550877 ^ var36;
                        throw new IOException("double");
                    }

                    var36 = 1049651639 ^ var36;
                    float var12 = par1;
                    double var13 = var12;
                    setSpeed(var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 517802168) {
                        break label129;
                    }

                    var36 = 1567537634 ^ var36;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var36) != 125746927) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var37) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var36)) {
                            case -173488214:
                                var36 = 704674162 ^ var36;
                                break;
                            case -169001974:
                                var36 = 705218054 ^ var36;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1515516869) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                case 35592256:
                                    var36 = 1698017029 ^ var36;
                                    return;
                                case 930862033:
                                    return;
                                case 1184509187:
                                default:
                                    break label130;
                                case 1301345742:
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -692524973) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1580289032 ^ var36)) {
                        int var10000 = 773988455 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1515516869
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (686372003 ^ var36)) {
                            var10000 = 1353708508 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -169001974
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (236537092 ^ var36)) {
                                var10000 = 1031935495 ^ var36;
                                throw new IOException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -913320703) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1095614773 ^ var36)) {
                    int var47 = 2086364436 ^ var36;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 738482731
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2081273599 ^ var36)) {
                        var47 = 1728598174 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 517802168
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (788764276 ^ var36)) {
                            var47 = 1657730688 ^ var36;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 722078496) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (1412389605 ^ var36));

        int var50 = 431651963 ^ var36;
        throw new IOException("double");
    }

    public static void setSpeed(double par0) {
        int var20 = 467114932 ^ 280380228 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 824558120) {
            var20 = 1786538226 ^ var20;
            double var2 = par0;
            Minecraft var4 = mc;
            EntityPlayerSP var7 = var4.thePlayer;
            float var8 = var7.rotationYaw;
            Minecraft var5 = mc;
            EntityPlayerSP var9 = var5.thePlayer;
            MovementInput var10 = var9.movementInput;
            float var11 = var10.moveStrafe;
            double var12 = var11;
            Minecraft var6 = mc;
            EntityPlayerSP var14 = var6.thePlayer;
            MovementInput var15 = var14.movementInput;
            float var16 = var15.moveForward;
            double var17 = var16;
            setSpeed(var2, var8, var12, var17);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1657177531) {
                var20 = 455991457 ^ var20;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1657177531) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1997516985 ^ var20)) {
                        int var23 = 478836122 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1146519373
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (166392208 ^ var20)) {
                            var23 = 835331474 ^ var20;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 824558120) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1820074218 ^ var20));

            int var10000 = 1578165108 ^ var20;
            throw new RuntimeException("double");
        }
    }

    public static void setSpeed(C195 par0, double par1, float par2, double par3, double par4) {
        int var17 = 1279050860 ^ 1400573998 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1877629000) {
            var17 = 377792153 ^ var17;
            C195 var8 = par0;
            double var9 = par1;
            float var11 = (float)par3;
            double var12 = par4;
            double var14 = par41;
            m1560(var8, var9, var11, var12, var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 607163248) {
                var17 = 1069722449 ^ var17;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -635057671) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2084472465 ^ var17)) {
                        int var20 = 350252995 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 607163248
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1163323878 ^ var17)) {
                            var20 = 360573917 ^ var17;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1877629000) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (657665817 ^ var17));

            int var10000 = 1974320140 ^ var17;
            throw new RuntimeException("double");
        }
    }

    public static void setSpeed(C195 par0, double par1) {
        int var22 = 1723973999 ^ 16511706 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1543149571) {
            var22 ^= 1423506054;
            C195 var3 = par0;
            double var4 = par1;
            Minecraft var6 = mc;
            EntityPlayerSP var9 = var6.thePlayer;
            float var10 = var9.rotationYaw;
            Minecraft var7 = mc;
            EntityPlayerSP var11 = var7.thePlayer;
            MovementInput var12 = var11.movementInput;
            float var13 = var12.moveStrafe;
            double var14 = var13;
            Minecraft var8 = mc;
            EntityPlayerSP var16 = var8.thePlayer;
            MovementInput var17 = var16.movementInput;
            float var18 = var17.moveForward;
            double var19 = var18;
            setSpeed(var3, var4, var10, var14, var19);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -46314447) {
                var22 = 1793959204 ^ var22;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1543149571) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1968762456 ^ var22)) {
                int var10000 = 957855839 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -46314447
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1849734775 ^ var22)) {
                    var10000 = 1680512363 ^ var22;
                    throw new IOException();
                }
            }
        }
    }

    public static double getBaseMoveSpeed() {
        int var68;
        label65: {
            var68 = 1248959235 ^ 1467355165 ^ 222650549;
            var68 = 346634644 ^ var68;
            Minecraft var0 = mc;
            EntityPlayerSP var10 = var0.thePlayer;
            PlayerCapabilities var11 = var10.capabilities;
            float var12 = var11.getWalkSpeed();
            double var13 = var12;
            double var2 = 2.873;
            double var15 = var13 * var2;
            double var8 = var15;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 660509176) {
                var68 = 1294821135 ^ var68;
                Minecraft var17 = mc;
                EntityPlayerSP var18 = var17.thePlayer;
                Potion var1 = Potion.moveSlowdown;
                byte var19 = var18.isPotionActive(var1);
                if (var19 != (1237759280 ^ var68)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 1312139650) {
                        break label65;
                    }

                    var68 ^= 1076806260;
                    double var20 = var8;
                    double var34 = 1.0;
                    double var4 = 0.2;
                    Minecraft var6 = mc;
                    EntityPlayerSP var48 = var6.thePlayer;
                    Potion var7 = Potion.moveSlowdown;
                    PotionEffect var49 = var48.getActivePotionEffect(var7);
                    int var50 = var49.getAmplifier();
                    byte var61 = (byte)(166229829 ^ var68);
                    int var51 = var50 + var61;
                    double var52 = var51;
                    double var42 = var4 * var52;
                    double var36 = var34 + var42;
                    double var22 = var20 / var36;
                    var8 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 1329838624) {
                        break label65;
                    }

                    var68 ^= 1377998839;
                } else {
                    var68 ^= 302798211;
                }

                Minecraft var24 = mc;
                EntityPlayerSP var25 = var24.thePlayer;
                Potion var33 = Potion.moveSpeed;
                byte var26 = var25.isPotionActive(var33);
                if (var26 == (1540022451 ^ var68)) {
                    var68 = m1563(var68, 280609797);
                    return var8;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != -564722278) {
                    break label65;
                }

                var68 = 1592343510 ^ var68;
                double var27 = var8;
                double var38 = 1.0;
                double var44 = 0.2;
                Minecraft var54 = mc;
                EntityPlayerSP var55 = var54.thePlayer;
                Potion var62 = Potion.moveSpeed;
                PotionEffect var56 = var55.getActivePotionEffect(var62);
                int var57 = var56.getAmplifier();
                byte var63 = (byte)(86236004 ^ var68);
                int var58 = var57 + var63;
                double var59 = var58;
                double var46 = var44 * var59;
                double var40 = var38 + var46;
                double var29 = var27 * var40;
                var8 = var29;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 689888040) {
                    var68 = 1313931219 ^ var68;
                    return var8;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 660509176) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (410290859 ^ var68)) {
                    int var10000 = 234013559 ^ var68;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 689888040
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (274299277 ^ var68)) {
                        var10000 = 1955498099 ^ var68;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 1329838624) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (31286818 ^ var68)) {
                int var72 = 321739674 ^ var68;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1536763314
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (765032863 ^ var68)) {
                    var72 = 776877402 ^ var68;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -564722278
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (92919515 ^ var68)) {
                        var72 = 1601463670 ^ var68;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1312139650
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1703028612 ^ var68)) {
                            var72 = 1406955371 ^ var68;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    public static void sendFlyingCapabilities(boolean par0, boolean par1) {
        int var12 = 418057246 ^ 833421977 ^ 222650549;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 538669457) {
            var12 = 648181759 ^ var12;
            PlayerCapabilities var2 = new PlayerCapabilities();
            PlayerCapabilities var4 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 352898664) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 352898664) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1801676398 ^ var12));

                int var20 = 790094461 ^ var12;
                throw new IOException("double");
            }

            var12 = 164204632 ^ var12;
            PlayerCapabilities var5 = var4;
            boolean var8 = par0;
            var5.isFlying = var8;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1531202728) {
                var12 ^= 1163491354;
                PlayerCapabilities var6 = var4;
                boolean var9 = par1;
                var6.allowFlying = var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1905233018) {
                    var12 = 48571902 ^ var12;
                    PlayerCapabilities var3 = var4;
                    C13PacketPlayerAbilities var7 = new C13PacketPlayerAbilities(var3);
                    C74.sendPacketNoEvent(var7);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1722196874) {
                        var12 = 623714928 ^ var12;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1722196874) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1739675798 ^ var12));

                    int var19 = 1501893819 ^ var12;
                    throw new RuntimeException("double");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 538669457) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1170149248 ^ var12)) {
                int var10000 = 1810932444 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1531202728
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1962526912 ^ var12)) {
                    var10000 = 566281182 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1339011083
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (514001906 ^ var12)) {
                        var10000 = 1111745094 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1905233018
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (864340923 ^ var12)) {
                            var10000 = 208370208 ^ var12;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public static double getBaseMoveSpeed2() {
        int var71;
        label192: {
            label177: {
                label176: {
                    label181: {
                        var71 = 1672098990 ^ 877623728 ^ 222650549;
                        var71 = 1708244833 ^ var71;
                        Minecraft var0 = mc;
                        EntityPlayerSP var9 = var0.thePlayer;
                        PlayerCapabilities var10 = var9.capabilities;
                        float var11 = var10.getWalkSpeed();
                        double var12 = var11;
                        Minecraft var2 = mc;
                        EntityPlayerSP var33 = var2.thePlayer;
                        byte var34 = var33.isSprinting();
                        double var35;
                        if (var34 != (1064407754 ^ var71)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -74672559) {
                                break label176;
                            }

                            var71 ^= 1036036056;
                            var35 = 2.873;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 361343120) {
                                break label176;
                            }

                            label164:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                    case 42345329:
                                        var71 ^= 395062541;
                                    case 1039530219:
                                        break label164;
                                    case 1279448635:
                                    default:
                                        break label176;
                                    case 1477641767:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var71) != 153504641) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var70) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var71)) {
                                    case -2025852960:
                                        var71 = m1563(var71, 1322058153);
                                        break;
                                    case -1444364040:
                                        var71 = m1563(var71, 1259856970);
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -245898582) {
                                break label177;
                            }

                            label156:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                    case 108205774:
                                        var71 ^= 144814215;
                                        break label156;
                                    case 1449354934:
                                    default:
                                        break label192;
                                    case 1556001629:
                                        break label156;
                                    case 1577044781:
                                }
                            }
                        } else {
                            label172:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                    case 183251734:
                                        var71 ^= 856525373;
                                        break label172;
                                    case 717408316:
                                        break;
                                    case 1052543189:
                                        break label172;
                                    case 1538154082:
                                    default:
                                        break label181;
                                }
                            }

                            var35 = 2.215;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1675675576) {
                                break label176;
                            }

                            var71 ^= 1526158373;
                        }

                        double var14 = var12 * var35;
                        double var7 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1269143918) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1269143918) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != (1405473434 ^ var71));

                            int var78 = 581840669 ^ var71;
                            throw new RuntimeException("double");
                        }

                        var71 ^= 459360266;
                        Minecraft var16 = mc;
                        EntityPlayerSP var17 = var16.thePlayer;
                        Potion var1 = Potion.moveSlowdown;
                        byte var18 = var17.isPotionActive(var1);
                        if (var18 != (1307182296 ^ var71)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1867523778) {
                                break label176;
                            }

                            var71 ^= 1766661662;
                            double var19 = var7;
                            double var37 = 1.0;
                            double var3 = 0.2;
                            Minecraft var5 = mc;
                            EntityPlayerSP var51 = var5.thePlayer;
                            Potion var6 = Potion.moveSlowdown;
                            PotionEffect var52 = var51.getActivePotionEffect(var6);
                            int var53 = var52.getAmplifier();
                            byte var64 = (byte)(614931143 ^ var71);
                            int var54 = var53 + var64;
                            double var55 = var54;
                            double var45 = var3 * var55;
                            double var39 = var37 + var45;
                            double var21 = var19 / var39;
                            var7 = var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 624481841) {
                                break label192;
                            }

                            var71 ^= 1981454541;
                        } else {
                            var71 ^= 525829843;
                        }

                        Minecraft var23 = mc;
                        EntityPlayerSP var24 = var23.thePlayer;
                        Potion var32 = Potion.moveSpeed;
                        byte var25 = var24.isPotionActive(var32);
                        if (var25 == (1388151307 ^ var71)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                    case 5208392:
                                        var71 = 339752571 ^ var71;
                                        return var7;
                                    case 39341071:
                                        break;
                                    case 235246641:
                                        return var7;
                                    case 718442861:
                                    default:
                                        break label177;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1779691430) {
                            var71 ^= 471417112;
                            double var26 = var7;
                            double var41 = 1.0;
                            double var47 = 0.2;
                            Minecraft var57 = mc;
                            EntityPlayerSP var58 = var57.thePlayer;
                            Potion var65 = Potion.moveSpeed;
                            PotionEffect var59 = var58.getActivePotionEffect(var65);
                            int var60 = var59.getAmplifier();
                            byte var66 = (byte)(1319420690 ^ var71);
                            int var61 = var60 + var66;
                            double var62 = var61;
                            double var49 = var47 * var62;
                            double var43 = var41 + var49;
                            double var28 = var26 * var43;
                            var7 = var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1965430938) {
                                var71 = 140080995 ^ var71;
                                return var7;
                            }
                            break label176;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1779691430) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1288888333 ^ var71)) {
                            int var75 = 781782366 ^ var71;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1444364040
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (410711512 ^ var71)) {
                                var75 = 814547244 ^ var71;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -74672559) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (325295965 ^ var71)) {
                        int var79 = 443381605 ^ var71;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1965430938
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (815847216 ^ var71)) {
                            var79 = 439955886 ^ var71;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -2025852960
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (2052807735 ^ var71)) {
                                var79 = 350376716 ^ var71;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1675675576
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1518069330 ^ var71)) {
                                    var79 = 228680916 ^ var71;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1867523778
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (372941144 ^ var71)) {
                                        var79 = 1048313564 ^ var71;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 361343120
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1637028800 ^ var71)) {
                                            var79 = 1607231800 ^ var71;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -245898582) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != (2076334819 ^ var71));

            int var77 = 1460573917 ^ var71;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 938320770) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1106982009 ^ var71)) {
                int var10000 = 927455933 ^ var71;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 624481841
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1081205463 ^ var71)) {
                    var10000 = 807858852 ^ var71;
                    throw new IOException("double");
                }
            }
        }
    }

    public static double getBaseMoveSpeedStupid() {
        int var33 = 525544233 ^ 107426790 ^ 222650549;
        var33 = 1556274920 ^ var33;
        double var0 = 0.2873;
        double var9 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1167930514) {
            var33 ^= 230116332;
            Minecraft var11 = mc;
            EntityPlayerSP var12 = var11.thePlayer;
            Potion var2 = Potion.moveSpeed;
            byte var13 = var12.isPotionActive(var2);
            if (var13 == (1157950846 ^ var33)) {
                var33 = 632413267 ^ var33;
                return var9;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 673672178) {
                var33 = 1576630948 ^ var33;
                double var14 = var9;
                double var3 = 1.0;
                double var5 = 0.2;
                Minecraft var7 = mc;
                EntityPlayerSP var24 = var7.thePlayer;
                Potion var8 = Potion.moveSpeed;
                PotionEffect var25 = var24.getActivePotionEffect(var8);
                int var26 = var25.getAmplifier();
                byte var30 = (byte)(419272667 ^ var33);
                int var27 = var26 + var30;
                double var28 = var27;
                double var22 = var5 * var28;
                double var20 = var3 + var22;
                double var16 = var14 * var20;
                var9 = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -940785968) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -940785968) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1843773247 ^ var33));

                    int var40 = 1429000003 ^ var33;
                    throw new IOException("double");
                }

                var33 = 2018027255 ^ var33;
                return var9;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1167930514) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1127453331 ^ var33)) {
                int var10000 = 1973455897 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 94996843
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1589753344 ^ var33)) {
                    var10000 = 722225502 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 673672178
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2089838161 ^ var33)) {
                        var10000 = 1351223136 ^ var33;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static boolean isOnGround(double par0) {
        int var22;
        label123: {
            var22 = 643275023 ^ 950382539 ^ 222650549;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1648708728) {
                var22 ^= 1438851460;
                Minecraft var2 = mc;
                WorldClient var11 = var2.theWorld;
                Minecraft var3 = mc;
                EntityPlayerSP var15 = var3.thePlayer;
                Minecraft var4 = mc;
                EntityPlayerSP var16 = var4.thePlayer;
                AxisAlignedBB var17 = var16.getEntityBoundingBox();
                double var5 = 0.0;
                double var7 = par0;
                double var19 = -var7;
                double var9 = 0.0;
                AxisAlignedBB var18 = var17.offset(var5, var19, var9);
                List var12 = var11.getCollidingBoundingBoxes(var15, var18);
                byte var13 = var12.isEmpty();
                if (var13 == (1182038005 ^ var22)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 866369450) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 866369450) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (393672741 ^ var22));

                        int var33 = 20436347 ^ var22;
                        throw new RuntimeException("double");
                    }

                    var22 ^= 247598480;
                    byte var34 = (byte)(1219918436 ^ var22);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1169412906) {
                        break label123;
                    }

                    var22 = m1563(var22, 740051745);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 50977753) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var23) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                            case -1956374662:
                                var22 = m1563(var22, 1660612572);
                                break;
                            case 626100771:
                                var22 = m1563(var22, 1463573623);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1665963623) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                case 66273284:
                                    var22 = 1693189176 ^ var22;
                                    return (boolean)var34;
                                case 345942290:
                                    break;
                                case 1165259118:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1143781286) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1267503658 ^ var22));

                                    int var29 = 1721610135 ^ var22;
                                    throw new IllegalAccessException("double");
                                case 1919119446:
                                    return (boolean)var34;
                            }
                        }
                    }
                } else {
                    label122: {
                        label113:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                case 126004564:
                                    break;
                                case 142732830:
                                    var22 ^= 1872163476;
                                case 584617141:
                                    break label113;
                                case 1359705295:
                                default:
                                    break label122;
                            }
                        }

                        byte var14 = (byte)(702711137 ^ var22);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1326721801) {
                            var22 = 2123951210 ^ var22;
                            return (boolean)var14;
                        }
                        break label123;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 626100771) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (801190536 ^ var22)) {
                    int var10000 = 2056508513 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1665963623
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1990490010 ^ var22)) {
                        var10000 = 358943580 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1648708728
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (759000662 ^ var22)) {
                            var10000 = 1399893398 ^ var22;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1169412906) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (190218428 ^ var22)) {
                int var30 = 1707377712 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1326721801
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1678833704 ^ var22)) {
                    var30 = 1245112130 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1956374662
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (2083886984 ^ var22)) {
                        var30 = 911718097 ^ var22;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static float getSpeed() {
        int var17 = 1809848628 ^ 848391134 ^ 222650549;
        var17 = 1517203329 ^ var17;
        Minecraft var0 = mc;
        EntityPlayerSP var2 = var0.thePlayer;
        if (var2 != null) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1926622960) {
                var17 ^= 175281781;
                Minecraft var3 = mc;
                WorldClient var4 = var3.theWorld;
                if (var4 != null) {
                    var17 = 228004807 ^ var17;
                    Minecraft var5 = mc;
                    EntityPlayerSP var6 = var5.thePlayer;
                    double var7 = var6.motionX;
                    Minecraft var1 = mc;
                    EntityPlayerSP var13 = var1.thePlayer;
                    double var14 = var13.motionZ;
                    double var9 = Math.hypot(var7, var14);
                    return (float)var9;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 557931864) {
                    var17 = 1467858231 ^ var17;
                    return 0.0F;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 557931864) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1432166291 ^ var17)) {
                    int var10000 = 1426665078 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1926622960
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1609237082 ^ var17)) {
                        var10000 = 1462595780 ^ var17;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            var17 = 1561275202 ^ var17;
            return 0.0F;
        }
    }

    public static float getMaxFallDist() {
        int var4;
        int var13;
        label78: {
            int var18 = 944778010 ^ 1755663536 ^ 222650549;
            var18 = 1549280088 ^ var18;
            Minecraft var0 = mc;
            EntityPlayerSP var3 = var0.thePlayer;
            var4 = var3.getMaxFallHeight();
            Minecraft var1 = mc;
            EntityPlayerSP var7 = var1.thePlayer;
            Potion var2 = Potion.jump;
            byte var8 = var7.isPotionActive(var2);
            if (var8 != (31990855 ^ var18)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 255926840) {
                    var18 = 1500337421 ^ var18;
                    Minecraft var9 = mc;
                    EntityPlayerSP var10 = var9.thePlayer;
                    Potion var14 = Potion.jump;
                    PotionEffect var11 = var10.getActivePotionEffect(var14);
                    int var12 = var11.getAmplifier();
                    byte var15 = (byte)(1485140299 ^ var18);
                    var13 = var12 + var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1003779502) {
                        var18 = m1563(var18, 820066677);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var18) != 172106654) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var19) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var18)) {
                                case -1300032941:
                                    var18 = 1470745879 ^ var18;
                                    break;
                                case 1126318587:
                                    var18 = m1563(var18, 1235085154);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 265124585) {
                            var18 = 133288901 ^ var18;
                            break label78;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1003779502) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1240147784 ^ var18)) {
                            int var10000 = 920585223 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1300032941
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (42647173 ^ var18)) {
                                var10000 = 1158308367 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 265124585
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1972547802 ^ var18)) {
                                    var10000 = 272056269 ^ var18;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            } else {
                var18 ^= 1011493067;
                var13 = (byte)(1034030220 ^ var18);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -317692831) {
                    var18 = 464154644 ^ var18;
                    break label78;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 809755841) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (2098891344 ^ var18)) {
                    int var27 = 2073445418 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -317692831
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (703727353 ^ var18)) {
                        var27 = 948351800 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 255926840
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (479345379 ^ var18)) {
                            var27 = 1553291407 ^ var18;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        int var5 = var4 + var13;
        return var5;
    }

    private static void m1560(C195 par0, double par1, float par2, double par3, double par4) {
        int var165;
        label650: {
            label715: {
                label647: {
                    label710: {
                        label645: {
                            label644: {
                                label643: {
                                    label642: {
                                        label670: {
                                            var165 = 1734145799 ^ 2023133225 ^ 222650549;
                                            label587:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -1804059432) {
                                                var165 = 805367728 ^ var165;
                                                double var8 = par41;
                                                double var12 = 0.0;
                                                double var225;
                                                int var26 = (var225 = var8 - var12) == 0.0
                                                    ? 0
                                                    : (var225 < 0.0 ? -1 : 1);
                                                if (var26 != (579856427 ^ var165)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 343884121) {
                                                        break label643;
                                                    }

                                                    var165 = 1679814720 ^ var165;
                                                    double var27 = par4;
                                                    double var114 = 0.0;
                                                    double var226;
                                                    int var29 = (var226 = var27 - var114) == 0.0
                                                        ? 0
                                                        : (var226 < 0.0 ? -1 : 1);
                                                    if (var29 > (1183848555 ^ var165)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 880853850) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != -488383976
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    == (2016557714 ^ var165)) {
                                                                    int var198 = 2080107490 ^ var165;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            == 880853850
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            == (1716829095 ^ var165)) {
                                                                        var198 = 588745005 ^ var165;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var165 = 315026692 ^ var165;
                                                        float var96 = (float)par3;
                                                        double var110 = par41;
                                                        double var146 = 0.0;
                                                        double var227;
                                                        int var112 = (var227 = var110 - var146) == 0.0
                                                            ? 0
                                                            : (var227 < 0.0 ? -1 : 1);
                                                        float var113;
                                                        if (var112 > (1414985071 ^ var165)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                != -1565021318) {
                                                                break label650;
                                                            }

                                                            var165 = 992754629 ^ var165;
                                                            var113 = -45.0F;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 2077652307
                                                                )
                                                             {
                                                                break label587;
                                                            }

                                                            var165 = 577570708 ^ var165;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)
                                                                    != 90069247) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var161) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var165)) {
                                                                    case -1092740072:
                                                                        var165 = m1563(var165, 1024693899);
                                                                        break;
                                                                    case 1757301234:
                                                                        var165 = 1742707766 ^ var165;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1447209025
                                                                )
                                                             {
                                                                break label644;
                                                            }

                                                            var165 = m1563(var165, 727616281);
                                                        } else {
                                                            label620:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                                    case 57159633:
                                                                        var165 ^= 1767629783;
                                                                        break label620;
                                                                    case 603759935:
                                                                        break;
                                                                    case 1194448907:
                                                                    default:
                                                                        break label645;
                                                                    case 1885767035:
                                                                        break label620;
                                                                }
                                                            }

                                                            var113 = 45.0F;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -395790911
                                                                )
                                                             {
                                                                break label642;
                                                            }

                                                            var165 = 1016842409 ^ var165;
                                                        }

                                                        float var97 = var96 + var113;
                                                        par3 = (double)var97;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 213315720) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != 213315720
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != (392551056 ^ var165)
                                                            );

                                                            int var197 = 1342287147 ^ var165;
                                                            throw new IOException("double");
                                                        }

                                                        var165 = m1563(var165, 499819858);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var165) != 116601485) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var160) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var165)) {
                                                                case -608783678:
                                                                    var165 = m1563(var165, 1889889243);
                                                                    break;
                                                                case -488383976:
                                                                    var165 = m1563(var165, 932169408);
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1587407897) {
                                                            break label715;
                                                        }

                                                        var165 = m1563(var165, 1898641450);
                                                    } else {
                                                        var165 = 1338443919 ^ var165;
                                                        double var30 = par4;
                                                        double var116 = 0.0;
                                                        double var228;
                                                        int var32 = (var228 = var30 - var116) == 0.0
                                                            ? 0
                                                            : (var228 < 0.0 ? -1 : 1);
                                                        if (var32 < (156700900 ^ var165)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1253607200
                                                                )
                                                             {
                                                                break label647;
                                                            }

                                                            var165 = 640802866 ^ var165;
                                                            float var33 = (float)par3;
                                                            double var10 = par41;
                                                            double var14 = 0.0;
                                                            double var229;
                                                            int var98 = (var229 = var10 - var14) == 0.0
                                                                ? 0
                                                                : (var229 < 0.0 ? -1 : 1);
                                                            float var99;
                                                            if (var98 > (795275478 ^ var165)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != 2067236529) {
                                                                    break label715;
                                                                }

                                                                var165 = 1306326765 ^ var165;
                                                                var99 = 45.0F;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != 365965787) {
                                                                    break label710;
                                                                }

                                                                var165 = 1598087749 ^ var165;

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)
                                                                        != 135669582) {
                                                                        throw null;
                                                                    }

                                                                    throw new IOException();
                                                                } catch (IOException var159) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var165)) {
                                                                        case -1532248488:
                                                                            var165 = 97869074 ^ var165;
                                                                            break;
                                                                        case -271113231:
                                                                            var165 = 750440103 ^ var165;
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != -1979623736) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                                != -1979623736
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            != (445529013 ^ var165)
                                                                    );

                                                                    int var10000 = 1120669016 ^ var165;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var165 = m1563(var165, 578590127);
                                                            } else {
                                                                var165 = 905538477 ^ var165;
                                                                var99 = -45.0F;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != -721626152) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                                != -721626152
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            != (1491471344 ^ var165)
                                                                    );

                                                                    int var184 = 482150439 ^ var165;
                                                                    throw new IOException("double");
                                                                }

                                                                var165 = 698557453 ^ var165;
                                                            }

                                                            float var34 = var33 + var99;
                                                            par3 = (double)var34;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                != -1712981071) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            != -1712981071
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != (628699573 ^ var165)
                                                                );

                                                                int var183 = 296369566 ^ var165;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var165 = 1774582495 ^ var165;
                                                        } else {
                                                            label633:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                                    case 35174894:
                                                                        var165 ^= 1403934029;
                                                                    case 1055677531:
                                                                        break label633;
                                                                    case 1540951723:
                                                                        break;
                                                                    case 2017359312:
                                                                    default:
                                                                        break label647;
                                                                }
                                                            }
                                                        }
                                                    }

                                                    double var35 = 0.0;
                                                    par4 = var35;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -674615990) {
                                                        break label710;
                                                    }

                                                    var165 = 77779729 ^ var165;
                                                    double var37 = par41;
                                                    double var118 = 0.0;
                                                    double var230;
                                                    int var39 = (var230 = var37 - var118) == 0.0
                                                        ? 0
                                                        : (var230 < 0.0 ? -1 : 1);
                                                    if (var39 > (1583060664 ^ var165)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -220416574) {
                                                            break label715;
                                                        }

                                                        var165 = 1252123319 ^ var165;
                                                        double var94 = 1.0;
                                                        par41 = var94;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1479303048) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != -1479303048
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != (1850338757 ^ var165)
                                                            );

                                                            int var191 = 1476119893 ^ var165;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        label594:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                                case 145052711:
                                                                    var165 ^= 1308428658;
                                                                    break label594;
                                                                case 148569679:
                                                                default:
                                                                    break label587;
                                                                case 1088821838:
                                                                    break label594;
                                                                case 1864612627:
                                                            }
                                                        }

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var165) != 209639973) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var158) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var165)) {
                                                                case -1681696207:
                                                                    var165 = m1563(var165, 1443633548);
                                                                    break;
                                                                case -935597078:
                                                                    var165 = 1014173623 ^ var165;
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 732141139) {
                                                            break label650;
                                                        }

                                                        var165 ^= 658133871;
                                                    } else {
                                                        label609:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                                case 114371167:
                                                                    var165 ^= 1814139819;
                                                                case 184110876:
                                                                    break label609;
                                                                case 1034062942:
                                                                default:
                                                                    break label715;
                                                                case 1906864312:
                                                            }
                                                        }

                                                        double var40 = par41;
                                                        double var120 = 0.0;
                                                        double var231;
                                                        int var42 = (var231 = var40 - var120) == 0.0
                                                            ? 0
                                                            : (var231 < 0.0 ? -1 : 1);
                                                        if (var42 < (846857491 ^ var165)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                != -1815074663) {
                                                                break label670;
                                                            }

                                                            var165 = 1092108605 ^ var165;
                                                            double var43 = -1.0;
                                                            par41 = var43;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                != -1693310605) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                            != -1693310605
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != (985619712 ^ var165)
                                                                );

                                                                int var192 = 879206084 ^ var165;
                                                                throw new IOException("double");
                                                            }

                                                            var165 = 824993163 ^ var165;
                                                        } else {
                                                            label602:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                                    case 13995638:
                                                                        break;
                                                                    case 30170030:
                                                                        var165 ^= 1882465462;
                                                                        break label602;
                                                                    case 1912574462:
                                                                    default:
                                                                        break label670;
                                                                    case 1999836435:
                                                                        break label602;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    var165 = m1563(var165, 1623312782);
                                                }

                                                double var45 = par4;
                                                double var122 = 0.0;
                                                double var232;
                                                int var47 = (var232 = var45 - var122) == 0.0
                                                    ? 0
                                                    : (var232 < 0.0 ? -1 : 1);
                                                if (var47 > (1112416677 ^ var165)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 309398826) {
                                                        break label642;
                                                    }

                                                    var165 = 520025264 ^ var165;
                                                    double var48 = 1.0;
                                                    par4 = var48;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -444159830) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -444159830
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                != (2030739437 ^ var165)
                                                        );

                                                        int var200 = 1574458353 ^ var165;
                                                        throw new IOException("double");
                                                    }

                                                    var165 = 1028759606 ^ var165;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var165) != 228897554) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var157) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var165)) {
                                                            case 252422427:
                                                                var165 = m1563(var165, 40272522);
                                                                break;
                                                            case 1497598896:
                                                                var165 = m1563(var165, 1756333791);
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 473939275) {
                                                        break label643;
                                                    }

                                                    label576:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var165)) {
                                                            case 14093392:
                                                                var165 ^= 839546185;
                                                            case 977667436:
                                                                break label576;
                                                            case 1565277565:
                                                            default:
                                                                break label643;
                                                            case 1711483891:
                                                        }
                                                    }
                                                } else {
                                                    var165 = m1563(var165, 537782);
                                                    double var89 = par4;
                                                    double var144 = 0.0;
                                                    double var233;
                                                    int var91 = (var233 = var89 - var144) == 0.0
                                                        ? 0
                                                        : (var233 < 0.0 ? -1 : 1);
                                                    if (var91 < (1111889171 ^ var165)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 305178778) {
                                                            break label644;
                                                        }

                                                        var165 = 1656878327 ^ var165;
                                                        double var92 = -1.0;
                                                        par4 = var92;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 71241505) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        != 71241505
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    != (1670559798 ^ var165)
                                                            );

                                                            int var201 = 305138783 ^ var165;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var165 = 1896506116 ^ var165;
                                                    } else {
                                                        var165 = 332109811 ^ var165;
                                                    }
                                                }

                                                float var50 = (float)par3;
                                                float var100 = 90.0F;
                                                float var51 = var50 + var100;
                                                double var52 = var51;
                                                double var54 = Math.toRadians(var52);
                                                double var56 = Math.cos(var54);
                                                double var18 = var56;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1939073278) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1939073278) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                            != (1456973208 ^ var165)
                                                    );

                                                    int var224 = 357655755 ^ var165;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var165 = 981874479 ^ var165;
                                                float var58 = (float)par3;
                                                float var101 = 90.0F;
                                                float var59 = var58 + var101;
                                                double var60 = var59;
                                                double var62 = Math.toRadians(var60);
                                                double var64 = Math.sin(var62);
                                                double var20 = var64;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1482534523) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1482534523) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                            != (460639131 ^ var165)
                                                    );

                                                    int var223 = 733866099 ^ var165;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var165 = 1458605084 ^ var165;
                                                double var66 = par41;
                                                double var124 = par1;
                                                double var68 = var66 * var124;
                                                double var126 = var18;
                                                double var70 = var68 * var126;
                                                double var128 = par4;
                                                double var16 = par1;
                                                double var130 = var128 * var16;
                                                double var148 = var20;
                                                double var132 = var130 * var148;
                                                double var72 = var70 + var132;
                                                double var22 = var72;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -270938471) {
                                                    var165 ^= 1702226984;
                                                    double var74 = par41;
                                                    double var134 = par1;
                                                    double var76 = var74 * var134;
                                                    double var136 = var20;
                                                    double var78 = var76 * var136;
                                                    double var138 = par4;
                                                    double var150 = par1;
                                                    double var140 = var138 * var150;
                                                    double var152 = var18;
                                                    double var142 = var140 * var152;
                                                    double var80 = var78 - var142;
                                                    double var24 = var80;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -998854694) {
                                                        var165 = 1103480152 ^ var165;
                                                        C195 var82 = par0;
                                                        if (var82 == null) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -900168424
                                                                )
                                                             {
                                                                var165 = 387369401 ^ var165;
                                                                Minecraft var83 = mc;
                                                                EntityPlayerSP var84 = var83.thePlayer;
                                                                double var102 = var22;
                                                                var84.motionX = var102;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                    == 1928251600) {
                                                                    var165 = 2118124033 ^ var165;
                                                                    Minecraft var85 = mc;
                                                                    EntityPlayerSP var86 = var85.thePlayer;
                                                                    double var104 = var24;
                                                                    var86.motionZ = var104;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                        == -2131830565) {
                                                                        var165 = 1222523988 ^ var165;

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var165
                                                                                )
                                                                                != 234596586) {
                                                                                throw null;
                                                                            }

                                                                            throw new RuntimeException();
                                                                        } catch (RuntimeException var156) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var165
                                                                            )) {
                                                                                case -971031943:
                                                                                    var165 = 1438495345 ^ var165;
                                                                                    break;
                                                                                case 269845059:
                                                                                    var165 = 259843446 ^ var165;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalAccessException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var165
                                                                                )
                                                                                != 1811065331) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var165
                                                                                            )
                                                                                            != 1811065331
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var165
                                                                                        )
                                                                                        != (1116091226 ^ var165)
                                                                                );

                                                                                int var222 = 1152449383 ^ var165;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var165 = 1856078918 ^ var165;
                                                                            return;
                                                                        }
                                                                    }
                                                                    break label710;
                                                                }
                                                                break label645;
                                                            }
                                                            break label644;
                                                        }

                                                        var165 = m1563(var165, 1424403400);
                                                        C195 var87 = par0;
                                                        double var106 = var22;
                                                        var87.setX(var106);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1835916122) {
                                                            var165 = 1154031788 ^ var165;
                                                            C195 var88 = par0;
                                                            double var108 = var24;
                                                            var88.setZ(var108);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1260707384
                                                                )
                                                             {
                                                                var165 = 180046527 ^ var165;
                                                                return;
                                                            }
                                                            break label644;
                                                        }
                                                        break label643;
                                                    }
                                                    break label642;
                                                }
                                                break label670;
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1804059432) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (361173067 ^ var165)) {
                                                    int var186 = 919748332 ^ var165;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 2077652307
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                            == (1703770559 ^ var165)) {
                                                        var186 = 1415428680 ^ var165;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1815074663) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (985614050 ^ var165)) {
                                                int var202 = 606843897 ^ var165;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -270938471
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                        == (1375882368 ^ var165)) {
                                                    var202 = 422038718 ^ var165;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1757301234
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                            == (558025851 ^ var165)) {
                                                        var202 = 1406817279 ^ var165;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -395790911) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1584820582 ^ var165)) {
                                            int var205 = 1564466123 ^ var165;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -998854694
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1690751284 ^ var165)) {
                                                var205 = 1170070082 ^ var165;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 309398826
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                        == (1689190933 ^ var165)) {
                                                    var205 = 181781455 ^ var165;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -1681696207) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (623815184 ^ var165)) {
                                        int var208 = 1812939668 ^ var165;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -971031943
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1861735494 ^ var165)) {
                                            var208 = 412694893 ^ var165;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 473939275
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (161881882 ^ var165)) {
                                                var208 = 652886632 ^ var165;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -1532248488
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                        == (1069687819 ^ var165)) {
                                                    var208 = 1237988781 ^ var165;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1835916122
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                            == (814670434 ^ var165)) {
                                                        var208 = 419305904 ^ var165;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 343884121
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165)
                                                                == (1480799586 ^ var165)) {
                                                            var208 = 1103254340 ^ var165;
                                                            throw new IllegalAccessException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 305178778) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (906963321 ^ var165)) {
                                    int var214 = 1054936883 ^ var165;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1447209025
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (116432604 ^ var165)) {
                                        var214 = 397027790 ^ var165;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -900168424
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1325683792 ^ var165)) {
                                            var214 = 2117617908 ^ var165;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1260707384
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1857812011 ^ var165)) {
                                                var214 = 1313566671 ^ var165;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1928251600) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != (1760086197 ^ var165));

                        int var218 = 910486135 ^ var165;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 365965787) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1428201712 ^ var165)) {
                            int var219 = 122670454 ^ var165;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -674615990
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (904178399 ^ var165)) {
                                var219 = 15380831 ^ var165;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -2131830565
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1823973218 ^ var165)) {
                                    var219 = 2092549496 ^ var165;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 1253607200) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != (1832561973 ^ var165));

                int var185 = 1415360922 ^ var165;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != -220416574) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1211199008 ^ var165)) {
                    int var193 = 453505695 ^ var165;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 2067236529
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (732660758 ^ var165)) {
                        var193 = 1946081508 ^ var165;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -608783678
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1219484219 ^ var165)) {
                            var193 = 1586721404 ^ var165;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 1587407897
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (459718534 ^ var165)) {
                                var193 = 1191375953 ^ var165;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) != 732141139) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (799538894 ^ var165)) {
                int var188 = 778549222 ^ var165;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == -1565021318
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1574181193 ^ var165)) {
                    var188 = 1951385131 ^ var165;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == 252422427
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var165) == (1366018223 ^ var165)) {
                        var188 = 473786899 ^ var165;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public static void strafe(double par0) {
        int var26;
        label58: {
            var26 = 1363724109 ^ 382268497 ^ 222650549;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1445633354) {
                var26 ^= 1996239482;
                byte var2 = isMoving();
                if (var2 == (1010393555 ^ var26)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                            case 78582193:
                                var26 = 1552339065 ^ var26;
                                return;
                            case 160576835:
                                break;
                            case 320470519:
                            default:
                                break label58;
                            case 414526499:
                                return;
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -506786151) {
                    var26 ^= 909514242;
                    Minecraft var7 = mc;
                    EntityPlayerSP var8 = var7.thePlayer;
                    double var3 = m1561();
                    double var11 = Math.cos(var3);
                    double var5 = par0;
                    double var13 = var11 * var5;
                    var8.motionZ = var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1350286984) {
                        var26 ^= 1632482297;
                        Minecraft var9 = mc;
                        EntityPlayerSP var10 = var9.thePlayer;
                        double var15 = m1561();
                        double var17 = Math.sin(var15);
                        double var19 = -var17;
                        double var23 = par0;
                        double var21 = var19 * var23;
                        var10.motionX = var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1511399747) {
                            var26 = 201160066 ^ var26;
                            return;
                        }
                        break label58;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1445633354) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (654885250 ^ var26)) {
                    int var10000 = 1011672982 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1350286984
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1118010286 ^ var26)) {
                        var10000 = 1095229458 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 100502867
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (886154796 ^ var26)) {
                            var10000 = 107109512 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -506786151
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1715942492 ^ var26)) {
                                var10000 = 273200098 ^ var26;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1511399747) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1451286056 ^ var26));

        int var32 = 86436562 ^ var26;
        throw new RuntimeException("double");
    }

    public static void strafe() {
        int var3 = 1012029099 ^ 676513338 ^ 222650549;
        var3 = 2090056374 ^ var3;
        double var0 = speed();
        strafe(var0);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 783438995) {
            var3 = 395341004 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != -1842269453) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (237844986 ^ var3)) {
                    int var10000 = 702983165 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 783438995
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (294509598 ^ var3)) {
                        var10000 = 1182664492 ^ var3;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static double speed() {
        int var11 = 1346400306 ^ 1867289832 ^ 222650549;
        var11 = 403499036 ^ var11;
        Minecraft var0 = mc;
        EntityPlayerSP var2 = var0.thePlayer;
        double var3 = var2.motionX;
        Minecraft var1 = mc;
        EntityPlayerSP var7 = var1.thePlayer;
        double var8 = var7.motionZ;
        return Math.hypot(var3, var8);
    }

    private static double m1561() {
        double var7;
        label608: {
            int var87;
            label658: {
                label605: {
                    label604: {
                        label603: {
                            label602: {
                                label601: {
                                    label659: {
                                        label654: {
                                            label597: {
                                                label655: {
                                                    label622: {
                                                        var87 = 1480518985 ^ 1257719235 ^ 222650549;
                                                        var87 = 2089048316 ^ var87;
                                                        Minecraft var0 = mc;
                                                        EntityPlayerSP var9 = var0.thePlayer;
                                                        float var10 = var9.getRealYaw();
                                                        float var4 = var10;
                                                        label547:
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 407143963) {
                                                            var87 = 1445237536 ^ var87;
                                                            Minecraft var11 = mc;
                                                            EntityPlayerSP var12 = var11.thePlayer;
                                                            float var13 = var12.moveForward;
                                                            float var5 = var13;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1453318375
                                                                )
                                                             {
                                                                break label622;
                                                            }

                                                            var87 = 373400116 ^ var87;
                                                            Minecraft var14 = mc;
                                                            EntityPlayerSP var15 = var14.thePlayer;
                                                            float var16 = var15.moveStrafing;
                                                            float var6 = var16;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 460132025) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != 460132025
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != (1089949422 ^ var87)
                                                                );

                                                                int var141 = 829379976 ^ var87;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var87 = 1385654842 ^ var87;
                                                            float var17 = var4;
                                                            double var18 = var17;
                                                            var7 = var18;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1881776277
                                                                )
                                                             {
                                                                break label655;
                                                            }

                                                            var87 = 1228237530 ^ var87;
                                                            float var20 = var5;
                                                            float var1 = 0.0F;
                                                            float var143;
                                                            int var21 = (var143 = var20 - var1) == 0.0F
                                                                ? 0
                                                                : (var143 < 0.0F ? -1 : 1);
                                                            if (var21 != (953131319 ^ var87)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                    != -964884039) {
                                                                    break label601;
                                                                }

                                                                var87 = 648708244 ^ var87;
                                                                float var22 = var6;
                                                                float var55 = 0.0F;
                                                                float var144;
                                                                int var23 = (var144 = var22 - var55) == 0.0F
                                                                    ? 0
                                                                    : (var144 < 0.0F ? -1 : 1);
                                                                if (var23 > (509944227 ^ var87)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != -215413480) {
                                                                        break label654;
                                                                    }

                                                                    var87 = 1748228151 ^ var87;
                                                                    double var24 = var7;
                                                                    float var2 = var5;
                                                                    float var3 = 0.0F;
                                                                    float var145;
                                                                    int var59 = (var145 = var2 - var3) == 0.0F
                                                                        ? 0
                                                                        : (var145 < 0.0F ? -1 : 1);
                                                                    double var62;
                                                                    if (var59 <= (1985411476 ^ var87)) {
                                                                        var87 = m1563(var87, 114255777);
                                                                        var62 = 45.0;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != -2066943573) {
                                                                            break label604;
                                                                        }

                                                                        var87 = 1117193424 ^ var87;
                                                                    } else {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != -1296577373) {
                                                                            break label601;
                                                                        }

                                                                        var87 = 1799581266 ^ var87;
                                                                        var62 = -45.0;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != -391332304) {
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var87
                                                                                        )
                                                                                        != -391332304
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var87
                                                                                    )
                                                                                    == (589399334 ^ var87)) {
                                                                                    int var109 = 1286576221 ^ var87;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var87
                                                                                            )
                                                                                            == -1058982726
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var87
                                                                                            )
                                                                                            == (2035599321 ^ var87)) {
                                                                                        var109 = 1634090280 ^ var87;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        label584:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var87
                                                                            )) {
                                                                                case 88474012:
                                                                                    break label584;
                                                                                case 111313161:
                                                                                default:
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var87
                                                                                                )
                                                                                                != -1499656653
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var87
                                                                                            )
                                                                                            == (2121506499 ^ var87)) {
                                                                                            int var107 = 1150267936
                                                                                                ^ var87;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var87
                                                                                                    )
                                                                                                    == 738293682
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var87
                                                                                                    )
                                                                                                    == (
                                                                                                        910307785
                                                                                                            ^ var87
                                                                                                    )) {
                                                                                                var107 = 1196872530
                                                                                                    ^ var87;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                case 140102426:
                                                                                    var87 ^= 208580804;
                                                                                    break label584;
                                                                                case 192843318:
                                                                            }
                                                                        }

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)
                                                                                != 31361768) {
                                                                                throw null;
                                                                            }

                                                                            throw new RuntimeException();
                                                                        } catch (RuntimeException var85) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var87
                                                                            )) {
                                                                                case -1948698608:
                                                                                    var87 = m1563(var87, 1960498847);
                                                                                    break;
                                                                                case 137748626:
                                                                                    var87 = 614944143 ^ var87;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalAccessException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != 755993835) {
                                                                            break label547;
                                                                        }

                                                                        var87 = m1563(var87, 1471114104);
                                                                    }

                                                                    double var26 = var24 + var62;
                                                                    var7 = var26;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != -1871390935) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                    != -844143591
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                == (1687446432 ^ var87)) {
                                                                                int var113 = 570594938 ^ var87;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var87
                                                                                        )
                                                                                        == -1871390935
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var87
                                                                                        )
                                                                                        == (1774136896 ^ var87)) {
                                                                                    var113 = 1163286396 ^ var87;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var87 = m1563(var87, 1140356227);

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)
                                                                            != 214834195) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var84) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var87)) {
                                                                            case -1883802829:
                                                                                var87 = m1563(var87, 313639151);
                                                                                break;
                                                                            case -1058982726:
                                                                                var87 = m1563(var87, 995821598);
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 439972939) {
                                                                        break label658;
                                                                    }

                                                                    var87 = m1563(var87, 1130416703);
                                                                } else {
                                                                    label574:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)) {
                                                                            case 182710094:
                                                                                var87 ^= 2075628538;
                                                                                break label574;
                                                                            case 806993828:
                                                                                break;
                                                                            case 1252689807:
                                                                            default:
                                                                                break label602;
                                                                            case 1586550124:
                                                                                break label574;
                                                                        }
                                                                    }

                                                                    float var37 = var6;
                                                                    float var56 = 0.0F;
                                                                    float var146;
                                                                    int var38 = (var146 = var37 - var56) == 0.0F
                                                                        ? 0
                                                                        : (var146 < 0.0F ? -1 : 1);
                                                                    if (var38 < (1708307033 ^ var87)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != 781554379) {
                                                                            break label655;
                                                                        }

                                                                        var87 = 80963220 ^ var87;
                                                                        double var39 = var7;
                                                                        float var64 = var5;
                                                                        float var75 = 0.0F;
                                                                        float var147;
                                                                        int var65 = (var147 = var64 - var75) == 0.0F
                                                                            ? 0
                                                                            : (var147 < 0.0F ? -1 : 1);
                                                                        double var66;
                                                                        if (var65 > (1627509965 ^ var87)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != 135177835) {
                                                                                break label659;
                                                                            }

                                                                            var87 = 373414444 ^ var87;
                                                                            var66 = 45.0;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != -1174374645) {
                                                                                break label601;
                                                                            }

                                                                            label562:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var87
                                                                                )) {
                                                                                    case 118254483:
                                                                                        var87 ^= 1962013174;
                                                                                        break label562;
                                                                                    case 970540784:
                                                                                        break;
                                                                                    case 1528669497:
                                                                                        break label562;
                                                                                    case 1639898012:
                                                                                    default:
                                                                                        break label603;
                                                                                }
                                                                            }

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var87
                                                                                    )
                                                                                    != 58121364) {
                                                                                    throw null;
                                                                                }

                                                                                throw new IOException();
                                                                            } catch (IOException var83) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var87
                                                                                )) {
                                                                                    case 495974584:
                                                                                        var87 ^= 101092911;
                                                                                        break;
                                                                                    case 1453729458:
                                                                                        var87 ^= 1331934702;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != 767265216) {
                                                                                break label601;
                                                                            }

                                                                            label555:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var87
                                                                                )) {
                                                                                    case 89915283:
                                                                                        var87 ^= 827734979;
                                                                                        break label555;
                                                                                    case 176787764:
                                                                                        break;
                                                                                    case 851434591:
                                                                                    default:
                                                                                        break label605;
                                                                                    case 1073445689:
                                                                                        break label555;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            var87 = 1042749095 ^ var87;
                                                                            var66 = -45.0;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != -113896622) {
                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var87
                                                                                            )
                                                                                            != -1948698608
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var87
                                                                                        )
                                                                                        == (253090636 ^ var87)) {
                                                                                        int var118 = 690746123 ^ var87;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var87
                                                                                                )
                                                                                                == -113896622
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var87
                                                                                                )
                                                                                                == (1204162568 ^ var87)
                                                                                            )
                                                                                         {
                                                                                            var118 = 808836717 ^ var87;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            var87 = 1808238737 ^ var87;
                                                                        }

                                                                        double var41 = var39 + var66;
                                                                        var7 = var41;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != -1492494375) {
                                                                            break label601;
                                                                        }

                                                                        var87 ^= 348565069;
                                                                    } else {
                                                                        var87 = m1563(var87, 1173706479);
                                                                    }
                                                                }

                                                                float var28 = 0.0F;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                    != 20915633) {
                                                                    break label603;
                                                                }

                                                                var87 = 57641402 ^ var87;
                                                                double var29 = var7;
                                                                float var60 = var5;
                                                                float var74 = 0.0F;
                                                                float var148;
                                                                int var61 = (var148 = var60 - var74) == 0.0F
                                                                    ? 0
                                                                    : (var148 < 0.0F ? -1 : 1);
                                                                double var72;
                                                                if (var61 < (591949068 ^ var87)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 440625249) {
                                                                        break label602;
                                                                    }

                                                                    var87 = 1798796884 ^ var87;
                                                                    var72 = 180.0;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 1140382402) {
                                                                        break label547;
                                                                    }

                                                                    var87 = 1909127131 ^ var87;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)
                                                                            != 265307016) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var81) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var87)) {
                                                                            case -1499656653:
                                                                                var87 = 1207303883 ^ var87;
                                                                                break;
                                                                            case -844143591:
                                                                                var87 = 177451918 ^ var87;
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != -1724712855) {
                                                                        break label597;
                                                                    }

                                                                    var87 = 1770746814 ^ var87;
                                                                } else {
                                                                    var87 = m1563(var87, 588698542);
                                                                    var72 = 0.0;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 49673488) {
                                                                        break label604;
                                                                    }

                                                                    var87 ^= 1525912081;
                                                                }

                                                                double var31 = var29 + var72;
                                                                var7 = var31;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                    == -714512998) {
                                                                    var87 = m1563(var87, 998825085);

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)
                                                                            != 205120426) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var80) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var87)) {
                                                                            case 154109555:
                                                                                var87 = 1092400117 ^ var87;
                                                                                break;
                                                                            case 738293682:
                                                                                var87 = m1563(var87, 1706651085);
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        == 30022105) {
                                                                        var87 = 500091765 ^ var87;
                                                                        break label608;
                                                                    }
                                                                    break label605;
                                                                }
                                                                break label604;
                                                            }

                                                            var87 = 1124221756 ^ var87;
                                                            float var43 = var6;
                                                            float var57 = 0.0F;
                                                            float var149;
                                                            int var44 = (var149 = var43 - var57) == 0.0F
                                                                ? 0
                                                                : (var149 < 0.0F ? -1 : 1);
                                                            if (var44 <= (2077090315 ^ var87)) {
                                                                label518:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)) {
                                                                        case 22904610:
                                                                            break;
                                                                        case 266247736:
                                                                            var87 ^= 494301025;
                                                                            break label518;
                                                                        case 445138117:
                                                                        default:
                                                                            break label597;
                                                                        case 1388928039:
                                                                            break label518;
                                                                    }
                                                                }

                                                                float var45 = var6;
                                                                float var58 = 0.0F;
                                                                float var150;
                                                                int var46 = (var150 = var45 - var58) == 0.0F
                                                                    ? 0
                                                                    : (var150 < 0.0F ? -1 : 1);
                                                                if (var46 < (1723567466 ^ var87)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 903637843) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                    != 903637843
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != (1707793961 ^ var87)
                                                                        );

                                                                        int var106 = 14305759 ^ var87;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var87 = 117597565 ^ var87;
                                                                    double var47 = var7;
                                                                    double var68 = 90.0;
                                                                    double var49 = var47 + var68;
                                                                    var7 = var49;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != 231686331) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                    != 231686331
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                != (1983673855 ^ var87)
                                                                        );

                                                                        int var105 = 672836950 ^ var87;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var87 = 1548640345 ^ var87;
                                                                    break label608;
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)) {
                                                                        case 118163270:
                                                                            var87 = 1531708708 ^ var87;
                                                                            break label608;
                                                                        case 596937885:
                                                                            break;
                                                                        case 1479968132:
                                                                            break label608;
                                                                        case 1727820416:
                                                                        default:
                                                                            break label654;
                                                                    }
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -563146661) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            != -563146661
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        != (979837862 ^ var87)
                                                                );

                                                                int var10000 = 871882559 ^ var87;
                                                                throw new IOException("double");
                                                            }

                                                            var87 = 1931575484 ^ var87;
                                                            double var51 = var7;
                                                            double var70 = 90.0;
                                                            double var53 = var51 - var70;
                                                            var7 = var53;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 1197675960) {
                                                                break label659;
                                                            }

                                                            var87 = m1563(var87, 681438370);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)
                                                                    != 249307961) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var82) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var87)) {
                                                                    case 59535529:
                                                                        var87 = m1563(var87, 222364500);
                                                                        break;
                                                                    case 1984601560:
                                                                        var87 = 603578106 ^ var87;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 1770285577) {
                                                                break label658;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var87)) {
                                                                    case 36789840:
                                                                        break label608;
                                                                    case 126762141:
                                                                        var87 = 281478415 ^ var87;
                                                                        break label608;
                                                                    case 733020128:
                                                                    default:
                                                                        break label622;
                                                                    case 759085950:
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 755993835
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                == (306118530 ^ var87)) {
                                                                int var121 = 690895368 ^ var87;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        == 1140382402
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                        == (1616262582 ^ var87)) {
                                                                    var121 = 978445959 ^ var87;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            == 407143963
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                            == (617083936 ^ var87)) {
                                                                        var121 = 783369692 ^ var87;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                == 59535529
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                == (1423253739 ^ var87)) {
                                                                            var121 = 1261419403 ^ var87;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                                    == 154109555
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var87
                                                                                    )
                                                                                    == (1045470216 ^ var87)) {
                                                                                var121 = 983068403 ^ var87;
                                                                                throw new IOException();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1453318375) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (518853806 ^ var87)
                                                    );

                                                    int var142 = 949855761 ^ var87;
                                                    throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1881776277) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                        == (1455063199 ^ var87)) {
                                                        int var139 = 840021744 ^ var87;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 781554379
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                                == (18199039 ^ var87)) {
                                                            var139 = 439045104 ^ var87;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1724712855) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (1323453916 ^ var87));

                                            int var120 = 676841886 ^ var87;
                                            throw new RuntimeException("double");
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -215413480) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (1412639913 ^ var87));

                                        int var115 = 518526393 ^ var87;
                                        throw new RuntimeException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 135177835) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (567750009 ^ var87)) {
                                            int var116 = 188629262 ^ var87;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 1197675960
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1452098422 ^ var87)) {
                                                var116 = 219698524 ^ var87;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 767265216) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1424511187 ^ var87)) {
                                        int var134 = 935274424 ^ var87;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -1174374645
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1793135071 ^ var87)) {
                                            var134 = 288403693 ^ var87;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -1492494375
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1974675883 ^ var87)) {
                                                var134 = 1574729967 ^ var87;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -964884039
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (430923090 ^ var87)) {
                                                    var134 = 778659022 ^ var87;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -1296577373
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87)
                                                            == (1452269266 ^ var87)) {
                                                        var134 = 366488552 ^ var87;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 137748626) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1504525894 ^ var87)) {
                                    int var126 = 1052784689 ^ var87;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 440625249
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1509552962 ^ var87)) {
                                        var126 = 338493384 ^ var87;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 1453729458) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1810381184 ^ var87)) {
                                int var132 = 1646625833 ^ var87;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 20915633
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1974525129 ^ var87)) {
                                    var132 = 2110542530 ^ var87;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -2066943573) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1385890063 ^ var87)) {
                            int var129 = 1599204997 ^ var87;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -714512998
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (279853456 ^ var87)) {
                                var129 = 1853626536 ^ var87;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 49673488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (681025814 ^ var87)) {
                                    var129 = 2118883222 ^ var87;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 30022105) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (1263846551 ^ var87));

                int var128 = 1806294406 ^ var87;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 439972939) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (2023264441 ^ var87)) {
                    int var111 = 648823219 ^ var87;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 1770285577
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (949957826 ^ var87)) {
                        var111 = 723086404 ^ var87;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        double var33 = var7;
        return Math.toRadians(var33);
    }

    public static void applyFriction() {
        int var34;
        label225: {
            label229: {
                var34 = 1524583212 ^ 344370931 ^ 222650549;
                var34 = 641430129 ^ var34;
                Minecraft var0 = mc;
                EntityPlayerSP var4 = var0.thePlayer;
                Potion var1 = Potion.moveSpeed;
                byte var5 = var4.isPotionActive(var1);
                if (var5 != (1697117979 ^ var34)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 692041947) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 692041947) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (959784604 ^ var34));

                        int var39 = 2054755438 ^ var34;
                        throw new IllegalAccessException("double");
                    }

                    var34 = 2070252948 ^ var34;
                    float var6 = getSpeed();
                    double var7 = var6;
                    double var2 = 0.367;
                    double var49;
                    int var9 = (var49 = var7 - var2) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
                    if (var9 >= (507673231 ^ var34)) {
                        var34 = m1563(var34, 1190132402);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -233581448) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -233581448) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (427568201 ^ var34));

                        int var38 = 1197874855 ^ var34;
                        throw new RuntimeException("double");
                    }

                    var34 = 1452470072 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1183100346) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1183100346) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1464956768 ^ var34));

                        int var37 = 1017974568 ^ var34;
                        throw new RuntimeException("double");
                    }

                    var34 = 2102964370 ^ var34;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 129495679) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var25) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                            case -1405015767:
                                var34 = m1563(var34, 1631748847);
                                break;
                            case 300261155:
                                var34 = 922096686 ^ var34;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1504362926) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1504362926) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (222456813 ^ var34));

                            int var10000 = 1609922645 ^ var34;
                            throw new IOException("double");
                        }

                        var34 = m1563(var34, 1475330102);
                    }
                } else {
                    label221:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                            case 66915299:
                                var34 ^= 516641253;
                                break label221;
                            case 220527252:
                                break;
                            case 750246994:
                                break label221;
                            case 1763191829:
                            default:
                                break label229;
                        }
                    }

                    float var15 = getSpeed();
                    double var16 = var15;
                    double var20 = 0.255;
                    double var50;
                    int var18 = (var50 = var16 - var20) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
                    if (var18 >= (2079106814 ^ var34)) {
                        var34 = 591472323 ^ var34;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -547014669) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -547014669) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (274003830 ^ var34));

                        int var48 = 237887345 ^ var34;
                        throw new IOException("double");
                    }

                    var34 ^= 2026488066;
                }

                Minecraft var10 = mc;
                EntityPlayerSP var11 = var10.thePlayer;
                Potion var19 = Potion.moveSpeed;
                byte var12 = var11.isPotionActive(var19);
                double var13;
                if (var12 != (52783100 ^ var34)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 422264800) {
                        break label229;
                    }

                    var34 = 1413381838 ^ var34;
                    var13 = 0.367;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1193752174) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1193752174) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (2074810966 ^ var34));

                        int var40 = 2032197932 ^ var34;
                        throw new IllegalAccessException("double");
                    }

                    var34 = m1563(var34, 721348786);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 65928717) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var24) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                            case -282096637:
                                var34 = 1132915486 ^ var34;
                                break;
                            case 46670576:
                                var34 = m1563(var34, 1043996352);
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -216476431) {
                        break label225;
                    }

                    var34 ^= 1935503285;
                } else {
                    label203:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                            case 49484377:
                                var34 ^= 1247935421;
                            case 2104461082:
                                var13 = 0.255;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1243931146) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1243931146) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (315371323 ^ var34));

                                    int var47 = 13516082 ^ var34;
                                    throw new IllegalAccessException("double");
                                }

                                var34 = 75164010 ^ var34;
                                break label203;
                            case 1227916461:
                                break;
                            case 1537494865:
                            default:
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -282096637) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (828963355 ^ var34)) {
                                        int var43 = 1132888784 ^ var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 46670576
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1499718491 ^ var34)) {
                                            var43 = 547354530 ^ var34;
                                            throw new IOException();
                                        }
                                    }
                                }
                        }
                    }
                }

                strafe(var13);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1777576282) {
                    var34 = 362018070 ^ var34;
                    return;
                }
                break label225;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 422264800) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1970212281 ^ var34)) {
                    int var41 = 774506479 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1405015767
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1703992322 ^ var34)) {
                        var41 = 1116370748 ^ var34;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1777576282) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (2069986662 ^ var34)) {
                int var45 = 1071420047 ^ var34;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -216476431
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (155106746 ^ var34)) {
                    var45 = 1246681186 ^ var34;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    static {
        f1771[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1771[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1771[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1771[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1771[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1771[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1771[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1771[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1771[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1771[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1771[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1771[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1771[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1771[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1771[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1771[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1771[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(7182627509545909529L).nextInt();
        f1769 = -842062290 ^ var3;
    }

    public static String ibsqfgebdr(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1562() {
        return new byte[]{
            82,
            105,
            97,
            31,
            114,
            83,
            113,
            57,
            77,
            117,
            21,
            68,
            69,
            23,
            76,
            5,
            51,
            109,
            92,
            64,
            29,
            82,
            114,
            22,
            4,
            32,
            107
        };
    }

    private static int m1563(int par0, int par1) {
        return par1 ^ par0;
    }
}
