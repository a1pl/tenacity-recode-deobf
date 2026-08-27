package dev.tenacity.utils.client;

import com.viaversion.viaversion.util.PipelineUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.MessageToMessageDecoder;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ViaCompressionCodec {
    public static final String HANDLER_DECODER_NAME = "via-decoder";
    public static final String HANDLER_ENCODER_NAME = "via-encoder";
    private static int f784;
    private transient int f785;
    private static String[] f786 = new String[17];

    public ViaCompressionCodec() {
        super();
        int var4 = 1760435591 ^ 737049369;
        
        
        var4 = 877799831 ^ var4;
        var4 = 268157493 ^ 13645059 ^ Integer.parseInt("2021242943");
        this.f785 = 1826510413 ^ f784;
        var4 = 1638685322 ^ var4;
    }

    public static void decompress(ChannelHandlerContext par0, ByteBuf par1) throws InvocationTargetException {
        int var43;
        label269: {
            label243: {
                label254: {
                    var43 = 1857084224 ^ 1424178246 ^ 1331477210;
                    label229:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1468338461) {
                        var43 = 1409099932 ^ var43;
                        ChannelHandlerContext var2 = par0;
                        ChannelPipeline var8 = var2.pipeline();
                        String var3 = ddxqqmuuhm(m586(), m585(), var43);
                        ChannelHandler var9 = var8.get(var3);
                        ChannelHandler var5 = var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 932424193) {
                            break label254;
                        }

                        var43 ^= 884096489;
                        ChannelHandler var10 = var5;
                        byte var11 = (byte)((var10 instanceof MessageToMessageDecoder) ? 1 : 0);
                        ByteBuf var29;
                        if (var11 != (306202793 ^ var43)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1845344952) {
                                break label269;
                            }

                            var43 ^= 717733542;
                            ChannelHandler var12 = var5;
                            MessageToMessageDecoder var13 = (MessageToMessageDecoder)var12;
                            ChannelHandlerContext var30 = par0;
                            ByteBuf var4 = par1;
                            List var14 = PipelineUtil.callDecode(var13, var30, var4);
                            byte var31 = (byte)(948434447 ^ var43);
                            Object var15 = var14.get(var31);
                            var29 = (ByteBuf)var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1002459015) {
                                break label269;
                            }

                            var43 = m588(var43, 219825448);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 132234886) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var40) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                    case -1393714887:
                                        var43 = m588(var43, 1036934518);
                                        break;
                                    case -188914728:
                                        var43 = 381960746 ^ var43;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1117745800) {
                                break label269;
                            }

                            label202:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                    case 2266607:
                                        var43 ^= 1666651090;
                                        break label202;
                                    case 1581464235:
                                        break;
                                    case 1984343433:
                                        break label202;
                                    case 2083959249:
                                    default:
                                        break label243;
                                }
                            }
                        } else {
                            label237:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                    case 56401543:
                                        var43 ^= 1460676322;
                                        break label237;
                                    case 1723458960:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1065921571) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (24477401 ^ var43));

                                        int var10000 = 26179685 ^ var43;
                                        throw new RuntimeException("double");
                                    case 1873489613:
                                        break label237;
                                    case 1992621216:
                                }
                            }

                            ChannelHandler var25 = var5;
                            ByteToMessageDecoder var26 = (ByteToMessageDecoder)var25;
                            ChannelHandlerContext var33 = par0;
                            ByteBuf var35 = par1;
                            List var27 = PipelineUtil.callDecode(var26, var33, var35);
                            byte var34 = (byte)(1162899019 ^ var43);
                            Object var28 = var27.get(var34);
                            var29 = (ByteBuf)var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 713257562) {
                                break label254;
                            }

                            var43 ^= 777294792;
                        }

                        ByteBuf var6 = var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1479011355) {
                            break label243;
                        }

                        var43 = 990122250 ^ var43;

                        try {
                            ByteBuf var16 = par1;
                            ByteBuf var17 = var16.clear();
                            ByteBuf var32 = var6;
                            ByteBuf var18 = var17.writeBytes(var32);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -2146999222) {
                                break label229;
                            }

                            var43 ^= 74631291;
                        } catch (Throwable var42) {
                            Throwable var48 = var42;
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                case -2146999222:
                                    var43 = m588(var43, 2100946419);

                                    while (true) {
                                        Throwable var7;
                                        try {
                                            Throwable var19 = var48;
                                            var7 = var19;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1774734289) {
                                                break label229;
                                            }

                                            var43 ^= 171121613;
                                        } catch (Throwable var41) {
                                            var48 = var41;
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                                case 1774734289:
                                                    var43 = m588(var43, 0);
                                                    continue;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }
                                        }

                                        ByteBuf var20 = var6;
                                        boolean var21 = var20.release();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 944805305) {
                                            var43 = 1488211321 ^ var43;
                                            Throwable var22 = var7;
                                            throw var22;
                                        }
                                        break label229;
                                    }
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        ByteBuf var23 = var6;
                        boolean var24 = var23.release();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1550768238) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1550768238) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (275869871 ^ var43)) {
                                    int var53 = 443266826 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 600217929
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1980515966 ^ var43)) {
                                        var53 = 1154886459 ^ var43;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        var43 ^= 759039869;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -899605381) {
                            var43 = m588(var43, 423791025);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 169609686) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var39) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                    case 7688691:
                                        var43 = 148104527 ^ var43;
                                        break;
                                    case 1065921571:
                                        var43 = 254565109 ^ var43;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1189772171) {
                                var43 = 1285921880 ^ var43;
                                return;
                            }
                            break label269;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -899605381) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1880199859 ^ var43)) {
                            int var55 = 956808337 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 7688691
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1794330317 ^ var43)) {
                                var55 = 1188614927 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1774734289
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1962384907 ^ var43)) {
                                    var55 = 465818591 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 944805305
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (469691112 ^ var43)) {
                                        var55 = 288224379 ^ var43;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -2146999222
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1732461658 ^ var43)) {
                                            var55 = 1847740602 ^ var43;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1468338461
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1079082311 ^ var43)) {
                                                var55 = 361019168 ^ var43;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 713257562) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (402181879 ^ var43)) {
                        int var62 = 1750154197 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 932424193
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (672605405 ^ var43)) {
                            var62 = 427498594 ^ var43;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1479011355) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (745656843 ^ var43));

            int var61 = 378177258 ^ var43;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1189772171) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1347008526 ^ var43)) {
                int var49 = 1485653393 ^ var43;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1002459015
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1478173773 ^ var43)) {
                    var49 = 1652418901 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1845344952
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1339262918 ^ var43)) {
                        var49 = 19042250 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1117745800
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (2085664310 ^ var43)) {
                            var49 = 438863736 ^ var43;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }

    public static void compress(ChannelHandlerContext par0, ByteBuf par1) throws Exception {
        int var27;
        label160: {
            label148: {
                var27 = 722307256 ^ 532933115 ^ 1331477210;
                label130:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -594092853) {
                    var27 = 311175682 ^ var27;
                    ChannelHandlerContext var2 = par0;
                    ByteBufAllocator var8 = var2.alloc();
                    ByteBuf var9 = var8.buffer();
                    ByteBuf var6 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1224183003) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1224183003) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (703777894 ^ var27)) {
                                int var41 = 1306671087 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1923363243
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1095990263 ^ var27)) {
                                    var41 = 1238312044 ^ var27;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var27 = 900592932 ^ var27;

                    try {
                        ChannelHandlerContext var10 = par0;
                        ChannelPipeline var11 = var10.pipeline();
                        String var3 = ddxqqmuuhm(m587(), m585(), var27);
                        ChannelHandler var12 = var11.get(var3);
                        MessageToByteEncoder var13 = (MessageToByteEncoder)var12;
                        ChannelHandlerContext var23 = par0;
                        ByteBuf var4 = par1;
                        ByteBuf var5 = var6;
                        PipelineUtil.callEncode(var13, var23, var4, var5);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -443013638) {
                            break label148;
                        }

                        var27 ^= 772885510;
                        ByteBuf var14 = par1;
                        ByteBuf var15 = var14.clear();
                        ByteBuf var24 = var6;
                        ByteBuf var16 = var15.writeBytes(var24);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1793964597) {
                            break label160;
                        }

                        var27 ^= 1211322443;
                    } catch (Throwable var29) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var27)) {
                            case -1793964597:
                                var27 ^= 867939144;
                                break;
                            case -443013638:
                                var27 = m588(var27, 497745742);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        ByteBuf var20 = var6;
                        boolean var21 = var20.release();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 147840906) {
                            var27 = 793607620 ^ var27;
                            throw var29;
                        }
                        break label130;
                    }

                    ByteBuf var17 = var6;
                    boolean var18 = var17.release();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -729233519) {
                        var27 = 1907448800 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1493309586) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1493309586) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1316962562 ^ var27));

                            int var37 = 2146321871 ^ var27;
                            throw new IllegalAccessException("double");
                        }

                        var27 = 780597591 ^ var27;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var27) != 83062083) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var28) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var27)) {
                                case 758501931:
                                    var27 = 592696368 ^ var27;
                                    break;
                                case 1462969610:
                                    var27 = m588(var27, 202574548);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 933983146) {
                            var27 = m588(var27, 544153086);
                            return;
                        }
                        break label160;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -594092853) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1934902248 ^ var27)) {
                        int var10000 = 929444337 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 147840906
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (575139576 ^ var27)) {
                            var10000 = 962194991 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -729233519
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (928065832 ^ var27)) {
                                var10000 = 963187148 ^ var27;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -443013638) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (665889709 ^ var27));

            int var40 = 1201102371 ^ var27;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 933983146) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1512853569 ^ var27)) {
                int var38 = 1991185750 ^ var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1793964597
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (380530722 ^ var27)) {
                    var38 = 913435577 ^ var27;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f786[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f786[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f786[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f786[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f786[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f786[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f786[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f786[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f786[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f786[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f786[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f786[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f786[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f786[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f786[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f786[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f786[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-86770262881346186L).nextInt();
        f784 = 308857760 ^ var3;
    }

    public static String ddxqqmuuhm(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m585() {
        return new byte[]{
            106,
            59,
            125,
            117,
            10,
            108,
            113,
            28,
            101,
            92,
            102,
            27,
            20,
            40,
            25,
            96,
            19,
            109,
            66,
            111,
            75,
            32,
            36,
            68,
            22,
            39,
            88,
            93,
            109,
            11,
            106,
            22,
            18,
            18,
            86,
            36,
            25,
            69,
            48,
            76,
            9,
            89,
            43,
            11,
            99,
            21,
            90,
            72,
            52,
            6,
            6,
            83,
            103,
            32,
            22,
            90,
            7,
            108,
            14,
            81,
            98,
            36,
            119,
            100,
            77,
            86,
            65,
            4,
            99,
            113,
            5,
            94,
            68,
            52,
            95,
            108,
            7,
            58,
            18,
            124,
            121,
            19,
            75,
            45,
            60,
            107,
            6,
            62,
            112,
            11,
            71,
            101,
            60,
            46,
            70,
            113,
            96,
            39
        };
    }

    private static byte[] m586() {
        return new byte[]{-94, -15, 78, 37, 56, 58, 72, 76, 83, 5, 83, 69, 32, 106, 42, 43, 32, 62, 116, 41, 120, 103};
    }

    private static byte[] m587() {
        return new byte[]{-91, -15, 72, 35, 56, 48, 71, 65, 86, 29, 87, 92, 33, 120, 43, 32, 37, 46};
    }

    private static int m588(int par0, int par1) {
        return par0 ^ par1;
    }
}
