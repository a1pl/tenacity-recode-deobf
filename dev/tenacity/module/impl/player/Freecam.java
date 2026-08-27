package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.NumberSetting;
import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovementInput;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Freecam extends Module {
    private static final int f2814 = -8008;
    private NumberSetting f2815;
    private EntityOtherPlayerMP f2816;
    private static int f2817;
    private transient int f2818;
    private static String f2819 = ByteBuffer.wrap(m2837()).asCharBuffer().toString();
    private static String[] f2820 = new String[15];

    public Freecam() {
        super("Freecam", Category.PLAYER, "allows you to look around freely");
        int var24 = 1465876606 ^ 1155399117;
        
        String var2 = "Freecam";
        Category var3 = Category.PLAYER;
        String var4 = "allows you to look around freely";
        
        var24 = m2838(var24, 1563257452);
        var24 = 906402531 ^ 1333811505 ^ Integer.parseInt("925488141");
        this.f2818 = 180941905 ^ f2817;
        var24 = 379562191 ^ var24;
        var24 = 650272278 ^ var24;
        Freecam var13 = this;
        String var18 = "Speed";
        double var5 = 1.0;
        double var7 = 9.5;
        double var9 = 0.1;
        double var11 = 0.1;
        NumberSetting var15 = new NumberSetting(var18, var5, var7, var9, var11);
        var13.f2815 = var15;
        var24 = 990510124 ^ var24;
        Freecam var14 = this;
        byte var16 = 1;
        Setting[] var17 = new Setting[var16];
        byte var19 = 0;
        Freecam var20 = this;
        NumberSetting var21 = var20.f2815;
        var17[var19] = var21;
        var14.addSettings(var17);
        var24 = 1351777003 ^ var24;
    }

    @Override
    public void onEnable() {
        int var46 = 603792728 ^ 570811949 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -480202288) {
            var46 = 2005366404 ^ var46;
            Freecam var1 = this;
            byte var7 = (byte)((var1.isInGame()) ? 1 : 0);
            if (var7 == (1810587838 ^ var46)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1599800819) {
                    var46 ^= 455037492;
                    Freecam var23 = this;
                    byte var36 = (byte)(1895051914 ^ var46);
                    var23.toggleSilent((var36 != 0));
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2019453869) {
                        var46 = 629673783 ^ var46;
                        return;
                    }
                }
            } else {
                label146: {
                    var46 = 1551970332 ^ var46;
                    Freecam var8 = this;
                    Minecraft var3 = mc;
                    WorldClient var39 = var3.theWorld;
                    Minecraft var4 = mc;
                    EntityPlayerSP var42 = var4.thePlayer;
                    GameProfile var43 = var42.getGameProfile();
                    EntityOtherPlayerMP var2 = new EntityOtherPlayerMP(var39, var43);
                    var8.f2816 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1152219887) {
                        var46 = 583199340 ^ var46;
                        Freecam var9 = this;
                        EntityOtherPlayerMP var10 = var9.f2816;
                        Minecraft var24 = mc;
                        EntityPlayerSP var25 = var24.thePlayer;
                        var10.copyLocationAndAnglesFrom(var25);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1387932048) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1387932048) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (964255475 ^ var46));

                            int var62 = 1014826941 ^ var46;
                            throw new IllegalAccessException("double");
                        }

                        var46 = 594354325 ^ var46;
                        Freecam var11 = this;
                        EntityOtherPlayerMP var12 = var11.f2816;
                        Minecraft var26 = mc;
                        EntityPlayerSP var27 = var26.thePlayer;
                        float var28 = var27.rotationYawHead;
                        var12.rotationYawHead = var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1238576423) {
                            break label146;
                        }

                        var46 = 1307098240 ^ var46;
                        Freecam var13 = this;
                        EntityOtherPlayerMP var14 = var13.f2816;
                        double var29 = 0.0;
                        double var40 = 0.0;
                        double var5 = 0.0;
                        var14.setVelocity(var29, var40, var5);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -647416101) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -647416101) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1413504730 ^ var46));

                            int var61 = 1032904447 ^ var46;
                            throw new IOException("double");
                        }

                        var46 = 1224656816 ^ var46;
                        Freecam var15 = this;
                        EntityOtherPlayerMP var16 = var15.f2816;
                        byte var31 = (byte)(869523818 ^ var46);
                        var16.noClip = (var31 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1633744039) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1633744039) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (76233401 ^ var46));

                            int var60 = 898493076 ^ var46;
                            throw new IllegalAccessException("double");
                        }

                        var46 = 1036603155 ^ var46;
                        Freecam var17 = this;
                        EntityOtherPlayerMP var18 = var17.f2816;
                        byte var32 = (byte)(236629625 ^ var46);
                        var18.setInvisible((var32 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1893036992) {
                            break label146;
                        }

                        var46 = 947510262 ^ var46;
                        Minecraft var19 = mc;
                        WorldClient var20 = var19.theWorld;
                        short var33 = (short)(-912485066 ^ var46);
                        Freecam var37 = this;
                        EntityOtherPlayerMP var38 = var37.f2816;
                        var20.addEntityToWorld(var33, var38);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1290032015) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1290032015) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1901554186 ^ var46));

                            int var59 = 1653064573 ^ var46;
                            throw new IllegalAccessException("double");
                        }

                        var46 = 364391106 ^ var46;
                        Minecraft var21 = mc;
                        Freecam var34 = this;
                        EntityOtherPlayerMP var35 = var34.f2816;
                        var21.setRenderViewEntity(var35);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 517667425) {
                            var46 = 1064370040 ^ var46;
                            Freecam var22 = this;
                            var22.onEnable();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -446889568) {
                                var46 = 2015915555 ^ var46;
                                return;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -446889568) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1487727117 ^ var46));

                            int var58 = 401047123 ^ var46;
                            throw new RuntimeException("double");
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 517667425) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1517221895 ^ var46)) {
                            int var56 = 4336066 ^ var46;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1152219887
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (963460450 ^ var46)) {
                                var56 = 1033487645 ^ var46;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1893036992) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1549369678 ^ var46)) {
                    int var63 = 1009072606 ^ var46;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1411256854
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (511370061 ^ var46)) {
                        var63 = 892259016 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1599800819
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1018776336 ^ var46)) {
                            var63 = 2121110042 ^ var46;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2019453869
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1534081444 ^ var46)) {
                                var63 = 342122245 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1238576423
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (772296148 ^ var46)) {
                                    var63 = 631117025 ^ var46;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -480202288) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (531733392 ^ var46));

            int var10000 = 871455098 ^ var46;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public void onDisable() {
        int var17;
        label108: {
            label105: {
                var17 = 1241992616 ^ 993587854 ^ 496293199;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1700483915) {
                    var17 ^= 1301042827;
                    Freecam var1 = this;
                    byte var3 = (byte)((var1.isInGame()) ? 1 : 0);
                    if (var3 == (556219618 ^ var17)) {
                        var17 ^= 1252419734;
                        break label105;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 154789649) {
                        break label108;
                    }

                    var17 ^= 1122978487;
                    Freecam var4 = this;
                    EntityOtherPlayerMP var5 = var4.f2816;
                    if (var5 == null) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 22283916:
                                    var17 ^= 139010593;
                                    break label105;
                                case 1501579135:
                                default:
                                    break label108;
                                case 1617175910:
                                    break label105;
                                case 1765769830:
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 507753131) {
                        var17 = 1747544851 ^ var17;
                        Minecraft var6 = mc;
                        Minecraft var2 = mc;
                        EntityPlayerSP var11 = var2.thePlayer;
                        var6.setRenderViewEntity(var11);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1594419760) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1594419760) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (285145893 ^ var17));

                            int var25 = 1797516500 ^ var17;
                            throw new IOException("double");
                        }

                        var17 = 1989291141 ^ var17;
                        Minecraft var7 = mc;
                        WorldClient var8 = var7.theWorld;
                        Freecam var12 = this;
                        EntityOtherPlayerMP var13 = var12.f2816;
                        var8.removeEntity(var13);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -342258149) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -342258149) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (490063504 ^ var17));

                            int var24 = 721945194 ^ var17;
                            throw new IllegalAccessException("double");
                        }

                        var17 = 834004559 ^ var17;
                        Freecam var9 = this;
                        Object var14 = null;
                        var9.f2816 = (EntityOtherPlayerMP)var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1714863202) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1714863202) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1700289554 ^ var17));

                            int var23 = 1267925541 ^ var17;
                            throw new IllegalAccessException("double");
                        }

                        var17 = 658998264 ^ var17;
                        break label105;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 507753131) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (109794044 ^ var17)) {
                        int var10000 = 1631921802 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1700483915
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (26003117 ^ var17)) {
                            var10000 = 869196313 ^ var17;
                            throw new IOException("double");
                        }
                    }
                }
            }

            Freecam var10 = this;
            var10.onDisable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1544201123) {
                var17 = 583041578 ^ var17;
                return;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1544201123) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1120202018 ^ var17)) {
                    int var27 = 524410598 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1242477298
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1857530313 ^ var17)) {
                        var27 = 1681882000 ^ var17;
                        throw new RuntimeException();
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 154789649) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1162007059 ^ var17));

        int var26 = 1507483467 ^ var17;
        throw new IOException("double");
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var13;
        label103: {
            label113: {
                var13 = 1984083157 ^ 829762015 ^ 496293199;
                label82:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -719699414) {
                    var13 ^= 757381389;
                    Freecam var2 = this;
                    byte var4 = (byte)((var2.isInGame()) ? 1 : 0);
                    if (var4 != (2005397832 ^ var13)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1136686525) {
                            break label103;
                        }

                        var13 ^= 2035286315;
                        Freecam var5 = this;
                        EntityOtherPlayerMP var6 = var5.f2816;
                        if (var6 != null) {
                            label88:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                    case 214069096:
                                        var13 ^= 1350301422;
                                    case 991329852:
                                        break label88;
                                    case 1060335284:
                                        break;
                                    case 1364864304:
                                    default:
                                        break label82;
                                }
                            }

                            Freecam var7 = this;
                            var7.m2833();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -178244502) {
                                var13 ^= 1266311909;
                                Freecam var8 = this;
                                var8.m2834();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1363991744) {
                                    var13 ^= 1061621587;
                                    Freecam var9 = this;
                                    var9.m2835();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1418418649) {
                                        var13 = 1307601976 ^ var13;
                                        return;
                                    }
                                    break label103;
                                }
                            }
                            break label113;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1992262424) {
                            break label113;
                        }

                        var13 ^= 570040822;
                    } else {
                        label98:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                case 127341820:
                                    var13 ^= 1487544541;
                                    break label98;
                                case 475306949:
                                default:
                                    break label113;
                                case 777113701:
                                    break label98;
                                case 1336054758:
                            }
                        }
                    }

                    Freecam var10 = this;
                    byte var3 = (byte)(791531925 ^ var13);
                    var10.toggleSilent((var3 != 0));
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 2037288105) {
                        var13 = 1266000884 ^ var13;
                        return;
                    }
                    break label113;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -719699414) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (702757915 ^ var13));

                int var10000 = 1581300434 ^ var13;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1363991744) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1858671336 ^ var13)) {
                    int var19 = 1341236832 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 2037288105
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1331220367 ^ var13)) {
                        var19 = 50873376 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1992262424
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (96032732 ^ var13)) {
                            var19 = 203038768 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -178244502
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1850366681 ^ var13)) {
                                var19 = 658554645 ^ var13;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1418418649) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (484950736 ^ var13)) {
                int var16 = 711349271 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1136686525
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (442009072 ^ var13)) {
                    var16 = 1133851656 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 583242507
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (679513752 ^ var13)) {
                        var16 = 1693690660 ^ var13;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }


    public void onMoveInputEvent(MoveInputEvent par0) {
        int var5 = 26302823 ^ 2056183427 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 878351707) {
            var5 ^= 2010075034;
            Freecam var2 = this;
            var2.m2834();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1977554552) {
                var5 = 1618322775 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1977554552) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (551318569 ^ var5)) {
                int var10000 = 867490879 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 878351707
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1059751630 ^ var5)) {
                    var10000 = 210774174 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1987198157
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (24291375 ^ var5)) {
                        var10000 = 1975633144 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var16 = 52194846 ^ 854786476 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1675483113) {
            var16 = 11781674 ^ var16;
            SendPacketEvent var2 = par0;
            Packet var4 = var2.getPacket();
            Packet var3 = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1715726009) {
                label98: {
                    label97: {
                        label96: {
                            var16 = 201826174 ^ var16;
                            Packet var5 = var3;
                            byte var6 = (byte)((var5 instanceof C0APacketAnimation) ? 1 : 0);
                            if (var6 == (550495145 ^ var16)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 108993865) {
                                    break label96;
                                }

                                var16 = 2106331837 ^ var16;
                                Packet var7 = var3;
                                byte var8 = (byte)((var7 instanceof C02PacketUseEntity) ? 1 : 0);
                                if (var8 == (1564733716 ^ var16)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -367032158) {
                                        break label97;
                                    }

                                    var16 ^= 1691005429;
                                    Packet var9 = var3;
                                    byte var10 = (byte)((var9 instanceof C07PacketPlayerDigging) ? 1 : 0);
                                    if (var10 == (965296353 ^ var16)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -867563767) {
                                            break label98;
                                        }

                                        var16 ^= 1495068067;
                                        Packet var11 = var3;
                                        byte var12 = (byte)((var11 instanceof C08PacketPlayerBlockPlacement) ? 1 : 0);
                                        if (var12 == (1620421954 ^ var16)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                                    case 168481096:
                                                        break;
                                                    case 186752826:
                                                        var16 = 938379376 ^ var16;
                                                        return;
                                                    case 543453782:
                                                        return;
                                                    case 2045733048:
                                                    default:
                                                        break label98;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 78473747) {
                                            break label97;
                                        }

                                        var16 = 1849545183 ^ var16;
                                    } else {
                                        var16 = m2838(var16, 924925052);
                                    }
                                } else {
                                    var16 = 1407946121 ^ var16;
                                }
                            } else {
                                var16 ^= 778542900;
                            }

                            SendPacketEvent var13 = par0;
                            var13.cancel();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1967383784) {
                                var16 = 1507023279 ^ var16;
                                return;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 108993865) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1422033268 ^ var16)) {
                                int var27 = 1648699618 ^ var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1967383784
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (124654260 ^ var16)) {
                                    var27 = 129489105 ^ var16;
                                    throw new IOException();
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 78473747) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1755829861 ^ var16)) {
                            int var25 = 1131196997 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -367032158
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1658846280 ^ var16)) {
                                var25 = 1040261658 ^ var16;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -867563767) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1370073119 ^ var16));

                int var24 = 2022053451 ^ var16;
                throw new IllegalAccessException("double");
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1143395950) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (759461672 ^ var16)) {
                        int var22 = 1732669429 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1715726009
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1274434412 ^ var16)) {
                            var22 = 764075721 ^ var16;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1675483113) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (259158508 ^ var16));

            int var10000 = 361486288 ^ var16;
            throw new RuntimeException("double");
        }
    }

    private void m2833() {
        int var20 = 1653820483 ^ 1524939282 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 790173937) {
            var20 ^= 1790244138;
            C03PacketPlayer.C04PacketPlayerPosition var1 = new C03PacketPlayer.C04PacketPlayerPosition(var7, var11, var14, var17);
            Minecraft var2 = mc;
            EntityPlayerSP var6 = var2.thePlayer;
            double var7 = var6.posX;
            Minecraft var3 = mc;
            EntityPlayerSP var9 = var3.thePlayer;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2059317666) {
                var20 ^= 641720068;
                AxisAlignedBB var10 = var9.getEntityBoundingBox();
                double var11 = var10.minY;
                Minecraft var4 = mc;
                EntityPlayerSP var13 = var4.thePlayer;
                double var14 = var13.posZ;
                Minecraft var5 = mc;
                EntityPlayerSP var16 = var5.thePlayer;
                boolean var17 = var16.onGround;
                
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1262504323) {
                    var20 = 617348693 ^ var20;
                    PacketUtils.sendPacketNoEvent(var1);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1830796074) {
                        var20 = 173546619 ^ var20;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1830796074) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1534014386 ^ var20));

                    int var25 = 2072621022 ^ var20;
                    throw new IllegalAccessException("double");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1262504323) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2092992188 ^ var20)) {
                int var10000 = 1679137946 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 790173937
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1191172518 ^ var20)) {
                    var10000 = 642668378 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2059317666
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (490715707 ^ var20)) {
                        var10000 = 1764717718 ^ var20;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private void m2834() {
        int var36;
        label143: {
            label125: {
                var36 = 232718627 ^ 1374997781 ^ 496293199;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 234408906) {
                    var36 = 445933880 ^ var36;
                    Minecraft var1 = mc;
                    EntityPlayerSP var3 = var1.thePlayer;
                    if (var3 == null) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                case 10777174:
                                    var36 = 70628745 ^ var36;
                                    return;
                                case 113429875:
                                    break;
                                case 794541233:
                                    return;
                                case 1255444007:
                                default:
                                    break label125;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -648314358) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -648314358) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (972533653 ^ var36));

                        int var48 = 883598480 ^ var36;
                        throw new IOException("double");
                    }

                    var36 = 1778824993 ^ var36;
                    Minecraft var4 = mc;
                    EntityPlayerSP var5 = var4.thePlayer;
                    MovementInput var6 = var5.movementInput;
                    if (var6 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1989264639) {
                            var36 = 1848836776 ^ var36;
                            return;
                        }
                    } else {
                        var36 = m2838(var36, 1219956765);
                        Minecraft var7 = mc;
                        EntityPlayerSP var8 = var7.thePlayer;
                        MovementInput var9 = var8.movementInput;
                        float var2 = 0.0F;
                        var9.moveForward = var2;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -858342421) {
                            break label143;
                        }

                        var36 = 1358168571 ^ var36;
                        Minecraft var10 = mc;
                        EntityPlayerSP var11 = var10.thePlayer;
                        MovementInput var12 = var11.movementInput;
                        float var25 = 0.0F;
                        var12.moveStrafe = var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1266070577) {
                            var36 = 1646417480 ^ var36;
                            Minecraft var13 = mc;
                            EntityPlayerSP var14 = var13.thePlayer;
                            MovementInput var15 = var14.movementInput;
                            byte var26 = (byte)(1263304910 ^ var36);
                            var15.jump = (var26 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1516504690) {
                                break label143;
                            }

                            var36 = 2140921773 ^ var36;
                            Minecraft var16 = mc;
                            EntityPlayerSP var17 = var16.thePlayer;
                            MovementInput var18 = var17.movementInput;
                            byte var27 = (byte)(886529891 ^ var36);
                            var18.sneak = (var27 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1497695463) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1497695463) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (1499039961 ^ var36));

                                int var44 = 384989957 ^ var36;
                                throw new IOException("double");
                            }

                            var36 = 673548043 ^ var36;
                            Minecraft var19 = mc;
                            EntityPlayerSP var20 = var19.thePlayer;
                            float var28 = 0.0F;
                            var20.moveForward = var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -409550016) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -409550016) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (354688104 ^ var36));

                                int var43 = 1509912334 ^ var36;
                                throw new IOException("double");
                            }

                            var36 = 350540878 ^ var36;
                            Minecraft var21 = mc;
                            EntityPlayerSP var22 = var21.thePlayer;
                            float var29 = 0.0F;
                            var22.moveStrafing = var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1085301040) {
                                break label143;
                            }

                            var36 = 1287152420 ^ var36;
                            Minecraft var23 = mc;
                            EntityPlayerSP var24 = var23.thePlayer;
                            byte var30 = (byte)(1152282370 ^ var36);
                            var24.setSprinting((var30 != 0));
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 628324370) {
                                var36 = 620391165 ^ var36;
                                return;
                            }
                            break label125;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1266070577) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (530733730 ^ var36)) {
                        int var10000 = 523945155 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1989264639
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (898720103 ^ var36)) {
                            var10000 = 588728428 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 234408906
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (929011342 ^ var36)) {
                                var10000 = 799975793 ^ var36;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 628324370) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (645447234 ^ var36));

            int var49 = 1906211704 ^ var36;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -858342421) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (744355180 ^ var36)) {
                int var45 = 433996289 ^ var36;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1516504690
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1950113749 ^ var36)) {
                    var45 = 1730297850 ^ var36;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1085301040
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1602276767 ^ var36)) {
                        var45 = 1010889769 ^ var36;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    private void m2835() {
        int var234 = 13726741 ^ 174182537 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -1188852072) {
            var234 = 2079477413 ^ var234;
            Freecam var1 = this;
            EntityOtherPlayerMP var17 = var1.f2816;
            Freecam var2 = this;
            EntityOtherPlayerMP var117 = var2.f2816;
            double var118 = var117.posX;
            var17.prevPosX = var118;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 1722940339) {
                var234 = 508524220 ^ var234;
                Freecam var18 = this;
                EntityOtherPlayerMP var19 = var18.f2816;
                Freecam var120 = this;
                EntityOtherPlayerMP var121 = var120.f2816;
                double var122 = var121.posY;
                var19.prevPosY = var122;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -1798681005) {
                    label407: {
                        label483: {
                            label405: {
                                label484: {
                                    label403: {
                                        label402: {
                                            var234 = 1777222885 ^ var234;
                                            Freecam var20 = this;
                                            EntityOtherPlayerMP var21 = var20.f2816;
                                            Freecam var124 = this;
                                            EntityOtherPlayerMP var125 = var124.f2816;
                                            double var126 = var125.posZ;
                                            var21.prevPosZ = var126;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -608671368) {
                                                var234 = 627424536 ^ var234;
                                                Freecam var22 = this;
                                                EntityOtherPlayerMP var23 = var22.f2816;
                                                Freecam var128 = this;
                                                EntityOtherPlayerMP var129 = var128.f2816;
                                                double var130 = var129.posX;
                                                var23.lastTickPosX = var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -258637383) {
                                                    break label402;
                                                }

                                                var234 ^= 733616678;
                                                Freecam var24 = this;
                                                EntityOtherPlayerMP var25 = var24.f2816;
                                                Freecam var132 = this;
                                                EntityOtherPlayerMP var133 = var132.f2816;
                                                double var134 = var133.posY;
                                                var25.lastTickPosY = var134;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1387966328) {
                                                    break label403;
                                                }

                                                var234 ^= 2042699848;
                                                Freecam var26 = this;
                                                EntityOtherPlayerMP var27 = var26.f2816;
                                                Freecam var136 = this;
                                                EntityOtherPlayerMP var137 = var136.f2816;
                                                double var138 = var137.posZ;
                                                var27.lastTickPosZ = var138;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 1665946315) {
                                                    break label484;
                                                }

                                                var234 = 544414533 ^ var234;
                                                Freecam var28 = this;
                                                EntityOtherPlayerMP var29 = var28.f2816;
                                                Freecam var140 = this;
                                                EntityOtherPlayerMP var141 = var140.f2816;
                                                Minecraft var3 = mc;
                                                EntityPlayerSP var165 = var3.thePlayer;
                                                float var166 = var165.rotationYaw;
                                                var141.rotationYawHead = var166;
                                                var29.rotationYaw = var166;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 1624541410) {
                                                    var234 = 1535289503 ^ var234;
                                                    Freecam var30 = this;
                                                    EntityOtherPlayerMP var31 = var30.f2816;
                                                    Minecraft var142 = mc;
                                                    EntityPlayerSP var143 = var142.thePlayer;
                                                    float var144 = var143.rotationPitch;
                                                    var31.rotationPitch = var144;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1128149992) {
                                                        break label405;
                                                    }

                                                    var234 ^= 910806210;
                                                    Freecam var32 = this;
                                                    NumberSetting var33 = var32.f2815;
                                                    Double var34 = var33.getValue();
                                                    double var35 = var34;
                                                    double var8 = var35;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 244296201) {
                                                        break label483;
                                                    }

                                                    var234 = 1035938533 ^ var234;
                                                    double var37 = 0.0;
                                                    double var10 = var37;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -478741216) {
                                                        break label407;
                                                    }

                                                    var234 = 547324759 ^ var234;
                                                    double var39 = 0.0;
                                                    double var12 = var39;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -410327143) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -410327143
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                != (853221508 ^ var234)
                                                        );

                                                        int var268 = 1577372346 ^ var234;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var234 = 185767972 ^ var234;
                                                    double var41 = 0.0;
                                                    double var14 = var41;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1088543047) {
                                                        break label484;
                                                    }

                                                    var234 ^= 1661580825;
                                                    Minecraft var43 = mc;
                                                    GameSettings var44 = var43.gameSettings;
                                                    KeyBinding var45 = var44.keyBindForward;
                                                    byte var46 = (byte)((var45.isKeyDown()) ? 1 : 0);
                                                    if (var46 != (1424650958 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1487694222) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -1487694222
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (1534725137 ^ var234)
                                                            );

                                                            int var258 = 1920892380 ^ var234;
                                                            throw new IOException("double");
                                                        }

                                                        var234 = 842695163 ^ var234;
                                                        Freecam var47 = this;
                                                        Freecam var145 = this;
                                                        EntityOtherPlayerMP var146 = var145.f2816;
                                                        float var147 = var146.rotationYawHead;
                                                        double var167 = var8;
                                                        double[] var48 = var47.m2836(var147, var167);
                                                        double[] var16 = var48;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 914856363) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != 914856363
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (142814074 ^ var234)
                                                            );

                                                            int var257 = 157393720 ^ var234;
                                                            throw new IOException("double");
                                                        }

                                                        var234 = 1470896921 ^ var234;
                                                        double var49 = var10;
                                                        double[] var169 = var16;
                                                        byte var207 = (byte)(830269484 ^ var234);
                                                        double var170 = var169[var207];
                                                        double var51 = var49 + var170;
                                                        var10 = var51;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1947778719) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -1947778719
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (830118544 ^ var234)
                                                            );

                                                            int var256 = 777568550 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 15536820 ^ var234;
                                                        double var53 = var14;
                                                        double[] var172 = var16;
                                                        byte var208 = (byte)(831650457 ^ var234);
                                                        double var173 = var172[var208];
                                                        double var55 = var53 + var173;
                                                        var14 = var55;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1936730943) {
                                                            break label484;
                                                        }

                                                        var234 ^= 1734863499;
                                                    } else {
                                                        label392:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var234)) {
                                                                case 75917957:
                                                                    var234 ^= 35414749;
                                                                case 1263154381:
                                                                    break label392;
                                                                case 1759545866:
                                                                    break;
                                                                case 2001435915:
                                                                default:
                                                                    break label402;
                                                            }
                                                        }
                                                    }

                                                    Minecraft var57 = mc;
                                                    GameSettings var58 = var57.gameSettings;
                                                    KeyBinding var59 = var58.keyBindBack;
                                                    byte var60 = (byte)((var59.isKeyDown()) ? 1 : 0);
                                                    if (var60 != (1458966547 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1213169510) {
                                                            break label484;
                                                        }

                                                        var234 = 723170896 ^ var234;
                                                        Freecam var61 = this;
                                                        Freecam var148 = this;
                                                        EntityOtherPlayerMP var149 = var148.f2816;
                                                        float var150 = var149.rotationYawHead;
                                                        double var175 = var8;
                                                        double var177 = -var175;
                                                        double[] var62 = var61.m2836(var150, var177);
                                                        double[] var229 = var62;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -278580709) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -278580709
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (479154618 ^ var234)
                                                            );

                                                            int var259 = 1683988237 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 891134161 ^ var234;
                                                        double var63 = var10;
                                                        double[] var179 = var229;
                                                        byte var209 = (byte)(1223755410 ^ var234);
                                                        double var180 = var179[var209];
                                                        double var65 = var63 + var180;
                                                        var10 = var65;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 1200108690) {
                                                            break label402;
                                                        }

                                                        var234 ^= 1279385382;
                                                        double var67 = var14;
                                                        double[] var182 = var229;
                                                        byte var210 = (byte)(78698933 ^ var234);
                                                        double var183 = var182[var210];
                                                        double var69 = var67 + var183;
                                                        var14 = var69;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 629591456) {
                                                            break label484;
                                                        }

                                                        var234 = 340923643 ^ var234;
                                                    } else {
                                                        var234 = 1175772508 ^ var234;
                                                    }

                                                    Minecraft var71 = mc;
                                                    GameSettings var72 = var71.gameSettings;
                                                    KeyBinding var73 = var72.keyBindLeft;
                                                    byte var74 = (byte)((var73.isKeyDown()) ? 1 : 0);
                                                    if (var74 != (283299151 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -2028574088) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -2028574088
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (338252567 ^ var234)
                                                            );

                                                            int var262 = 1015012127 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 192558867 ^ var234;
                                                        Freecam var75 = this;
                                                        Freecam var151 = this;
                                                        EntityOtherPlayerMP var152 = var151.f2816;
                                                        float var153 = var152.rotationYawHead;
                                                        float var185 = 90.0F;
                                                        float var154 = var153 - var185;
                                                        double var186 = var8;
                                                        double[] var76 = var75.m2836(var154, var186);
                                                        double[] var230 = var76;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -590884128) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -590884128
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (1377026237 ^ var234)
                                                            );

                                                            int var261 = 1207928582 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 530440482 ^ var234;
                                                        double var77 = var10;
                                                        double[] var188 = var230;
                                                        byte var211 = (byte)(67443582 ^ var234);
                                                        double var189 = var188[var211];
                                                        double var79 = var77 + var189;
                                                        var10 = var79;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 539548656) {
                                                            break label484;
                                                        }

                                                        var234 = 274822808 ^ var234;
                                                        double var81 = var14;
                                                        double[] var191 = var230;
                                                        byte var212 = (byte)(342126055 ^ var234);
                                                        double var192 = var191[var212];
                                                        double var83 = var81 + var192;
                                                        var14 = var83;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1557958864) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -1557958864
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (68495126 ^ var234)
                                                            );

                                                            int var260 = 566921571 ^ var234;
                                                            throw new IOException("double");
                                                        }

                                                        var234 = 1269211400 ^ var234;
                                                    } else {
                                                        var234 = m2838(var234, 1327497633);
                                                    }

                                                    Minecraft var85 = mc;
                                                    GameSettings var86 = var85.gameSettings;
                                                    KeyBinding var87 = var86.keyBindRight;
                                                    byte var88 = (byte)((var87.isKeyDown()) ? 1 : 0);
                                                    if (var88 != (1606601966 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -32086158) {
                                                            break label484;
                                                        }

                                                        var234 = 1994891091 ^ var234;
                                                        Freecam var89 = this;
                                                        Freecam var155 = this;
                                                        EntityOtherPlayerMP var156 = var155.f2816;
                                                        float var157 = var156.rotationYawHead;
                                                        float var194 = 90.0F;
                                                        float var158 = var157 + var194;
                                                        double var195 = var8;
                                                        double[] var90 = var89.m2836(var158, var195);
                                                        double[] var231 = var90;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 1227529705) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != 1227529705
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (484415286 ^ var234)
                                                            );

                                                            int var264 = 341837129 ^ var234;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var234 = 135886955 ^ var234;
                                                        double var91 = var10;
                                                        double[] var197 = var231;
                                                        byte var213 = (byte)(557591510 ^ var234);
                                                        double var198 = var197[var213];
                                                        double var93 = var91 + var198;
                                                        var10 = var93;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 165764785) {
                                                            break label484;
                                                        }

                                                        var234 = 671228739 ^ var234;
                                                        double var95 = var14;
                                                        double[] var200 = var231;
                                                        byte var214 = (byte)(155060372 ^ var234);
                                                        double var201 = var200[var214];
                                                        double var97 = var95 + var201;
                                                        var14 = var97;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 1240482984) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != 1240482984
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (2013108189 ^ var234)
                                                            );

                                                            int var263 = 2102864512 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 500700287 ^ var234;
                                                    } else {
                                                        label373:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var234)) {
                                                                case 159986383:
                                                                    var234 ^= 1260703748;
                                                                    break label373;
                                                                case 869655671:
                                                                default:
                                                                    break label403;
                                                                case 923605817:
                                                                    break label373;
                                                                case 1652753468:
                                                            }
                                                        }
                                                    }

                                                    Minecraft var99 = mc;
                                                    GameSettings var100 = var99.gameSettings;
                                                    KeyBinding var101 = var100.keyBindJump;
                                                    byte var102 = (byte)((var101.isKeyDown()) ? 1 : 0);
                                                    if (var102 != (350625002 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1489967280) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -1489967280
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (2110712498 ^ var234)
                                                            );

                                                            int var265 = 2135724898 ^ var234;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var234 = 1379964806 ^ var234;
                                                        double var103 = var12;
                                                        double var203 = var8;
                                                        double var105 = var103 + var203;
                                                        var12 = var105;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 892623714) {
                                                            break label407;
                                                        }

                                                        var234 = 301288261 ^ var234;
                                                    } else {
                                                        var234 = 1135992003 ^ var234;
                                                    }

                                                    Minecraft var107 = mc;
                                                    GameSettings var108 = var107.gameSettings;
                                                    KeyBinding var109 = var108.keyBindSneak;
                                                    byte var110 = (byte)((var109.isKeyDown()) ? 1 : 0);
                                                    if (var110 != (1465106473 ^ var234)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1164050102) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != -1164050102
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (214789630 ^ var234)
                                                            );

                                                            int var267 = 435234861 ^ var234;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var234 = 296276329 ^ var234;
                                                        double var111 = var12;
                                                        double var205 = var8;
                                                        double var113 = var111 - var205;
                                                        var12 = var113;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 936937986) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        != 936937986
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    != (142869375 ^ var234)
                                                            );

                                                            int var266 = 802658095 ^ var234;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var234 = 493217120 ^ var234;
                                                    } else {
                                                        label340:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var234)) {
                                                                case 154276636:
                                                                    var234 ^= 214774793;
                                                                case 985403315:
                                                                    break label340;
                                                                case 1238595089:
                                                                    break;
                                                                case 1823269142:
                                                                default:
                                                                    break label405;
                                                            }
                                                        }
                                                    }

                                                    Freecam var115 = this;
                                                    EntityOtherPlayerMP var116 = var115.f2816;
                                                    Freecam var159 = this;
                                                    EntityOtherPlayerMP var160 = var159.f2816;
                                                    double var161 = var160.posX;
                                                    double var215 = var10;
                                                    double var163 = var161 + var215;
                                                    Freecam var217 = this;
                                                    EntityOtherPlayerMP var218 = var217.f2816;
                                                    double var219 = var218.posY;
                                                    double var4 = var12;
                                                    double var221 = var219 + var4;
                                                    Freecam var223 = this;
                                                    EntityOtherPlayerMP var224 = var223.f2816;
                                                    double var225 = var224.posZ;
                                                    double var6 = var14;
                                                    double var227 = var225 + var6;
                                                    var116.setPosition(var163, var221, var227);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -587751166) {
                                                        var234 = 2041642007 ^ var234;
                                                        return;
                                                    }
                                                    break label483;
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -608671368) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (461433121 ^ var234)) {
                                                    int var254 = 799496895 ^ var234;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 1624541410
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                            == (1486140942 ^ var234)) {
                                                        var254 = 1753378153 ^ var234;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -258637383) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (184439491 ^ var234)) {
                                                int var283 = 414570615 ^ var234;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 1200108690
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                        == (280427438 ^ var234)) {
                                                    var283 = 475168469 ^ var234;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1387966328) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != (2025757294 ^ var234));

                                    int var282 = 981346787 ^ var234;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 165764785) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (1295609820 ^ var234)) {
                                        int var274 = 571203432 ^ var234;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -32086158
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (180747909 ^ var234)) {
                                            var274 = 37829258 ^ var234;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 1665946315
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (607370070 ^ var234)) {
                                                var274 = 2120705312 ^ var234;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -1088543047
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                        == (1857397082 ^ var234)) {
                                                    var274 = 2097157318 ^ var234;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == 539548656
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                            == (1695933915 ^ var234)) {
                                                        var274 = 651229735 ^ var234;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -1213169510
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                == (798498445 ^ var234)) {
                                                            var274 = 103609733 ^ var234;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    == -1936730943
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                    == (93129550 ^ var234)) {
                                                                var274 = 1030516456 ^ var234;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        == 629591456
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234)
                                                                        == (1166211844 ^ var234)) {
                                                                    var274 = 1408144155 ^ var234;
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

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1128149992) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != (543556212 ^ var234));

                            int var273 = 1511690777 ^ var234;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 244296201) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (915206494 ^ var234)) {
                                int var271 = 300585513 ^ var234;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -587751166
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (563662743 ^ var234)) {
                                    var271 = 1281663039 ^ var234;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 892623714) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (284018232 ^ var234)) {
                            int var269 = 1073686161 ^ var234;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == -478741216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) == (1783122228 ^ var234)) {
                                var269 = 2089483095 ^ var234;
                                throw new IOException("double");
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1798681005) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != (2145423141 ^ var234));

                    int var253 = 922833020 ^ var234;
                    throw new IllegalAccessException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != 1722940339) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != (460441906 ^ var234));

                int var252 = 193635432 ^ var234;
                throw new RuntimeException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != -1188852072) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var234) != (202632084 ^ var234));

            int var10000 = 1681420907 ^ var234;
            throw new IOException("double");
        }
    }

    private double[] m2836(float par0, double par1) {
        int var34 = 1896149147 ^ 1036427619 ^ 496293199;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1967905350) {
            var34 ^= 1663560731;
            float var4 = par0;
            double var12 = var4;
            double var14 = Math.toRadians(var12);
            double var10 = var14;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1819589279) {
                var34 = 48280427 ^ var34;
                byte var16 = (byte)(814865349 ^ var34);
                double[] var17 = new double[var16];
                byte var5 = (byte)(814865351 ^ var34);
                double var6 = var10;
                double var19 = Math.sin(var6);
                double var21 = -var19;
                double var8 = par1;
                double var23 = var21 * var8;
                var17[var5] = var23;
                byte var18 = (byte)(814865350 ^ var34);
                double var25 = var10;
                double var27 = Math.cos(var25);
                double var31 = par1;
                double var29 = var27 * var31;
                var17[var18] = var29;
                return var17;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -2071011783) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (620560176 ^ var34)) {
                int var10000 = 1373040660 ^ var34;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1819589279
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1699128408 ^ var34)) {
                    var10000 = 1011221416 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1967905350
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1604268587 ^ var34)) {
                        var10000 = 1387951003 ^ var34;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f2820[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2820[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2820[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2820[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2820[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2820[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2820[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2820[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2820[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2820[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2820[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2820[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2820[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2820[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2820[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(4471549065199243888L).nextInt();
        f2817 = 1252315818 ^ var3;
    }

    public static String ioxgyleffq(byte[] par0, int par1) {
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
        String var29 = f2819;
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

    private static byte[] m2837() {
        return new byte[0];
    }

    private static int m2838(int par0, int par1) {
        return par1 ^ par0;
    }
}
