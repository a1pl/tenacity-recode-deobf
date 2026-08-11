package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.world.World;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C419 {
    private static final Minecraft f2632;
    private static int f2633;
    private transient int f2634;
    private static String f2635 = ByteBuffer.wrap(m2716()).asCharBuffer().toString();
    private static String[] f2636 = new String[18];

    public C419() {
        super();
        int var4 = 1142192873 ^ 648881729;
        
        
        var4 = 1545161709 ^ var4;
        var4 = 1175034489 ^ 777792152 ^ Integer.parseInt("1458939812");
        this.f2634 = 1651786719 ^ f2633;
        var4 = 1283293277 ^ var4;
    }

    public static boolean isForwardPressed() {
        int var20 = 1546425857 ^ 1913735699 ^ 403299504;
        var20 = 622547267 ^ var20;
        Minecraft var0 = f2632;
        GameSettings var2 = var0.gameSettings;
        KeyBinding var3 = var2.keyBindForward;
        boolean var4 = var3.isKeyDown();
        Minecraft var1 = f2632;
        GameSettings var11 = var1.gameSettings;
        KeyBinding var12 = var11.keyBindBack;
        boolean var13 = var12.isKeyDown();
        if (var4 != var13) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1720021240) {
                var20 = 1215765301 ^ var20;
                return (boolean)((byte)(1532512981 ^ var20));
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1720021240) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (389629898 ^ var20)) {
                    int var35 = 423908194 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2035464312
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2063540987 ^ var20)) {
                        var35 = 1848476007 ^ var20;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            var20 = m2717(var20, 1619882913);
            Minecraft var5 = f2632;
            GameSettings var6 = var5.gameSettings;
            KeyBinding var7 = var6.keyBindLeft;
            boolean var8 = var7.isKeyDown();
            Minecraft var14 = f2632;
            GameSettings var15 = var14.gameSettings;
            KeyBinding var16 = var15.keyBindRight;
            boolean var17 = var16.isKeyDown();
            if (var8 != var17) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1659825661) {
                    var20 = 590326752 ^ var20;
                    byte var9 = (byte)(1351453089 ^ var20);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2073277182) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2073277182) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1256383629 ^ var20));

                        int var30 = 864986821 ^ var20;
                        throw new IllegalAccessException("double");
                    }

                    var20 = m2717(var20, 528717247);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 153819506) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var21) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                            case 945498915:
                                var20 = m2717(var20, 785582803);
                                break;
                            case 2020663546:
                                var20 = 114717608 ^ var20;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1321434554) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1321434554) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (782279370 ^ var20));

                            int var10000 = 57572180 ^ var20;
                            throw new IOException("double");
                        }

                        var20 = 1494075206 ^ var20;
                        return (boolean)var9;
                    }
                }
            } else {
                var20 = m2717(var20, 2117612448);
                byte var37 = (byte)(228200928 ^ var20);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1825607424) {
                    var20 = 491763985 ^ var20;
                    return (boolean)var37;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1659825661) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (669427782 ^ var20)) {
                    int var31 = 345013008 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -624798046
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1820081134 ^ var20)) {
                        var31 = 1274818368 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1825607424
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (101060113 ^ var20)) {
                            var31 = 1198734886 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2020663546
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (183137416 ^ var20)) {
                                var31 = 109562196 ^ var20;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static int getForwardValue() {
        int var14;
        label85: {
            int var13 = 1343499620 ^ 578468366 ^ 403299504;
            var14 = 844419707 ^ var13;
            byte var0 = (byte)(1479776673 ^ var14);
            int var1 = var0;
            label68:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1046688502) {
                var14 ^= 725041806;
                Minecraft var2 = f2632;
                GameSettings var3 = var2.gameSettings;
                KeyBinding var4 = var3.keyBindForward;
                byte var5 = var4.isKeyDown();
                if (var5 != (1929698095 ^ var14)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1742284421) {
                        break label68;
                    }

                    var14 ^= 1668983872;
                    var1 += 276723566 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2081178760) {
                        break label85;
                    }

                    var14 ^= 1661519436;
                } else {
                    label75:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                            case 249109423:
                                var14 ^= 7498252;
                            case 540493476:
                                break label75;
                            case 643702061:
                                break;
                            case 1804319603:
                            default:
                                break label85;
                        }
                    }
                }

                Minecraft var6 = f2632;
                GameSettings var7 = var6.gameSettings;
                KeyBinding var8 = var7.keyBindBack;
                byte var9 = var8.isKeyDown();
                if (var9 == (1937158435 ^ var14)) {
                    var14 = 1696257185 ^ var14;
                    return var1;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1682601701) {
                    var14 = 1923619276 ^ var14;
                    var1 += -31369456 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 250955640) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 250955640) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1446243855 ^ var14));

                        int var21 = 317784597 ^ var14;
                        throw new IOException("double");
                    }

                    var14 = 397593965 ^ var14;
                    return var1;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1682601701) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1671720572 ^ var14)) {
                    int var18 = 1962369098 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1742284421
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (428082515 ^ var14)) {
                        var18 = 275291316 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1046688502
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1392073619 ^ var14)) {
                            var18 = 309265387 ^ var14;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2081178760) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1156917995 ^ var14));

        int var10000 = 1011797681 ^ var14;
        throw new IOException("double");
    }

    public static int getLeftValue() {
        int var14;
        int var13 = 1317814536 ^ 273987165 ^ 403299504;
        var14 = 418967719 ^ var13;
        byte var0 = (byte)(1579801410 ^ var14);
        int var1 = var0;
        label57:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -246490606) {
            var14 ^= 463701896;
            Minecraft var2 = f2632;
            GameSettings var3 = var2.gameSettings;
            KeyBinding var4 = var3.keyBindLeft;
            byte var5 = var4.isKeyDown();
            if (var5 != (1166695626 ^ var14)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 743630418) {
                    break label57;
                }

                var14 ^= 1840253635;
                var1 += 674911752 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1104326729) {
                    break label57;
                }

                var14 ^= 922068207;
            } else {
                var14 ^= 1531293228;
            }

            Minecraft var6 = f2632;
            GameSettings var7 = var6.gameSettings;
            KeyBinding var8 = var7.keyBindRight;
            byte var9 = var8.isKeyDown();
            if (var9 != (516944614 ^ var14)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -159410384) {
                    var14 ^= 1764528875;
                    var1 += -2011389966 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1088749461) {
                        var14 = 327261216 ^ var14;
                        return var1;
                    }
                }
            } else {
                label64:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                        case 196278354:
                            var14 = 2058161867 ^ var14;
                            return var1;
                        case 1034590841:
                        default:
                            break label64;
                        case 1290597641:
                            break;
                        case 2074639211:
                            return var1;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 743630418) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (54994425 ^ var14)) {
                int var10000 = 1629583725 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1104326729
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (255489326 ^ var14)) {
                    var10000 = 545578000 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -159410384
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (721283435 ^ var14)) {
                        var10000 = 2135829576 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1088749461
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1599578615 ^ var14)) {
                            var10000 = 227786372 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -246490606
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (154562693 ^ var14)) {
                                var10000 = 1627915140 ^ var14;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static float getMoveYaw() {
        int var18;
        label94: {
            label93: {
                var18 = 2056617376 ^ 37798909 ^ 403299504;
                var18 = 1616273837 ^ var18;
                byte var0 = C31.isActived();
                float var6;
                if (var0 != (9044800 ^ var18)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 72358400) {
                        break label93;
                    }

                    var18 = 38543480 ^ var18;
                    var6 = C31.getSmoothedYaw();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 372316608) {
                        break label94;
                    }

                    label89:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                            case 43631554:
                                var18 ^= 1692476722;
                            case 121904766:
                                break label89;
                            case 269601717:
                            default:
                                break label94;
                            case 891312853:
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var18) != 99351956) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var16) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var18)) {
                            case -1613289112:
                                var18 = 343888147 ^ var18;
                                break;
                            case 825765971:
                                var18 = m2717(var18, 1638052404);
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1009623536) {
                        break label93;
                    }

                    var18 = m2717(var18, 1249597748);
                } else {
                    var18 ^= 856108917;
                    Minecraft var3 = f2632;
                    EntityPlayerSP var4 = var3.thePlayer;
                    var6 = var4.rotationYaw;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1670815319) {
                        break label93;
                    }

                    var18 ^= 2121515327;
                }

                Minecraft var1 = f2632;
                EntityPlayerSP var7 = var1.thePlayer;
                MovementInput var8 = var7.movementInput;
                float var9 = var8.moveForward;
                Minecraft var2 = f2632;
                EntityPlayerSP var10 = var2.thePlayer;
                MovementInput var11 = var10.movementInput;
                float var12 = var11.moveStrafe;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1878485074) {
                    var18 = 67192093 ^ var18;
                    return adjustYaw(var6, var9, var12);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 72358400) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1110310615 ^ var18)) {
                    int var20 = 2022419730 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1878485074
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1326092754 ^ var18)) {
                        var20 = 698330379 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1613289112
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1062970327 ^ var18)) {
                            var20 = 1433965068 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1670815319
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (320700740 ^ var18)) {
                                var20 = 324544683 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1009623536
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1795930463 ^ var18)) {
                                    var20 = 1716138700 ^ var18;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 372316608) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1249947422 ^ var18));

        int var10000 = 893319124 ^ var18;
        throw new RuntimeException("double");
    }

    public static float adjustYaw(float par0, float par1, float par2) {
        label303: {
            int var46;
            label304: {
                label273: {
                    label272: {
                        label305: {
                            label270: {
                                label269: {
                                    var46 = 1522397787 ^ 849010781 ^ 403299504;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2122943053) {
                                        var46 ^= 1313969574;
                                        C361 var3 = C361.INSTANCE;
                                        C344 var8 = var3.getModuleCollection();
                                        Class<C248> var4 = C248.class;
                                        C73 var9 = var8.getModule(var4);
                                        C248 var10 = (C248)var9;
                                        C248 var6 = var10;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -201664383) {
                                            break label269;
                                        }

                                        var46 ^= 633434343;
                                        C248 var11 = var6;
                                        if (var11 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -571383880) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -571383880) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (630644439 ^ var46)
                                                );

                                                int var64 = 1187775906 ^ var46;
                                                throw new IOException("double");
                                            }

                                            var46 ^= 1985508855;
                                            C248 var12 = var6;
                                            byte var13 = var12.isEnabled();
                                            if (var13 == (1843813888 ^ var46)) {
                                                var46 ^= 1541123294;
                                            } else {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1865609219) {
                                                    break label305;
                                                }

                                                var46 ^= 1628437449;
                                                C248 var14 = var6;
                                                float var15 = var14.getTargetYaw();
                                                byte var16 = Float.isNaN(var15);
                                                if (var16 == (216638921 ^ var46)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1733111368) {
                                                        var46 = 423827667 ^ var46;
                                                        C248 var17 = var6;
                                                        return var17.getTargetYaw();
                                                    }
                                                    break label269;
                                                }

                                                label253:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                        case 129258613:
                                                        default:
                                                            break label304;
                                                        case 151305692:
                                                            var46 ^= 986994455;
                                                            break label253;
                                                        case 607071652:
                                                            break;
                                                        case 1373296067:
                                                            break label253;
                                                    }
                                                }
                                            }
                                        } else {
                                            label263:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                    case 96497296:
                                                        var46 ^= 763615529;
                                                        break label263;
                                                    case 282735240:
                                                    default:
                                                        break label269;
                                                    case 706063643:
                                                        break label263;
                                                    case 1878808364:
                                                }
                                            }
                                        }

                                        float var19 = par1;
                                        float var33 = 0.0F;
                                        float var69;
                                        int var20 = (var69 = var19 - var33) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1);
                                        if (var20 < (910029534 ^ var46)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1309698319) {
                                                break label272;
                                            }

                                            var46 ^= 350817188;
                                            float var21 = par0;
                                            float var34 = 180.0F;
                                            float var22 = var21 + var34;
                                            par0 = var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 380095441) {
                                                break label304;
                                            }

                                            var46 = 1632132475 ^ var46;
                                        } else {
                                            var46 = m2717(var46, 1973507807);
                                        }

                                        float var23 = par2;
                                        float var35 = 0.0F;
                                        float var70;
                                        int var24 = (var70 = var23 - var35) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
                                        if (var24 == (1134339073 ^ var46)) {
                                            var46 = 293463242 ^ var46;
                                            break label303;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 484777994) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 484777994) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (233650818 ^ var46)) {
                                                    int var62 = 1434603884 ^ var46;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -812095437
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                            == (1758853334 ^ var46)) {
                                                        var62 = 1203250794 ^ var46;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var46 = 1285888740 ^ var46;
                                        float var25 = par1;
                                        float var36 = 0.0F;
                                        float var71;
                                        int var26 = (var71 = var25 - var36) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
                                        float var28;
                                        if (var26 != (255442661 ^ var46)) {
                                            label217:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                    case 226488034:
                                                        var46 ^= 645951563;
                                                    case 967556954:
                                                        float var27 = 0.5F;
                                                        float var37 = par1;
                                                        float var38 = Math.signum(var37);
                                                        var28 = var27 * var38;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1305376113) {
                                                            break label305;
                                                        }

                                                        var46 ^= 457400752;
                                                        break label217;
                                                    case 369189579:
                                                        break;
                                                    case 1185947001:
                                                    default:
                                                        break label270;
                                                }
                                            }
                                        } else {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2043541288) {
                                                break label272;
                                            }

                                            var46 = 1409243931 ^ var46;
                                            var28 = 1.0F;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -432590862) {
                                                break label273;
                                            }

                                            label235:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                    case 62980442:
                                                        var46 ^= 1748356914;
                                                        break label235;
                                                    case 204224323:
                                                    default:
                                                        break label273;
                                                    case 1277442471:
                                                        break label235;
                                                    case 1398969243:
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var46) != 110564888) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var47) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                    case -1483123103:
                                                        var46 = 862113300 ^ var46;
                                                        break;
                                                    case -812095437:
                                                        var46 = 2120411614 ^ var46;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1016014528) {
                                                break label270;
                                            }

                                            label227:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                    case 119062811:
                                                        var46 ^= 896224198;
                                                        break label227;
                                                    case 308988633:
                                                        break;
                                                    case 656874458:
                                                        break label227;
                                                    case 903043137:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1760950694
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                != (1234817894 ^ var46)
                                                        );

                                                        int var53 = 1858674 ^ var46;
                                                        throw new IllegalAccessException("double");
                                                }
                                            }
                                        }

                                        float var7 = var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1747617551) {
                                            var46 ^= 1496350253;
                                            float var29 = par0;
                                            float var39 = -90.0F;
                                            float var5 = var7;
                                            float var40 = var39 * var5;
                                            float var42 = par2;
                                            float var43 = Math.signum(var42);
                                            float var41 = var40 * var43;
                                            float var30 = var29 + var41;
                                            par0 = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1582729627) {
                                                var46 = 959156728 ^ var46;
                                                break label303;
                                            }
                                            break label269;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1747617551) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2132571616 ^ var46)) {
                                            int var58 = 888012564 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2122943053
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1755141255 ^ var46)) {
                                                var58 = 1832541402 ^ var46;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1582729627) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1848930364 ^ var46)) {
                                        int var65 = 344906711 ^ var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1483123103
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1338561888 ^ var46)) {
                                            var65 = 2015388118 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1733111368
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (664374717 ^ var46)) {
                                                var65 = 1092414345 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -201664383
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1879069089 ^ var46)
                                                    )
                                                 {
                                                    var65 = 168947604 ^ var46;
                                                    throw new IllegalAccessException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1016014528) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (288208085 ^ var46));

                            int var57 = 19321535 ^ var46;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1305376113) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (595025507 ^ var46)) {
                                int var60 = 1285557950 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1865609219
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (788292775 ^ var46)) {
                                    var60 = 1738690481 ^ var46;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2043541288) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1188928928 ^ var46)) {
                            int var55 = 538375854 ^ var46;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1309698319
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (423245359 ^ var46)) {
                                var55 = 1619442840 ^ var46;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -432590862) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1765881100 ^ var46));

                int var54 = 1319868995 ^ var46;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 380095441) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1288749479 ^ var46));

            int var10000 = 1079935496 ^ var46;
            throw new IOException("double");
        }

        float var31 = par0;
        return MathHelper.wrapAngleTo180_float(var31);
    }

    public static float getDirectionYaw() {
        int var26 = 1506224957 ^ 1539203270 ^ 403299504;
        var26 = 1778534490 ^ var26;
        double var0 = getSpeed();
        double var3 = 0.0;
        double var35;
        int var5 = (var35 = var0 - var3) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
        if (var5 == (1886576401 ^ var26)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2087257973) {
                var26 = 757515181 ^ var26;
                Minecraft var6 = f2632;
                EntityPlayerSP var7 = var6.thePlayer;
                float var8 = var7.rotationYaw;
                return MathHelper.wrapAngleTo180_float(var8);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1685693298) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1618039403 ^ var26)) {
                    int var33 = 1640850774 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2087257973
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1958090489 ^ var26)) {
                        var33 = 1807605252 ^ var26;
                        throw new IllegalAccessException();
                    }
                }
            }
        } else {
            var26 = 1358642979 ^ var26;
            Minecraft var10 = f2632;
            EntityPlayerSP var11 = var10.thePlayer;
            double var12 = var11.motionZ;
            Minecraft var21 = f2632;
            EntityPlayerSP var22 = var21.thePlayer;
            double var23 = var22.motionX;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 72286609) {
                var26 = 441403404 ^ var26;
                double var14 = Math.atan2(var12, var23);
                double var16 = Math.toDegrees(var14);
                float var18 = (float)var16;
                float var2 = 90.0F;
                float var19 = var18 - var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -701152783) {
                    var26 = 1984535632 ^ var26;
                    return MathHelper.wrapAngleTo180_float(var19);
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -701152783) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (665874615 ^ var26));

                int var32 = 1371978634 ^ var26;
                throw new RuntimeException("double");
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 72286609) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1950028446 ^ var26));

                int var10000 = 562939009 ^ var26;
                throw new IOException("double");
            }
        }
    }

    public static double getBaseMoveSpeed() {
        int var24;
        label51: {
            var24 = 160448495 ^ 261652946 ^ 403299504;
            var24 = 1232880939 ^ var24;
            double var0 = 0.28015;
            double var7 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1142342350) {
                var24 ^= 1327183596;
                int var9 = getSpeedTime();
                if (var9 <= (409342282 ^ var24)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                            case 256235801:
                                var24 = 1666806953 ^ var24;
                                return var7;
                            case 461265706:
                                return var7;
                            case 559098121:
                                break;
                            case 765883357:
                            default:
                                break label51;
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1020229040) {
                    var24 ^= 580002398;
                    double var10 = 0.28015;
                    double var2 = 1.0;
                    double var4 = 0.15;
                    int var6 = getSpeedLevel();
                    double var20 = var6;
                    double var18 = var4 * var20;
                    double var16 = var2 + var18;
                    double var12 = var10 * var16;
                    var7 = var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -677275487) {
                        var24 = 1103845111 ^ var24;
                        return var7;
                    }
                    break label51;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1020229040) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (481633895 ^ var24)) {
                    int var10000 = 87127589 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1142342350
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (958083287 ^ var24)) {
                        var10000 = 1238226492 ^ var24;
                        throw new RuntimeException();
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -677275487) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (2014364793 ^ var24));

        int var28 = 1018386570 ^ var24;
        throw new IOException("double");
    }

    public static double getBaseJumpHigh(int par0) {
        int var21 = 334591093 ^ 1917986266 ^ 403299504;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -850106117) {
            var21 = 1694348564 ^ var21;
            double var1 = 0.452;
            double var6 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -356925352) {
                var21 ^= 852523380;
                int var8 = par0;
                byte var3 = (byte)(797393278 ^ var21);
                if (var8 == var3) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 2084178937) {
                        var21 ^= 971198760;
                        double var16 = 0.49720000000000003;
                        var6 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1289715016) {
                            var21 = m2717(var21, 386407966);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 22367240) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var22) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                    case -1591780365:
                                        var21 = m2717(var21, 485734643);
                                        break;
                                    case 190870088:
                                        var21 = 1773952452 ^ var21;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1182964843) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1182964843) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (398085605 ^ var21));

                                    int var36 = 862864660 ^ var21;
                                    throw new IllegalAccessException("double");
                                }

                                var21 = 1131316674 ^ var21;
                                return var6;
                            }
                        }
                    }
                } else {
                    label115:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                            case 202776929:
                                var21 ^= 1828594661;
                            case 1559875082:
                                int var9 = par0;
                                byte var18 = (byte)(1132028568 ^ var21);
                                if (var9 < var18) {
                                    var21 = m2717(var21, 1757918421);
                                    return var6;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 466293970) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 466293970) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (849274850 ^ var21));

                                    int var30 = 100445590 ^ var21;
                                    throw new RuntimeException("double");
                                }

                                var21 ^= 288062874;
                                double var10 = var6;
                                double var4 = 1.2;
                                double var12 = var10 * var4;
                                var6 = var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1835993086) {
                                    var21 = 2045561167 ^ var21;
                                    return var6;
                                }
                            case 914664311:
                            default:
                                break label115;
                            case 956240558:
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1576448633) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (419417663 ^ var21)) {
                    int var31 = 1863289531 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1835993086
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2103102240 ^ var21)) {
                        var31 = 1921105337 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 2084178937
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1106258598 ^ var21)) {
                            var31 = 1322258397 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1289715016
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1195673451 ^ var21)) {
                                var31 = 688111200 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -356925352
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (532595690 ^ var21)) {
                                    var31 = 1958122762 ^ var21;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1591780365) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1706249520 ^ var21)) {
                    int var10000 = 682488048 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -850106117
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (354061927 ^ var21)) {
                        var10000 = 156234422 ^ var21;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public static double getJumpMotion() {
        int var5 = 1646470706 ^ 1120684254 ^ 403299504;
        var5 = 2141344753 ^ var5;
        int var0 = getSpeedTime();
        if (var0 > (1195696557 ^ var5)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 975637866) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 975637866) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (807756558 ^ var5));

                int var16 = 1703344833 ^ var5;
                throw new RuntimeException("double");
            } else {
                var5 = 1342976064 ^ var5;
                int var17 = getSpeedLevel();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1169780888) {
                    var5 = m2717(var5, 902735339);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var5) != 48538189) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var6) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var5)) {
                            case -1598503398:
                                var5 = m2717(var5, 216936579);
                                break;
                            case 338927665:
                                var5 = 2055167046 ^ var5;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -943111678) {
                        var5 = m2717(var5, 440795816);
                        return getBaseJumpHigh(var17);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1169780888) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1563848186 ^ var5)) {
                        int var14 = 143172580 ^ var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -943111678
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (522571630 ^ var5)) {
                            var14 = 652961036 ^ var5;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            var5 = 1319477650 ^ var5;
            byte var1 = (byte)(165756991 ^ var5);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1326055928) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1326055928) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (88100137 ^ var5)) {
                        int var10000 = 1632877497 ^ var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 368662338
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (310533922 ^ var5)) {
                            var10000 = 1058686609 ^ var5;
                            throw new IllegalAccessException();
                        }
                    }
                }
            } else {
                var5 = 1264478935 ^ var5;
                return getBaseJumpHigh(var1);
            }
        }
    }

    public static double getSpeed() {
        int var11 = 1867291452 ^ 337730264 ^ 403299504;
        var11 = 954733022 ^ var11;
        Minecraft var0 = f2632;
        EntityPlayerSP var2 = var0.thePlayer;
        double var3 = var2.motionX;
        Minecraft var1 = f2632;
        EntityPlayerSP var7 = var1.thePlayer;
        double var8 = var7.motionZ;
        return getSpeed(var3, var8);
    }

    public static double getSpeed(double par0, double par1) {
        int var11 = 1744234238 ^ 1115348231 ^ 403299504;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -332449207) {
            var11 = 168621775 ^ var11;
            double var4 = par0;
            double var6 = par1;
            return Math.hypot(var4, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -332449207) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1253789689 ^ var11)) {
                int var10000 = 2064162164 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1136096207
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1511432237 ^ var11)) {
                    var10000 = 1914915075 ^ var11;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static void setSpeed(double par0) {
        int var7 = 62924290 ^ 1573210057 ^ 403299504;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 811985882) {
            var7 ^= 1038743571;
            double var2 = par0;
            float var4 = getDirectionYaw();
            setSpeed(var2, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -550884541) {
                var7 = 610996853 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 811985882) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1550004400 ^ var7)) {
                int var10000 = 5066030 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -550884541
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (338957560 ^ var7)) {
                    var10000 = 1333200373 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static void setSpeed(double par0, float par1) {
        int var32 = 291440280 ^ 1128186224 ^ 403299504;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1396759234) {
            var32 ^= 2091103074;
            Minecraft var3 = f2632;
            EntityPlayerSP var7 = var3.thePlayer;
            float var4 = par1;
            double var10 = var4;
            double var12 = Math.toRadians(var10);
            double var14 = Math.sin(var12);
            double var16 = -var14;
            double var5 = par0;
            double var18 = var16 * var5;
            var7.motionX = var18;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1235402287) {
                var32 ^= 643637940;
                Minecraft var8 = f2632;
                EntityPlayerSP var9 = var8.thePlayer;
                float var20 = par1;
                double var21 = var20;
                double var23 = Math.toRadians(var21);
                double var25 = Math.cos(var23);
                double var29 = par0;
                double var27 = var25 * var29;
                var9.motionZ = var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -2068556688) {
                    var32 = 1254943184 ^ var32;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -757916942) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1022537930 ^ var32)) {
                int var10000 = 1481737332 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -2068556688
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2127902165 ^ var32)) {
                    var10000 = 2043908681 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1235402287
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1408461012 ^ var32)) {
                        var10000 = 1274024721 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1396759234
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1899940788 ^ var32)) {
                            var10000 = 2124831763 ^ var32;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public static void addSpeed(double par0, float par1) {
        int var40 = 985028500 ^ 1528223049 ^ 403299504;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -850726037) {
            var40 ^= 1459951456;
            Minecraft var3 = f2632;
            EntityPlayerSP var7 = var3.thePlayer;
            double var10 = var7.motionX;
            float var4 = par1;
            double var18 = var4;
            double var20 = Math.toRadians(var18);
            double var22 = Math.sin(var20);
            double var24 = -var22;
            double var5 = par0;
            double var26 = var24 * var5;
            double var12 = var10 + var26;
            var7.motionX = var12;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1969375337) {
                var40 = 1553756597 ^ var40;
                Minecraft var8 = f2632;
                EntityPlayerSP var9 = var8.thePlayer;
                double var14 = var9.motionZ;
                float var28 = par1;
                double var29 = var28;
                double var31 = Math.toRadians(var29);
                double var33 = Math.cos(var31);
                double var37 = par0;
                double var35 = var33 * var37;
                double var16 = var14 + var35;
                var9.motionZ = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1853766205) {
                    var40 = 1056640446 ^ var40;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1853766205) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (795743844 ^ var40));

                int var45 = 2143384647 ^ var40;
                throw new IOException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1717151794) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (518165887 ^ var40)) {
                int var10000 = 1080161358 ^ var40;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -850726037
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1382947142 ^ var40)) {
                    var10000 = 17955564 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1969375337
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1201097394 ^ var40)) {
                        var10000 = 707360152 ^ var40;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static int getSpeedLevel() {
        int var14 = 236366765 ^ 369533190 ^ 403299504;
        var14 = 1439846697 ^ var14;
        Minecraft var0 = f2632;
        EntityPlayerSP var2 = var0.thePlayer;
        Potion var1 = Potion.moveSpeed;
        byte var3 = var2.isPotionActive(var1);
        if (var3 == (1439401778 ^ var14)) {
            var14 = 152620747 ^ var14;
            return (byte)(1557350905 ^ var14);
        }

        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1369687662) {
            var14 = 1860503077 ^ var14;
            Minecraft var5 = f2632;
            EntityPlayerSP var6 = var5.thePlayer;
            Potion var10 = Potion.moveSpeed;
            PotionEffect var7 = var6.getActivePotionEffect(var10);
            int var8 = var7.getAmplifier();
            byte var11 = (byte)(992903446 ^ var14);
            return var8 + var11;
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1369687662) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1816586968 ^ var14));

        int var10000 = 290607737 ^ var14;
        throw new IllegalAccessException("double");
    }

    public static int getSpeedTime() {
        int var12 = 1880460542 ^ 274652014 ^ 403299504;
        var12 = 1487267985 ^ var12;
        Minecraft var0 = f2632;
        EntityPlayerSP var2 = var0.thePlayer;
        Potion var1 = Potion.moveSpeed;
        byte var3 = var2.isPotionActive(var1);
        if (var3 == (552035249 ^ var12)) {
            var12 = 1607716318 ^ var12;
            return (byte)(2134158959 ^ var12);
        }

        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 121314697) {
            var12 = 909703308 ^ var12;
            Minecraft var4 = f2632;
            EntityPlayerSP var5 = var4.thePlayer;
            Potion var9 = Potion.moveSpeed;
            PotionEffect var6 = var5.getActivePotionEffect(var9);
            return var6.getDuration();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -106597509) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2119875551 ^ var12)) {
                int var10000 = 221979466 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1224943128
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (776360283 ^ var12)) {
                    var10000 = 1815574697 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 121314697
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (390386953 ^ var12)) {
                        var10000 = 1381197939 ^ var12;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static float getAllowedHorizontalDistance() {
        int var44;
        label71: {
            var44 = 1205130614 ^ 1321451548 ^ 403299504;
            var44 = 1208835586 ^ var44;
            Minecraft var0 = f2632;
            EntityPlayerSP var6 = var0.thePlayer;
            World var7 = var6.worldObj;
            BlockPos var1 = new BlockPos(var25, var33, var38);
            Minecraft var2 = f2632;
            EntityPlayerSP var22 = var2.thePlayer;
            double var23 = var22.posX;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -929251646) {
                var44 = 1230474507 ^ var44;
                int var25 = MathHelper.floor_double(var23);
                Minecraft var3 = f2632;
                EntityPlayerSP var28 = var3.thePlayer;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -2111777128) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -2111777128) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1182946533 ^ var44));

                    int var52 = 637066415 ^ var44;
                    throw new IllegalAccessException("double");
                }

                var44 = 1926114216 ^ var44;
                AxisAlignedBB var29 = var28.getEntityBoundingBox();
                double var30 = var29.minY;
                int var32 = MathHelper.floor_double(var30);
                byte var4 = (byte)(1653223802 ^ var44);
                int var33 = var32 - var4;
                Minecraft var34 = f2632;
                EntityPlayerSP var35 = var34.thePlayer;
                double var36 = var35.posZ;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 340888539) {
                    break label71;
                }

                var44 = 53597513 ^ var44;
                int var38 = MathHelper.floor_double(var36);
                
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 232726931) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 232726931) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (937441927 ^ var44));

                    int var49 = 1947371015 ^ var44;
                    throw new RuntimeException("double");
                }

                var44 = 151358097 ^ var44;
                IBlockState var8 = var7.getBlockState(var1);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1173583131) {
                    break label71;
                }

                var44 = 1288325628 ^ var44;
                Block var9 = var8.getBlock();
                float var10 = var9.slipperiness;
                float var16 = 0.91F;
                float var11 = var10 * var16;
                float var5 = var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 597768953) {
                    var44 = 168302345 ^ var44;
                    Minecraft var12 = f2632;
                    EntityPlayerSP var13 = var12.thePlayer;
                    float var14 = var13.getAIMoveSpeed();
                    float var17 = 0.16277136F;
                    float var19 = var5;
                    float var26 = var5;
                    float var20 = var19 * var26;
                    float var27 = var5;
                    float var21 = var20 * var27;
                    float var18 = var17 / var21;
                    return var14 * var18;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 597768953) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1749633667 ^ var44)) {
                    int var10000 = 997918595 ^ var44;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1944158897
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (341655272 ^ var44)) {
                        var10000 = 1439755199 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -929251646
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1353368474 ^ var44)) {
                            var10000 = 1402408730 ^ var44;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1173583131) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1710775912 ^ var44)) {
                int var50 = 579043313 ^ var44;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 340888539
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (893267508 ^ var44)) {
                    var50 = 713408038 ^ var44;
                    throw new IOException("double");
                }
            }
        }
    }

    public static double[] predictMovement() {
        int var93;
        label158: {
            var93 = 1130611493 ^ 1995377866 ^ 403299504;
            var93 = 1112553253 ^ var93;
            int var0 = getLeftValue();
            float var11 = var0;
            float var1 = 0.98F;
            float var12 = var11 * var1;
            float var6 = var12;
            label140:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 2125013971) {
                var93 = 862556863 ^ var93;
                int var13 = getForwardValue();
                float var14 = var13;
                float var48 = 0.98F;
                float var15 = var14 * var48;
                float var7 = var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -437930454) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -437930454) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (661470729 ^ var93));

                    int var109 = 1985776909 ^ var93;
                    throw new IllegalAccessException("double");
                }

                var93 = 1910391605 ^ var93;
                float var16 = var6;
                float var49 = var6;
                float var17 = var16 * var49;
                float var50 = var7;
                float var2 = var7;
                float var51 = var50 * var2;
                float var18 = var17 + var51;
                float var8 = var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1796714369) {
                    break label158;
                }

                var93 ^= 545458558;
                float var19 = var8;
                float var52 = 1.0E-4F;
                float var110;
                int var20 = (var110 = var19 - var52) == 0.0F ? 0 : (var110 < 0.0F ? -1 : 1);
                if (var20 < (232914062 ^ var93)) {
                    var93 = 517711580 ^ var93;
                    byte var46 = (byte)(322591312 ^ var93);
                    double[] var47 = new double[var46];
                    byte var63 = (byte)(322591314 ^ var93);
                    double var74 = 0.0;
                    var47[var63] = var74;
                    byte var64 = (byte)(322591315 ^ var93);
                    double var76 = 0.0;
                    var47[var64] = var76;
                    return var47;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1863312496) {
                    break label158;
                }

                var93 ^= 872847190;
                float var21 = var8;
                float var22 = MathHelper.sqrt_float(var21);
                float var86 = var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -818192703) {
                    break label158;
                }

                var93 = 1874244318 ^ var93;
                float var23 = var86;
                float var53 = 1.0F;
                float var111;
                int var24 = (var111 = var23 - var53) == 0.0F ? 0 : (var111 < 0.0F ? -1 : 1);
                if (var24 < (1448204550 ^ var93)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1299265486) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1299265486) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1324053150 ^ var93));

                        int var10000 = 1900702603 ^ var93;
                        throw new IOException("double");
                    }

                    var93 ^= 1136635267;
                    float var25 = 1.0F;
                    var86 = var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1351375832) {
                        break label140;
                    }

                    var93 ^= 1777764516;
                } else {
                    label148:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var93)) {
                            case 121553450:
                                var93 ^= 709436711;
                                break label148;
                            case 135300616:
                                break;
                            case 354234221:
                            default:
                                break label140;
                            case 1424343622:
                                break label148;
                        }
                    }
                }

                float var26 = getAllowedHorizontalDistance();
                float var54 = var86;
                float var27 = var26 / var54;
                float var87 = var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -523771637) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -523771637) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (13266522 ^ var93));

                    int var103 = 1869277221 ^ var93;
                    throw new RuntimeException("double");
                }

                var93 = 1335946834 ^ var93;
                Minecraft var28 = f2632;
                EntityPlayerSP var29 = var28.thePlayer;
                float var30 = var29.rotationYaw;
                float var55 = (float) Math.PI;
                float var31 = var30 * var55;
                float var56 = 180.0F;
                float var32 = var31 / var56;
                float var33 = MathHelper.sin(var32);
                float var9 = var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1648323687) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1648323687) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (523334135 ^ var93));

                    int var102 = 701853030 ^ var93;
                    throw new IllegalAccessException("double");
                }

                var93 = 1286633131 ^ var93;
                Minecraft var34 = f2632;
                EntityPlayerSP var35 = var34.thePlayer;
                float var36 = var35.rotationYaw;
                float var57 = (float) Math.PI;
                float var37 = var36 * var57;
                float var58 = 180.0F;
                float var38 = var37 / var58;
                float var39 = MathHelper.cos(var38);
                float var10 = var39;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -129816893) {
                    break label158;
                }

                var93 = 284515044 ^ var93;
                float var40 = var6;
                float var59 = var87;
                float var41 = var40 * var59;
                float var84 = var41;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 2146038243) {
                    var93 = 485039260 ^ var93;
                    float var42 = var7;
                    float var60 = var87;
                    float var43 = var42 * var60;
                    float var85 = var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1734273789) {
                        var93 = 1804524040 ^ var93;
                        byte var44 = (byte)(412809386 ^ var93);
                        double[] var45 = new double[var44];
                        byte var61 = (byte)(412809384 ^ var93);
                        float var3 = var84;
                        float var4 = var10;
                        float var65 = var3 * var4;
                        float var78 = var85;
                        float var5 = var9;
                        float var79 = var78 * var5;
                        float var66 = var65 - var79;
                        double var67 = var66;
                        var45[var61] = var67;
                        byte var62 = (byte)(412809385 ^ var93);
                        float var69 = var85;
                        float var80 = var10;
                        float var70 = var69 * var80;
                        float var81 = var84;
                        float var83 = var9;
                        float var82 = var81 * var83;
                        float var71 = var70 + var82;
                        double var72 = var71;
                        var45[var62] = var72;
                        return var45;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1734273789) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1004990538 ^ var93));

                    int var101 = 1876982943 ^ var93;
                    throw new IllegalAccessException("double");
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 2125013971) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (682025483 ^ var93)) {
                    int var98 = 1871867000 ^ var93;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1351375832
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (670314726 ^ var93)) {
                        var98 = 1497035992 ^ var93;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 2146038243
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (912194340 ^ var93)) {
                            var98 = 1711957771 ^ var93;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -129816893) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1518559288 ^ var93)) {
                int var104 = 1020654616 ^ var93;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1863312496
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1661778549 ^ var93)) {
                    var104 = 1789116575 ^ var93;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -818192703
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (935341612 ^ var93)) {
                        var104 = 1096914452 ^ var93;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -992492224
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (32463690 ^ var93)) {
                            var104 = 1367350662 ^ var93;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1796714369
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1598621703 ^ var93)) {
                                var104 = 1822416150 ^ var93;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static void fixStrafe(float par0) {
        int var105;
        label591: {
            label596: {
                label593: {
                    label549: {
                        label548: {
                            label547: {
                                label546: {
                                    label545: {
                                        label594: {
                                            label568: {
                                                var105 = 1833839152 ^ 433478917 ^ 403299504;
                                                label471:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1686985771) {
                                                    var105 ^= 371113197;
                                                    Minecraft var1 = f2632;
                                                    EntityPlayerSP var5 = var1.thePlayer;
                                                    float var6 = var5.rotationYaw;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -730285245) {
                                                        break label568;
                                                    }

                                                    var105 ^= 649191393;
                                                    int var2 = getForwardValue();
                                                    float var74 = var2;
                                                    int var3 = getLeftValue();
                                                    float var100 = var3;
                                                    float var7 = adjustYaw(var6, var74, var100);
                                                    float var75 = par0;
                                                    float var8 = var7 - var75;
                                                    float var76 = 22.5F;
                                                    float var9 = var8 + var76;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -503954358) {
                                                        break label594;
                                                    }

                                                    var105 ^= 612598571;
                                                    float var10 = MathHelper.wrapAngleTo180_float(var9);
                                                    float var4 = var10;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -974496493) {
                                                        break label545;
                                                    }

                                                    var105 ^= 1616844231;
                                                    float var11 = var4;
                                                    float var77 = 180.0F;
                                                    float var12 = var11 + var77;
                                                    int var13 = (int)var12;
                                                    byte var78 = (byte)(417488456 ^ var105);
                                                    int var14 = var13 / var78;
                                                    byte var79 = (byte)(417488493 ^ var105);
                                                    int var15 = var14 % var79;
                                                    int var107 = var15 ^ var105;
                                                    label540:
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var107)) {
                                                        case 3575297:
                                                            var105 = m2717(var105, 1010607998);
                                                            Minecraft var62 = f2632;
                                                            EntityPlayerSP var63 = var62.thePlayer;
                                                            MovementInput var64 = var63.movementInput;
                                                            float var96 = -1.0F;
                                                            var64.moveForward = var96;
                                                            Minecraft var65 = f2632;
                                                            EntityPlayerSP var66 = var65.thePlayer;
                                                            MovementInput var67 = var66.movementInput;
                                                            float var97 = 0.0F;
                                                            var67.moveStrafe = var97;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 653773017) {
                                                                break label594;
                                                            }

                                                            label537:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 124790394:
                                                                        var105 ^= 954015332;
                                                                        break label537;
                                                                    case 679256186:
                                                                    default:
                                                                        break label548;
                                                                    case 1363975184:
                                                                        break;
                                                                    case 2059914730:
                                                                        break label537;
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 105352325) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var113) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -534823944:
                                                                        var105 = m2717(var105, 483553708);
                                                                        break;
                                                                    case -68008832:
                                                                        var105 ^= 531619395;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 109885080) {
                                                                break label549;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 12877236:
                                                                        var105 ^= 436358206;
                                                                    case 1169266469:
                                                                        break label540;
                                                                    case 1284940270:
                                                                        break;
                                                                    case 1316987799:
                                                                    default:
                                                                        break label591;
                                                                }
                                                            }
                                                        case 3575299:
                                                            var105 ^= 983265760;
                                                            Minecraft var56 = f2632;
                                                            EntityPlayerSP var57 = var56.thePlayer;
                                                            MovementInput var58 = var57.movementInput;
                                                            float var94 = -1.0F;
                                                            var58.moveForward = var94;
                                                            Minecraft var59 = f2632;
                                                            EntityPlayerSP var60 = var59.thePlayer;
                                                            MovementInput var61 = var60.movementInput;
                                                            float var95 = 1.0F;
                                                            var61.moveStrafe = var95;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 331971625) {
                                                                break label471;
                                                            }

                                                            var105 = 2065451180 ^ var105;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 221523642) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var111) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -886359734:
                                                                        var105 = m2717(var105, 538739605);
                                                                        break;
                                                                    case -285469687:
                                                                        var105 = m2717(var105, 1151755837);
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -875616797
                                                                )
                                                             {
                                                                break label594;
                                                            }

                                                            var105 = m2717(var105, 1672101457);
                                                            break;
                                                        case 3575301:
                                                            var105 = m2717(var105, 224388090);
                                                            Minecraft var50 = f2632;
                                                            EntityPlayerSP var51 = var50.thePlayer;
                                                            MovementInput var52 = var51.movementInput;
                                                            float var92 = 0.0F;
                                                            var52.moveForward = var92;
                                                            Minecraft var53 = f2632;
                                                            EntityPlayerSP var54 = var53.thePlayer;
                                                            MovementInput var55 = var54.movementInput;
                                                            float var93 = 1.0F;
                                                            var55.moveStrafe = var93;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1376916232) {
                                                                break label471;
                                                            }

                                                            var105 = m2717(var105, 2027811306);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 65730882) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var110) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -554078239:
                                                                        var105 = m2717(var105, 1275922109);
                                                                        break;
                                                                    case 1795318699:
                                                                        var105 = m2717(var105, 447899444);
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1097770485) {
                                                                break label546;
                                                            }

                                                            var105 = m2717(var105, 1828843948);
                                                            break;
                                                        case 3575303:
                                                            var105 ^= 607405921;
                                                            Minecraft var68 = f2632;
                                                            EntityPlayerSP var69 = var68.thePlayer;
                                                            MovementInput var70 = var69.movementInput;
                                                            float var98 = 1.0F;
                                                            var70.moveForward = var98;
                                                            Minecraft var71 = f2632;
                                                            EntityPlayerSP var72 = var71.thePlayer;
                                                            MovementInput var73 = var72.movementInput;
                                                            float var99 = 1.0F;
                                                            var73.moveStrafe = var99;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -424622047
                                                                )
                                                             {
                                                                break label545;
                                                            }

                                                            label522:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 98495649:
                                                                        var105 ^= 66792575;
                                                                        break label522;
                                                                    case 158742966:
                                                                        break;
                                                                    case 302863674:
                                                                    default:
                                                                        break label549;
                                                                    case 1081564506:
                                                                        break label522;
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 174565555) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var112) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -110515239:
                                                                        var105 ^= 297477416;
                                                                        break;
                                                                    case 411116649:
                                                                        var105 = m2717(var105, 226899166);
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1957724825
                                                                )
                                                             {
                                                                break label591;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 4120985:
                                                                    default:
                                                                        break label594;
                                                                    case 172134710:
                                                                        var105 ^= 876989118;
                                                                    case 1538830270:
                                                                        break label540;
                                                                    case 1918661341:
                                                                }
                                                            }
                                                        case 3575352:
                                                            label508:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 3575297:
                                                                        var105 ^= 1548984307;
                                                                        break label508;
                                                                    case 423346569:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var105
                                                                                    )
                                                                                    != -1793682437
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                != (1399265774 ^ var105)
                                                                        );

                                                                        int var126 = 1895633378 ^ var105;
                                                                        throw new IOException("double");
                                                                    case 1465738053:
                                                                        break;
                                                                    case 1668436406:
                                                                        break label508;
                                                                }
                                                            }

                                                            Minecraft var44 = f2632;
                                                            EntityPlayerSP var45 = var44.thePlayer;
                                                            MovementInput var46 = var45.movementInput;
                                                            float var90 = 1.0F;
                                                            var46.moveForward = var90;
                                                            Minecraft var47 = f2632;
                                                            EntityPlayerSP var48 = var47.thePlayer;
                                                            MovementInput var49 = var48.movementInput;
                                                            float var91 = -1.0F;
                                                            var49.moveStrafe = var91;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 630066354) {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            != -955059416
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        == (1585644946 ^ var105)) {
                                                                        int var130 = 1076338194 ^ var105;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                == 630066354
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                == (33714874 ^ var105)) {
                                                                            var130 = 1682222596 ^ var105;
                                                                            throw new RuntimeException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var105 = m2717(var105, 604642731);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 191601165) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var109) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -1931884661:
                                                                        var105 = 657561362 ^ var105;
                                                                        break;
                                                                    case 98492907:
                                                                        var105 = 907113438 ^ var105;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != -1252688102) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                != -1252688102
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            == (68045184 ^ var105)) {
                                                                            int var127 = 1036487723 ^ var105;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var105
                                                                                    )
                                                                                    == -886359734
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var105
                                                                                    )
                                                                                    == (600485148 ^ var105)) {
                                                                                var127 = 547961410 ^ var105;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var105
                                                                                        )
                                                                                        == -554078239
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var105
                                                                                        )
                                                                                        == (1345003376 ^ var105)) {
                                                                                    var127 = 276328301 ^ var105;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                var105 = 1283028238 ^ var105;
                                                                break;
                                                            }
                                                        case 3575353:
                                                            label479:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 3575297:
                                                                        var105 ^= 621448394;
                                                                        break label479;
                                                                    case 190086100:
                                                                    default:
                                                                        break label471;
                                                                    case 552948196:
                                                                        break;
                                                                    case 1317462357:
                                                                        break label479;
                                                                }
                                                            }

                                                            Minecraft var38 = f2632;
                                                            EntityPlayerSP var39 = var38.thePlayer;
                                                            MovementInput var40 = var39.movementInput;
                                                            float var88 = 1.0F;
                                                            var40.moveForward = var88;
                                                            Minecraft var41 = f2632;
                                                            EntityPlayerSP var42 = var41.thePlayer;
                                                            MovementInput var43 = var42.movementInput;
                                                            float var89 = 0.0F;
                                                            var43.moveStrafe = var89;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -280586887
                                                                )
                                                             {
                                                                break label548;
                                                            }

                                                            var105 = 1330249936 ^ var105;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 236651892) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var108) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -1793682437:
                                                                        var105 = 141560667 ^ var105;
                                                                        break;
                                                                    case 255700083:
                                                                        var105 = 456486058 ^ var105;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != -694761181) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                != -694761181
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            != (166457226 ^ var105)
                                                                    );

                                                                    int var125 = 1980951881 ^ var105;
                                                                    throw new IOException("double");
                                                                }

                                                                var105 = 1610679241 ^ var105;
                                                                break;
                                                            }
                                                        case 3575357:
                                                            label494:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 3575297:
                                                                        var105 ^= 548437142;
                                                                    case 984063136:
                                                                        break label494;
                                                                    case 1906739157:
                                                                    default:
                                                                        break label547;
                                                                    case 1980487922:
                                                                }
                                                            }

                                                            Minecraft var16 = f2632;
                                                            EntityPlayerSP var17 = var16.thePlayer;
                                                            MovementInput var18 = var17.movementInput;
                                                            float var80 = 0.0F;
                                                            var18.moveForward = var80;
                                                            Minecraft var19 = f2632;
                                                            EntityPlayerSP var20 = var19.thePlayer;
                                                            MovementInput var21 = var20.movementInput;
                                                            float var81 = -1.0F;
                                                            var21.moveStrafe = var81;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1030678631) {
                                                                break label593;
                                                            }

                                                            label486:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 87314246:
                                                                        break label486;
                                                                    case 220142564:
                                                                        var105 ^= 297425418;
                                                                        break label486;
                                                                    case 614623399:
                                                                    default:
                                                                        break label568;
                                                                    case 1852151047:
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 20071306) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var114) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case 239357785:
                                                                        var105 = m2717(var105, 2002950005);
                                                                        break;
                                                                    case 1329842121:
                                                                        var105 ^= 2135058023;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1252985614) {
                                                                break label593;
                                                            }

                                                            var105 = m2717(var105, 1283048563);
                                                            break;
                                                        case 3575359:
                                                            label501:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 3575297:
                                                                        var105 ^= 989805048;
                                                                        break label501;
                                                                    case 844761842:
                                                                        break;
                                                                    case 1223576921:
                                                                    default:
                                                                        break label596;
                                                                    case 2017280102:
                                                                        break label501;
                                                                }
                                                            }

                                                            Minecraft var32 = f2632;
                                                            EntityPlayerSP var33 = var32.thePlayer;
                                                            MovementInput var34 = var33.movementInput;
                                                            float var86 = -1.0F;
                                                            var34.moveForward = var86;
                                                            Minecraft var35 = f2632;
                                                            EntityPlayerSP var36 = var35.thePlayer;
                                                            MovementInput var37 = var36.movementInput;
                                                            float var87 = -1.0F;
                                                            var37.moveStrafe = var87;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 283852009) {
                                                                break label596;
                                                            }

                                                            var105 ^= 953073008;
                                                            break;
                                                        default:
                                                            var105 = m2717(var105, 36799624);
                                                    }

                                                    Minecraft var22 = f2632;
                                                    EntityPlayerSP var23 = var22.thePlayer;
                                                    MovementInput var24 = var23.movementInput;
                                                    byte var25 = var24.sneak;
                                                    if (var25 == (450091757 ^ var105)) {
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                case 66740984:
                                                                    var105 = 888966697 ^ var105;
                                                                    return;
                                                                case 832009027:
                                                                default:
                                                                    break label546;
                                                                case 994112649:
                                                                    break;
                                                                case 1767198621:
                                                                    return;
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -694233240) {
                                                        var105 ^= 1143371342;
                                                        Minecraft var26 = f2632;
                                                        EntityPlayerSP var27 = var26.thePlayer;
                                                        MovementInput var28 = var27.movementInput;
                                                        float var82 = var28.moveForward;
                                                        float var101 = 0.3F;
                                                        float var83 = var82 * var101;
                                                        var28.moveForward = var83;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -139631334) {
                                                            break label547;
                                                        }

                                                        var105 ^= 1901854536;
                                                        Minecraft var29 = f2632;
                                                        EntityPlayerSP var30 = var29.thePlayer;
                                                        MovementInput var31 = var30.movementInput;
                                                        float var84 = var31.moveStrafe;
                                                        float var102 = 0.3F;
                                                        float var85 = var84 * var102;
                                                        var31.moveStrafe = var85;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 2104663897) {
                                                            var105 = 25233199 ^ var105;
                                                            return;
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1795318699) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                        == (311555992 ^ var105)) {
                                                        int var135 = 1580732449 ^ var105;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1376916232
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                == (799018915 ^ var105)) {
                                                            var135 = 2019714455 ^ var105;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1686985771
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == (310643315 ^ var105)) {
                                                                var135 = 130232341 ^ var105;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        == 2104663897
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        == (421049499 ^ var105)) {
                                                                    var135 = 1221159897 ^ var105;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            == 1329842121
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            == (110296933 ^ var105)) {
                                                                        var135 = 1999631835 ^ var105;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                == -285469687
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                == (1798490491 ^ var105)) {
                                                                            var135 = 1721879953 ^ var105;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var105
                                                                                    )
                                                                                    == -694233240
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var105
                                                                                    )
                                                                                    == (33801460 ^ var105)) {
                                                                                var135 = 1562426006 ^ var105;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var105
                                                                                        )
                                                                                        == 331971625
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var105
                                                                                        )
                                                                                        == (879746535 ^ var105)) {
                                                                                    var135 = 809482015 ^ var105;
                                                                                    throw new IllegalAccessException();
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

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -730285245) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != (1964353290 ^ var105));

                                            int var154 = 388196524 ^ var105;
                                            throw new IOException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -503954358) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1994546824 ^ var105)) {
                                                int var151 = 1768391066 ^ var105;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 653773017
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (14560187 ^ var105)
                                                    )
                                                 {
                                                    var151 = 849056035 ^ var105;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -875616797
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                            == (787159931 ^ var105)) {
                                                        var151 = 410921680 ^ var105;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -424622047) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (421174333 ^ var105)) {
                                            int var149 = 2009264534 ^ var105;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -974496493
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1283788388 ^ var105)) {
                                                var149 = 22224241 ^ var105;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 255700083) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (372798628 ^ var105)) {
                                        int var146 = 240790127 ^ var105;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1097770485
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1978708215 ^ var105)) {
                                            var146 = 2037673561 ^ var105;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -68008832) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (698853130 ^ var105)) {
                                    int var143 = 548283865 ^ var105;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1903863329
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (79878552 ^ var105)) {
                                        var143 = 789022272 ^ var105;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -139631334
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1041689856 ^ var105)) {
                                            var143 = 590096660 ^ var105;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -280586887) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1819029954 ^ var105)) {
                                int var132 = 971341492 ^ var105;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -534823944
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (263495603 ^ var105)) {
                                    var132 = 1978000361 ^ var105;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 109885080) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != (1606851873 ^ var105));

                    int var148 = 617418396 ^ var105;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -1252985614) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (973090839 ^ var105)) {
                        int var123 = 76432082 ^ var105;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1030678631
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1939008007 ^ var105)) {
                            var123 = 1120659308 ^ var105;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 283852009) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != (1963161785 ^ var105));

            int var10000 = 101782102 ^ var105;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1957724825) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != (519314324 ^ var105));

        int var134 = 304803035 ^ var105;
        throw new RuntimeException("double");
    }

    static {
        f2636[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2636[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 837268166 ^ 1104516481 ^ Integer.parseInt("1458939812");
        int var3 = new Random(-2987644042395825898L).nextInt();
        f2633 = 828394094 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 909903641) {
            var6 = 179080160 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2632 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1666734105) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (238065240 ^ var6)) {
                    int var10000 = 1760095858 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 909903641
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (428190720 ^ var6)) {
                        var10000 = 541770298 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String jozuzsmqtc(byte[] par0, int par1) {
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
        String var29 = f2635;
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

    private static byte[] m2716() {
        return new byte[0];
    }

    private static int m2717(int par0, int par1) {
        return par1 ^ par0;
    }
}
