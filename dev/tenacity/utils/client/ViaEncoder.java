package dev.tenacity.utils.client;

import dev.tenacity.utils.client.ViaCompressionCodec;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

@Sharable
public class ViaEncoder extends MessageToMessageEncoder<ByteBuf> {
    private UserConnection f2187;
    private boolean f2188;
    private static int f2189;
    private transient int f2190;
    private static byte[] f2191 = m2205();
    private static String[] f2192 = new String[15];

    public ViaEncoder(UserConnection par0) {
        super();
        int var7 = 1478084772 ^ 1168431409;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 161370029:
                    var7 = 1167725724 ^ var7;
                case 992332261:
                    var7 = 2136627985 ^ 1863719781 ^ Integer.parseInt("1214989693");
                    this.f2190 = 1088469699 ^ f2189;
                    var7 = 1399626334 ^ var7;
                    var7 = 1859393101 ^ var7;
                    ViaEncoder var4 = this;
                    UserConnection var3 = par0;
                    var4.f2187 = var3;
                    var7 = 2105207497 ^ var7;
                    return;
                case 838075359:
                    break;
                case 1956948271:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    protected void encode(ChannelHandlerContext par0, ByteBuf par1, List<Object> par2) throws Exception {
        int var47 = 478089598 ^ 1527149152 ^ 1730667011;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 49547497) {
            label379: {
                label359: {
                    var47 = 2109460301 ^ var47;
                    ViaEncoder var4 = this;
                    UserConnection var10 = var4.f2187;
                    byte var11 = (byte)((var10.checkOutgoingPacket()) ? 1 : 0);
                    if (var11 == (1575308880 ^ var47)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -282430846) {
                            var47 = 1290946686 ^ var47;
                            Object var12 = null;
                            CancelEncoderException var13 = CancelEncoderException.generate((Throwable)var12);
                            throw var13;
                        }
                    } else {
                        label388: {
                            var47 = m2214(var47, 1522739979);
                            ViaEncoder var14 = this;
                            UserConnection var15 = var14.f2187;
                            byte var16 = (byte)((var15.shouldTransformPacket()) ? 1 : 0);
                            if (var16 == (119956827 ^ var47)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 959654616) {
                                    break label388;
                                }

                                var47 ^= 1533771658;
                                List var17 = par2;
                                ByteBuf var5 = par1;
                                ByteBuf var37 = var5.retain();
                                boolean var18 = var17.add(var37);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -496445814) {
                                    var47 = 249346818 ^ var47;
                                    return;
                                }
                            } else {
                                label381: {
                                    label331: {
                                        label382: {
                                            label329:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                    case 112457763:
                                                        var47 ^= 439908816;
                                                    case 1474679849:
                                                        ChannelHandlerContext var19 = par0;
                                                        ByteBufAllocator var20 = var19.alloc();
                                                        ByteBuf var21 = var20.buffer();
                                                        ByteBuf var38 = par1;
                                                        ByteBuf var22 = var21.writeBytes(var38);
                                                        ByteBuf var7 = var22;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -386866088) {
                                                            break label382;
                                                        }

                                                        var47 ^= 766766993;

                                                        label354: {
                                                            Throwable var58;
                                                            label322: {
                                                                label321: {
                                                                    label320: {
                                                                        label319: {
                                                                            label318: {
                                                                                label317: {
                                                                                    label316: {
                                                                                        try {
                                                                                            ViaEncoder var23 = this;
                                                                                            ChannelHandlerContext var39 = par0;
                                                                                            ByteBuf var6 = var7;
                                                                                            byte var24 = (byte)((var23.m2204(
                                                                                                var39, var6
                                                                                            )) ? 1 : 0);


                                                                                            byte var8 = var24;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var47
                                                                                                )
                                                                                                != -2056283951) {
                                                                                                break label331;
                                                                                            }

                                                                                            var47 ^= 560917496;
                                                                                            ViaEncoder var25 = this;
                                                                                            UserConnection var26 = var25.f2187;
                                                                                            ByteBuf var40 = var7;
                                                                                            Function var44 = CancelEncoderException::generate;
                                                                                            var26.transformOutgoing(
                                                                                                var40, var44
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var47
                                                                                                )
                                                                                                != -1910978800) {
                                                                                                break label381;
                                                                                            }

                                                                                            var47 ^= 503389916;
                                                                                            byte var27 = var8;
                                                                                            if (var27
                                                                                                != (264373822 ^ var47)) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var47
                                                                                                    )
                                                                                                    != 2114990576) {
                                                                                                    break label388;
                                                                                                }

                                                                                                var47 ^= 433385308;
                                                                                                ChannelHandlerContext var28 = par0;
                                                                                                ByteBuf var41 = var7;
                                                                                                ViaCompressionCodec.compress(
                                                                                                    var28, var41
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var47
                                                                                                    )
                                                                                                    != -1330164976) {
                                                                                                    break label359;
                                                                                                }

                                                                                                var47 ^= 1694583619;
                                                                                                break label316;
                                                                                            }
                                                                                        } catch (Throwable var52) {
                                                                                            var58 = var52;
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var47
                                                                                            )) {
                                                                                                case -2056283951:
                                                                                                    break label321;
                                                                                                case -1910978800:
                                                                                                    break label318;
                                                                                                case -1732439797:
                                                                                                    break label319;
                                                                                                case -1330164976:
                                                                                                    break label317;
                                                                                                case 2114990576:
                                                                                                    break label320;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        label315:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var47
                                                                                            )) {
                                                                                                case 243786714:
                                                                                                    var47 ^= 2094375967;
                                                                                                case 558779247:
                                                                                                    break label315;
                                                                                                case 1382980645:
                                                                                                    break;
                                                                                                case 1656233290:
                                                                                                default:
                                                                                                    break label331;
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    try {
                                                                                        List var29 = par2;
                                                                                        ByteBuf var42 = var7;
                                                                                        ByteBuf var43 = var42.retain();
                                                                                        boolean var30 = var29.add(var43);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var47
                                                                                            )
                                                                                            != -1732439797) {
                                                                                            break label381;
                                                                                        }

                                                                                        var47 ^= 1001865685;
                                                                                        break label354;
                                                                                    } catch (Throwable var51) {
                                                                                        var58 = var51;
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var47
                                                                                        )) {
                                                                                            case -2056283951:
                                                                                                break label321;
                                                                                            case -1910978800:
                                                                                                break label318;
                                                                                            case -1732439797:
                                                                                                break label319;
                                                                                            case -1330164976:
                                                                                                break;
                                                                                            case 2114990576:
                                                                                                break label320;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var47 ^= 1786145367;
                                                                                break label322;
                                                                            }

                                                                            var47 ^= 1839438807;
                                                                            break label322;
                                                                        }

                                                                        var47 ^= 259465492;
                                                                        break label322;
                                                                    }

                                                                    var47 ^= 1940030731;
                                                                    break label322;
                                                                }

                                                                var47 = m2214(var47, 1288532015);
                                                            }

                                                            Throwable var9;
                                                            while (true) {
                                                                try {
                                                                    Throwable var33 = var58;
                                                                    var9 = var33;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != -486270549) {
                                                                        break label379;
                                                                    }

                                                                    var47 ^= 52811792;
                                                                    break;
                                                                } catch (Throwable var50) {
                                                                    var58 = var50;
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                        case -486270549:
                                                                            var47 = m2214(var47, 0);
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }
                                                                }
                                                            }

                                                            ByteBuf var34 = var7;
                                                            boolean var35 = var34.release();
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -97855189) {
                                                                var47 = 182789550 ^ var47;
                                                                Throwable var36 = var9;
                                                                throw var36;
                                                            }
                                                            break label382;
                                                        }

                                                        ByteBuf var31 = var7;
                                                        boolean var32 = var31.release();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1158094754) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != 1158094754
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    != (108841224 ^ var47)
                                                            );

                                                            int var62 = 1745640830 ^ var47;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var47 ^= 978831350;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1749475309) {
                                                            break label382;
                                                        }

                                                        label270:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                case 247375668:
                                                                    var47 ^= 993827240;
                                                                    break label270;
                                                                case 466992517:
                                                                    break;
                                                                case 558039427:
                                                                default:
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                                != -2001194640
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != (1648948420 ^ var47)
                                                                    );

                                                                    int var60 = 1557681491 ^ var47;
                                                                    throw new RuntimeException("double");
                                                                case 1770136021:
                                                                    break label270;
                                                            }
                                                        }

                                                        label223: {
                                                            label222: {
                                                                label221: {
                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)
                                                                            != 251328178) {
                                                                            throw null;
                                                                        }
                                                                    } catch (IllegalAccessException var49) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                            case -1547201214:
                                                                                break label222;
                                                                            case 1314778450:
                                                                                break label221;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    try {
                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var48) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                            case -1547201214:
                                                                                break label222;
                                                                            case 1314778450:
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }
                                                                }

                                                                var47 = m2214(var47, 1514279215);
                                                                break label223;
                                                            }

                                                            var47 ^= 1207000621;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1672649688) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                    case 98217416:
                                                                        var47 = 1216611649 ^ var47;
                                                                        return;
                                                                    case 1154819331:
                                                                        break;
                                                                    case 1430240668:
                                                                    default:
                                                                        break label388;
                                                                    case 1491366479:
                                                                        return;
                                                                }
                                                            }
                                                        }
                                                    case 509016937:
                                                    default:
                                                        break label329;
                                                    case 1352120933:
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1672649688) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (757341652 ^ var47));

                                            int var61 = 86819752 ^ var47;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -97855189) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (243601257 ^ var47)) {
                                                int var65 = 85936636 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -386866088
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (180648343 ^ var47)) {
                                                    var65 = 1022044882 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -663925214
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (1628946374 ^ var47)) {
                                                        var65 = 1891409188 ^ var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1749475309
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                == (1419281637 ^ var47)) {
                                                            var65 = 244201004 ^ var47;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1547201214
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    == (970259826 ^ var47)) {
                                                                var65 = 298808599 ^ var47;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2056283951) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1861307422 ^ var47));

                                    int var64 = 1264211981 ^ var47;
                                    throw new RuntimeException("double");
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -496445814) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1447110360 ^ var47)) {
                                    int var70 = 260610484 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1732439797
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1106116710 ^ var47)) {
                                        var70 = 747105397 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1314778450
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1048652939 ^ var47)) {
                                            var70 = 1122061671 ^ var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1392249765
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (258228436 ^ var47)) {
                                                var70 = 1443593698 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1910978800
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1699933689 ^ var47)
                                                    )
                                                 {
                                                    var70 = 476793255 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1802695014
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (462145566 ^ var47)) {
                                                        var70 = 1176483132 ^ var47;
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

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -282430846) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (169445661 ^ var47)) {
                            int var76 = 449639206 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 959654616
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1367097188 ^ var47)) {
                                var76 = 1126549809 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 2114990576
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (550994880 ^ var47)) {
                                    var76 = 1185820203 ^ var47;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1330164976) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (576304867 ^ var47));

                int var63 = 827338383 ^ var47;
                throw new IOException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -486270549) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1336976462 ^ var47));

            int var59 = 1235275664 ^ var47;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 49547497) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (914236151 ^ var47));

            int var10000 = 1210152510 ^ var47;
            throw new IOException("double");
        }
    }

    private boolean m2204(ChannelHandlerContext par0, ByteBuf par1) throws InvocationTargetException {
        int var63;
        label158: {
            label157: {
                var63 = 1526959802 ^ 45163625 ^ 1730667011;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -190167423) {
                    var63 ^= 1982686420;
                    ViaEncoder var3 = this;
                    byte var10 = (byte)((var3.f2188) ? 1 : 0);
                    if (var10 != (1220029444 ^ var63)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1170300962) {
                            var63 = 1413625481 ^ var63;
                            return (((byte)(486152845 ^ var63)) != 0);
                        }
                    } else {
                        var63 = m2214(var63, 2014791620);
                        ChannelHandlerContext var12 = par0;
                        ChannelPipeline var13 = var12.pipeline();
                        List var14 = var13.names();
                        String var4 = odviwcrzfy(m2206(), var63);
                        int var15 = var14.indexOf(var4);
                        int var7 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -2055512575) {
                            break label157;
                        }

                        var63 = 188817809 ^ var63;
                        int var16 = var7;
                        byte var41 = (byte)(-1005472338 ^ var63);
                        if (var16 == var41) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -546155895) {
                                var63 = 437203042 ^ var63;
                                return (((byte)(568425011 ^ var63)) != 0);
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -405744536) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1926693570 ^ var63)) {
                                    int var79 = 57313336 ^ var63;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -546155895
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (711536723 ^ var63)) {
                                        var79 = 1494204885 ^ var63;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var63 = m2214(var63, 117481308);
                        ViaEncoder var17 = this;
                        byte var42 = (byte)(1022285068 ^ var63);
                        var17.f2188 = (var42 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -411654039) {
                            break label158;
                        }

                        var63 = 1755039650 ^ var63;
                        int var18 = var7;
                        ChannelHandlerContext var43 = par0;
                        ChannelPipeline var44 = var43.pipeline();
                        List var45 = var44.names();
                        String var5 = odviwcrzfy(m2213(), var63);
                        int var46 = var45.indexOf(var5);
                        if (var18 <= var46) {
                            var63 = m2214(var63, 1506040375);
                            return (((byte)(229722264 ^ var63)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1549232774) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1549232774) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1181747464 ^ var63));

                            int var76 = 1406577276 ^ var63;
                            throw new IllegalAccessException("double");
                        }

                        var63 = 1496903976 ^ var63;
                        ChannelHandlerContext var19 = par0;
                        ByteBuf var47 = par1;
                        ViaCompressionCodec.decompress(var19, var47);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1785666616) {
                            break label157;
                        }

                        var63 = 1697870111 ^ var63;
                        ChannelHandlerContext var20 = par0;
                        ChannelPipeline var21 = var20.pipeline();
                        String var48 = odviwcrzfy(m2212(), var63);
                        ChannelHandler var22 = var21.get(var48);
                        ChannelHandler var8 = var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1140102339) {
                            var63 = 823541381 ^ var63;
                            ChannelHandlerContext var23 = par0;
                            ChannelPipeline var24 = var23.pipeline();
                            String var49 = odviwcrzfy(m2207(), var63);
                            ChannelHandler var25 = var24.get(var49);
                            ChannelHandler var9 = var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -884645654) {
                                break label157;
                            }

                            var63 = 10581094 ^ var63;
                            ChannelHandlerContext var26 = par0;
                            ChannelPipeline var27 = var26.pipeline();
                            ChannelHandler var50 = var8;
                            ChannelPipeline var28 = var27.remove(var50);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -833698854) {
                                var63 = 1544674232 ^ var63;
                                ChannelHandlerContext var29 = par0;
                                ChannelPipeline var30 = var29.pipeline();
                                ChannelHandler var51 = var9;
                                ChannelPipeline var31 = var30.remove(var51);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 784342552) {
                                    var63 = 816007079 ^ var63;
                                    ChannelHandlerContext var32 = par0;
                                    ChannelPipeline var33 = var32.pipeline();
                                    String var52 = odviwcrzfy(m2210(), var63);
                                    String var54 = odviwcrzfy(m2211(), var63);
                                    ChannelHandler var6 = var8;
                                    ChannelPipeline var34 = var33.addAfter(var52, var54, var6);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -1411767519) {
                                        var63 = 1726686215 ^ var63;
                                        ChannelHandlerContext var35 = par0;
                                        ChannelPipeline var36 = var35.pipeline();
                                        String var53 = odviwcrzfy(m2208(), var63);
                                        String var55 = odviwcrzfy(m2209(), var63);
                                        ChannelHandler var56 = var9;
                                        ChannelPipeline var37 = var36.addAfter(var53, var55, var56);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -1669135590) {
                                            var63 = 1331282469 ^ var63;
                                            return (((byte)(482976327 ^ var63)) != 0);
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1669135590) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1388393620 ^ var63));

                                        int var75 = 1280072502 ^ var63;
                                        throw new IllegalAccessException("double");
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1411767519) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1991687636 ^ var63));

                                    int var74 = 871207397 ^ var63;
                                    throw new IllegalAccessException("double");
                                }
                                break label158;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -431156688) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1044355733 ^ var63)) {
                        int var10000 = 1958690164 ^ var63;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1140102339
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (37063597 ^ var63)) {
                            var10000 = 1013780982 ^ var63;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -833698854
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (2144952247 ^ var63)) {
                                var10000 = 1091640341 ^ var63;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1170300962
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1347945581 ^ var63)) {
                                    var10000 = 1863510210 ^ var63;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -190167423
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1168072604 ^ var63)) {
                                        var10000 = 953160147 ^ var63;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1785666616) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (5700047 ^ var63)) {
                    int var81 = 2096348467 ^ var63;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -884645654
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1275715743 ^ var63)) {
                        var81 = 1947319520 ^ var63;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -2055512575
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1409058958 ^ var63)) {
                            var81 = 1795883155 ^ var63;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -411654039) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1100716539 ^ var63)) {
                int var77 = 168828035 ^ var63;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 784342552
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1258598952 ^ var63)) {
                    var77 = 688389028 ^ var63;
                    throw new IOException("double");
                }
            }
        }
    }

    public void exceptionCaught(ChannelHandlerContext par0, Throwable par1) throws Exception {
        int var11 = 1920203248 ^ 1991605811 ^ 1730667011;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 520826371) {
            var11 ^= 2059706351;
            Throwable var3 = par1;
            Class<CancelCodecException> var4 = CancelCodecException.class;
            byte var6 = (byte)((PipelineUtil.containsCause(var3, var4)) ? 1 : 0);
            if (var6 == (421919279 ^ var11)) {
                label45:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                        case 12160414:
                            var11 ^= 1077392206;
                        case 739776687:
                            ViaEncoder var7 = this;
                            ChannelHandlerContext var8 = par0;
                            Throwable var5 = par1;
                            var7.exceptionCaught(var8, var5);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -929936630) {
                                var11 = 671045803 ^ var11;
                                return;
                            }
                        case 1306047469:
                        default:
                            break label45;
                        case 1555613452:
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 172602347) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1055776178 ^ var11)) {
                        int var15 = 1014695258 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -929936630
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1039546565 ^ var11)) {
                            var15 = 814405925 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -144142765
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (41747617 ^ var11)) {
                                var15 = 811745736 ^ var11;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -919613064) {
                var11 = 2020396114 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 520826371) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1817889523 ^ var11)) {
                int var10000 = 234612370 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -919613064
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (428130774 ^ var11)) {
                    var10000 = 193236442 ^ var11;
                    throw new IOException("double");
                }
            }
        }
    }

    static {
        f2192[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2192[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2192[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2192[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2192[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2192[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2192[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2192[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2192[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2192[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2192[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2192[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2192[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2192[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2192[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(9179341675335420909L).nextInt();
        f2189 = -1000958647 ^ var3;
    }

    public static String odviwcrzfy(byte[] par0, int par1) {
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
            byte[] var28 = f2191;
            int var31 = var9;
            byte[] var34 = f2191;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2205() {
        return new byte[]{
            49,
            11,
            100,
            117,
            110,
            5,
            75,
            65,
            114,
            98,
            75,
            31,
            1,
            99,
            48,
            43,
            95,
            16,
            21,
            49,
            99,
            112,
            71,
            2,
            56,
            107,
            109,
            54,
            29,
            114,
            35,
            50,
            3,
            110,
            52,
            22,
            60
        };
    }

    private static byte[] m2206() {
        return new byte[]{-9, -59, 82, 46, 94, 88, 124, 25, 64, 42, 122, 91, 57, 54, 2, 111, 106, 81};
    }

    private static byte[] m2207() {
        return new byte[]{
            -2, -63, 84, 51, 94, 95, 121, 16, 64, 118, 122, 78, 49, 54, 0, 123, 109, 79, 39, 108, 82, 32, 119, 64
        };
    }

    private static byte[] m2208() {
        return new byte[]{-2, -64, 84, 32, 87, 87, 123, 21, 74, 58, 122, 70, 49, 34, 9, 110, 111, 66, 45, 117, 82, 55};
    }

    private static byte[] m2209() {
        return new byte[]{
            -2, -64, 84, 50, 87, 91, 123, 23, 74, 120, 122, 79, 49, 55, 9, 127, 111, 72, 45, 98, 82, 33, 119, 65
        };
    }

    private static byte[] m2210() {
        return new byte[]{-9, -51, 83, 36, 89, 90, 115, 20, 70, 42, 114, 90, 51, 49, 0, 96, 103, 87};
    }

    private static byte[] m2211() {
        return new byte[]{
            -9, -51, 83, 49, 89, 92, 115, 24, 70, 119, 114, 77, 51, 58, 0, 112, 103, 75, 45, 108, 84, 39, 112, 64
        };
    }

    private static byte[] m2212() {
        return new byte[]{
            -2, -61, 81, 48, 95, 94, 126, 21, 64, 119, 122, 77, 52, 62, 1, 122, 106, 74, 39, 109, 82, 34, 114, 67
        };
    }

    private static byte[] m2213() {
        return new byte[]{
            -2, -64, 85, 53, 87, 89, 115, 22, 65, 118, 122, 78, 48, 59, 9, 125, 103, 73, 38, 108, 82, 33, 118, 70
        };
    }

    private static int m2214(int par0, int par1) {
        return par0 ^ par1;
    }
}
