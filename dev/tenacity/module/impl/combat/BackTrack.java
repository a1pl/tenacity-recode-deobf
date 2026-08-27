package dev.tenacity.module.impl.combat;


import dev.tenacity.utils.player.BaseTracker;
import dev.tenacity.event.impl.player.AttackEvent;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.ThreadQuickExitException;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class BackTrack extends Module {
    private static final Vec3 f1726;
    private NumberSetting f1727;
    private NumberSetting f1728;
    private NumberSetting f1729;
    private NumberSetting f1730;
    private NumberSetting f1731;
    private NumberSetting f1732;
    private BooleanSetting f1733;
    private Queue<BackTrack.TimedPacket> f1734;
    private Object f1735;
    private BaseTracker f1736;
    private volatile EntityPlayer f1737;
    private volatile long f1738;
    private static int f1739;
    private transient int f1740;
    private static String[] f1741 = new String[13];

    public BackTrack() {
        super("BackTrack", Category.COMBAT, "Delays inbound packets while tracking the last attacked player.");
        int var106 = 860423608 ^ 1774170219;
        
        String var2 = "BackTrack";
        Category var3 = Category.COMBAT;
        String var4 = "Delays inbound packets while tracking the last attacked player.";
        
        var106 = m1550(var106, 59691649);
        var106 = 567405166 ^ 1253839736 ^ Integer.parseInt("840277572");
        this.f1740 = 141918104 ^ f1739;
        var106 = m1550(var106, 1768093715);
        var106 = 51256559 ^ var106;
        BackTrack var13 = this;
        String var36 = "Min latency";
        double var5 = 50.0;
        double var7 = 1000.0;
        double var9 = 10.0;
        double var11 = 10.0;
        NumberSetting var24 = new NumberSetting(var36, var5, var7, var9, var11);
        var13.f1727 = var24;
        var106 = 1053837303 ^ var106;
        BackTrack var14 = this;
        String var37 = "Max latency";
        double var50 = 100.0;
        double var75 = 1000.0;
        double var85 = 10.0;
        double var95 = 10.0;
        NumberSetting var25 = new NumberSetting(var37, var50, var75, var85, var95);
        var14.f1728 = var25;
        var106 = 1258574290 ^ var106;
        BackTrack var15 = this;
        String var38 = "Min distance";
        double var52 = 0.0;
        double var77 = 3.0;
        double var87 = 0.0;
        double var97 = 0.1;
        NumberSetting var26 = new NumberSetting(var38, var52, var77, var87, var97);
        var15.f1729 = var26;
        var106 = 345315666 ^ var106;
        BackTrack var16 = this;
        String var39 = "Max distance";
        double var54 = 6.0;
        double var79 = 10.0;
        double var89 = 0.0;
        double var99 = 0.1;
        NumberSetting var27 = new NumberSetting(var39, var54, var79, var89, var99);
        var16.f1730 = var27;
        var106 = 743396182 ^ var106;
        BackTrack var17 = this;
        String var40 = "Stop on target HurtTime";
        double var56 = -1.0;
        double var81 = 10.0;
        double var91 = -1.0;
        double var101 = 1.0;
        NumberSetting var28 = new NumberSetting(var40, var56, var81, var91, var101);
        var17.f1731 = var28;
        var106 = 316609052 ^ var106;
        BackTrack var18 = this;
        String var41 = "Stop on self HurtTime";
        double var58 = -1.0;
        double var83 = 10.0;
        double var93 = -1.0;
        double var103 = 1.0;
        NumberSetting var29 = new NumberSetting(var41, var58, var83, var93, var103);
        var18.f1732 = var29;
        var106 = 847726027 ^ var106;
        BackTrack var19 = this;
        String var42 = "Draw real position";
        boolean var60 = true;
        BooleanSetting var30 = new BooleanSetting(var42, var60);
        var19.f1733 = var30;
        var106 = 10394643 ^ var106;
        BackTrack var20 = this;
        ConcurrentLinkedQueue var31 = new ConcurrentLinkedQueue();
        var20.f1734 = var31;
        var106 = 1784046998 ^ var106;
        BackTrack var21 = this;
        Object var32 = new Object();
        var21.f1735 = var32;
        var106 = 1513208448 ^ var106;
        BackTrack var22 = this;
        BaseTracker var33 = new BaseTracker();
        var22.f1736 = var33;
        var106 = 817109767 ^ var106;
        BackTrack var23 = this;
        byte var34 = 7;
        Setting[] var35 = new Setting[var34];
        byte var43 = 0;
        BackTrack var61 = this;
        NumberSetting var62 = var61.f1727;
        var35[var43] = var62;
        byte var44 = 1;
        BackTrack var63 = this;
        NumberSetting var64 = var63.f1728;
        var35[var44] = var64;
        byte var45 = 2;
        BackTrack var65 = this;
        NumberSetting var66 = var65.f1729;
        var35[var45] = var66;
        byte var46 = 3;
        BackTrack var67 = this;
        NumberSetting var68 = var67.f1730;
        var35[var46] = var68;
        byte var47 = 4;
        BackTrack var69 = this;
        NumberSetting var70 = var69.f1731;
        var35[var47] = var70;
        byte var48 = 5;
        BackTrack var71 = this;
        NumberSetting var72 = var71.f1732;
        var35[var48] = var72;
        byte var49 = 6;
        BackTrack var73 = this;
        BooleanSetting var74 = var73.f1733;
        var35[var49] = var74;
        var23.addSettings(var35);
        var106 = 1851664929 ^ var106;
    }

    @Override
    public void onEnable() {
        int var6 = 343334351 ^ 198744599 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1597994345) {
            var6 ^= 1267193625;
            BackTrack var1 = this;
            var1.m1546();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 50449827) {
                var6 = 820667328 ^ var6;
                BackTrack var2 = this;
                var2.m1547();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2074946654) {
                    var6 = 1544142192 ^ var6;
                    BackTrack var3 = this;
                    var3.onEnable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1679767584) {
                        var6 = 456408653 ^ var6;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1679767584) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (233637901 ^ var6));

                    int var13 = 1192860277 ^ var6;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -2074946654) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (211467054 ^ var6));

                int var12 = 777262713 ^ var6;
                throw new IllegalAccessException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1597994345) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (231619255 ^ var6)) {
                int var10000 = 1705931740 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1111569848
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1909616078 ^ var6)) {
                    var10000 = 1595655057 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 50449827
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (311689416 ^ var6)) {
                        var10000 = 767100019 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var6 = 1145474298 ^ 317034164 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 391469531) {
            var6 ^= 503272220;
            BackTrack var1 = this;
            var1.m1543();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -122699461) {
                var6 ^= 2012252256;
                BackTrack var2 = this;
                var2.m1547();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1194033720) {
                    var6 = 1207505546 ^ var6;
                    BackTrack var3 = this;
                    var3.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2028148330) {
                        var6 = 821062456 ^ var6;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 2028148330) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (574834652 ^ var6));

                    int var12 = 1205465542 ^ var6;
                    throw new IllegalAccessException("double");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -10465365) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (14244261 ^ var6)) {
                int var10000 = 1972952423 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 391469531
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (601397624 ^ var6)) {
                    var10000 = 1658963516 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -122699461
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1544588133 ^ var6)) {
                        var10000 = 66155450 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1194033720
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1306608460 ^ var6)) {
                            var10000 = 1920678261 ^ var6;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }


    public void onAttackEvent(AttackEvent par0) {
        int var51 = 2114125561 ^ 922850036 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -363451453) {
            var51 = 2054027476 ^ var51;
            BackTrack var2 = this;
            byte var8 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var8 == (120012204 ^ var51)) {
                var51 = m1550(var51, 15792844);
            } else {
                label189: {
                    label188: {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 960097632) {
                            var51 = 442018811 ^ var51;
                            BackTrack var9 = this;
                            byte var10 = (byte)((var9.isInGame()) ? 1 : 0);
                            if (var10 == (494900823 ^ var51)) {
                                var51 = 447238455 ^ var51;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -335760712) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -335760712) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1915927339 ^ var51));

                                int var77 = 1183416167 ^ var51;
                                throw new IllegalAccessException("double");
                            }

                            var51 = 761278389 ^ var51;
                            AttackEvent var11 = par0;
                            EntityLivingBase var12 = var11.getTargetEntity();
                            byte var13 = (byte)((var12 instanceof EntityPlayer) ? 1 : 0);
                            if (var13 == (807385570 ^ var51)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2130850031) {
                                    var51 = 935886466 ^ var51;
                                    return;
                                }
                                break label188;
                            }

                            var51 ^= 1680561873;
                            BackTrack var14 = this;
                            var14.m1537();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1582859878) {
                                break label188;
                            }

                            var51 = 1371462943 ^ var51;
                            AttackEvent var15 = par0;
                            EntityLivingBase var16 = var15.getTargetEntity();
                            EntityPlayer var17 = (EntityPlayer)var16;
                            EntityPlayer var5 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 743543136) {
                                var51 = 1807985620 ^ var51;
                                EntityPlayer var18 = var5;
                                BackTrack var3 = this;
                                EntityPlayer var34 = var3.f1737;
                                if (var18 != var34) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1917636547) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1917636547) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1869835570 ^ var51));

                                        int var67 = 2012995818 ^ var51;
                                        throw new IllegalAccessException("double");
                                    }

                                    var51 = 8488115 ^ var51;
                                    BackTrack var19 = this;
                                    BaseTracker var20 = var19.f1736;
                                    EntityPlayer var35 = var5;
                                    var20.setBaseFrom(var35);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1983965787) {
                                        break label189;
                                    }

                                    var51 = 1415649525 ^ var51;
                                } else {
                                    var51 = 1424006214 ^ var51;
                                }

                                BackTrack var21 = this;
                                EntityPlayer var36 = var5;
                                var21.f1737 = var36;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -716689935) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -716689935) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1883001945 ^ var51));

                                    int var72 = 319676820 ^ var51;
                                    throw new IOException("double");
                                }

                                var51 = 1122745463 ^ var51;
                                Minecraft var22 = mc;
                                EntityPlayerSP var23 = var22.thePlayer;
                                EntityPlayer var37 = var5;
                                float var24 = var23.getDistanceToEntity(var37);
                                double var25 = var24;
                                double var6 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1038758325) {
                                    var51 = 347865462 ^ var51;
                                    double var27 = var6;
                                    BackTrack var4 = this;
                                    NumberSetting var41 = var4.f1729;
                                    Double var42 = var41.getValue();
                                    double var43 = var42;
                                    double var78;
                                    int var29 = (var78 = var27 - var43) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
                                    if (var29 < (1828632767 ^ var51)) {
                                        var51 = m1550(var51, 1295946367);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1744160251) {
                                        break label189;
                                    }

                                    var51 = 848794519 ^ var51;
                                    double var30 = var6;
                                    BackTrack var45 = this;
                                    NumberSetting var46 = var45.f1730;
                                    Double var47 = var46.getValue();
                                    double var48 = var47;
                                    double var79;
                                    int var32 = (var79 = var30 - var48) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1);
                                    if (var32 > (1583950632 ^ var51)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -213296830) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -213296830) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (98043939 ^ var51));

                                            int var69 = 1717447931 ^ var51;
                                            throw new RuntimeException("double");
                                        }

                                        var51 = 2141782504 ^ var51;
                                        return;
                                    }

                                    label177:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                            case 116104692:
                                                var51 ^= 582118097;
                                            case 155237353:
                                                break label177;
                                            case 762513056:
                                                break;
                                            case 1173752136:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 634377601) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (962035489 ^ var51)
                                                );

                                                int var68 = 1153014230 ^ var51;
                                                throw new IOException("double");
                                        }
                                    }

                                    BackTrack var33 = this;
                                    BackTrack var38 = this;
                                    long var39 = var38.m1539();
                                    var33.f1738 = var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -421916725) {
                                        var51 = 1482865481 ^ var51;
                                        return;
                                    }
                                }
                                break label188;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1052654336) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1240853244 ^ var51)) {
                                int var64 = 902200615 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 743543136
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (340667122 ^ var51)) {
                                    var64 = 1451101840 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 960097632
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (335013905 ^ var51)) {
                                        var64 = 1206626946 ^ var51;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -421916725) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1226050107 ^ var51)) {
                            int var73 = 1139912202 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2130850031
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (110470263 ^ var51)) {
                                var73 = 722146177 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1582859878
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (119282180 ^ var51)) {
                                    var73 = 1526695598 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1038758325
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1853771208 ^ var51)) {
                                        var73 = 1985311515 ^ var51;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1744160251) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1197872142 ^ var51)) {
                        int var70 = 1463996487 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1983965787
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1749266166 ^ var51)) {
                            var70 = 1018135283 ^ var51;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -363451453) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (113560766 ^ var51));

            int var10000 = 787571031 ^ var51;
            throw new IOException("double");
        }
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var54 = 2001559163 ^ 413685221 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -580577446) {
            var54 = 440115947 ^ var54;
            BackTrack var2 = this;
            var2.m1537();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 213385218) {
                label144: {
                    label143: {
                        label166: {
                            var54 = 1031821860 ^ var54;
                            BackTrack var11 = this;
                            EntityPlayer var12 = var11.f1737;
                            EntityPlayer var7 = var12;
                            label140:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -524627677) {
                                var54 = 2043396113 ^ var54;
                                BackTrack var13 = this;
                                byte var14 = (byte)((var13.isInGame()) ? 1 : 0);
                                if (var14 != (98343477 ^ var54)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 786747816) {
                                        break label166;
                                    }

                                    var54 = 1508957148 ^ var54;
                                    EntityPlayer var15 = var7;
                                    if (var15 != null) {
                                        var54 = 1573988816 ^ var54;
                                        BackTrack var16 = this;
                                        BaseTracker var17 = var16.f1736;
                                        Vec3 var18 = var17.getBase();
                                        Vec3 var8 = var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 267076040) {
                                            break label166;
                                        }

                                        var54 = 1035285472 ^ var54;
                                        Minecraft var19 = mc;
                                        EntityPlayerSP var20 = var19.thePlayer;
                                        Vec3 var3 = var8;
                                        double var32 = var3.xCoord;
                                        Vec3 var5 = var8;
                                        double var49 = var5.yCoord;
                                        Vec3 var6 = var8;
                                        double var51 = var6.zCoord;
                                        double var21 = var20.getDistance(var32, var49, var51);
                                        double var9 = var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -498934071) {
                                            break label143;
                                        }

                                        var54 = 379911456 ^ var54;
                                        double var23 = var9;
                                        BackTrack var4 = this;
                                        NumberSetting var40 = var4.f1729;
                                        Double var41 = var40.getValue();
                                        double var42 = var41;
                                        double var76;
                                        int var25 = (var76 = var23 - var42) == 0.0 ? 0 : (var76 < 0.0 ? -1 : 1);
                                        if (var25 >= (720152313 ^ var54)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1466251209) {
                                                break label166;
                                            }

                                            var54 = 1177958248 ^ var54;
                                            double var26 = var9;
                                            BackTrack var44 = this;
                                            NumberSetting var45 = var44.f1730;
                                            Double var46 = var45.getValue();
                                            double var47 = var46;
                                            double var77;
                                            int var28 = (var77 = var26 - var47) == 0.0 ? 0 : (var77 < 0.0 ? -1 : 1);
                                            if (var28 <= (1826263441 ^ var54)) {
                                                var54 = 395721940 ^ var54;
                                                break label144;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1725205643) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1725205643) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1238464674 ^ var54)
                                                );

                                                int var67 = 264954764 ^ var54;
                                                throw new RuntimeException("double");
                                            }

                                            var54 = 265110113 ^ var54;
                                        } else {
                                            var54 = 1241216265 ^ var54;
                                        }

                                        BackTrack var29 = this;
                                        long var34 = 0L;
                                        var29.f1738 = var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 415145859) {
                                            var54 = 408649397 ^ var54;
                                            break label144;
                                        }
                                        break label143;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -513667254) {
                                        break label140;
                                    }

                                    var54 = 373196314 ^ var54;
                                } else {
                                    var54 ^= 1338924486;
                                }

                                BackTrack var31 = this;
                                BackTrack var38 = this;
                                String var39 = var38.m1540();
                                var31.setSuffix(var39);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1352023962) {
                                    var54 = 763551840 ^ var54;
                                    return;
                                }
                                break label166;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -513667254) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (710387402 ^ var54)) {
                                    int var64 = 1938488574 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1015102619
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (537489081 ^ var54)) {
                                        var64 = 1595945477 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -524627677
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1477607893 ^ var54)) {
                                            var64 = 1949729378 ^ var54;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1466251209) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2110408285 ^ var54)) {
                                int var72 = 951582959 ^ var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1352023962
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1431162818 ^ var54)) {
                                    var72 = 288303584 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 267076040
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1781060772 ^ var54)) {
                                        var72 = 646619466 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 786747816
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (37429315 ^ var54)) {
                                            var72 = 1435409389 ^ var54;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 415145859) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1749932141 ^ var54)) {
                            int var70 = 588072970 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -498934071
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1326183502 ^ var54)) {
                                var70 = 619943945 ^ var54;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                BackTrack var30 = this;
                BackTrack var36 = this;
                String var37 = var36.m1540();
                var30.setSuffix(var37);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -630887893) {
                    var54 = 1935308263 ^ var54;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -630887893) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2087351628 ^ var54)) {
                            int var68 = 2141019410 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1085719824
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1882938469 ^ var54)) {
                                var68 = 1104737182 ^ var54;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 213385218) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (101330017 ^ var54));

                int var63 = 1616523351 ^ var54;
                throw new IllegalAccessException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -580577446) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (477074740 ^ var54));

            int var10000 = 945150141 ^ var54;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var15 = 128358487 ^ 2082420739 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 2139113738) {
            var15 ^= 1454101094;
            TickEvent var2 = par0;
            byte var4 = (byte)((var2.isPre()) ? 1 : 0);
            if (var4 == (425450311 ^ var15)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -891364808) {
                    var15 = 1567065953 ^ var15;
                    return;
                }
            } else {
                var15 = 49746774 ^ var15;
                BackTrack var5 = this;
                var5.m1542();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -580501368) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -580501368) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1371524813 ^ var15));

                    int var21 = 1699083512 ^ var15;
                    throw new IllegalAccessException("double");
                }

                var15 = 1562693789 ^ var15;
                BackTrack var6 = this;
                byte var7 = (byte)((var6.m1545()) ? 1 : 0);
                if (var7 == (1183324300 ^ var15)) {
                    var15 = 860192845 ^ var15;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 876659810) {
                    var15 ^= 2127500263;
                    BackTrack var8 = this;
                    EntityPlayer var9 = var8.f1737;
                    if (var9 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1036493991) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1036493991) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1869540514 ^ var15));

                            int var10000 = 1081010047 ^ var15;
                            throw new IllegalAccessException("double");
                        }

                        var15 ^= 761522891;
                        BackTrack var10 = this;
                        BaseTracker var11 = var10.f1736;
                        BackTrack var3 = this;
                        EntityPlayer var12 = var3.f1737;
                        var11.setBaseFrom(var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1457058560) {
                            var15 = 1625913697 ^ var15;
                            return;
                        }
                    } else {
                        label89:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                case 218734168:
                                    var15 = 1300927402 ^ var15;
                                    return;
                                case 235361699:
                                    break;
                                case 2032671396:
                                default:
                                    break label89;
                                case 2079310254:
                                    return;
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 876659810) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2048739360 ^ var15)) {
                int var22 = 939274128 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 568516914
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (512022785 ^ var15)) {
                    var22 = 611650429 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1457058560
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (617790098 ^ var15)) {
                        var22 = 1019634572 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -891364808
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (253028642 ^ var15)) {
                            var22 = 1493845221 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 2139113738
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1840639577 ^ var15)) {
                                var22 = 426743258 ^ var15;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var61 = 2076899195 ^ 907105270 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -862949437) {
            var61 = 302887009 ^ var61;
            BackTrack var2 = this;
            byte var8 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var8 == (1805630873 ^ var61)) {
                var61 = m1550(var61, 2057044893);
            } else {
                label453: {
                    label452: {
                        label451: {
                            label507: {
                                label449: {
                                    label448: {
                                        label477: {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1560145099) {
                                                var61 ^= 93170915;
                                                BackTrack var9 = this;
                                                byte var10 = (byte)((var9.isInGame()) ? 1 : 0);
                                                if (var10 == (1846677882 ^ var61)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1888521171) {
                                                        var61 = 2131865470 ^ var61;
                                                        return;
                                                    }
                                                    break label452;
                                                }

                                                var61 = 937270709 ^ var61;
                                                ReceivePacketEvent var11 = par0;
                                                Packet var12 = var11.getPacket();
                                                Packet var6 = var12;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -830708102) {
                                                    break label477;
                                                }

                                                var61 = 856720816 ^ var61;
                                                Packet var13 = var6;
                                                if (var13 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1459112955) {
                                                        var61 = 1110618134 ^ var61;
                                                        return;
                                                    }
                                                    break label452;
                                                }

                                                label444:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                        case 11253711:
                                                            break;
                                                        case 252725433:
                                                            var61 ^= 1481214937;
                                                        case 465964037:
                                                            break label444;
                                                        case 1894512911:
                                                        default:
                                                            break label448;
                                                    }
                                                }

                                                BackTrack var14 = this;
                                                EntityPlayer var15 = var14.f1737;
                                                EntityPlayer var7 = var15;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1800137423) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1800137423) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (149172670 ^ var61)
                                                    );

                                                    int var101 = 753529985 ^ var61;
                                                    throw new IOException("double");
                                                }

                                                var61 ^= 1515074524;
                                                EntityPlayer var16 = var7;
                                                if (var16 != null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1187351507) {
                                                        break label452;
                                                    }

                                                    var61 = 2127800368 ^ var61;
                                                    BackTrack var17 = this;
                                                    EntityPlayer var3 = var7;
                                                    byte var18 = (byte)((var17.m1534(var3)) ? 1 : 0);
                                                    if (var18 != (369826122 ^ var61)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1336358320) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != -1336358320
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    != (25123212 ^ var61)
                                                            );

                                                            int var80 = 660929746 ^ var61;
                                                            throw new IOException("double");
                                                        }

                                                        var61 = 1845348261 ^ var61;
                                                        BackTrack var19 = this;
                                                        var19.m1543();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -541657221) {
                                                            var61 = 1664764437 ^ var61;
                                                            return;
                                                        }
                                                        break label448;
                                                    }

                                                    var61 = m1550(var61, 1257032361);
                                                } else {
                                                    label435:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                            case 186892036:
                                                                var61 ^= 876569241;
                                                            case 271714658:
                                                                break label435;
                                                            case 1402775829:
                                                            default:
                                                                break label449;
                                                            case 1448040423:
                                                        }
                                                    }
                                                }

                                                Minecraft var20 = mc;
                                                EntityPlayerSP var21 = var20.thePlayer;
                                                int var22 = var21.ticksExisted;
                                                byte var51 = (byte)(1558696951 ^ var61);
                                                if (var22 < var51) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -415326438) {
                                                        var61 = 1680395491 ^ var61;
                                                        BackTrack var23 = this;
                                                        var23.m1546();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -965150719) {
                                                            var61 = 1310136575 ^ var61;
                                                            return;
                                                        }

                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -965150719
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                != (1462103046 ^ var61)
                                                        );

                                                        int var100 = 1043026004 ^ var61;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                    break label453;
                                                }

                                                label427:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                        case 67204704:
                                                            var61 ^= 172827698;
                                                        case 1112870185:
                                                            break label427;
                                                        case 1477381176:
                                                            break;
                                                        case 1585491058:
                                                        default:
                                                            break label507;
                                                    }
                                                }

                                                EntityPlayer var24 = var7;
                                                if (var24 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1252540790) {
                                                        var61 ^= 1776673766;
                                                        BackTrack var50 = this;
                                                        var50.m1543();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -92757575) {
                                                            var61 = 1369770328 ^ var61;
                                                            return;
                                                        }
                                                        break label449;
                                                    }
                                                } else {
                                                    label475: {
                                                        var61 = 851649810 ^ var61;
                                                        Packet var25 = var6;
                                                        byte var26 = (byte)((var25 instanceof S08PacketPlayerPosLook) ? 1 : 0);
                                                        if (var26 == (1684656835 ^ var61)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 592352795) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != 592352795
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != (852103095 ^ var61)
                                                                );

                                                                int var93 = 1317621491 ^ var61;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var61 = 1858057830 ^ var61;
                                                            Packet var27 = var6;
                                                            byte var28 = (byte)((var27 instanceof S40PacketDisconnect) ? 1 : 0);
                                                            if (var28 == (181822629 ^ var61)) {
                                                                var61 = m1550(var61, 690746806);
                                                                Packet var29 = var6;
                                                                byte var30 = (byte)((var29 instanceof S13PacketDestroyEntities) ? 1 : 0);
                                                                if (var30 != (603820307 ^ var61)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != 535595161) {
                                                                        break label452;
                                                                    }

                                                                    var61 ^= 1308330578;
                                                                    BackTrack var31 = this;
                                                                    Packet var52 = var6;
                                                                    S13PacketDestroyEntities var53 = (S13PacketDestroyEntities)var52;
                                                                    EntityPlayer var4 = var7;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != 1882249739) {
                                                                        break label448;
                                                                    }

                                                                    var61 ^= 1954978552;
                                                                    byte var32 = (byte)((var31.m1535(var53, var4)) ? 1 : 0);
                                                                    if (var32 != (444629433 ^ var61)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != -737931832) {
                                                                            break label451;
                                                                        }

                                                                        var61 ^= 819740228;
                                                                        BackTrack var33 = this;
                                                                        var33.m1543();
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            == 1390804969) {
                                                                            var61 ^= 709413081;
                                                                            BackTrack var34 = this;
                                                                            var34.m1547();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                == 10729760) {
                                                                                var61 = 285125879 ^ var61;
                                                                                return;
                                                                            }
                                                                        }
                                                                        break label507;
                                                                    }

                                                                    var61 ^= 256349188;
                                                                } else {
                                                                    label413:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                                            case 96168681:
                                                                                var61 ^= 909804718;
                                                                                break label413;
                                                                            case 461113425:
                                                                            default:
                                                                                break label451;
                                                                            case 890450492:
                                                                                break;
                                                                            case 2074669236:
                                                                                break label413;
                                                                        }
                                                                    }
                                                                }

                                                                label471: {
                                                                    Packet var35 = var6;
                                                                    byte var36 = (byte)((var35 instanceof S14PacketEntity) ? 1 : 0);
                                                                    if (var36 == (365368765 ^ var61)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != -1372017176) {
                                                                            break label452;
                                                                        }

                                                                        var61 ^= 1814943467;
                                                                        Packet var37 = var6;
                                                                        byte var38 = (byte)((var37 instanceof S18PacketEntityTeleport) ? 1 : 0);
                                                                        if (var38 == (2045428566 ^ var61)) {
                                                                            var61 = m1550(var61, 67490572);
                                                                            break label471;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != -816440653) {
                                                                            break label451;
                                                                        }

                                                                        var61 ^= 796003773;
                                                                    } else {
                                                                        label404:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var61
                                                                            )) {
                                                                                case 171028441:
                                                                                    var61 ^= 1130355542;
                                                                                    break label404;
                                                                                case 423741234:
                                                                                default:
                                                                                    break label452;
                                                                                case 1811641525:
                                                                                    break label404;
                                                                                case 1886265282:
                                                                            }
                                                                        }
                                                                    }

                                                                    BackTrack var39 = this;
                                                                    BaseTracker var40 = var39.f1736;
                                                                    Packet var54 = var6;
                                                                    Minecraft var57 = mc;
                                                                    WorldClient var58 = var57.theWorld;
                                                                    EntityPlayer var5 = var7;
                                                                    Vec3 var41 = var40.handlePacket(var54, var58, var5);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != -1262061734) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                    != -1262061734
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                != (1567133109 ^ var61)
                                                                        );

                                                                        int var92 = 2142713087 ^ var61;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var61 ^= 729276081;
                                                                }

                                                                ReceivePacketEvent var42 = par0;
                                                                byte var43 = (byte)((var42.isCancelled()) ? 1 : 0);
                                                                if (var43 != (2112819290 ^ var61)) {
                                                                    var61 = 1523461317 ^ var61;
                                                                    return;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    != -277314861) {
                                                                    break label453;
                                                                }

                                                                var61 ^= 1202410822;
                                                                BackTrack var44 = this;
                                                                Packet var55 = var6;
                                                                byte var45 = (byte)((var44.m1536(var55)) ? 1 : 0);
                                                                if (var45 != (977552668 ^ var61)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != -769513247) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                    != -769513247
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                != (145176669 ^ var61)
                                                                        );

                                                                        int var91 = 742719664 ^ var61;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var61 = 493189507 ^ var61;
                                                                    return;
                                                                }

                                                                label392:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                                        case 14974882:
                                                                            var61 ^= 1975754117;
                                                                            break label392;
                                                                        case 153737466:
                                                                        default:
                                                                            break label475;
                                                                        case 1351533713:
                                                                            break;
                                                                        case 1518114531:
                                                                            break label392;
                                                                    }
                                                                }

                                                                BackTrack var46 = this;
                                                                Packet var56 = var6;
                                                                var46.m1541(var56);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    != 2084488394) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                                != 2084488394
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != (774853457 ^ var61)
                                                                    );

                                                                    int var90 = 115756509 ^ var61;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var61 ^= 373213687;
                                                                ReceivePacketEvent var47 = par0;
                                                                var47.cancel();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    == -842495118) {
                                                                    var61 = 827889612 ^ var61;
                                                                    return;
                                                                }
                                                                break label507;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1454581032) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                            != 1454581032
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != (553432264 ^ var61)
                                                                );

                                                                int var81 = 569380275 ^ var61;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var61 = 1122510398 ^ var61;
                                                        } else {
                                                            var61 = 743936088 ^ var61;
                                                        }

                                                        BackTrack var48 = this;
                                                        var48.m1543();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1106384090) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != 1106384090
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    != (2002376449 ^ var61)
                                                            );

                                                            int var94 = 1197490549 ^ var61;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var61 = 1436170791 ^ var61;
                                                        BackTrack var49 = this;
                                                        var49.m1547();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -316422688) {
                                                            var61 = 280804168 ^ var61;
                                                            return;
                                                        }
                                                        break label477;
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1252540790) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1031859717 ^ var61)) {
                                                    int var95 = 1978071649 ^ var61;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1560145099
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                            == (2120730133 ^ var61)) {
                                                        var95 = 1941623051 ^ var61;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -830708102) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1569536600 ^ var61)) {
                                                int var102 = 806087286 ^ var61;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -316422688
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (665588066 ^ var61)) {
                                                    var102 = 389811002 ^ var61;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1198377801
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                            == (3436732 ^ var61)) {
                                                        var102 = 967882956 ^ var61;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1882249739) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (81427166 ^ var61)) {
                                            int var82 = 1358873250 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -541657221
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1051710252 ^ var61)) {
                                                var82 = 1248613402 ^ var61;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -92757575) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (464158712 ^ var61));

                                int var97 = 1205816843 ^ var61;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -966481968) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1101315277 ^ var61)) {
                                    int var86 = 931491024 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 10729760
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (141787157 ^ var61)) {
                                        var86 = 178726782 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -842495118
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (551283219 ^ var61)) {
                                            var86 = 415406268 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1390804969
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1501759184 ^ var61)) {
                                                var86 = 344131772 ^ var61;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -816440653) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2049981261 ^ var61)) {
                                int var84 = 1789528847 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -737931832
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (814045245 ^ var61)) {
                                    var84 = 2081177141 ^ var61;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 535595161) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1732642373 ^ var61)) {
                            int var105 = 838129079 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1888521171
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2112482695 ^ var61)) {
                                var105 = 636197850 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1372017176
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1891193013 ^ var61)) {
                                    var105 = 1459596132 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1459112955
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1245918459 ^ var61)) {
                                        var105 = 206213456 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1187351507
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (784216811 ^ var61)) {
                                            var105 = 249957870 ^ var61;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -277314861) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1462372465 ^ var61)) {
                        int var98 = 2084288767 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -415326438
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1972757580 ^ var61)) {
                            var98 = 1528402488 ^ var61;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -862949437) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (242362884 ^ var61));

            int var10000 = 519672143 ^ var61;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var8 = 497847682 ^ 271919042 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -830465623) {
            var8 ^= 1539137307;
            WorldEvent var2 = par0;
            byte var3 = (byte)((var2 instanceof WorldEvent.Unload) ? 1 : 0);
            if (var3 == (1651334190 ^ var8)) {
                var8 = m1550(var8, 71225690);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 325771635) {
                var8 ^= 131378434;
                BackTrack var4 = this;
                var4.m1543();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 768575843) {
                    var8 ^= 1487503946;
                    BackTrack var5 = this;
                    var5.m1547();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -394028239) {
                        var8 = 1531182610 ^ var8;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -830465623) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (192053341 ^ var8)) {
                int var10000 = 1595069132 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 849111971
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1096342426 ^ var8)) {
                    var10000 = 920991969 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -394028239
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1171655361 ^ var8)) {
                        var10000 = 1670670714 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 768575843
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (979749771 ^ var8)) {
                            var10000 = 1909738172 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 325771635
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1321789422 ^ var8)) {
                                var10000 = 589379892 ^ var8;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }


    public void onRender3DEvent(Render3DEvent par0) {
        int var128 = 1858193739 ^ 2090459446 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 814483521) {
            label295: {
                label261: {
                    label260: {
                        var128 = 1805155730 ^ var128;
                        BackTrack var2 = this;
                        BooleanSetting var26 = var2.f1733;
                        byte var27 = (byte)((var26.isEnabled()) ? 1 : 0);
                        if (var27 == (1300888730 ^ var128)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1817175250) {
                                var128 = 491067716 ^ var128;
                                return;
                            }
                        } else {
                            var128 ^= 127406257;
                            BackTrack var28 = this;
                            EntityPlayer var29 = var28.f1737;
                            EntityPlayer var17 = var29;
                            label258:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1351573850) {
                                var128 = 1153662457 ^ var128;
                                EntityPlayer var30 = var17;
                                if (var30 == null) {
                                    var128 = m1550(var128, 61219660);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 1989447312) {
                                    break label260;
                                }

                                var128 = 2074189800 ^ var128;
                                EntityPlayer var31 = var17;
                                byte var32 = (byte)((var31.isDead) ? 1 : 0);
                                if (var32 != (1970474554 ^ var128)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1416072749) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1416072749) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (850071681 ^ var128));

                                        int var160 = 416642987 ^ var128;
                                        throw new IOException("double");
                                    }

                                    var128 = 2013772964 ^ var128;
                                    return;
                                }

                                var128 = m1550(var128, 755013092);
                                BackTrack var33 = this;
                                long var34 = var33.f1738;
                                long var3 = 0L;
                                long var163;
                                int var36 = (var163 = var34 - var3) == 0L ? 0 : (var163 < 0L ? -1 : 1);
                                Vec3 var58;
                                if (var36 > (1483971550 ^ var128)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1013129486) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1013129486) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (1025131637 ^ var128));

                                        int var144 = 292612348 ^ var128;
                                        throw new IOException("double");
                                    }

                                    var128 ^= 1498147991;
                                    BackTrack var37 = this;
                                    BaseTracker var38 = var37.f1736;
                                    var58 = var38.getBase();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 163822152) {
                                        break label261;
                                    }

                                    label252:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var128)) {
                                            case 19197676:
                                                var128 ^= 414613234;
                                                break label252;
                                            case 217717850:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1168508112) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (1982658909 ^ var128)
                                                );

                                                int var143 = 672765127 ^ var128;
                                                throw new IllegalAccessException("double");
                                            case 223940725:
                                                break;
                                            case 1413428176:
                                                break label252;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var128) != 25373524) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var129) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var128)) {
                                            case -865055272:
                                                var128 = 1362829812 ^ var128;
                                                break;
                                            case 1943146864:
                                                var128 = 1187998305 ^ var128;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 1168720506) {
                                        break label258;
                                    }

                                    var128 = 628480430 ^ var128;
                                } else {
                                    label235:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var128)) {
                                            case 190817677:
                                                var128 ^= 1374150035;
                                            case 510472109:
                                                EntityPlayer var79 = var17;
                                                double var80 = var79.posX;
                                                EntityPlayer var91 = var17;
                                                double var92 = var91.posY;
                                                EntityPlayer var97 = var17;
                                                double var98 = var97.posZ;
                                                var58 = new Vec3(var80, var92, var98);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 1285698152) {
                                                    break label295;
                                                }

                                                var128 ^= 1683273644;
                                                break label235;
                                            case 565455842:
                                                break;
                                            case 750924954:
                                            default:
                                                break label261;
                                        }
                                    }
                                }

                                Vec3 var18 = var58;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 1845989131) {
                                    break label295;
                                }

                                var128 = 1519351419 ^ var128;
                                Vec3 var39 = var18;
                                double var40 = var39.xCoord;
                                Minecraft var61 = mc;
                                RenderManager var62 = var61.getRenderManager();
                                double var63 = var62.viewerPosX;
                                double var42 = var40 - var63;
                                double var19 = var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1166263087) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1166263087) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (1840071675 ^ var128));

                                    int var156 = 1691710010 ^ var128;
                                    throw new RuntimeException("double");
                                }

                                var128 = 61881033 ^ var128;
                                Vec3 var44 = var18;
                                double var45 = var44.yCoord;
                                Minecraft var65 = mc;
                                RenderManager var66 = var65.getRenderManager();
                                double var67 = var66.viewerPosY;
                                double var47 = var45 - var67;
                                double var21 = var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1476531559) {
                                    break label260;
                                }

                                var128 = 1960754860 ^ var128;
                                Vec3 var49 = var18;
                                double var50 = var49.zCoord;
                                Minecraft var69 = mc;
                                RenderManager var70 = var69.getRenderManager();
                                double var71 = var70.viewerPosZ;
                                double var52 = var50 - var71;
                                double var23 = var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 17309690) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 17309690) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (637789826 ^ var128)) {
                                            int var154 = 156678530 ^ var128;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1943146864
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (675897116 ^ var128)) {
                                                var154 = 1657561110 ^ var128;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                var128 = 458611143 ^ var128;
                                double var73 = var19;
                                EntityPlayer var6 = var17;
                                float var83 = var6.width;
                                float var7 = 2.0F;
                                float var84 = var83 / var7;
                                double var85 = var84;
                                double var75 = var73 - var85;
                                double var87 = var21;
                                double var8 = var23;
                                EntityPlayer var10 = var17;
                                float var100 = var10.width;
                                float var11 = 2.0F;
                                float var101 = var100 / var11;
                                double var102 = var101;
                                double var95 = var8 - var102;
                                double var104 = var19;
                                EntityPlayer var12 = var17;
                                float var108 = var12.width;
                                float var13 = 2.0F;
                                float var109 = var108 / var13;
                                double var110 = var109;
                                double var106 = var104 + var110;
                                double var112 = var21;
                                EntityPlayer var14 = var17;
                                float var116 = var14.height;
                                double var117 = var116;
                                double var114 = var112 + var117;
                                double var119 = var23;
                                EntityPlayer var15 = var17;
                                float var123 = var15.width;
                                float var16 = 2.0F;
                                float var124 = var123 / var16;
                                double var125 = var124;
                                double var121 = var119 + var125;
                                AxisAlignedBB var54 = new AxisAlignedBB(var75, var87, var95, var106, var114, var121);
                                AxisAlignedBB var25 = var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -609824318) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -609824318) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (505559402 ^ var128));

                                    int var153 = 2040370695 ^ var128;
                                    throw new IllegalAccessException("double");
                                }

                                var128 = 1480601026 ^ var128;
                                RenderUtil.enableRenderState();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 430424016) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 430424016) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (1236218913 ^ var128));

                                    int var152 = 115021102 ^ var128;
                                    throw new RuntimeException("double");
                                }

                                var128 = 1590625124 ^ var128;
                                short var77 = (short)(1576793185 ^ var128);
                                byte var5 = (byte)(1576793246 ^ var128);
                                byte var89 = (byte)(1576793246 ^ var128);
                                byte var94 = (byte)(1576793336 ^ var128);
                                Color var55 = new Color(var77, var5, var89, var94);
                                int var56 = var55.getRGB();
                                float var59 = 0.4F;
                                RenderUtil.color(var56, var59);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == -270555918) {
                                    var128 ^= 489360108;
                                    AxisAlignedBB var57 = var25;
                                    short var60 = (short)(1087438477 ^ var128);
                                    byte var78 = (byte)(1087438450 ^ var128);
                                    byte var82 = (byte)(1087438450 ^ var128);
                                    short var90 = (short)(1087438571 ^ var128);
                                    RenderGlobal.drawOutlinedBoundingBox(var57, var60, var78, var82, var90);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 109573010) {
                                        var128 ^= 2115845405;
                                        RenderUtil.disableRenderState();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == -160556167) {
                                            var128 = 696712201 ^ var128;
                                            return;
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 109573010) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1662248067 ^ var128)) {
                                int var146 = 1708119063 ^ var128;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == -270555918
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1475713556 ^ var128)) {
                                    var146 = 1877384006 ^ var128;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1351573850
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1727436273 ^ var128)) {
                                        var146 = 362229909 ^ var128;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == -160556167
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1480197434 ^ var128)) {
                                            var146 = 1493128248 ^ var128;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1817175250
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (660882564 ^ var128)) {
                                                var146 = 1044667784 ^ var128;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1168720506
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128)
                                                        == (1298237341 ^ var128)) {
                                                    var146 = 1214476623 ^ var128;
                                                    throw new IOException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != -1476531559) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1819882494 ^ var128)) {
                            int var161 = 993819101 ^ var128;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1989447312
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (2103989793 ^ var128)) {
                                var161 = 1863478894 ^ var128;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 163822152) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != (237695931 ^ var128));

                int var145 = 1068050160 ^ var128;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 1285698152) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (562232267 ^ var128)) {
                    int var157 = 1444487039 ^ var128;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1806013680
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (824312796 ^ var128)) {
                        var157 = 595053257 ^ var128;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == 1845989131
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (1125380129 ^ var128)) {
                            var157 = 1145204998 ^ var128;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) != 814483521) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (365685241 ^ var128)) {
                    int var10000 = 1189135693 ^ var128;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == -2040058126
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var128) == (112073373 ^ var128)) {
                        var10000 = 65544436 ^ var128;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static boolean isExpired(long par0, long par1, long par2) {
        int var17 = 1271638306 ^ 249923537 ^ 1010620141;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -929578765) {
            var17 = 1868554709 ^ var17;
            long var6 = par2;
            long var8 = par0;
            long var10 = var6 - var8;
            long var14 = par2;
            long var32;
            int var12 = (var32 = var10 - var14) == 0L ? 0 : (var32 < 0L ? -1 : 1);
            byte var13;
            if (var12 >= (374151627 ^ var17)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1301754280) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1301754280) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1117352867 ^ var17));

                    int var28 = 1167125722 ^ var17;
                    throw new IllegalAccessException("double");
                }

                var17 = 1630379495 ^ var17;
                var13 = (byte)(2002813997 ^ var17);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1157357213) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1157357213) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (704407780 ^ var17));

                    int var27 = 1022259426 ^ var17;
                    throw new IllegalAccessException("double");
                }

                var17 = 1151929237 ^ var17;

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 72791487) {
                        throw null;
                    }

                    throw new IOException();
                } catch (IOException var18) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                        case -1639154231:
                            var17 = 1709211250 ^ var17;
                            break;
                        case 443477299:
                            var17 = m1550(var17, 895757421);
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1320186278) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1320186278) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (966652848 ^ var17));

                        int var26 = 696037220 ^ var17;
                        throw new RuntimeException("double");
                    }

                    var17 = m1550(var17, 1234552141);
                }
            } else {
                var17 = 243305902 ^ var17;
                var13 = (byte)(416126053 ^ var17);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -965958872) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -35544016) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1173369533 ^ var17)) {
                            int var29 = 338443938 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 443477299
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1378085822 ^ var17)) {
                                var29 = 158800775 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -965958872
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1489733447 ^ var17)) {
                                    var29 = 2069938578 ^ var17;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                var17 = 124887267 ^ var17;
            }

            return (var13 != 0);
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -929578765) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (375864882 ^ var17));

            int var10000 = 670782301 ^ var17;
            throw new IllegalAccessException("double");
        }
    }

    private boolean m1534(EntityPlayer par0) {
        int var26;
        label226: {
            label204: {
                var26 = 565774332 ^ 394063792 ^ 877242741;
                label166:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 341969352) {
                    var26 = 1669902694 ^ var26;
                    BackTrack var2 = this;
                    NumberSetting var6 = var2.f1731;
                    Double var7 = var6.getValue();
                    int var8 = var7.intValue();
                    int var4 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 136807163) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 136807163) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (16514099 ^ var26));

                        int var45 = 1063785357 ^ var26;
                        throw new IOException("double");
                    }

                    var26 = 2063351124 ^ var26;
                    BackTrack var9 = this;
                    NumberSetting var10 = var9.f1732;
                    Double var11 = var10.getValue();
                    int var12 = var11.intValue();
                    int var5 = var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -540645288) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -540645288) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1137366257 ^ var26));

                        int var44 = 1016633633 ^ var26;
                        throw new IllegalAccessException("double");
                    }

                    label200: {
                        var26 = 1671113750 ^ var26;
                        int var13 = var4;
                        byte var3 = (byte)(-2019811614 ^ var26);
                        if (var13 != var3) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1021376277) {
                                break label166;
                            }

                            var26 ^= 315223465;
                            EntityPlayer var14 = par0;
                            int var15 = var14.hurtTime;
                            int var21 = var4;
                            if (var15 == var21) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                        case 245961270:
                                            var26 ^= 1583544531;
                                            break label200;
                                        case 576817660:
                                        default:
                                            break label226;
                                        case 1298222946:
                                            break;
                                        case 1550795459:
                                            break label200;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1431332259) {
                                break label166;
                            }

                            var26 = 457350546 ^ var26;
                        } else {
                            var26 = 160133179 ^ var26;
                        }

                        int var16 = var5;
                        byte var22 = (byte)(-1911066919 ^ var26);
                        if (var16 == var22) {
                            var26 = m1550(var26, 884216003);
                            break label204;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1891333837) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1891333837) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (14020163 ^ var26));

                            int var41 = 70587254 ^ var26;
                            throw new IllegalAccessException("double");
                        }

                        var26 = 441006298 ^ var26;
                        Minecraft var17 = mc;
                        EntityPlayerSP var18 = var17.thePlayer;
                        int var19 = var18.hurtTime;
                        int var23 = var5;
                        if (var19 != var23) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                    case 8999673:
                                        var26 ^= 788342809;
                                    case 589930797:
                                        break label204;
                                    case 2001865129:
                                    default:
                                        break label166;
                                    case 2073010924:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1561153507) {
                            break label166;
                        }

                        var26 ^= 1600740763;
                    }

                    byte var20 = (byte)(885584998 ^ var26);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1505254599) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                case 105213263:
                                    var26 ^= 843135750;
                                case 1287926164:
                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 102839523) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var27) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                            case 877558536:
                                                var26 = m1550(var26, 325354612);
                                                break;
                                            case 2056467643:
                                                var26 = 2059349378 ^ var26;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1351984984) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1351984984) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (842461366 ^ var26));

                                            int var36 = 747113806 ^ var26;
                                            throw new IOException("double");
                                        }

                                        var26 = 725714452 ^ var26;
                                        return (var20 != 0);
                                    }
                                case 982640054:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2056467643) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (846854009 ^ var26));

                                    int var35 = 603465403 ^ var26;
                                    throw new RuntimeException("double");
                                case 1801232712:
                            }
                        }
                    }
                    break label226;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1431332259) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (2127107583 ^ var26)) {
                        int var37 = 1563001795 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1021376277
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1564402182 ^ var26)) {
                            var37 = 328868651 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 341969352
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (532548460 ^ var26)) {
                                var37 = 922353012 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1561153507
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1713699262 ^ var26)) {
                                    var37 = 1751782420 ^ var26;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            byte var46 = (byte)(1163690469 ^ var26);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 719589162) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 719589162) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (770023101 ^ var26)) {
                        int var42 = 1899510827 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 877558536
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1925151694 ^ var26)) {
                            var42 = 92084160 ^ var26;
                            throw new IOException("double");
                        }
                    }
                }
            }

            var26 = 2079345892 ^ var26;
            return (var46 != 0);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1505254599) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (121695648 ^ var26)) {
                int var10000 = 1471202546 ^ var26;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -177838071
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (190927590 ^ var26)) {
                    var10000 = 55326800 ^ var26;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private boolean m1535(S13PacketDestroyEntities par0, EntityPlayer par1) {
        int var24 = 135953401 ^ 50231867 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -177388103) {
            var24 ^= 644548890;
            S13PacketDestroyEntities var3 = par0;
            int[] var9 = var3.getEntityIDs();
            int[] var5 = var9;
            int[] var10 = var5;
            int var11 = var10.length;
            int var6 = var11;
            byte var12 = (byte)(415670701 ^ var24);
            int var7 = var12;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -969601688) {
                var24 ^= 215397846;

                label143:
                while (true) {
                    int var13 = var7;
                    int var4 = var6;
                    if (var13 >= var4) {
                        var24 = 1136689628 ^ var24;
                        return (((byte)(1473287591 ^ var24)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1602182184) {
                        break;
                    }

                    var24 = 108073944 ^ var24;
                    int[] var15 = var5;
                    int var19 = var7;
                    int var16 = var15[var19];
                    int var8 = var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1828176616) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1828176616) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (707536133 ^ var24));

                        int var36 = 1545002183 ^ var24;
                        throw new IOException("double");
                    }

                    var24 = 446103390 ^ var24;
                    int var17 = var8;
                    EntityPlayer var20 = par1;
                    int var21 = var20.getEntityId();
                    if (var17 == var21) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1203750888) {
                            var24 = 68475689 ^ var24;
                            return (((byte)(216212437 ^ var24)) != 0);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1203750888) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (773039561 ^ var24)) {
                                int var34 = 1693569980 ^ var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1098601158
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1383799939 ^ var24)) {
                                    var34 = 1128154563 ^ var24;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var24 = m1550(var24, 1658360762);
                    var7 += 1781492550 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1367038523) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1729699488) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1813949738 ^ var24)) {
                                int var32 = 1840717169 ^ var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1367038523
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (2032424296 ^ var24)) {
                                    var32 = 119482761 ^ var24;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var24 = m1550(var24, 1416589911);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var24) != 144445135) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var25) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                            case -388004062:
                                var24 = m1550(var24, 861477060);
                                break;
                            case -234829695:
                                var24 = 1342370096 ^ var24;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1914126595) {
                            break;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                case 94490620:
                                    var24 ^= 2052258907;
                                case 781904740:
                                    continue label143;
                                case 1203049888:
                                    break;
                                case 1808412285:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -388004062) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1350194064 ^ var24));

                                    int var10000 = 76695845 ^ var24;
                                    throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1602182184) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (493720430 ^ var24)) {
                int var37 = 651409689 ^ var24;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1914126595
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1416781127 ^ var24)) {
                    var37 = 809963292 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -969601688
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1973982002 ^ var24)) {
                        var37 = 184767927 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -177388103
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (678370803 ^ var24)) {
                            var37 = 31528076 ^ var24;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    private boolean m1536(Packet<?> par0) {
        int var15;
        label134: {
            var15 = 1289075632 ^ 1849473537 ^ 877242741;
            label125:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1257945568) {
                var15 ^= 961924835;
                Packet var2 = par0;
                byte var3 = (byte)((var2 instanceof S19PacketEntityStatus) ? 1 : 0);
                if (var3 == (804611623 ^ var15)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 2141925689) {
                        break label125;
                    }

                    var15 ^= 196028357;
                    Packet var4 = par0;
                    byte var5 = (byte)((var4 instanceof S02PacketChat) ? 1 : 0);
                    if (var5 == (609894882 ^ var15)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 584191761) {
                            break label125;
                        }

                        var15 ^= 505805828;
                        Packet var6 = par0;
                        byte var7 = (byte)((var6 instanceof S0BPacketAnimation) ? 1 : 0);
                        if (var7 == (981450214 ^ var15)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -738332879) {
                                break label125;
                            }

                            var15 = 1510209933 ^ var15;
                            Packet var8 = par0;
                            byte var9 = (byte)((var8 instanceof S06PacketUpdateHealth) ? 1 : 0);
                            if (var9 == (1618756715 ^ var15)) {
                                var15 ^= 1356518332;
                                byte var10 = (byte)(816224215 ^ var15);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2060140871) {
                                    var15 = 1704988862 ^ var15;
                                    return (var10 != 0);
                                }
                                break label134;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 65151835) {
                                break label134;
                            }

                            var15 = 41002640 ^ var15;
                        } else {
                            var15 ^= 1483890461;
                        }
                    } else {
                        var15 ^= 1180148505;
                    }
                } else {
                    var15 = m1550(var15, 1308132572);
                }

                byte var29 = (byte)(1645077242 ^ var15);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 275716059) {
                    var15 = 1700043497 ^ var15;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 115599305) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var14) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                            case 80538851:
                                var15 = 2097109600 ^ var15;
                                break;
                            case 986431632:
                                var15 = 457162734 ^ var15;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -482983968) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -482983968) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (334875899 ^ var15));

                            int var28 = 1524078563 ^ var15;
                            throw new IOException("double");
                        }

                        var15 = 1231044757 ^ var15;
                        return (var29 != 0);
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 80538851) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (217865604 ^ var15)) {
                    int var22 = 381764292 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 584191761
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2108774051 ^ var15)) {
                        var22 = 1742311561 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1257945568
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1722597651 ^ var15)) {
                            var22 = 551279863 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -738332879
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1538844762 ^ var15)) {
                                var22 = 1033561291 ^ var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 2141925689
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (760408782 ^ var15)) {
                                    var22 = 966423654 ^ var15;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 275716059
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (376537960 ^ var15)) {
                                        var22 = 2001226501 ^ var15;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2060140871) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1686756770 ^ var15)) {
                int var10000 = 2014769538 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 986431632
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1369001215 ^ var15)) {
                    var10000 = 681231499 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 65151835
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1584329351 ^ var15)) {
                        var10000 = 498753663 ^ var15;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1537() {
        int var13 = 275137189 ^ 1560122804 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -963382493) {
            var13 = 290288878 ^ var13;
            BackTrack var1 = this;
            BackTrack var2 = this;
            NumberSetting var5 = var2.f1727;
            BackTrack var3 = this;
            NumberSetting var8 = var3.f1728;
            var1.m1538(var5, var8);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1291342931) {
                var13 ^= 2144271716;
                BackTrack var4 = this;
                BackTrack var6 = this;
                NumberSetting var7 = var6.f1729;
                BackTrack var9 = this;
                NumberSetting var10 = var9.f1730;
                var4.m1538(var7, var10);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1299202192) {
                    var13 = 809094826 ^ var13;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1291342931) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2015935748 ^ var13)) {
                    int var16 = 1579502493 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1299202192
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1573483037 ^ var13)) {
                        var16 = 1367195550 ^ var13;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -963382493) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1588300910 ^ var13));

            int var10000 = 768984705 ^ var13;
            throw new IllegalAccessException("double");
        }
    }

    private void m1538(NumberSetting par0, NumberSetting par1) {
        int var27 = 1321280782 ^ 984855046 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 31060970) {
            label91: {
                var27 = 1129469470 ^ var27;
                NumberSetting var3 = par0;
                Double var8 = var3.getValue();
                double var9 = var8;
                NumberSetting var5 = par1;
                Double var23 = var5.getValue();
                double var24 = var23;
                double var37;
                int var11 = (var37 = var9 - var24) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
                if (var11 > (57239651 ^ var27)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 457917208) {
                        break label91;
                    }

                    var27 ^= 1387906152;
                    NumberSetting var12 = par0;
                    Double var13 = var12.getValue();
                    double var14 = var13;
                    double var6 = var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1903861670) {
                        break label91;
                    }

                    var27 ^= 1972717951;
                    NumberSetting var16 = par0;
                    NumberSetting var4 = par1;
                    Double var18 = var4.getValue();
                    double var19 = var18;
                    var16.setValue(var19);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 573516705) {
                        var27 = 1963476731 ^ var27;
                        NumberSetting var17 = par1;
                        double var21 = var6;
                        var17.setValue(var21);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1972560774) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1972560774) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1749325475 ^ var27));

                            int var34 = 864266796 ^ var27;
                            throw new RuntimeException("double");
                        }

                        var27 = 1278123857 ^ var27;
                        return;
                    }
                } else {
                    label71:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var27)) {
                            case 53662389:
                                var27 = 503993533 ^ var27;
                                return;
                            case 480781302:
                                break;
                            case 1276413543:
                                return;
                            case 1677057717:
                            default:
                                break label71;
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 573516705) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1871187833 ^ var27));

                int var33 = 148993169 ^ var27;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1903861670) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (276450870 ^ var27)) {
                    int var35 = 1953464435 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 457917208
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1005088347 ^ var27)) {
                        var35 = 1530177110 ^ var27;
                        throw new IOException();
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -350624016) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (770646633 ^ var27)) {
                    int var10000 = 1517030572 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 31060970
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1861475446 ^ var27)) {
                        var10000 = 1635266880 ^ var27;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private long m1539() {
        int var22;
        label121: {
            label120: {
                var22 = 1366632924 ^ 10245270 ^ 877242741;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 755409403) {
                    var22 ^= 1732453659;
                    BackTrack var1 = this;
                    NumberSetting var6 = var1.f1727;
                    Double var7 = var6.getValue();
                    int var8 = var7.intValue();
                    int var4 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 387942688) {
                        var22 ^= 2017194218;
                        BackTrack var9 = this;
                        NumberSetting var10 = var9.f1728;
                        Double var11 = var10.getValue();
                        int var12 = var11.intValue();
                        int var5 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -692056461) {
                            var22 ^= 512150336;
                            int var13 = var4;
                            int var2 = var5;
                            if (var13 != var2) {
                                label113:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                        case 41405485:
                                            var22 ^= 712084031;
                                            break label113;
                                        case 1472998608:
                                            break;
                                        case 1960172354:
                                            break label113;
                                        case 2004975255:
                                        default:
                                            break label120;
                                    }
                                }

                                ThreadLocalRandom var15 = ThreadLocalRandom.current();
                                int var19 = var4;
                                int var3 = var5;
                                int var16 = var15.nextInt(var19, var3);
                                long var35 = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1903822218) {
                                    var22 = 1144937204 ^ var22;
                                    return var35;
                                }
                                break label121;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 586568819) {
                                var22 ^= 942012905;
                                int var14 = var4;
                                long var17 = var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -472278214) {
                                    break label121;
                                }

                                var22 = 830230932 ^ var22;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 54403761) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var23) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                        case -1563105456:
                                            var22 = 2031770437 ^ var22;
                                            break;
                                        case 1748703131:
                                            var22 = 4695388 ^ var22;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1778793851) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                            case 61730723:
                                                var22 = 1733418474 ^ var22;
                                                return var17;
                                            case 354048445:
                                            default:
                                                break label121;
                                            case 1462062524:
                                                break;
                                            case 1631683147:
                                                return var17;
                                        }
                                    }
                                }
                                break label120;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 755409403) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1652556394 ^ var22)) {
                        int var10000 = 564184233 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -692056461
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (2136497202 ^ var22)) {
                            var10000 = 725267834 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 586568819
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1164698316 ^ var22)) {
                                var10000 = 1563098750 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1563105456
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (775818921 ^ var22)) {
                                    var10000 = 466873473 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 387942688
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1601279817 ^ var22)) {
                                        var10000 = 315569137 ^ var22;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1351143976) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1423847256 ^ var22)) {
                    int var31 = 1640806307 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1778793851
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (242368831 ^ var22)) {
                        var31 = 202273315 ^ var22;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1903822218) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1362356422 ^ var22)) {
                int var33 = 412283194 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -472278214
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (285550337 ^ var22)) {
                    var33 = 2048430001 ^ var22;
                    throw new IOException("double");
                }
            }
        }
    }

    private String m1540() {
        StringBuilder var1;
        long var17;
        int var22;
        label123: {
            label116: {
                var22 = 1954679989 ^ 636571134 ^ 877242741;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 701972979) {
                    var22 ^= 117760552;
                    var1 = new StringBuilder();
                    BackTrack var7 = this;
                    long var8 = var7.f1738;
                    long var2 = 0L;
                    long var29;
                    int var10 = (var29 = var8 - var2) == 0L ? 0 : (var29 < 0L ? -1 : 1);
                    if (var10 == (1648232982 ^ var22)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 300961971) {
                            break label116;
                        }

                        var22 ^= 158361564;
                        BackTrack var11 = this;
                        NumberSetting var12 = var11.f1728;
                        Double var13 = var12.getValue();
                        int var14 = var13.intValue();
                        var17 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1517514323) {
                            label94:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 266838009:
                                        var22 ^= 577167531;
                                    case 272501268:
                                        break label94;
                                    case 277644467:
                                        break;
                                    case 1632917852:
                                    default:
                                        break label116;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 230611139) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var21) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                    case 1229220618:
                                        var22 = m1550(var22, 835723082);
                                        break;
                                    case 1321968665:
                                        var22 ^= 1361176232;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -943419045) {
                                var22 = 445170207 ^ var22;
                                break label123;
                            }
                            break label116;
                        }
                    } else {
                        label107:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                case 240669108:
                                    var22 ^= 30224609;
                                case 1310566361:
                                    BackTrack var16 = this;
                                    var17 = var16.f1738;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 530175931) {
                                        var22 = 25389763 ^ var22;
                                        break label123;
                                    }
                                    break label107;
                                case 328767879:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1321968665) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (623622330 ^ var22));

                                    int var10000 = 1284998448 ^ var22;
                                    throw new IllegalAccessException("double");
                                case 1760694733:
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 530175931) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1563572234 ^ var22)) {
                        int var23 = 938031307 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1229220618
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1233444902 ^ var22)) {
                            var23 = 2118562941 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 701972979
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1441624036 ^ var22)) {
                                var23 = 1629784020 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1517514323
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1486812587 ^ var22)) {
                                    var23 = 1869489061 ^ var22;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 300961971) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1920638844 ^ var22)) {
                    int var27 = 1381652513 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -943419045
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1229326326 ^ var22)) {
                        var27 = 82898684 ^ var22;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        StringBuilder var4 = var1.append(var17);
        String var15 = mrnhdqpagt(m1549(), m1548(), var22);
        StringBuilder var5 = var4.append(var15);
        return var5.toString();
    }

    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void m1541(Packet<?> par0) {
        int var20 = 489824033 ^ 78276565 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1854835721) {
            var20 = 155271250 ^ var20;
            BackTrack var2 = this;
            Object var9 = var2.f1735;
            Object var7 = var9;
            synchronized (var9){} // $VF: monitorenter 
            label110:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 612667033) {
                var20 ^= 711657928;

                try {
                    BackTrack var10 = this;
                    Queue var11 = var10.f1734;
                    Packet var3 = par0;
                    long var4 = System.currentTimeMillis();
                    Object var6 = null;
                    BackTrack.TimedPacket var17 = new BackTrack.TimedPacket(var3, var4, var6);
                    boolean var12 = var11.add(var17);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 2010955992) {
                        break label110;
                    }

                    var20 ^= 1916794287;
                    Object var13 = var7;
                    // $VF: monitorexit
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -433885789) {
                        break label110;
                    }

                    var20 ^= 2038167022;
                } catch (Throwable var23) {
                    Throwable var29 = var23;
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                        case -433885789:
                            var20 = m1550(var20, 467988311);
                            break;
                        case 2010955992:
                            var20 ^= 1775966968;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }

                    Throwable var8;
                    while (true) {
                        try {
                            Throwable var14 = var29;
                            var8 = var14;
                            Object var15 = var7;
                            // $VF: monitorexit
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 956569371) {
                                break label110;
                            }

                            var20 ^= 1912615603;
                            break;
                        } catch (Throwable var22) {
                            var29 = var22;
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                case 956569371:
                                    var20 ^= 0;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }
                    }

                    Throwable var16 = var8;
                    throw var16;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 771539664) {
                    var20 = 1602228501 ^ var20;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 249249846) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var21) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                            case -771995014:
                                var20 = m1550(var20, 1891192157);
                                break;
                            case 1615121099:
                                var20 = 1183735115 ^ var20;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1412833425) {
                            var20 = 993699457 ^ var20;
                            return;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1615121099) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (177549616 ^ var20)) {
                                int var30 = 1475027168 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -771995014
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (252243839 ^ var20)) {
                                    var30 = 1011201936 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1412833425
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1773666259 ^ var20)) {
                                        var30 = 506308187 ^ var20;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 612667033) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1395144669 ^ var20)) {
                    int var33 = 1583518810 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2010955992
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (961319582 ^ var20)) {
                        var33 = 309008737 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -433885789
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1582295536 ^ var20)) {
                            var33 = 702283390 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 956569371
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1005845792 ^ var20)) {
                                var33 = 1630005604 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 771539664
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (632841090 ^ var20)) {
                                    var33 = 607001808 ^ var20;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1854835721) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1409235314 ^ var20)) {
                    int var10000 = 1284496187 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1459256704
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1915593326 ^ var20)) {
                        var10000 = 475171393 ^ var20;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void m1542() {
        int var34 = 117911304 ^ 371761536 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 724647913) {
            var34 = 1879366787 ^ var34;
            BackTrack var1 = this;
            Object var10 = var1.f1735;
            Object var5 = var10;
            synchronized (var10){} // $VF: monitorenter 
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1424499726) {
                var34 = 589417276 ^ var34;

                Throwable var51;
                label341: {
                    label340: {
                        label339: {
                            label338: {
                                label337: {
                                    label336: {
                                        label335: {
                                            label378: {
                                                label333: {
                                                    label332: {
                                                        label379: {
                                                            label330: {
                                                                label362: {
                                                                    long var6;
                                                                    try {
                                                                        long var11 = System.currentTimeMillis();
                                                                        var6 = var11;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            != -1306951149) {
                                                                            break label362;
                                                                        }

                                                                        var34 ^= 1340105742;
                                                                    } catch (Throwable var39) {
                                                                        var51 = var39;
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                                            case -1878793608:
                                                                                break label339;
                                                                            case -1306951149:
                                                                                break label336;
                                                                            case -1121288647:
                                                                                break label340;
                                                                            case -853892511:
                                                                                break label335;
                                                                            case -612367776:
                                                                                break label337;
                                                                            case -181578600:
                                                                                break label378;
                                                                            case 2138732643:
                                                                                break label338;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    label327:
                                                                    while (true) {
                                                                        label325: {
                                                                            label324: {
                                                                                try {
                                                                                    BackTrack var13 = this;
                                                                                    Queue var14 = var13.f1734;
                                                                                    Object var15 = var14.peek();
                                                                                    BackTrack.TimedPacket var16 = (BackTrack.TimedPacket)var15;
                                                                                    BackTrack.TimedPacket var8 = var16;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var34
                                                                                        )
                                                                                        != -853892511) {
                                                                                        break label330;
                                                                                    }

                                                                                    var34 ^= 654769887;
                                                                                    if (var16 == null) {
                                                                                        break label324;
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var34
                                                                                        )
                                                                                        != -181578600) {
                                                                                        break label332;
                                                                                    }

                                                                                    var34 ^= 212195036;
                                                                                    BackTrack.TimedPacket var17 = var8;
                                                                                    long var18 = BackTrack.TimedPacket.access$100(
                                                                                        var17
                                                                                    );
                                                                                    long var2 = var6;
                                                                                    BackTrack var4 = this;
                                                                                    long var31 = var4.f1738;
                                                                                    byte var20 = (byte)((isExpired(
                                                                                        var18, var2, var31
                                                                                    )) ? 1 : 0);


                                                                                    if (var20 != (302021711 ^ var34)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var34
                                                                                            )
                                                                                            != -1878793608) {
                                                                                            break label332;
                                                                                        }

                                                                                        var34 ^= 2112828227;
                                                                                        BackTrack var21 = this;
                                                                                        Queue var22 = var21.f1734;
                                                                                        Object var23 = var22.poll();
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var34
                                                                                            )
                                                                                            != 2138732643) {
                                                                                            break label362;
                                                                                        }

                                                                                        var34 ^= 1481244875;
                                                                                        BackTrack var24 = this;
                                                                                        BackTrack.TimedPacket var29 = var8;
                                                                                        Packet var30 = BackTrack.TimedPacket.access$200(
                                                                                            var29
                                                                                        );
                                                                                        var24.m1544(var30);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var34
                                                                                            )
                                                                                            != -1121288647) {
                                                                                            break label362;
                                                                                        }
                                                                                        break label325;
                                                                                    }
                                                                                } catch (Throwable var42) {
                                                                                    var51 = var42;
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var34
                                                                                    )) {
                                                                                        case -1878793608:
                                                                                            break label339;
                                                                                        case -1306951149:
                                                                                            break label336;
                                                                                        case -1121288647:
                                                                                            break label340;
                                                                                        case -853892511:
                                                                                            break label335;
                                                                                        case -612367776:
                                                                                            break label337;
                                                                                        case -181578600:
                                                                                            break label378;
                                                                                        case 2138732643:
                                                                                            break label338;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var34
                                                                                    )) {
                                                                                        case 48292569:
                                                                                            var34 ^= 158366723;
                                                                                            break label327;
                                                                                        case 1160197373:
                                                                                        default:
                                                                                            break label333;
                                                                                        case 1881405205:
                                                                                            break label327;
                                                                                        case 1963335337:
                                                                                    }
                                                                                }
                                                                            }

                                                                            var34 = m1550(var34, 97888991);
                                                                            break;
                                                                        }

                                                                        label305:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var34
                                                                            )) {
                                                                                case 51027728:
                                                                                    break label305;
                                                                                case 198212916:
                                                                                    var34 ^= 1571590501;
                                                                                    break label305;
                                                                                case 500558887:
                                                                                    break;
                                                                                case 2063652143:
                                                                                default:
                                                                                    break label362;
                                                                            }
                                                                        }

                                                                        label298: {
                                                                            label297: {
                                                                                label296: {
                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var34
                                                                                            )
                                                                                            != 225670480) {
                                                                                            throw null;
                                                                                        }
                                                                                    } catch (IOException var41) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var34
                                                                                        )) {
                                                                                            case 1347351827:
                                                                                                break label297;
                                                                                            case 1820598610:
                                                                                                break label296;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    try {
                                                                                        throw new IOException();
                                                                                    } catch (IOException var40) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var34
                                                                                        )) {
                                                                                            case 1347351827:
                                                                                                break label297;
                                                                                            case 1820598610:
                                                                                                break;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var34 ^= 1722915235;
                                                                                break label298;
                                                                            }

                                                                            var34 ^= 1093190443;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            != 1493757001) {
                                                                            break label362;
                                                                        }

                                                                        var34 ^= 310528453;
                                                                    }

                                                                    try {
                                                                        Object var28 = var5;
                                                                        // $VF: monitorexit
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            != -612367776) {
                                                                            break label379;
                                                                        }

                                                                        var34 ^= 194844916;
                                                                    } catch (Throwable var38) {
                                                                        var51 = var38;
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                                            case -1878793608:
                                                                                break label339;
                                                                            case -1306951149:
                                                                                break label336;
                                                                            case -1121288647:
                                                                                break label340;
                                                                            case -853892511:
                                                                                break label335;
                                                                            case -612367776:
                                                                                break label337;
                                                                            case -181578600:
                                                                                break label378;
                                                                            case 2138732643:
                                                                                break label338;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        == -2023176768) {
                                                                        var34 = m1550(var34, 1073760454);

                                                                        label214: {
                                                                            label213: {
                                                                                label212: {
                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var34
                                                                                            )
                                                                                            != 214670105) {
                                                                                            throw null;
                                                                                        }
                                                                                    } catch (RuntimeException var37) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var34
                                                                                        )) {
                                                                                            case -2023062542:
                                                                                                break label212;
                                                                                            case -824259053:
                                                                                                break label213;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    try {
                                                                                        throw new RuntimeException();
                                                                                    } catch (RuntimeException var36) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var34
                                                                                        )) {
                                                                                            case -2023062542:
                                                                                                break;
                                                                                            case -824259053:
                                                                                                break label213;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var34 = m1550(var34, 1143658678);
                                                                                break label214;
                                                                            }

                                                                            var34 = m1550(var34, 1830572298);
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            == -1505999296) {
                                                                            var34 = m1550(var34, 1622775132);
                                                                            return;
                                                                        }
                                                                        break label333;
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            != -1121288647
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        == (745764860 ^ var34)) {
                                                                        int var60 = 903296701 ^ var34;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                                == 1493757001
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                                == (1418798867 ^ var34)) {
                                                                            int var61 = 1659528605 ^ var34;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                                    == -1306951149
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var34
                                                                                    )
                                                                                    == (183773701 ^ var34)) {
                                                                                int var62 = 177251390 ^ var34;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var34
                                                                                        )
                                                                                        == -2023176768
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var34
                                                                                        )
                                                                                        == (1294859696 ^ var34)) {
                                                                                    int var63 = 117053468 ^ var34;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var34
                                                                                            )
                                                                                            == 2138732643
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var34
                                                                                            )
                                                                                            == (1546941726 ^ var34)) {
                                                                                        int var64 = 1409495537 ^ var34;
                                                                                        throw new IllegalAccessException();
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        != -853892511
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                    != (1658144406 ^ var34)
                                                            );

                                                            int var59 = 684741806 ^ var34;
                                                            throw new RuntimeException("double");
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1820598610
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                == (1173328449 ^ var34)) {
                                                                int var56 = 1726386754 ^ var34;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        == -612367776
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        == (307730590 ^ var34)) {
                                                                    int var57 = 613495952 ^ var34;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            == -824259053
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                            == (2115491388 ^ var34)) {
                                                                        int var58 = 1215575304 ^ var34;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -181578600) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                            == (1276672375 ^ var34)) {
                                                            int var52 = 380004048 ^ var34;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1878793608
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                    == (884532191 ^ var34)) {
                                                                int var53 = 1811778757 ^ var34;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1505999296) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (923623840 ^ var34)
                                                );

                                                int var55 = 673564912 ^ var34;
                                                throw new RuntimeException("double");
                                            }

                                            var34 = m1550(var34, 988516721);
                                            break label341;
                                        }

                                        var34 = m1550(var34, 502099886);
                                        break label341;
                                    }

                                    var34 = 1376586656 ^ var34;
                                    break label341;
                                }

                                var34 = m1550(var34, 1061043118);
                                break label341;
                            }

                            var34 = 1268872430 ^ var34;
                            break label341;
                        }

                        var34 = 911099821 ^ var34;
                        break label341;
                    }

                    var34 = 334197797 ^ var34;
                }

                Throwable var9;
                while (true) {
                    try {
                        Throwable var25 = var51;
                        var9 = var25;
                        Object var26 = var5;
                        // $VF: monitorexit
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 577888017) {
                            var34 ^= 1123487193;
                            break;
                        }
                    } catch (Throwable var35) {
                        var51 = var35;
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                            case 577888017:
                                var34 ^= 0;
                                continue;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 577888017) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1218192627 ^ var34));

                    int var54 = 985060018 ^ var34;
                    throw new RuntimeException("double");
                }

                Throwable var27 = var9;
                throw var27;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1424499726) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1452016949 ^ var34)) {
                        int var49 = 1426667291 ^ var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 902410715
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (2145627588 ^ var34)) {
                            var49 = 695107128 ^ var34;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -2023062542) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (939054733 ^ var34)) {
                    int var10000 = 906841935 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 724647913
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (827027732 ^ var34)) {
                        var10000 = 1809688817 ^ var34;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void m1543() {
        int var19;
        var19 = 229833435 ^ 568280682 ^ 877242741;
        label320:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1054822880) {
            Throwable var4;
            label331: {
                var19 = 1378819617 ^ var19;
                BackTrack var1 = this;
                Object var5 = var1.f1735;
                Object var2 = var5;
                synchronized (var5){} // $VF: monitorenter 
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1347968810) {
                    var19 = 651509933 ^ var19;

                    Throwable var10000;
                    label370: {
                        label303: {
                            label302: {
                                label301: {
                                    label349: {
                                        label350: {
                                            label323: {
                                                label297: {
                                                    label351: {
                                                        label324: {
                                                            label294:
                                                            while (true) {
                                                                try {
                                                                    BackTrack var6 = this;
                                                                    Queue var7 = var6.f1734;
                                                                    Object var8 = var7.poll();
                                                                    BackTrack.TimedPacket var9 = (BackTrack.TimedPacket)var8;
                                                                    BackTrack.TimedPacket var3 = var9;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != 1727158851) {
                                                                        break label324;
                                                                    }

                                                                    var19 ^= 1763600110;
                                                                    if (var9 == null) {
                                                                        break;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != 771845424) {
                                                                        break label323;
                                                                    }

                                                                    var19 ^= 1391294890;
                                                                    BackTrack var14 = this;
                                                                    BackTrack.TimedPacket var15 = var3;
                                                                    Packet var16 = BackTrack.TimedPacket.access$200(var15);
                                                                    var14.m1544(var16);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != -1184194462) {
                                                                        break label350;
                                                                    }
                                                                } catch (Throwable var25) {
                                                                    var10000 = var25;
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                        case -1492838055:
                                                                            break label303;
                                                                        case -1184194462:
                                                                            break label302;
                                                                        case 771845424:
                                                                            break label349;
                                                                        case 1727158851:
                                                                            break label301;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }
                                                                }

                                                                label284:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                                                        case 149390842:
                                                                            var19 ^= 1505146842;
                                                                            break label284;
                                                                        case 325085238:
                                                                            break;
                                                                        case 1157279134:
                                                                        default:
                                                                            break label351;
                                                                        case 1444919362:
                                                                            break label284;
                                                                    }
                                                                }

                                                                label249: {
                                                                    label248: {
                                                                        label247: {
                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var19
                                                                                    )
                                                                                    != 206440437) {
                                                                                    throw null;
                                                                                }
                                                                            } catch (IOException var23) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var19
                                                                                )) {
                                                                                    case 955288385:
                                                                                        break label248;
                                                                                    case 1960779440:
                                                                                        break label247;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            try {
                                                                                throw new IOException();
                                                                            } catch (IOException var22) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var19
                                                                                )) {
                                                                                    case 955288385:
                                                                                        break label248;
                                                                                    case 1960779440:
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }
                                                                        }

                                                                        var19 ^= 403493857;
                                                                        break label249;
                                                                    }

                                                                    var19 = m1550(var19, 831070559);
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                    != -1262911048) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                                != -1262911048
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                            != (1186111559 ^ var19)
                                                                    );

                                                                    int var32 = 1123012987 ^ var19;
                                                                    throw new IOException("double");
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                                                        case 197458941:
                                                                            var19 ^= 2051636095;
                                                                        case 740891502:
                                                                            continue label294;
                                                                        case 1719074901:
                                                                            break;
                                                                        case 1851663438:
                                                                        default:
                                                                            break label320;
                                                                    }
                                                                }
                                                            }

                                                            var19 ^= 824217229;

                                                            try {
                                                                Object var10 = var2;
                                                                // $VF: monitorexit
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                    == -1492838055) {
                                                                    var19 ^= 877278874;
                                                                    break label297;
                                                                }
                                                                break label351;
                                                            } catch (Throwable var24) {
                                                                var10000 = var24;
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                    case -1492838055:
                                                                        break label303;
                                                                    case -1184194462:
                                                                        break label302;
                                                                    case 771845424:
                                                                        break label349;
                                                                    case 1727158851:
                                                                        break label301;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }
                                                        }

                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1727158851
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                != (2077593674 ^ var19)
                                                        );

                                                        int var44 = 962887945 ^ var19;
                                                        throw new RuntimeException("double");
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1492838055) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                            == (55599897 ^ var19)) {
                                                            int var38 = 87400430 ^ var19;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1456647910
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                    == (802770112 ^ var19)) {
                                                                int var39 = 315205250 ^ var19;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 89435528) {
                                                    var19 = 1435451282 ^ var19;

                                                    label186: {
                                                        label185: {
                                                            label184: {
                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)
                                                                        != 83405958) {
                                                                        throw null;
                                                                    }
                                                                } catch (IllegalAccessException var21) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                        case -1456647910:
                                                                            break label185;
                                                                        case 1170118107:
                                                                            break label184;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                try {
                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var20) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                        case -1456647910:
                                                                            break label185;
                                                                        case 1170118107:
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }
                                                            }

                                                            var19 = m1550(var19, 783495828);
                                                            break label186;
                                                        }

                                                        var19 = m1550(var19, 320948748);
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 807862650) {
                                                        label145:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                                                case 15594989:
                                                                    return;
                                                                case 128529503:
                                                                    var19 = 66703134 ^ var19;
                                                                    return;
                                                                case 1177173099:
                                                                    break;
                                                                case 2131909613:
                                                                default:
                                                                    break label145;
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 807862650) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (835780648 ^ var19)
                                                    );

                                                    int var43 = 1803146678 ^ var19;
                                                    throw new IOException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 902955025) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                        == (1828779348 ^ var19)) {
                                                        int var40 = 1117850896 ^ var19;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 89435528
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                == (422122298 ^ var19)) {
                                                            int var41 = 2114301204 ^ var19;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 803830154
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                    == (1100327003 ^ var19)) {
                                                                int var42 = 956163531 ^ var19;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 771845424) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1030322008 ^ var19));

                                            int var34 = 612036402 ^ var19;
                                            throw new IllegalAccessException("double");
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1184194462) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (534613744 ^ var19));

                                        int var33 = 2077505744 ^ var19;
                                        throw new RuntimeException("double");
                                    }

                                    var19 = m1550(var19, 1668094044);
                                    break label370;
                                }

                                var19 = 175341234 ^ var19;
                                break label370;
                            }

                            var19 = m1550(var19, 830497270);
                            break label370;
                        }

                        var19 = m1550(var19, 1380816593);
                    }

                    while (true) {
                        try {
                            Throwable var11 = var10000;
                            var4 = var11;
                            Object var12 = var2;
                            // $VF: monitorexit
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 896118739) {
                                var19 ^= 1075279352;
                                break label331;
                            }
                            break;
                        } catch (Throwable var26) {
                            var10000 = var26;
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                case 896118739:
                                    var19 ^= 0;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 896118739) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1100174314 ^ var19)) {
                        int var35 = 648333202 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 955288385
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (700295028 ^ var19)) {
                            var35 = 573540228 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1347968810
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2096496366 ^ var19)) {
                                var35 = 267072508 ^ var19;
                                throw new IOException();
                            }
                        }
                    }
                }
            }

            Throwable var13 = var4;
            throw var13;
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1054822880) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (525016042 ^ var19));

        int var31 = 165268410 ^ var19;
        throw new IOException("double");
    }

    private void m1544(Packet<?> par0) {
        int var17;
        label140: {
            var17 = 1187227578 ^ 1409577801 ^ 877242741;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 880012337) {
                var17 = 497968953 ^ var17;
                Minecraft var2 = mc;
                NetHandlerPlayClient var5 = var2.getNetHandler();
                if (var5 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -654256647) {
                        var17 = 1549517336 ^ var17;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -654256647) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1830561257 ^ var17));

                    int var31 = 484626687 ^ var17;
                    throw new IOException("double");
                }

                var17 = m1550(var17, 361415115);

                try {
                    Packet var6 = par0;
                    Packet var4 = var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1968626593) {
                        break label140;
                    }

                    var17 ^= 1450075572;
                    Packet var7 = var4;
                    Minecraft var3 = mc;
                    NetHandlerPlayClient var9 = var3.getNetHandler();
                    var7.processPacket(var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -970590717) {
                        break label140;
                    }

                    var17 ^= 1026916872;
                } catch (ThreadQuickExitException var15) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                        case -970590717:
                            var17 = 927761346 ^ var17;
                            break;
                        case 1968626593:
                            var17 = m1550(var17, 1629677174);
                            break;
                        default:
                            throw new IllegalAccessException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 2084694034) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 2084694034) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1514703255 ^ var17));

                        int var10000 = 114183217 ^ var17;
                        throw new RuntimeException("double");
                    }

                    var17 = 679747063 ^ var17;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 797566530) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 797566530) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (2062974034 ^ var17));

                    int var27 = 1801440184 ^ var17;
                    throw new IOException("double");
                }

                var17 = m1550(var17, 1773311912);

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 96677961) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var14) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                        case 986644754:
                            var17 = m1550(var17, 1536309494);
                            break;
                        case 1646091009:
                            var17 = 814248884 ^ var17;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -429996384) {
                    var17 = m1550(var17, 2076702753);
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1646091009) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (864643079 ^ var17)) {
                    int var23 = 2006744568 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 880012337
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1005312443 ^ var17)) {
                        var23 = 2006049997 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -429996384
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (895554770 ^ var17)) {
                            var23 = 1665082607 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 986644754
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (922711749 ^ var17)) {
                                var23 = 1050029800 ^ var17;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1968626593) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1920369338 ^ var17)) {
                int var28 = 359345093 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1004455227
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1395860546 ^ var17)) {
                    var28 = 407411397 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -970590717
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1526686049 ^ var17)) {
                        var28 = 248401574 ^ var17;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private boolean m1545() {
        int var14 = 926414769 ^ 1344671108 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1698522622) {
            var14 = 1524747454 ^ var14;
            BackTrack var1 = this;
            Object var4 = var1.f1735;
            Object var2 = var4;
            synchronized (var4){} // $VF: monitorenter 
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1305280496) {
                var14 ^= 874770833;

                try {
                    BackTrack var5 = this;
                    Queue var6 = var5.f1734;
                    boolean var7 = var6.isEmpty();
                    Object var11 = var2;
                    // $VF: monitorexit
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -321686663) {
                        var14 ^= 1030539261;
                        return var7;
                    }
                } catch (Throwable var16) {
                    Throwable var18 = var16;
                    label66:
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                        case -321686663:
                            var14 ^= 20264047;

                            Throwable var3;
                            while (true) {
                                try {
                                    Throwable var8 = var18;
                                    var3 = var8;
                                    Object var9 = var2;
                                    // $VF: monitorexit
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -444936191) {
                                        break label66;
                                    }

                                    var14 ^= 1364951645;
                                    break;
                                } catch (Throwable var15) {
                                    var18 = var15;
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                        case -444936191:
                                            var14 ^= 0;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }
                            }

                            Throwable var10 = var3;
                            throw var10;
                        default:
                            throw new IOException("Error in hash");
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -444936191) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1314066884 ^ var14)) {
                    int var19 = 129744276 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -321686663
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1802798819 ^ var14)) {
                        var19 = 217640564 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1873199851
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (197748896 ^ var14)) {
                            var19 = 1403708604 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1305280496
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (605766237 ^ var14)) {
                                var19 = 779017305 ^ var14;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1698522622) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1896490114 ^ var14));

            int var10000 = 2062055367 ^ var14;
            throw new RuntimeException("double");
        }
    }

    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void m1546() {
        int var13 = 2074687997 ^ 1740979665 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1093495497) {
            Throwable var3;
            label152: {
                label151: {
                    label174: {
                        label149: {
                            var13 = 1124789163 ^ var13;
                            BackTrack var1 = this;
                            Object var4 = var1.f1735;
                            Object var2 = var4;
                            synchronized (var4){} // $VF: monitorenter 
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1501181843) {
                                var13 ^= 1722563373;

                                try {
                                    BackTrack var5 = this;
                                    Queue var6 = var5.f1734;
                                    var6.clear();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1813769976) {
                                        break label149;
                                    }

                                    var13 ^= 307730410;
                                    Object var7 = var2;
                                    // $VF: monitorexit
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -22589016) {
                                        var13 ^= 1771057112;
                                        break label174;
                                    }
                                } catch (Throwable var16) {
                                    Throwable var21 = var16;
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                        case -22589016:
                                            var13 = m1550(var13, 1244707302);
                                            break;
                                        case 1813769976:
                                            var13 = m1550(var13, 1483157004);
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    while (true) {
                                        try {
                                            Throwable var8 = var21;
                                            var3 = var8;
                                            Object var9 = var2;
                                            // $VF: monitorexit
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1356685670) {
                                                var13 ^= 1711291869;
                                                break label152;
                                            }
                                            break label151;
                                        } catch (Throwable var15) {
                                            var21 = var15;
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                                case -1356685670:
                                                    var13 ^= 0;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -275900928) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (429166975 ^ var13)) {
                                    int var22 = 130867449 ^ var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -22589016
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (221505813 ^ var13)) {
                                        var22 = 1420069584 ^ var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1625067407
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1132257494 ^ var13)) {
                                            var22 = 1762883061 ^ var13;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1501181843
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2130625271 ^ var13)) {
                                                var22 = 204025562 ^ var13;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1813769976) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (769054593 ^ var13));

                        int var30 = 1220816188 ^ var13;
                        throw new IOException("double");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1306120341) {
                        var13 = 1807025965 ^ var13;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 168064165) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var14) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                case -275900928:
                                    var13 = 1561267825 ^ var13;
                                    break;
                                case 1801640786:
                                    var13 = 227710939 ^ var13;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 133588362) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                        case 233696360:
                                            var13 = 1358148534 ^ var13;
                                        case 362887327:
                                            return;
                                        case 1208017530:
                                            break;
                                        case 1637329293:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1801640786) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (566157609 ^ var13));

                                            int var29 = 975871611 ^ var13;
                                            throw new IllegalAccessException("double");
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 133588362) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (724197636 ^ var13));

                            int var28 = 1793235397 ^ var13;
                            throw new RuntimeException("double");
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1356685670) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1591753529 ^ var13)) {
                        int var26 = 1796941684 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1306120341
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (138483282 ^ var13)) {
                            var26 = 1059947171 ^ var13;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            Throwable var10 = var3;
            throw var10;
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1093495497) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (122811081 ^ var13));

            int var10000 = 155537293 ^ var13;
            throw new IllegalAccessException("double");
        }
    }

    private void m1547() {
        int var14 = 1842982423 ^ 665236611 ^ 877242741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -239755509) {
            var14 = 1666638089 ^ var14;
            BackTrack var1 = this;
            Object var2 = null;
            var1.f1737 = (EntityPlayer)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -352151744) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -352151744) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (506017964 ^ var14));

                int var21 = 1245190968 ^ var14;
                throw new RuntimeException("double");
            }

            var14 = 836475073 ^ var14;
            BackTrack var3 = this;
            long var7 = 0L;
            var3.f1738 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1709068617) {
                var14 ^= 1114177087;
                BackTrack var4 = this;
                BaseTracker var5 = var4.f1736;
                Vec3 var9 = f1726;
                var5.setBase(var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1989779635) {
                    var14 ^= 1177639909;
                    BackTrack var6 = this;
                    BackTrack var10 = this;
                    String var11 = var10.m1540();
                    var6.setSuffix(var11);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1192460185) {
                        var14 = 1785595346 ^ var14;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1192460185) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1113168232 ^ var14)) {
                int var10000 = 1976714040 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1709068617
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (290168984 ^ var14)) {
                    var10000 = 1888550890 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1989779635
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (642892380 ^ var14)) {
                        var10000 = 1000406120 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 342053130
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2063574845 ^ var14)) {
                            var10000 = 37339282 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -239755509
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (644558051 ^ var14)) {
                                var10000 = 14758013 ^ var14;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1741[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1741[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1741[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1741[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1741[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1741[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1741[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1741[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1741[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1741[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1741[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1741[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1741[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var11 = 1039742240 ^ 533303775 ^ Integer.parseInt("840277572");
        int var8 = new Random(6397689206381774314L).nextInt();
        f1739 = 2026129396 ^ var8;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2127964712) {
            var11 = 597304200 ^ var11;
            double var1 = 0.0;
            double var3 = 0.0;
            double var5 = 0.0;
            Vec3 var0 = new Vec3(var1, var3, var5);
            f1726 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1644639847) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1788326293 ^ var11)) {
                    int var10000 = 437742032 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2127964712
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1451611186 ^ var11)) {
                        var10000 = 1296366783 ^ var11;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String mrnhdqpagt(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1548() {
        return new byte[]{8, 18, 102, 35, 49, 99, 76, 53, 38, 123};
    }

    private static byte[] m1549() {
        return new byte[]{-57, -37, 83, 127, 4, 34};
    }

    private static int m1550(int par0, int par1) {
        return par0 ^ par1;
    }

    private static final class TimedPacket {
        private Packet<?> f2850;
        private long f2851;
        private static int f2852;
        private transient int f2853;
        private static byte[] f2854 = m3002();
        private static String[] f2855 = new String[15];

        private TimedPacket(Packet<?> par0, long par1) {
        super();
            int var11 = 2078403838 ^ 1843138398;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                    case 5036443:
                    default:
                        throw new IOException();
                    case 186122043:
                        var11 = 616653065 ^ var11;
                    case 1554132409:
                        var11 = 1537559856 ^ 833093895 ^ Integer.parseInt("1492242078");
                        this.f2853 = 985276390 ^ f2852;

                        label22:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                case 46731227:
                                    var11 ^= 2094668247;
                                    break label22;
                                case 357772335:
                                default:
                                    throw new IOException();
                                case 462701048:
                                    break;
                                case 2029902995:
                                    break label22;
                            }
                        }

                        var11 = 1337301277 ^ var11;
                        BackTrack.TimedPacket var6 = this;
                        Packet var5 = par0;
                        var6.f2850 = var5;
                        var11 = 2041146266 ^ var11;
                        BackTrack.TimedPacket var7 = this;
                        long var8 = par1;
                        var7.f2851 = var8;
                        var11 = 1271813781 ^ var11;
                        return;
                    case 1781080322:
                }
            }
        }

        static {
            f2855[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
            f2855[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
            f2855[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
            f2855[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
            f2855[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
            f2855[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
            f2855[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
            f2855[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
            f2855[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
            f2855[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
            f2855[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
            f2855[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
            f2855[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
            f2855[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
            f2855[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
            int var3 = new Random(-6182895178090311654L).nextInt();
            f2852 = 1596385738 ^ var3;
        }

        public static String ukuqgcfeah(byte[] par0, int par1) {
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
                byte[] var27 = f2854;
                int var31 = var7;
                byte[] var34 = f2854;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var28 = var27[var32];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var13[var17] = var23;
                var7++;
            }
        }

        private static byte[] m3002() {
            return new byte[]{
                6,
                126,
                112,
                104,
                91,
                76,
                40,
                126,
                100,
                116,
                65,
                30,
                10,
                66,
                17,
                127,
                35,
                26,
                89,
                102,
                67,
                68,
                110,
                5,
                4,
                108,
                57,
                34,
                3,
                93,
                102,
                18,
                28,
                46,
                31,
                40,
                46,
                79,
                118,
                24,
                105,
                87,
                97,
                94,
                84
            };
        }

        private static int m3003(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
