package dev.tenacity.module.impl.misc;


import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Spammer extends Module {
    private StringSetting f2362;
    private NumberSetting f2363;
    private MultipleBoolSetting f2364;
    private TimerUtil f2365;
    private static int f2366;
    private transient int f2367;
    private static String[] f2368 = new String[19];


    public void onMotionEvent(Location par0) {
        int var45;
        label211: {
            label198: {
                var45 = 543892514 ^ 1306515813 ^ 1354739359;
                label186:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -396714303) {
                    var45 = 1926765842 ^ var45;
                    Spammer var2 = this;
                    StringSetting var6 = var2.f2362;
                    String var7 = var6.getString();
                    String var5 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 2124052050) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 2124052050) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1049366050 ^ var45));

                        int var65 = 28155013 ^ var45;
                        throw new IOException("double");
                    }

                    var45 = 124839519 ^ var45;
                    String var8 = var5;
                    if (var8 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1159546026) {
                            break label211;
                        }

                        var45 = 1087757511 ^ var45;
                        Spammer var9 = this;
                        TimerUtil var10 = var9.f2365;
                        Spammer var3 = this;
                        MultipleBoolSetting var25 = var3.f2364;
                        String var4 = nbgpbgfiks(m2385(), m2383(), var45);
                        BooleanSetting var26 = var25.getSetting(var4);
                        byte var27 = (byte)((var26.isEnabled()) ? 1 : 0);
                        long var31;
                        if (var27 != (141980754 ^ var45)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1135846032) {
                                break label186;
                            }

                            var45 = 2053442714 ^ var45;
                            var31 = 2000L;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1868839357) {
                                break label198;
                            }

                            var45 = 612948580 ^ var45;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 130932150) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var43) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                    case -1260579486:
                                        var45 = m2387(var45, 418591734);
                                        break;
                                    case 592033947:
                                        var45 = m2387(var45, 704751177);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1933871826) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1933871826) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (597240580 ^ var45));

                                    int var10000 = 1257501136 ^ var45;
                                    throw new RuntimeException("double");
                                }

                                var45 = m2387(var45, 1550923213);
                            }
                        } else {
                            var45 = m2387(var45, 685040077);
                            Spammer var28 = this;
                            NumberSetting var29 = var28.f2363;
                            Double var30 = var29.getValue();
                            var31 = var30.longValue();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 85241081) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 85241081) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (63524217 ^ var45));

                                int var61 = 1037251580 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 851128584 ^ var45;
                        }

                        byte var11 = (byte)((var10.hasTimeElapsed(var31)) ? 1 : 0);
                        if (var11 == (303670423 ^ var45)) {
                            var45 = 2008280260 ^ var45;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1865603912) {
                            break label186;
                        }

                        var45 = 928630907 ^ var45;
                        Spammer var12 = this;
                        MultipleBoolSetting var13 = var12.f2364;
                        String var33 = nbgpbgfiks(m2386(), m2383(), var45);
                        BooleanSetting var14 = var13.getSetting(var33);
                        byte var15 = (byte)((var14.isEnabled()) ? 1 : 0);
                        if (var15 != (624979180 ^ var45)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 704866145) {
                                break label211;
                            }

                            var45 = 908949388 ^ var45;
                            StringBuilder var16 = new StringBuilder();
                            String var34 = var5;
                            StringBuilder var17 = var16.append(var34);
                            String var35 = nbgpbgfiks(m2384(), m2383(), var45);
                            StringBuilder var18 = var17.append(var35);
                            byte var36 = (byte)(325917546 ^ var45);
                            int var39 = 325885376 ^ var45;
                            int var37 = MathUtils.getRandomInRange(var36, var39);
                            StringBuilder var19 = var18.append(var37);
                            String var20 = var19.toString();
                            var5 = var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1687627008) {
                                break label186;
                            }

                            var45 = 1535910638 ^ var45;
                        } else {
                            var45 = 1839289698 ^ var45;
                        }

                        Minecraft var21 = mc;
                        EntityPlayerSP var22 = var21.thePlayer;
                        String var38 = var5;
                        var22.sendChatMessage(var38);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1191824498) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1191824498) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1763398581 ^ var45));

                            int var54 = 1097264372 ^ var45;
                            throw new IllegalAccessException("double");
                        }

                        var45 = 1833564856 ^ var45;
                        Spammer var23 = this;
                        TimerUtil var24 = var23.f2365;
                        var24.reset();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 759568817) {
                            var45 = 1073908581 ^ var45;
                            return;
                        }
                        break label211;
                    }

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                            case 62702284:
                                return;
                            case 213736963:
                                var45 = 755622086 ^ var45;
                                return;
                            case 510609320:
                                break;
                            case 1036079643:
                            default:
                                break label198;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 592033947) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1135629923 ^ var45)) {
                        int var55 = 1011272942 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 760365723
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1819592246 ^ var45)) {
                            var55 = 543514723 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1135846032
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (417143841 ^ var45)) {
                                var55 = 2072057052 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1865603912
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (263935325 ^ var45)) {
                                    var55 = 713484266 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1687627008
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1843918199 ^ var45)) {
                                        var55 = 1705562953 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -396714303
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (25084686 ^ var45)) {
                                            var55 = 281503043 ^ var45;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1868839357) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (643270815 ^ var45));

            int var53 = 1244742047 ^ var45;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1159546026) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1847959846 ^ var45)) {
                int var62 = 1065349582 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 704866145
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1787823227 ^ var45)) {
                    var62 = 1603037961 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 759568817
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (28224125 ^ var45)) {
                        var62 = 839432868 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public Spammer() {
        super("Spammer", Category.MISC, "Spams in chat");
        int var48 = 637213878 ^ 871881138;
        
        String var2 = "Spammer";
        Category var3 = Category.MISC;
        String var4 = "Spams in chat";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var48)) {
                case 179874747:
                    var48 = 1206965231 ^ var48;
                case 1965232725:
                    var48 = 693476311 ^ 1202541243 ^ Integer.parseInt("1057283975");
                    this.f2367 = 897074721 ^ f2366;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var48)) {
                            case 249052571:
                                var48 ^= 1180365271;
                                break label25;
                            case 1446681642:
                            default:
                                throw new IOException();
                            case 1704656638:
                                break;
                            case 1840130428:
                                break label25;
                        }
                    }
                case 942045656:
                    break;
                case 1171142520:
                default:
                    throw new IOException();
            }
        }

        var48 = 482075134 ^ var48;
        Spammer var15 = this;
        String var26 = "Text";
        StringSetting var20 = new StringSetting(var26);
        var15.f2362 = var20;
        var48 = 1217293743 ^ var48;
        Spammer var16 = this;
        String var27 = "Delay";
        double var5 = 100.0;
        double var7 = 1000.0;
        double var10 = 100.0;
        double var13 = 1.0;
        NumberSetting var21 = new NumberSetting(var27, var5, var7, var10, var13);
        var16.f2363 = var21;
        var48 = 319118335 ^ var48;
        Spammer var17 = this;
        String var28 = "Settings";
        byte var32 = 2;
        BooleanSetting[] var33 = new BooleanSetting[var32];
        byte var40 = 0;
        String var12 = "AntiSpam";
        boolean var44 = false;
        BooleanSetting var9 = new BooleanSetting(var12, var44);
        var33[var40] = var9;
        byte var41 = 1;
        String var43 = "Bypass";
        boolean var45 = false;
        BooleanSetting var42 = new BooleanSetting(var43, var45);
        var33[var41] = var42;
        MultipleBoolSetting var22 = new MultipleBoolSetting(var28, var33);
        var17.f2364 = var22;
        var48 = 1951929185 ^ var48;
        Spammer var18 = this;
        TimerUtil var23 = new TimerUtil();
        var18.f2365 = var23;
        var48 = 2024600844 ^ var48;
        Spammer var19 = this;
        byte var24 = 3;
        Setting[] var25 = new Setting[var24];
        byte var29 = 0;
        Spammer var34 = this;
        StringSetting var35 = var34.f2362;
        var25[var29] = var35;
        byte var30 = 1;
        Spammer var36 = this;
        NumberSetting var37 = var36.f2363;
        var25[var30] = var37;
        byte var31 = 2;
        Spammer var38 = this;
        MultipleBoolSetting var39 = var38.f2364;
        var25[var31] = var39;
        var19.addSettings(var25);
        var48 = 1239190186 ^ var48;
    }

    static {
        f2368[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2368[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2368[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2368[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2368[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2368[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2368[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2368[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2368[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2368[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2368[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2368[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2368[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2368[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2368[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2368[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2368[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2368[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2368[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-683583638525866524L).nextInt();
        f2366 = -1010851115 ^ var3;
    }

    public static String nbgpbgfiks(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var9 = Integer.toString(var3);
        byte[] var10 = var9.getBytes();
        byte[] var7 = var10;
        byte var11 = 0;
        int var8 = var11;

        while (true) {
            int var12 = var8;
            byte[] var4 = par0;
            int var16 = var4.length;
            if (var12 >= var16) {
                byte[] var25 = par0;
                Charset var30 = StandardCharsets.UTF_16;
                return new String(var25, var30);
            }

            byte[] var13 = par0;
            int var17 = var8;
            byte var19 = var13[var17];
            byte[] var26 = var7;
            int var5 = var8;
            byte[] var6 = var7;
            int var34 = var6.length;
            int var31 = var5 % var34;
            byte var27 = var26[var31];
            int var20 = var19 ^ var27;
            byte var21 = (byte)var20;
            var13[var17] = var21;
            byte[] var14 = par0;
            int var18 = var8;
            byte var22 = var14[var18];
            byte[] var28 = par1;
            int var32 = var8;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var29 = var28[var33];
            int var23 = var22 ^ var29;
            byte var24 = (byte)var23;
            var14[var18] = var24;
            var8++;
        }
    }

    private static byte[] m2383() {
        return new byte[]{
            7,
            3,
            35,
            81,
            96,
            76,
            78,
            82,
            93,
            50,
            64,
            101,
            121,
            65,
            118,
            115,
            109,
            60,
            42,
            106,
            105,
            84,
            6,
            68,
            86,
            119,
            113,
            59,
            63,
            4,
            89,
            75,
            4,
            17,
            104,
            101,
            64,
            28,
            80,
            8,
            27,
            3,
            72,
            17,
            41,
            42,
            117,
            85,
            93,
            64,
            69,
            92,
            31,
            57,
            69,
            108,
            87,
            17,
            81,
            106,
            87,
            105,
            30,
            24,
            96,
            14,
            14,
            72,
            115,
            98
        };
    }

    private static byte[] m2384() {
        return new byte[]{-54, -50, 22, 72};
    }

    private static byte[] m2385() {
        return new byte[]{-56, -56, 18, 42, 88, 5, 121, 23, 105, 98, 116, 39, 64, 10};
    }

    private static byte[] m2386() {
        return new byte[]{-49, -50, 23, 41, 87, 27, 127, 30, 109, 109, 114, 2, 64, 6, 79, 35, 85, 97};
    }

    private static int m2387(int par0, int par1) {
        return par0 ^ par1;
    }
}
