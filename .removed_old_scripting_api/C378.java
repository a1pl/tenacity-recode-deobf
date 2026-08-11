package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.FoodStats;
import net.minecraft.util.Timer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C378 implements C389 {
    private static int f2354;
    private transient int f2355;
    private static byte[] f2356 = m2376();
    private static String[] f2357 = new String[15];

    public C378() {
        int var4 = 1292310483 ^ 1851768096;
        C378 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();
        var4 = 581833605 ^ var4;
        var4 = 2036282442 ^ 1305890658 ^ Integer.parseInt("897565278");
        this.f2355 = 1341834055 ^ f2354;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 30886952:
                    var4 = 1112133773 ^ var4;
                case 445408061:
                    return;
                case 94721628:
                default:
                    throw new IllegalAccessException();
                case 1511940877:
            }
        }
    }

    public void respawn() {
        int var5 = 1432369521 ^ 1597077758 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 29798121) {
            var5 ^= 236903118;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            var2.respawnPlayer();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1899002009) {
                var5 = 969450593 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 29798121) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (988438168 ^ var5)) {
                int var10000 = 1616640515 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1899002009
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (854187664 ^ var5)) {
                    var10000 = 380557866 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void swingItem() {
        int var5 = 1449364149 ^ 1386235102 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1968361929) {
            var5 ^= 1682755403;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            var2.swingItem();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1463069586) {
                var5 = 935412128 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1463069586) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (702171830 ^ var5)) {
                int var10000 = 311032083 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1968361929
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (920547329 ^ var5)) {
                    var10000 = 129228960 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -381770093
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (874158135 ^ var5)) {
                        var10000 = 909694043 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setPitch(double par0) {
        int var10 = 1327828296 ^ 755763547 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1107591690) {
            var10 = 243496154 ^ var10;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            float var7 = (float)var4;
            var6.rotationPitch = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 908010714) {
                var10 = 514816826 ^ var10;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 908010714) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1832317217 ^ var10));

                int var14 = 912679021 ^ var10;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1016791798) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1278097938 ^ var10)) {
                    int var10000 = 354684206 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1107591690
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (673142190 ^ var10)) {
                        var10000 = 279199184 ^ var10;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setYaw(double par0) {
        int var10 = 1172135717 ^ 884861414 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -666299254) {
            var10 ^= 703629655;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            float var7 = (float)var4;
            var6.rotationYaw = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1748148685) {
                var10 = 756191838 ^ var10;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -10892094) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1394486534 ^ var10)) {
                int var10000 = 562999481 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -666299254
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (466484607 ^ var10)) {
                    var10000 = 249442009 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1748148685
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1666080316 ^ var10)) {
                        var10000 = 1978583855 ^ var10;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setMotionX(double par0) {
        int var9 = 1045984562 ^ 972802299 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1850821849) {
            var9 = 1473010331 ^ var9;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            var6.motionX = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -801925117) {
                var9 = 1137264940 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -801925117) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1313616853 ^ var9)) {
                        int var12 = 160528079 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -830877343
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (209808022 ^ var9)) {
                            var12 = 1386506402 ^ var9;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1850821849) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1335156311 ^ var9));

            int var10000 = 1592202318 ^ var9;
            throw new IOException("double");
        }
    }

    public void setMotionY(double par0) {
        int var9 = 40863137 ^ 243308114 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 875838729) {
            var9 ^= 841151976;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            var6.motionY = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1524395448) {
                var9 = 1728095739 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 875838729) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1954234691 ^ var9)) {
                int var10000 = 369229901 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1524395448
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2127992841 ^ var9)) {
                    var10000 = 1769687122 ^ var9;
                    throw new IOException();
                }
            }
        }
    }

    public void setMotionZ(double par0) {
        int var9 = 1076713639 ^ 1534572316 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1986273463) {
            var9 = 1110534360 ^ var9;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            var6.motionZ = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1743742581) {
                var9 = 2090101336 ^ var9;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1743742581) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (622665287 ^ var9));

                int var13 = 1131562332 ^ var9;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1986273463) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (46869225 ^ var9)) {
                    int var10000 = 1672814848 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2092157768
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1886270687 ^ var9)) {
                        var10000 = 282875987 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setPosition(double par0, double par1, double par2) {
        int var17 = 1754362578 ^ 535174205 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -386411030) {
            var17 ^= 1370290485;
            Minecraft var7 = mc;
            EntityPlayerSP var14 = var7.thePlayer;
            double var8 = par0;
            double var10 = par2;
            double var12 = par21;
            var14.setPosition(var8, var10, var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1703943232) {
                var17 = 1819710367 ^ var17;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 103055547) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1371328689 ^ var17)) {
                int var10000 = 1855621330 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -386411030
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (33235884 ^ var17)) {
                    var10000 = 973317210 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1703943232
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1614674765 ^ var17)) {
                        var10000 = 2103867917 ^ var17;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void jump() {
        int var5 = 2065055875 ^ 648692310 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1095977925) {
            var5 = 2141959465 ^ var5;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            var2.jump();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1139875184) {
                var5 = 289527086 ^ var5;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1139875184) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1677407695 ^ var5));

                int var9 = 1819175853 ^ var5;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1095977925) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (848230352 ^ var5)) {
                    int var10000 = 911380289 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -905989120
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (776270725 ^ var5)) {
                        var10000 = 1193119358 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void setSpeed(double par0) {
        int var6 = 2090668994 ^ 1780227604 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -414921695) {
            var6 ^= 983848203;
            double var3 = par0;
            C289.setSpeed(var3);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 845571192) {
                var6 = 2041234184 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -414921695) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (70186765 ^ var6)) {
                int var10000 = 581391455 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 845571192
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (746392368 ^ var6)) {
                    var10000 = 1950587142 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void setSneaking(boolean par0) {
        int var7 = 335747822 ^ 5934742 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -243269295) {
            var7 ^= 1186376126;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            boolean var3 = par0;
            var4.setSneaking(var3);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1003139933) {
                var7 = 240968399 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -243269295) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2010245384 ^ var7)) {
                int var10000 = 1893384150 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1003139933
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2121910091 ^ var7)) {
                    var10000 = 1035933902 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1227728165
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (845790403 ^ var7)) {
                        var10000 = 180386234 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setSprinting(boolean par0) {
        int var7 = 983964649 ^ 739276625 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -419444911) {
            var7 ^= 2048854301;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            boolean var3 = par0;
            var4.setSprinting(var3);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 906465210) {
                var7 = 956242869 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -419444911) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1609800329 ^ var7)) {
                int var10000 = 926734417 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 906465210
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1339882867 ^ var7)) {
                    var10000 = 1343224454 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void setFallDistance(double par0) {
        int var10 = 1859107663 ^ 713053595 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1899222067) {
            var10 = 477237192 ^ var10;
            Minecraft var3 = mc;
            EntityPlayerSP var6 = var3.thePlayer;
            double var4 = par0;
            float var7 = (float)var4;
            var6.setFallDistance(var7);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1834767757) {
                var10 = 669230332 ^ var10;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1834767757) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1256898023 ^ var10)) {
                        int var13 = 848327933 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1380020846
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (889347563 ^ var10)) {
                            var13 = 2131791896 ^ var10;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1899222067) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1857126704 ^ var10));

            int var10000 = 1575009309 ^ var10;
            throw new RuntimeException("double");
        }
    }

    public void leftClick() {
        int var4 = 1190532451 ^ 1624569091 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1650172304) {
            var4 = 40996987 ^ var4;
            Minecraft var1 = mc;
            var1.clickMouse();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1909924424) {
                var4 = 1546613779 ^ var4;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1909924424) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1867237784 ^ var4));

                int var8 = 1267627558 ^ var4;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1650172304) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (993687955 ^ var4)) {
                    int var10000 = 709832075 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1867742510
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (470265518 ^ var4)) {
                        var10000 = 941727730 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void rightClick() {
        int var4 = 414136062 ^ 1134162336 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1963288477) {
            var4 ^= 1725596778;
            Minecraft var1 = mc;
            var1.rightClickMouse();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1137788112) {
                var4 = 1173057603 ^ var4;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1137788112) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1448039099 ^ var4)) {
                int var10000 = 1042982201 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1821034198
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (605900093 ^ var4)) {
                    var10000 = 2091306613 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1963288477
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1740667003 ^ var4)) {
                        var10000 = 544877863 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setHeldItemSlot(int par0) {
        int var8 = 10522167 ^ 673042479 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 379998800) {
            var8 = 1886092286 ^ var8;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            InventoryPlayer var5 = var4.inventory;
            int var3 = par0;
            var5.currentItem = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1778545245) {
                var8 = 1281499521 ^ var8;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1778545245) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (262152733 ^ var8));

                int var12 = 776615583 ^ var8;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 379998800) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (652306368 ^ var8)) {
                    int var10000 = 1036754858 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -152272471
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2116938367 ^ var8)) {
                        var10000 = 251719729 ^ var8;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void sendMessage(String par0) {
        int var7 = 387406474 ^ 1642014230 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -451983758) {
            var7 = 1259768326 ^ var7;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            String var3 = par0;
            var4.sendChatMessage(var3);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1111812544) {
                var7 = 1662863569 ^ var7;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1521397557) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (31442757 ^ var7)) {
                        int var10 = 1329725869 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1111812544
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1110027987 ^ var7)) {
                            var10 = 1180160590 ^ var7;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -451983758) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1730102151 ^ var7));

            int var10000 = 457540194 ^ var7;
            throw new IOException("double");
        }
    }

    public boolean collidedHorizontally() {
        int var6 = 402657439 ^ 2133619177 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1781508386) {
            var6 = 1456761677 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isCollidedHorizontally;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1781508386) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (414103927 ^ var6)) {
                int var10000 = 847922328 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -594742456
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1391832511 ^ var6)) {
                    var10000 = 1333649931 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean collidedVertically() {
        int var6 = 6031700 ^ 618160388 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2003820560) {
            var6 = 345339204 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isCollidedVertically;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -742110672) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (640281692 ^ var6)) {
                int var10000 = 1456668234 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2003820560
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (54837295 ^ var6)) {
                    var10000 = 1182833846 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean collided() {
        int var6 = 206486432 ^ 1089861542 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 915849891) {
            var6 = 1547938074 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isCollided;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -729052559) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1077209537 ^ var6)) {
                int var10000 = 1903811865 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 915849891
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (560035235 ^ var6)) {
                    var10000 = 1221008610 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean moving() {
        int var4 = 1363934859 ^ 2086739580 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 974890280) {
            var4 = 1905923529 ^ var4;
            return C289.isMoving();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1228207261) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1117745595 ^ var4)) {
                int var10000 = 1599959374 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 974890280
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (83344334 ^ var4)) {
                    var10000 = 1382226713 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public boolean sneaking() {
        int var6 = 1465047771 ^ 1563587440 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 4845513) {
            var6 = 1325747034 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isSneaking();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 2019800347) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1829800543 ^ var6)) {
                int var10000 = 1135293618 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 4845513
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1401417682 ^ var6)) {
                    var10000 = 1908473462 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean sprinting() {
        int var6 = 552685068 ^ 1257000770 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 61122786) {
            var6 = 1825835738 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isSprinting();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1694826033) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (132903423 ^ var6)) {
                int var10000 = 2049496266 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 61122786
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1907629501 ^ var6)) {
                    var10000 = 1535853914 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean eating() {
        int var6 = 563288846 ^ 146446306 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 436258288) {
            var6 = 1442261296 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isEating();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1246131086) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2099047771 ^ var6)) {
                int var10000 = 1553470783 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 436258288
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2026920957 ^ var6)) {
                    var10000 = 1494057374 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean onGround() {
        int var6 = 1122542884 ^ 1640914049 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1249603512) {
            var6 = 2001505710 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.onGround;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1249603512) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1191538973 ^ var6)) {
                int var10000 = 1478610214 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -266403125
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (94146312 ^ var6)) {
                    var10000 = 1000374961 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean airBorne() {
        int var6 = 1586741398 ^ 986290842 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1906209522) {
            var6 = 1727210171 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isAirBorne;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1174890281) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1316220529 ^ var6)) {
                int var10000 = 1430559735 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1906209522
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (178435311 ^ var6)) {
                    var10000 = 363520430 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean onLadder() {
        int var6 = 2059936463 ^ 230425628 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -387083254) {
            var6 = 758783579 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isOnLadder();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -2126682413) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1750636103 ^ var6)) {
                int var10000 = 2039750773 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -387083254
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1131202821 ^ var6)) {
                    var10000 = 163936543 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean inWater() {
        int var6 = 260800681 ^ 274042511 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1380133983) {
            var6 = 763150038 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isInWater();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1380133983) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1015137953 ^ var6)) {
                int var10000 = 1927403038 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -967236336
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (723017908 ^ var6)) {
                    var10000 = 68431902 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean inLava() {
        int var6 = 983808833 ^ 1419149930 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 585460682) {
            var6 = 108060076 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isInLava();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 585460682) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1940682479 ^ var6)) {
                int var10000 = 259043435 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 291735210
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2095781891 ^ var6)) {
                    var10000 = 70524427 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean inWeb() {
        int var6 = 1773818829 ^ 376340278 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1376926390) {
            var6 = 915496488 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isInWeb;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 426193931) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1777155322 ^ var6)) {
                int var10000 = 1420849076 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1376926390
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1023334793 ^ var6)) {
                    var10000 = 133168104 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public boolean inPortal() {
        int var6 = 528834447 ^ 1364745084 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 631538955) {
            var6 = 2108837245 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.inPortal;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 631538955) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (393561506 ^ var6)) {
                int var10000 = 1198824490 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -935924000
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1104427458 ^ var6)) {
                    var10000 = 864787899 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean usingItem() {
        int var6 = 871763819 ^ 1212589552 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1899366838) {
            var6 = 175988191 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isUsingItem();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -584902478) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (440439444 ^ var6)) {
                int var10000 = 1617605725 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1899366838
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (129828472 ^ var6)) {
                    var10000 = 1019940959 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean burning() {
        int var6 = 730247227 ^ 746942854 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1800580985) {
            var6 = 993037259 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isBurning();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1800580985) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2142554724 ^ var6)) {
                int var10000 = 1842213 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1294536416
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2068195555 ^ var6)) {
                    var10000 = 1743231349 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean dead() {
        int var6 = 1754208143 ^ 1124077810 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 255105400) {
            var6 = 2142871808 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.isDead;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -218525317) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1217781450 ^ var6)) {
                int var10000 = 1866868628 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 255105400
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (91876573 ^ var6)) {
                    var10000 = 949768441 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isPotionActive(int par0) {
        int var8 = 512991734 ^ 1233913114 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -340687373) {
            var8 = 473345145 ^ var8;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            int var3 = par0;
            return var4.isPotionActive(var3);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -340687373) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1135755412 ^ var8)) {
                int var10000 = 2045320362 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 168093243
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (506736836 ^ var8)) {
                    var10000 = 1714303577 ^ var8;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String name() {
        int var6 = 1832352205 ^ 585102657 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 738772723) {
            var6 = 1480482654 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.getName();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 738772723) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1191775552 ^ var6)) {
                int var10000 = 1837411738 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -302367743
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (657221222 ^ var6)) {
                    var10000 = 1490481531 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public int hurtTime() {
        int var6 = 783960167 ^ 688665198 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1862234841) {
            var6 = 93241929 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.hurtTime;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1116299409) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (95665034 ^ var6)) {
                int var10000 = 1707538797 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1862234841
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (301225216 ^ var6)) {
                    var10000 = 238496893 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public int heldItemSlot() {
        int var7 = 1810979415 ^ 1491384530 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -874269000) {
            var7 = 1084452719 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            InventoryPlayer var3 = var2.inventory;
            return var3.currentItem;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -822555198) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (487803619 ^ var7)) {
                int var10000 = 771099277 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -874269000
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1884469295 ^ var7)) {
                    var10000 = 1915612463 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double ticksExisted() {
        int var7 = 1639293291 ^ 130765576 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1622880650) {
            var7 = 208491417 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            int var3 = var2.ticksExisted;
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1622880650) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1891806060 ^ var7)) {
                int var10000 = 1721891568 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 64073026
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1064398027 ^ var7)) {
                    var10000 = 85297301 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double fallDistance() {
        int var7 = 1239991147 ^ 840536206 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1933165126) {
            var7 = 848045664 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.fallDistance;
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 413601467) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1758552593 ^ var7)) {
                int var10000 = 1138181914 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1933165126
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1487258974 ^ var7)) {
                    var10000 = 631058065 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public double health() {
        int var7 = 977796108 ^ 648874341 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1273296423) {
            var7 = 617623095 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.getHealth();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1273296423) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1564755581 ^ var7)) {
                int var10000 = 1367363384 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1835370400
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (824264002 ^ var7)) {
                    var10000 = 146682934 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double maxHealth() {
        int var7 = 1301702817 ^ 1057423082 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -943189814) {
            var7 = 1489856614 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.getMaxHealth();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -943189814) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1112146848 ^ var7)) {
                int var10000 = 1251377706 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 27481080
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (323405639 ^ var7)) {
                    var10000 = 171009570 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public double armorValue() {
        int var7 = 116149789 ^ 1396944268 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -30163429) {
            var7 = 1098693108 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            int var3 = var2.getTotalArmorValue();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -30163429) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1668189737 ^ var7)) {
                int var10000 = 1438415628 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -170495559
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (547599858 ^ var7)) {
                    var10000 = 1001922488 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public double hunger() {
        int var8 = 115951111 ^ 111757667 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1363990961) {
            var8 = 198671907 ^ var8;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            FoodStats var3 = var2.getFoodStats();
            int var4 = var3.getFoodLevel();
            return var4;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 267856041) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1326057769 ^ var8)) {
                int var10000 = 933155149 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1363990961
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (492351838 ^ var8)) {
                    var10000 = 1689262641 ^ var8;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double absorption() {
        int var7 = 555922661 ^ 716516833 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 267414193) {
            var7 = 1575950261 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.getAbsorptionAmount();
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -527902949) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (260335461 ^ var7)) {
                int var10000 = 1814573615 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 267414193
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1585814418 ^ var7)) {
                    var10000 = 147573483 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double pitch() {
        int var7 = 1504985169 ^ 205662859 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -50334653) {
            var7 = 1844200510 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.rotationPitch;
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1818372688) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (41935666 ^ var7)) {
                int var10000 = 457874618 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -50334653
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (600670884 ^ var7)) {
                    var10000 = 534586700 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double yaw() {
        int var7 = 185531184 ^ 1736469630 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 926423266) {
            var7 = 1680168578 ^ var7;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            float var3 = var2.rotationYaw;
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 926423266) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1522339376 ^ var7)) {
                int var10000 = 81358979 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 370322673
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1096100431 ^ var7)) {
                    var10000 = 1501380282 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double x() {
        int var6 = 1054786892 ^ 359002852 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 244654032) {
            var6 = 95473863 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.posX;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 588487144) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (790827837 ^ var6)) {
                int var10000 = 315736524 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 244654032
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (715346889 ^ var6)) {
                    var10000 = 1834642633 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double y() {
        int var6 = 827557987 ^ 1115228658 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -904352230) {
            var6 = 1115700053 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.posY;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -904352230) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (246165130 ^ var6)) {
                int var10000 = 51784226 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -568757072
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (134207280 ^ var6)) {
                    var10000 = 60974511 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public double z() {
        int var6 = 1367387620 ^ 54946614 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -981822461) {
            var6 = 362592059 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.posZ;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1772039643) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (249895308 ^ var6)) {
                int var10000 = 23465075 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -981822461
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1374438159 ^ var6)) {
                    var10000 = 321527599 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double prevX() {
        int var6 = 597372483 ^ 1108110437 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1610003362) {
            var6 = 1541773896 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.prevPosX;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1610003362) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1681117249 ^ var6)) {
                int var10000 = 1767807433 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2133171744
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2073590938 ^ var6)) {
                    var10000 = 1545726557 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double prevY() {
        int var6 = 1349641979 ^ 494559751 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 990938483) {
            var6 = 425539997 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.prevPosY;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -235320933) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1973936642 ^ var6)) {
                int var10000 = 828847819 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 990938483
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1458528450 ^ var6)) {
                    var10000 = 1035301960 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double prevZ() {
        int var6 = 1195030975 ^ 270181968 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -364093973) {
            var6 = 177012003 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.prevPosZ;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1104431885) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1347672691 ^ var6)) {
                int var10000 = 1665250284 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -364093973
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (720055657 ^ var6)) {
                    var10000 = 747154312 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double motionX() {
        int var6 = 606002870 ^ 164907371 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1024990328) {
            var6 = 962911585 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.motionX;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1024990328) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (448376046 ^ var6)) {
                int var10000 = 1277970086 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -163645583
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (249244922 ^ var6)) {
                    var10000 = 1858737362 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public double motionY() {
        int var6 = 1133988551 ^ 1160184438 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1724835609) {
            var6 = 1829685220 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.motionY;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1724835609) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (71536610 ^ var6)) {
                int var10000 = 1457722524 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 246995002
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1209353890 ^ var6)) {
                    var10000 = 1688730803 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double motionZ() {
        int var6 = 1212078490 ^ 367340331 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1114425573) {
            var6 = 1731430054 ^ var6;
            Minecraft var1 = mc;
            EntityPlayerSP var2 = var1.thePlayer;
            return var2.motionZ;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1114425573) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1716301338 ^ var6)) {
                int var10000 = 726981398 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2079391192
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (186302230 ^ var6)) {
                    var10000 = 1860301424 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public double speed() {
        int var5 = 294899125 ^ 1877418879 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1595157310) {
            var5 = 910871462 ^ var5;
            float var1 = C289.getSpeed();
            return var1;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1595157310) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1549218388 ^ var5)) {
                int var10000 = 116222619 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 314411507
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (915318094 ^ var5)) {
                    var10000 = 1456576334 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double timerSpeed() {
        int var7 = 67815086 ^ 324704654 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -372352111) {
            var7 = 1847768651 ^ var7;
            Minecraft var1 = mc;
            Timer var2 = var1.timer;
            float var3 = var2.timerSpeed;
            return var3;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -372352111) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2084240509 ^ var7)) {
                int var10000 = 1554344618 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1730418230
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1939161124 ^ var7)) {
                    var10000 = 1186806820 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public double getBaseMoveSpeed() {
        int var4 = 1671346128 ^ 900332757 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -487130437) {
            var4 = 2136970202 ^ var4;
            return C289.getBaseMoveSpeed();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -487130437) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (139557339 ^ var4)) {
                int var10000 = 1953143327 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 403334248
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (117375963 ^ var4)) {
                    var10000 = 1879252462 ^ var4;
                    throw new RuntimeException();
                }
            }
        }
    }

    public ItemStack getInventorySlot(int par0) {
        int var10 = 1845638182 ^ 162581703 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1859872154) {
            var10 = 902428820 ^ var10;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            Container var5 = var4.inventoryContainer;
            int var3 = par0;
            Slot var6 = var5.getSlot(var3);
            return var6.getStack();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1064001221) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1551129013 ^ var10)) {
                int var10000 = 294316221 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1859872154
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1569706638 ^ var10)) {
                    var10000 = 709852386 ^ var10;
                    throw new IOException();
                }
            }
        }
    }

    public String getServerIP() {
        int var10 = 23832664 ^ 686945823 ^ 711562322;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 530469032) {
            label119: {
                label129: {
                    var10 = 129683474 ^ var10;
                    Minecraft var1 = mc;
                    byte var2 = var1.isSingleplayer();
                    if (var2 == (71899655 ^ var10)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 575197240) {
                            break label119;
                        }

                        var10 ^= 2040836812;
                        Minecraft var3 = mc;
                        ServerData var4 = var3.getCurrentServerData();
                        if (var4 != null) {
                            label103:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                    case 66849508:
                                        var10 ^= 1755129692;
                                    case 792264634:
                                        break label103;
                                    case 1158683836:
                                        break;
                                    case 1866831984:
                                    default:
                                        break label119;
                                }
                            }

                            Minecraft var5 = mc;
                            ServerData var6 = var5.getCurrentServerData();
                            String var7 = var6.serverIP;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1417380680) {
                                var10 = 681627345 ^ var10;
                                return var7;
                            }
                            break label129;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -278051237) {
                            break label129;
                        }

                        var10 ^= 1790324927;
                    } else {
                        var10 = m2378(var10, 319980147);
                    }

                    String var21 = dbslqiyxse(m2377(), var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1159937120) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1159937120) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1513835331 ^ var10));

                        int var20 = 413093753 ^ var10;
                        throw new RuntimeException("double");
                    }

                    label109:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                            case 222388283:
                                var10 ^= 1315552727;
                            case 1594126181:
                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 215052761) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var11) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                                        case -913232614:
                                            var10 ^= 826915622;
                                            break;
                                        case -141055287:
                                            var10 ^= 1451846620;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1138553899) {
                                    var10 = 1437327299 ^ var10;
                                    return var21;
                                }
                                break label109;
                            case 520528797:
                                break;
                            case 1517176947:
                            default:
                                break label109;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1138553899) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (17681259 ^ var10)) {
                        int var16 = 363049445 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1417380680
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (146943100 ^ var10)) {
                            var16 = 2147127417 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -293467599
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (25948411 ^ var10)) {
                                var16 = 159176339 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -278051237
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1381079123 ^ var10)) {
                                    var16 = 1556430504 ^ var10;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 575197240) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1012234669 ^ var10));

            int var15 = 1884475384 ^ var10;
            throw new IllegalAccessException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 530469032) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1732508333 ^ var10));

            int var10000 = 1421940695 ^ var10;
            throw new RuntimeException("double");
        }
    }

    public void sendPacket(int par0, Object... par1) {
        int var300;
        label1487: {
            label1476: {
                label1388: {
                    label1387: {
                        label1386: {
                            label1385: {
                                label1384: {
                                    label1383: {
                                        label1477: {
                                            label1381: {
                                                label1380: {
                                                    label1379: {
                                                        label1378: {
                                                            label1377: {
                                                                label1478: {
                                                                    label1479: {
                                                                        label1374: {
                                                                            label1480: {
                                                                                label1481: {
                                                                                    label1371: {
                                                                                        label1370: {
                                                                                            label1482: {
                                                                                                label1368: {
                                                                                                    label1416: {
                                                                                                        var300 = 766690075
                                                                                                            ^ 1774857911
                                                                                                            ^ 711562322;
                                                                                                        label1220:
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == 1888210931
                                                                                                            )
                                                                                                         {
                                                                                                            var300 ^= 200874341;
                                                                                                            Object var3 = null;
                                                                                                            Packet var14 = (Packet)var3;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                != 792921307
                                                                                                                )
                                                                                                             {
                                                                                                                break label1416;
                                                                                                            }

                                                                                                            var300 ^= 1145040347;
                                                                                                            int var28 = par0;
                                                                                                            int var302 = var28
                                                                                                                ^ var300;
                                                                                                            label1364:
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var302
                                                                                                            )) {
                                                                                                                case 26312705:
                                                                                                                    label1236:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1322370678;
                                                                                                                                break label1236;
                                                                                                                            case 221208020:
                                                                                                                            default:
                                                                                                                                break label1370;
                                                                                                                            case 647120110:
                                                                                                                                break label1236;
                                                                                                                            case 2065740377:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    C16PacketClientStatus.EnumState[] var86 = C16PacketClientStatus.EnumState.values();
                                                                                                                    Stream var87 = Arrays.stream(
                                                                                                                        var86
                                                                                                                    );
                                                                                                                    Object[] var117 = par1;
                                                                                                                    Predicate var118 = par1x -> {
                                                                                                                        int var12x = 1880410363
                                                                                                                            ^ 1430706450
                                                                                                                            ^ 1704154901;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var12x
                                                                                                                            )
                                                                                                                            == 101332962
                                                                                                                            )
                                                                                                                         {
                                                                                                                            label125: {
                                                                                                                                var12x = 1662339197
                                                                                                                                    ^ var12x;
                                                                                                                                C16PacketClientStatus.EnumState var2 = par1x;
                                                                                                                                int var5x = var2.getId();
                                                                                                                                Object[] var3x = var117;
                                                                                                                                byte var4x = (byte)(
                                                                                                                                    601099905
                                                                                                                                        ^ var12x
                                                                                                                                );
                                                                                                                                Object var7x = var3x[var4x];
                                                                                                                                Integer var8x = (Integer)var7x;
                                                                                                                                int var9x = var8x;
                                                                                                                                if (var5x
                                                                                                                                    == var9x
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == 513831945
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var12x ^= 1462044486;
                                                                                                                                        byte var25x = (byte)(
                                                                                                                                            1961953734
                                                                                                                                                ^ var12x
                                                                                                                                        );
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != -1484239301
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label125;
                                                                                                                                        }

                                                                                                                                        var12x = 715488057
                                                                                                                                            ^ var12x;

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != 113492120
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var13x) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var12x
                                                                                                                                            )) {
                                                                                                                                                case -1919688775:
                                                                                                                                                    var12x = m2378(
                                                                                                                                                        var12x,
                                                                                                                                                        2087382596
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case -224159758:
                                                                                                                                                    var12x = 328001357
                                                                                                                                                        ^ var12x;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != 1858383258
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var12x
                                                                                                                                                            )
                                                                                                                                                            != 1858383258
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var12x
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            73936754
                                                                                                                                                                ^ var12x
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var20x = 1210268961
                                                                                                                                                    ^ var12x;
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var12x
                                                                                                                                            )) {
                                                                                                                                                case 114552786:
                                                                                                                                                    var12x = 558008124
                                                                                                                                                        ^ var12x;
                                                                                                                                                    return (boolean)var25x;
                                                                                                                                                case 267850258:
                                                                                                                                                    break;
                                                                                                                                                case 1466531702:
                                                                                                                                                default:
                                                                                                                                                    break label125;
                                                                                                                                                case 1571950164:
                                                                                                                                                    return (boolean)var25x;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    label124: {
                                                                                                                                        label109:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var12x
                                                                                                                                            )) {
                                                                                                                                                case 90898381:
                                                                                                                                                    var12x ^= 526339951;
                                                                                                                                                    break label109;
                                                                                                                                                case 543984103:
                                                                                                                                                    break;
                                                                                                                                                case 854016260:
                                                                                                                                                default:
                                                                                                                                                    break label124;
                                                                                                                                                case 986049046:
                                                                                                                                                    break label109;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        byte var6x = (byte)(
                                                                                                                                            1015759342
                                                                                                                                                ^ var12x
                                                                                                                                        );
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == -463859855
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var12x = 1343312737
                                                                                                                                                ^ var12x;
                                                                                                                                            return (boolean)var6x;
                                                                                                                                        }
                                                                                                                                        break label125;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                while (true) {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != 1691391099
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            986752310
                                                                                                                                                ^ var12x
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var18x = 20644858
                                                                                                                                            ^ var12x;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == 513831945
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1321619781
                                                                                                                                                        ^ var12x
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var18x = 1978866876
                                                                                                                                                ^ var12x;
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
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        != -1484239301
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        377279719
                                                                                                                                            ^ var12x
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var21x = 15709802
                                                                                                                                        ^ var12x;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == -224159758
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1583923126
                                                                                                                                                    ^ var12x
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var21x = 1995481112
                                                                                                                                            ^ var12x;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == -1919688775
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    667477180
                                                                                                                                                        ^ var12x
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var21x = 273146415
                                                                                                                                                ^ var12x;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == -463859855
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1452342925
                                                                                                                                                            ^ var12x
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var21x = 996969173
                                                                                                                                                    ^ var12x;
                                                                                                                                                throw new RuntimeException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        != 101332962
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        783349473
                                                                                                                                            ^ var12x
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var10000x = 476927483
                                                                                                                                ^ var12x;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    };
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 2016565683
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1371;
                                                                                                                    }

                                                                                                                    var300 = 1173441750
                                                                                                                        ^ var300;
                                                                                                                    Stream var88 = var87.filter(
                                                                                                                        var118
                                                                                                                    );
                                                                                                                    Optional var89 = var88.findFirst();
                                                                                                                    Object var119 = null;
                                                                                                                    Object var90 = var89.orElse(
                                                                                                                        var119
                                                                                                                    );
                                                                                                                    C16PacketClientStatus.EnumState var91 = (C16PacketClientStatus.EnumState)var90;
                                                                                                                    C16PacketClientStatus.EnumState var27 = var91;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1471692545
                                                                                                                        )
                                                                                                                     {
                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != 1471692545
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1191410468
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var438 = 1324501788
                                                                                                                                    ^ var300;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == -650462878
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            347004676
                                                                                                                                                ^ var300
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var438 = 577845469
                                                                                                                                        ^ var300;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    var300 = 1509074098
                                                                                                                        ^ var300;
                                                                                                                    C16PacketClientStatus.EnumState var163 = var27;
                                                                                                                    C16PacketClientStatus var92 = new C16PacketClientStatus(
                                                                                                                        var163
                                                                                                                    );
                                                                                                                    var14 = var92;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1741874541
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1370;
                                                                                                                    }

                                                                                                                    var300 ^= 367408141;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 924629755
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1481;
                                                                                                                    }

                                                                                                                    var300 = 705252088
                                                                                                                        ^ var300;

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 84361625
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var304) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 1578225553:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    1275393838
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case 1733750074:
                                                                                                                                var300 = 724308859
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 1043756771
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != 1043756771
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        542725050
                                                                                                                                            ^ var300
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var430 = 470693311
                                                                                                                                ^ var300;
                                                                                                                            throw new IOException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var300 = 2000843473
                                                                                                                            ^ var300;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                case 26312711:
                                                                                                                    var300 ^= 1486254938;
                                                                                                                    Object[] var55 = par1;
                                                                                                                    byte var109 = (byte)(
                                                                                                                        2034368026
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var56 = var55[var109];
                                                                                                                    C95 var57 = (C95)var56;
                                                                                                                    C95 var26 = var57;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -904924973
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1480;
                                                                                                                    }

                                                                                                                    var300 ^= 459048539;
                                                                                                                    C95 var133 = var26;
                                                                                                                    PlayerCapabilities var134 = var133.getActualAbilites();
                                                                                                                    C13PacketPlayerAbilities var58 = new C13PacketPlayerAbilities(
                                                                                                                        var134
                                                                                                                    );
                                                                                                                    var14 = var58;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 283886091
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1374;
                                                                                                                    }

                                                                                                                    var300 ^= 233130940;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 2143395819
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1479;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        2124176196
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 28482434
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var308) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -1960622648:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    538982622
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case -1411672439:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    71246518
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1977449671
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1370;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        566291562
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 26312717:
                                                                                                                    label1243:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 2023141390;
                                                                                                                                break label1243;
                                                                                                                            case 627902776:
                                                                                                                                break;
                                                                                                                            case 1351593265:
                                                                                                                            default:
                                                                                                                                break label1478;
                                                                                                                            case 1836852001:
                                                                                                                                break label1243;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Object[] var160 = par1;
                                                                                                                    byte var190 = (byte)(
                                                                                                                        1497447758
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var161 = var160[var190];
                                                                                                                    UUID var162 = (UUID)var161;
                                                                                                                    C18PacketSpectate var85 = new C18PacketSpectate(
                                                                                                                        var162
                                                                                                                    );
                                                                                                                    var14 = var85;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -905319822
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1377;
                                                                                                                    }

                                                                                                                    var300 ^= 1237680451;
                                                                                                                    break;
                                                                                                                case 26312720:
                                                                                                                    label1278:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1556885354;
                                                                                                                                break label1278;
                                                                                                                            case 440235293:
                                                                                                                                break;
                                                                                                                            case 1085194296:
                                                                                                                            default:
                                                                                                                                break label1482;
                                                                                                                            case 1705863846:
                                                                                                                                break label1278;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Object[] var29 = par1;
                                                                                                                    byte var4 = (byte)(
                                                                                                                        2098962991
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var30 = var29[var4];
                                                                                                                    Double var31 = (Double)var30;
                                                                                                                    Double var23 = var31;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -388165293
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != -388165293
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1289229260
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var411 = 78619762
                                                                                                                            ^ var300;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var300 ^= 588625313;
                                                                                                                    Object[] var32 = par1;
                                                                                                                    byte var101 = (byte)(
                                                                                                                        1577981837
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var33 = var32[var101];
                                                                                                                    Double var34 = (Double)var33;
                                                                                                                    Double var24 = var34;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -261047206
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 = 526604847
                                                                                                                        ^ var300;
                                                                                                                    Object[] var35 = par1;
                                                                                                                    byte var102 = (byte)(
                                                                                                                        1097682339
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var36 = var35[var102];
                                                                                                                    Double var37 = (Double)var36;
                                                                                                                    Double var25 = var37;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 191524130
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1379;
                                                                                                                    }

                                                                                                                    var300 = 1949174796
                                                                                                                        ^ var300;
                                                                                                                    C08PacketPlayerBlockPlacement var38 = new C08PacketPlayerBlockPlacement;
                                                                                                                    Object[] var6 = par1;
                                                                                                                    byte var7 = (byte)(
                                                                                                                        893600168
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var198 = var6[var7];
                                                                                                                    Double var199 = (Double)var198;
                                                                                                                    double var200 = var199;
                                                                                                                    Object[] var8 = par1;
                                                                                                                    byte var9 = (byte)(
                                                                                                                        893600169
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var248 = var8[var9];
                                                                                                                    Double var249 = (Double)var248;
                                                                                                                    double var250 = var249;
                                                                                                                    Object[] var10 = par1;
                                                                                                                    byte var11 = (byte)(
                                                                                                                        893600170
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var275 = var10[var11];
                                                                                                                    Double var276 = (Double)var275;
                                                                                                                    double var277 = var276;
                                                                                                                    BlockPos var5 = new BlockPos(
                                                                                                                        var200,
                                                                                                                        var250,
                                                                                                                        var277
                                                                                                                    );
                                                                                                                    Object[] var171 = par1;
                                                                                                                    byte var202 = (byte)(
                                                                                                                        893600171
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var172 = var171[var202];
                                                                                                                    Integer var173 = (Integer)var172;
                                                                                                                    int var174 = var173;
                                                                                                                    Object[] var203 = par1;
                                                                                                                    byte var231 = (byte)(
                                                                                                                        893600172
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var204 = var203[var231];
                                                                                                                    ItemStack var205 = (ItemStack)var204;
                                                                                                                    Double var232 = var23;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1441133247
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1380;
                                                                                                                    }

                                                                                                                    var300 = 781053483
                                                                                                                        ^ var300;
                                                                                                                    float var233 = var232.floatValue();
                                                                                                                    Double var252 = var24;
                                                                                                                    float var253 = var252.floatValue();
                                                                                                                    Double var266 = var25;
                                                                                                                    float var267 = var266.floatValue();
                                                                                                                    var38./* $VF: Unable to resugar constructor */<init>(
                                                                                                                        var5,
                                                                                                                        var174,
                                                                                                                        var205,
                                                                                                                        var233,
                                                                                                                        var253,
                                                                                                                        var267
                                                                                                                    );
                                                                                                                    var14 = var38;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -562725864
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != -562725864
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1266724477
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var395 = 507354360
                                                                                                                            ^ var300;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var300 = 1433090430
                                                                                                                        ^ var300;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1965864938
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1482;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1539399825
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 158566421
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var305) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -1423461536:
                                                                                                                                var300 = 1287339567
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 1733378210:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    355852375
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -822197734
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1387;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 237096414:
                                                                                                                                var300 ^= 1230730318;
                                                                                                                            case 1036249411:
                                                                                                                                break label1364;
                                                                                                                            case 1200192881:
                                                                                                                            default:
                                                                                                                                break label1383;
                                                                                                                            case 1859653187:
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312722:
                                                                                                                    var300 = 580529138
                                                                                                                        ^ var300;
                                                                                                                    C07PacketPlayerDigging.Action[] var42 = C07PacketPlayerDigging.Action.values();
                                                                                                                    Stream var43 = Arrays.stream(
                                                                                                                        var42
                                                                                                                    );
                                                                                                                    Object[] var103 = par1;
                                                                                                                    Predicate var104 = par1x -> {
                                                                                                                        int var12x = 91771738
                                                                                                                            ^ 821854071
                                                                                                                            ^ 1704154901;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var12x
                                                                                                                            )
                                                                                                                            == -2135172670
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var12x ^= 2079463715;
                                                                                                                            C07PacketPlayerDigging.Action var2 = par1x;
                                                                                                                            int var5x = var2.getId();
                                                                                                                            Object[] var3x = var103;
                                                                                                                            byte var4x = (byte)(
                                                                                                                                736453147
                                                                                                                                    ^ var12x
                                                                                                                            );
                                                                                                                            Object var7x = var3x[var4x];
                                                                                                                            Integer var8x = (Integer)var7x;
                                                                                                                            int var9x = var8x;
                                                                                                                            if (var5x
                                                                                                                                == var9x
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    != 1596657881
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != 1596657881
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                819232666
                                                                                                                                                    ^ var12x
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var23x = 582595278
                                                                                                                                        ^ var12x;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var12x ^= 1322368743;
                                                                                                                                byte var24x = (byte)(
                                                                                                                                    1697963261
                                                                                                                                        ^ var12x
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    == 698804195
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var12x = 799527701
                                                                                                                                        ^ var12x;

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != 8168512
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var13x) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var12x
                                                                                                                                        )) {
                                                                                                                                            case 1262136426:
                                                                                                                                                var12x = m2378(
                                                                                                                                                    var12x,
                                                                                                                                                    1589720866
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 1419280202:
                                                                                                                                                var12x = 1563782470
                                                                                                                                                    ^ var12x;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == -1120725640
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var12x = 934777263
                                                                                                                                            ^ var12x;
                                                                                                                                        return (boolean)var24x;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                label103: {
                                                                                                                                    label95:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var12x
                                                                                                                                        )) {
                                                                                                                                            case 84690417:
                                                                                                                                                var12x ^= 1319671762;
                                                                                                                                                break label95;
                                                                                                                                            case 230339285:
                                                                                                                                            default:
                                                                                                                                                break label103;
                                                                                                                                            case 1231941497:
                                                                                                                                                break label95;
                                                                                                                                            case 2002588349:
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    byte var6x = (byte)(
                                                                                                                                        1699608009
                                                                                                                                            ^ var12x
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == 711962187
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var12x = 1163658953
                                                                                                                                            ^ var12x;
                                                                                                                                        return (boolean)var6x;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    != 1419280202
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var12x
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1030637588
                                                                                                                                        ^ var12x
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var10000x = 1391977731
                                                                                                                                    ^ var12x;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == 9410561
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            2043768586
                                                                                                                                                ^ var12x
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var10000x = 90162386
                                                                                                                                        ^ var12x;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == 711962187
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                918855080
                                                                                                                                                    ^ var12x
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var10000x = 1820307400
                                                                                                                                            ^ var12x;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == -2135172670
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    2120265554
                                                                                                                                                        ^ var12x
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var10000x = 2120245365
                                                                                                                                                ^ var12x;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == 1262136426
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1532841747
                                                                                                                                                            ^ var12x
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var10000x = 1062577741
                                                                                                                                                    ^ var12x;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var12x
                                                                                                                                                        )
                                                                                                                                                        == 698804195
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var12x
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1124627421
                                                                                                                                                                ^ var12x
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var10000x = 781561766
                                                                                                                                                        ^ var12x;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var12x
                                                                                                                                                            )
                                                                                                                                                            == -1120725640
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var12x
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                180521177
                                                                                                                                                                    ^ var12x
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var10000x = 986265253
                                                                                                                                                            ^ var12x;
                                                                                                                                                        throw new IOException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    };
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 443364752
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != 443364752
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    2127202854
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var384 = 699305409
                                                                                                                            ^ var300;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var300 = 1133791907
                                                                                                                        ^ var300;
                                                                                                                    Stream var44 = var43.filter(
                                                                                                                        var104
                                                                                                                    );
                                                                                                                    Optional var45 = var44.findFirst();
                                                                                                                    Object var105 = null;
                                                                                                                    Object var46 = var45.orElse(
                                                                                                                        var105
                                                                                                                    );
                                                                                                                    C07PacketPlayerDigging.Action var47 = (C07PacketPlayerDigging.Action)var46;
                                                                                                                    C07PacketPlayerDigging.Action var21 = var47;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 114253962
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1381;
                                                                                                                    }

                                                                                                                    var300 = 1901591975
                                                                                                                        ^ var300;
                                                                                                                    EnumFacing[] var48 = EnumFacing.values();
                                                                                                                    Stream var49 = Arrays.stream(
                                                                                                                        var48
                                                                                                                    );
                                                                                                                    Object[] var106 = par1;
                                                                                                                    Predicate var107 = par1x -> {
                                                                                                                        int var14x;
                                                                                                                        label87: {
                                                                                                                            var14x = 371119166
                                                                                                                                ^ 236050832
                                                                                                                                ^ 1704154901;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var14x
                                                                                                                                )
                                                                                                                                == -320678437
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var14x = 78531503
                                                                                                                                    ^ var14x;
                                                                                                                                EnumFacing var2 = par1x;
                                                                                                                                int var5x = var2.getIndex();
                                                                                                                                Object[] var3x = var106;
                                                                                                                                byte var4x = (byte)(
                                                                                                                                    2033324304
                                                                                                                                        ^ var14x
                                                                                                                                );
                                                                                                                                Object var7x = var3x[var4x];
                                                                                                                                Integer var8x = (Integer)var7x;
                                                                                                                                int var9x = var8x;
                                                                                                                                if (var5x
                                                                                                                                    == var9x
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        != -913274717
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label87;
                                                                                                                                    }

                                                                                                                                    var14x ^= 858008231;
                                                                                                                                    byte var6x = (byte)(
                                                                                                                                        1242971058
                                                                                                                                            ^ var14x
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        != 1353833882
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label87;
                                                                                                                                    }

                                                                                                                                    var14x = m2378(
                                                                                                                                        var14x,
                                                                                                                                        610006967
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            != 95868170
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var13x) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var14x
                                                                                                                                        )) {
                                                                                                                                            case -923349583:
                                                                                                                                                var14x = 1379946463
                                                                                                                                                    ^ var14x;
                                                                                                                                                break;
                                                                                                                                            case 1919836195:
                                                                                                                                                var14x = m2378(
                                                                                                                                                    var14x,
                                                                                                                                                    85154413
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == 1525986123
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var14x = 560568681
                                                                                                                                            ^ var14x;
                                                                                                                                        return (boolean)var6x;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    var14x = m2378(
                                                                                                                                        var14x,
                                                                                                                                        1475145257
                                                                                                                                    );
                                                                                                                                    byte var25x = (byte)(
                                                                                                                                        786366269
                                                                                                                                            ^ var14x
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == 1995962857
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var14x = 1693052989
                                                                                                                                            ^ var14x;
                                                                                                                                        return (boolean)var25x;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        != 1525986123
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1560646604
                                                                                                                                            ^ var14x
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var19x = 1719203105
                                                                                                                                        ^ var14x;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == 1995962857
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1640303627
                                                                                                                                                    ^ var14x
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var19x = 1047948244
                                                                                                                                            ^ var14x;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var14x
                                                                                                                                                )
                                                                                                                                                == 1371043842
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var14x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1283757536
                                                                                                                                                        ^ var14x
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var19x = 1064419130
                                                                                                                                                ^ var14x;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var14x
                                                                                                                                                    )
                                                                                                                                                    == -320678437
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var14x
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1080381
                                                                                                                                                            ^ var14x
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var19x = 1553715212
                                                                                                                                                    ^ var14x;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var14x
                                                                                                                                                        )
                                                                                                                                                        == 1919836195
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var14x
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            146242682
                                                                                                                                                                ^ var14x
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var19x = 550776451
                                                                                                                                                        ^ var14x;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var14x
                                                                                                                                                            )
                                                                                                                                                            == -923349583
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var14x
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                742395373
                                                                                                                                                                    ^ var14x
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var19x = 1676554551
                                                                                                                                                            ^ var14x;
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
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    != -913274717
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var14x
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1510403943
                                                                                                                                        ^ var14x
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var10000x = 983662999
                                                                                                                                    ^ var14x;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == 1353833882
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            737089040
                                                                                                                                                ^ var14x
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var10000x = 671086481
                                                                                                                                        ^ var14x;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    };
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1938780751
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1379;
                                                                                                                    }

                                                                                                                    var300 = 1851118647
                                                                                                                        ^ var300;
                                                                                                                    Stream var50 = var49.filter(
                                                                                                                        var107
                                                                                                                    );
                                                                                                                    Optional var51 = var50.findFirst();
                                                                                                                    Object var108 = null;
                                                                                                                    Object var52 = var51.orElse(
                                                                                                                        var108
                                                                                                                    );
                                                                                                                    EnumFacing var53 = (EnumFacing)var52;
                                                                                                                    EnumFacing var22 = var53;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -18994166
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1370;
                                                                                                                    }

                                                                                                                    var300 ^= 133943437;
                                                                                                                    C07PacketPlayerDigging.Action var132 = var21;
                                                                                                                    Object[] var235 = par1;
                                                                                                                    byte var259 = (byte)(
                                                                                                                        1478497549
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var236 = var235[var259];
                                                                                                                    Double var237 = (Double)var236;
                                                                                                                    double var238 = var237;
                                                                                                                    Object[] var269 = par1;
                                                                                                                    byte var283 = (byte)(
                                                                                                                        1478497550
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var270 = var269[var283];
                                                                                                                    Double var271 = (Double)var270;
                                                                                                                    double var272 = var271;
                                                                                                                    Object[] var287 = par1;
                                                                                                                    byte var12 = (byte)(
                                                                                                                        1478497551
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var288 = var287[var12];
                                                                                                                    Double var289 = (Double)var288;
                                                                                                                    double var290 = var289;
                                                                                                                    BlockPos var177 = new BlockPos(
                                                                                                                        var238,
                                                                                                                        var272,
                                                                                                                        var290
                                                                                                                    );
                                                                                                                    EnumFacing var211 = var22;
                                                                                                                    C07PacketPlayerDigging var54 = new C07PacketPlayerDigging(
                                                                                                                        var132,
                                                                                                                        var177,
                                                                                                                        var211
                                                                                                                    );
                                                                                                                    var14 = var54;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1056921502
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1477;
                                                                                                                    }

                                                                                                                    var300 ^= 1931346803;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1508946937
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        467610208
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 246699165
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var316) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -2029395719:
                                                                                                                                var300 = 1694654811
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case -1526126637:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    558004670
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1357190622
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1478;
                                                                                                                    }

                                                                                                                    var300 ^= 1164435785;
                                                                                                                    break;
                                                                                                                case 26312724:
                                                                                                                    var300 ^= 2043836820;
                                                                                                                    Object[] var59 = par1;
                                                                                                                    byte var110 = (byte)(
                                                                                                                        1476785367
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var60 = var59[var110];
                                                                                                                    Double var61 = (Double)var60;
                                                                                                                    Double var19 = var61;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1070618974
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1383;
                                                                                                                    }

                                                                                                                    var300 ^= 1411180996;
                                                                                                                    Object[] var62 = par1;
                                                                                                                    byte var111 = (byte)(
                                                                                                                        202972436
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var63 = var62[var111];
                                                                                                                    Double var64 = (Double)var63;
                                                                                                                    Double var20 = var64;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1623779456
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1384;
                                                                                                                    }

                                                                                                                    var300 ^= 1505007950;
                                                                                                                    Object[] var135 = par1;
                                                                                                                    byte var178 = (byte)(
                                                                                                                        1437434974
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var136 = var135[var178];
                                                                                                                    Double var137 = (Double)var136;
                                                                                                                    double var138 = var137;
                                                                                                                    Object[] var212 = par1;
                                                                                                                    byte var240 = (byte)(
                                                                                                                        1437434975
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var213 = var212[var240];
                                                                                                                    Double var214 = (Double)var213;
                                                                                                                    double var215 = var214;
                                                                                                                    Object[] var260 = par1;
                                                                                                                    byte var274 = (byte)(
                                                                                                                        1437434972
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var261 = var260[var274];
                                                                                                                    Double var262 = (Double)var261;
                                                                                                                    double var263 = var262;
                                                                                                                    Double var284 = var19;
                                                                                                                    float var285 = var284.floatValue();
                                                                                                                    Double var292 = var20;
                                                                                                                    float var293 = var292.floatValue();
                                                                                                                    Object[] var294 = par1;
                                                                                                                    byte var13 = (byte)(
                                                                                                                        1437434971
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var295 = var294[var13];
                                                                                                                    Boolean var296 = (Boolean)var295;
                                                                                                                    boolean var297 = var296;
                                                                                                                    C03PacketPlayer.C06PacketPlayerPosLook var65 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                                                                                                        var138,
                                                                                                                        var215,
                                                                                                                        var263,
                                                                                                                        var285,
                                                                                                                        var293,
                                                                                                                        var297
                                                                                                                    );
                                                                                                                    var14 = var65;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1385422094
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 ^= 1796457725;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -168688359
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1383;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1797069769
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 99407038
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var311) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -1390748846:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    487776379
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case 1495928825:
                                                                                                                                var300 = 1670707950
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 1166923914
                                                                                                                            )
                                                                                                                         {
                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != 1166923914
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1740415865
                                                                                                                                            ^ var300
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var372 = 892313262
                                                                                                                                        ^ var300;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == 1296658648
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1228222576
                                                                                                                                                    ^ var300
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var372 = 1771566399
                                                                                                                                            ^ var300;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 215487169:
                                                                                                                                var300 ^= 1479870236;
                                                                                                                                break label1364;
                                                                                                                            case 402162192:
                                                                                                                            default:
                                                                                                                                break label1476;
                                                                                                                            case 1127354887:
                                                                                                                                break;
                                                                                                                            case 2095243370:
                                                                                                                                break label1364;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312726:
                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        939227089
                                                                                                                    );
                                                                                                                    Object[] var78 = par1;
                                                                                                                    byte var115 = (byte)(
                                                                                                                        372046481
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var79 = var78[var115];
                                                                                                                    Double var80 = (Double)var79;
                                                                                                                    Double var17 = var80;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1318595448
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1220;
                                                                                                                    }

                                                                                                                    var300 ^= 1523928972;
                                                                                                                    Object[] var81 = par1;
                                                                                                                    byte var116 = (byte)(
                                                                                                                        1291433244
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var82 = var81[var116];
                                                                                                                    Double var83 = (Double)var82;
                                                                                                                    Double var18 = var83;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1741531370
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1385;
                                                                                                                    }

                                                                                                                    var300 = 1812997842
                                                                                                                        ^ var300;
                                                                                                                    Double var158 = var17;
                                                                                                                    float var159 = var158.floatValue();
                                                                                                                    Double var188 = var18;
                                                                                                                    float var189 = var188.floatValue();
                                                                                                                    Object[] var222 = par1;
                                                                                                                    byte var246 = (byte)(
                                                                                                                        552178637
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var223 = var222[var246];
                                                                                                                    Boolean var224 = (Boolean)var223;
                                                                                                                    boolean var225 = var224;
                                                                                                                    C03PacketPlayer.C05PacketPlayerLook var84 = new C03PacketPlayer.C05PacketPlayerLook(
                                                                                                                        var159,
                                                                                                                        var189,
                                                                                                                        var225
                                                                                                                    );
                                                                                                                    var14 = var84;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 122461817
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1380;
                                                                                                                    }

                                                                                                                    var300 = 347739049
                                                                                                                        ^ var300;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1566833871
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1377;
                                                                                                                    }

                                                                                                                    label1228:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 90307734:
                                                                                                                                var300 ^= 1869928266;
                                                                                                                            case 1809890068:
                                                                                                                                break label1228;
                                                                                                                            case 1849576523:
                                                                                                                                break;
                                                                                                                            case 2071934950:
                                                                                                                            default:
                                                                                                                                break label1377;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 10249154
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IOException();
                                                                                                                    } catch (IOException var310) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -650462878:
                                                                                                                                var300 ^= 1038596147;
                                                                                                                                break;
                                                                                                                            case 1296658648:
                                                                                                                                var300 ^= 1869201668;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 906459387
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1370;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1984189202
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 26312734:
                                                                                                                    label1306:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1165635451;
                                                                                                                                break label1306;
                                                                                                                            case 336973159:
                                                                                                                                break;
                                                                                                                            case 436353994:
                                                                                                                                break label1306;
                                                                                                                            case 1504731877:
                                                                                                                            default:
                                                                                                                                break label1371;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Object[] var128 = par1;
                                                                                                                    byte var176 = (byte)(
                                                                                                                        1689100859
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var129 = var128[var176];
                                                                                                                    Integer var130 = (Integer)var129;
                                                                                                                    int var131 = var130;
                                                                                                                    C09PacketHeldItemChange var41 = new C09PacketHeldItemChange(
                                                                                                                        var131
                                                                                                                    );
                                                                                                                    var14 = var41;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 627904987
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1385;
                                                                                                                    }

                                                                                                                    var300 ^= 301437309;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1429104077
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1386;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1900602191
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 64071450
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var307) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 546734152:
                                                                                                                                var300 = 1008236386
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 1847458841:
                                                                                                                                var300 = 365500648
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != -1068156071
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != -1068156071
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        921726028
                                                                                                                                            ^ var300
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var361 = 1342698790
                                                                                                                                ^ var300;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 211065941:
                                                                                                                                var300 ^= 680401766;
                                                                                                                            case 1329560184:
                                                                                                                                break label1364;
                                                                                                                            case 1513072298:
                                                                                                                                break;
                                                                                                                            case 1868502128:
                                                                                                                            default:
                                                                                                                                break label1374;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312736:
                                                                                                                    label1258:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1612845769;
                                                                                                                                break label1258;
                                                                                                                            case 1199457011:
                                                                                                                            default:
                                                                                                                                break label1387;
                                                                                                                            case 1590979282:
                                                                                                                                break label1258;
                                                                                                                            case 1924179260:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Object[] var150 = par1;
                                                                                                                    byte var186 = (byte)(
                                                                                                                        1106616201
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var151 = var150[var186];
                                                                                                                    Integer var152 = (Integer)var151;
                                                                                                                    int var153 = var152;
                                                                                                                    C0DPacketCloseWindow var75 = new C0DPacketCloseWindow(
                                                                                                                        var153
                                                                                                                    );
                                                                                                                    var14 = var75;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 262995018
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 ^= 1291139889;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1745167808
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1385;
                                                                                                                    }

                                                                                                                    label1250:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 154219044:
                                                                                                                                var300 ^= 1915895228;
                                                                                                                            case 403714161:
                                                                                                                                break label1250;
                                                                                                                            case 1342091203:
                                                                                                                            default:
                                                                                                                                break label1381;
                                                                                                                            case 1444092275:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 108164933
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var303) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -107689949:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    277687074
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case 1898908171:
                                                                                                                                var300 = 26891111
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 2113769779
                                                                                                                            )
                                                                                                                         {
                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != 247228929
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1208507720
                                                                                                                                            ^ var300
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var358 = 1346716896
                                                                                                                                        ^ var300;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == 2113769779
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                71698956
                                                                                                                                                    ^ var300
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var358 = 942967492
                                                                                                                                            ^ var300;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var300
                                                                                                                                                )
                                                                                                                                                == -1703991525
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var300
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1970046643
                                                                                                                                                        ^ var300
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var358 = 1914284067
                                                                                                                                                ^ var300;
                                                                                                                                            throw new IOException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        var300 = 2134576683
                                                                                                                            ^ var300;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                case 26312738:
                                                                                                                    var300 ^= 247020420;
                                                                                                                    Object[] var140 = par1;
                                                                                                                    byte var179 = (byte)(
                                                                                                                        795784900
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var141 = var140[var179];
                                                                                                                    Float var142 = (Float)var141;
                                                                                                                    float var143 = var142;
                                                                                                                    Object[] var180 = par1;
                                                                                                                    byte var217 = (byte)(
                                                                                                                        795784901
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var181 = var180[var217];
                                                                                                                    Float var182 = (Float)var181;
                                                                                                                    float var183 = var182;
                                                                                                                    Object[] var218 = par1;
                                                                                                                    byte var241 = (byte)(
                                                                                                                        795784902
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var219 = var218[var241];
                                                                                                                    Boolean var220 = (Boolean)var219;
                                                                                                                    boolean var221 = var220;
                                                                                                                    Object[] var242 = par1;
                                                                                                                    byte var265 = (byte)(
                                                                                                                        795784903
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var243 = var242[var265];
                                                                                                                    Boolean var244 = (Boolean)var243;
                                                                                                                    boolean var245 = var244;
                                                                                                                    C0CPacketInput var66 = new C0CPacketInput(
                                                                                                                        var143,
                                                                                                                        var183,
                                                                                                                        var221,
                                                                                                                        var245
                                                                                                                    );
                                                                                                                    var14 = var66;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 2071311905
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1384;
                                                                                                                    }

                                                                                                                    var300 ^= 2077925250;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1516156366
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1386;
                                                                                                                    }

                                                                                                                    var300 = 1744450611
                                                                                                                        ^ var300;

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 57109084
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var317) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -1703875671:
                                                                                                                                var300 = 1381759367
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case -1113475965:
                                                                                                                                var300 = 379703906
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 145696659
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1487;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 203033217:
                                                                                                                                var300 ^= 1905350911;
                                                                                                                            case 276289933:
                                                                                                                                break label1364;
                                                                                                                            case 378631326:
                                                                                                                                break;
                                                                                                                            case 720917861:
                                                                                                                            default:
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            != 134159561
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            749870293
                                                                                                                                                ^ var300
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var355 = 1190460244
                                                                                                                                    ^ var300;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312740:
                                                                                                                    label1355:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1973271708;
                                                                                                                            case 146043714:
                                                                                                                                break label1355;
                                                                                                                            case 221322644:
                                                                                                                                break;
                                                                                                                            case 1408934473:
                                                                                                                            default:
                                                                                                                                break label1388;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    C0BPacketEntityAction.Action[] var68 = C0BPacketEntityAction.Action.values();
                                                                                                                    Stream var69 = Arrays.stream(
                                                                                                                        var68
                                                                                                                    );
                                                                                                                    Object[] var112 = par1;
                                                                                                                    Predicate var113 = par1x -> {
                                                                                                                        int var12x = 2145154708
                                                                                                                            ^ 1949230987
                                                                                                                            ^ 1704154901;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var12x
                                                                                                                            )
                                                                                                                            == 1930309715
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var12x = 1284716361
                                                                                                                                ^ var12x;
                                                                                                                            C0BPacketEntityAction.Action var2 = par1x;
                                                                                                                            int var5x = var2.getId();
                                                                                                                            Object[] var3x = var112;
                                                                                                                            byte var4x = (byte)(
                                                                                                                                586346819
                                                                                                                                    ^ var12x
                                                                                                                            );
                                                                                                                            Object var7x = var3x[var4x];
                                                                                                                            Integer var8x = (Integer)var7x;
                                                                                                                            int var9x = var8x;
                                                                                                                            if (var5x
                                                                                                                                == var9x
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    != 395807257
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != 395807257
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                202151662
                                                                                                                                                    ^ var12x
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var24x = 1183718656
                                                                                                                                        ^ var12x;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                } else {
                                                                                                                                    var12x = 2021479531
                                                                                                                                        ^ var12x;
                                                                                                                                    byte var25x = (byte)(
                                                                                                                                        1519363369
                                                                                                                                            ^ var12x
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        == -729994942
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var12x = 1654086167
                                                                                                                                            ^ var12x;

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != 212883090
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var13x) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var12x
                                                                                                                                            )) {
                                                                                                                                                case -1060636167:
                                                                                                                                                    var12x = m2378(
                                                                                                                                                        var12x,
                                                                                                                                                        1639027087
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case 1750629419:
                                                                                                                                                    var12x = 883056949
                                                                                                                                                        ^ var12x;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == -850692734
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            label101:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var12x
                                                                                                                                                )) {
                                                                                                                                                    case 230170588:
                                                                                                                                                        var12x = 1323169574
                                                                                                                                                            ^ var12x;
                                                                                                                                                        return (boolean)var25x;
                                                                                                                                                    case 375218963:
                                                                                                                                                        return (boolean)var25x;
                                                                                                                                                    case 1007759889:
                                                                                                                                                    default:
                                                                                                                                                        break label101;
                                                                                                                                                    case 1066198981:
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                != -850692734
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                2009416792
                                                                                                                                                    ^ var12x
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var20x = 1476643692
                                                                                                                                                ^ var12x;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == -1146827600
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var12x
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1103535399
                                                                                                                                                            ^ var12x
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var20x = 927379072
                                                                                                                                                    ^ var12x;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var12x
                                                                                                                                                        )
                                                                                                                                                        == -729994942
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var12x
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1403574827
                                                                                                                                                                ^ var12x
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var20x = 1939917666
                                                                                                                                                        ^ var12x;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var12x
                                                                                                                                                            )
                                                                                                                                                            == 1750629419
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var12x
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1674096604
                                                                                                                                                                    ^ var12x
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var20x = 2018949664
                                                                                                                                                            ^ var12x;
                                                                                                                                                        throw new IOException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                label111:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var12x
                                                                                                                                    )) {
                                                                                                                                        case 62296451:
                                                                                                                                            var12x ^= 196919066;
                                                                                                                                        case 1168828769:
                                                                                                                                            byte var6x = (byte)(
                                                                                                                                                692997721
                                                                                                                                                    ^ var12x
                                                                                                                                            );
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var12x
                                                                                                                                                )
                                                                                                                                                == 1249014473
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var12x = 1044043727
                                                                                                                                                    ^ var12x;
                                                                                                                                                return (boolean)var6x;
                                                                                                                                            }
                                                                                                                                            break label111;
                                                                                                                                        case 1272039445:
                                                                                                                                            break;
                                                                                                                                        case 1540953704:
                                                                                                                                        default:
                                                                                                                                            break label111;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var12x
                                                                                                                                            )
                                                                                                                                            != 1249014473
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            761593776
                                                                                                                                                ^ var12x
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var19x = 1191045378
                                                                                                                                    ^ var12x;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var12x
                                                                                                                                        )
                                                                                                                                        != 1930309715
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var12x
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        440354799
                                                                                                                                            ^ var12x
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var10000x = 1419311679
                                                                                                                                ^ var12x;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    };
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1571713310
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1388;
                                                                                                                    }

                                                                                                                    var300 ^= 861488333;
                                                                                                                    Stream var70 = var69.filter(
                                                                                                                        var113
                                                                                                                    );
                                                                                                                    Optional var71 = var70.findFirst();
                                                                                                                    Object var114 = null;
                                                                                                                    Object var72 = var71.orElse(
                                                                                                                        var114
                                                                                                                    );
                                                                                                                    C0BPacketEntityAction.Action var73 = (C0BPacketEntityAction.Action)var72;
                                                                                                                    C0BPacketEntityAction.Action var15 = var73;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 949725323
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1387;
                                                                                                                    }

                                                                                                                    var300 ^= 3391597;
                                                                                                                    Minecraft var148 = mc;
                                                                                                                    EntityPlayerSP var149 = var148.thePlayer;
                                                                                                                    C0BPacketEntityAction.Action var185 = var15;
                                                                                                                    C0BPacketEntityAction var74 = new C0BPacketEntityAction(
                                                                                                                        var149,
                                                                                                                        var185
                                                                                                                    );
                                                                                                                    var14 = var74;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 956672995
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1377;
                                                                                                                    }

                                                                                                                    var300 ^= 1257285417;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1853919913
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1478;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        44380502
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 200465568
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var315) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -507541630:
                                                                                                                                var300 = 995234838
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 2074679321:
                                                                                                                                var300 = 1209059301
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 992945971
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1477;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 139791384:
                                                                                                                                var300 ^= 2011257067;
                                                                                                                                break label1364;
                                                                                                                            case 602676230:
                                                                                                                            default:
                                                                                                                                break label1477;
                                                                                                                            case 1611050248:
                                                                                                                                break;
                                                                                                                            case 1662662457:
                                                                                                                                break label1364;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312742:
                                                                                                                    label1334:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 1744260237;
                                                                                                                                break label1334;
                                                                                                                            case 1052093904:
                                                                                                                                break;
                                                                                                                            case 1351457953:
                                                                                                                            default:
                                                                                                                                break label1480;
                                                                                                                            case 1425638459:
                                                                                                                                break label1334;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    C0APacketAnimation var76 = new C0APacketAnimation();
                                                                                                                    var14 = var76;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 822480490
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != 822480490
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1759195147
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var353 = 1304162226
                                                                                                                            ^ var300;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var300 ^= 22239242;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1000132154
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1368;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        876510500
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 258381882
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IOException();
                                                                                                                    } catch (IOException var312) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -1905291096:
                                                                                                                                var300 = 1675087225
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case -1703991525:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    22535055
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1865286813
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1384;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 44550549:
                                                                                                                            default:
                                                                                                                                while (true) {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            != 1893271042
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1777991481
                                                                                                                                                ^ var300
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var350 = 653756296
                                                                                                                                            ^ var300;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var300
                                                                                                                                                )
                                                                                                                                                == -393865927
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var300
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1470801571
                                                                                                                                                        ^ var300
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var350 = 1774868605
                                                                                                                                                ^ var300;
                                                                                                                                            throw new RuntimeException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            case 219326715:
                                                                                                                                var300 ^= 1654555489;
                                                                                                                                break label1364;
                                                                                                                            case 1013558417:
                                                                                                                                break;
                                                                                                                            case 1196357849:
                                                                                                                                break label1364;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312800:
                                                                                                                    var300 = 631717762
                                                                                                                        ^ var300;
                                                                                                                    Object[] var144 = par1;
                                                                                                                    byte var184 = (byte)(
                                                                                                                        74494658
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var145 = var144[var184];
                                                                                                                    Integer var146 = (Integer)var145;
                                                                                                                    int var147 = var146;
                                                                                                                    C00PacketKeepAlive var67 = new C00PacketKeepAlive(
                                                                                                                        var147
                                                                                                                    );
                                                                                                                    var14 = var67;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 595957264
                                                                                                                        )
                                                                                                                     {
                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != -2029395719
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    672889080
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var348 = 738357666
                                                                                                                                    ^ var300;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == 595957264
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            229358974
                                                                                                                                                ^ var300
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var348 = 1152488601
                                                                                                                                        ^ var300;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    var300 = 1594696089
                                                                                                                        ^ var300;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -605250854
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1718440444
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 105923635
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var309) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -393865927:
                                                                                                                                var300 = 151206027
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 267753265:
                                                                                                                                var300 = 367872202
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1600138911
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 82215078:
                                                                                                                                var300 ^= 613893665;
                                                                                                                            case 1005317576:
                                                                                                                                break label1364;
                                                                                                                            case 1443268053:
                                                                                                                                break;
                                                                                                                            case 1472542651:
                                                                                                                            default:
                                                                                                                                break label1386;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312802:
                                                                                                                    var300 ^= 950840882;
                                                                                                                    Object[] var164 = par1;
                                                                                                                    byte var191 = (byte)(
                                                                                                                        427500402
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var165 = var164[var191];
                                                                                                                    Integer var166 = (Integer)var165;
                                                                                                                    int var167 = var166;
                                                                                                                    Object[] var192 = par1;
                                                                                                                    byte var226 = (byte)(
                                                                                                                        427500403
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var193 = var192[var226];
                                                                                                                    Short var194 = (Short)var193;
                                                                                                                    short var195 = var194;
                                                                                                                    Object[] var227 = par1;
                                                                                                                    byte var247 = (byte)(
                                                                                                                        427500400
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var228 = var227[var247];
                                                                                                                    Boolean var229 = (Boolean)var228;
                                                                                                                    boolean var230 = var229;
                                                                                                                    C0FPacketConfirmTransaction var93 = new C0FPacketConfirmTransaction(
                                                                                                                        var167,
                                                                                                                        var195,
                                                                                                                        var230
                                                                                                                    );
                                                                                                                    var14 = var93;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -874964080
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1477;
                                                                                                                    }

                                                                                                                    var300 = 760344424
                                                                                                                        ^ var300;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1588174639
                                                                                                                        )
                                                                                                                     {
                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != -1588174639
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    237511130
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var345 = 709753068
                                                                                                                                    ^ var300;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == 1733378210
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1667763580
                                                                                                                                                ^ var300
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var345 = 397181550
                                                                                                                                        ^ var300;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == 546734152
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var300
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1032454070
                                                                                                                                                    ^ var300
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var345 = 1287445176
                                                                                                                                            ^ var300;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1688655802
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 202319114
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var318) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -2074026750:
                                                                                                                                var300 = 13686236
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 696318835:
                                                                                                                                var300 = 896323858
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IOException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -2098826270
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1482;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 196313164:
                                                                                                                                var300 ^= 1087926897;
                                                                                                                                break label1364;
                                                                                                                            case 1614924683:
                                                                                                                            default:
                                                                                                                                break label1220;
                                                                                                                            case 1620684645:
                                                                                                                                break;
                                                                                                                            case 1706369224:
                                                                                                                                break label1364;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312808:
                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        702031330
                                                                                                                    );
                                                                                                                    Object[] var123 = par1;
                                                                                                                    byte var175 = (byte)(
                                                                                                                        135243938
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var124 = var123[var175];
                                                                                                                    Double var125 = (Double)var124;
                                                                                                                    double var126 = var125;
                                                                                                                    Object[] var206 = par1;
                                                                                                                    byte var234 = (byte)(
                                                                                                                        135243939
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var207 = var206[var234];
                                                                                                                    Double var208 = (Double)var207;
                                                                                                                    double var209 = var208;
                                                                                                                    Object[] var254 = par1;
                                                                                                                    byte var268 = (byte)(
                                                                                                                        135243936
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var255 = var254[var268];
                                                                                                                    Double var256 = (Double)var255;
                                                                                                                    double var257 = var256;
                                                                                                                    Object[] var279 = par1;
                                                                                                                    byte var286 = (byte)(
                                                                                                                        135243937
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var280 = var279[var286];
                                                                                                                    Boolean var281 = (Boolean)var280;
                                                                                                                    boolean var282 = var281;
                                                                                                                    C03PacketPlayer.C04PacketPlayerPosition var40 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                        var126,
                                                                                                                        var209,
                                                                                                                        var257,
                                                                                                                        var282
                                                                                                                    );
                                                                                                                    var14 = var40;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1081951504
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1378;
                                                                                                                    }

                                                                                                                    var300 = 1645776912
                                                                                                                        ^ var300;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1354352019
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != 1354352019
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var300
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    533586609
                                                                                                                                        ^ var300
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var344 = 2011355369
                                                                                                                            ^ var300;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1905464118
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 89133003
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IOException();
                                                                                                                    } catch (IOException var314) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case -601793504:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    2091685337
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case 134159561:
                                                                                                                                var300 = 1205296580
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IOException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 960885483
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1487;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        2007761488
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 26312810:
                                                                                                                    label1292:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 805200675;
                                                                                                                            case 265441887:
                                                                                                                                break label1292;
                                                                                                                            case 652462849:
                                                                                                                                break;
                                                                                                                            case 1246696485:
                                                                                                                            default:
                                                                                                                                break label1479;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Object[] var154 = par1;
                                                                                                                    byte var187 = (byte)(
                                                                                                                        237629027
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var155 = var154[var187];
                                                                                                                    Boolean var156 = (Boolean)var155;
                                                                                                                    boolean var157 = var156;
                                                                                                                    C03PacketPlayer var77 = new C03PacketPlayer(
                                                                                                                        var157
                                                                                                                    );
                                                                                                                    var14 = var77;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1901032216
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1416;
                                                                                                                    }

                                                                                                                    var300 ^= 992037497;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1471864623
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1377;
                                                                                                                    }

                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1054006196
                                                                                                                    );

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 116874427
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IllegalAccessException();
                                                                                                                    } catch (IllegalAccessException var306) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 1590951280:
                                                                                                                                var300 = m2378(
                                                                                                                                    var300,
                                                                                                                                    474166242
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            case 1893271042:
                                                                                                                                var300 = 1501719692
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != -1127587232
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var300
                                                                                                                                        )
                                                                                                                                        != -1127587232
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var300
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        924930069
                                                                                                                                            ^ var300
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var10000 = 1307829526
                                                                                                                                ^ var300;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 230233162:
                                                                                                                                var300 ^= 119402561;
                                                                                                                                break label1364;
                                                                                                                            case 403847571:
                                                                                                                            default:
                                                                                                                                break label1481;
                                                                                                                            case 1157421187:
                                                                                                                                break;
                                                                                                                            case 1407980346:
                                                                                                                                break label1364;
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 26312812:
                                                                                                                    var300 = m2378(
                                                                                                                        var300,
                                                                                                                        1165443785
                                                                                                                    );
                                                                                                                    C02PacketUseEntity.Action[] var94 = C02PacketUseEntity.Action.values();
                                                                                                                    Stream var95 = Arrays.stream(
                                                                                                                        var94
                                                                                                                    );
                                                                                                                    Object[] var120 = par1;
                                                                                                                    Predicate var121 = par1x -> {
                                                                                                                        int var14x;
                                                                                                                        label86: {
                                                                                                                            var14x = 1461317485
                                                                                                                                ^ 2119048446
                                                                                                                                ^ 1704154901;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var14x
                                                                                                                                )
                                                                                                                                == 1713710130
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var14x = 404461825
                                                                                                                                    ^ var14x;
                                                                                                                                C02PacketUseEntity.Action var2 = par1x;
                                                                                                                                int var5x = var2.getId();
                                                                                                                                Object[] var3x = var120;
                                                                                                                                byte var4x = (byte)(
                                                                                                                                    1423916422
                                                                                                                                        ^ var14x
                                                                                                                                );
                                                                                                                                Object var7x = var3x[var4x];
                                                                                                                                Integer var8x = (Integer)var7x;
                                                                                                                                int var9x = var8x;
                                                                                                                                if (var5x
                                                                                                                                    != var9x
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var14x ^= 516004905;
                                                                                                                                    byte var23x = (byte)(
                                                                                                                                        1243521454
                                                                                                                                            ^ var14x
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == 1358237042
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var14x = 937608816
                                                                                                                                            ^ var14x;
                                                                                                                                        return (boolean)var23x;
                                                                                                                                    }
                                                                                                                                    break label86;
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    != -1493570502
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label86;
                                                                                                                                }

                                                                                                                                var14x ^= 1153692015;
                                                                                                                                byte var6x = (byte)(
                                                                                                                                    270322921
                                                                                                                                        ^ var14x
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    != -2132383936
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label86;
                                                                                                                                }

                                                                                                                                var14x = m2378(
                                                                                                                                    var14x,
                                                                                                                                    471855478
                                                                                                                                );

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        != 122047329
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                } catch (IllegalAccessException var13x) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var14x
                                                                                                                                    )) {
                                                                                                                                        case -2060757693:
                                                                                                                                            var14x = 972991233
                                                                                                                                                ^ var14x;
                                                                                                                                            break;
                                                                                                                                        case 1612311792:
                                                                                                                                            var14x = m2378(
                                                                                                                                                var14x,
                                                                                                                                                1163459639
                                                                                                                                            );
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    == 1256066378
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var14x = 883402359
                                                                                                                                        ^ var14x;
                                                                                                                                    return (boolean)var6x;
                                                                                                                                }
                                                                                                                            }

                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        != 1256066378
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1667980964
                                                                                                                                            ^ var14x
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var10000x = 1141352756
                                                                                                                                        ^ var14x;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == 1713710130
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1838770006
                                                                                                                                                    ^ var14x
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var10000x = 1161504161
                                                                                                                                            ^ var14x;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var14x
                                                                                                                                    )
                                                                                                                                    != -1493570502
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var14x
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    824724030
                                                                                                                                        ^ var14x
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var19x = 169697566
                                                                                                                                    ^ var14x;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == 1358237042
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var14x
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1336922882
                                                                                                                                                ^ var14x
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var19x = 1476107335
                                                                                                                                        ^ var14x;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == -2132383936
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var14x
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                730548050
                                                                                                                                                    ^ var14x
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var19x = 1595789587
                                                                                                                                            ^ var14x;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var14x
                                                                                                                                                )
                                                                                                                                                == -270319885
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var14x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    996155325
                                                                                                                                                        ^ var14x
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var19x = 1969636211
                                                                                                                                                ^ var14x;
                                                                                                                                            throw new IOException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    };
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 621182027
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1387;
                                                                                                                    }

                                                                                                                    var300 ^= 998987210;
                                                                                                                    Stream var96 = var95.filter(
                                                                                                                        var121
                                                                                                                    );
                                                                                                                    Optional var97 = var96.findFirst();
                                                                                                                    Object var122 = null;
                                                                                                                    Object var98 = var97.orElse(
                                                                                                                        var122
                                                                                                                    );
                                                                                                                    C02PacketUseEntity.Action var99 = (C02PacketUseEntity.Action)var98;
                                                                                                                    C02PacketUseEntity.Action var16 = var99;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -111357414
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1387;
                                                                                                                    }

                                                                                                                    var300 ^= 197093641;
                                                                                                                    Object[] var168 = par1;
                                                                                                                    byte var196 = (byte)(
                                                                                                                        1419047754
                                                                                                                            ^ var300
                                                                                                                    );
                                                                                                                    Object var169 = var168[var196];
                                                                                                                    Entity var170 = (Entity)var169;
                                                                                                                    C02PacketUseEntity.Action var197 = var16;
                                                                                                                    C02PacketUseEntity var100 = new C02PacketUseEntity(
                                                                                                                        var170,
                                                                                                                        var197
                                                                                                                    );
                                                                                                                    var14 = var100;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != -1532519854
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1377;
                                                                                                                    }

                                                                                                                    var300 ^= 972420821;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 1795697915
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1476;
                                                                                                                    }

                                                                                                                    var300 = 790158566
                                                                                                                        ^ var300;

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var300
                                                                                                                            )
                                                                                                                            != 13391651
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IOException();
                                                                                                                    } catch (IOException var313) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 332319690:
                                                                                                                                var300 = 81006015
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            case 2081697201:
                                                                                                                                var300 = 1764708720
                                                                                                                                    ^ var300;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        != 896443954
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1384;
                                                                                                                    }

                                                                                                                    var300 ^= 1445554379;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    label1265:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var300
                                                                                                                        )) {
                                                                                                                            case 26312827:
                                                                                                                                var300 ^= 827535693;
                                                                                                                                break label1265;
                                                                                                                            case 169338182:
                                                                                                                            default:
                                                                                                                                break label1368;
                                                                                                                            case 424240275:
                                                                                                                                break label1265;
                                                                                                                            case 657526832:
                                                                                                                        }
                                                                                                                    }
                                                                                                            }

                                                                                                            Packet var39 = var14;
                                                                                                            C74.sendPacketNoEvent(
                                                                                                                var39
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == -2077892504
                                                                                                                )
                                                                                                             {
                                                                                                                var300 = 688800741
                                                                                                                    ^ var300;
                                                                                                                return;
                                                                                                            }
                                                                                                            break label1482;
                                                                                                        }

                                                                                                        while (true) {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    != 1888210931
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == (
                                                                                                                    396300923
                                                                                                                        ^ var300
                                                                                                                )) {
                                                                                                                int var369 = 1511587860
                                                                                                                    ^ var300;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == -1318595448
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            367146111
                                                                                                                                ^ var300
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var369 = 1532203775
                                                                                                                        ^ var300;
                                                                                                                    throw new IOException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                != 792921307
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == (
                                                                                                                53977890
                                                                                                                    ^ var300
                                                                                                            )) {
                                                                                                            int var441 = 412279396
                                                                                                                ^ var300;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == 1901032216
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1650119104
                                                                                                                            ^ var300
                                                                                                                    )) {
                                                                                                                var441 = 1979144645
                                                                                                                    ^ var300;
                                                                                                                throw new RuntimeException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            != 1000132154
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        != (
                                                                                                            2065276436
                                                                                                                ^ var300
                                                                                                        )
                                                                                                );

                                                                                                int var352 = 776910978
                                                                                                    ^ var300;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        != 1965864938
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var300
                                                                                                    )
                                                                                                    == (
                                                                                                        761279179
                                                                                                            ^ var300
                                                                                                    )) {
                                                                                                    int var425 = 946367179
                                                                                                        ^ var300;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == -507541630
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == (
                                                                                                                1169036069
                                                                                                                    ^ var300
                                                                                                            )) {
                                                                                                        var425 = 37716586
                                                                                                            ^ var300;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == 2081697201
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == (
                                                                                                                    1497515874
                                                                                                                        ^ var300
                                                                                                                )) {
                                                                                                            var425 = 1636277348
                                                                                                                ^ var300;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == -2098826270
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        699961761
                                                                                                                            ^ var300
                                                                                                                    )) {
                                                                                                                var425 = 995787657
                                                                                                                    ^ var300;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == -2077892504
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            129491328
                                                                                                                                ^ var300
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var425 = 113407721
                                                                                                                        ^ var300;
                                                                                                                    throw new RuntimeException(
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
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var300
                                                                                                    )
                                                                                                    != -1741874541
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var300
                                                                                                )
                                                                                                == (1153304400 ^ var300)
                                                                                                )
                                                                                             {
                                                                                                int var432 = 1928468070
                                                                                                    ^ var300;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        == 1590951280
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        == (
                                                                                                            123444496
                                                                                                                ^ var300
                                                                                                        )) {
                                                                                                    var432 = 1724860282
                                                                                                        ^ var300;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == 906459387
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == (
                                                                                                                127160458
                                                                                                                    ^ var300
                                                                                                            )) {
                                                                                                        var432 = 893873817
                                                                                                            ^ var300;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == -18994166
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var300
                                                                                                                )
                                                                                                                == (
                                                                                                                    888299698
                                                                                                                        ^ var300
                                                                                                                )) {
                                                                                                            var432 = 1043252390
                                                                                                                ^ var300;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == 1733750074
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var300
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1337129133
                                                                                                                            ^ var300
                                                                                                                    )) {
                                                                                                                var432 = 467830356
                                                                                                                    ^ var300;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == -1977449671
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var300
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            26902406
                                                                                                                                ^ var300
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var432 = 1111699830
                                                                                                                        ^ var300;
                                                                                                                    throw new IOException(
                                                                                                                        "double"
                                                                                                                    );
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
                                                                                                    var300
                                                                                                )
                                                                                                != 2016565683
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            != (1274236327 ^ var300)
                                                                                    );

                                                                                    int var440 = 530716531 ^ var300;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }

                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            != 924629755
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        != (1504328541 ^ var300)
                                                                                );

                                                                                int var431 = 586724513 ^ var300;
                                                                                throw new IOException("double");
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        != -904924973
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == (1489408385 ^ var300)) {
                                                                                    int var423 = 1611109895 ^ var300;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            == 332319690
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            == (1614109863 ^ var300)) {
                                                                                        var423 = 594445043 ^ var300;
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
                                                                                        var300
                                                                                    )
                                                                                    != 283886091
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                != (992020681 ^ var300)
                                                                        );

                                                                        int var422 = 251940706 ^ var300;
                                                                        throw new IOException("double");
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                != 2143395819
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            != (1904454938 ^ var300)
                                                                    );

                                                                    int var421 = 1817716006 ^ var300;
                                                                    throw new IOException("double");
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            != -2074026750
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                        == (268211903 ^ var300)) {
                                                                        int var412 = 647380697 ^ var300;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == -1357190622
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == (681372677 ^ var300)) {
                                                                            var412 = 905941726 ^ var300;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == -866648255
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == (1730186215 ^ var300)) {
                                                                                var412 = 708543035 ^ var300;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == 1853919913
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == (1133259403 ^ var300)) {
                                                                                    var412 = 1597186498 ^ var300;
                                                                                    throw new IOException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                        != -905319822
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    == (1739187937 ^ var300)) {
                                                                    int var416 = 937165708 ^ var300;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            == 956672995
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            == (130100682 ^ var300)) {
                                                                        var416 = 911308855 ^ var300;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == -1532519854
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == (1682420062 ^ var300)) {
                                                                            var416 = 868816572 ^ var300;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == -1471864623
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == (1468158802 ^ var300)) {
                                                                                var416 = 806960616 ^ var300;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == -1566833871
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == (191749172 ^ var300)) {
                                                                                    var416 = 1769784146 ^ var300;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    != -1960622648
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                == (106705113 ^ var300)) {
                                                                int var400 = 1223623326 ^ var300;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                        == 1508946937
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                        == (872169577 ^ var300)) {
                                                                    var400 = 1523256684 ^ var300;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            == -1385422094
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                            == (1823674998 ^ var300)) {
                                                                        var400 = 1490777545 ^ var300;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == -1600138911
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                                == (37674999 ^ var300)) {
                                                                            var400 = 1291400289 ^ var300;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == 1081951504
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var300
                                                                                    )
                                                                                    == (483786348 ^ var300)) {
                                                                                var400 = 1554118891 ^ var300;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == -261047206
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var300
                                                                                        )
                                                                                        == (1799551395 ^ var300)) {
                                                                                    var400 = 1005860664 ^ var300;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            == -1423461536
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var300
                                                                                            )
                                                                                            == (317855990 ^ var300)) {
                                                                                        var400 = 1946913649 ^ var300;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var300
                                                                                                )
                                                                                                == -601793504
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var300
                                                                                                )
                                                                                                == (18738291 ^ var300)) {
                                                                                            var400 = 2025258237
                                                                                                ^ var300;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var300
                                                                                                    )
                                                                                                    == -107689949
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var300
                                                                                                    )
                                                                                                    == (
                                                                                                        745343309
                                                                                                            ^ var300
                                                                                                    )) {
                                                                                                var400 = 549324686
                                                                                                    ^ var300;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        == 262995018
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var300
                                                                                                        )
                                                                                                        == (
                                                                                                            1866869717
                                                                                                                ^ var300
                                                                                                        )) {
                                                                                                    var400 = 785169245
                                                                                                        ^ var300;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == -605250854
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var300
                                                                                                            )
                                                                                                            == (
                                                                                                                1981713996
                                                                                                                    ^ var300
                                                                                                            )) {
                                                                                                        var400 = 223007500
                                                                                                            ^ var300;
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
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 191524130) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                            == (1098955466 ^ var300)) {
                                                            int var398 = 1084233625 ^ var300;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    == -1938780751
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    == (1304417364 ^ var300)) {
                                                                var398 = 1353995951 ^ var300;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 122461817) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                        == (989902090 ^ var300)) {
                                                        int var396 = 1403687797 ^ var300;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1441133247
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                == (1515121607 ^ var300)) {
                                                            var396 = 291859940 ^ var300;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 114253962) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != (23583082 ^ var300));

                                            int var383 = 790175712 ^ var300;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != -1056921502) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (567821940 ^ var300)) {
                                                int var379 = 1319523933 ^ var300;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -874964080
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                        == (228561538 ^ var300)) {
                                                    var379 = 1551293823 ^ var300;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 992945971
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                            == (1632759847 ^ var300)) {
                                                        var379 = 236827707 ^ var300;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 2074679321
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                == (503828435 ^ var300)) {
                                                            var379 = 2020074174 ^ var300;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 1495928825) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1174078653 ^ var300)) {
                                            int var385 = 378324226 ^ var300;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1070618974
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (370120224 ^ var300)) {
                                                var385 = 938311250 ^ var300;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 1578225553
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                        == (806402286 ^ var300)) {
                                                    var385 = 2093979980 ^ var300;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -168688359
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                            == (932868508 ^ var300)) {
                                                        var385 = 339794714 ^ var300;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1390748846
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                == (245446896 ^ var300)) {
                                                            var385 = 1511547568 ^ var300;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    == -1905291096
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                                    == (1901957429 ^ var300)) {
                                                                var385 = 1292664402 ^ var300;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 896443954) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (609854113 ^ var300)) {
                                        int var374 = 133755164 ^ var300;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 2071311905
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1136924352 ^ var300)) {
                                            var374 = 12730130 ^ var300;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 1898908171
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (236815364 ^ var300)) {
                                                var374 = 1611855890 ^ var300;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1865286813
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                        == (181824621 ^ var300)) {
                                                    var374 = 610732872 ^ var300;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 1623779456
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300)
                                                            == (2141925631 ^ var300)) {
                                                        var374 = 826708398 ^ var300;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 627904987) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1663964545 ^ var300)) {
                                    int var365 = 672046133 ^ var300;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 1745167808
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (28229652 ^ var300)) {
                                        var365 = 2140930832 ^ var300;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1703875671
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1923227477 ^ var300)) {
                                            var365 = 1170679430 ^ var300;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 1741531370
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1111396941 ^ var300)) {
                                                var365 = 87109099 ^ var300;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != -1429104077) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1124055347 ^ var300)) {
                                int var362 = 1857789347 ^ var300;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1516156366
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (159589935 ^ var300)) {
                                    var362 = 608048306 ^ var300;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -1526126637
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1281740916 ^ var300)) {
                                        var362 = 1755146238 ^ var300;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != -822197734) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1881747221 ^ var300)) {
                            int var391 = 1942214327 ^ var300;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 621182027
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1344620539 ^ var300)) {
                                var391 = 1890474847 ^ var300;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 949725323
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (925525534 ^ var300)) {
                                    var391 = 1323309812 ^ var300;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == -111357414
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (726149430 ^ var300)) {
                                        var391 = 1672531023 ^ var300;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != -1571713310) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != (401903675 ^ var300));

                int var354 = 1933837349 ^ var300;
                throw new IOException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 1795697915) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != (277796729 ^ var300));

            int var371 = 2114169518 ^ var300;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) != 960885483) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (1174185754 ^ var300)) {
                int var356 = 1454550785 ^ var300;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == 145696659
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var300) == (470395735 ^ var300)) {
                    var356 = 149693596 ^ var300;
                    throw new IOException("double");
                }
            }
        }
    }

    static {
        f2357[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2357[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2357[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2357[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2357[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2357[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2357[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2357[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2357[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2357[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2357[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2357[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2357[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2357[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2357[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(2491075080703149639L).nextInt();
        f2354 = -645071748 ^ var3;
    }

    public static String dbslqiyxse(byte[] par0, int par1) {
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
            byte[] var28 = f2356;
            int var31 = var9;
            byte[] var34 = f2356;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2376() {
        return new byte[]{
            115,
            126,
            57,
            12,
            76,
            67,
            3,
            81,
            15,
            38,
            28,
            123,
            89,
            77,
            34,
            32,
            90,
            95,
            113,
            44,
            106,
            81,
            119,
            83,
            71,
            26,
            118,
            123,
            71,
            62,
            34,
            78,
            121,
            6,
            70,
            74,
            12,
            74,
            17,
            70,
            75,
            123,
            48,
            22,
            87,
            40,
            81,
            79,
            127,
            106,
            42,
            105,
            91,
            60,
            56,
            109,
            44,
            17,
            57,
            76,
            111,
            9,
            5,
            79,
            18,
            12,
            40,
            56,
            127,
            36,
            64,
            100,
            26,
            85,
            86,
            12,
            111,
            96
        };
    }

    private static byte[] m2377() {
        return new byte[]{
            -66, -72, 8, 71, 123, 18, 52, 8, 61, 114, 37, 38, 97, 31, 26, 103, 109, 1, 66, 116, 91, 16, 64, 14, 112, 95
        };
    }

    private static int m2378(int par0, int par1) {
        return par1 ^ par0;
    }
}
