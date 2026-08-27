package dev.tenacity.utils.misc;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ResourcePackValidator {
    private static int f657;
    private transient int f658;
    private static String[] f659 = new String[15];

    public ResourcePackValidator() {
        super();
        int var4 = 1557807308 ^ 887145732;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 166791945:
                    var4 = 651725851 ^ var4;
                case 956164938:
                    var4 = 910918895 ^ 24126812 ^ Integer.parseInt("2044307552");
                    this.f658 = 1146600738 ^ f657;
                    var4 = m468(var4, 210438381);
                    return;
                case 403716174:
                    break;
                case 1476738154:
                default:
                    throw new RuntimeException();
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public static boolean validateResourcePackUrl(NetHandlerPlayClient par0, S48PacketResourcePackSend par1) {
        int var62 = 540858167 ^ 1532826291 ^ 1341083603;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -1535880519) {
            var62 ^= 1062315450;
            byte var2 = (byte)((Fixes.resourceExploitFix) ? 1 : 0);
            if (var2 != (199176173 ^ var62)) {
                var62 = 1264686673 ^ var62;

                UnsupportedEncodingException var79;
                label544: {
                    label543: {
                        label542: {
                            label541: {
                                label540: {
                                    label539: {
                                        label538: {
                                            label537: {
                                                label536: {
                                                    label535: {
                                                        label534: {
                                                            label533: {
                                                                label532: {
                                                                    label531: {
                                                                        label530: {
                                                                            label529: {
                                                                                label584: {
                                                                                    label585: {
                                                                                        label590: {
                                                                                            label524: {
                                                                                                label587: {
                                                                                                    label522: {
                                                                                                        label521: {
                                                                                                            label520: {
                                                                                                                label519: {
                                                                                                                    label518: {
                                                                                                                        label517: {
                                                                                                                            label516: {
                                                                                                                                label515: {
                                                                                                                                    label514: {
                                                                                                                                        label513: {
                                                                                                                                            label512: {
                                                                                                                                                label511: {
                                                                                                                                                    label510: {
                                                                                                                                                        label509: {
                                                                                                                                                            label508: {
                                                                                                                                                                label507: {
                                                                                                                                                                    label506: {
                                                                                                                                                                        label560: {
                                                                                                                                                                            String var6;
                                                                                                                                                                            byte var9;
                                                                                                                                                                            label504: {
                                                                                                                                                                                label503: {
                                                                                                                                                                                    label502: {
                                                                                                                                                                                        try {
                                                                                                                                                                                            S48PacketResourcePackSend var11 = par1;
                                                                                                                                                                                            String var12 = var11.getURL();
                                                                                                                                                                                            var6 = var12;
                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )
                                                                                                                                                                                                != 99995106
                                                                                                                                                                                                )
                                                                                                                                                                                             {
                                                                                                                                                                                                break label521;
                                                                                                                                                                                            }

                                                                                                                                                                                            var62 ^= 1632107215;
                                                                                                                                                                                            String var3 = var6;
                                                                                                                                                                                            URI var13 = new URI(
                                                                                                                                                                                                var3
                                                                                                                                                                                            );
                                                                                                                                                                                            URI var7 = var13;
                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )
                                                                                                                                                                                                != 264903577
                                                                                                                                                                                                )
                                                                                                                                                                                             {
                                                                                                                                                                                                break label522;
                                                                                                                                                                                            }

                                                                                                                                                                                            var62 ^= 1571409286;
                                                                                                                                                                                            URI var14 = var7;
                                                                                                                                                                                            String var15 = var14.getScheme();
                                                                                                                                                                                            String var8 = var15;
                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )
                                                                                                                                                                                                != -494635093
                                                                                                                                                                                                )
                                                                                                                                                                                             {
                                                                                                                                                                                                break label587;
                                                                                                                                                                                            }

                                                                                                                                                                                            var62 ^= 104634309;
                                                                                                                                                                                            String var16 = var8;
                                                                                                                                                                                            String var42 = hwlkafsxyp(
                                                                                                                                                                                                m460(),
                                                                                                                                                                                                m459(),
                                                                                                                                                                                                var62
                                                                                                                                                                                            );
                                                                                                                                                                                            byte var17 = (byte)((var16.equals(
                                                                                                                                                                                                var42
                                                                                                                                                                                            )) ? 1 : 0);


                                                                                                                                                                                            var9 = var17;
                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )
                                                                                                                                                                                                != -748631677
                                                                                                                                                                                                )
                                                                                                                                                                                             {
                                                                                                                                                                                                break label521;
                                                                                                                                                                                            }

                                                                                                                                                                                            var62 ^= 1895256171;
                                                                                                                                                                                            String var18 = var8;
                                                                                                                                                                                            String var43 = hwlkafsxyp(
                                                                                                                                                                                                m467(),
                                                                                                                                                                                                m459(),
                                                                                                                                                                                                var62
                                                                                                                                                                                            );
                                                                                                                                                                                            byte var19 = (byte)((var18.equals(
                                                                                                                                                                                                var43
                                                                                                                                                                                            )) ? 1 : 0);


                                                                                                                                                                                            if (var19
                                                                                                                                                                                                == (
                                                                                                                                                                                                    177949019
                                                                                                                                                                                                        ^ var62
                                                                                                                                                                                                )
                                                                                                                                                                                                )
                                                                                                                                                                                             {
                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != 1423592152
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label521;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 81167970;
                                                                                                                                                                                                String var20 = var8;
                                                                                                                                                                                                String var44 = hwlkafsxyp(
                                                                                                                                                                                                    m462(),
                                                                                                                                                                                                    m459(),
                                                                                                                                                                                                    var62
                                                                                                                                                                                                );
                                                                                                                                                                                                byte var21 = (byte)((var20.equals(
                                                                                                                                                                                                    var44
                                                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                                                if (var21
                                                                                                                                                                                                    != (
                                                                                                                                                                                                        239980345
                                                                                                                                                                                                            ^ var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label502;
                                                                                                                                                                                                }

                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != 1919842760
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label585;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 1253899098;
                                                                                                                                                                                                byte var22 = var9;
                                                                                                                                                                                                if (var22
                                                                                                                                                                                                    != (
                                                                                                                                                                                                        1156658275
                                                                                                                                                                                                            ^ var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label503;
                                                                                                                                                                                                }

                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != 663331610
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label584;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 1991631642;
                                                                                                                                                                                                NetHandlerPlayClient var39 = par0;
                                                                                                                                                                                                NetworkManager var40 = var39.getNetworkManager();
                                                                                                                                                                                                S48PacketResourcePackSend var54 = par1;
                                                                                                                                                                                                String var55 = var54.getHash();
                                                                                                                                                                                                C19PacketResourcePackStatus.Action var5 = C19PacketResourcePackStatus.Action.FAILED_DOWNLOAD;
                                                                                                                                                                                                C19PacketResourcePackStatus var51 = new C19PacketResourcePackStatus(
                                                                                                                                                                                                    var55,
                                                                                                                                                                                                    var5
                                                                                                                                                                                                );
                                                                                                                                                                                                var40.sendPacket(
                                                                                                                                                                                                    var51
                                                                                                                                                                                                );
                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    == -1842955319
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    var62 ^= 1770357595;
                                                                                                                                                                                                    String var53 = var6;
                                                                                                                                                                                                    String var56 = hwlkafsxyp(
                                                                                                                                                                                                        m466(),
                                                                                                                                                                                                        m459(),
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    );
                                                                                                                                                                                                    URISyntaxException var41 = new URISyntaxException(
                                                                                                                                                                                                        var53,
                                                                                                                                                                                                        var56
                                                                                                                                                                                                    );
                                                                                                                                                                                                    throw var41;
                                                                                                                                                                                                }
                                                                                                                                                                                                break label521;
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (URISyntaxException var69) {
                                                                                                                                                                                            var80 = var69;
                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                var62
                                                                                                                                                                                            )) {
                                                                                                                                                                                                case -1842955319:
                                                                                                                                                                                                    break label519;
                                                                                                                                                                                                case -1708160334:
                                                                                                                                                                                                    break label560;
                                                                                                                                                                                                case -966381895:
                                                                                                                                                                                                    break label507;
                                                                                                                                                                                                case -748631677:
                                                                                                                                                                                                    break label516;
                                                                                                                                                                                                case -569728750:
                                                                                                                                                                                                    break label514;
                                                                                                                                                                                                case -494635093:
                                                                                                                                                                                                    break label518;
                                                                                                                                                                                                case 99995106:
                                                                                                                                                                                                    break label515;
                                                                                                                                                                                                case 102680379:
                                                                                                                                                                                                    break label511;
                                                                                                                                                                                                case 264903577:
                                                                                                                                                                                                    break label508;
                                                                                                                                                                                                case 389720745:
                                                                                                                                                                                                    break label510;
                                                                                                                                                                                                case 663331610:
                                                                                                                                                                                                    break label506;
                                                                                                                                                                                                case 1423592152:
                                                                                                                                                                                                    break label517;
                                                                                                                                                                                                case 1890474186:
                                                                                                                                                                                                    break label512;
                                                                                                                                                                                                case 1919842760:
                                                                                                                                                                                                    break label513;
                                                                                                                                                                                                case 2080108713:
                                                                                                                                                                                                    break label509;
                                                                                                                                                                                                default:
                                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                    );
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (UnsupportedEncodingException var70) {
                                                                                                                                                                                            var79 = var70;
                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                var62
                                                                                                                                                                                            )) {
                                                                                                                                                                                                case -1842955319:
                                                                                                                                                                                                    break label538;
                                                                                                                                                                                                case -1708160334:
                                                                                                                                                                                                    break label533;
                                                                                                                                                                                                case -966381895:
                                                                                                                                                                                                    break label534;
                                                                                                                                                                                                case -748631677:
                                                                                                                                                                                                    break label531;
                                                                                                                                                                                                case -569728750:
                                                                                                                                                                                                    break label529;
                                                                                                                                                                                                case -494635093:
                                                                                                                                                                                                    break label537;
                                                                                                                                                                                                case 99995106:
                                                                                                                                                                                                    break label543;
                                                                                                                                                                                                case 102680379:
                                                                                                                                                                                                    break label539;
                                                                                                                                                                                                case 264903577:
                                                                                                                                                                                                    break label541;
                                                                                                                                                                                                case 389720745:
                                                                                                                                                                                                    break label535;
                                                                                                                                                                                                case 663331610:
                                                                                                                                                                                                    break label542;
                                                                                                                                                                                                case 1423592152:
                                                                                                                                                                                                    break label530;
                                                                                                                                                                                                case 1890474186:
                                                                                                                                                                                                    break label540;
                                                                                                                                                                                                case 1919842760:
                                                                                                                                                                                                    break label532;
                                                                                                                                                                                                case 2080108713:
                                                                                                                                                                                                    break label536;
                                                                                                                                                                                                default:
                                                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                    );
                                                                                                                                                                                            }
                                                                                                                                                                                        }

                                                                                                                                                                                        while (true) {
                                                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                var62
                                                                                                                                                                                            )) {
                                                                                                                                                                                                case 76338363:
                                                                                                                                                                                                    var62 ^= 679222286;
                                                                                                                                                                                                case 890500413:
                                                                                                                                                                                                    break label504;
                                                                                                                                                                                                case 976710291:
                                                                                                                                                                                                    break;
                                                                                                                                                                                                case 1893516579:
                                                                                                                                                                                                default:
                                                                                                                                                                                                    do {
                                                                                                                                                                                                        while (
                                                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                    var62
                                                                                                                                                                                                                )
                                                                                                                                                                                                                != 576795376
                                                                                                                                                                                                        ) {
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } while (
                                                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                var62
                                                                                                                                                                                                            )
                                                                                                                                                                                                            != (
                                                                                                                                                                                                                355259684
                                                                                                                                                                                                                    ^ var62
                                                                                                                                                                                                            )
                                                                                                                                                                                                    );

                                                                                                                                                                                                    int var81 = 1869069426
                                                                                                                                                                                                        ^ var62;
                                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                                        "double"
                                                                                                                                                                                                    );
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }

                                                                                                                                                                                    var62 = m468(
                                                                                                                                                                                        var62,
                                                                                                                                                                                        749378156
                                                                                                                                                                                    );
                                                                                                                                                                                    break label504;
                                                                                                                                                                                }

                                                                                                                                                                                var62 = m468(
                                                                                                                                                                                    var62,
                                                                                                                                                                                    1712742710
                                                                                                                                                                                );
                                                                                                                                                                            }

                                                                                                                                                                            String var57;
                                                                                                                                                                            label479: {
                                                                                                                                                                                label478: {
                                                                                                                                                                                    label477: {
                                                                                                                                                                                        label476: {
                                                                                                                                                                                            try {
                                                                                                                                                                                                String var23 = var6;
                                                                                                                                                                                                String var45 = hwlkafsxyp(
                                                                                                                                                                                                    m464(),
                                                                                                                                                                                                    m459(),
                                                                                                                                                                                                    var62
                                                                                                                                                                                                );
                                                                                                                                                                                                int var46 = var45.length();
                                                                                                                                                                                                String var24 = var23.substring(
                                                                                                                                                                                                    var46
                                                                                                                                                                                                );
                                                                                                                                                                                                Charset var47 = StandardCharsets.UTF_8;
                                                                                                                                                                                                String var48 = var47.toString();
                                                                                                                                                                                                String var25 = URLDecoder.decode(
                                                                                                                                                                                                    var24,
                                                                                                                                                                                                    var48
                                                                                                                                                                                                );
                                                                                                                                                                                                var57 = var25;
                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != 389720745
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label521;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 1109691826;
                                                                                                                                                                                                byte var26 = var9;
                                                                                                                                                                                                if (var26
                                                                                                                                                                                                    == (
                                                                                                                                                                                                        1623447783
                                                                                                                                                                                                            ^ var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label477;
                                                                                                                                                                                                }

                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != 102680379
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label590;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 1477385520;
                                                                                                                                                                                                String var27 = var57;
                                                                                                                                                                                                String var49 = hwlkafsxyp(
                                                                                                                                                                                                    m465(),
                                                                                                                                                                                                    m459(),
                                                                                                                                                                                                    var62
                                                                                                                                                                                                );
                                                                                                                                                                                                byte var28 = (byte)((var27.contains(
                                                                                                                                                                                                    var49
                                                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                                                if (var28
                                                                                                                                                                                                    != (
                                                                                                                                                                                                        952944087
                                                                                                                                                                                                            ^ var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label476;
                                                                                                                                                                                                }

                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                        var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    != -966381895
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    break label587;
                                                                                                                                                                                                }

                                                                                                                                                                                                var62 ^= 1993936590;
                                                                                                                                                                                                String var29 = var57;
                                                                                                                                                                                                String var50 = hwlkafsxyp(
                                                                                                                                                                                                    m463(),
                                                                                                                                                                                                    m459(),
                                                                                                                                                                                                    var62
                                                                                                                                                                                                );
                                                                                                                                                                                                byte var30 = (byte)((var29.endsWith(
                                                                                                                                                                                                    var50
                                                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                                                if (var30
                                                                                                                                                                                                    == (
                                                                                                                                                                                                        1310051097
                                                                                                                                                                                                            ^ var62
                                                                                                                                                                                                    )
                                                                                                                                                                                                    )
                                                                                                                                                                                                 {
                                                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                            var62
                                                                                                                                                                                                        )
                                                                                                                                                                                                        != 1890474186
                                                                                                                                                                                                        )
                                                                                                                                                                                                     {
                                                                                                                                                                                                        break label524;
                                                                                                                                                                                                    }

                                                                                                                                                                                                    var62 ^= 1634383116;
                                                                                                                                                                                                    break label479;
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (URISyntaxException var67) {
                                                                                                                                                                                                var80 = var67;
                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )) {
                                                                                                                                                                                                    case -1842955319:
                                                                                                                                                                                                        break label519;
                                                                                                                                                                                                    case -1708160334:
                                                                                                                                                                                                        break label560;
                                                                                                                                                                                                    case -966381895:
                                                                                                                                                                                                        break label507;
                                                                                                                                                                                                    case -748631677:
                                                                                                                                                                                                        break label516;
                                                                                                                                                                                                    case -569728750:
                                                                                                                                                                                                        break label514;
                                                                                                                                                                                                    case -494635093:
                                                                                                                                                                                                        break label518;
                                                                                                                                                                                                    case 99995106:
                                                                                                                                                                                                        break label515;
                                                                                                                                                                                                    case 102680379:
                                                                                                                                                                                                        break label511;
                                                                                                                                                                                                    case 264903577:
                                                                                                                                                                                                        break label508;
                                                                                                                                                                                                    case 389720745:
                                                                                                                                                                                                        break label510;
                                                                                                                                                                                                    case 663331610:
                                                                                                                                                                                                        break label506;
                                                                                                                                                                                                    case 1423592152:
                                                                                                                                                                                                        break label517;
                                                                                                                                                                                                    case 1890474186:
                                                                                                                                                                                                        break label512;
                                                                                                                                                                                                    case 1919842760:
                                                                                                                                                                                                        break label513;
                                                                                                                                                                                                    case 2080108713:
                                                                                                                                                                                                        break label509;
                                                                                                                                                                                                    default:
                                                                                                                                                                                                        throw new IOException(
                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                        );
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (UnsupportedEncodingException var68) {
                                                                                                                                                                                                var79 = var68;
                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                    var62
                                                                                                                                                                                                )) {
                                                                                                                                                                                                    case -1842955319:
                                                                                                                                                                                                        break label538;
                                                                                                                                                                                                    case -1708160334:
                                                                                                                                                                                                        break label533;
                                                                                                                                                                                                    case -966381895:
                                                                                                                                                                                                        break label534;
                                                                                                                                                                                                    case -748631677:
                                                                                                                                                                                                        break label531;
                                                                                                                                                                                                    case -569728750:
                                                                                                                                                                                                        break label529;
                                                                                                                                                                                                    case -494635093:
                                                                                                                                                                                                        break label537;
                                                                                                                                                                                                    case 99995106:
                                                                                                                                                                                                        break label543;
                                                                                                                                                                                                    case 102680379:
                                                                                                                                                                                                        break label539;
                                                                                                                                                                                                    case 264903577:
                                                                                                                                                                                                        break label541;
                                                                                                                                                                                                    case 389720745:
                                                                                                                                                                                                        break label535;
                                                                                                                                                                                                    case 663331610:
                                                                                                                                                                                                        break label542;
                                                                                                                                                                                                    case 1423592152:
                                                                                                                                                                                                        break label530;
                                                                                                                                                                                                    case 1890474186:
                                                                                                                                                                                                        break label540;
                                                                                                                                                                                                    case 1919842760:
                                                                                                                                                                                                        break label532;
                                                                                                                                                                                                    case 2080108713:
                                                                                                                                                                                                        break label536;
                                                                                                                                                                                                    default:
                                                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                        );
                                                                                                                                                                                                }
                                                                                                                                                                                            }

                                                                                                                                                                                            var62 ^= 491797071;
                                                                                                                                                                                            break label478;
                                                                                                                                                                                        }

                                                                                                                                                                                        var62 ^= 397654978;
                                                                                                                                                                                        break label479;
                                                                                                                                                                                    }

                                                                                                                                                                                    var62 ^= 864430513;
                                                                                                                                                                                }

                                                                                                                                                                                try {
                                                                                                                                                                                    byte var31 = (byte)(
                                                                                                                                                                                        1397092695
                                                                                                                                                                                            ^ var62
                                                                                                                                                                                    );
                                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var62
                                                                                                                                                                                        )
                                                                                                                                                                                        == -1708160334
                                                                                                                                                                                        )
                                                                                                                                                                                     {
                                                                                                                                                                                        var62 ^= 555968771;
                                                                                                                                                                                        return (var31 != 0);
                                                                                                                                                                                    }
                                                                                                                                                                                    break label524;
                                                                                                                                                                                } catch (URISyntaxException var65) {
                                                                                                                                                                                    var80 = var65;
                                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                        var62
                                                                                                                                                                                    )) {
                                                                                                                                                                                        case -1842955319:
                                                                                                                                                                                            break label519;
                                                                                                                                                                                        case -1708160334:
                                                                                                                                                                                            break label560;
                                                                                                                                                                                        case -966381895:
                                                                                                                                                                                            break label507;
                                                                                                                                                                                        case -748631677:
                                                                                                                                                                                            break label516;
                                                                                                                                                                                        case -569728750:
                                                                                                                                                                                            break label514;
                                                                                                                                                                                        case -494635093:
                                                                                                                                                                                            break label518;
                                                                                                                                                                                        case 99995106:
                                                                                                                                                                                            break label515;
                                                                                                                                                                                        case 102680379:
                                                                                                                                                                                            break label511;
                                                                                                                                                                                        case 264903577:
                                                                                                                                                                                            break label508;
                                                                                                                                                                                        case 389720745:
                                                                                                                                                                                            break label510;
                                                                                                                                                                                        case 663331610:
                                                                                                                                                                                            break label506;
                                                                                                                                                                                        case 1423592152:
                                                                                                                                                                                            break label517;
                                                                                                                                                                                        case 1890474186:
                                                                                                                                                                                            break label512;
                                                                                                                                                                                        case 1919842760:
                                                                                                                                                                                            break label513;
                                                                                                                                                                                        case 2080108713:
                                                                                                                                                                                            break label509;
                                                                                                                                                                                        default:
                                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                                "Error in hash"
                                                                                                                                                                                            );
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (UnsupportedEncodingException var66) {
                                                                                                                                                                                    var79 = var66;
                                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                        var62
                                                                                                                                                                                    )) {
                                                                                                                                                                                        case -1842955319:
                                                                                                                                                                                            break label538;
                                                                                                                                                                                        case -1708160334:
                                                                                                                                                                                            break label533;
                                                                                                                                                                                        case -966381895:
                                                                                                                                                                                            break label534;
                                                                                                                                                                                        case -748631677:
                                                                                                                                                                                            break label531;
                                                                                                                                                                                        case -569728750:
                                                                                                                                                                                            break label529;
                                                                                                                                                                                        case -494635093:
                                                                                                                                                                                            break label537;
                                                                                                                                                                                        case 99995106:
                                                                                                                                                                                            break label543;
                                                                                                                                                                                        case 102680379:
                                                                                                                                                                                            break label539;
                                                                                                                                                                                        case 264903577:
                                                                                                                                                                                            break label541;
                                                                                                                                                                                        case 389720745:
                                                                                                                                                                                            break label535;
                                                                                                                                                                                        case 663331610:
                                                                                                                                                                                            break label542;
                                                                                                                                                                                        case 1423592152:
                                                                                                                                                                                            break label530;
                                                                                                                                                                                        case 1890474186:
                                                                                                                                                                                            break label540;
                                                                                                                                                                                        case 1919842760:
                                                                                                                                                                                            break label532;
                                                                                                                                                                                        case 2080108713:
                                                                                                                                                                                            break label536;
                                                                                                                                                                                        default:
                                                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                                                "Error in hash"
                                                                                                                                                                                            );
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }

                                                                                                                                                                            try {
                                                                                                                                                                                String var52 = var57;
                                                                                                                                                                                String var4 = hwlkafsxyp(
                                                                                                                                                                                    m461(),
                                                                                                                                                                                    m459(),
                                                                                                                                                                                    var62
                                                                                                                                                                                );
                                                                                                                                                                                URISyntaxException var38 = new URISyntaxException(
                                                                                                                                                                                    var52,
                                                                                                                                                                                    var4
                                                                                                                                                                                );
                                                                                                                                                                                throw var38;
                                                                                                                                                                            } catch (URISyntaxException var63) {
                                                                                                                                                                                var80 = var63;
                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                    var62
                                                                                                                                                                                )) {
                                                                                                                                                                                    case -1842955319:
                                                                                                                                                                                        break label519;
                                                                                                                                                                                    case -1708160334:
                                                                                                                                                                                        break;
                                                                                                                                                                                    case -966381895:
                                                                                                                                                                                        break label507;
                                                                                                                                                                                    case -748631677:
                                                                                                                                                                                        break label516;
                                                                                                                                                                                    case -569728750:
                                                                                                                                                                                        break label514;
                                                                                                                                                                                    case -494635093:
                                                                                                                                                                                        break label518;
                                                                                                                                                                                    case 99995106:
                                                                                                                                                                                        break label515;
                                                                                                                                                                                    case 102680379:
                                                                                                                                                                                        break label511;
                                                                                                                                                                                    case 264903577:
                                                                                                                                                                                        break label508;
                                                                                                                                                                                    case 389720745:
                                                                                                                                                                                        break label510;
                                                                                                                                                                                    case 663331610:
                                                                                                                                                                                        break label506;
                                                                                                                                                                                    case 1423592152:
                                                                                                                                                                                        break label517;
                                                                                                                                                                                    case 1890474186:
                                                                                                                                                                                        break label512;
                                                                                                                                                                                    case 1919842760:
                                                                                                                                                                                        break label513;
                                                                                                                                                                                    case 2080108713:
                                                                                                                                                                                        break label509;
                                                                                                                                                                                    default:
                                                                                                                                                                                        throw new IOException(
                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                        );
                                                                                                                                                                                }
                                                                                                                                                                            } catch (UnsupportedEncodingException var64) {
                                                                                                                                                                                var79 = var64;
                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                    var62
                                                                                                                                                                                )) {
                                                                                                                                                                                    case -1842955319:
                                                                                                                                                                                        break label538;
                                                                                                                                                                                    case -1708160334:
                                                                                                                                                                                        break label533;
                                                                                                                                                                                    case -966381895:
                                                                                                                                                                                        break label534;
                                                                                                                                                                                    case -748631677:
                                                                                                                                                                                        break label531;
                                                                                                                                                                                    case -569728750:
                                                                                                                                                                                        break label529;
                                                                                                                                                                                    case -494635093:
                                                                                                                                                                                        break label537;
                                                                                                                                                                                    case 99995106:
                                                                                                                                                                                        break label543;
                                                                                                                                                                                    case 102680379:
                                                                                                                                                                                        break label539;
                                                                                                                                                                                    case 264903577:
                                                                                                                                                                                        break label541;
                                                                                                                                                                                    case 389720745:
                                                                                                                                                                                        break label535;
                                                                                                                                                                                    case 663331610:
                                                                                                                                                                                        break label542;
                                                                                                                                                                                    case 1423592152:
                                                                                                                                                                                        break label530;
                                                                                                                                                                                    case 1890474186:
                                                                                                                                                                                        break label540;
                                                                                                                                                                                    case 1919842760:
                                                                                                                                                                                        break label532;
                                                                                                                                                                                    case 2080108713:
                                                                                                                                                                                        break label536;
                                                                                                                                                                                    default:
                                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                        );
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }

                                                                                                                                                                        var62 = m468(
                                                                                                                                                                            var62,
                                                                                                                                                                            2077786597
                                                                                                                                                                        );
                                                                                                                                                                        break label520;
                                                                                                                                                                    }

                                                                                                                                                                    var62 ^= 1819034832;
                                                                                                                                                                    break label520;
                                                                                                                                                                }

                                                                                                                                                                var62 ^= 273790308;
                                                                                                                                                                break label520;
                                                                                                                                                            }

                                                                                                                                                            var62 ^= 157561792;
                                                                                                                                                            break label520;
                                                                                                                                                        }

                                                                                                                                                        var62 ^= 132255398;
                                                                                                                                                        break label520;
                                                                                                                                                    }

                                                                                                                                                    var62 = m468(
                                                                                                                                                        var62,
                                                                                                                                                        175777254
                                                                                                                                                    );
                                                                                                                                                    break label520;
                                                                                                                                                }

                                                                                                                                                var62 = m468(
                                                                                                                                                    var62,
                                                                                                                                                    1214163028
                                                                                                                                                );
                                                                                                                                                break label520;
                                                                                                                                            }

                                                                                                                                            var62 ^= 1720236970;
                                                                                                                                            break label520;
                                                                                                                                        }

                                                                                                                                        var62 = m468(
                                                                                                                                            var62,
                                                                                                                                            651214730
                                                                                                                                        );
                                                                                                                                        break label520;
                                                                                                                                    }

                                                                                                                                    var62 ^= 1935418513;
                                                                                                                                    break label520;
                                                                                                                                }

                                                                                                                                var62 ^= 1747175695;
                                                                                                                                break label520;
                                                                                                                            }

                                                                                                                            var62 = m468(
                                                                                                                                var62,
                                                                                                                                1391552899
                                                                                                                            );
                                                                                                                            break label520;
                                                                                                                        }

                                                                                                                        var62 ^= 570833384;
                                                                                                                        break label520;
                                                                                                                    }

                                                                                                                    var62 ^= 1422786118;
                                                                                                                    break label520;
                                                                                                                }

                                                                                                                var62 ^= 450471882;
                                                                                                            }

                                                                                                            URISyntaxException var32 = var80;
                                                                                                            URISyntaxException var58 = var32;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var62
                                                                                                                )
                                                                                                                == 1156285849
                                                                                                                )
                                                                                                             {
                                                                                                                var62 = 9979861
                                                                                                                    ^ var62;
                                                                                                                URISyntaxException var33 = var58;
                                                                                                                var33.printStackTrace();
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var62
                                                                                                                    )
                                                                                                                    == 1076476721
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var62 = 1610404586
                                                                                                                        ^ var62;
                                                                                                                    return (((byte)(
                                                                                                                        2012865932
                                                                                                                            ^ var62
                                                                                                                    )) != 0);



                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var62
                                                                                                                            )
                                                                                                                            != 1076476721
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var62
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            112579686
                                                                                                                                ^ var62
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var88 = 725586335
                                                                                                                            ^ var62;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var62
                                                                                                                                )
                                                                                                                                == 1086753059
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var62
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1006780545
                                                                                                                                        ^ var62
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            int var89 = 1846142803
                                                                                                                                ^ var62;
                                                                                                                            throw new IllegalAccessException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            break label584;
                                                                                                        }

                                                                                                        while (true) {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var62
                                                                                                                    )
                                                                                                                    != 1423592152
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var62
                                                                                                                )
                                                                                                                == (
                                                                                                                    1473731074
                                                                                                                        ^ var62
                                                                                                                )) {
                                                                                                                int var95 = 86253602
                                                                                                                    ^ var62;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var62
                                                                                                                        )
                                                                                                                        == -569728750
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var62
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            828425811
                                                                                                                                ^ var62
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    int var96 = 535933827
                                                                                                                        ^ var62;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var62
                                                                                                                            )
                                                                                                                            == 389720745
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var62
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1824300006
                                                                                                                                    ^ var62
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var97 = 1886344844
                                                                                                                            ^ var62;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var62
                                                                                                                                )
                                                                                                                                == -1842955319
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var62
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1970165787
                                                                                                                                        ^ var62
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            int var98 = 180324462
                                                                                                                                ^ var62;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var62
                                                                                                                                    )
                                                                                                                                    == 2080108713
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var62
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        414111500
                                                                                                                                            ^ var62
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var99 = 1165971505
                                                                                                                                    ^ var62;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var62
                                                                                                                                        )
                                                                                                                                        == 99995106
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var62
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1468474304
                                                                                                                                                ^ var62
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var100 = 1231196589
                                                                                                                                        ^ var62;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var62
                                                                                                                                            )
                                                                                                                                            == -748631677
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var62
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                694639993
                                                                                                                                                    ^ var62
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var101 = 996441249
                                                                                                                                            ^ var62;
                                                                                                                                        throw new RuntimeException();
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
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var62
                                                                                                                )
                                                                                                                != 264903577
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var62
                                                                                                            )
                                                                                                            != (
                                                                                                                1944221504
                                                                                                                    ^ var62
                                                                                                            )
                                                                                                    );

                                                                                                    int var94 = 1632094004
                                                                                                        ^ var62;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var62
                                                                                                            )
                                                                                                            != -494635093
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var62
                                                                                                        )
                                                                                                        == (
                                                                                                            789549459
                                                                                                                ^ var62
                                                                                                        )) {
                                                                                                        int var92 = 1189769696
                                                                                                            ^ var62;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var62
                                                                                                                )
                                                                                                                == -966381895
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var62
                                                                                                                )
                                                                                                                == (
                                                                                                                    1320849543
                                                                                                                        ^ var62
                                                                                                                )) {
                                                                                                            int var93 = 1121625414
                                                                                                                ^ var62;
                                                                                                            throw new IllegalAccessException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var62
                                                                                                        )
                                                                                                        != -1708160334
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var62
                                                                                                    )
                                                                                                    == (
                                                                                                        439796301
                                                                                                            ^ var62
                                                                                                    )) {
                                                                                                    int var90 = 1257363479
                                                                                                        ^ var62;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var62
                                                                                                            )
                                                                                                            == 1890474186
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var62
                                                                                                            )
                                                                                                            == (
                                                                                                                1555559280
                                                                                                                    ^ var62
                                                                                                            )) {
                                                                                                        int var91 = 1028997171
                                                                                                            ^ var62;
                                                                                                        throw new IllegalAccessException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var62
                                                                                                    )
                                                                                                    != 102680379
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var62
                                                                                                )
                                                                                                != (83054907 ^ var62)
                                                                                        );

                                                                                        int var83 = 1478647763 ^ var62;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var62
                                                                                                )
                                                                                                != 1919842760
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var62
                                                                                            )
                                                                                            != (1575768042 ^ var62)
                                                                                    );

                                                                                    int var82 = 1800951993 ^ var62;
                                                                                    throw new RuntimeException("double");
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var62
                                                                                            )
                                                                                            != 1156285849
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var62
                                                                                        )
                                                                                        == (697698691 ^ var62)) {
                                                                                        int var86 = 1218935305 ^ var62;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var62
                                                                                                )
                                                                                                == 663331610
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var62
                                                                                                )
                                                                                                == (863220900 ^ var62)) {
                                                                                            int var87 = 124767831
                                                                                                ^ var62;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            var62 = 464640580 ^ var62;
                                                                            break label544;
                                                                        }

                                                                        var62 = 1256965949 ^ var62;
                                                                        break label544;
                                                                    }

                                                                    var62 = 974952278 ^ var62;
                                                                    break label544;
                                                                }

                                                                var62 = m468(var62, 1312637279);
                                                                break label544;
                                                            }

                                                            var62 = m468(var62, 322273072);
                                                            break label544;
                                                        }

                                                        var62 = m468(var62, 2025606065);
                                                        break label544;
                                                    }

                                                    var62 = 1654119219 ^ var62;
                                                    break label544;
                                                }

                                                var62 = 1863315571 ^ var62;
                                                break label544;
                                            }

                                            var62 = 1008730259 ^ var62;
                                            break label544;
                                        }

                                        var62 = 1916033311 ^ var62;
                                        break label544;
                                    }

                                    var62 = 548624001 ^ var62;
                                    break label544;
                                }

                                var62 = m468(var62, 241517951);
                                break label544;
                            }

                            var62 = 1636420885 ^ var62;
                            break label544;
                        }

                        var62 = 75610629 ^ var62;
                        break label544;
                    }

                    var62 = m468(var62, 13514714);
                }

                UnsupportedEncodingException var35 = var79;
                UnsupportedEncodingException var59 = var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 59011890) {
                    var62 = 1746154278 ^ var62;
                    UnsupportedEncodingException var36 = var59;
                    var36.printStackTrace();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1126558209) {
                        var62 = 1081896036 ^ var62;
                        return (((byte)(1746456868 ^ var62)) != 0);
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1126558209) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != (1904568551 ^ var62));

                    int var85 = 979005628 ^ var62;
                    throw new IOException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 59011890) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != (971989895 ^ var62));

                int var84 = 49087200 ^ var62;
                throw new RuntimeException("double");
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1593409384) {
                var62 = 261294515 ^ var62;
                return (((byte)(72099423 ^ var62)) != 0);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1535880519) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1148806603 ^ var62)) {
                int var10000 = 1251466145 ^ var62;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1593409384
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (2091734841 ^ var62)) {
                    var10000 = 549263494 ^ var62;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    static {
        f659[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f659[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f659[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f659[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f659[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f659[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f659[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f659[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f659[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f659[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f659[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f659[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f659[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f659[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f659[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-6434773683823788120L).nextInt();
        f657 = -1005914824 ^ var3;
    }

    public static String hwlkafsxyp(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m459() {
        return new byte[]{
            93,
            125,
            73,
            39,
            33,
            12,
            5,
            40,
            85,
            73,
            60,
            40,
            57,
            11,
            10,
            59,
            39,
            54,
            46,
            46,
            81,
            21,
            25,
            37,
            2,
            62,
            98,
            45,
            96,
            53,
            8,
            78,
            61,
            33,
            99,
            104,
            38,
            84,
            113,
            10,
            26,
            97,
            66,
            59,
            97,
            30,
            63,
            79,
            26,
            34,
            36,
            54,
            120,
            77,
            15,
            120,
            35,
            41,
            2,
            58,
            42,
            17,
            32,
            29,
            120,
            22,
            84,
            82,
            19,
            5,
            28,
            1,
            81,
            82,
            29,
            34,
            35,
            113,
            56,
            33,
            119,
            43,
            59,
            22,
            126,
            2,
            10,
            45,
            79,
            108,
            106,
            16,
            118,
            48
        };
    }

    private static byte[] m460() {
        return new byte[]{-111, -78, 124, 120, 24, 89, 49, 104, 109, 20, 14, 116};
    }

    private static byte[] m461() {
        return new byte[]{
            -108,
            -69,
            127,
            86,
            25,
            86,
            48,
            110,
            100,
            31,
            5,
            114,
            1,
            90,
            62,
            106,
            23,
            39,
            25,
            123,
            103,
            72,
            33,
            103,
            55,
            107,
            83,
            118,
            89,
            112,
            48,
            2,
            9,
            123,
            83,
            43,
            17,
            12,
            71,
            85,
            34,
            48,
            119,
            43,
            80,
            91,
            6,
            28,
            34,
            105,
            16,
            108,
            72,
            9,
            56,
            51,
            21,
            114,
            58,
            107,
            31,
            81,
            17,
            75,
            65,
            67,
            108,
            1,
            39,
            16,
            44,
            64,
            102,
            10,
            43,
            110,
            27,
            45
        };
    }

    private static byte[] m462() {
        return new byte[]{-111, -79, 112, 118, 25, 72, 54, 104, 96, 11, 15, 98};
    }

    private static byte[] m463() {
        return new byte[]{
            -110,
            -79,
            120,
            56,
            17,
            75,
            52,
            125,
            108,
            13,
            13,
            116,
            8,
            78,
            58,
            124,
            22,
            101,
            23,
            124,
            96,
            85,
            40,
            59,
            50,
            113,
            83,
            116,
            89,
            114
        };
    }

    private static byte[] m464() {
        return new byte[]{-106, -70, 124, 126, 25, 95, 53, 110, 96, 25, 4, 113, 12, 9, 60, 36, 23, 44};
    }

    private static byte[] m465() {
        return new byte[]{-102, -73, 123, 48, 21, 22};
    }

    private static byte[] m466() {
        return new byte[]{
            -110,
            -73,
            122,
            73,
            18,
            71,
            51,
            113,
            97,
            21,
            13,
            122,
            10,
            18,
            57,
            114,
            17,
            114,
            26,
            115,
            96,
            84,
            42,
            115,
            49,
            100,
            84,
            116,
            84,
            107
        };
    }

    private static byte[] m467() {
        return new byte[]{-110, -75, 126, 118, 21, 65, 53, 109, 108, 8};
    }

    private static int m468(int par0, int par1) {
        return par1 ^ par0;
    }
}
