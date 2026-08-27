package dev.tenacity.utils.player;


import dev.tenacity.utils.Utils;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.BackgroundProcess;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.event.impl.game.WorldEvent;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class BedManager extends BackgroundProcess implements Utils {
    private static final Set<BlockPos> f3033;
    private static BlockPos f3034;
    private boolean f3035;
    private static int f3036;
    private transient int f3037;
    private static byte[] f3038 = m3173();
    private static String[] f3039 = new String[15];

    public BedManager() {
        super();
        int var6 = 1583467691 ^ 1867452132;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                case 256551255:
                    var6 = 1123928160 ^ var6;
                case 263615701:
                    var6 = 192579347 ^ 1800511610 ^ Integer.parseInt("335031622");
                    this.f3037 = 1102754068 ^ f3036;
                    var6 = 1983202212 ^ var6;
                    var6 = 468638787 ^ var6;
                    BedManager var3 = this;
                    boolean var2 = false;
                    var3.f3035 = var2;
                    return;
                case 941562010:
                    break;
                case 1843422660:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public static boolean isWhitelisted(BlockPos par0) {
        int var45 = 1962247591 ^ 532775718 ^ 480403562;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1129105573) {
            var45 = 1709820478 ^ var45;
            BlockPos var1 = par0;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1812109656) {
                    var45 = 1120649343 ^ var45;
                    return (((byte)(1354001578 ^ var45)) != 0);
                }
            } else {
                var45 = m3180(var45, 619549858);
                Set var13 = f3033;
                Iterator var14 = var13.iterator();
                Iterator var11 = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1265515591) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1265515591) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (447495493 ^ var45));

                    int var61 = 613308909 ^ var45;
                    throw new IOException("double");
                }

                var45 = 452320189 ^ var45;

                label153:
                while (true) {
                    Iterator var15 = var11;
                    byte var16 = (byte)((var15.hasNext()) ? 1 : 0);
                    if (var16 == (745006026 ^ var45)) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                case 101279024:
                                    var45 ^= 380244429;
                                    return (((byte)(986575367 ^ var45)) != 0);
                                case 822174296:
                                    break;
                                case 1635842049:
                                    return (((byte)(986575367 ^ var45)) != 0);
                                case 1778088559:
                                default:
                                    break label153;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1665080913) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -235936063) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1326613481 ^ var45)) {
                                int var59 = 1629466634 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1665080913
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (771599126 ^ var45)) {
                                    var59 = 1198626415 ^ var45;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var45 = 108749562 ^ var45;
                    Iterator var17 = var11;
                    Object var18 = var17.next();
                    BlockPos var19 = (BlockPos)var18;
                    BlockPos var12 = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1357121921) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 521314753) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (841694148 ^ var45)) {
                                int var56 = 2019431757 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1164849379
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1400189760 ^ var45)) {
                                    var56 = 281032208 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1357121921
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (890209243 ^ var45)) {
                                        var56 = 499022091 ^ var45;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    var45 = 1924472068 ^ var45;
                    BlockPos var20 = var12;
                    BlockPos var2 = par0;
                    int var27 = var2.getX();
                    double var28 = var27;
                    double var5 = 0.5;
                    double var30 = var28 + var5;
                    BlockPos var32 = par0;
                    int var33 = var32.getY();
                    double var34 = var33;
                    double var7 = 0.5;
                    double var36 = var34 + var7;
                    BlockPos var38 = par0;
                    int var39 = var38.getZ();
                    double var40 = var39;
                    double var9 = 0.5;
                    double var42 = var40 + var9;
                    double var21 = var20.distanceSqToCenter(var30, var36, var42);
                    double var3 = 2.25;
                    double var65;
                    int var23 = (var65 = var21 - var3) == 0.0 ? 0 : (var65 < 0.0 ? -1 : 1);
                    if (var23 < (1487510580 ^ var45)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -984817246) {
                            var45 = 1721000172 ^ var45;
                            return (((byte)(1044249817 ^ var45)) != 0);
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -984817246) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1367779342 ^ var45));

                        int var55 = 1714870983 ^ var45;
                        throw new RuntimeException("double");
                    }

                    var45 = m3180(var45, 1572076568);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 684917088) {
                        break;
                    }

                    var45 = m3180(var45, 653800468);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 92709070) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var46) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                            case 521314753:
                                var45 = 1387157363 ^ var45;
                                break;
                            case 1164849379:
                                var45 = m3180(var45, 434226519);
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1973413285) {
                            break;
                        }

                        var45 ^= 1563156609;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 684917088) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (790509174 ^ var45)) {
                    int var62 = 189197422 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1973413285
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (874484188 ^ var45)) {
                        var62 = 1863890571 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1812109656
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1538486837 ^ var45)) {
                            var62 = 2012745542 ^ var45;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1129105573) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1676353895 ^ var45)) {
                    int var10000 = 757064759 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -697331655
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1832636945 ^ var45)) {
                        var10000 = 68023399 ^ var45;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    public static BlockPos getOwnBed() {
        int var3 = 1170947463 ^ 1984879277 ^ 480403562;
        var3 = 997292407 ^ var3;
        return f3034;
    }

    public static void clear() {
        int var4 = 701676300 ^ 1001708176 ^ 480403562;
        var4 = 297909486 ^ var4;
        Set var0 = f3033;
        var0.clear();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -131209024) {
            var4 ^= 1253603113;
            Object var1 = null;
            f3034 = (BlockPos)var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1376890486) {
                var4 = 1839132467 ^ var4;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1055315951) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (279770265 ^ var4)) {
                int var10000 = 544891109 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -131209024
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1760535525 ^ var4)) {
                    var10000 = 1006488376 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1376890486
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (181630634 ^ var4)) {
                        var10000 = 513451806 ^ var4;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static void rescan(BedManager par0) {
        int var7 = 355388908 ^ 124203962 ^ 480403562;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 2002579936) {
            var7 ^= 806371064;
            Set var1 = f3033;
            var1.clear();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -136509919) {
                var7 = 656877217 ^ var7;
                Object var3 = null;
                f3034 = (BlockPos)var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -823905496) {
                    var7 = 1236636948 ^ var7;
                    BedManager var4 = par0;
                    byte var2 = (byte)(1349063536 ^ var7);
                    var4.f3035 = (var2 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2092393590) {
                        var7 = 1497564331 ^ var7;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2092393590) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (627224581 ^ var7));

                    int var13 = 959392751 ^ var7;
                    throw new IllegalAccessException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -823905496) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1556315377 ^ var7));

                int var12 = 145070505 ^ var7;
                throw new RuntimeException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -136509919) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1284532073 ^ var7)) {
                int var10000 = 1439036175 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 2002579936
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1750491966 ^ var7)) {
                    var10000 = 1757263731 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var24 = 1202403948 ^ 1598041085 ^ 1561907582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 798885754) {
            var24 = 467172940 ^ var24;
            ReceivePacketEvent var2 = par0;
            Packet var5 = var2.getPacket();
            byte var6 = (byte)((var5 instanceof S02PacketChat) ? 1 : 0);
            if (var6 == (1579925155 ^ var24)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -245500646) {
                    var24 = 1923439684 ^ var24;
                    return;
                }
            } else {
                var24 = 1132151241 ^ var24;
                ReceivePacketEvent var7 = par0;
                Packet var8 = var7.getPacket();
                S02PacketChat var9 = (S02PacketChat)var8;
                IChatComponent var10 = var9.getChatComponent();
                String var11 = var10.getUnformattedText();
                String var4 = var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -360187056) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -360187056) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1622273461 ^ var24));

                    int var45 = 2111417891 ^ var24;
                    throw new IOException("double");
                }

                var24 = 1013048690 ^ var24;
                String var12 = var4;
                if (var12 != null) {
                    label173: {
                        var24 = m3180(var24, 1000039058);
                        String var13 = var4;
                        String var3 = zkinraggsn(m3174(), var24);
                        byte var14 = (byte)((var13.contains(var3)) ? 1 : 0);
                        if (var14 == (447379594 ^ var24)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -715930544) {
                                break label173;
                            }

                            var24 ^= 295806713;
                            String var15 = var4;
                            String var20 = zkinraggsn(m3175(), var24);
                            byte var16 = (byte)((var15.contains(var20)) ? 1 : 0);
                            if (var16 == (185327219 ^ var24)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                        case 90633717:
                                            var24 = 1977951495 ^ var24;
                                            return;
                                        case 563120708:
                                            return;
                                        case 598191597:
                                            break;
                                        case 760360718:
                                        default:
                                            break label173;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1482617752) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1482617752) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1474365980 ^ var24));

                                int var39 = 1422506824 ^ var24;
                                throw new RuntimeException("double");
                            }

                            var24 = 743543856 ^ var24;
                        } else {
                            var24 = m3180(var24, 1039151817);
                        }

                        Set var17 = f3033;
                        var17.clear();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 986862105) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 986862105) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1648844431 ^ var24));

                            int var44 = 965275839 ^ var24;
                            throw new IOException("double");
                        }

                        var24 = 1145025806 ^ var24;
                        Object var18 = null;
                        f3034 = (BlockPos)var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 456129131) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 456129131) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (439064018 ^ var24)) {
                                    int var42 = 1704994136 ^ var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -143139933
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (526947764 ^ var24)) {
                                        var42 = 705880665 ^ var24;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var24 = 376478484 ^ var24;
                        BedManager var19 = this;
                        byte var21 = (byte)(1964336216 ^ var24);
                        var19.f3035 = (var21 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1465179445) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1465179445) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1717926699 ^ var24));

                            int var41 = 265236243 ^ var24;
                            throw new IllegalAccessException("double");
                        }

                        var24 = 201039661 ^ var24;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -715930544) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (42768503 ^ var24));

                    int var40 = 1112922740 ^ var24;
                    throw new IOException("double");
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 159961281) {
                    var24 = 1858735260 ^ var24;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 2144908322) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1780484920 ^ var24)) {
                    int var35 = 1337336640 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 159961281
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1679736463 ^ var24)) {
                        var35 = 2026726415 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -245500646
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (715312093 ^ var24)) {
                            var35 = 1941153526 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1685526329
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (2100106939 ^ var24)) {
                                var35 = 994650936 ^ var24;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 798885754) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1807932821 ^ var24));

            int var10000 = 394211415 ^ var24;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var61;
        label255: {
            label254: {
                label278: {
                    label251: {
                        label265: {
                            var61 = 2046757385 ^ 357449736 ^ 1561907582;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1924342791) {
                                var61 = 1011526406 ^ var61;
                                BedManager var2 = this;
                                byte var10 = (byte)((var2.f3035) ? 1 : 0);
                                if (var10 == (232992889 ^ var61)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1863943112) {
                                        var61 = 242415262 ^ var61;
                                        return;
                                    }
                                    break label255;
                                }

                                var61 = 96304516 ^ var61;
                                Minecraft var11 = mc;
                                EntityPlayerSP var12 = var11.thePlayer;
                                if (var12 == null) {
                                    var61 = m3180(var61, 398637073);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1123184616) {
                                    break label265;
                                }

                                var61 = 1849823808 ^ var61;
                                Minecraft var13 = mc;
                                WorldClient var14 = var13.theWorld;
                                if (var14 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 820182507) {
                                        var61 = 2038475345 ^ var61;
                                        return;
                                    }
                                    break label255;
                                }

                                var61 = 1878145288 ^ var61;
                                BedManager var15 = this;
                                byte var3 = (byte)(166618789 ^ var61);
                                BlockPos var16 = var15.m3172(var3);
                                BlockPos var5 = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1332950440) {
                                    break label251;
                                }

                                var61 = 1018611364 ^ var61;
                                BlockPos var17 = var5;
                                if (var17 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1429929847) {
                                        var61 = 1665044915 ^ var61;
                                        return;
                                    }
                                    break label265;
                                }

                                var61 = m3180(var61, 1466838469);
                                BlockPos var18 = var5;
                                f3034 = var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 297037475) {
                                    break label278;
                                }

                                var61 = 1385082804 ^ var61;
                                Set var19 = f3033;
                                BlockPos var32 = var5;
                                boolean var20 = var19.add(var32);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -2050944255) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -2050944255) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (1546074449 ^ var61));

                                    int var81 = 161596140 ^ var61;
                                    throw new IllegalAccessException("double");
                                }

                                var61 = 1700799599 ^ var61;
                                EnumFacing[] var21 = EnumFacing.VALUES;
                                EnumFacing[] var6 = var21;
                                EnumFacing[] var22 = var6;
                                int var23 = var22.length;
                                int var7 = var23;
                                byte var24 = (byte)(1440220687 ^ var61);
                                int var8 = var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1363136390) {
                                    break label265;
                                }

                                var61 = 1680438111 ^ var61;

                                while (true) {
                                    int var25 = var8;
                                    int var33 = var7;
                                    if (var25 >= var33) {
                                        var61 = 296666385 ^ var61;
                                        BedManager var30 = this;
                                        byte var37 = (byte)(543141953 ^ var61);
                                        var30.f3035 = (var37 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 50168329) {
                                            break label265;
                                        }

                                        var61 = 40864964 ^ var61;
                                        byte var31 = (byte)(573586564 ^ var61);
                                        StringBuilder var38 = new StringBuilder();
                                        String var47 = zkinraggsn(m3179(), var61);
                                        StringBuilder var39 = var38.append(var47);
                                        BlockPos var48 = var5;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 293725225) {
                                            break label254;
                                        }

                                        var61 = 1953747752 ^ var61;
                                        int var49 = var48.getX();
                                        StringBuilder var40 = var39.append(var49);
                                        String var50 = zkinraggsn(m3176(), var61);
                                        StringBuilder var41 = var40.append(var50);
                                        BlockPos var51 = var5;
                                        int var52 = var51.getY();
                                        StringBuilder var42 = var41.append(var52);
                                        String var53 = zkinraggsn(m3177(), var61);
                                        StringBuilder var43 = var42.append(var53);
                                        BlockPos var54 = var5;
                                        int var55 = var54.getZ();
                                        StringBuilder var44 = var43.append(var55);
                                        String var56 = zkinraggsn(m3178(), var61);
                                        StringBuilder var45 = var44.append(var56);
                                        String var46 = var45.toString();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1306559126) {
                                            var61 ^= 2025418748;
                                            ChatUtil.print((var31 != 0), var46);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 2010382985) {
                                                var61 = 1520227731 ^ var61;
                                                return;
                                            }
                                        }
                                        break;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1886672255) {
                                        break label254;
                                    }

                                    var61 = 1952393183 ^ var61;
                                    EnumFacing[] var26 = var6;
                                    int var34 = var8;
                                    EnumFacing var27 = var26[var34];
                                    EnumFacing var9 = var27;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 762483834) {
                                        break label278;
                                    }

                                    var61 = 1269168493 ^ var61;
                                    Set var28 = f3033;
                                    BlockPos var35 = var5;
                                    EnumFacing var4 = var9;
                                    BlockPos var36 = var35.offset(var4);
                                    boolean var29 = var28.add(var36);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1885167376) {
                                        break;
                                    }

                                    var61 ^= 889887125;
                                    var8 += 989934198 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -670460999) {
                                        break;
                                    }

                                    label215:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                            case 34520030:
                                                break label215;
                                            case 38955719:
                                                var61 ^= 888148586;
                                                break label215;
                                            case 449423130:
                                                break;
                                            case 462307835:
                                            default:
                                                break label251;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var61) != 249766345) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var60) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var61)) {
                                            case -1005829005:
                                                var61 ^= 1656014050;
                                                break;
                                            case 2139685096:
                                                var61 = m3180(var61, 365194353);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -777362592) {
                                            break label251;
                                        }

                                        var61 = m3180(var61, 734279996);
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 2139685096) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1161214369 ^ var61)) {
                                    int var10000 = 731779110 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 479082296
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1090023481 ^ var61)) {
                                        var10000 = 1281713374 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1885167376
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2146586549 ^ var61)) {
                                            var10000 = 1115953703 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -51925152
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (525855270 ^ var61)) {
                                                var10000 = 1205751031 ^ var61;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1924342791
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (145069238 ^ var61)) {
                                                    var10000 = 307521467 ^ var61;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 2010382985
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                            == (80212412 ^ var61)) {
                                                        var10000 = 2026498910 ^ var61;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -670460999
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                == (1308713233 ^ var61)) {
                                                            var10000 = 696036987 ^ var61;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1556959725
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    == (1508825365 ^ var61)) {
                                                                var10000 = 1714753291 ^ var61;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        == -1306559126
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        == (719347760 ^ var61)) {
                                                                    var10000 = 1345203430 ^ var61;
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
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1363136390) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (216488687 ^ var61)) {
                                int var86 = 873429126 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1288598254
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1779680848 ^ var61)) {
                                    var86 = 885890633 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1123184616
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (411595614 ^ var61)) {
                                        var86 = 1147479156 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 50168329
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1697444658 ^ var61)) {
                                            var86 = 405395267 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1429929847
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1892154099 ^ var61)) {
                                                var86 = 1010989888 ^ var61;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -777362592) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (386850971 ^ var61)) {
                            int var84 = 149179115 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1332950440
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (972130866 ^ var61)) {
                                var84 = 1631225492 ^ var61;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 762483834) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (147149712 ^ var61)) {
                        int var82 = 451054111 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 297037475
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (765240528 ^ var61)) {
                            var82 = 965325753 ^ var61;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1886672255) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2066229380 ^ var61)) {
                    int var79 = 1266684069 ^ var61;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 293725225
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (390376186 ^ var61)) {
                        var79 = 113401388 ^ var61;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 820182507) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (42114792 ^ var61)) {
                int var91 = 1870285516 ^ var61;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1863943112
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (106474521 ^ var61)) {
                    var91 = 1044109747 ^ var61;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var8 = 984624772 ^ 2036621257 ^ 1561907582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -161152616) {
            var8 ^= 1262366228;
            Set var2 = f3033;
            var2.clear();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1349226182) {
                var8 = 2107547133 ^ var8;
                Object var4 = null;
                f3034 = (BlockPos)var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1130405585) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1130405585) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1034273689 ^ var8));

                    int var14 = 175184879 ^ var8;
                    throw new IOException("double");
                }

                var8 = 2135547392 ^ var8;
                BedManager var5 = this;
                byte var3 = (byte)(1462095322 ^ var8);
                var5.f3035 = (var3 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1188139310) {
                    var8 = 383083561 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1188139310) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (784483784 ^ var8)) {
                int var10000 = 1621691813 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 260394906
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2145655595 ^ var8)) {
                    var10000 = 967337128 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1349226182
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (335883677 ^ var8)) {
                        var10000 = 507670070 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -161152616
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (176216915 ^ var8)) {
                            var10000 = 712471733 ^ var8;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    private BlockPos m3172(int par0) {
        int var112;
        label506: {
            label553: {
                label504: {
                    label503: {
                        label562: {
                            label500: {
                                label499: {
                                    label555: {
                                        label524: {
                                            var112 = 1287065871 ^ 1220118241 ^ 1561907582;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -927845246) {
                                                var112 = 1010616991 ^ var112;
                                                Minecraft var2 = mc;
                                                EntityPlayerSP var27 = var2.thePlayer;
                                                double var28 = var27.posX;
                                                double var9 = var28;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 693395579) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 693395579) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            != (354870371 ^ var112)
                                                    );

                                                    int var154 = 134709681 ^ var112;
                                                    throw new IOException("double");
                                                }

                                                var112 = 1745355348 ^ var112;
                                                Minecraft var30 = mc;
                                                EntityPlayerSP var31 = var30.thePlayer;
                                                double var32 = var31.posY;
                                                Minecraft var4 = mc;
                                                EntityPlayerSP var88 = var4.thePlayer;
                                                float var89 = var88.getEyeHeight();
                                                double var90 = var89;
                                                double var34 = var32 + var90;
                                                double var11 = var34;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1762947800) {
                                                    break label524;
                                                }

                                                var112 = 85757897 ^ var112;
                                                Minecraft var36 = mc;
                                                EntityPlayerSP var37 = var36.thePlayer;
                                                double var38 = var37.posZ;
                                                double var13 = var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1106250896) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1106250896) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            != (1593071509 ^ var112)
                                                    );

                                                    int var152 = 2020221472 ^ var112;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var112 = 759172638 ^ var112;
                                                double var40 = var9;
                                                int var42 = MathHelper.floor_double(var40);
                                                int var15 = var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 737180769) {
                                                    break label555;
                                                }

                                                var112 = 630366208 ^ var112;
                                                double var43 = var11;
                                                int var45 = MathHelper.floor_double(var43);
                                                int var16 = var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 124091488) {
                                                    break label499;
                                                }

                                                var112 = 499991268 ^ var112;
                                                double var46 = var13;
                                                int var48 = MathHelper.floor_double(var46);
                                                int var17 = var48;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -384865472) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -384865472) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            != (550605597 ^ var112)
                                                    );

                                                    int var143 = 802394088 ^ var112;
                                                    throw new IOException("double");
                                                }

                                                var112 = 157288400 ^ var112;
                                                Object var49 = null;
                                                BlockPos var18 = (BlockPos)var49;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1576053312) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1576053312) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            != (1856630778 ^ var112)
                                                    );

                                                    int var142 = 60316803 ^ var112;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var112 = 1404316331 ^ var112;
                                                double var50 = Double.MAX_VALUE;
                                                double var19 = var50;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1068368026) {
                                                    break label500;
                                                }

                                                var112 = 102440980 ^ var112;
                                                int var52 = var15;
                                                int var3 = par0;
                                                int var53 = var52 - var3;
                                                int var21 = var53;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 259457082) {
                                                    break label499;
                                                }

                                                var112 = 1190600264 ^ var112;

                                                label495:
                                                while (true) {
                                                    int var54 = var21;
                                                    int var77 = var15;
                                                    int var92 = par0;
                                                    int var78 = var77 + var92;
                                                    if (var54 > var78) {
                                                        var112 = m3180(var112, 1149324479);
                                                        return var18;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 953152120) {
                                                        break label562;
                                                    }

                                                    var112 = 52012261 ^ var112;
                                                    int var56 = var16;
                                                    int var79 = par0;
                                                    int var57 = var56 - var79;
                                                    int var22 = var57;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 537056592) {
                                                        break label503;
                                                    }

                                                    var112 ^= 127929111;

                                                    label493:
                                                    while (true) {
                                                        int var58 = var22;
                                                        int var80 = var16;
                                                        int var93 = par0;
                                                        int var81 = var80 + var93;
                                                        if (var58 > var81) {
                                                            label455:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)) {
                                                                    case 1213372:
                                                                    default:
                                                                        break label504;
                                                                    case 57036545:
                                                                        var112 ^= 1594622611;
                                                                    case 412288299:
                                                                        break label455;
                                                                    case 957030424:
                                                                }
                                                            }

                                                            var21 += 1554797359 ^ var112;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -446523022
                                                                )
                                                             {
                                                                break label495;
                                                            }

                                                            var112 = m3180(var112, 1197002796);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)
                                                                    != 103392807) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var103) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var112)) {
                                                                    case -542894064:
                                                                        var112 = m3180(var112, 275839638);
                                                                        break;
                                                                    case 1338270248:
                                                                        var112 = 41743825 ^ var112;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != 1545850016) {
                                                                    break label562;
                                                                }

                                                                var112 = m3180(var112, 211650523);
                                                                break;
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 486706664) {
                                                            break label553;
                                                        }

                                                        var112 = 567220025 ^ var112;
                                                        int var59 = var17;
                                                        int var82 = par0;
                                                        int var60 = var59 - var82;
                                                        int var23 = var60;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 326775841) {
                                                            break label499;
                                                        }

                                                        var112 = 747131413 ^ var112;

                                                        while (true) {
                                                            int var61 = var23;
                                                            int var83 = var17;
                                                            int var94 = par0;
                                                            int var84 = var83 + var94;
                                                            if (var61 > var84) {
                                                                label436:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)) {
                                                                        case 215988543:
                                                                            var112 ^= 1601467567;
                                                                            break label436;
                                                                        case 886292191:
                                                                            break;
                                                                        case 1291000422:
                                                                        default:
                                                                            break label524;
                                                                        case 2105950689:
                                                                            break label436;
                                                                    }
                                                                }

                                                                var22 += 1368612927 ^ var112;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != -1935998478) {
                                                                    break label555;
                                                                }

                                                                var112 = m3180(var112, 1838923187);

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)
                                                                        != 72421705) {
                                                                        throw null;
                                                                    }

                                                                    throw new IOException();
                                                                } catch (IOException var104) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var112)) {
                                                                        case -532222871:
                                                                            var112 = 1374266358 ^ var112;
                                                                            break;
                                                                        case -343477175:
                                                                            var112 = m3180(var112, 1351721202);
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        != 1863054299) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var112
                                                                                    )
                                                                                    != 1863054299
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                                != (46856005 ^ var112)
                                                                        );

                                                                        int var125 = 1070803922 ^ var112;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var112
                                                                        )) {
                                                                            case 82086127:
                                                                                var112 ^= 1849765830;
                                                                                continue label493;
                                                                            case 110835899:
                                                                            default:
                                                                                break label503;
                                                                            case 1912883019:
                                                                                break;
                                                                            case 2068862707:
                                                                                continue label493;
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 2000200840
                                                                )
                                                             {
                                                                break label553;
                                                            }

                                                            var112 ^= 1599027770;
                                                            int var95 = var21;
                                                            int var5 = var22;
                                                            int var6 = var23;
                                                            BlockPos var62 = new BlockPos(var95, var5, var6);
                                                            BlockPos var24 = var62;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                != -1925089958) {
                                                                break label495;
                                                            }

                                                            var112 = 779330200 ^ var112;
                                                            Minecraft var63 = mc;
                                                            WorldClient var64 = var63.theWorld;
                                                            BlockPos var85 = var24;
                                                            IBlockState var65 = var64.getBlockState(var85);
                                                            Block var66 = var65.getBlock();
                                                            byte var67 = (byte)((var66 instanceof BlockBed) ? 1 : 0);
                                                            if (var67 == (2145094707 ^ var112)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != -19111525) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                                != -19111525
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                            != (1035124605 ^ var112)
                                                                    );

                                                                    int var10000 = 1486755916 ^ var112;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var112 = 530016968 ^ var112;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != 40318939) {
                                                                    break label500;
                                                                }

                                                                var112 = m3180(var112, 406617732);

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)
                                                                        != 156917510) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var102) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var112)) {
                                                                        case -1014709253:
                                                                            var112 = 1899483228 ^ var112;
                                                                            break;
                                                                        case 118532266:
                                                                            var112 = m3180(var112, 1235574070);
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != 1245331736) {
                                                                    break label503;
                                                                }

                                                                var112 = 120449300 ^ var112;
                                                            } else {
                                                                var112 = m3180(var112, 2108921896);
                                                                BlockPos var68 = var24;
                                                                double var86 = var9;
                                                                double var98 = var11;
                                                                double var7 = var13;
                                                                double var69 = var68.distanceSqToCenter(
                                                                    var86, var98, var7
                                                                );
                                                                double var25 = var69;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != 323002584) {
                                                                    break label495;
                                                                }

                                                                var112 = 1320899268 ^ var112;
                                                                double var71 = var25;
                                                                double var96 = var19;
                                                                double var155;
                                                                int var73 = (var155 = var71 - var96) == 0.0
                                                                    ? 0
                                                                    : (var155 < 0.0 ? -1 : 1);
                                                                if (var73 < (1288914655 ^ var112)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        != 1721382650) {
                                                                        break label506;
                                                                    }

                                                                    var112 = 1833224588 ^ var112;
                                                                    double var74 = var25;
                                                                    var19 = var74;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        != 213678745) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var112
                                                                                    )
                                                                                    != 213678745
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                                != (1544637784 ^ var112)
                                                                        );

                                                                        int var120 = 181771834 ^ var112;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var112 = 1215372495 ^ var112;
                                                                    BlockPos var76 = var24;
                                                                    var18 = var76;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        != 1328848099) {
                                                                        break label504;
                                                                    }

                                                                    var112 = 1737241259 ^ var112;
                                                                } else {
                                                                    var112 ^= 1119479784;
                                                                }
                                                            }

                                                            var23 += 241869110 ^ var112;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1934952888
                                                                )
                                                             {
                                                                break label506;
                                                            }

                                                            label401:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)) {
                                                                    case 104694581:
                                                                        break label401;
                                                                    case 200185392:
                                                                        var112 ^= 306346454;
                                                                        break label401;
                                                                    case 626427294:
                                                                    default:
                                                                        break label562;
                                                                    case 1331911534:
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var112)
                                                                    != 110049307) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var105) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var112)) {
                                                                    case -515455224:
                                                                        var112 = 1343635637 ^ var112;
                                                                        break;
                                                                    case 354997376:
                                                                        var112 = 1318814404 ^ var112;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    != 1643430562) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                                != 1643430562
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                            == (1884654950 ^ var112)) {
                                                                            int var121 = 660496436 ^ var112;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var112
                                                                                    )
                                                                                    == 118532266
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var112
                                                                                    )
                                                                                    == (1593527694 ^ var112)) {
                                                                                var121 = 787572582 ^ var112;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                var112 = 1121553605 ^ var112;
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -927845246) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (829028934 ^ var112)) {
                                                    int var129 = 1833411703 ^ var112;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -446523022
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            == (379868446 ^ var112)) {
                                                        var129 = 1193195126 ^ var112;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -542894064
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                == (421761784 ^ var112)) {
                                                            var129 = 876388642 ^ var112;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    == -1925089958
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                    == (139300950 ^ var112)) {
                                                                var129 = 284588710 ^ var112;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        == 323002584
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                                        == (1867600870 ^ var112)) {
                                                                    var129 = 324467213 ^ var112;
                                                                    throw new IOException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1762947800) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (327551653 ^ var112));

                                        int var153 = 351979987 ^ var112;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 737180769) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (772779244 ^ var112)) {
                                            int var149 = 1923594331 ^ var112;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -1935998478
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1106023687 ^ var112)) {
                                                var149 = 321826076 ^ var112;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 482711426
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                        == (2143009109 ^ var112)) {
                                                    var149 = 77894917 ^ var112;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1014709253) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (530648549 ^ var112)) {
                                        int var144 = 1095655180 ^ var112;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -515455224
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1923852852 ^ var112)) {
                                            var144 = 481284916 ^ var112;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 326775841
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1963601477 ^ var112)) {
                                                var144 = 1853785909 ^ var112;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 259457082
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                        == (964438964 ^ var112)) {
                                                    var144 = 213567105 ^ var112;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 124091488
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112)
                                                            == (892148153 ^ var112)) {
                                                        var144 = 1728571393 ^ var112;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 40318939) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1991896743 ^ var112)) {
                                    int var139 = 1355909591 ^ var112;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 1338270248
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1760657270 ^ var112)) {
                                        var139 = 2127111120 ^ var112;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 1068368026
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1104757109 ^ var112)) {
                                            var139 = 640797001 ^ var112;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1545850016) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (819024377 ^ var112)) {
                                int var137 = 1964415952 ^ var112;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 953152120
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1631106718 ^ var112)) {
                                    var137 = 1476151076 ^ var112;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 537056592) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (483994052 ^ var112)) {
                            int var135 = 66121669 ^ var112;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 1245331736
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (245305925 ^ var112)) {
                                var135 = 812357996 ^ var112;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1328848099) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (2126566840 ^ var112));

                int var134 = 217650716 ^ var112;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 2000200840) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (778045505 ^ var112)) {
                    int var126 = 1849686980 ^ var112;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -343477175
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (840970495 ^ var112)) {
                        var126 = 1516552002 ^ var112;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 486706664
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (945914804 ^ var112)) {
                            var126 = 725669235 ^ var112;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1721382650) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1344447030 ^ var112)) {
                int var123 = 362069809 ^ var112;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 1934952888
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1691598692 ^ var112)) {
                    var123 = 1167166371 ^ var112;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    static {
        f3039[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f3039[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f3039[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f3039[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f3039[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f3039[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f3039[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f3039[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f3039[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f3039[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f3039[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f3039[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f3039[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f3039[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f3039[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var7 = 48271651 ^ 498505788 ^ Integer.parseInt("335031622");
        int var4 = new Random(8967919102375125897L).nextInt();
        f3036 = 276502243 ^ var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1701913288) {
            var7 ^= 1910025965;
            LinkedHashSet var0 = new LinkedHashSet();
            f3033 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -340503133) {
                var7 = 1534799793 ^ var7;
                Object var1 = null;
                f3034 = (BlockPos)var1;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 812460073) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2101468335 ^ var7)) {
                int var10000 = 1648192975 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1701913288
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1201715706 ^ var7)) {
                    var10000 = 822928218 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -340503133
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2046543752 ^ var7)) {
                        var10000 = 823319604 ^ var7;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String zkinraggsn(byte[] par0, int par1) {
        int var2 = par1;
        String var8 = Integer.toString(var2);
        byte[] var9 = var8.getBytes();
        byte[] var6 = var9;
        byte var10 = 0;
        int var7 = var10;

        while (true) {
            int var11 = var7;
            byte[] var3 = par0;
            int var15 = var3.length;
            if (var11 >= var15) {
                byte[] var24 = par0;
                Charset var29 = StandardCharsets.UTF_16;
                return new String(var24, var29);
            }

            byte[] var12 = par0;
            int var16 = var7;
            byte var18 = var12[var16];
            byte[] var25 = var6;
            int var4 = var7;
            byte[] var5 = var6;
            int var33 = var5.length;
            int var30 = var4 % var33;
            byte var26 = var25[var30];
            int var19 = var18 ^ var26;
            byte var20 = (byte)var19;
            var12[var16] = var20;
            byte[] var13 = par0;
            int var17 = var7;
            byte var21 = var13[var17];
            byte[] var27 = f3038;
            int var31 = var7;
            byte[] var34 = f3038;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m3173() {
        return new byte[]{127, 93, 28, 6, 98, 57, 92, 26, 106, 32, 88, 112, 37, 118, 114, 60, 23, 33, 38};
    }

    private static byte[] m3174() {
        return new byte[]{
            -75,
            -106,
            43,
            101,
            85,
            114,
            105,
            76,
            94,
            96,
            108,
            34,
            22,
            34,
            75,
            125,
            46,
            53,
            18,
            50,
            106,
            64,
            49,
            46,
            12,
            23,
            46,
            126,
            20,
            13,
            67,
            119,
            79,
            35
        };
    }

    private static byte[] m3175() {
        return new byte[]{
            -80,
            -102,
            41,
            113,
            80,
            107,
            110,
            88,
            83,
            101,
            96,
            55,
            22,
            43,
            69,
            119,
            38,
            56,
            23,
            51,
            104,
            71,
            52,
            48,
            11,
            77,
            35,
            62,
            24,
            3,
            67,
            114,
            65,
            45,
            13,
            87,
            16,
            62,
            74,
            12,
            46,
            84,
            80,
            108
        };
    }

    private static byte[] m3176() {
        return new byte[]{-80, -106, 40, 29, 80, 32};
    }

    private static byte[] m3177() {
        return new byte[]{-80, -106, 40, 29, 80, 32};
    }

    private static byte[] m3178() {
        return new byte[]{-80, -106, 40, 24};
    }

    private static byte[] m3179() {
        return new byte[]{
            -76,
            -107,
            47,
            -108,
            90,
            110,
            105,
            123,
            95,
            125,
            111,
            42,
            16,
            58,
            68,
            108,
            33,
            120,
            19,
            33,
            110,
            90,
            62,
            32,
            12,
            15,
            47,
            59,
            23,
            75,
            69,
            100,
            64,
            40,
            10,
            87,
            20,
            99,
            76,
            72,
            36,
            82,
            87,
            106,
            105,
            75,
            93,
            51,
            109,
            41,
            19,
            55,
            68,
            41,
            34,
            -79,
            21,
            44,
            101,
            2
        };
    }

    private static int m3180(int par0, int par1) {
        return par0 ^ par1;
    }
}
