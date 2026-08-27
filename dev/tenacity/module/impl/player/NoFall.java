package dev.tenacity.module.impl.player;


import dev.tenacity.utils.player.PlayerUtils;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.utils.client.addons.mobends.client.renderer.SwordTrail;
import dev.tenacity.utils.client.addons.vector.Vec3;
import dev.tenacity.module.Category;
import dev.tenacity.event.impl.player.BoundingBoxEvent;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class NoFall extends Module {
    private ModeSetting f2640;
    private double f2641;
    private boolean f2642;
    private double f2643;
    private boolean f2644;
    private boolean f2645;
    private TimerUtil f2646;
    private static int f2647;
    private transient int f2648;
    private static byte[] f2649 = m2723();
    private static String[] f2650 = new String[15];

    public NoFall() {
        super("NoFall", Category.PLAYER, "prevents fall damage");
        int var31 = 1787856045 ^ 1073060604;
        
        String var2 = "NoFall";
        Category var3 = Category.PLAYER;
        String var4 = "prevents fall damage";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                case 91471833:
                    var31 = 1271113428 ^ var31;
                case 2011414903:
                    var31 = 1712272825 ^ 40994928 ^ Integer.parseInt("2060977484");
                    this.f2648 = 354777926 ^ f2647;
                    var31 = m2730(var31, 1596510225);
                    var31 = 456552080 ^ var31;
                    NoFall var9 = this;
                    String var18 = "Mode";
                    String var5 = "Vanilla";
                    byte var6 = 4;
                    String[] var22 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Vanilla";
                    var22[var7] = var8;
                    byte var23 = 1;
                    String var26 = "Packet";
                    var22[var23] = var26;
                    byte var24 = 2;
                    String var27 = "Hypixel";
                    var22[var24] = var27;
                    byte var25 = 3;
                    String var28 = "Spoof";
                    var22[var25] = var28;
                    ModeSetting var13 = new ModeSetting(var18, var5, var22);
                    var9.f2640 = var13;
                    var31 = 1074103300 ^ var31;
                    NoFall var10 = this;
                    boolean var14 = false;
                    var10.f2645 = var14;
                    var31 = 1708333088 ^ var31;
                    NoFall var11 = this;
                    TimerUtil var15 = new TimerUtil();
                    var11.f2646 = var15;
                    var31 = 2057842713 ^ var31;
                    NoFall var12 = this;
                    byte var16 = 1;
                    Setting[] var17 = new Setting[var16];
                    byte var19 = 0;
                    NoFall var20 = this;
                    ModeSetting var21 = var20.f2640;
                    var17[var19] = var21;
                    var12.addSettings(var17);
                    var31 = 1729770406 ^ var31;
                    return;
                case 657707162:
                    break;
                case 1195861596:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onGroundEvent(Vec3 par0) {
        int var99 = 1179423682 ^ 1581147579 ^ 2140615167;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1059994675) {
            var99 = 2096963490 ^ var99;
            Vec3 var2 = par0;
            byte var13 = var2.isPre();
            if (var13 != (454613028 ^ var99)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -658063072) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 419289185) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1946884142 ^ var99)) {
                            int var177 = 407807729 ^ var99;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1886234591
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1756889054 ^ var99)) {
                                var177 = 1050742809 ^ var99;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -658063072
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (931427613 ^ var99)) {
                                    var177 = 637875601 ^ var99;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                } else {
                    label870: {
                        label793: {
                            label862: {
                                label791: {
                                    label790: {
                                        label863: {
                                            label788: {
                                                label787: {
                                                    label786: {
                                                        label871: {
                                                            label783: {
                                                                label782: {
                                                                    label865: {
                                                                        var99 = 152993067 ^ var99;
                                                                        NoFall var14 = this;
                                                                        NoFall var3 = this;
                                                                        ModeSetting var75 = var3.f2640;
                                                                        String var76 = var75.getMode();
                                                                        var14.setSuffix(var76);
                                                                        label683:
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == -1875564424) {
                                                                            var99 = 432503380 ^ var99;
                                                                            Minecraft var15 = mc;
                                                                            EntityPlayerSP var16 = var15.thePlayer;
                                                                            float var17 = var16.fallDistance;
                                                                            double var18 = var17;
                                                                            double var4 = 3.0;
                                                                            double var180;
                                                                            int var20 = (var180 = var18 - var4) == 0.0
                                                                                ? 0
                                                                                : (var180 < 0.0 ? -1 : 1);
                                                                            if (var20 <= (197255003 ^ var99)) {
                                                                                var99 = m2730(var99, 980892134);
                                                                                return;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != 1578040024) {
                                                                                break label865;
                                                                            }

                                                                            var99 = 681592932 ^ var99;
                                                                            NoFall var21 = this;
                                                                            byte var22 = (byte)((var21.m2722()) ? 1 : 0);
                                                                            if (var22 == (593598271 ^ var99)) {
                                                                                var99 = 316109186 ^ var99;
                                                                                return;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != 453818873) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 453818873
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != (1640210888 ^ var99)
                                                                                );

                                                                                int var172 = 1929989021 ^ var99;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            byte var11;
                                                                            var99 = 1479622421 ^ var99;
                                                                            NoFall var23 = this;
                                                                            ModeSetting var24 = var23.f2640;
                                                                            String var25 = var24.getMode();
                                                                            String var10 = var25;
                                                                            byte var26 = (byte)(-2068883499 ^ var99);
                                                                            var11 = var26;
                                                                            String var27 = var10;
                                                                            int var28 = var27.hashCode();
                                                                            int var101 = var28 ^ var99;
                                                                            label778:
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var101
                                                                            )) {
                                                                                case 10503814:
                                                                                    var99 = m2730(var99, 825187806);
                                                                                    String var66 = var10;
                                                                                    String var89 = deqzugwyqs(
                                                                                        m2727(), var99
                                                                                    );
                                                                                    byte var67 = (byte)((var66.equals(var89)) ? 1 : 0);
                                                                                    if (var67 != (1249900020 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1409265570) {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != 1409265570
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    == (
                                                                                                        1787466904
                                                                                                            ^ var99
                                                                                                    )) {
                                                                                                    int var129 = 1968921496
                                                                                                        ^ var99;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            == 1897992665
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            == (
                                                                                                                2113821419
                                                                                                                    ^ var99
                                                                                                            )) {
                                                                                                        var129 = 1760199653
                                                                                                            ^ var99;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                == 877280490
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                == (
                                                                                                                    2081706686
                                                                                                                        ^ var99
                                                                                                                )) {
                                                                                                            var129 = 1483213918
                                                                                                                ^ var99;
                                                                                                            throw new IllegalAccessException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var99 ^= 437851740;
                                                                                        byte var68 = (byte)(
                                                                                            1348920233 ^ var99
                                                                                        );
                                                                                        var11 = var68;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -2093540030) {
                                                                                            break label790;
                                                                                        }

                                                                                        var99 = m2730(var99, 446203959);

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )
                                                                                                != 21805690) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IOException();
                                                                                        } catch (IOException var108) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var99
                                                                                            )) {
                                                                                                case -2143723480:
                                                                                                    var99 = 1169851425
                                                                                                        ^ var99;
                                                                                                    break;
                                                                                                case 1475566842:
                                                                                                    var99 = 524534715
                                                                                                        ^ var99;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1376960222) {
                                                                                            break label871;
                                                                                        }

                                                                                        var99 ^= 1773739303;
                                                                                        break;
                                                                                    } else {
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )) {
                                                                                                case 5744375:
                                                                                                    var99 ^= 1987789047;
                                                                                                    break label778;
                                                                                                case 21776281:
                                                                                                    break;
                                                                                                case 471214336:
                                                                                                default:
                                                                                                    break label793;
                                                                                                case 1376280323:
                                                                                                    break label778;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                case 12053796:
                                                                                    label763:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 250363521:
                                                                                                var99 ^= 875978776;
                                                                                                break label763;
                                                                                            case 1061229521:
                                                                                                break;
                                                                                            case 1852632165:
                                                                                            default:
                                                                                                break label870;
                                                                                            case 2035157183:
                                                                                                break label763;
                                                                                        }
                                                                                    }

                                                                                    String var72 = var10;
                                                                                    String var91 = deqzugwyqs(
                                                                                        m2725(), var99
                                                                                    );
                                                                                    byte var73 = (byte)((var72.equals(var91)) ? 1 : 0);
                                                                                    if (var73 != (1332135986 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 2067153298) {
                                                                                            break label871;
                                                                                        }

                                                                                        var99 ^= 464909320;
                                                                                        byte var74 = (byte)(
                                                                                            1423129656 ^ var99
                                                                                        );
                                                                                        var11 = var74;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1499864622) {
                                                                                            break label865;
                                                                                        }

                                                                                        var99 = m2730(var99, 810817504);

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )
                                                                                                != 46497905) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var107) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var99
                                                                                            )) {
                                                                                                case 607739603:
                                                                                                    var99 = m2730(
                                                                                                        var99,
                                                                                                        1322003356
                                                                                                    );
                                                                                                    break;
                                                                                                case 877280490:
                                                                                                    var99 = 1824671707
                                                                                                        ^ var99;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1381499441) {
                                                                                            break label862;
                                                                                        }

                                                                                        var99 ^= 374322501;
                                                                                        break;
                                                                                    } else {
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )) {
                                                                                                case 165112966:
                                                                                                    var99 ^= 1935834417;
                                                                                                case 1493079829:
                                                                                                    break label778;
                                                                                                case 1859719845:
                                                                                                    break;
                                                                                                case 1996911840:
                                                                                                default:
                                                                                                    break label783;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                case 66507623:
                                                                                    label742:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 250363521:
                                                                                                var99 ^= 1247755689;
                                                                                                break label742;
                                                                                            case 308174843:
                                                                                                break;
                                                                                            case 1436910004:
                                                                                            default:
                                                                                                break label871;
                                                                                            case 1614744529:
                                                                                                break label742;
                                                                                        }
                                                                                    }

                                                                                    String var69 = var10;
                                                                                    String var90 = deqzugwyqs(
                                                                                        m2726(), var99
                                                                                    );
                                                                                    byte var70 = (byte)((var69.equals(var90)) ? 1 : 0);
                                                                                    if (var70 != (823104899 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -2005095399) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != -2005095399
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        1454456643
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var126 = 1520067177
                                                                                                ^ var99;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 ^= 1263420375;
                                                                                        byte var71 = (byte)(
                                                                                            2051135060 ^ var99
                                                                                        );
                                                                                        var11 = var71;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -770788701) {
                                                                                            break label783;
                                                                                        }

                                                                                        var99 = m2730(var99, 724459150);

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )
                                                                                                != 231229513) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IOException();
                                                                                        } catch (IOException var106) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var99
                                                                                            )) {
                                                                                                case -1954789678:
                                                                                                    var99 = 1320031119
                                                                                                        ^ var99;
                                                                                                    break;
                                                                                                case 879492354:
                                                                                                    var99 = m2730(
                                                                                                        var99,
                                                                                                        1498211573
                                                                                                    );
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new RuntimeException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -32712024) {
                                                                                            break label870;
                                                                                        }

                                                                                        var99 ^= 600125014;
                                                                                    } else {
                                                                                        var99 = m2730(var99, 218833024);
                                                                                    }
                                                                                    break;
                                                                                case 120826895:
                                                                                    var99 = m2730(var99, 875651862);
                                                                                    String var29 = var10;
                                                                                    String var77 = deqzugwyqs(
                                                                                        m2724(), var99
                                                                                    );
                                                                                    byte var30 = (byte)((var29.equals(var77)) ? 1 : 0);
                                                                                    if (var30 != (1331809084 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 2064538082) {
                                                                                            break label790;
                                                                                        }

                                                                                        var99 ^= 611128277;
                                                                                        byte var31 = (byte)(
                                                                                            1796004074 ^ var99
                                                                                        );
                                                                                        var11 = var31;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1483130699) {
                                                                                            break label791;
                                                                                        }

                                                                                        var99 ^= 1460170218;
                                                                                        break;
                                                                                    } else {
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )) {
                                                                                                case 164443813:
                                                                                                    var99 ^= 1936031295;
                                                                                                    break label778;
                                                                                                case 211251618:
                                                                                                default:
                                                                                                    break label788;
                                                                                                case 244376321:
                                                                                                    break label778;
                                                                                                case 1041187230:
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                default:
                                                                                    label777:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 250363521:
                                                                                                var99 ^= 1196694825;
                                                                                                break label777;
                                                                                            case 1629625613:
                                                                                            default:
                                                                                                break label782;
                                                                                            case 1714955267:
                                                                                                break;
                                                                                            case 1975679519:
                                                                                                break label777;
                                                                                        }
                                                                                    }
                                                                            }

                                                                            byte var32 = var11;
                                                                            var101 = var32 ^ var99;
                                                                            label735:
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var101
                                                                            )) {
                                                                                case 71901873:
                                                                                    var99 ^= 1134526277;
                                                                                    Vec3 var64 = par0;
                                                                                    byte var88 = (byte)(
                                                                                        2140916295 ^ var99
                                                                                    );
                                                                                    var64.setOnGround((var88 != 0));
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -52538829) {
                                                                                        break label871;
                                                                                    }

                                                                                    var99 = 628747297 ^ var99;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -686738630) {
                                                                                        break label786;
                                                                                    }

                                                                                    var99 = 1959134300 ^ var99;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )
                                                                                            != 157690998) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IOException();
                                                                                    } catch (IOException var102) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var99
                                                                                        )) {
                                                                                            case -1886234591:
                                                                                                var99 = 88866886
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            case 1897992665:
                                                                                                var99 = 446327161
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -1510843887) {
                                                                                        break label793;
                                                                                    }

                                                                                    var99 ^= 445502718;
                                                                                    break;
                                                                                case 71901876:
                                                                                    var99 = 2101685793 ^ var99;
                                                                                    Minecraft var57 = mc;
                                                                                    EntityPlayerSP var58 = var57.thePlayer;
                                                                                    float var59 = var58.fallDistance;
                                                                                    float var85 = 2.0F;
                                                                                    float var181;
                                                                                    int var60 = (var181 = var59 - var85)
                                                                                            == 0.0F
                                                                                        ? 0
                                                                                        : (var181 < 0.0F ? -1 : 1);
                                                                                    if (var60 > (1094818594 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 168614162) {
                                                                                            break label787;
                                                                                        }

                                                                                        var99 = 1365217533 ^ var99;
                                                                                        Vec3 var61 = par0;
                                                                                        byte var86 = (byte)(
                                                                                            270404574 ^ var99
                                                                                        );
                                                                                        var61.setOnGround(
                                                                                            (var86 != 0)
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -2131730696) {
                                                                                            break label788;
                                                                                        }

                                                                                        var99 ^= 1406911681;
                                                                                        Minecraft var62 = mc;
                                                                                        EntityPlayerSP var63 = var62.thePlayer;
                                                                                        float var87 = 0.0F;
                                                                                        var63.fallDistance = var87;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 506362098) {
                                                                                            break label783;
                                                                                        }

                                                                                        var99 ^= 1844859042;
                                                                                    } else {
                                                                                        var99 = m2730(var99, 1869743262);
                                                                                    }
                                                                                    break;
                                                                                case 71901877:
                                                                                    label727:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 56172994:
                                                                                            default:
                                                                                                break label863;
                                                                                            case 71901873:
                                                                                                var99 ^= 1366745206;
                                                                                                break label727;
                                                                                            case 885768354:
                                                                                                break;
                                                                                            case 1891034257:
                                                                                                break label727;
                                                                                        }
                                                                                    }

                                                                                    byte var96 = (byte)(
                                                                                        1836209524 ^ var99
                                                                                    );
                                                                                    C03PacketPlayer var65 = new C03PacketPlayer(
                                                                                        (var96 != 0)
                                                                                    );
                                                                                    PacketUtils.sendPacket(var65);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 1804774315) {
                                                                                        break label790;
                                                                                    }

                                                                                    var99 = 154323555 ^ var99;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 570751155) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != 570751155
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != (1887022301 ^ var99)
                                                                                        );

                                                                                        int var146 = 63962894 ^ var99;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    label719:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 37572730:
                                                                                                var99 ^= 1583813341;
                                                                                                break label719;
                                                                                            case 569317196:
                                                                                                break;
                                                                                            case 1511015793:
                                                                                            default:
                                                                                                break label683;
                                                                                            case 2140253965:
                                                                                                break label719;
                                                                                        }
                                                                                    }

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )
                                                                                            != 11311262) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new RuntimeException();
                                                                                    } catch (RuntimeException var103) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var99
                                                                                        )) {
                                                                                            case -784568743:
                                                                                                var99 = 315190223
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            case 37615355:
                                                                                                var99 = 1219057883
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 1198993441) {
                                                                                        break label865;
                                                                                    }

                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 256296321:
                                                                                            default:
                                                                                                break label862;
                                                                                            case 256832841:
                                                                                                var99 ^= 115177912;
                                                                                                break label735;
                                                                                            case 260642422:
                                                                                                break;
                                                                                            case 961548111:
                                                                                                break label735;
                                                                                        }
                                                                                    }
                                                                                case 71901879:
                                                                                    label705:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 71901873:
                                                                                                var99 ^= 1057676976;
                                                                                            case 514137307:
                                                                                                break label705;
                                                                                            case 954517154:
                                                                                            default:
                                                                                                break label791;
                                                                                            case 1837902177:
                                                                                        }
                                                                                    }

                                                                                    NoFall var33 = this;
                                                                                    byte var34 = (byte)((var33.f2645) ? 1 : 0);
                                                                                    if (var34 != (51276723 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 410213784) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != 410213784
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        82925816
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var138 = 536005254
                                                                                                ^ var99;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = 2061156104 ^ var99;
                                                                                        Minecraft var35 = mc;
                                                                                        EntityPlayerSP var36 = var35.thePlayer;
                                                                                        float var37 = var36.fallDistance;
                                                                                        double var38 = var37;
                                                                                        double var92 = 3.5;
                                                                                        double var182;
                                                                                        int var40 = (
                                                                                                    var182 = var38
                                                                                                        - var92
                                                                                                )
                                                                                                == 0.0
                                                                                            ? 0
                                                                                            : (var182 < 0.0 ? -1 : 1);
                                                                                        if (var40
                                                                                            > (2043991227 ^ var99)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != -827939365) {
                                                                                                break label787;
                                                                                            }

                                                                                            var99 = 870593434 ^ var99;
                                                                                            NoFall var55 = this;
                                                                                            byte var83 = (byte)(
                                                                                                1244718881 ^ var99
                                                                                            );
                                                                                            var55.f2645 = (var83 != 0);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != 1367816458) {
                                                                                                break label782;
                                                                                            }

                                                                                            var99 ^= 110157430;
                                                                                            NoFall var56 = this;
                                                                                            float var84 = 0.5F;
                                                                                            byte var95 = (byte)(
                                                                                                1285568819 ^ var99
                                                                                            );
                                                                                            SwordTrail.request(
                                                                                                var56, var84, var95
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != 1694616250) {
                                                                                                break label871;
                                                                                            }

                                                                                            label691:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )) {
                                                                                                    case 20604930:
                                                                                                    default:
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var99
                                                                                                                    )
                                                                                                                    != -2143723480
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                != (
                                                                                                                    2071625190
                                                                                                                        ^ var99
                                                                                                                )
                                                                                                        );

                                                                                                        int var134 = 78270075
                                                                                                            ^ var99;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    case 74851256:
                                                                                                        var99 ^= 1874821723;
                                                                                                    case 1076530765:
                                                                                                        break label691;
                                                                                                    case 1485313787:
                                                                                                }
                                                                                            }

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var99
                                                                                                    )
                                                                                                    != 67983736) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                            } catch (IllegalAccessException var105) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var99
                                                                                                )) {
                                                                                                    case 419289185:
                                                                                                        var99 ^= 1416855183;
                                                                                                        break;
                                                                                                    case 2092049032:
                                                                                                        var99 ^= 2029683154;
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new IOException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != -1150931941) {
                                                                                                break label865;
                                                                                            }

                                                                                            var99 = m2730(
                                                                                                var99, 1499421247
                                                                                            );
                                                                                            break;
                                                                                        }

                                                                                        var99 = 1138012436 ^ var99;
                                                                                    } else {
                                                                                        var99 = m2730(var99, 957222428);
                                                                                    }

                                                                                    Vec3 var41 = par0;
                                                                                    byte var42 = var41.isOnGround();
                                                                                    if (var42 == (973104559 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -805098119) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != -805098119
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        590792596
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var139 = 478847848
                                                                                                ^ var99;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = 285543115 ^ var99;
                                                                                        Minecraft var43 = mc;
                                                                                        EntityPlayerSP var44 = var43.thePlayer;
                                                                                        AxisAlignedBB var45 = var44.getEntityBoundingBox();
                                                                                        double var78 = 2.0;
                                                                                        double var6 = 0.0;
                                                                                        double var8 = 2.0;
                                                                                        AxisAlignedBB var46 = var45.expand(
                                                                                            var78, var6, var8
                                                                                        );
                                                                                        AxisAlignedBB var12 = var46;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1479244577) {
                                                                                            break label786;
                                                                                        }

                                                                                        var99 = 2121630902 ^ var99;
                                                                                        AxisAlignedBB var47 = var12;
                                                                                        byte var48 = (byte)((PlayerUtils.checkInWater(
                                                                                            var47
                                                                                        )) ? 1 : 0);


                                                                                        if (var48
                                                                                            == (1433463762 ^ var99)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != -1417191790) {
                                                                                                break label790;
                                                                                            }

                                                                                            var99 ^= 2060813426;
                                                                                            NoFall var49 = this;
                                                                                            TimerUtil var50 = var49.f2646;
                                                                                            var50.reset();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != 2100002049) {
                                                                                                break label790;
                                                                                            }

                                                                                            var99 ^= 1681176920;
                                                                                            NoFall var51 = this;
                                                                                            byte var80 = (byte)(
                                                                                                1267848953 ^ var99
                                                                                            );
                                                                                            var51.f2645 = (var80 != 0);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != 1552857026) {
                                                                                                break label790;
                                                                                            }

                                                                                            var99 ^= 2096950928;
                                                                                            NoFall var52 = this;
                                                                                            float var81 = 0.5F;
                                                                                            byte var94 = (byte)(
                                                                                                929904652 ^ var99
                                                                                            );
                                                                                            SwordTrail.request(
                                                                                                var52, var81, var94
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != -1150696639) {
                                                                                                break label863;
                                                                                            }

                                                                                            var99 ^= 1126409165;
                                                                                        } else {
                                                                                            var99 ^= 557740151;
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1569399509) {
                                                                                            break label862;
                                                                                        }

                                                                                        var99 = 1321637524 ^ var99;

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )
                                                                                                != 23569158) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new RuntimeException();
                                                                                        } catch (RuntimeException var104) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var99
                                                                                            )) {
                                                                                                case -733976183:
                                                                                                    var99 = 1822827845
                                                                                                        ^ var99;
                                                                                                    break;
                                                                                                case 1042788979:
                                                                                                    var99 = m2730(
                                                                                                        var99,
                                                                                                        837475898
                                                                                                    );
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new RuntimeException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1317977182) {
                                                                                            break label793;
                                                                                        }

                                                                                        var99 = m2730(var99, 2015213512);
                                                                                    } else {
                                                                                        var99 = m2730(var99, 338950675);
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    label734:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )) {
                                                                                            case 71901873:
                                                                                                var99 ^= 305605311;
                                                                                                break label734;
                                                                                            case 934076438:
                                                                                                break;
                                                                                            case 1183694704:
                                                                                                break label734;
                                                                                            case 1613782728:
                                                                                            default:
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            != 1475566842
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != (
                                                                                                            844033545
                                                                                                                ^ var99
                                                                                                        )
                                                                                                );

                                                                                                int var132 = 580796696
                                                                                                    ^ var99;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                        }
                                                                                    }
                                                                            }

                                                                            Minecraft var53 = mc;
                                                                            EntityPlayerSP var54 = var53.thePlayer;
                                                                            float var82 = 0.0F;
                                                                            var54.fallDistance = var82;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == 1906114017) {
                                                                                var99 = 528840961 ^ var99;
                                                                                return;
                                                                            }
                                                                            break label783;
                                                                        }

                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    != -1875564424
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != (1128267422 ^ var99)
                                                                        );

                                                                        int var140 = 1539317753 ^ var99;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != -1150931941
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (653929222 ^ var99)) {
                                                                            int var173 = 1705087010 ^ var99;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    == -1499864622
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == (1678089562 ^ var99)) {
                                                                                var173 = 1873497843 ^ var99;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == 1578040024
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == (1957087449 ^ var99)) {
                                                                                    var173 = 1325559568 ^ var99;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == 1198993441
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == (543233552 ^ var99)) {
                                                                                        var173 = 732511806 ^ var99;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            != 2092049032
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == (85649449 ^ var99)) {
                                                                        int var135 = 1532480760 ^ var99;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == 1367816458
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == (257309827 ^ var99)) {
                                                                            var135 = 1763194863 ^ var99;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    == 1042788979
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == (1250360802 ^ var99)) {
                                                                                var135 = 1096409465 ^ var99;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        != -770788701
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                    == (1989085593 ^ var99)) {
                                                                    int var158 = 1289922615 ^ var99;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == 1906114017
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (48934138 ^ var99)) {
                                                                        var158 = 660026576 ^ var99;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == 506362098
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == (1852168492 ^ var99)) {
                                                                            var158 = 1445623627 ^ var99;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -52538829
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (537076942 ^ var99)) {
                                                                int var167 = 233342114 ^ var99;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == 37615355
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == (1216734250 ^ var99)) {
                                                                    var167 = 545289148 ^ var99;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == -1376960222
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (1752547266 ^ var99)) {
                                                                        var167 = 1078441897 ^ var99;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == 2067153298
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == (680393112 ^ var99)) {
                                                                            var167 = 708241840 ^ var99;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    == 1694616250
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == (313248029 ^ var99)) {
                                                                                var167 = 402028806 ^ var99;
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

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -686738630) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                            == (1888356538 ^ var99)) {
                                                            int var165 = 1239262912 ^ var99;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1479244577
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                    == (1015772369 ^ var99)) {
                                                                var165 = 1411344798 ^ var99;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 168614162) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                        == (1984881326 ^ var99)) {
                                                        int var156 = 541948077 ^ var99;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -827939365
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (2042681372 ^ var99)) {
                                                            var156 = 1298886105 ^ var99;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -2131730696) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != (2069043209 ^ var99));

                                            int var155 = 2082387081 ^ var99;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -534403047) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (841465274 ^ var99)) {
                                                int var153 = 862474779 ^ var99;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1150696639
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (108456836 ^ var99)) {
                                                    var153 = 870568120 ^ var99;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1804774315) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (662526662 ^ var99)) {
                                            int var147 = 454551149 ^ var99;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1552857026
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (2108676940 ^ var99)) {
                                                var147 = 920737686 ^ var99;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 2100002049
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (433898693 ^ var99)) {
                                                    var147 = 954462928 ^ var99;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -2093540030
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                            == (1917938760 ^ var99)) {
                                                        var147 = 221348501 ^ var99;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1417191790
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (403182094 ^ var99)) {
                                                            var147 = 2118225375 ^ var99;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 2064538082
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                    == (545004907 ^ var99)) {
                                                                var147 = 1236653808 ^ var99;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1483130699) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != (813359172 ^ var99));

                                int var133 = 240704006 ^ var99;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -1917372951) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1053572965 ^ var99)) {
                                    int var141 = 822604447 ^ var99;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -628801197
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (689653545 ^ var99)) {
                                        var141 = 1820949641 ^ var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1569399509
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (160462563 ^ var99)) {
                                            var141 = 266381945 ^ var99;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1954789678
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (668581499 ^ var99)) {
                                                var141 = 434375925 ^ var99;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1381499441
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (871643901 ^ var99)) {
                                                    var141 = 293619798 ^ var99;
                                                    throw new IOException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -1317977182) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (667007589 ^ var99)) {
                                int var161 = 2112303192 ^ var99;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -784568743
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (372077630 ^ var99)) {
                                    var161 = 1369093627 ^ var99;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1510843887
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (187977065 ^ var99)) {
                                        var161 = 2080858728 ^ var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 879492354
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (206648677 ^ var99)) {
                                            var161 = 913434642 ^ var99;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 607739603) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1606028959 ^ var99)) {
                            int var127 = 1770426383 ^ var99;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -32712024
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1738251663 ^ var99)) {
                                var127 = 714323358 ^ var99;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            } else {
                var99 = 716062361 ^ var99;
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1059994675) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != (2095959318 ^ var99));

            int var10000 = 1753206965 ^ var99;
            throw new IllegalAccessException("double");
        }
    }


    public void onBoundingBoxEvent(BoundingBoxEvent par0) {
        int var44;
        label75: {
            var44 = 1571866876 ^ 262962291 ^ 2140615167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1817979777) {
                var44 ^= 2091486025;
                NoFall var2 = this;
                ModeSetting var17 = var2.f2640;
                String var3 = deqzugwyqs(m2728(), var44);
                byte var18 = (byte)((var17.is(var3)) ? 1 : 0);
                if (var18 == (1361186361 ^ var44)) {
                    var44 = m2730(var44, 426422484);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1995410998) {
                    break label75;
                }

                var44 ^= 207799263;
                Minecraft var19 = mc;
                EntityPlayerSP var20 = var19.thePlayer;
                float var21 = var20.fallDistance;
                float var28 = 2.0F;
                float var54;
                int var22 = (var54 = var21 - var28) == 0.0F ? 0 : (var54 < 0.0F ? -1 : 1);
                if (var22 <= (1564528102 ^ var44)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var44)) {
                            case 78500781:
                                var44 = 352875275 ^ var44;
                                return;
                            case 179150541:
                                break;
                            case 979813872:
                                return;
                            case 1286301574:
                            default:
                                break label75;
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -368677070) {
                    var44 ^= 1839185821;
                    double var23 = -0.23;
                    double var4 = -0.5;
                    double var7 = -0.23;
                    double var10 = 2.3;
                    double var12 = 2.3;
                    double var14 = 2.3;
                    AxisAlignedBB var25 = AxisAlignedBB.fromBounds(var23, var4, var7, var10, var12, var14);
                    BoundingBoxEvent var29 = par0;
                    BlockPos var30 = var29.getBlockPos();
                    int var31 = var30.getX();
                    double var32 = var31;
                    BoundingBoxEvent var6 = par0;
                    BlockPos var35 = var6.getBlockPos();
                    int var36 = var35.getY();
                    double var37 = var36;
                    BoundingBoxEvent var9 = par0;
                    BlockPos var39 = var9.getBlockPos();
                    int var40 = var39.getZ();
                    double var41 = var40;
                    AxisAlignedBB var26 = var25.offset(var32, var37, var41);
                    AxisAlignedBB var16 = var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -2030332967) {
                        var44 = 886820736 ^ var44;
                        BoundingBoxEvent var27 = par0;
                        AxisAlignedBB var34 = var16;
                        var27.setBoundingBox(var34);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 539357144) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 539357144) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1755796630 ^ var44));

                            int var52 = 1682402576 ^ var44;
                            throw new IllegalAccessException("double");
                        }

                        var44 = 1280049942 ^ var44;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -368677070) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (80136556 ^ var44)) {
                    int var10000 = 1518226342 ^ var44;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -2030332967
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (108946385 ^ var44)) {
                        var10000 = 410501709 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1817979777
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1898690743 ^ var44)) {
                            var10000 = 1587517716 ^ var44;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1111881578
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (91782503 ^ var44)) {
                                var10000 = 962856427 ^ var44;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1995410998) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (950643035 ^ var44));

        int var53 = 1372891960 ^ var44;
        throw new IllegalAccessException("double");
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var18 = 557579006 ^ 935436425 ^ 2140615167;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1265327171) {
            var18 = 804264115 ^ var18;
            TickEvent var2 = par0;
            byte var5 = (byte)((var2.isPre()) ? 1 : 0);
            if (var5 == (1184723771 ^ var18)) {
                var18 = 1289303742 ^ var18;
            } else {
                label128: {
                    label102: {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 887855578) {
                            var18 = 966691305 ^ var18;
                            NoFall var6 = this;
                            ModeSetting var7 = var6.f2640;
                            String var3 = deqzugwyqs(m2729(), var18);
                            byte var8 = (byte)((var7.is(var3)) ? 1 : 0);
                            if (var8 == (2130967250 ^ var18)) {
                                var18 = 1967636311 ^ var18;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -132131181) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -132131181) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (87672173 ^ var18));

                                int var32 = 1838458554 ^ var18;
                                throw new IOException("double");
                            }

                            var18 = 300242394 ^ var18;
                            NoFall var9 = this;
                            byte var10 = (byte)((var9.f2645) ? 1 : 0);
                            if (var10 == (1860611848 ^ var18)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                                        case 115252729:
                                            var18 = 1688398477 ^ var18;
                                            return;
                                        case 657703371:
                                            break;
                                        case 661475358:
                                            return;
                                        case 1915426559:
                                        default:
                                            break label102;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1999992899) {
                                break label128;
                            }

                            var18 ^= 391102467;
                            byte var4 = (byte)(2041147146 ^ var18);
                            C03PacketPlayer var11 = new C03PacketPlayer((var4 != 0));
                            PacketUtils.sendPacketNoEvent(var11);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -850692005) {
                                break label128;
                            }

                            var18 ^= 1559315554;
                            Minecraft var12 = mc;
                            EntityPlayerSP var13 = var12.thePlayer;
                            float var15 = 0.0F;
                            var13.fallDistance = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 717314889) {
                                break label102;
                            }

                            var18 = 1928196295 ^ var18;
                            NoFall var14 = this;
                            SwordTrail.release(var14);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1112613518) {
                                var18 = 1576115755 ^ var18;
                                return;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1377971240) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1460138293 ^ var18)) {
                                int var26 = 1433023626 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 887855578
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (916481805 ^ var18)) {
                                    var26 = 513831533 ^ var18;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1112613518
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1061502476 ^ var18)) {
                                        var26 = 852203563 ^ var18;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 717314889) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1985110687 ^ var18));

                    int var31 = 781182569 ^ var18;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1999992899) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1224018743 ^ var18)) {
                        int var29 = 432478226 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -850692005
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (753694672 ^ var18)) {
                            var29 = 1733025929 ^ var18;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1265327171) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1786647053 ^ var18));

            int var10000 = 667515261 ^ var18;
            throw new IllegalAccessException("double");
        }
    }

    private boolean m2722() {
        int var42 = 1210634642 ^ 1751718839 ^ 2140615167;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -21504302) {
            var42 = 778825830 ^ var42;
            Minecraft var1 = mc;
            EntityPlayerSP var10 = var1.thePlayer;
            double var11 = var10.posY;
            double var3 = 0.0;
            double var61;
            int var13 = (var61 = var11 - var3) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
            if (var13 < (1908214716 ^ var42)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1914151453) {
                    var42 = 1745333862 ^ var42;
                    return (((byte)(431662554 ^ var42)) != 0);
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1394377835) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1727433825 ^ var42)) {
                        int var59 = 749160397 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1914151453
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2042455424 ^ var42)) {
                            var59 = 301024627 ^ var42;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            } else {
                label162: {
                    label161:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                            case 207501057:
                                var42 ^= 1754240783;
                            case 1188954919:
                                byte var14 = (byte)(422747315 ^ var42);
                                int var8 = var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -912988776) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -912988776) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1134233236 ^ var42));

                                    int var58 = 2144265437 ^ var42;
                                    throw new RuntimeException("double");
                                }

                                var42 = 2104363195 ^ var42;

                                label159:
                                while (true) {
                                    int var15 = var8;
                                    Minecraft var2 = mc;
                                    EntityPlayerSP var27 = var2.thePlayer;
                                    double var28 = var27.posY;
                                    int var30 = (int)var28;
                                    byte var36 = (byte)(1683788810 ^ var42);
                                    int var31 = var30 + var36;
                                    if (var15 >= var31) {
                                        var42 = m2730(var42, 239010949);
                                        return (((byte)(1784909965 ^ var42)) != 0);
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 585408579) {
                                        break label162;
                                    }

                                    var42 = 74437294 ^ var42;
                                    Minecraft var17 = mc;
                                    EntityPlayerSP var18 = var17.thePlayer;
                                    AxisAlignedBB var19 = var18.getEntityBoundingBox();
                                    double var32 = 0.0;
                                    int var5 = var8;
                                    int var38 = -var5;
                                    double var39 = var38;
                                    double var6 = 0.0;
                                    AxisAlignedBB var20 = var19.offset(var32, var39, var6);
                                    AxisAlignedBB var9 = var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 26883379) {
                                        break label161;
                                    }

                                    var42 = 1600734217 ^ var42;
                                    Minecraft var21 = mc;
                                    WorldClient var22 = var21.theWorld;
                                    Minecraft var34 = mc;
                                    EntityPlayerSP var35 = var34.thePlayer;
                                    AxisAlignedBB var37 = var9;
                                    List var23 = var22.getCollidingBoundingBoxes(var35, var37);
                                    byte var24 = (byte)((var23.isEmpty()) ? 1 : 0);
                                    if (var24 == (1062863535 ^ var42)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -87026311) {
                                            var42 = 1470874078 ^ var42;
                                            return (((byte)(1760674672 ^ var42)) != 0);
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -87026311) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (2109956100 ^ var42));

                                        int var53 = 490232755 ^ var42;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                            case 180247145:
                                                var42 ^= 1128143597;
                                            case 1779139321:
                                                var8 += 2086934592 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -484392429) {
                                                    var42 = 1374519379 ^ var42;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 138066729) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var43) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                            case -431689231:
                                                                var42 = 876811885 ^ var42;
                                                                break;
                                                            case 1816969353:
                                                                var42 = m2730(var42, 620892226);
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1146897048) {
                                                            break label162;
                                                        }

                                                        var42 ^= 1826036827;
                                                        continue label159;
                                                    }
                                                }
                                            case 1955704706:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -484392429) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (341580454 ^ var42)
                                                );

                                                int var52 = 1827551209 ^ var42;
                                                throw new IOException("double");
                                            case 964971911:
                                        }
                                    }
                                }
                            case 1630186770:
                            default:
                                break label161;
                            case 1755998154:
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 26883379) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (203722886 ^ var42)) {
                            int var54 = 358540717 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -431689231
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (362125129 ^ var42)) {
                                var54 = 1421377233 ^ var42;
                                throw new IOException();
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 585408579) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1002291448 ^ var42)) {
                        int var56 = 1102564271 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1146897048
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1186301001 ^ var42)) {
                            var56 = 1616876152 ^ var42;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1200495499) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1343064391 ^ var42)) {
                    int var10000 = 2072637045 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -21504302
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1825205681 ^ var42)) {
                        var10000 = 712167047 ^ var42;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static {
        f2650[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f2650[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f2650[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f2650[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f2650[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f2650[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f2650[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f2650[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f2650[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f2650[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f2650[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f2650[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f2650[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f2650[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f2650[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(2346323981581354995L).nextInt();
        f2647 = -1187342234 ^ var3;
    }

    public static String deqzugwyqs(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f2649;
            int var31 = var9;
            byte[] var34 = f2649;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2723() {
        return new byte[]{
            4,
            23,
            97,
            75,
            76,
            17,
            83,
            3,
            9,
            68,
            53,
            116,
            8,
            26,
            13,
            32,
            123,
            32,
            7,
            27,
            124,
            38,
            127,
            55,
            32,
            107,
            68,
            84,
            64,
            61,
            16,
            17,
            102,
            87,
            98,
            78,
            5,
            16,
            118,
            120,
            95,
            115,
            51,
            75,
            73,
            55,
            110,
            30,
            1,
            49,
            37,
            93,
            44,
            97,
            102,
            90,
            39,
            96,
            7,
            114,
            33,
            26,
            117,
            90,
            34,
            85,
            2,
            115,
            54,
            127,
            78,
            63,
            124,
            77,
            61,
            110,
            92,
            97,
            118,
            12,
            52,
            28,
            33
        };
    }

    private static byte[] m2724() {
        return new byte[]{-53, -37, 82, 41, 116, 81, 106, 92, 49, 31, 4, 33};
    }

    private static byte[] m2725() {
        return new byte[]{-53, -37, 82, 41, 125, 67, 102, 89, 49, 25, 4, 34, 59, 92};
    }

    private static byte[] m2726() {
        return new byte[]{-62, -38, 82, 44, 124, 68, 107, 84, 48, 21, 7, 43, 57, 70, 57, 121};
    }

    private static byte[] m2727() {
        return new byte[]{-53, -38, 85, 58, 117, 88, 99, 67, 59, 29, 4, 62, 60, 70, 52, 124};
    }

    private static byte[] m2728() {
        return new byte[]{
            -53,
            -37,
            87,
            50,
            125,
            80,
            101,
            64,
            63,
            28,
            4,
            63,
            62,
            78,
            60,
            116,
            77,
            51,
            49,
            121,
            77,
            116,
            73,
            96,
            17,
            54
        };
    }

    private static byte[] m2729() {
        return new byte[]{-56, -39, 82, 51, 117, 94, 100, 65, 60, 29, 7, 61, 59, 79, 52, 122};
    }

    private static int m2730(int par0, int par1) {
        return par1 ^ par0;
    }
}
