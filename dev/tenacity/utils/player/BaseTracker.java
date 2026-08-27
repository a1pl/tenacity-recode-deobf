package dev.tenacity.utils.player;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class BaseTracker {
    private Vec3 f953;
    private static int f954;
    private transient int f955;
    private static String f956 = ByteBuffer.wrap(m886()).asCharBuffer().toString();
    private static String[] f957 = new String[19];

    public BaseTracker() {
        super(new Vec3(var3, var5, var7));
        int var10 = 348555852 ^ 1497258446;
        
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        Vec3 var2 = new Vec3(var3, var5, var7);
        
        var10 = m887(var10, 1040408151);
        var10 = 189923561 ^ 1365494474 ^ Integer.parseInt("701122550");
        this.f955 = 782512911 ^ f954;
        var10 = 1217337999 ^ var10;
        var10 = 1919597694 ^ var10;
    }

    public BaseTracker(Vec3 par0) {
        super();
        int var7 = 340882521 ^ 1562020021;
        
        
        var7 = m887(var7, 672796150);
        var7 = 114932180 ^ 1312952120 ^ Integer.parseInt("701122550");
        this.f955 = 782512911 ^ f954;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 210674291:
                    var7 ^= 527946090;
                case 1409475726:
                    var7 = 1879677575 ^ var7;
                    BaseTracker var4 = this;
                    Vec3 var3 = par0;
                    var4.f953 = var3;
                    var7 = 950514675 ^ var7;
                    return;
                case 1078839194:
                    break;
                case 1176535717:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public Vec3 getBase() {
        int var5 = 59947142 ^ 14093534 ^ 1280578339;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2022521818) {
            var5 = 633279026 ^ var5;
            BaseTracker var1 = this;
            return var1.f953;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2022521818) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (235347660 ^ var5)) {
                int var10000 = 735603521 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1433774667
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1886641509 ^ var5)) {
                    var10000 = 1287898356 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setBase(Vec3 par0) {
        int var6 = 1995666588 ^ 1299802976 ^ 1280578339;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1091541253) {
            var6 ^= 1186508578;
            BaseTracker var2 = this;
            Vec3 var3 = par0;
            var2.f953 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1959452695) {
                var6 = 87325016 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1091541253) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (592563637 ^ var6)) {
                int var10000 = 1865873930 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1959452695
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1397161600 ^ var6)) {
                    var10000 = 1212935878 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public void setBaseFrom(Entity par0) {
        int var14 = 1476212813 ^ 1954841300 ^ 1280578339;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2037206483) {
            var14 ^= 1301358960;
            BaseTracker var2 = this;
            Entity var4 = par0;
            double var7 = var4.posX;
            Entity var5 = par0;
            double var9 = var5.posY;
            Entity var6 = par0;
            double var11 = var6.posZ;
            Vec3 var3 = new Vec3(var7, var9, var11);
            var2.f953 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 367265361) {
                var14 = 62006049 ^ var14;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 2037206483) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (744951364 ^ var14)) {
                int var10000 = 859656356 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 367265361
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (349223611 ^ var14)) {
                    var10000 = 1419242546 ^ var14;
                    throw new IOException();
                }
            }
        }
    }

    public Vec3 handlePacket(Packet<?> par0, World par1, Entity par2) {
        int var144;
        label371: {
            label370: {
                label369: {
                    label368: {
                        label367: {
                            label409: {
                                label410: {
                                    label364: {
                                        var144 = 2108917613 ^ 617693098 ^ 1280578339;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1447731424) {
                                            var144 = 629945590 ^ var144;
                                            Entity var4 = par2;
                                            if (var4 == null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -2049640303) {
                                                    var144 = 871544797 ^ var144;
                                                    return null;
                                                }
                                                break label370;
                                            }

                                            var144 = m887(var144, 1000773598);
                                            Packet var22 = par0;
                                            byte var23 = (byte)((var22 instanceof S14PacketEntity) ? 1 : 0);
                                            if (var23 != (186386636 ^ var144)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1491093088) {
                                                    break label409;
                                                }

                                                var144 ^= 795231913;
                                                Packet var45 = par0;
                                                S14PacketEntity var46 = (S14PacketEntity)var45;
                                                S14PacketEntity var128 = var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 600994601) {
                                                    break label409;
                                                }

                                                var144 ^= 1753206807;
                                                S14PacketEntity var47 = var128;
                                                World var64 = par1;
                                                Entity var48 = var47.getEntity(var64);
                                                Entity var130 = var48;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1613558674) {
                                                    break label367;
                                                }

                                                var144 = 1641674886 ^ var144;
                                                Entity var49 = var130;
                                                if (var49 == null) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var144)) {
                                                            case 148581028:
                                                                var144 = 1828199311 ^ var144;
                                                                return null;
                                                            case 302883718:
                                                            default:
                                                                break label371;
                                                            case 1370489599:
                                                                break;
                                                            case 1514706257:
                                                                return null;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1860384673) {
                                                    break label371;
                                                }

                                                var144 = 1197276823 ^ var144;
                                                Entity var50 = var130;
                                                int var51 = var50.getEntityId();
                                                Entity var65 = par2;
                                                int var66 = var65.getEntityId();
                                                if (var51 != var66) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1409598235) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1409598235
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                != (1198630527 ^ var144)
                                                        );

                                                        int var175 = 975539624 ^ var144;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var144 = 732226840 ^ var144;
                                                    return null;
                                                }

                                                var144 = m887(var144, 1202842004);
                                                BaseTracker var52 = this;
                                                Vec3 var53 = var52.f953;
                                                S14PacketEntity var67 = var128;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1770753977) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 7620275) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                            == (1177575274 ^ var144)) {
                                                            int var172 = 863195821 ^ var144;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                    == -2074052174
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                    == (2086806611 ^ var144)) {
                                                                var172 = 1543763350 ^ var144;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                        == 1770753977
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                        == (1524128132 ^ var144)) {
                                                                    var172 = 1311353641 ^ var144;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var144 = 1709072205 ^ var144;
                                                byte var68 = var67.func_149062_c();
                                                double var69 = var68;
                                                double var7 = 32.0;
                                                double var71 = var69 / var7;
                                                S14PacketEntity var85 = var128;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1199142354) {
                                                    break label369;
                                                }

                                                var144 = 222925916 ^ var144;
                                                byte var86 = var85.func_149061_d();
                                                double var87 = var86;
                                                double var11 = 32.0;
                                                double var89 = var87 / var11;
                                                S14PacketEntity var105 = var128;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 758503218) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 758503218) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                            != (771456192 ^ var144)
                                                    );

                                                    int var167 = 713521173 ^ var144;
                                                    throw new RuntimeException("double");
                                                }

                                                var144 = 1777988843 ^ var144;
                                                byte var106 = var105.func_149064_e();
                                                double var107 = var106;
                                                double var15 = 32.0;
                                                double var109 = var107 / var15;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1660579945) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1660579945) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                            != (308576605 ^ var144)
                                                    );

                                                    int var166 = 1733160260 ^ var144;
                                                    throw new RuntimeException("double");
                                                }

                                                var144 = 898605105 ^ var144;
                                                Vec3 var54 = var53.addVector(var71, var89, var109);
                                                Vec3 var21 = var54;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -829984288) {
                                                    var144 = 1701877313 ^ var144;
                                                    BaseTracker var55 = this;
                                                    Vec3 var73 = var21;
                                                    var55.f953 = var73;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -452738069) {
                                                        var144 = 1565565136 ^ var144;
                                                        return var21;
                                                    }
                                                    break label369;
                                                }
                                                break label410;
                                            }

                                            label360:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var144)) {
                                                    case 92690967:
                                                        var144 ^= 1766438000;
                                                    case 714885741:
                                                        break label360;
                                                    case 965090171:
                                                        break;
                                                    case 2132181354:
                                                    default:
                                                        break label364;
                                                }
                                            }

                                            Packet var24 = par0;
                                            byte var25 = (byte)((var24 instanceof S18PacketEntityTeleport) ? 1 : 0);
                                            if (var25 != (1649786044 ^ var144)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 313386467) {
                                                    var144 ^= 412735814;
                                                    Packet var37 = par0;
                                                    S18PacketEntityTeleport var38 = (S18PacketEntityTeleport)var37;
                                                    S18PacketEntityTeleport var127 = var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -698142765) {
                                                        var144 = 900816118 ^ var144;
                                                        S18PacketEntityTeleport var39 = var127;
                                                        int var40 = var39.getEntityId();
                                                        Entity var61 = par2;
                                                        int var62 = var61.getEntityId();
                                                        if (var40 != var62) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 2078918754
                                                                )
                                                             {
                                                                var144 = 535901754 ^ var144;
                                                                return null;
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                        != 2078918754
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                    != (1074669038 ^ var144)
                                                            );

                                                            int var164 = 1236248403 ^ var144;
                                                            throw new IOException("double");
                                                        }

                                                        var144 = m887(var144, 1944592376);
                                                        S18PacketEntityTeleport var79 = var127;
                                                        int var80 = var79.getX();
                                                        double var81 = var80;
                                                        double var97 = 32.0;
                                                        double var83 = var81 / var97;
                                                        S18PacketEntityTeleport var99 = var127;
                                                        int var100 = var99.getY();
                                                        double var101 = var100;
                                                        double var117 = 32.0;
                                                        double var103 = var101 / var117;
                                                        S18PacketEntityTeleport var119 = var127;
                                                        int var120 = var119.getZ();
                                                        double var121 = var120;
                                                        double var125 = 32.0;
                                                        double var123 = var121 / var125;
                                                        Vec3 var41 = new Vec3(var83, var103, var123);
                                                        Vec3 var129 = var41;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != -458672223) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                        != -458672223
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                    != (1313690226 ^ var144)
                                                            );

                                                            int var163 = 1370283613 ^ var144;
                                                            throw new IOException("double");
                                                        }

                                                        var144 = 831924215 ^ var144;
                                                        BaseTracker var42 = this;
                                                        Vec3 var63 = var129;
                                                        var42.f953 = var63;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 1746405400) {
                                                            var144 = 1440963500 ^ var144;
                                                            return var129;
                                                        }
                                                        break label370;
                                                    }
                                                }
                                                break label368;
                                            }

                                            label352:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var144)) {
                                                    case 213712812:
                                                    default:
                                                        break label410;
                                                    case 243695609:
                                                        var144 ^= 1139619212;
                                                        break label352;
                                                    case 732616612:
                                                        break;
                                                    case 1166200793:
                                                        break label352;
                                                }
                                            }

                                            Packet var26 = par0;
                                            byte var27 = (byte)((var26 instanceof S0FPacketSpawnMob) ? 1 : 0);
                                            if (var27 == (565741872 ^ var144)) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var144)) {
                                                        case 22390901:
                                                            var144 = 999610054 ^ var144;
                                                            return null;
                                                        case 699753518:
                                                            return null;
                                                        case 1925246042:
                                                            break;
                                                        case 1929229964:
                                                        default:
                                                            break label409;
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 230967681) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 230967681) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != (2086108072 ^ var144)
                                                );

                                                int var157 = 1831315627 ^ var144;
                                                throw new IllegalAccessException("double");
                                            }

                                            var144 = 850333373 ^ var144;
                                            Packet var28 = par0;
                                            S0FPacketSpawnMob var29 = (S0FPacketSpawnMob)var28;
                                            S0FPacketSpawnMob var19 = var29;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1732494232) {
                                                var144 = 1176662145 ^ var144;
                                                S0FPacketSpawnMob var30 = var19;
                                                int var31 = var30.getEntityID();
                                                Entity var5 = par2;
                                                int var59 = var5.getEntityId();
                                                if (var31 == var59) {
                                                    label323:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var144)) {
                                                            case 85515154:
                                                                var144 ^= 1194273717;
                                                                break label323;
                                                            case 1543927161:
                                                            default:
                                                                break label367;
                                                            case 2106249417:
                                                                break label323;
                                                            case 2121362611:
                                                        }
                                                    }

                                                    S0FPacketSpawnMob var6 = var19;
                                                    int var74 = var6.getX();
                                                    double var75 = var74;
                                                    double var9 = 32.0;
                                                    double var77 = var75 / var9;
                                                    S0FPacketSpawnMob var91 = var19;
                                                    int var92 = var91.getY();
                                                    double var93 = var92;
                                                    double var13 = 32.0;
                                                    double var95 = var93 / var13;
                                                    S0FPacketSpawnMob var111 = var19;
                                                    int var112 = var111.getZ();
                                                    double var113 = var112;
                                                    double var17 = 32.0;
                                                    double var115 = var113 / var17;
                                                    Vec3 var33 = new Vec3(var77, var95, var115);
                                                    Vec3 var20 = var33;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1864964664) {
                                                        var144 = 219722385 ^ var144;
                                                        BaseTracker var34 = this;
                                                        Vec3 var60 = var20;
                                                        var34.f953 = var60;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -132943552) {
                                                            var144 = 2089707651 ^ var144;
                                                            return var20;
                                                        }
                                                        break label369;
                                                    }
                                                    break label368;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1448101790) {
                                                    var144 = 893091802 ^ var144;
                                                    return null;
                                                }
                                                break label364;
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 260490601) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1920585115 ^ var144)) {
                                                int var10000 = 1153482050 ^ var144;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 440485496
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                        == (678856668 ^ var144)) {
                                                    var10000 = 237084636 ^ var144;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1447731424
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                            == (100499540 ^ var144)) {
                                                        var10000 = 43980070 ^ var144;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -1732494232
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144)
                                                                == (1875296810 ^ var144)) {
                                                            var10000 = 144447353 ^ var144;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != -1448101790) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != (2020264752 ^ var144));

                                    int var156 = 1437887949 ^ var144;
                                    throw new IOException("double");
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != -829984288) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != (1873882141 ^ var144));

                                int var165 = 1290556845 ^ var144;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1491093088) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (305933305 ^ var144)) {
                                    int var179 = 36933483 ^ var144;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 600994601
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1088630032 ^ var144)) {
                                        var179 = 1913058739 ^ var144;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1613558674) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (961534870 ^ var144)) {
                                int var177 = 934732083 ^ var144;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -782041168
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (335750247 ^ var144)) {
                                    var177 = 819177334 ^ var144;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != -1864964664) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1787276081 ^ var144)) {
                            int var158 = 62228362 ^ var144;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 313386467
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (612435804 ^ var144)) {
                                var158 = 237828636 ^ var144;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -956115590
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (305009160 ^ var144)) {
                                    var158 = 360596667 ^ var144;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 476067163
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (65480512 ^ var144)) {
                                        var158 = 1626673288 ^ var144;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -698142765
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (755327166 ^ var144)) {
                                            var158 = 612699630 ^ var144;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 153349082) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1447165184 ^ var144)) {
                        int var168 = 587318649 ^ var144;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 1199142354
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (739713084 ^ var144)) {
                            var168 = 1343552871 ^ var144;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -452738069
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (423391915 ^ var144)) {
                                var168 = 477007073 ^ var144;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == -132943552
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1687976561 ^ var144)) {
                                    var168 = 38669456 ^ var144;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != -2049640303) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (159138037 ^ var144)) {
                    int var181 = 2039969625 ^ var144;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == 1746405400
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) == (1843381973 ^ var144)) {
                        var181 = 302483660 ^ var144;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != 1860384673) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var144) != (441312835 ^ var144));

        int var176 = 1616097560 ^ var144;
        throw new IllegalAccessException("double");
    }

    static {
        f957[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f957[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f957[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f957[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f957[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f957[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f957[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f957[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f957[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f957[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f957[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f957[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f957[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f957[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f957[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f957[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f957[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f957[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f957[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(6359479240250371527L).nextInt();
        f954 = -1296651711 ^ var3;
    }

    public static String uenoakrlbr(byte[] par0, int par1) {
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
        String var29 = f956;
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
                byte[] var85 = var11;
                Charset var89 = StandardCharsets.UTF_16BE;
                return new String(var85, var89);
            }

            byte[] var35 = var11;
            int var67 = var12;
            byte var86 = var35[var67];
            byte[] var90 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var91 = var90[var92];
            int var87 = var86 ^ var91;
            byte var88 = (byte)var87;
            var35[var67] = var88;
            var12++;
        }
    }

    private static byte[] m886() {
        return new byte[0];
    }

    private static int m887(int par0, int par1) {
        return par1 ^ par0;
    }
}
