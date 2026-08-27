package dev.tenacity.utils.client;

import dev.tenacity.utils.client.ViaCompressionCodec;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

@Sharable
public class ViaDecoder extends MessageToMessageDecoder<ByteBuf> {
    private UserConnection f892;
    private boolean f893;
    private boolean f894;
    private static int f895;
    private transient int f896;
    private static String f897 = ByteBuffer.wrap(m744()).asCharBuffer().toString();
    private static String[] f898 = new String[15];

    public ViaDecoder(UserConnection par0) {
        super();
        int var7 = 1117645951 ^ 1487209793;
        
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 47077840:
                    var7 = 157558252 ^ var7;
                case 30390331:
                    var7 = 75449397 ^ 1939200669 ^ Integer.parseInt("1689670266");
                    this.f896 = 15609153 ^ f895;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 92528522:
                                var7 ^= 1139015109;
                                break label25;
                            case 904471853:
                                break;
                            case 1435216484:
                            default:
                                throw new IllegalAccessException();
                            case 1892532483:
                                break label25;
                        }
                    }
                case 205076940:
                default:
                    throw new IllegalAccessException();
                case 1826196790:
            }
        }

        var7 = 1653266461 ^ var7;
        ViaDecoder var4 = this;
        UserConnection var3 = par0;
        var4.f892 = var3;
        var7 = 756103709 ^ var7;
    }

    public UserConnection getInfo() {
        int var5 = 13908606 ^ 793220316 ^ 652216861;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1268590072) {
            var5 = 237392852 ^ var5;
            ViaDecoder var1 = this;
            return var1.f892;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1268590072) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1688712792 ^ var5)) {
                int var10000 = 254833789 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 984595288
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (821421600 ^ var5)) {
                    var10000 = 496442192 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    protected void decode(ChannelHandlerContext par0, ByteBuf par1, List<Object> par2) throws Exception {
        ByteBuf var7;
        Throwable var9;
        int var64;
        label384: {
            label420: {
                label421: {
                    label422: {
                        label423: {
                            label379: {
                                label378: {
                                    var64 = 1827437729 ^ 2045404114 ^ 652216861;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1624200335) {
                                        var64 ^= 1193832501;
                                        ViaDecoder var4 = this;
                                        byte var10 = (byte)((var4.f894) ? 1 : 0);
                                        if (var10 == (1959683419 ^ var64)) {
                                            var64 = m745(var64, 1718743638);
                                            ViaDecoder var11 = this;
                                            UserConnection var12 = var11.f892;
                                            byte var13 = (byte)((var12.checkIncomingPacket()) ? 1 : 0);
                                            if (var13 == (314545933 ^ var64)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1778599832) {
                                                    var64 = 216142222 ^ var64;
                                                    Object var14 = null;
                                                    CancelDecoderException var15 = CancelDecoderException.generate(
                                                        (Throwable)var14
                                                    );
                                                    throw var15;
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1778599832) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (464957366 ^ var64)
                                                );

                                                int var99 = 1287010141 ^ var64;
                                                throw new RuntimeException("double");
                                            }

                                            var64 = m745(var64, 632703535);
                                            ViaDecoder var16 = this;
                                            UserConnection var17 = var16.f892;
                                            byte var18 = (byte)((var17.shouldTransformPacket()) ? 1 : 0);
                                            if (var18 == (923393314 ^ var64)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1202788079) {
                                                    var64 = 1767222453 ^ var64;
                                                    List var38 = par2;
                                                    ByteBuf var49 = par1;
                                                    ByteBuf var50 = var49.retain();
                                                    boolean var39 = var38.add(var50);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -219968326) {
                                                        var64 = 1652252797 ^ var64;
                                                        return;
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -219968326) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            == (1213693274 ^ var64)) {
                                                            int var96 = 650440146 ^ var64;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1092031032
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    == (932985340 ^ var64)) {
                                                                var96 = 1700333242 ^ var64;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == 1691627202
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == (1410398666 ^ var64)) {
                                                                    var96 = 1155699730 ^ var64;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1202788079) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (532864731 ^ var64)
                                                );

                                                int var95 = 1397476715 ^ var64;
                                                throw new IOException("double");
                                            }

                                            var64 = m745(var64, 498033094);
                                            ChannelHandlerContext var19 = par0;
                                            ByteBufAllocator var20 = var19.alloc();
                                            ByteBuf var21 = var20.buffer();
                                            ByteBuf var5 = par1;
                                            ByteBuf var22 = var21.writeBytes(var5);
                                            var7 = var22;
                                            label328:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1429595937) {
                                                var64 ^= 1509244355;

                                                label370: {
                                                    Throwable var77;
                                                    label369: {
                                                        label368: {
                                                            label367: {
                                                                label366: {
                                                                    label365: {
                                                                        label364: {
                                                                            label363: {
                                                                                label362: {
                                                                                    try {
                                                                                        ViaDecoder var23 = this;
                                                                                        ChannelHandlerContext var43 = par0;
                                                                                        ByteBuf var6 = var7;
                                                                                        byte var24 = (byte)((var23.m735(
                                                                                            var43, var6
                                                                                        )) ? 1 : 0);


                                                                                        byte var8 = var24;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var64
                                                                                            )
                                                                                            != -1701050053) {
                                                                                            break label378;
                                                                                        }

                                                                                        var64 ^= 2058278179;
                                                                                        ViaDecoder var25 = this;
                                                                                        UserConnection var26 = var25.f892;
                                                                                        ByteBuf var44 = var7;
                                                                                        Function var54 = CancelDecoderException::generate;
                                                                                        var26.transformIncoming(
                                                                                            var44, var54
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var64
                                                                                            )
                                                                                            != 1340776480) {
                                                                                            break label379;
                                                                                        }

                                                                                        var64 ^= 1942776032;
                                                                                        byte var27 = var8;
                                                                                        if (var27
                                                                                            != (2050047204 ^ var64)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var64
                                                                                                )
                                                                                                != -779491549) {
                                                                                                break label422;
                                                                                            }

                                                                                            var64 ^= 1259883821;
                                                                                            ChannelHandlerContext var28 = par0;
                                                                                            ByteBuf var45 = var7;
                                                                                            ViaCompressionCodec.compress(var28, var45);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var64
                                                                                                )
                                                                                                != -1991537079) {
                                                                                                break label328;
                                                                                            }

                                                                                            var64 ^= 1805591529;
                                                                                            ViaDecoder var29 = this;
                                                                                            byte var46 = (byte)(
                                                                                                1521898017 ^ var64
                                                                                            );
                                                                                            var29.f894 = (var46 != 0);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var64
                                                                                                )
                                                                                                != -709717758) {
                                                                                                break label421;
                                                                                            }

                                                                                            var64 ^= 1568405820;
                                                                                            break label362;
                                                                                        }
                                                                                    } catch (Throwable var62) {
                                                                                        var77 = var62;
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var64
                                                                                        )) {
                                                                                            case -1991537079:
                                                                                                break label365;
                                                                                            case -1701050053:
                                                                                                break label364;
                                                                                            case -779491549:
                                                                                                break label363;
                                                                                            case -709717758:
                                                                                                break label366;
                                                                                            case 1047353568:
                                                                                                break label367;
                                                                                            case 1340776480:
                                                                                                break label368;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    var64 = m745(var64, 2113705976);
                                                                                }

                                                                                try {
                                                                                    List var30 = par2;
                                                                                    ByteBuf var47 = var7;
                                                                                    ByteBuf var48 = var47.retain();
                                                                                    boolean var31 = var30.add(var48);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var64
                                                                                        )
                                                                                        != 1047353568) {
                                                                                        break label423;
                                                                                    }

                                                                                    var64 ^= 124431338;
                                                                                    break label370;
                                                                                } catch (Throwable var61) {
                                                                                    var77 = var61;
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var64
                                                                                    )) {
                                                                                        case -1991537079:
                                                                                            break label365;
                                                                                        case -1701050053:
                                                                                            break label364;
                                                                                        case -779491549:
                                                                                            break;
                                                                                        case -709717758:
                                                                                            break label366;
                                                                                        case 1047353568:
                                                                                            break label367;
                                                                                        case 1340776480:
                                                                                            break label368;
                                                                                        default:
                                                                                            throw new IOException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }
                                                                            }

                                                                            var64 ^= 931322980;
                                                                            break label369;
                                                                        }

                                                                        var64 = m745(var64, 1054892455);
                                                                        break label369;
                                                                    }

                                                                    var64 ^= 2090504521;
                                                                    break label369;
                                                                }

                                                                var64 ^= 386249376;
                                                                break label369;
                                                            }

                                                            var64 ^= 1249790876;
                                                            break label369;
                                                        }

                                                        var64 ^= 1146008708;
                                                    }

                                                    while (true) {
                                                        try {
                                                            Throwable var32 = var77;
                                                            var9 = var32;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1839137794) {
                                                                var64 ^= 1650060504;
                                                                break label384;
                                                            }
                                                            break label420;
                                                        } catch (Throwable var60) {
                                                            var77 = var60;
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                                case 1839137794:
                                                                    var64 ^= 0;
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }
                                                    }
                                                }

                                                ByteBuf var36 = var7;
                                                boolean var37 = var36.release();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 87558064) {
                                                    var64 ^= 796529652;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 2129172497) {
                                                        var64 = m745(var64, 405724381);

                                                        label282: {
                                                            label281: {
                                                                label439: {
                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)
                                                                            != 208164147) {
                                                                            throw null;
                                                                        }
                                                                    } catch (IOException var59) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                                            case -1080131847:
                                                                                break label281;
                                                                            case 1461277880:
                                                                                break label439;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    try {
                                                                        throw new IOException();
                                                                    } catch (IOException var58) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                                            case -1080131847:
                                                                                break label281;
                                                                            case 1461277880:
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }
                                                                }

                                                                var64 = 897021265 ^ var64;
                                                                break label282;
                                                            }

                                                            var64 = 141004825 ^ var64;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -56426959) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                                    case 187647515:
                                                                        var64 = 1045286483 ^ var64;
                                                                        return;
                                                                    case 197122383:
                                                                        return;
                                                                    case 539534566:
                                                                        break;
                                                                    case 646086683:
                                                                    default:
                                                                        break label420;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 87558064) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                        == (2108977105 ^ var64)) {
                                                        int var79 = 912002633 ^ var64;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 2129172497
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                == (1399794369 ^ var64)) {
                                                            var79 = 443511709 ^ var64;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -516386991
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    == (516526439 ^ var64)) {
                                                                var79 = 1574634918 ^ var64;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == -56426959
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == (1497138207 ^ var64)) {
                                                                    var79 = 1401448885 ^ var64;
                                                                    throw new IOException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1991537079) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (775956336 ^ var64)) {
                                                    int var88 = 583643267 ^ var64;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1080131847
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            == (1852045060 ^ var64)) {
                                                        var88 = 1801468366 ^ var64;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1429595937
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                == (953812875 ^ var64)) {
                                                            var88 = 75455868 ^ var64;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1502401829) {
                                            var64 = 668992091 ^ var64;
                                            ViaDecoder var40 = this;
                                            byte var51 = (byte)(1395549952 ^ var64);
                                            var40.f894 = (var51 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1720502270) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1461277880) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                        == (1202935815 ^ var64)) {
                                                        int var75 = 273720841 ^ var64;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1720502270
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                == (1408636264 ^ var64)) {
                                                            var75 = 1653322965 ^ var64;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var64 = 1303501186 ^ var64;
                                            List var41 = par2;
                                            ByteBuf var52 = par1;
                                            ByteBuf var53 = var52.retain();
                                            boolean var42 = var41.add(var53);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -184683504) {
                                                var64 = 155362107 ^ var64;
                                                return;
                                            }
                                            break label378;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1502401829) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (66840414 ^ var64)) {
                                            int var10000 = 1951916644 ^ var64;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1624200335
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1719474056 ^ var64)) {
                                                var10000 = 1513806048 ^ var64;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -184683504) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (436807390 ^ var64)) {
                                        int var93 = 37190525 ^ var64;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1701050053
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (603197766 ^ var64)) {
                                            var93 = 1800834497 ^ var64;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1340776480) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (885686414 ^ var64));

                            int var92 = 1636449569 ^ var64;
                            throw new IOException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1047353568) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1437008767 ^ var64));

                        int var86 = 621118061 ^ var64;
                        throw new RuntimeException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -779491549) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (598097854 ^ var64));

                    int var91 = 355876000 ^ var64;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -709717758) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (168798794 ^ var64));

                int var87 = 1088903517 ^ var64;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 248286376) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1850589552 ^ var64)) {
                    int var83 = 1068916217 ^ var64;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -219401192
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (907722846 ^ var64)) {
                        var83 = 725807219 ^ var64;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1839137794
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1818608316 ^ var64)) {
                            var83 = 1870792294 ^ var64;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        ByteBuf var33 = var7;
        boolean var34 = var33.release();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 2135974593) {
            var64 = 1668319616 ^ var64;
            Throwable var35 = var9;
            throw var35;
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 2135974593) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1230801921 ^ var64));

        int var78 = 956328786 ^ var64;
        throw new IOException("double");
    }

    private boolean m735(ChannelHandlerContext par0, ByteBuf par1) throws InvocationTargetException {
        int var61;
        label162: {
            label167: {
                var61 = 2077680160 ^ 615412863 ^ 652216861;
                label151:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -859512301) {
                    var61 ^= 1217589336;
                    ViaDecoder var3 = this;
                    byte var10 = (byte)((var3.f893) ? 1 : 0);
                    if (var10 != (822766618 ^ var61)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -2007801647) {
                            var61 = 343286109 ^ var61;
                            return (((byte)(628903239 ^ var61)) != 0);
                        }
                        break label167;
                    }

                    label158:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                            case 212096564:
                                break;
                            case 251920504:
                                var61 ^= 1610584626;
                                break label158;
                            case 1102320037:
                            default:
                                break label151;
                            case 1389437042:
                                break label158;
                        }
                    }

                    ChannelHandlerContext var12 = par0;
                    ChannelPipeline var13 = var12.pipeline();
                    List var14 = var13.names();
                    String var4 = nfpeicrtfc(m740(), var61);
                    int var15 = var14.indexOf(var4);
                    int var7 = var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 2008019267) {
                        var61 ^= 2044353391;
                        int var16 = var7;
                        byte var41 = (byte)(-388998472 ^ var61);
                        if (var16 == var41) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1182979528) {
                                var61 = 321821031 ^ var61;
                                return (((byte)(67189792 ^ var61)) != 0);
                            }
                            break label167;
                        }

                        var61 ^= 1759861169;
                        ViaDecoder var17 = this;
                        byte var42 = (byte)(2144009463 ^ var61);
                        var17.f893 = (var42 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -27793485) {
                            var61 ^= 112107722;
                            int var18 = var7;
                            ChannelHandlerContext var43 = par0;
                            ChannelPipeline var44 = var43.pipeline();
                            List var45 = var44.names();
                            String var5 = nfpeicrtfc(m736(), var61);
                            int var46 = var45.indexOf(var5);
                            if (var18 <= var46) {
                                var61 = m745(var61, 434155447);
                                return (((byte)(1619325835 ^ var61)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -886906397) {
                                break label167;
                            }

                            var61 ^= 1295462910;
                            ChannelHandlerContext var19 = par0;
                            ByteBuf var47 = par1;
                            ViaCompressionCodec.decompress(var19, var47);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1566872047) {
                                break label167;
                            }

                            var61 ^= 1684342486;
                            ChannelHandlerContext var20 = par0;
                            ChannelPipeline var21 = var20.pipeline();
                            String var48 = nfpeicrtfc(m739(), var61);
                            ChannelHandler var22 = var21.get(var48);
                            ChannelHandler var8 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -2118952798) {
                                break label167;
                            }

                            var61 = 2092346960 ^ var61;
                            ChannelHandlerContext var23 = par0;
                            ChannelPipeline var24 = var23.pipeline();
                            String var49 = nfpeicrtfc(m741(), var61);
                            ChannelHandler var25 = var24.get(var49);
                            ChannelHandler var9 = var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1678125601) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1678125601) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (1797664201 ^ var61));

                                int var74 = 1506621673 ^ var61;
                                throw new RuntimeException("double");
                            }

                            var61 = 1581022000 ^ var61;
                            ChannelHandlerContext var26 = par0;
                            ChannelPipeline var27 = var26.pipeline();
                            ChannelHandler var50 = var8;
                            ChannelPipeline var28 = var27.remove(var50);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1780091997) {
                                break label162;
                            }

                            var61 = 1756300873 ^ var61;
                            ChannelHandlerContext var29 = par0;
                            ChannelPipeline var30 = var29.pipeline();
                            ChannelHandler var51 = var9;
                            ChannelPipeline var31 = var30.remove(var51);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -794967576) {
                                break label167;
                            }

                            var61 = 628166751 ^ var61;
                            ChannelHandlerContext var32 = par0;
                            ChannelPipeline var33 = var32.pipeline();
                            String var52 = nfpeicrtfc(m742(), var61);
                            String var54 = nfpeicrtfc(m743(), var61);
                            ChannelHandler var6 = var8;
                            ChannelPipeline var34 = var33.addAfter(var52, var54, var6);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -82492655) {
                                break label162;
                            }

                            var61 = 1994031486 ^ var61;
                            ChannelHandlerContext var35 = par0;
                            ChannelPipeline var36 = var35.pipeline();
                            String var53 = nfpeicrtfc(m737(), var61);
                            String var55 = nfpeicrtfc(m738(), var61);
                            ChannelHandler var56 = var9;
                            ChannelPipeline var37 = var36.addAfter(var53, var55, var56);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1304512738) {
                                var61 = 1600791167 ^ var61;
                                return (((byte)(382864226 ^ var61)) != 0);
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 2008019267) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (812929095 ^ var61)) {
                            int var67 = 1336662043 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 69704795
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (507424789 ^ var61)) {
                                var67 = 702616252 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1304512738
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1798690474 ^ var61)) {
                                    var67 = 237371643 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -27793485
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1167285749 ^ var61)) {
                                        var67 = 329000083 ^ var61;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -859512301) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (885153574 ^ var61)) {
                        int var10000 = 1517180884 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 537518336
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1976423699 ^ var61)) {
                            var10000 = 633010906 ^ var61;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 736258617) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (997356351 ^ var61)) {
                    int var75 = 1054593869 ^ var61;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -2007801647
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1364095445 ^ var61)) {
                        var75 = 440270837 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1566872047
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (779732541 ^ var61)) {
                            var75 = 852415420 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -2118952798
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1986274808 ^ var61)) {
                                var75 = 464476249 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -886906397
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (966417462 ^ var61)) {
                                    var75 = 1301990764 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1182979528
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1409128792 ^ var61)) {
                                        var75 = 814994285 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -794967576
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (424366050 ^ var61)) {
                                            var75 = 1636063394 ^ var61;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -82492655) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1392969103 ^ var61)) {
                int var71 = 1089119532 ^ var61;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1780091997
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (291850725 ^ var61)) {
                    var71 = 340912206 ^ var61;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1232053480
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1892331640 ^ var61)) {
                        var71 = 8469887 ^ var61;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public void exceptionCaught(ChannelHandlerContext par0, Throwable par1) throws Exception {
        int var11 = 1417198853 ^ 930256429 ^ 652216861;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 793840042) {
            var11 ^= 1901257459;
            Throwable var3 = par1;
            Class<CancelCodecException> var4 = CancelCodecException.class;
            byte var6 = (byte)((PipelineUtil.containsCause(var3, var4)) ? 1 : 0);
            if (var6 == (884523974 ^ var11)) {
                var11 = m745(var11, 484208697);
                ViaDecoder var7 = this;
                ChannelHandlerContext var8 = par0;
                Throwable var5 = par1;
                var7.exceptionCaught(var8, var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1126539257) {
                    var11 = 916922140 ^ var11;
                    return;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -245513887) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (103155285 ^ var11)) {
                        int var17 = 1648170352 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1126539257
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (359556394 ^ var11)) {
                            var17 = 555019160 ^ var11;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1513742799) {
                var11 = 177437674 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -165845224) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (756749737 ^ var11)) {
                int var10000 = 1492781317 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1513742799
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1578146025 ^ var11)) {
                    var10000 = 2131021751 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 793840042
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1265277102 ^ var11)) {
                        var10000 = 99278605 ^ var11;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f898[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f898[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f898[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f898[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f898[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f898[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f898[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f898[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f898[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f898[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f898[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f898[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f898[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f898[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f898[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(6520622285157276849L).nextInt();
        f895 = 556132060 ^ var3;
    }

    public static String nfpeicrtfc(byte[] par0, int par1) {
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
        String var29 = f897;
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

    private static byte[] m736() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 0};
    }

    private static byte[] m737() {
        return new byte[]{0, 0, 0, 10, 0, 0, 0, 11};
    }

    private static byte[] m738() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 21};
    }

    private static byte[] m739() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 32};
    }

    private static byte[] m740() {
        return new byte[]{0, 0, 0, 10, 0, 0, 0, 43};
    }

    private static byte[] m741() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 53};
    }

    private static byte[] m742() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 64};
    }

    private static byte[] m743() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 72};
    }

    private static byte[] m744() {
        return new byte[]{
            50,
            70,
            51,
            95,
            54,
            83,
            48,
            30,
            52,
            92,
            50,
            85,
            51,
            85,
            54,
            93,
            48,
            87,
            52,
            93,
            50,
            66,
            49,
            86,
            51,
            83,
            56,
            83,
            53,
            86,
            49,
            91,
            49,
            66,
            51,
            68,
            56,
            85,
            53,
            74,
            49,
            69,
            49,
            68,
            51,
            95,
            56,
            81,
            53,
            20,
            49,
            82,
            49,
            87,
            51,
            85,
            56,
            95,
            53,
            93,
            49,
            83,
            49,
            64,
            49,
            69,
            52,
            92,
            55,
            85,
            51,
            27,
            51,
            83,
            49,
            93,
            52,
            86,
            55,
            91,
            51,
            82,
            51,
            83,
            49,
            65,
            49,
            92,
            54,
            84,
            54,
            82,
            53,
            94,
            52,
            89,
            49,
            72,
            54,
            67,
            54,
            84,
            53,
            66,
            52,
            71,
            55,
            66,
            54,
            95,
            51,
            87,
            54,
            28,
            50,
            83,
            52,
            83,
            54,
            80,
            54,
            89,
            49,
            86,
            55,
            81,
            54,
            68,
            49,
            83,
            54,
            92,
            52,
            94,
            48,
            66,
            52,
            64,
            49,
            85,
            54,
            64,
            52,
            64,
            49,
            70,
            54,
            90,
            52,
            82,
            48,
            31,
            52,
            87,
            49,
            94,
            54,
            80,
            52,
            92,
            48,
            86,
            52,
            87,
            49,
            66
        };
    }

    private static int m745(int par0, int par1) {
        return par1 ^ par0;
    }
}
