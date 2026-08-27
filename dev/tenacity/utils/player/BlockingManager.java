package dev.tenacity.utils.player;
import dev.tenacity.Client;

import dev.tenacity.utils.player.PlayerStateManager;
import dev.tenacity.utils.player.PlayerUtils;
import dev.tenacity.utils.client.addons.rise.component.ItemComponent;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.utils.server.PacketUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class BlockingManager {
    private static final Minecraft f794;
    private boolean f795;
    private boolean f796;
    private boolean f797;
    private static int f798;
    private transient int f799;
    private static byte[] f800 = m598();
    private static String[] f801 = new String[19];

    public BlockingManager() {
        super();
        int var4 = 1450793718 ^ 208403685;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 243563478:
                    var4 = 2015177257 ^ var4;
                case 1328827617:
                    var4 = 1520828678 ^ 671366936 ^ Integer.parseInt("1353560612");
                    this.f799 = 721466019 ^ f798;
                    var4 = 669827244 ^ var4;
                    return;
                case 772330671:
                default:
                    throw new IllegalAccessException();
                case 1572168105:
            }
        }
    }

    public boolean isBlockingVisual() {
        int var9;
        label130: {
            var9 = 290220550 ^ 30344543 ^ 1969727190;
            label108:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 791039099) {
                var9 = 1372597816 ^ var9;
                BlockingManager var1 = this;
                byte var2 = (byte)((var1.f796) ? 1 : 0);
                if (var2 != (875882423 ^ var9)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1582875207) {
                        break label130;
                    }

                    var9 = 902152392 ^ var9;
                    byte var3 = (byte)((ItemComponent.isHoldingSword()) ? 1 : 0);
                    if (var3 != (32581503 ^ var9)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 260652024) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 260652024) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1956635737 ^ var9));

                            int var20 = 1516460828 ^ var9;
                            throw new IllegalAccessException("double");
                        }

                        var9 = 307574134 ^ var9;
                        byte var4 = (byte)(329519624 ^ var9);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1658810296) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1658810296) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (916835551 ^ var9)) {
                                    int var16 = 1390494842 ^ var9;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1776095497
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1052516838 ^ var9)) {
                                        var16 = 1998246828 ^ var9;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1476720840
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2048807818 ^ var9)) {
                                            var16 = 1330010382 ^ var9;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 551146970
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1111695843 ^ var9)) {
                                                var16 = 688726859 ^ var9;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        var9 = 1050652712 ^ var9;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 128165668) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var8) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                                case -1476720840:
                                    var9 = 1336556499 ^ var9;
                                    break;
                                case 1776095497:
                                    var9 = 1986984213 ^ var9;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -626337374) {
                            break label108;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                case 16071649:
                                    var9 = 525230479 ^ var9;
                                    return (var4 != 0);
                                case 1073886762:
                                    break;
                                case 1596655701:
                                default:
                                    break label108;
                                case 1965927626:
                                    return (var4 != 0);
                            }
                        }
                    }

                    var9 = m602(var9, 1881186019);
                } else {
                    var9 ^= 1172659755;
                }

                byte var23 = (byte)(1909569948 ^ var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1903309597) {
                    var9 = 902464295 ^ var9;
                    return (var23 != 0);
                }
                break label130;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -626337374) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (648129555 ^ var9)) {
                    int var10000 = 1888714193 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 791039099
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1411240131 ^ var9)) {
                        var10000 = 821313354 ^ var9;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1903309597) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (255015833 ^ var9)) {
                int var21 = 1725312563 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1582875207
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1143226701 ^ var9)) {
                    var21 = 1645529799 ^ var9;
                    throw new IOException("double");
                }
            }
        }
    }

    public boolean isBlockingIntent() {
        int var5 = 1025875659 ^ 1859051038 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 879177753) {
            var5 = 1885011532 ^ var5;
            BlockingManager var1 = this;
            return var1.f797;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 879177753) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1336847506 ^ var5)) {
                int var10000 = 1244744173 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1229929862
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (424178216 ^ var5)) {
                    var10000 = 631526988 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isPlayerBlocking() {
        int var12;
        label125: {
            var12 = 773960165 ^ 797809645 ^ 1969727190;
            label107:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1503893773) {
                label121: {
                    var12 ^= 178309294;
                    Minecraft var1 = f794;
                    EntityPlayerSP var2 = var1.thePlayer;
                    byte var3 = (byte)((var2.isUsingItem()) ? 1 : 0);
                    if (var3 == (2120959088 ^ var12)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -212196477) {
                            break label107;
                        }

                        var12 ^= 1008912353;
                        BlockingManager var4 = this;
                        byte var5 = (byte)((var4.f795) ? 1 : 0);
                        if (var5 == (1112114065 ^ var12)) {
                            var12 = m602(var12, 823933456);
                            break label121;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 306977930) {
                            break label107;
                        }

                        var12 = 1065617868 ^ var12;
                    } else {
                        var12 = m602(var12, 61263405);
                    }

                    byte var6 = (byte)((ItemComponent.isHoldingSword()) ? 1 : 0);
                    if (var6 != (2110622301 ^ var12)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -294890773) {
                            break label125;
                        }

                        var12 = 981476053 ^ var12;
                        byte var25 = (byte)(1196271753 ^ var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 980239426) {
                            var12 = 1443614705 ^ var12;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 24672572) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var11) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                    case -1976353848:
                                        var12 = 1028545037 ^ var12;
                                        break;
                                    case 1484386891:
                                        var12 = 1191641917 ^ var12;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1614932897) {
                                var12 = m602(var12, 854261041);
                                return (var25 != 0);
                            }
                            break label125;
                        }
                        break label107;
                    }

                    var12 = 244855772 ^ var12;
                }

                byte var7 = (byte)(1934997889 ^ var12);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1699886069) {
                    var12 = 1840740804 ^ var12;
                    return (var7 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1484386891) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (415361913 ^ var12)) {
                    int var10000 = 865194903 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1976353848
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (192767951 ^ var12)) {
                        var10000 = 1202738549 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 980239426
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (491868999 ^ var12)) {
                            var10000 = 1150281788 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1503893773
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1215153440 ^ var12)) {
                                var10000 = 58619019 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1699886069
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (979378727 ^ var12)) {
                                    var10000 = 2058787333 ^ var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 306977930
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2041558494 ^ var12)) {
                                        var10000 = 942598826 ^ var12;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -212196477
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1635715887 ^ var12)) {
                                            var10000 = 1344139285 ^ var12;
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

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1614932897) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (48790956 ^ var12)) {
                int var22 = 734444243 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -294890773
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1027187696 ^ var12)) {
                    var22 = 249638228 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -149552600
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1769719811 ^ var12)) {
                        var22 = 436721441 ^ var12;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public boolean canAutoBlock() {
        int var4 = 463447357 ^ 837087694 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -119041750) {
            var4 = 647379383 ^ var4;
            return ItemComponent.isHoldingSword();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -119041750) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2109860258 ^ var4)) {
                int var10000 = 1451837179 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -866755437
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1766441813 ^ var4)) {
                    var10000 = 1497731406 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    private void m593(ItemStack par0) {
        int var13 = 1919407811 ^ 1316064619 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1267723250) {
            var13 ^= 489107086;
            ItemStack var3 = par0;
            C08PacketPlayerBlockPlacement var2 = new C08PacketPlayerBlockPlacement(var3);
            PacketUtils.sendPacket(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1565089918) {
                var13 ^= 1142702827;
                Minecraft var4 = f794;
                EntityPlayerSP var5 = var4.thePlayer;
                ItemStack var7 = par0;
                ItemStack var9 = par0;
                int var10 = var9.getMaxItemUseDuration();
                var5.setItemInUse(var7, var10);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -2108389160) {
                    var13 ^= 1676773058;
                    BlockingManager var6 = this;
                    byte var8 = (byte)(1941641176 ^ var13);
                    var6.f795 = (var8 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1646739765) {
                        var13 = 475103705 ^ var13;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 2136256515) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (555872073 ^ var13)) {
                int var10000 = 195421207 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -2108389160
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1335190406 ^ var13)) {
                    var10000 = 747856640 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1267723250
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1402477498 ^ var13)) {
                        var10000 = 1672623322 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1565089918
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (437837614 ^ var13)) {
                            var10000 = 749062624 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1646739765
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1698417476 ^ var13)) {
                                var10000 = 78812560 ^ var13;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    private void m594() {
        int var11 = 1781590681 ^ 1154842513 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -602824974) {
            var11 = 1932724678 ^ var11;
            C07PacketPlayerDigging.Action var2 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
            BlockPos var3 = BlockPos.ORIGIN;
            EnumFacing var4 = EnumFacing.DOWN;
            C07PacketPlayerDigging var1 = new C07PacketPlayerDigging(var2, var3, var4);
            PacketUtils.sendPacket(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1166659777) {
                var11 ^= 1673967324;
                Minecraft var5 = f794;
                EntityPlayerSP var6 = var5.thePlayer;
                var6.stopUsingItem();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1539073570) {
                    var11 ^= 236279071;
                    BlockingManager var7 = this;
                    byte var8 = (byte)(1164106203 ^ var11);
                    var7.f795 = (var8 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 722915034) {
                        var11 = 1381771058 ^ var11;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1166659777) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1519056989 ^ var11)) {
                    int var14 = 1915206772 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 722915034
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2036349821 ^ var11)) {
                        var14 = 119765836 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1539073570
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (250362239 ^ var11)) {
                            var14 = 321745184 ^ var11;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -602824974) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1977022290 ^ var11));

            int var10000 = 1160958109 ^ var11;
            throw new IOException("double");
        }
    }

    private void m595() {
        int var9 = 63716661 ^ 983691135 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1616094434) {
            var9 ^= 1926324579;
            Minecraft var1 = f794;
            PlayerControllerMP var3 = var1.playerController;
            var3.callSyncCurrentPlayItem();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -153571335) {
                var9 ^= 104728936;
                BlockingManager var4 = this;
                Minecraft var2 = f794;
                EntityPlayerSP var5 = var2.thePlayer;
                ItemStack var6 = var5.getHeldItem();
                var4.m593(var6);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -953621319) {
                    var9 = 2107471954 ^ var9;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -953621319) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2033317391 ^ var9)) {
                int var10000 = 495767975 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1616094434
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (406941012 ^ var9)) {
                    var10000 = 1449955284 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 734209578
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1332549537 ^ var9)) {
                        var10000 = 1461125464 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -153571335
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1526677286 ^ var9)) {
                            var10000 = 1889939964 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    private void m596(EntityLivingBase par0, float par1, float par2) {
        int var93;
        label266: {
            label290: {
                label264: {
                    label263: {
                        label274: {
                            var93 = 750264717 ^ 155808366 ^ 1969727190;
                            label235:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -2068338262) {
                                var93 = 2143797744 ^ var93;
                                EntityLivingBase var4 = par0;
                                if (var4 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 2055841321) {
                                        var93 = 49548064 ^ var93;
                                        return;
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 2055841321) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1137704810 ^ var93));

                                    int var118 = 189634659 ^ var93;
                                    throw new IllegalAccessException("double");
                                }

                                label259:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var93)) {
                                        case 195918188:
                                            var93 ^= 666804509;
                                            break label259;
                                        case 252708688:
                                        default:
                                            break label274;
                                        case 525093361:
                                            break;
                                        case 632843622:
                                            break label259;
                                    }
                                }

                                EntityLivingBase var17 = par0;
                                float var18 = var17.getCollisionBorderSize();
                                float var12 = var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1199353536) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1199353536) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (103267083 ^ var93));

                                    int var117 = 1831269889 ^ var93;
                                    throw new IllegalAccessException("double");
                                }

                                var93 = 1764105554 ^ var93;
                                EntityLivingBase var19 = par0;
                                AxisAlignedBB var20 = var19.getEntityBoundingBox();
                                float var5 = var12;
                                double var39 = var5;
                                float var7 = var12;
                                double var57 = var7;
                                float var9 = var12;
                                double var73 = var9;
                                AxisAlignedBB var21 = var20.expand(var39, var57, var73);
                                AxisAlignedBB var13 = var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 239879251) {
                                    break label263;
                                }

                                var93 = 801214466 ^ var93;
                                AxisAlignedBB var22 = var13;
                                float var41 = par1;
                                float var6 = par2;
                                double var59 = 8.0;
                                MovingObjectPosition var23 = RotationUtils.rayTrace(var22, var41, var6, var59);
                                MovingObjectPosition var14 = var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1883292738) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1883292738) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (109771465 ^ var93));

                                    int var112 = 1195426844 ^ var93;
                                    throw new RuntimeException("double");
                                }

                                var93 = 2052410042 ^ var93;
                                Minecraft var24 = f794;
                                PlayerControllerMP var25 = var24.playerController;
                                var25.callSyncCurrentPlayItem();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1561685615) {
                                    break label264;
                                }

                                Vec3 var38;
                                label269: {
                                    var93 = 123022167 ^ var93;
                                    MovingObjectPosition var26 = var14;
                                    if (var26 != null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1740387543) {
                                            break label263;
                                        }

                                        var93 = 638447565 ^ var93;
                                        MovingObjectPosition var27 = var14;
                                        Vec3 var28 = var27.hitVec;
                                        if (var28 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1473465024) {
                                                break label266;
                                            }

                                            var93 = 869499000 ^ var93;
                                            MovingObjectPosition var44 = var14;
                                            Vec3 var45 = var44.hitVec;
                                            double var46 = var45.xCoord;
                                            EntityLivingBase var8 = par0;
                                            double var63 = var8.posX;
                                            double var48 = var46 - var63;
                                            MovingObjectPosition var65 = var14;
                                            Vec3 var66 = var65.hitVec;
                                            double var67 = var66.yCoord;
                                            EntityLivingBase var10 = par0;
                                            double var75 = var10.posY;
                                            double var69 = var67 - var75;
                                            MovingObjectPosition var77 = var14;
                                            Vec3 var78 = var77.hitVec;
                                            double var79 = var78.zCoord;
                                            EntityLivingBase var11 = par0;
                                            double var85 = var11.posZ;
                                            double var81 = var79 - var85;
                                            var38 = new Vec3(var48, var69, var81);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 917550721) {
                                                break label235;
                                            }

                                            label243:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var93)) {
                                                    case 793295:
                                                        break;
                                                    case 188672741:
                                                        var93 ^= 1060212094;
                                                        break label243;
                                                    case 1401063125:
                                                    default:
                                                        break label264;
                                                    case 1706388804:
                                                        break label243;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var93) != 36742214) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var89) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var93)) {
                                                    case -1961239000:
                                                        var93 = 965165374 ^ var93;
                                                        break;
                                                    case -818094736:
                                                        var93 = 822337877 ^ var93;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1193531353) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1193531353) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93)
                                                            == (667307998 ^ var93)) {
                                                            int var10000 = 794411891 ^ var93;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1961239000
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93)
                                                                    == (589888055 ^ var93)) {
                                                                var10000 = 230996169 ^ var93;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var93 = m602(var93, 1471760245);
                                                break label269;
                                            }
                                        }

                                        var93 = 216962852 ^ var93;
                                    } else {
                                        var93 = m602(var93, 719550697);
                                    }

                                    double var55 = 0.0;
                                    double var71 = 0.0;
                                    double var83 = 0.0;
                                    var38 = new Vec3(var55, var71, var83);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -816313248) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -816313248) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (2075013419 ^ var93)) {
                                                int var109 = 1755059326 ^ var93;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1831468841
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1403637080 ^ var93)
                                                    )
                                                 {
                                                    var109 = 1619229895 ^ var93;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var93 = 1723218946 ^ var93;
                                }

                                Vec3 var15 = var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -85332877) {
                                    break label263;
                                }

                                var93 = 1620629494 ^ var93;
                                EntityLivingBase var50 = par0;
                                Vec3 var61 = var15;
                                C02PacketUseEntity var29 = new C02PacketUseEntity(var50, var61);
                                PacketUtils.sendPacket(var29);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -30452800) {
                                    break label290;
                                }

                                var93 = 820191533 ^ var93;
                                EntityLivingBase var51 = par0;
                                C02PacketUseEntity.Action var62 = C02PacketUseEntity.Action.INTERACT;
                                C02PacketUseEntity var30 = new C02PacketUseEntity(var51, var62);
                                PacketUtils.sendPacket(var30);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 2033605289) {
                                    break label266;
                                }

                                var93 = 71745921 ^ var93;
                                Minecraft var31 = f794;
                                EntityPlayerSP var32 = var31.thePlayer;
                                ItemStack var33 = var32.getHeldItem();
                                ItemStack var16 = var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1526748833) {
                                    break label263;
                                }

                                var93 = 1546364539 ^ var93;
                                ItemStack var52 = var16;
                                C08PacketPlayerBlockPlacement var34 = new C08PacketPlayerBlockPlacement(var52);
                                PacketUtils.sendPacket(var34);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1168284293) {
                                    var93 = 1191715144 ^ var93;
                                    Minecraft var35 = f794;
                                    EntityPlayerSP var36 = var35.thePlayer;
                                    ItemStack var42 = var16;
                                    ItemStack var53 = var16;
                                    int var54 = var53.getMaxItemUseDuration();
                                    var36.setItemInUse(var42, var54);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -2112065735) {
                                        var93 ^= 50457139;
                                        BlockingManager var37 = this;
                                        byte var43 = (byte)(859989973 ^ var93);
                                        var37.f795 = (var43 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1710014815) {
                                            var93 = 460556634 ^ var93;
                                            return;
                                        }
                                    }
                                    break label290;
                                }
                                break label274;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -2068338262) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (2041556237 ^ var93)) {
                                    int var100 = 1205840267 ^ var93;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 917550721
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1613189119 ^ var93)) {
                                        var100 = 1810023471 ^ var93;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -818094736) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1337971211 ^ var93)) {
                                int var102 = 480745320 ^ var93;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1168284293
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (517034457 ^ var93)) {
                                    var102 = 634922521 ^ var93;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1740387543) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1517957264 ^ var93)) {
                            int var113 = 1856780028 ^ var93;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1526748833
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (531235557 ^ var93)) {
                                var113 = 1333657853 ^ var93;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -85332877
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1644237481 ^ var93)) {
                                    var113 = 994375598 ^ var93;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 239879251
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (586672037 ^ var93)) {
                                        var113 = 1886520851 ^ var93;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1561685615) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1508439288 ^ var93));

                int var111 = 1913682260 ^ var93;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1710014815) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (658851061 ^ var93)) {
                    int var106 = 746425256 ^ var93;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -2112065735
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1377025059 ^ var93)) {
                        var106 = 912056292 ^ var93;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -30452800
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1937632868 ^ var93)) {
                            var106 = 1937650808 ^ var93;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 2033605289) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1907956004 ^ var93)) {
                int var104 = 1017454826 ^ var93;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1473465024
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1044609619 ^ var93)) {
                    var104 = 922088719 ^ var93;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public void clearBlock() {
        int var5 = 1101696385 ^ 328098942 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 974813513) {
            var5 = 1940425505 ^ var5;
            BlockingManager var1 = this;
            byte var2 = (byte)(1424737288 ^ var5);
            var1.m597((var2 != 0));
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1487003582) {
                var5 = 1374838646 ^ var5;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1487003582) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1105166027 ^ var5));

                int var9 = 519370180 ^ var5;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 974813513) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1208499027 ^ var5)) {
                    int var10000 = 859074147 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 684514288
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (362147020 ^ var5)) {
                        var10000 = 1023797202 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void clearBlockAndRelease() {
        int var5 = 1998974370 ^ 690823910 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1534807185) {
            var5 ^= 1628620741;
            BlockingManager var1 = this;
            byte var2 = (byte)(1249750614 ^ var5);
            var1.m597((var2 != 0));
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1408070330) {
                var5 = 2115266426 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1408070330) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2136604253 ^ var5)) {
                int var10000 = 1345844745 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1534807185
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1128134207 ^ var5)) {
                    var10000 = 224357175 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1555150487
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1057071741 ^ var5)) {
                        var10000 = 672866521 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void disengage() {
        int var4 = 707213842 ^ 480009967 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 518394202) {
            var4 = 545732864 ^ var4;
            BlockingManager var1 = this;
            var1.clearBlock();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 450877787) {
                var4 = 631261286 ^ var4;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 450877787) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (468807479 ^ var4));

                int var8 = 1414011376 ^ var4;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 937269866) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1594914955 ^ var4)) {
                    int var10000 = 837097528 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 518394202
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1924538035 ^ var4)) {
                        var10000 = 636470261 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private void m597(boolean par0) {
        int var20;
        label242: {
            label241: {
                label240: {
                    label239: {
                        var20 = 471551017 ^ 276846199 ^ 1969727190;
                        label238:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -807017405) {
                            byte var15;
                            label246: {
                                var20 ^= 926672131;
                                byte var2 = (byte)((par0) ? 1 : 0);
                                if (var2 != (1321687435 ^ var20)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1983564890) {
                                        break label240;
                                    }

                                    var20 ^= 267911325;
                                    BlockingManager var5 = this;
                                    byte var6 = (byte)((var5.f795) ? 1 : 0);
                                    if (var6 != (1094670614 ^ var20)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 167430322) {
                                            break label242;
                                        }

                                        var20 ^= 446307694;
                                        Minecraft var7 = f794;
                                        EntityPlayerSP var8 = var7.thePlayer;
                                        if (var8 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -584440894) {
                                                break label242;
                                            }

                                            var20 ^= 1985214185;
                                            var15 = (byte)(771142288 ^ var20);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1874171017) {
                                                break label239;
                                            }

                                            label208:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                    case 151901198:
                                                        var20 ^= 596423239;
                                                    case 172343645:
                                                        break label208;
                                                    case 195027664:
                                                        break;
                                                    case 1123286452:
                                                    default:
                                                        break label238;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 202141668) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var21) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                                    case 1455342699:
                                                        var20 ^= 1284829742;
                                                        break;
                                                    case 1943013040:
                                                        var20 ^= 674835061;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 840520985) {
                                                break label238;
                                            }

                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                    case 170001624:
                                                        var20 ^= 351160137;
                                                        break label246;
                                                    case 323105278:
                                                    default:
                                                        break label242;
                                                    case 1220691301:
                                                        break;
                                                    case 1607872210:
                                                        break label246;
                                                }
                                            }
                                        }

                                        label225:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                case 26242829:
                                                    var20 ^= 1337699864;
                                                    break label225;
                                                case 405167768:
                                                    break;
                                                case 664946767:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1578766763) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (600121917 ^ var20)
                                                    );

                                                    int var10000 = 265300097 ^ var20;
                                                    throw new RuntimeException("double");
                                                case 1390786219:
                                                    break label225;
                                            }
                                        }
                                    } else {
                                        label232:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                case 241892773:
                                                    var20 ^= 1428271990;
                                                    break label232;
                                                case 600572450:
                                                    break;
                                                case 736752014:
                                                default:
                                                    break label241;
                                                case 916760475:
                                                    break label232;
                                            }
                                        }
                                    }
                                } else {
                                    label219:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                            case 131765065:
                                                break label219;
                                            case 144864186:
                                                var20 ^= 1524216811;
                                                break label219;
                                            case 1783358373:
                                            default:
                                                break label239;
                                            case 1926073919:
                                        }
                                    }
                                }

                                var15 = (byte)(337570400 ^ var20);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1594404096) {
                                    break label240;
                                }

                                var20 ^= 649299850;
                            }

                            byte var4 = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1788121263) {
                                break label241;
                            }

                            var20 ^= 1918682762;
                            byte var9 = var4;
                            if (var9 != (1089579872 ^ var20)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 126704386) {
                                    break label241;
                                }

                                var20 ^= 12859960;
                                BlockingManager var10 = this;
                                var10.m594();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 28084930) {
                                    break label242;
                                }

                                var20 ^= 1922326379;
                            } else {
                                var20 ^= 1917871443;
                            }

                            byte var11 = (byte)((par0) ? 1 : 0);
                            if (var11 != (849464883 ^ var20)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1794215527) {
                                    break label238;
                                }

                                var20 ^= 869257570;
                                BlockingManager var12 = this;
                                byte var3 = (byte)(23994193 ^ var20);
                                var12.f795 = (var3 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 191953544) {
                                    break label239;
                                }

                                var20 ^= 156136426;
                            } else {
                                label189:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                        case 35212579:
                                            var20 ^= 981574280;
                                            break label189;
                                        case 92279679:
                                            break;
                                        case 319487026:
                                        default:
                                            break label240;
                                        case 1526977026:
                                            break label189;
                                    }
                                }
                            }

                            BlockingManager var13 = this;
                            byte var16 = (byte)(136342715 ^ var20);
                            var13.f797 = (var16 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1090741720) {
                                var20 ^= 523999402;
                                BlockingManager var14 = this;
                                byte var17 = (byte)(387707921 ^ var20);
                                var14.f796 = (var17 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1193303928) {
                                    var20 = 2094577188 ^ var20;
                                    return;
                                }
                            }
                            break label242;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 840520985) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1039698505 ^ var20)) {
                                int var26 = 236817046 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -807017405
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1175067891 ^ var20)) {
                                    var26 = 937827546 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1794215527
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2045701454 ^ var20)) {
                                        var26 = 723665799 ^ var20;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 191953544) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1933120619 ^ var20)) {
                            int var23 = 1249796479 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1874171017
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2145877004 ^ var20)) {
                                var23 = 444860246 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1943013040
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1834545530 ^ var20)) {
                                    var23 = 152239698 ^ var20;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1983564890) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1414552814 ^ var20)) {
                        int var36 = 878178457 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1594404096
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2077976995 ^ var20)) {
                            var36 = 1898732443 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1455342699
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1607359251 ^ var20)) {
                                var36 = 928556563 ^ var20;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 126704386) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1874249772 ^ var20)) {
                    int var34 = 1840279876 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1788121263
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1276723541 ^ var20)) {
                        var34 = 1215603325 ^ var20;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1193303928) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1708347591 ^ var20)) {
                int var29 = 1924985287 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1090741720
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (944692157 ^ var20)) {
                    var29 = 599326694 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 28084930
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1014568113 ^ var20)) {
                        var29 = 154403541 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -584440894
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1085682046 ^ var20)) {
                            var29 = 2145006832 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 167430322
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (607757031 ^ var20)) {
                                var29 = 256513393 ^ var20;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public void onPacketSend(Packet<?> par0) {
        int var20 = 1947907068 ^ 2143847015 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -173229461) {
            label172: {
                var20 = 1455827619 ^ var20;
                Packet var2 = par0;
                byte var4 = (byte)((var2 instanceof C07PacketPlayerDigging) ? 1 : 0);
                label148:
                if (var4 == (678673902 ^ var20)) {
                    var20 = 1744243988 ^ var20;
                    Packet var9 = par0;
                    byte var10 = (byte)((var9 instanceof C09PacketHeldItemChange) ? 1 : 0);
                    if (var10 == (1334096122 ^ var20)) {
                        var20 = 1070373444 ^ var20;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2082834386) {
                        var20 = 1810152661 ^ var20;
                        BlockingManager var11 = this;
                        byte var17 = (byte)(610274351 ^ var20);
                        var11.f795 = (var17 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 587227513) {
                            break label148;
                        }

                        var20 = 2136637545 ^ var20;
                        BlockingManager var12 = this;
                        byte var13 = (byte)((var12.f797) ? 1 : 0);
                        if (var13 == (1530563654 ^ var20)) {
                            var20 = 728934136 ^ var20;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -640392654) {
                            var20 = 2099593636 ^ var20;
                            Minecraft var14 = f794;
                            EntityPlayerSP var15 = var14.thePlayer;
                            var15.stopUsingItem();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 821980945) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 821980945) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (421953765 ^ var20));

                                int var39 = 1796876761 ^ var20;
                                throw new IOException("double");
                            }

                            var20 = 1448601436 ^ var20;
                            return;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 2082834386) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (192272151 ^ var20)) {
                            int var37 = 1275028884 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -640392654
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (582034083 ^ var20)) {
                                var37 = 1112555527 ^ var20;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                } else {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1134423921) {
                        break label172;
                    }

                    var20 = 1428097056 ^ var20;
                    Packet var5 = par0;
                    C07PacketPlayerDigging var6 = (C07PacketPlayerDigging)var5;
                    C07PacketPlayerDigging.Action var7 = var6.getStatus();
                    C07PacketPlayerDigging.Action var3 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                    if (var7 != var3) {
                        var20 = 220503920 ^ var20;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -345657741) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -345657741) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (842695271 ^ var20));

                        int var34 = 201650120 ^ var20;
                        throw new RuntimeException("double");
                    }

                    var20 = 799347007 ^ var20;
                    BlockingManager var8 = this;
                    byte var16 = (byte)(1388946673 ^ var20);
                    var8.f795 = (var16 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1773328502) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1773328502) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (414510177 ^ var20));

                        int var33 = 2061941439 ^ var20;
                        throw new IllegalAccessException("double");
                    }

                    var20 = 980687594 ^ var20;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 183486697) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var21) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                            case 1173221595:
                                var20 = m602(var20, 466272088);
                                break;
                            case 1899871419:
                                var20 = m602(var20, 491828948);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1682437605) {
                        break label172;
                    }

                    label155:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                            case 263643398:
                                var20 = 54471677 ^ var20;
                                return;
                            case 1152663109:
                                return;
                            case 1343648770:
                                break;
                            case 1883750086:
                            default:
                                break label155;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1899871419) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1242482904 ^ var20)) {
                        int var40 = 1201463858 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 587227513
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (405779340 ^ var20)) {
                            var40 = 1063689851 ^ var20;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1134423921) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1722237570 ^ var20)) {
                    int var35 = 1154568871 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1682437605
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1410357020 ^ var20)) {
                        var35 = 1025108979 ^ var20;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -173229461) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1538845741 ^ var20));

            int var10000 = 978795951 ^ var20;
            throw new IOException("double");
        }
    }

    public void tickPostHeal() {
        int var20;
        label92: {
            var20 = 1416254275 ^ 1219906277 ^ 1969727190;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1306393475) {
                var20 ^= 1080101836;
                Minecraft var1 = f794;
                EntityPlayerSP var5 = var1.thePlayer;
                if (var5 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1322624481) {
                        var20 = 1347246832 ^ var20;
                        return;
                    }
                } else {
                    var20 = m602(var20, 1603178444);
                    BlockingManager var6 = this;
                    byte var7 = (byte)((var6.isPlayerBlocking()) ? 1 : 0);
                    if (var7 == (1985231728 ^ var20)) {
                        var20 = m602(var20, 2033180322);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1298015357) {
                        var20 ^= 1050896187;
                        Minecraft var8 = f794;
                        EntityPlayerSP var9 = var8.thePlayer;
                        byte var10 = (byte)((var9.isBlocking()) ? 1 : 0);
                        if (var10 != (1224170571 ^ var20)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 224332326:
                                        var20 = 1200404889 ^ var20;
                                        return;
                                    case 638433344:
                                    default:
                                        break label92;
                                    case 1432059679:
                                        break;
                                    case 1774077027:
                                        return;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1203429978) {
                            var20 ^= 1023701720;
                            Minecraft var11 = f794;
                            EntityPlayerSP var12 = var11.thePlayer;
                            ItemStack var13 = var12.getHeldItem();
                            ItemStack var4 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1348897637) {
                                var20 ^= 193755294;
                                ItemStack var14 = var4;
                                if (var14 == null) {
                                    var20 = m602(var20, 1896133599);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -201674645) {
                                    var20 ^= 1405614847;
                                    Minecraft var15 = f794;
                                    EntityPlayerSP var16 = var15.thePlayer;
                                    ItemStack var2 = var4;
                                    ItemStack var3 = var4;
                                    int var17 = var3.getMaxItemUseDuration();
                                    var16.setItemInUse(var2, var17);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1841653649) {
                                        var20 = 583223584 ^ var20;
                                        return;
                                    }
                                    break label92;
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1203429978) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1351393809 ^ var20)) {
                    int var10000 = 309761609 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -201674645
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1154058565 ^ var20)) {
                        var10000 = 1716715865 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1322624481
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1445009896 ^ var20)) {
                            var10000 = 656125074 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1306393475
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1886375734 ^ var20)) {
                                var10000 = 193912057 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2078224016
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1329727483 ^ var20)) {
                                    var10000 = 910402884 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1298015357
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1964363694 ^ var20)) {
                                        var10000 = 1300364600 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -859868573
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1798524930 ^ var20)) {
                                            var10000 = 301385766 ^ var20;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1348897637
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1249185298 ^ var20)) {
                                                var10000 = 511697542 ^ var20;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1841653649) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1806719812 ^ var20));

        int var33 = 1375209889 ^ var20;
        throw new IOException("double");
    }

    public void reset() {
        int var5 = 1768090959 ^ 1298740234 ^ 1969727190;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1956381542) {
            var5 = 109292780 ^ var5;
            BlockingManager var1 = this;
            byte var2 = (byte)(1475335038 ^ var5);
            var1.m597((var2 != 0));
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1082221574) {
                var5 = 1689403332 ^ var5;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1082221574) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (188088229 ^ var5));

                int var9 = 1435116058 ^ var5;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1695586855) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (909362085 ^ var5)) {
                    int var10000 = 278473378 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1956381542
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1790689848 ^ var5)) {
                        var10000 = 1426900937 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public BlockingManager.PreResult runPre(String par0, boolean par1) {
        int var89;
        label937: {
            label938: {
                label852: {
                    label928: {
                        label850: {
                            label849: {
                                label848: {
                                    label847: {
                                        label846: {
                                            label939: {
                                                label843: {
                                                    label877: {
                                                        var89 = 1215158049 ^ 747592345 ^ 1969727190;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1943446672) {
                                                            var89 = 1690885149 ^ var89;
                                                            BlockingManager.PreResult var3 = new BlockingManager.PreResult();
                                                            BlockingManager.PreResult var4 = var3;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1435518053
                                                                )
                                                             {
                                                                break label877;
                                                            }

                                                            var89 = 45112114 ^ var89;
                                                            Client var9 = Client.INSTANCE;
                                                            PlayerStateManager var10 = var9.getPlayerStateManager();
                                                            byte var11 = (byte)((var10.digging) ? 1 : 0);
                                                            byte var5 = var11;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1074961909
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -1074961909
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != (298063403 ^ var89)
                                                                );

                                                                int var175 = 612144952 ^ var89;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var89 = 1213328023 ^ var89;
                                                            Client var12 = Client.INSTANCE;
                                                            PlayerStateManager var13 = var12.getPlayerStateManager();
                                                            byte var14 = (byte)((var13.placing) ? 1 : 0);
                                                            byte var6 = var14;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -43895119) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -43895119
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != (1097138567 ^ var89)
                                                                );

                                                                int var174 = 1511901016 ^ var89;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var89 = 1263802571 ^ var89;
                                                            String var15 = par0;
                                                            String var7 = var15;
                                                            byte var16 = (byte)(-1962434078 ^ var89);
                                                            byte var8 = var16;
                                                            String var17 = var7;
                                                            int var18 = var17.hashCode();
                                                            int var81 = var18 ^ var89;
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                                case 40168864:
                                                                    var89 = 1939037160 ^ var89;
                                                                    String var59 = var7;
                                                                    String var76 = kprhpgczmp(m599(), var89);
                                                                    byte var60 = (byte)((var59.equals(var76)) ? 1 : 0);
                                                                    if (var60 != (124454389 ^ var89)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != 995635112) {
                                                                            break label849;
                                                                        }

                                                                        var89 = 1995505371 ^ var89;
                                                                        byte var61 = (byte)(1906047788 ^ var89);
                                                                        var8 = var61;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -1931486861) {
                                                                            break label937;
                                                                        }

                                                                        var89 ^= 1467504019;
                                                                    } else {
                                                                        var89 = 562604872 ^ var89;
                                                                    }
                                                                    break;
                                                                case 40719976:
                                                                    label831:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)) {
                                                                            case 44122784:
                                                                                var89 ^= 713126397;
                                                                                break label831;
                                                                            case 142684651:
                                                                                break;
                                                                            case 1350392250:
                                                                            default:
                                                                                break label937;
                                                                            case 2129469117:
                                                                                break label831;
                                                                        }
                                                                    }

                                                                    String var56 = var7;
                                                                    String var75 = kprhpgczmp(m600(), var89);
                                                                    byte var57 = (byte)((var56.equals(var75)) ? 1 : 0);
                                                                    if (var57 != (1585000416 ^ var89)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -204898558) {
                                                                            break label852;
                                                                        }

                                                                        var89 = 2130563589 ^ var89;
                                                                        byte var58 = (byte)(545586661 ^ var89);
                                                                        var8 = var58;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != 69725993) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != 69725993
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (187766557 ^ var89)
                                                                            );

                                                                            int var125 = 1650180182 ^ var89;
                                                                            throw new IllegalAccessException("double");
                                                                        }

                                                                        var89 = 1386034282 ^ var89;

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)
                                                                                != 219251868) {
                                                                                throw null;
                                                                            }

                                                                            throw new IllegalAccessException();
                                                                        } catch (IllegalAccessException var88) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var89
                                                                            )) {
                                                                                case -1865528197:
                                                                                    var89 = 1363919721 ^ var89;
                                                                                    break;
                                                                                case -878599968:
                                                                                    var89 = m602(var89, 975585018);
                                                                                    break;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != 445667121) {
                                                                            break label850;
                                                                        }

                                                                        var89 = m602(var89, 95528027);
                                                                    } else {
                                                                        var89 = m602(var89, 2023391581);
                                                                    }
                                                                    break;
                                                                case 92725140:
                                                                    var89 = 1797986548 ^ var89;
                                                                    String var19 = var7;
                                                                    String var62 = kprhpgczmp(m601(), var89);
                                                                    byte var20 = (byte)((var19.equals(var62)) ? 1 : 0);
                                                                    if (var20 != (533939945 ^ var89)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -23447736) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -23447736
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (1980739792 ^ var89)
                                                                            );

                                                                            int var10000 = 1778094991 ^ var89;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var89 = 901568846 ^ var89;
                                                                        byte var21 = (byte)(711958438 ^ var89);
                                                                        var8 = var21;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != 1400700217) {
                                                                            break label852;
                                                                        }

                                                                        var89 = m602(var89, 1562354218);

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)
                                                                                != 124321841) {
                                                                                throw null;
                                                                            }

                                                                            throw new IOException();
                                                                        } catch (IOException var87) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var89
                                                                            )) {
                                                                                case -1149113237:
                                                                                    var89 = m602(var89, 1841964773);
                                                                                    break;
                                                                                case -269169912:
                                                                                    var89 = m602(var89, 121930249);
                                                                                    break;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -707732672) {
                                                                            break label848;
                                                                        }

                                                                        var89 = 1012512213 ^ var89;
                                                                    } else {
                                                                        var89 = m602(var89, 959506516);
                                                                    }
                                                                    break;
                                                                default:
                                                                    label838:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)) {
                                                                            case 44122784:
                                                                                var89 ^= 1377562784;
                                                                                break label838;
                                                                            case 468405214:
                                                                            default:
                                                                                break label843;
                                                                            case 1675929785:
                                                                                break;
                                                                            case 2045233096:
                                                                                break label838;
                                                                        }
                                                                    }
                                                            }

                                                            byte var22 = var8;
                                                            var81 = var22 ^ var89;
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                                case 190383213:
                                                                    var89 ^= 481919881;
                                                                    byte var42 = (byte)((PlayerUtils.isUsingItem()) ? 1 : 0);
                                                                    if (var42 != (978988340 ^ var89)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -758027871) {
                                                                            break label877;
                                                                        }

                                                                        var89 = 1361027651 ^ var89;
                                                                        BlockingManager var50 = this;
                                                                        byte var73 = (byte)(1799720822 ^ var89);
                                                                        var50.f797 = (var73 != 0);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != 1512864699) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != 1512864699
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (151298149 ^ var89)
                                                                            );

                                                                            int var163 = 202409706 ^ var89;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var89 = 1255446000 ^ var89;
                                                                        BlockingManager var51 = this;
                                                                        byte var52 = (byte)((var51.isPlayerBlocking()) ? 1 : 0);
                                                                        if (var52 == (563157639 ^ var89)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != 210293817) {
                                                                                break label848;
                                                                            }

                                                                            var89 = 1604008125 ^ var89;
                                                                            byte var53 = var5;
                                                                            if (var53 == (2114593338 ^ var89)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var89
                                                                                    )
                                                                                    != -263122477) {
                                                                                    break label849;
                                                                                }

                                                                                var89 = 325394208 ^ var89;
                                                                                byte var54 = var6;
                                                                                if (var54 == (1836006682 ^ var89)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != 1803151571) {
                                                                                        break;
                                                                                    }

                                                                                    var89 = 135501166 ^ var89;
                                                                                    BlockingManager.PreResult var55 = var4;
                                                                                    byte var74 = (byte)(
                                                                                        1702668405 ^ var89
                                                                                    );
                                                                                    var55.swap = (var74 != 0);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != 736445347) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var89
                                                                                                    )
                                                                                                    != 736445347
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var89
                                                                                                )
                                                                                                != (181032451 ^ var89)
                                                                                        );

                                                                                        int var150 = 1695218194 ^ var89;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var89 = 2055289990 ^ var89;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var89
                                                                                            )
                                                                                            != 234573673) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IllegalAccessException();
                                                                                    } catch (IllegalAccessException var86) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var89
                                                                                        )) {
                                                                                            case -1416653047:
                                                                                                var89 = 693800294
                                                                                                    ^ var89;
                                                                                                break;
                                                                                            case -1267824:
                                                                                                var89 = m602(
                                                                                                    var89, 64416629
                                                                                                );
                                                                                                break;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var89
                                                                                            )
                                                                                            != -514065352) {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var89
                                                                                                        )
                                                                                                        != -514065352
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var89
                                                                                                    )
                                                                                                    == (
                                                                                                        217676981
                                                                                                            ^ var89
                                                                                                    )) {
                                                                                                    int var148 = 1785042727
                                                                                                        ^ var89;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var89
                                                                                                            )
                                                                                                            == 924677609
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var89
                                                                                                            )
                                                                                                            == (
                                                                                                                1783964543
                                                                                                                    ^ var89
                                                                                                            )) {
                                                                                                        var148 = 2039847614
                                                                                                            ^ var89;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var89 = 124626256 ^ var89;
                                                                                    }
                                                                                } else {
                                                                                    var89 = m602(var89, 1982457805);
                                                                                }
                                                                            } else {
                                                                                var89 = m602(var89, 1699543277);
                                                                            }
                                                                        } else {
                                                                            var89 = 987218000 ^ var89;
                                                                        }
                                                                    } else {
                                                                        var89 = m602(var89, 1801963118);
                                                                        BlockingManager var43 = this;
                                                                        byte var71 = (byte)(1363012442 ^ var89);
                                                                        var43.f797 = (var71 != 0);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -1980802350) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -1980802350
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (1348206056 ^ var89)
                                                                            );

                                                                            int var173 = 153639912 ^ var89;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var89 = 1662046707 ^ var89;
                                                                        BlockingManager var44 = this;
                                                                        byte var45 = (byte)((var44.isPlayerBlocking()) ? 1 : 0);
                                                                        if (var45 != (841824937 ^ var89)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != -1855335095) {
                                                                                break label843;
                                                                            }

                                                                            var89 = 575434015 ^ var89;
                                                                            byte var46 = var5;
                                                                            if (var46 == (274814902 ^ var89)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var89
                                                                                    )
                                                                                    != -2096448080) {
                                                                                    break label939;
                                                                                }

                                                                                var89 = 1410190558 ^ var89;
                                                                                byte var47 = var6;
                                                                                if (var47 == (1147968360 ^ var89)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != 593812290) {
                                                                                        break label846;
                                                                                    }

                                                                                    var89 = 317195145 ^ var89;
                                                                                    BlockingManager var48 = this;
                                                                                    var48.m594();
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -1272658166) {
                                                                                        break label847;
                                                                                    }

                                                                                    var89 ^= 1304576566;
                                                                                } else {
                                                                                    var89 = 1596604863 ^ var89;
                                                                                }
                                                                            } else {
                                                                                var89 = m602(var89, 187141473);
                                                                            }
                                                                        } else {
                                                                            var89 ^= 694935678;
                                                                        }
                                                                    }

                                                                    BlockingManager var49 = this;
                                                                    byte var72 = (byte)(457628375 ^ var89);
                                                                    var49.f796 = (var72 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == -633940296) {
                                                                        var89 = 951139723 ^ var89;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == 532626145) {
                                                                            var89 = 1615956650 ^ var89;

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var89
                                                                                    )
                                                                                    != 51525290) {
                                                                                    throw null;
                                                                                }

                                                                                throw new IOException();
                                                                            } catch (IOException var85) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var89
                                                                                )) {
                                                                                    case -549060527:
                                                                                        var89 = 1453750501 ^ var89;
                                                                                        break;
                                                                                    case 489910194:
                                                                                        var89 = 787010841 ^ var89;
                                                                                        break;
                                                                                    default:
                                                                                        throw new IOException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                == 1786103675) {
                                                                                var89 = m602(var89, 551881620);
                                                                                return var4;
                                                                            }
                                                                            break label846;
                                                                        }
                                                                        break label939;
                                                                    }
                                                                    break label877;
                                                                case 190383215:
                                                                    var89 = m602(var89, 1883732350);
                                                                    byte var32 = (byte)((par1) ? 1 : 0);
                                                                    if (var32 != (1453643715 ^ var89)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -1255752166) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -1255752166
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (206161174 ^ var89)
                                                                            );

                                                                            int var147 = 2115751585 ^ var89;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var89 = 750131240 ^ var89;
                                                                        BlockingManager var35 = this;
                                                                        byte var36 = (byte)((var35.isPlayerBlocking()) ? 1 : 0);
                                                                        if (var36 == (2048053227 ^ var89)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != -795443365) {
                                                                                break label848;
                                                                            }

                                                                            var89 = 148652739 ^ var89;
                                                                            byte var37 = var5;
                                                                            if (var37 == (1926139176 ^ var89)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var89
                                                                                    )
                                                                                    != -1770755773) {
                                                                                    break label849;
                                                                                }

                                                                                var89 = 1770545259 ^ var89;
                                                                                byte var38 = var6;
                                                                                if (var38 == (457633091 ^ var89)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -633902568) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var89
                                                                                                    )
                                                                                                    != -633902568
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var89
                                                                                                )
                                                                                                != (847384600 ^ var89)
                                                                                        );

                                                                                        int var141 = 1661147871 ^ var89;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var89 = 119182513 ^ var89;
                                                                                    BlockingManager.PreResult var39 = var4;
                                                                                    byte var68 = (byte)(
                                                                                        475822579 ^ var89
                                                                                    );
                                                                                    var39.swap = (var68 != 0);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -488386672) {
                                                                                        break label928;
                                                                                    }

                                                                                    var89 = 168149623 ^ var89;
                                                                                } else {
                                                                                    var89 = 220157638 ^ var89;
                                                                                }
                                                                            } else {
                                                                                var89 = m602(var89, 1687631533);
                                                                            }
                                                                        } else {
                                                                            label739:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var89
                                                                                )) {
                                                                                    case 172914186:
                                                                                        break label739;
                                                                                    case 209979589:
                                                                                        var89 ^= 1816884334;
                                                                                        break label739;
                                                                                    case 1761318290:
                                                                                    default:
                                                                                        break label850;
                                                                                    case 1802190000:
                                                                                }
                                                                            }
                                                                        }

                                                                        BlockingManager var40 = this;
                                                                        byte var69 = (byte)(374979460 ^ var89);
                                                                        var40.f797 = (var69 != 0);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -1295131608) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -1295131608
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (350021129 ^ var89)
                                                                            );

                                                                            int var146 = 2064439039 ^ var89;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var89 = 218696309 ^ var89;
                                                                        BlockingManager var41 = this;
                                                                        byte var70 = (byte)(458273264 ^ var89);
                                                                        var41.f796 = (var70 != 0);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -628781184) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != -628781184
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != (2024908963 ^ var89)
                                                                            );

                                                                            int var145 = 854780590 ^ var89;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var89 = 646167597 ^ var89;

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)
                                                                                != 130602767) {
                                                                                throw null;
                                                                            }

                                                                            throw new RuntimeException();
                                                                        } catch (RuntimeException var82) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var89
                                                                            )) {
                                                                                case -292000023:
                                                                                    var89 = 425956135 ^ var89;
                                                                                    break;
                                                                                case 313092144:
                                                                                    var89 = 652588028 ^ var89;
                                                                                    break;
                                                                                default:
                                                                                    throw new IllegalAccessException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != 629471185) {
                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var89
                                                                                            )
                                                                                            != 629471185
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        == (1470591712 ^ var89)) {
                                                                                        int var143 = 1634532621 ^ var89;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var89
                                                                                                )
                                                                                                == -113301151
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var89
                                                                                                )
                                                                                                == (245494656 ^ var89)) {
                                                                                            var143 = 1103951761 ^ var89;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            var89 = m602(var89, 1763388801);
                                                                            return var4;
                                                                        }
                                                                    }

                                                                    var89 = 1132837714 ^ var89;
                                                                    BlockingManager var33 = this;
                                                                    byte var66 = (byte)(354512017 ^ var89);
                                                                    var33.f797 = (var66 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != -1458871160) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != -1458871160
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != (1629476923 ^ var89)
                                                                        );

                                                                        int var136 = 1582728093 ^ var89;
                                                                        throw new IOException("double");
                                                                    }

                                                                    var89 = 2138675552 ^ var89;
                                                                    BlockingManager var34 = this;
                                                                    byte var67 = (byte)(1784215025 ^ var89);
                                                                    var34.f796 = (var67 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != 1388818315) {
                                                                        break label849;
                                                                    }

                                                                    var89 = 2013998255 ^ var89;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == -1835087120) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var89
                                                                            )) {
                                                                                case 58877813:
                                                                                    var89 ^= 762592370;
                                                                                case 840838387:
                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var89
                                                                                            )
                                                                                            != 173896482) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IOException();
                                                                                    } catch (IOException var84) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var89
                                                                                        )) {
                                                                                            case -113301151:
                                                                                                var89 = 1981418158
                                                                                                    ^ var89;
                                                                                                break;
                                                                                            case 217893992:
                                                                                                var89 = 1218606607
                                                                                                    ^ var89;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        == 1240431634) {
                                                                                        var89 = 76963065 ^ var89;
                                                                                        return var4;
                                                                                    }
                                                                                    break label938;
                                                                                case 835394807:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var89
                                                                                                )
                                                                                                != -269169912
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var89
                                                                                            )
                                                                                            != (497939347 ^ var89)
                                                                                    );

                                                                                    int var133 = 1756170575 ^ var89;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                case 1636092750:
                                                                            }
                                                                        }
                                                                    }
                                                                    break label843;
                                                                case 190383217:
                                                                    label784:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)) {
                                                                            case 190383213:
                                                                                var89 ^= 1115385298;
                                                                                break label784;
                                                                            case 273448594:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var89
                                                                                            )
                                                                                            != 489910194
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        != (2072935021 ^ var89)
                                                                                );

                                                                                int var127 = 1749597851 ^ var89;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            case 522079728:
                                                                                break label784;
                                                                            case 872786044:
                                                                        }
                                                                    }

                                                                    BlockingManager var23 = this;
                                                                    byte var63 = (byte)(1687733103 ^ var89);
                                                                    var23.f797 = (var63 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != 616962939) {
                                                                        break label847;
                                                                    }

                                                                    var89 ^= 1867538818;
                                                                    BlockingManager var24 = this;
                                                                    byte var64 = (byte)((par1) ? 1 : 0);
                                                                    var24.f796 = (var64 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != 1581586280) {
                                                                        break label852;
                                                                    }

                                                                    var89 = 355950381 ^ var89;
                                                                    byte var25 = (byte)((PlayerUtils.isUsingItem()) ? 1 : 0);
                                                                    if (var25 == (520093120 ^ var89)) {
                                                                        var89 = m602(var89, 1398034107);
                                                                        return var4;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != -134222336) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    != -134222336
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                != (1324074375 ^ var89)
                                                                        );

                                                                        int var128 = 165771698 ^ var89;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    var89 = 196169770 ^ var89;
                                                                    BlockingManager var26 = this;
                                                                    byte var27 = (byte)((var26.isPlayerBlocking()) ? 1 : 0);
                                                                    if (var27 != (357477866 ^ var89)) {
                                                                        var89 = m602(var89, 1491410577);
                                                                        return var4;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != -1435144368) {
                                                                        break label847;
                                                                    }

                                                                    var89 = 1942997738 ^ var89;
                                                                    byte var28 = var5;
                                                                    if (var28 != (1719756544 ^ var89)) {
                                                                        var89 = 724227195 ^ var89;
                                                                        return var4;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        != 873150467) {
                                                                        break label928;
                                                                    }

                                                                    var89 = 2014843022 ^ var89;
                                                                    byte var29 = var6;
                                                                    if (var29 != (513374094 ^ var89)) {
                                                                        var89 = m602(var89, 1395836149);
                                                                        return var4;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == -187974544) {
                                                                        var89 = 23089959 ^ var89;
                                                                        BlockingManager.PreResult var30 = var4;
                                                                        byte var65 = (byte)(536421544 ^ var89);
                                                                        var30.swap = (var65 != 0);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            != -3594936) {
                                                                            break label938;
                                                                        }

                                                                        label698:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var89
                                                                            )) {
                                                                                case 234006782:
                                                                                    var89 ^= 149135263;
                                                                                case 992701779:
                                                                                    break label698;
                                                                                case 1591342454:
                                                                                default:
                                                                                    break label938;
                                                                                case 1789061310:
                                                                            }
                                                                        }

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)
                                                                                != 214162850) {
                                                                                throw null;
                                                                            }

                                                                            throw new IOException();
                                                                        } catch (IOException var83) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var89
                                                                            )) {
                                                                                case -1193944656:
                                                                                    var89 = 1546725646 ^ var89;
                                                                                    break;
                                                                                case -25838871:
                                                                                    var89 = 1961174373 ^ var89;
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == 1499238850) {
                                                                            var89 = 109060419 ^ var89;
                                                                            return var4;
                                                                        }
                                                                        break label852;
                                                                    }
                                                                    break label877;
                                                                default:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var89)) {
                                                                            case 190383213:
                                                                                var89 = 1799888326 ^ var89;
                                                                                return var4;
                                                                            case 1203124058:
                                                                            default:
                                                                                break label877;
                                                                            case 1501710535:
                                                                                break;
                                                                            case 1606809863:
                                                                                return var4;
                                                                        }
                                                                    }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1943446672
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                == (277257159 ^ var89)) {
                                                                int var151 = 1304000338 ^ var89;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == 1803151571
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == (400476862 ^ var89)) {
                                                                    var151 = 324651209 ^ var89;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == -1267824
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == (1894245673 ^ var89)) {
                                                                        var151 = 2059349787 ^ var89;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                == -1480396565
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                == (1965163798 ^ var89)) {
                                                                            var151 = 958490836 ^ var89;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1435518053) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                            == (949498481 ^ var89)) {
                                                            int var176 = 1690342575 ^ var89;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 1834851290
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                    == (1466259933 ^ var89)) {
                                                                var176 = 907022141 ^ var89;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == 217893992
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                        == (1526362448 ^ var89)) {
                                                                    var176 = 1311471663 ^ var89;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == -633940296
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                            == (1010195965 ^ var89)) {
                                                                        var176 = 580746905 ^ var89;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                == -187974544
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                == (213831372 ^ var89)) {
                                                                            var176 = 369627104 ^ var89;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                                    == -549060527
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var89
                                                                                    )
                                                                                    == (514615766 ^ var89)) {
                                                                                var176 = 1664361669 ^ var89;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        == -758027871
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var89
                                                                                        )
                                                                                        == (1455535999 ^ var89)) {
                                                                                    var176 = 558652062 ^ var89;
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
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1835087120) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                        == (1191201910 ^ var89)) {
                                                        int var167 = 1508649869 ^ var89;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1855335095
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                                == (2039732363 ^ var89)) {
                                                            var167 = 1917998727 ^ var89;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 532626145) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1823092218 ^ var89)) {
                                                    int var169 = 6713599 ^ var89;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -2096448080
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89)
                                                            == (5088463 ^ var89)) {
                                                        var169 = 974781569 ^ var89;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 1786103675) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (307623715 ^ var89)) {
                                                int var171 = 1288229075 ^ var89;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 593812290
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1616032273 ^ var89)
                                                    )
                                                 {
                                                    var171 = 862901524 ^ var89;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1435144368) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1487584727 ^ var89)) {
                                            int var164 = 287287508 ^ var89;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 616962939
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1517587621 ^ var89)) {
                                                var164 = 317233947 ^ var89;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1272658166
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (425563341 ^ var89)) {
                                                    var164 = 738631024 ^ var89;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -707732672) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (848059302 ^ var89)) {
                                        int var159 = 1215529955 ^ var89;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -795443365
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1623188882 ^ var89)) {
                                            var159 = 369250113 ^ var89;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 210293817
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1447676545 ^ var89)) {
                                                var159 = 1836717870 ^ var89;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1865528197
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (350583176 ^ var89)) {
                                                    var159 = 1698041422 ^ var89;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -263122477) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (322223535 ^ var89)) {
                                    int var155 = 736176740 ^ var89;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 1388818315
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1647828703 ^ var89)) {
                                        var155 = 1364919970 ^ var89;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1770755773
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (196981638 ^ var89)) {
                                            var155 = 2127866748 ^ var89;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 995635112
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (651380141 ^ var89)) {
                                                var155 = 1546571523 ^ var89;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 445667121) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != (422564354 ^ var89));

                        int var142 = 1766344033 ^ var89;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 873150467) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1483463699 ^ var89)) {
                            int var137 = 966667753 ^ var89;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -878599968
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1140892951 ^ var89)) {
                                var137 = 2001366685 ^ var89;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -1416653047
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1627768431 ^ var89)) {
                                    var137 = 1696409691 ^ var89;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -488386672
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (642890165 ^ var89)) {
                                        var137 = 852430590 ^ var89;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 1499238850) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1127532715 ^ var89)) {
                        int var129 = 426435240 ^ var89;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 1400700217
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (444867566 ^ var89)) {
                            var129 = 489355402 ^ var89;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -204898558
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1313985019 ^ var89)) {
                                var129 = 435132120 ^ var89;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == 1581586280
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (23151981 ^ var89)) {
                                    var129 = 1257685148 ^ var89;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != 1240431634) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1423689903 ^ var89)) {
                    int var134 = 299889312 ^ var89;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == -3594936
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) == (1424695337 ^ var89)) {
                        var134 = 578690170 ^ var89;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != -1931486861) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var89) != (745030171 ^ var89));

        int var126 = 820368215 ^ var89;
        throw new IOException("double");
    }

    public void runPost(BlockingManager.PreResult par0, boolean par1, EntityLivingBase par2, float par3, float par4) {
        int var19;
        label104: {
            var19 = 1654113981 ^ 79973207 ^ 1969727190;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1717478944) {
                var19 = 1243710673 ^ var19;
                BlockingManager.PreResult var6 = par0;
                byte var10 = (byte)((var6.swap) ? 1 : 0);
                if (var10 == (1494593517 ^ var19)) {
                    var19 = m602(var19, 2021322414);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -928153750) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1055858072) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (693256526 ^ var19)) {
                            int var30 = 1232532646 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -928153750
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1366590435 ^ var19)) {
                                var30 = 1703684700 ^ var19;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var19 = 1733932185 ^ var19;
                byte var11 = (byte)((par1) ? 1 : 0);
                if (var11 != (1045175156 ^ var19)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -228533343) {
                        break label104;
                    }

                    var19 ^= 443590404;
                    BlockingManager var12 = this;
                    EntityLivingBase var7 = par2;
                    float var8 = par3;
                    float var9 = par4;
                    var12.m596(var7, var8, var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 568714113) {
                        break label104;
                    }

                    var19 = m602(var19, 601972675);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19) != 123732650) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var17) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                            case -2014418928:
                                var19 = 177568013 ^ var19;
                                break;
                            case 1055858072:
                                var19 = m602(var19, 498423740);
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -750411656) {
                        var19 = 990377292 ^ var19;
                        return;
                    }
                } else {
                    var19 = m602(var19, 1956478710);
                    BlockingManager var13 = this;
                    var13.m595();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1451961362) {
                        var19 = 1807623361 ^ var19;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1717478944) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (345272069 ^ var19)) {
                    int var27 = 183555928 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -750411656
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (330259886 ^ var19)) {
                        var27 = 1417682248 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1451961362
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (591147312 ^ var19)) {
                            var27 = 145552949 ^ var19;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -228533343) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1125713605 ^ var19)) {
                int var10000 = 2063869538 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 568714113
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1079212398 ^ var19)) {
                    var10000 = 993115814 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -2014418928
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1482945019 ^ var19)) {
                        var10000 = 1661570778 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 192547353
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1363386852 ^ var19)) {
                            var10000 = 2095548506 ^ var19;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    static {
        f801[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f801[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f801[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f801[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f801[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f801[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f801[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f801[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f801[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f801[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f801[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f801[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f801[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f801[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f801[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f801[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f801[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f801[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f801[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 1172655256 ^ 2061296349 ^ Integer.parseInt("1353560612");
        int var3 = new Random(5629660563802534568L).nextInt();
        f798 = -431225297 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2090918667) {
            var6 = 1081808602 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f794 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 2090918667) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1007630032 ^ var6)) {
                    int var10000 = 1675686490 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2138592729
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2049666551 ^ var6)) {
                        var10000 = 1731103413 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String kprhpgczmp(byte[] par0, int par1) {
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
            byte[] var27 = f800;
            int var31 = var7;
            byte[] var34 = f800;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m598() {
        return new byte[]{
            46,
            6,
            119,
            106,
            26,
            15,
            110,
            102,
            3,
            25,
            109,
            39,
            44,
            9,
            84,
            104,
            28,
            45,
            5,
            54,
            68,
            74,
            26,
            86,
            93,
            39,
            43,
            39,
            5,
            34
        };
    }

    private static byte[] m599() {
        return new byte[]{-31, -53, 67, 24, 47, 90, 93, 53, 58, 77};
    }

    private static byte[] m600() {
        return new byte[]{-31, -52, 79, 17, 42, 80, 94, 60, 50, 74};
    }

    private static byte[] m601() {
        return new byte[]{-27, -54, 68, 5, 41, 87, 87, 60, 54, 69, 94, 120, 21, 86, 109, 48};
    }

    private static int m602(int par0, int par1) {
        return par1 ^ par0;
    }

    public static final class PreResult {
        public boolean swap;
        private static int f2535;
        private transient int f2536;
        private static String[] f2537 = new String[15];

        public PreResult() {
        super();
            int var4 = 1452074282 ^ 709293567;
            
            
            var4 = 1761000784 ^ var4;
            var4 = 1821712569 ^ 1930449455 ^ Integer.parseInt("196730643");
            this.f2536 = 1456278454 ^ f2535;
            var4 = m2628(var4, 1741460928);
        }

        static {
            f2537[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
            f2537[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
            f2537[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
            f2537[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
            f2537[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
            f2537[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
            f2537[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
            f2537[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
            f2537[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
            f2537[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
            f2537[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
            f2537[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
            f2537[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
            f2537[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
            f2537[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
            int var3 = new Random(8173032692746912465L).nextInt();
            f2535 = -742482259 ^ var3;
        }

        private static int m2628(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
