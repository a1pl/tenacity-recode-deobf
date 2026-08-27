package dev.tenacity.module.impl.combat;


import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AntiBot extends Module {
    private static final Minecraft f2152;
    private static final String f2153 = "^[a-zA-Z0-9_]{1,16}$";
    private BooleanSetting f2154;
    private BooleanSetting f2155;
    private BooleanSetting f2156;
    private BooleanSetting f2157;
    private BooleanSetting f2158;
    private BooleanSetting f2159;
    private BooleanSetting f2160;
    private static int f2161;
    private transient int f2162;
    private static String[] f2163 = new String[19];

    public AntiBot() {
        super("AntiBot", Category.COMBAT, "Filters out NPCs and anticheat bots from combat targets");
        int var59 = 2013885833 ^ 928971777;
        
        String var2 = "AntiBot";
        Category var3 = Category.COMBAT;
        String var4 = "Filters out NPCs and anticheat bots from combat targets";
        
        var59 = m2188(var59, 1679168932);
        var59 = 1407717648 ^ 2025391204 ^ Integer.parseInt("1083736");
        this.f2162 = 1596901351 ^ f2161;
        var59 = m2188(var59, 1551638452);
        var59 = 598645312 ^ var59;
        AntiBot var6 = this;
        String var23 = "TabList";
        boolean var5 = true;
        BooleanSetting var14 = new BooleanSetting(var23, var5);
        var6.f2154 = var14;
        var59 = 129098571 ^ var59;
        AntiBot var7 = this;
        String var24 = "Latency";
        boolean var37 = true;
        BooleanSetting var15 = new BooleanSetting(var24, var37);
        var7.f2155 = var15;
        var59 = 1499545614 ^ var59;
        AntiBot var8 = this;
        String var25 = "ValidName";
        boolean var38 = true;
        BooleanSetting var16 = new BooleanSetting(var25, var38);
        var8.f2156 = var16;
        var59 = 1053806216 ^ var59;
        AntiBot var9 = this;
        String var26 = "NPC Prefix";
        boolean var39 = true;
        BooleanSetting var17 = new BooleanSetting(var26, var39);
        var9.f2157 = var17;
        var59 = 1781319724 ^ var59;
        AntiBot var10 = this;
        String var27 = "HasMoved";
        boolean var40 = true;
        BooleanSetting var18 = new BooleanSetting(var27, var40);
        var10.f2158 = var18;
        var59 = 1685731210 ^ var59;
        AntiBot var11 = this;
        String var28 = "Age";
        boolean var41 = true;
        BooleanSetting var19 = new BooleanSetting(var28, var41);
        var11.f2159 = var19;
        var59 = 167615385 ^ var59;
        AntiBot var12 = this;
        String var29 = "ColorPrefix";
        boolean var42 = true;
        BooleanSetting var20 = new BooleanSetting(var29, var42);
        var12.f2160 = var20;
        var59 = 1480888617 ^ var59;
        AntiBot var13 = this;
        byte var21 = 7;
        Setting[] var22 = new Setting[var21];
        byte var30 = 0;
        AntiBot var43 = this;
        BooleanSetting var44 = var43.f2154;
        var22[var30] = var44;
        byte var31 = 1;
        AntiBot var45 = this;
        BooleanSetting var46 = var45.f2155;
        var22[var31] = var46;
        byte var32 = 2;
        AntiBot var47 = this;
        BooleanSetting var48 = var47.f2156;
        var22[var32] = var48;
        byte var33 = 3;
        AntiBot var49 = this;
        BooleanSetting var50 = var49.f2157;
        var22[var33] = var50;
        byte var34 = 4;
        AntiBot var51 = this;
        BooleanSetting var52 = var51.f2158;
        var22[var34] = var52;
        byte var35 = 5;
        AntiBot var53 = this;
        BooleanSetting var54 = var53.f2159;
        var22[var35] = var54;
        byte var36 = 6;
        AntiBot var55 = this;
        BooleanSetting var56 = var55.f2160;
        var22[var36] = var56;
        var13.addSettings(var22);
        var59 = 481338549 ^ var59;
    }

    public static boolean isBot(EntityPlayer par0) {
        int var130;
        label942: {
            label871: {
                label870: {
                    label960: {
                        label944: {
                            label961: {
                                label859: {
                                    label858: {
                                        label945: {
                                            label946: {
                                                label855: {
                                                    label947: {
                                                        label948: {
                                                            label852: {
                                                                label851: {
                                                                    label850: {
                                                                        var130 = 506511885 ^ 756023212 ^ 2069797967;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == 1124929394) {
                                                                            var130 ^= 850117197;
                                                                            EntityPlayer var1 = par0;
                                                                            if (var1 == null) {
                                                                                var130 = m2188(var130, 1594863882);
                                                                                return (((byte)(
                                                                                    633721513 ^ var130
                                                                                )) != 0);


                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var130
                                                                                )
                                                                                != -699196133) {
                                                                                break label850;
                                                                            }

                                                                            var130 ^= 1847044972;
                                                                            Minecraft var7 = f2152;
                                                                            EntityPlayerSP var8 = var7.thePlayer;
                                                                            if (var8 == null) {
                                                                                var130 = 823663206 ^ var130;
                                                                                return (((byte)(
                                                                                    633721513 ^ var130
                                                                                )) != 0);


                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var130
                                                                                )
                                                                                != -1494333832) {
                                                                                break label851;
                                                                            }

                                                                            var130 ^= 1045940049;
                                                                            Minecraft var9 = f2152;
                                                                            WorldClient var10 = var9.theWorld;
                                                                            if (var10 == null) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == 1414561009) {
                                                                                    var130 = 256892215 ^ var130;
                                                                                    return (((byte)(
                                                                                        633721513 ^ var130
                                                                                    )) != 0);


                                                                                }
                                                                            } else {
                                                                                label845:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var130
                                                                                    )) {
                                                                                        case 40588488:
                                                                                            var130 ^= 913917508;
                                                                                            break label845;
                                                                                        case 231248177:
                                                                                            break;
                                                                                        case 474580168:
                                                                                            break label845;
                                                                                        case 1744736769:
                                                                                        default:
                                                                                            break label852;
                                                                                    }
                                                                                }

                                                                                EntityPlayer var11 = par0;
                                                                                Minecraft var2 = f2152;
                                                                                EntityPlayerSP var104 = var2.thePlayer;
                                                                                if (var11 == var104) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == -409317680) {
                                                                                        var130 = 1040094736 ^ var130;
                                                                                        return (((byte)(
                                                                                            554557386 ^ var130
                                                                                        )) != 0);


                                                                                    }
                                                                                    break label960;
                                                                                }

                                                                                var130 = m2188(var130, 1998453463);
                                                                                Client var12 = Client.INSTANCE;
                                                                                ModuleManager var13 = var12.getModuleCollection();
                                                                                Class<AntiBot> var105 = AntiBot.class;
                                                                                Module var14 = var13.getModule(var105);
                                                                                AntiBot var15 = (AntiBot)var14;
                                                                                AntiBot var4 = var15;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    != 1601542251) {
                                                                                    break label948;
                                                                                }

                                                                                var130 ^= 1845600297;
                                                                                AntiBot var16 = var4;
                                                                                label838:
                                                                                if (var16 != null) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 796432672) {
                                                                                        break label947;
                                                                                    }

                                                                                    var130 ^= 1808470532;
                                                                                    AntiBot var17 = var4;
                                                                                    byte var18 = (byte)((var17.isEnabled()) ? 1 : 0);
                                                                                    if (var18 == (1847853344 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == 1897924867) {
                                                                                            var130 ^= 1677066909;
                                                                                            return (((byte)(
                                                                                                231867325 ^ var130
                                                                                            )) != 0);


                                                                                        }
                                                                                        break label947;
                                                                                    }

                                                                                    var130 = m2188(var130, 613430833);
                                                                                    Minecraft var19 = f2152;
                                                                                    NetHandlerPlayClient var20 = var19.getNetHandler();
                                                                                    NetworkPlayerInfo var103;
                                                                                    if (var20 != null) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1436661898) {
                                                                                            break label942;
                                                                                        }

                                                                                        var130 = 32293935 ^ var130;
                                                                                        Minecraft var98 = f2152;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1523030514) {
                                                                                            break label944;
                                                                                        }

                                                                                        var130 = 1319164717 ^ var130;
                                                                                        NetHandlerPlayClient var99 = var98.getNetHandler();
                                                                                        EntityPlayer var113 = par0;
                                                                                        String var114 = var113.getName();
                                                                                        var103 = var99.getPlayerInfo(
                                                                                            var114
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 801194136) {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 801194136
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == (
                                                                                                        1697236835
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    int var147 = 1247601797
                                                                                                        ^ var130;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == 1883147811
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == (
                                                                                                                1844214676
                                                                                                                    ^ var130
                                                                                                            )) {
                                                                                                        var147 = 94431237
                                                                                                            ^ var130;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var130 = m2188(
                                                                                            var130, 1811937751
                                                                                        );

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )
                                                                                                != 86984812) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IOException();
                                                                                        } catch (IOException var128) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var130
                                                                                            )) {
                                                                                                case -1799608871:
                                                                                                    var130 = m2188(
                                                                                                        var130,
                                                                                                        1743560476
                                                                                                    );
                                                                                                    break;
                                                                                                case 1883147811:
                                                                                                    var130 = m2188(
                                                                                                        var130,
                                                                                                        998034019
                                                                                                    );
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -1411850950) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != -1411850950
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != (
                                                                                                            895028333
                                                                                                                ^ var130
                                                                                                        )
                                                                                                );

                                                                                                int var10000 = 2068979390
                                                                                                    ^ var130;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var130 = m2188(
                                                                                                var130, 620819493
                                                                                            );
                                                                                        }
                                                                                    } else {
                                                                                        var130 = m2188(
                                                                                            var130, 1653857267
                                                                                        );
                                                                                        var103 = null;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1094674193) {
                                                                                            break label850;
                                                                                        }

                                                                                        var130 ^= 1482425184;
                                                                                    }

                                                                                    NetworkPlayerInfo var5 = var103;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != -2082505709) {
                                                                                        break label851;
                                                                                    }

                                                                                    var130 ^= 248697154;
                                                                                    AntiBot var21 = var4;
                                                                                    BooleanSetting var22 = var21.f2154;
                                                                                    byte var23 = (byte)((var22.isEnabled()) ? 1 : 0);
                                                                                    if (var23 != (2125020864 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -179702269) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -179702269
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        1927818246
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var185 = 1400904247
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 ^= 1535448528;
                                                                                        NetworkPlayerInfo var24 = var5;
                                                                                        if (var24 == null) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == 694245505) {
                                                                                                var130 = 136218775
                                                                                                    ^ var130;
                                                                                                return (((byte)(
                                                                                                    758293382 ^ var130
                                                                                                )) != 0);


                                                                                            }

                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 694245505
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        23747008
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var184 = 89145292
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        label823:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 134592067:
                                                                                                    var130 ^= 1036553392;
                                                                                                case 880223108:
                                                                                                    break label823;
                                                                                                case 1244190858:
                                                                                                default:
                                                                                                    break label945;
                                                                                                case 2088880547:
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        label833:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 90675005:
                                                                                                    var130 ^= 1716361568;
                                                                                                    break label833;
                                                                                                case 425323380:
                                                                                                    break;
                                                                                                case 1114666578:
                                                                                                default:
                                                                                                    break label855;
                                                                                                case 2112235939:
                                                                                                    break label833;
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    AntiBot var25 = var4;
                                                                                    BooleanSetting var26 = var25.f2155;
                                                                                    byte var27 = (byte)((var26.isEnabled()) ? 1 : 0);
                                                                                    if (var27 != (417638304 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -953860864) {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -953860864
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == (
                                                                                                        2133253059
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    int var149 = 1395327156
                                                                                                        ^ var130;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == 1462661507
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == (
                                                                                                                1205976677
                                                                                                                    ^ var130
                                                                                                            )) {
                                                                                                        var149 = 361835741
                                                                                                            ^ var130;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var130 ^= 1004250973;
                                                                                        NetworkPlayerInfo var28 = var5;
                                                                                        if (var28 != null) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 435685353) {
                                                                                                break label859;
                                                                                            }

                                                                                            var130 ^= 1739951862;
                                                                                            NetworkPlayerInfo var29 = var5;
                                                                                            int var30 = var29.getResponseTime();
                                                                                            if (var30
                                                                                                == (1149931019 ^ var130)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == 609513562) {
                                                                                                    var130 = 1805885356
                                                                                                        ^ var130;
                                                                                                    return (((byte)(
                                                                                                        791220646
                                                                                                            ^ var130
                                                                                                    )) != 0);



                                                                                                }
                                                                                                break label838;
                                                                                            }

                                                                                            label804:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 80492479:
                                                                                                        var130 ^= 1420426871;
                                                                                                        break label804;
                                                                                                    case 1526817747:
                                                                                                        break;
                                                                                                    case 1669219596:
                                                                                                        break label804;
                                                                                                    case 1949063829:
                                                                                                    default:
                                                                                                        break label851;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            label811:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 60953730:
                                                                                                        break;
                                                                                                    case 71971541:
                                                                                                        var130 ^= 857501825;
                                                                                                    case 758094904:
                                                                                                        break label811;
                                                                                                    case 1383404007:
                                                                                                    default:
                                                                                                        break label871;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var130 = m2188(
                                                                                            var130, 147314652
                                                                                        );
                                                                                    }

                                                                                    AntiBot var32 = var4;
                                                                                    BooleanSetting var33 = var32.f2156;
                                                                                    byte var34 = (byte)((var33.isEnabled()) ? 1 : 0);
                                                                                    if (var34 != (270758012 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -2128903200) {
                                                                                            break label870;
                                                                                        }

                                                                                        var130 ^= 424834303;
                                                                                        EntityPlayer var35 = par0;
                                                                                        String var36 = var35.getName();
                                                                                        String var6 = var36;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1267213336) {
                                                                                            break label871;
                                                                                        }

                                                                                        var130 = 1336567780 ^ var130;
                                                                                        String var37 = var6;
                                                                                        if (var37 == null) {
                                                                                            var130 = m2188(
                                                                                                var130, 1052003869
                                                                                            );
                                                                                            return (((byte)(
                                                                                                2020552059 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 920329018) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 920329018
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        508843845
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var156 = 1519121595
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 1638841831 ^ var130;
                                                                                        String var38 = var6;
                                                                                        String var106 = swuncndvzm(
                                                                                            m2187(), m2181(), var130
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1001321473) {
                                                                                            break label870;
                                                                                        }

                                                                                        var130 = 1309506020 ^ var130;
                                                                                        byte var39 = (byte)((var38.contains(
                                                                                            var106
                                                                                        )) ? 1 : 0);


                                                                                        if (var39
                                                                                            != (1769514852 ^ var130)) {
                                                                                            var130 = m2188(
                                                                                                var130, 286755358
                                                                                            );
                                                                                            return (((byte)(
                                                                                                2020552059 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1271216931) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 1271216931
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        1539676348
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var155 = 1504565321
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 1975255121 ^ var130;
                                                                                        String var40 = var6;
                                                                                        String var107 = swuncndvzm(
                                                                                            m2182(), m2181(), var130
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -433768024) {
                                                                                            break label942;
                                                                                        }

                                                                                        var130 = 1911115504 ^ var130;
                                                                                        byte var41 = (byte)((var40.contains(
                                                                                            var107
                                                                                        )) ? 1 : 0);


                                                                                        if (var41
                                                                                            != (1831725509 ^ var130)) {
                                                                                            var130 ^= 356697279;
                                                                                            return (((byte)(
                                                                                                2020552059 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1768902187) {
                                                                                            break label838;
                                                                                        }

                                                                                        var130 ^= 462737023;
                                                                                        String var42 = var6;
                                                                                        String var108 = swuncndvzm(
                                                                                            m2183(), m2181(), var130
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1245102637) {
                                                                                            break label859;
                                                                                        }

                                                                                        var130 ^= 1618403571;
                                                                                        byte var43 = (byte)((var42.startsWith(
                                                                                            var108
                                                                                        )) ? 1 : 0);


                                                                                        if (var43
                                                                                            != (382715721 ^ var130)) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 204637394:
                                                                                                        var130 ^= 1856039475;
                                                                                                        return (((byte)(
                                                                                                            2020552059
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    case 311705443:
                                                                                                        return (((byte)(
                                                                                                            2020552059
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    case 1331413902:
                                                                                                    default:
                                                                                                        break label858;
                                                                                                    case 2060460775:
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1233241528) {
                                                                                            break label838;
                                                                                        }

                                                                                        var130 ^= 1926358934;
                                                                                        String var44 = var6;
                                                                                        String var109 = swuncndvzm(
                                                                                            m2186(), m2181(), var130
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 552666875) {
                                                                                            break label961;
                                                                                        }

                                                                                        var130 = 1022624672 ^ var130;
                                                                                        byte var45 = (byte)((var44.matches(
                                                                                            var109
                                                                                        )) ? 1 : 0);


                                                                                        if (var45
                                                                                            == (1491739519 ^ var130)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -950985734) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != -950985734
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != (
                                                                                                            964212624
                                                                                                                ^ var130
                                                                                                        )
                                                                                                );

                                                                                                int var151 = 779473688
                                                                                                    ^ var130;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var130 = 545590789 ^ var130;
                                                                                            return (((byte)(
                                                                                                2020552059 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        var130 = m2188(
                                                                                            var130, 1720755175
                                                                                        );
                                                                                    } else {
                                                                                        var130 ^= 777646308;
                                                                                    }

                                                                                    AntiBot var46 = var4;
                                                                                    BooleanSetting var47 = var46.f2157;
                                                                                    byte var48 = (byte)((var47.isEnabled()) ? 1 : 0);
                                                                                    if (var48 != (1048215704 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -204208959) {
                                                                                            break label960;
                                                                                        }

                                                                                        var130 = 1241879229 ^ var130;
                                                                                        NetworkPlayerInfo var49 = var5;
                                                                                        if (var49 != null) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -1543990997) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != -1543990997
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != (
                                                                                                            1388118408
                                                                                                                ^ var130
                                                                                                        )
                                                                                                );

                                                                                                int var161 = 1169566471
                                                                                                    ^ var130;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var130 = 305059988 ^ var130;
                                                                                            NetworkPlayerInfo var50 = var5;
                                                                                            IChatComponent var51 = var50.getDisplayName();
                                                                                            if (var51 != null) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 848188811) {
                                                                                                    break label960;
                                                                                                }

                                                                                                var130 ^= 57422796;
                                                                                                NetworkPlayerInfo var52 = var5;
                                                                                                IChatComponent var53 = var52.getDisplayName();
                                                                                                String var54 = var53.getFormattedText();
                                                                                                String var123 = var54;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 703581163) {
                                                                                                    break label944;
                                                                                                }

                                                                                                var130 ^= 626515285;
                                                                                                String var55 = var123;
                                                                                                if (var55 != null) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 55648578) {
                                                                                                        break label851;
                                                                                                    }

                                                                                                    var130 ^= 1809933851;
                                                                                                    String var56 = var123;
                                                                                                    String var110 = swuncndvzm(
                                                                                                        m2184(),
                                                                                                        m2181(),
                                                                                                        var130
                                                                                                    );
                                                                                                    byte var57 = (byte)((var56.startsWith(
                                                                                                        var110
                                                                                                    )) ? 1 : 0);


                                                                                                    if (var57
                                                                                                        != (
                                                                                                            730546739
                                                                                                                ^ var130
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == 1549406617
                                                                                                            )
                                                                                                         {
                                                                                                            var130 = 1373184877
                                                                                                                ^ var130;
                                                                                                            return (((byte)(
                                                                                                                2052219231
                                                                                                                    ^ var130
                                                                                                            )) != 0);



                                                                                                        }
                                                                                                        break label851;
                                                                                                    }

                                                                                                    var130 = 981585739
                                                                                                        ^ var130;
                                                                                                } else {
                                                                                                    var130 = m2188(
                                                                                                        var130,
                                                                                                        1365289296
                                                                                                    );
                                                                                                }
                                                                                            } else {
                                                                                                var130 = m2188(
                                                                                                    var130, 2002470857
                                                                                                );
                                                                                            }
                                                                                        } else {
                                                                                            var130 = 1702207325
                                                                                                ^ var130;
                                                                                        }
                                                                                    } else {
                                                                                        var130 = 795872736 ^ var130;
                                                                                    }

                                                                                    AntiBot var59 = var4;
                                                                                    BooleanSetting var60 = var59.f2158;
                                                                                    byte var61 = (byte)((var60.isEnabled()) ? 1 : 0);
                                                                                    if (var61 == (285904248 ^ var130)) {
                                                                                        var130 = 1761313972 ^ var130;
                                                                                    } else {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -2007733312) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -2007733312
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        693169428
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var167 = 1777042704
                                                                                                ^ var130;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 2026379640 ^ var130;
                                                                                        EntityPlayer var62 = par0;
                                                                                        double var63 = var62.posX;
                                                                                        EntityPlayer var3 = par0;
                                                                                        double var115 = var3.prevPosX;
                                                                                        double var208;
                                                                                        int var65 = (
                                                                                                    var208 = var63
                                                                                                        - var115
                                                                                                )
                                                                                                == 0.0
                                                                                            ? 0
                                                                                            : (var208 < 0.0 ? -1 : 1);
                                                                                        if (var65
                                                                                            != (1774359552 ^ var130)) {
                                                                                            label766:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 216569602:
                                                                                                        var130 ^= 271818188;
                                                                                                    case 662293929:
                                                                                                        break label766;
                                                                                                    case 1029110281:
                                                                                                        break;
                                                                                                    case 1144659863:
                                                                                                    default:
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var130
                                                                                                                    )
                                                                                                                    != 1854938600
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != (
                                                                                                                    1458604657
                                                                                                                        ^ var130
                                                                                                                )
                                                                                                        );

                                                                                                        int var166 = 1364435602
                                                                                                            ^ var130;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 1309974531) {
                                                                                                break label946;
                                                                                            }

                                                                                            var130 ^= 675955387;
                                                                                            EntityPlayer var66 = par0;
                                                                                            double var67 = var66.posY;
                                                                                            EntityPlayer var117 = par0;
                                                                                            double var118 = var117.prevPosY;
                                                                                            double var209;
                                                                                            int var69 = (
                                                                                                        var209 = var67
                                                                                                            - var118
                                                                                                    )
                                                                                                    == 0.0
                                                                                                ? 0
                                                                                                : (
                                                                                                    var209 < 0.0
                                                                                                        ? -1
                                                                                                        : 1
                                                                                                );
                                                                                            if (var69
                                                                                                != (1099486907 ^ var130)
                                                                                                )
                                                                                             {
                                                                                                var130 ^= 947511159;
                                                                                            } else {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 205960666) {
                                                                                                    break label852;
                                                                                                }

                                                                                                var130 ^= 1509337473;
                                                                                                EntityPlayer var70 = par0;
                                                                                                double var71 = var70.posZ;
                                                                                                EntityPlayer var120 = par0;
                                                                                                double var121 = var120.prevPosZ;
                                                                                                double var210;
                                                                                                int var73 = (
                                                                                                            var210 = var71
                                                                                                                - var121
                                                                                                        )
                                                                                                        == 0.0
                                                                                                    ? 0
                                                                                                    : (
                                                                                                        var210 < 0.0
                                                                                                            ? -1
                                                                                                            : 1
                                                                                                    );
                                                                                                if (var73
                                                                                                    == (
                                                                                                        410943290
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        == -1007420976) {
                                                                                                        var130 = 104592381
                                                                                                            ^ var130;
                                                                                                        return (((byte)(
                                                                                                            507874502
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    }
                                                                                                    break label850;
                                                                                                }

                                                                                                label782:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case 209964466:
                                                                                                            break label782;
                                                                                                        case 259329790:
                                                                                                            var130 ^= 1636792054;
                                                                                                            break label782;
                                                                                                        case 532792507:
                                                                                                        default:
                                                                                                            break label944;
                                                                                                        case 963446078:
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    AntiBot var75 = var4;
                                                                                    BooleanSetting var76 = var75.f2159;
                                                                                    byte var77 = (byte)((var76.isEnabled()) ? 1 : 0);
                                                                                    if (var77 != (2045839820 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -813150621) {
                                                                                            break label858;
                                                                                        }

                                                                                        var130 ^= 1766136867;
                                                                                        EntityPlayer var78 = par0;
                                                                                        int var79 = var78.ticksExisted;
                                                                                        byte var111 = (byte)(
                                                                                            280237563 ^ var130
                                                                                        );
                                                                                        if (var79 < var111) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == -2053066888) {
                                                                                                var130 = 1967381874
                                                                                                    ^ var130;
                                                                                                return (((byte)(
                                                                                                    1710737564 ^ var130
                                                                                                )) != 0);


                                                                                            }
                                                                                            break label945;
                                                                                        }

                                                                                        label710:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 6093515:
                                                                                                    var130 ^= 1933660266;
                                                                                                    break label710;
                                                                                                case 53021004:
                                                                                                    break;
                                                                                                case 1000838595:
                                                                                                default:
                                                                                                    break label961;
                                                                                                case 1328767835:
                                                                                                    break label710;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var130 ^= 436489289;
                                                                                    }

                                                                                    AntiBot var81 = var4;
                                                                                    BooleanSetting var82 = var81.f2160;
                                                                                    byte var83 = (byte)((var82.isEnabled()) ? 1 : 0);
                                                                                    if (var83 == (1677018501 ^ var130)) {
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 28005700:
                                                                                                    var130 ^= 152079285;
                                                                                                    return (((byte)(
                                                                                                        1793445424
                                                                                                            ^ var130
                                                                                                    )) != 0);



                                                                                                case 303077935:
                                                                                                    break;
                                                                                                case 947851293:
                                                                                                    return (((byte)(
                                                                                                        1793445424
                                                                                                            ^ var130
                                                                                                    )) != 0);



                                                                                                case 1308424258:
                                                                                                default:
                                                                                                    break label946;
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == 531246123) {
                                                                                        var130 ^= 372566166;
                                                                                        NetworkPlayerInfo var84 = var5;
                                                                                        if (var84 == null) {
                                                                                            var130 = m2188(
                                                                                                var130, 522478371
                                                                                            );
                                                                                            return (((byte)(
                                                                                                1793445424 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1374852965) {
                                                                                            break label945;
                                                                                        }

                                                                                        var130 = 572656670 ^ var130;
                                                                                        NetworkPlayerInfo var85 = var5;
                                                                                        ScorePlayerTeam var86 = var85.getPlayerTeam();
                                                                                        ScorePlayerTeam var124 = var86;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1088616342) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -1088616342
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        1125628323
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var180 = 1373217833
                                                                                                ^ var130;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 1023871856 ^ var130;
                                                                                        ScorePlayerTeam var87 = var124;
                                                                                        if (var87 == null) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 253452470:
                                                                                                        var130 ^= 91213;
                                                                                                        return (((byte)(
                                                                                                            1793445424
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    case 590819368:
                                                                                                    default:
                                                                                                        break label948;
                                                                                                    case 907182138:
                                                                                                        break;
                                                                                                    case 1475697011:
                                                                                                        return (((byte)(
                                                                                                            1793445424
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1462064107) {
                                                                                            break label858;
                                                                                        }

                                                                                        var130 ^= 1865922040;
                                                                                        ScorePlayerTeam var88 = var124;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 781777960) {
                                                                                            break label851;
                                                                                        }

                                                                                        var130 ^= 1216706550;
                                                                                        String var89 = var88.getTeamName();
                                                                                        byte var90 = (byte)((var89.isEmpty()) ? 1 : 0);
                                                                                        if (var90
                                                                                            == (1297508467 ^ var130)) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 97986312:
                                                                                                        var130 ^= 666084931;
                                                                                                        return (((byte)(
                                                                                                            1793445424
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    case 1089463255:
                                                                                                        return (((byte)(
                                                                                                            1793445424
                                                                                                                ^ var130
                                                                                                        )) != 0);



                                                                                                    case 1457749772:
                                                                                                        break;
                                                                                                    case 2123511515:
                                                                                                    default:
                                                                                                        break label859;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 1790133146) {
                                                                                            break label858;
                                                                                        }

                                                                                        var130 ^= 2081154211;
                                                                                        ScorePlayerTeam var91 = var124;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1964218751) {
                                                                                            break label855;
                                                                                        }

                                                                                        var130 ^= 1704578420;
                                                                                        String var92 = var91.getColorPrefix();
                                                                                        String var112 = swuncndvzm(
                                                                                            m2185(), m2181(), var130
                                                                                        );
                                                                                        byte var93 = (byte)((var92.equals(
                                                                                            var112
                                                                                        )) ? 1 : 0);


                                                                                        if (var93
                                                                                            == (1422148004 ^ var130)) {
                                                                                            var130 ^= 1042386836;
                                                                                            return (((byte)(
                                                                                                1793445424 ^ var130
                                                                                            )) != 0);


                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == -1507717854) {
                                                                                            var130 = 1939010603
                                                                                                ^ var130;
                                                                                            return (((byte)(
                                                                                                659993998 ^ var130
                                                                                            )) != 0);


                                                                                        }
                                                                                        break label850;
                                                                                    }
                                                                                } else {
                                                                                    label695:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var130
                                                                                        )) {
                                                                                            case 93332510:
                                                                                                var130 ^= 138219673;
                                                                                                return (((byte)(
                                                                                                    231867325 ^ var130
                                                                                                )) != 0);


                                                                                            case 644742601:
                                                                                                return (((byte)(
                                                                                                    231867325 ^ var130
                                                                                                )) != 0);


                                                                                            case 821601944:
                                                                                                break;
                                                                                            case 1726534971:
                                                                                            default:
                                                                                                break label695;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    != 774804809
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var130
                                                                                )
                                                                                == (189713826 ^ var130)) {
                                                                                int var188 = 302451664 ^ var130;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == 531246123
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == (1446785106 ^ var130)) {
                                                                                    var188 = 1449931602 ^ var130;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == 609513562
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == (523448790 ^ var130)) {
                                                                                        var188 = 1127732052 ^ var130;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == -1233241528
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == (178076828 ^ var130)
                                                                                            )
                                                                                         {
                                                                                            var188 = 458245511 ^ var130;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == 1124929394
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == (
                                                                                                        557640551
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                var188 = 2043512714
                                                                                                    ^ var130;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        == 1768902187
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        == (
                                                                                                            2122466311
                                                                                                                ^ var130
                                                                                                        )) {
                                                                                                    var188 = 210747999
                                                                                                        ^ var130;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == 1414561009
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == (
                                                                                                                317196729
                                                                                                                    ^ var130
                                                                                                            )) {
                                                                                                        var188 = 402874573
                                                                                                            ^ var130;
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

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                != -699196133
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == (989049150 ^ var130)) {
                                                                            int var204 = 1045663808 ^ var130;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == -1507717854
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == (498507413 ^ var130)) {
                                                                                var204 = 989456253 ^ var130;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == -1007420976
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == (424539666 ^ var130)) {
                                                                                    var204 = 952643176 ^ var130;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == 1094674193
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == (71915990 ^ var130)) {
                                                                                        var204 = 1009672901 ^ var130;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            != -1494333832
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == (1858494708 ^ var130)) {
                                                                        int var199 = 21399848 ^ var130;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == 55648578
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == (1452224825 ^ var130)) {
                                                                            var199 = 1022320959 ^ var130;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == 781777960
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == (860525468 ^ var130)) {
                                                                                var199 = 1109887763 ^ var130;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == 1549406617
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == (1955381175 ^ var130)) {
                                                                                    var199 = 1439414879 ^ var130;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == -2082505709
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == (775825147 ^ var130)) {
                                                                                        var199 = 1800731413 ^ var130;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        != 205960666
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    != (1192769880 ^ var130)
                                                            );

                                                            int var165 = 629671143 ^ var130;
                                                            throw new RuntimeException("double");
                                                        }

                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1601542251
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                != (498480205 ^ var130)
                                                        );

                                                        int var195 = 278663232 ^ var130;
                                                        throw new IOException("double");
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 796432672) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (129850867 ^ var130)) {
                                                            int var186 = 2107310601 ^ var130;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1897924867
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (484245416 ^ var130)) {
                                                                var186 = 344085432 ^ var130;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1964218751) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (467143564 ^ var130)
                                                );

                                                int var169 = 379842736 ^ var130;
                                                throw new IllegalAccessException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1309974531) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (439512069 ^ var130));

                                            int var183 = 1832980826 ^ var130;
                                            throw new IOException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1374852965) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (973569454 ^ var130)) {
                                                int var181 = 1369744446 ^ var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -2053066888
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (1084907470 ^ var130)) {
                                                    var181 = 712858933 ^ var130;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -813150621) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (595843056 ^ var130)) {
                                            int var175 = 1923243500 ^ var130;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1462064107
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (984427009 ^ var130)) {
                                                var175 = 2021859968 ^ var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 2034797881
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (991188002 ^ var130)) {
                                                    var175 = 1114523164 ^ var130;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1790133146
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (1242185715 ^ var130)) {
                                                        var175 = 1955653944 ^ var130;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1015452717
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                == (607625768 ^ var130)) {
                                                            var175 = 1840537075 ^ var130;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 435685353) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1596923699 ^ var130)) {
                                        int var170 = 915401691 ^ var130;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1799608871
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1713020736 ^ var130)) {
                                            var170 = 520197266 ^ var130;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 141491793
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1655476941 ^ var130)) {
                                                var170 = 1528223532 ^ var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -762115341
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (469482495 ^ var130)) {
                                                    var170 = 1281026370 ^ var130;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1245102637
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (1820996609 ^ var130)) {
                                                        var170 = 1135362618 ^ var130;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 552666875) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (386893160 ^ var130));

                            int var168 = 1541853065 ^ var130;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 703581163) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (541419573 ^ var130)) {
                                int var162 = 1085581300 ^ var130;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1523030514
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (612880176 ^ var130)) {
                                    var162 = 142693913 ^ var130;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -231971272
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (100976266 ^ var130)) {
                                        var162 = 1799499703 ^ var130;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 848188811) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (463471214 ^ var130)) {
                            int var196 = 313698068 ^ var130;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -204208959
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (387013233 ^ var130)) {
                                var196 = 357896711 ^ var130;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -409317680
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (544162690 ^ var130)) {
                                    var196 = 44791875 ^ var130;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1001321473) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (985024242 ^ var130)) {
                        int var158 = 2011941587 ^ var130;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 800998635
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1562497539 ^ var130)) {
                            var158 = 1644147332 ^ var130;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -2128903200
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (2047427119 ^ var130)) {
                                var158 = 1721958616 ^ var130;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1267213336) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (1220080573 ^ var130));

            int var157 = 773516577 ^ var130;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 984984697) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1515867032 ^ var130)) {
                int var152 = 1096626676 ^ var130;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1436661898
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (132022563 ^ var130)) {
                    var152 = 1434200220 ^ var130;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -433768024
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1195092515 ^ var130)) {
                        var152 = 1099362943 ^ var130;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static {
        f2163[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2163[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2163[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2163[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2163[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2163[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2163[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2163[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2163[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2163[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2163[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2163[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2163[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2163[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2163[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2163[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2163[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2163[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2163[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 1743379958 ^ 888912635 ^ Integer.parseInt("1083736");
        int var3 = new Random(6053786667134385059L).nextInt();
        f2161 = -2064884433 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1743293782) {
            var6 = 119876037 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2152 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1589756798) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2122875985 ^ var6)) {
                    int var10000 = 1946785288 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1743293782
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1890404457 ^ var6)) {
                        var10000 = 31937173 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String swuncndvzm(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2181() {
        return new byte[]{
            5,
            14,
            112,
            73,
            100,
            39,
            35,
            1,
            5,
            58,
            41,
            48,
            79,
            4,
            127,
            110,
            3,
            39,
            102,
            42,
            11,
            1,
            40,
            8,
            61,
            33,
            79,
            102,
            123,
            29,
            57,
            55,
            96,
            29,
            48,
            120,
            22,
            54,
            98,
            73,
            127,
            87,
            52,
            110,
            3,
            33,
            114,
            83,
            11,
            51,
            11,
            118,
            104,
            54,
            33,
            16,
            18,
            121,
            36,
            55,
            26,
            116,
            66,
            24,
            42,
            70,
            106,
            94,
            109,
            122,
            40,
            10,
            126,
            84,
            6,
            58,
            82,
            126,
            26,
            41,
            90,
            71,
            25,
            89,
            120,
            69,
            12,
            122,
            8,
            13,
            45,
            121,
            13,
            110,
            69,
            112,
            96,
            86,
            62,
            120,
            46,
            7,
            4,
            59,
            43,
            116,
            9,
            112,
            2,
            31,
            42,
            107,
            43,
            40,
            51,
            109,
            88
        };
    }

    private static byte[] m2182() {
        return new byte[]{-49, -55, 66, 49, 80, 78, 26, 114};
    }

    private static byte[] m2183() {
        return new byte[]{-54, -56, 73, -33};
    }

    private static byte[] m2184() {
        return new byte[]{-52, -62, 64, 39, 80, 95, 20, 98, 60, 78, 26, 93};
    }

    private static byte[] m2185() {
        return new byte[]{-54, -59, 66, -36, 85, 112};
    }

    private static byte[] m2186() {
        return new byte[]{
            -54,
            -57,
            71,
            46,
            82,
            69,
            21,
            80,
            60,
            34,
            24,
            124,
            120,
            124,
            73,
            122,
            53,
            77,
            95,
            47,
            58,
            26,
            31,
            8,
            11,
            71,
            121,
            11,
            66,
            83,
            8,
            48,
            87,
            8,
            6,
            112,
            32,
            48,
            91,
            1,
            78,
            69
        };
    }

    private static byte[] m2187() {
        return new byte[]{-51, -57, 66, 89};
    }

    private static int m2188(int par0, int par1) {
        return par1 ^ par0;
    }
}
