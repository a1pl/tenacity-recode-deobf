package dev.tenacity.module.impl.movement;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Spider extends Module {
    private ModeSetting f1593;
    private static int f1594;
    private transient int f1595;
    private static String f1596 = ByteBuffer.wrap(m1384()).asCharBuffer().toString();
    private static String[] f1597 = new String[13];

    public Spider() {
        super("Spider", Category.MOVEMENT, "Climbs you up walls like a spider");
        int var23 = 1238292936 ^ 1705654411;
        
        String var2 = "Spider";
        Category var3 = Category.MOVEMENT;
        String var4 = "Climbs you up walls like a spider";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                case 100882453:
                    var23 = 1485105132 ^ var23;
                case 2130465928:
                    var23 = 206146451 ^ 458660773 ^ Integer.parseInt("1677661849");
                    this.f1595 = 1780431292 ^ f1594;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                            case 41056275:
                                var23 ^= 564324721;
                                break label25;
                            case 313228332:
                            default:
                                throw new RuntimeException();
                            case 719666263:
                                break;
                            case 805665690:
                                break label25;
                        }
                    }
                case 754349016:
                default:
                    throw new RuntimeException();
                case 1234942210:
            }
        }

        var23 = 1235225819 ^ var23;
        Spider var9 = this;
        String var14 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 2;
        String[] var18 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var18[var7] = var8;
        byte var19 = 1;
        String var20 = "Verus";
        var18[var19] = var20;
        ModeSetting var11 = new ModeSetting(var14, var5, var18);
        var9.f1593 = var11;
        var23 = 1963504984 ^ var23;
        Spider var10 = this;
        byte var12 = 1;
        Setting[] var13 = new Setting[var12];
        byte var15 = 0;
        Spider var16 = this;
        ModeSetting var17 = var16.f1593;
        var13[var15] = var17;
        var10.addSettings(var13);
        var23 = 1166054763 ^ var23;
    }


    public void onMotionEvent(Location par0) {
        int var45;
        label278: {
            label295: {
                label276: {
                    label275: {
                        label274: {
                            var45 = 151353522 ^ 1197849285 ^ 1510329663;
                            label273:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1557628352) {
                                var45 = 104443956 ^ var45;
                                Spider var2 = this;
                                Spider var3 = this;
                                ModeSetting var36 = var3.f1593;
                                String var37 = var36.getMode();
                                var2.setSuffix(var37);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1830421536) {
                                    break label274;
                                }

                                var45 = 298600220 ^ var45;
                                Minecraft var6 = mc;
                                EntityPlayerSP var7 = var6.thePlayer;
                                byte var8 = (byte)((var7.isCollidedHorizontally) ? 1 : 0);
                                if (var8 == (59832416 ^ var45)) {
                                    var45 = m1385(var45, 1891145474);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 478659328) {
                                    break label275;
                                }

                                var45 ^= 373085654;
                                Minecraft var9 = mc;
                                EntityPlayerSP var10 = var9.thePlayer;
                                byte var11 = (byte)((var10.onGround) ? 1 : 0);
                                if (var11 == (363605430 ^ var45)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1386123856) {
                                        break label278;
                                    }

                                    var45 = 1167426994 ^ var45;
                                    Minecraft var12 = mc;
                                    EntityPlayerSP var13 = var12.thePlayer;
                                    byte var14 = (byte)((var13.isCollidedVertically) ? 1 : 0);
                                    if (var14 != (1345955844 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -2117255134) {
                                            var45 = 1321667617 ^ var45;
                                            return;
                                        }
                                        break label274;
                                    }

                                    var45 = m1385(var45, 1695854639);
                                } else {
                                    var45 ^= 545338781;
                                }

                                byte var5;
                                Spider var15 = this;
                                ModeSetting var16 = var15.f1593;
                                String var17 = var16.getMode();
                                String var4 = var17;
                                byte var18 = (byte)(-892147756 ^ var45);
                                var5 = var18;
                                String var19 = var4;
                                int var20 = var19.hashCode();
                                int var47 = var20 ^ var45;
                                label270:
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                    case 7375033:
                                        var45 = m1385(var45, 883889761);
                                        String var21 = var4;
                                        String var38 = iaecduwiri(m1383(), var45);
                                        byte var22 = (byte)((var21.equals(var38)) ? 1 : 0);
                                        if (var22 != (25300554 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 202404432) {
                                                break label273;
                                            }

                                            var45 = 996758798 ^ var45;
                                            byte var23 = (byte)(988502853 ^ var45);
                                            var5 = var23;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -681911775) {
                                                break label274;
                                            }

                                            var45 = 2078983650 ^ var45;
                                            break;
                                        } else {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                    case 23719143:
                                                        var45 ^= 1082364140;
                                                        break label270;
                                                    case 526393798:
                                                    default:
                                                        break label278;
                                                    case 1722792587:
                                                        break label270;
                                                    case 1884214457:
                                                }
                                            }
                                        }
                                    case 69047321:
                                        var45 = 659588801 ^ var45;
                                        String var33 = var4;
                                        String var42 = iaecduwiri(m1382(), var45);
                                        byte var34 = (byte)((var33.equals(var42)) ? 1 : 0);
                                        if (var34 != (310222570 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1813186736) {
                                                break label274;
                                            }

                                            var45 = 322185421 ^ var45;
                                            byte var35 = (byte)(21607975 ^ var45);
                                            var5 = var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 172863800) {
                                                break label295;
                                            }

                                            var45 = 2051808676 ^ var45;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 240813896) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var49) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                                    case -668115941:
                                                        var45 = 326891021 ^ var45;
                                                        break;
                                                    case 667051723:
                                                        var45 = m1385(var45, 210112855);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1139993715) {
                                                break label275;
                                            }

                                            var45 ^= 696238888;
                                        } else {
                                            var45 = 1400635468 ^ var45;
                                        }
                                        break;
                                    default:
                                        label269:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                case 117926910:
                                                    var45 ^= 1949075085;
                                                    break label269;
                                                case 734914304:
                                                default:
                                                    break label276;
                                                case 1312551243:
                                                    break;
                                                case 1876611695:
                                                    break label269;
                                            }
                                        }
                                }

                                byte var24 = var5;
                                var47 = var24 ^ var45;
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                    case 234054240:
                                        var45 = m1385(var45, 1916252692);
                                        Minecraft var31 = mc;
                                        EntityPlayerSP var32 = var31.thePlayer;
                                        var32.jump();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1716427375) {
                                            break label275;
                                        }

                                        var45 = 672538681 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -654285736) {
                                            var45 = 74591727 ^ var45;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 212811747) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var48) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                                    case -999515493:
                                                        var45 = m1385(var45, 568998810);
                                                        break;
                                                    case -91157728:
                                                        var45 = 1177913773 ^ var45;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -885176758) {
                                                var45 = 709871531 ^ var45;
                                                return;
                                            }
                                            break label275;
                                        }
                                        break label274;
                                    case 234054242:
                                        var45 = m1385(var45, 1272909833);
                                        Minecraft var25 = mc;
                                        EntityPlayerSP var26 = var25.thePlayer;
                                        int var27 = var26.ticksExisted;
                                        byte var39 = (byte)(182357676 ^ var45);
                                        int var28 = var27 % var39;
                                        if (var28 == (182357679 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1458861432) {
                                                var45 = 54871330 ^ var45;
                                                Minecraft var29 = mc;
                                                EntityPlayerSP var30 = var29.thePlayer;
                                                double var40 = 0.42F;
                                                var30.motionY = var40;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1289641064) {
                                                    var45 = 2058593519 ^ var45;
                                                    return;
                                                }
                                                break label295;
                                            }
                                            break label276;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                case 84885165:
                                                    var45 = 2046222797 ^ var45;
                                                    return;
                                                case 303796160:
                                                default:
                                                    break label275;
                                                case 1310634045:
                                                    return;
                                                case 1530809732:
                                            }
                                        }
                                    default:
                                        var45 = m1385(var45, 841609668);
                                        return;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1723630829) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1194627491 ^ var45)) {
                                    int var10000 = 337417833 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 202404432
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (210469776 ^ var45)) {
                                        var10000 = 1353965442 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1557628352
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (421964065 ^ var45)) {
                                            var10000 = 503612330 ^ var45;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -681911775) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1798764166 ^ var45)) {
                                int var72 = 1792527673 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 135066930
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1703176877 ^ var45)) {
                                    var72 = 1455210974 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 667051723
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1975713572 ^ var45)) {
                                        var72 = 1624884918 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -134930136
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (912108760 ^ var45)) {
                                            var72 = 1925825494 ^ var45;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1830421536
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1890270296 ^ var45)) {
                                                var72 = 24424617 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -668115941
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1384887021 ^ var45)
                                                    )
                                                 {
                                                    var72 = 44456203 ^ var45;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1813186736
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                            == (469240569 ^ var45)) {
                                                        var72 = 197205659 ^ var45;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -2117255134
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                == (688653307 ^ var45)) {
                                                            var72 = 1844525067 ^ var45;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -91157728
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                    == (1537908007 ^ var45)) {
                                                                var72 = 358046484 ^ var45;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                        == -654285736
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                        == (1218028903 ^ var45)) {
                                                                    var72 = 1395441867 ^ var45;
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
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1716427375) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (243794886 ^ var45)) {
                            int var67 = 531298314 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -885176758
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (726167051 ^ var45)) {
                                var67 = 7533597 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1139993715
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (384638944 ^ var45)) {
                                    var67 = 733852203 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 478659328
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (942061185 ^ var45)) {
                                        var67 = 1436388645 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1452752551
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (202779386 ^ var45)) {
                                            var67 = 454313629 ^ var45;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1458861432) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (803584799 ^ var45));

                int var64 = 1323716735 ^ var45;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 172863800) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (216946205 ^ var45)) {
                    int var65 = 305450013 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1289641064
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (52019843 ^ var45)) {
                        var65 = 1786063533 ^ var45;
                        throw new IOException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1386123856) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1550613255 ^ var45));

        int var63 = 1059554610 ^ var45;
        throw new RuntimeException("double");
    }

    static {
        f1597[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1597[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1597[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1597[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1597[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1597[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1597[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1597[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1597[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1597[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1597[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1597[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1597[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-157691882890242108L).nextInt();
        f1594 = 624439697 ^ var3;
    }

    public static String iaecduwiri(byte[] par0, int par1) {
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
        String var29 = f1596;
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

    private static byte[] m1382() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
    }

    private static byte[] m1383() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 7};
    }

    private static byte[] m1384() {
        return new byte[]{
            51, 103, 48, 83, 50, 92, 53, 94, 48, 95, 49, 92, 50, 83, 50, 99, 51, 85, 48, 71, 53, 65, 50, 70
        };
    }

    private static int m1385(int par0, int par1) {
        return par1 ^ par0;
    }
}
