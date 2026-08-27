package dev.tenacity.utils.player;

import dev.tenacity.commands.impl.FriendCommand;
import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TeamUtils {
    private static final Minecraft f1797;
    private static int f1798;
    private transient int f1799;
    private static String[] f1800 = new String[17];

    public TeamUtils() {
        super();
        int var4 = 1380395056 ^ 419649594;
        
        
        var4 = 2060147032 ^ var4;
        var4 = 1227269230 ^ 864768976 ^ Integer.parseInt("1260576492");
        this.f1799 = 984699342 ^ f1798;
        var4 = m1609(var4, 1311891597);
    }

    public static boolean isEntityLoaded(Entity par0) {
        int var12 = 799154202 ^ 1451830017 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1270504542) {
            var12 ^= 1631825507;
            Entity var1 = par0;
            if (var1 == null) {
                var12 = m1609(var12, 1927089723);
                return (((byte)(1159074860 ^ var12)) != 0);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1101475655) {
                var12 ^= 511200985;
                Minecraft var3 = f1797;
                WorldClient var4 = var3.theWorld;
                if (var4 != null) {
                    var12 = 1277210438 ^ var12;
                    Minecraft var5 = f1797;
                    WorldClient var6 = var5.theWorld;
                    List var7 = var6.loadedEntityList;
                    Entity var2 = par0;
                    return var7.contains(var2);
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1301980785) {
                    var12 = 1822769378 ^ var12;
                    return (((byte)(1159074860 ^ var12)) != 0);
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 682664290) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1279029491 ^ var12)) {
                int var10000 = 567680341 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 748674115
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1907723324 ^ var12)) {
                    var10000 = 1831413341 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1101475655
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (409433225 ^ var12)) {
                        var10000 = 1505678017 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1301980785
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1692930654 ^ var12)) {
                            var10000 = 1010921314 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1270504542
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1206724692 ^ var12)) {
                                var10000 = 1553702574 ^ var12;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static List<Entity> getLoadedEntitiesSorted() {
        int var11 = 595673329 ^ 384116716 ^ 799260527;
        var11 = 1726607068 ^ var11;
        Minecraft var0 = f1797;
        WorldClient var2 = var0.theWorld;
        List var3 = var2.loadedEntityList;
        Stream var4 = var3.stream();
        Comparator var1 = (par0, par1) -> {
            int var52 = 510155906 ^ 1801219831 ^ 799260527;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -725849902) {
                var52 = 1553833811 ^ var52;
                Minecraft var2x = f1797;
                RenderManager var12x = var2x.getRenderManager();
                Entity var3x = par0;
                double var31 = var3x.posX;
                Entity var6x = par0;
                double var41 = var6x.posY;
                Entity var7x = par0;
                double var46 = var7x.posZ;
                double var13x = var12x.getDistanceToCamera(var31, var41, var46);
                double var8x = var13x;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 810586696) {
                    var52 ^= 1676824299;
                    Minecraft var15x = f1797;
                    RenderManager var16x = var15x.getRenderManager();
                    Entity var33 = par1;
                    double var34 = var33.posX;
                    Entity var43 = par1;
                    double var44 = var43.posY;
                    Entity var48 = par1;
                    double var49 = var48.posZ;
                    double var17 = var16x.getDistanceToCamera(var34, var44, var49);
                    double var10 = var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 801301779) {
                        var52 = 1465126764 ^ var52;
                        double var19 = var8x;
                        double var4x = var10;
                        double var65;
                        int var21 = (var65 = var19 - var4x) == 0.0 ? 0 : (var65 < 0.0 ? -1 : 1);
                        if (var21 < (850154446 ^ var52)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1788699023) {
                                var52 = 2038595806 ^ var52;
                                return (byte)(1261359889 ^ var52);
                            }
                        } else {
                            var52 = m1609(var52, 1014139274);
                            double var22 = var8x;
                            double var39 = var10;
                            double var66;
                            int var24 = (var66 = var22 - var39) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                            if (var24 <= (249485892 ^ var52)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                        case 214943805:
                                            var52 = 1461144605 ^ var52;
                                        case 1398150185:
                                            Entity var26 = par0;
                                            UUID var27 = var26.getUniqueID();
                                            String var28 = var27.toString();
                                            Entity var36 = par1;
                                            UUID var37 = var36.getUniqueID();
                                            String var38 = var37.toString();
                                            return var28.compareTo(var38);
                                        case 797025968:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -833834294) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1200191334 ^ var52));

                                            int var64 = 992230680 ^ var52;
                                            throw new IllegalAccessException("double");
                                        case 935258385:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1995887136) {
                                var52 = 8078670 ^ var52;
                                return (byte)(-245735179 ^ var52);
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1995887136) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1995281534 ^ var52)) {
                                int var62 = 242403135 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1788699023
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1854590274 ^ var52)) {
                                    var62 = 1019829131 ^ var52;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 810586696) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1436387919 ^ var52)) {
                        int var59 = 1534857070 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 801301779
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1068970781 ^ var52)) {
                            var59 = 580242478 ^ var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1500944514
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1393895823 ^ var52)) {
                                var59 = 1188335161 ^ var52;
                                throw new IOException();
                            }
                        }
                    }
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -725849902) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1208626129 ^ var52)) {
                        int var10000x = 200862594 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1965881424
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1419062030 ^ var52)) {
                            var10000x = 1834638633 ^ var52;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        };
        Stream var5 = var4.sorted(var1);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -512641677) {
            var11 = 906198608 ^ var11;
            Collector var8 = Collectors.toList();
            Object var6 = var5.collect(var8);
            List var7 = (List)var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1365919730) {
                var11 = 840863635 ^ var11;
                return var7;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1365919730) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1826136149 ^ var11));

            int var16 = 2115392762 ^ var11;
            throw new IllegalAccessException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -512641677) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1108178724 ^ var11)) {
                    int var10000 = 1460776701 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1046594709
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1133727764 ^ var11)) {
                        var10000 = 1792413791 ^ var11;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static float getHealthScore(EntityLivingBase par0) {
        float var2;
        float var7;
        float var10;
        label124: {
            int var14;
            label135: {
                var14 = 1875635900 ^ 1400777374 ^ 799260527;
                label113:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1733043608) {
                    var14 = 1615219712 ^ var14;
                    EntityLivingBase var1 = par0;
                    int var5 = var1.getTotalArmorValue();
                    int var4 = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1702774165) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1702774165) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1708560198 ^ var14)) {
                                int var24 = 1542568741 ^ var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 170322393
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (550997543 ^ var14)) {
                                    var24 = 1293213610 ^ var14;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var14 = 1000569098 ^ var14;
                    EntityLivingBase var6 = par0;
                    var7 = var6.getHealth();
                    var2 = 20.0F;
                    int var3 = var4;
                    if (var3 != (1223904839 ^ var14)) {
                        label107:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                case 211502650:
                                    break label107;
                                case 223817562:
                                    var14 ^= 34850416;
                                    break label107;
                                case 1901765692:
                                default:
                                    break label135;
                                case 2011308594:
                            }
                        }

                        int var11 = var4;
                        var10 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1459896762) {
                            var14 = 1805931788 ^ var14;
                            break label124;
                        }
                        break label135;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1201304122) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1201304122) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (858548362 ^ var14));

                        int var19 = 834054100 ^ var14;
                        throw new IllegalAccessException("double");
                    }

                    var14 ^= 1381529511;
                    var10 = 1.0F;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -715534592) {
                        break label135;
                    }

                    label120:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                            case 31910153:
                                break label120;
                            case 61594249:
                                var14 ^= 582785167;
                                break label120;
                            case 1413352263:
                            default:
                                break label113;
                            case 1763383382:
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 212725968) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var15) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                            case -1061352583:
                                var14 = m1609(var14, 202178438);
                                break;
                            case 2040335041:
                                var14 ^= 455671729;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1596262583) {
                        var14 = m1609(var14, 358581202);
                        break label124;
                    }
                    break label135;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1733043608) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1283334797 ^ var14));

                int var10000 = 1104077222 ^ var14;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1596262583) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (215036256 ^ var14)) {
                    int var20 = 375854006 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -715534592
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1967914250 ^ var14)) {
                        var20 = 384762874 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1459896762
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1909947690 ^ var14)) {
                            var20 = 2125642454 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2040335041
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (888353843 ^ var14)) {
                                var20 = 583598462 ^ var14;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        float var9 = var2 / var10;
        return var7 * var9;
    }

    public static Color getTeamColor(EntityPlayer par0, float par1) {
        int var48 = 1857498109 ^ 1442895492 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1197338448) {
            var48 = 1798214968 ^ var48;
            byte var2 = (byte)(2084230958 ^ var48);
            int var8 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -506021517) {
                label78: {
                    var48 = 560674103 ^ var48;
                    EntityPlayer var11 = par0;
                    Team var12 = var11.getTeam();
                    ScorePlayerTeam var13 = (ScorePlayerTeam)var12;
                    ScorePlayerTeam var9 = var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -359722806) {
                        var48 = 1054724284 ^ var48;
                        ScorePlayerTeam var14 = var9;
                        if (var14 == null) {
                            var48 = m1609(var48, 2084455866);
                            break label78;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 476157227) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 476157227) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (403730935 ^ var48)) {
                                    int var59 = 716506126 ^ var48;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -40650504
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (786416932 ^ var48)) {
                                        var59 = 992953713 ^ var48;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var48 = 1937801828 ^ var48;
                        ScorePlayerTeam var15 = var9;
                        String var16 = var15.getColorPrefix();
                        String var17 = IFontRenderer.getFormatFromString(var16);
                        String var10 = var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -2140830200) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -2140830200) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1277279995 ^ var48));

                            int var58 = 1712162434 ^ var48;
                            throw new IllegalAccessException("double");
                        }

                        var48 = 995403108 ^ var48;
                        String var18 = var10;
                        int var19 = var18.length();
                        byte var3 = (byte)(727192999 ^ var48);
                        if (var19 < var3) {
                            var48 = m1609(var48, 887775930);
                            break label78;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1522576681) {
                            var48 ^= 956812191;
                            Minecraft var20 = f1797;
                            IFontRenderer var21 = var20.fontRendererObj;
                            String var24 = var10;
                            byte var4 = (byte)(308272699 ^ var48);
                            char var25 = var24.charAt(var4);
                            int var22 = var21.getColorCode(var25);
                            var8 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1828785712) {
                                var48 = 233679141 ^ var48;
                                break label78;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -359722806) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (32393096 ^ var48)) {
                            int var55 = 1372334644 ^ var48;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1828785712
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1682519507 ^ var48)) {
                                var55 = 1663977771 ^ var48;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1522576681
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (906460849 ^ var48)) {
                                    var55 = 439469748 ^ var48;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                int var26 = var8;
                byte var5 = (byte)(531789583 ^ var48);
                int var27 = var26 >> var5;
                short var31 = (short)(531789792 ^ var48);
                int var28 = var27 & var31;
                float var29 = var28;
                float var32 = 255.0F;
                float var30 = var29 / var32;
                int var33 = var8;
                byte var6 = (byte)(531789591 ^ var48);
                int var34 = var33 >> var6;
                short var38 = (short)(531789792 ^ var48);
                int var35 = var34 & var38;
                float var36 = var35;
                float var39 = 255.0F;
                float var37 = var36 / var39;
                int var40 = var8;
                short var7 = (short)(531789792 ^ var48);
                int var41 = var40 & var7;
                float var42 = var41;
                float var44 = 255.0F;
                float var43 = var42 / var44;
                float var45 = par1;
                return new Color(var30, var37, var43, var45);
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -506021517) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1564340142 ^ var48));

                int var54 = 647028394 ^ var48;
                throw new RuntimeException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1197338448) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (901076043 ^ var48));

            int var10000 = 235225955 ^ var48;
            throw new RuntimeException("double");
        }
    }

    private static char m1602(String par0) {
        int var26 = 2036738846 ^ 1676274654 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1453064839) {
            var26 = 617504011 ^ var26;
            byte var1 = (byte)(300032676 ^ var26);
            int var4 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1894705888) {
                var26 = 940514486 ^ var26;

                while (true) {
                    int var6 = var4;
                    String var2 = par0;
                    int var16 = var2.length();
                    byte var3 = (byte)(703413779 ^ var26);
                    int var17 = var16 - var3;
                    if (var6 >= var17) {
                        var26 = 649810722 ^ var26;
                        byte var7 = (byte)(257322288 ^ var26);
                        return (char)var7;
                    }

                    label155: {
                        label121:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1332342929) {
                            var26 ^= 1033203992;
                            String var8 = par0;
                            int var18 = var4;
                            char var9 = var8.charAt(var18);
                            short var19 = (short)(343429037 ^ var26);
                            if (var9 == var19) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1547536304) {
                                    break label155;
                                }

                                var26 ^= 508170980;
                                String var10 = par0;
                                int var20 = var4;
                                byte var23 = (byte)(171073007 ^ var26);
                                int var21 = var20 + var23;
                                char var11 = var10.charAt(var21);
                                char var12 = Character.toLowerCase(var11);
                                char var5 = var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1368584048) {
                                    break label155;
                                }

                                var26 ^= 1282828350;
                                String var13 = rpidpwsabm(m1606(), m1605(), var26);
                                char var22 = var5;
                                int var14 = var13.indexOf(var22);
                                if (var14 >= (1178875344 ^ var26)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 841068162) {
                                        var26 = 964770286 ^ var26;
                                        return var5;
                                    }
                                    break label121;
                                }

                                var26 = m1609(var26, 1733903807);
                            } else {
                                var26 = m1609(var26, 895827813);
                            }

                            var4 += 555577454 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 149652345) {
                                break label155;
                            }

                            label128:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                    case 2697418:
                                        var26 ^= 425992836;
                                        break label128;
                                    case 65758835:
                                        break;
                                    case 1270925802:
                                    default:
                                        break label121;
                                    case 1710937415:
                                        break label128;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 225126622) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var27) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                    case -1010133159:
                                        var26 = 687213537 ^ var26;
                                        break;
                                    case 682062864:
                                        var26 = 362526600 ^ var26;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2072328112) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2072328112) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (101059238 ^ var26));

                                    int var37 = 892706185 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                var26 = m1609(var26, 962750232);
                                continue;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1332342929) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1066000310 ^ var26)) {
                                int var34 = 620573702 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 682062864
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1184798709 ^ var26)) {
                                    var34 = 1832546948 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 841068162
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (446366940 ^ var26)) {
                                        var34 = 836167510 ^ var26;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1368584048) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1503088453 ^ var26)) {
                            int var38 = 2050647019 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2058578304
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (965103875 ^ var26)) {
                                var38 = 1110791029 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 149652345
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (133227000 ^ var26)) {
                                    var38 = 1127538513 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1547536304
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (670836535 ^ var26)) {
                                        var38 = 27257914 ^ var26;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1894705888) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (24931035 ^ var26));

                int var33 = 39867369 ^ var26;
                throw new IOException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1453064839) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1375838380 ^ var26));

            int var10000 = 776253646 ^ var26;
            throw new RuntimeException("double");
        }
    }

    private static boolean m1603(String par0, String par1) {
        int var26 = 226123030 ^ 1979560335 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1188913230) {
            label147: {
                var26 = 1352040610 ^ var26;
                String var2 = par0;
                String var3 = rpidpwsabm(m1607(), m1605(), var26);
                String[] var7 = var2.split(var3);
                String[] var5 = var7;
                label146:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1033280160) {
                    var26 ^= 1882284293;
                    String var8 = par1;
                    String var18 = rpidpwsabm(m1608(), m1605(), var26);
                    String[] var9 = var8.split(var18);
                    String[] var6 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1138912629) {
                        break label147;
                    }

                    var26 ^= 509854941;
                    String[] var10 = var5;
                    int var11 = var10.length;
                    byte var19 = (byte)(1776318093 ^ var26);
                    if (var11 > var19) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1325642851) {
                            break label146;
                        }

                        var26 ^= 2089353471;
                        String[] var12 = var6;
                        int var13 = var12.length;
                        byte var20 = (byte)(359233138 ^ var26);
                        if (var13 > var20) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1421102184) {
                                break label147;
                            }

                            var26 ^= 981243182;
                            String[] var14 = var5;
                            byte var21 = (byte)(789963613 ^ var26);
                            String var15 = var14[var21];
                            String[] var22 = var6;
                            byte var4 = (byte)(789963613 ^ var26);
                            String var23 = var22[var4];
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2024741609) {
                                break label146;
                            }

                            var26 ^= 1224031673;
                            byte var16 = (byte)((var15.equals(var23)) ? 1 : 0);
                            if (var16 != (1742790372 ^ var26)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1057421091) {
                                    var26 ^= 145412493;
                                    byte var17 = (byte)(1867124584 ^ var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2052094795) {
                                        var26 = m1609(var26, 1966726837);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 54557929) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var27) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                                case -744583456:
                                                    var26 = 1041356531 ^ var26;
                                                    break;
                                                case 1388188483:
                                                    var26 = 1312146759 ^ var26;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 588265849) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 588265849) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1273010284 ^ var26)
                                                );

                                                int var33 = 1097183249 ^ var26;
                                                throw new IllegalAccessException("double");
                                            }

                                            var26 = m1609(var26, 1370395249);
                                            return (var17 != 0);
                                        }
                                    }
                                }
                                break label146;
                            }

                            var26 ^= 1505272940;
                        } else {
                            label140:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                    case 159137815:
                                        var26 ^= 724634875;
                                    case 165437096:
                                        break label140;
                                    case 275336402:
                                    default:
                                        break label146;
                                    case 1173478122:
                                }
                            }
                        }
                    } else {
                        label127:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                case 193964348:
                                    break label127;
                                case 220367951:
                                    var26 ^= 1471679492;
                                    break label127;
                                case 798092336:
                                default:
                                    break label147;
                                case 2017078649:
                            }
                        }
                    }

                    byte var43 = (byte)(1045985928 ^ var26);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -222047167) {
                        var26 = 1268051926 ^ var26;
                        return (var43 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1057421091) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (803403961 ^ var26)) {
                        int var34 = 982027233 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2024741609
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1992981175 ^ var26)) {
                            var34 = 738532721 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -222047167
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1693861010 ^ var26)) {
                                var34 = 1326871558 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2052094795
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (695723954 ^ var26)) {
                                    var34 = 1510891823 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1325642851
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (66920483 ^ var26)) {
                                        var34 = 1609454514 ^ var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1033280160
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1531614037 ^ var26)) {
                                            var34 = 1516916681 ^ var26;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1421102184) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1530997711 ^ var26)) {
                    int var40 = 340268705 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1138912629
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1655556897 ^ var26)) {
                        var40 = 300148524 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1388188483
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1477050604 ^ var26)) {
                            var40 = 2109839194 ^ var26;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1188913230) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1243547093 ^ var26));

            int var10000 = 474624660 ^ var26;
            throw new IOException("double");
        }
    }

    public static boolean isSameTeam(EntityPlayer par0) {
        int var109 = 1917641983 ^ 421248380 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 665270114) {
            label629: {
                label574: {
                    label601: {
                        var109 = 42941981 ^ var109;
                        EntityPlayer var1 = par0;
                        Minecraft var2 = f1797;
                        EntityPlayerSP var94 = var2.thePlayer;
                        if (var1 == var94) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 870238090) {
                                var109 = 135442031 ^ var109;
                                return (((byte)(1315534495 ^ var109)) != 0);
                            }
                        } else {
                            label600: {
                                label570: {
                                    label569: {
                                        label568: {
                                            label567: {
                                                label566: {
                                                    label565:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var109)) {
                                                            case 143634985:
                                                                var109 ^= 598784767;
                                                            case 1164132058:
                                                                Minecraft var16 = f1797;
                                                                NetHandlerPlayClient var17 = var16.getNetHandler();
                                                                if (var17 == null) {
                                                                    var109 = m1609(var109, 206979090);
                                                                    return (((byte)(1771905564 ^ var109)) != 0);
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    != 777719923) {
                                                                    break label565;
                                                                }

                                                                var109 = 1594178242 ^ var109;
                                                                Minecraft var18 = f1797;
                                                                WorldClient var19 = var18.theWorld;
                                                                if (var19 == null) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != -697121183) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    != -697121183
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                                != (567521509 ^ var109)
                                                                        );

                                                                        int var162 = 670669584 ^ var109;
                                                                        throw new IOException("double");
                                                                    }

                                                                    var109 = 1397979856 ^ var109;
                                                                    return (((byte)(1771905564 ^ var109)) != 0);
                                                                }

                                                                var109 = 724668451 ^ var109;
                                                                Object var20 = null;
                                                                ScorePlayerTeam var3 = (ScorePlayerTeam)var20;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    != -1879160968) {
                                                                    break label566;
                                                                }

                                                                var109 ^= 1426541718;
                                                                Object var21 = null;
                                                                ScorePlayerTeam var4 = (ScorePlayerTeam)var21;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    == 667165642) {
                                                                    var109 ^= 1975332371;
                                                                    Minecraft var22 = f1797;
                                                                    NetHandlerPlayClient var23 = var22.getNetHandler();
                                                                    Minecraft var95 = f1797;
                                                                    EntityPlayerSP var96 = var95.thePlayer;
                                                                    UUID var97 = var96.getUniqueID();
                                                                    NetworkPlayerInfo var24 = var23.getPlayerInfo(var97);
                                                                    NetworkPlayerInfo var5 = var24;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != -1976741039) {
                                                                        break label566;
                                                                    }

                                                                    var109 ^= 1114368993;
                                                                    NetworkPlayerInfo var25 = var5;
                                                                    if (var25 != null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -1720578981) {
                                                                            break label566;
                                                                        }

                                                                        var109 ^= 1746386892;
                                                                        NetworkPlayerInfo var26 = var5;
                                                                        ScorePlayerTeam var27 = var26.getPlayerTeam();
                                                                        var3 = var27;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -640683464) {
                                                                            break label566;
                                                                        }

                                                                        var109 = 1334080285 ^ var109;
                                                                    } else {
                                                                        var109 = 663997649 ^ var109;
                                                                    }

                                                                    Minecraft var28 = f1797;
                                                                    NetHandlerPlayClient var29 = var28.getNetHandler();
                                                                    EntityPlayer var98 = par0;
                                                                    UUID var99 = var98.getUniqueID();
                                                                    NetworkPlayerInfo var30 = var29.getPlayerInfo(var99);
                                                                    NetworkPlayerInfo var6 = var30;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != -1511232814) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    != -1625403328
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                == (158813329 ^ var109)) {
                                                                                int var153 = 882616977 ^ var109;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        == -1511232814
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        == (1071294493 ^ var109)) {
                                                                                    var153 = 1887236614 ^ var109;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var109 = 531985691 ^ var109;
                                                                    NetworkPlayerInfo var31 = var6;
                                                                    if (var31 != null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != 1481097738) {
                                                                            break label568;
                                                                        }

                                                                        var109 ^= 2141351044;
                                                                        NetworkPlayerInfo var32 = var6;
                                                                        ScorePlayerTeam var33 = var32.getPlayerTeam();
                                                                        var4 = var33;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -1521179095) {
                                                                            break label565;
                                                                        }

                                                                        var109 ^= 757646897;
                                                                    } else {
                                                                        var109 ^= 1384819381;
                                                                    }

                                                                    ScorePlayerTeam var34 = var3;
                                                                    if (var34 == null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -871196768) {
                                                                            break label569;
                                                                        }

                                                                        var109 ^= 788706369;
                                                                        Minecraft var35 = f1797;
                                                                        EntityPlayerSP var36 = var35.thePlayer;
                                                                        Team var37 = var36.getTeam();
                                                                        byte var38 = (byte)((var37 instanceof ScorePlayerTeam) ? 1 : 0);
                                                                        if (var38 != (914417333 ^ var109)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != -1274595927) {
                                                                                break label601;
                                                                            }

                                                                            var109 ^= 1604556379;
                                                                            Minecraft var39 = f1797;
                                                                            EntityPlayerSP var40 = var39.thePlayer;
                                                                            Team var41 = var40.getTeam();
                                                                            ScorePlayerTeam var42 = (ScorePlayerTeam)var41;
                                                                            var3 = var42;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != 1226540915) {
                                                                                break label566;
                                                                            }

                                                                            var109 ^= 358367852;
                                                                        } else {
                                                                            var109 = m1609(var109, 1258279991);
                                                                        }
                                                                    } else {
                                                                        var109 ^= 1711104118;
                                                                    }

                                                                    ScorePlayerTeam var43 = var4;
                                                                    if (var43 == null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -470182893) {
                                                                            break label567;
                                                                        }

                                                                        var109 ^= 10016898;
                                                                        EntityPlayer var44 = par0;
                                                                        Team var45 = var44.getTeam();
                                                                        byte var46 = (byte)((var45 instanceof ScorePlayerTeam) ? 1 : 0);
                                                                        if (var46 != (2095573504 ^ var109)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != -415281149) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var109
                                                                                            )
                                                                                            != -415281149
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        != (854415624 ^ var109)
                                                                                );

                                                                                int var127 = 2044876174 ^ var109;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var109 ^= 417061042;
                                                                            EntityPlayer var47 = par0;
                                                                            Team var48 = var47.getTeam();
                                                                            ScorePlayerTeam var49 = (ScorePlayerTeam)var48;
                                                                            var4 = var49;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != 568432019) {
                                                                                break label629;
                                                                            }

                                                                            var109 ^= 1865861221;
                                                                        } else {
                                                                            label544:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var109
                                                                                )) {
                                                                                    case 33630599:
                                                                                        var109 ^= 2012025047;
                                                                                    case 821760088:
                                                                                        break label544;
                                                                                    case 1189313702:
                                                                                    default:
                                                                                        break label567;
                                                                                    case 2122179952:
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        var109 = m1609(var109, 2004207701);
                                                                    }

                                                                    ScorePlayerTeam var50 = var3;
                                                                    if (var50 != null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != 1482151608) {
                                                                            break label568;
                                                                        }

                                                                        var109 ^= 662258952;
                                                                        ScorePlayerTeam var51 = var4;
                                                                        if (var51 != null) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != 1671298809) {
                                                                                break label570;
                                                                            }

                                                                            var109 ^= 55831230;
                                                                            ScorePlayerTeam var81 = var3;
                                                                            ScorePlayerTeam var102 = var4;
                                                                            byte var82 = (byte)((var81.isSameTeam(var102)) ? 1 : 0);
                                                                            if (var82 == (790648161 ^ var109)) {
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var109
                                                                                    )) {
                                                                                        case 189696587:
                                                                                            var109 ^= 296333488;
                                                                                        case 388151567:
                                                                                            ScorePlayerTeam var83 = var3;
                                                                                            String var84 = var83.getRegisteredName();
                                                                                            ScorePlayerTeam var103 = var4;
                                                                                            String var104 = var103.getRegisteredName();
                                                                                            byte var85 = (byte)((var84.equals(
                                                                                                var104
                                                                                            )) ? 1 : 0);


                                                                                            if (var85
                                                                                                == (1049224657 ^ var109)
                                                                                                )
                                                                                             {
                                                                                                var109 = 2084660593
                                                                                                    ^ var109;
                                                                                                ScorePlayerTeam var86 = var3;
                                                                                                String var87 = var86.getColorPrefix();
                                                                                                ScorePlayerTeam var105 = var4;
                                                                                                String var106 = var105.getColorPrefix();
                                                                                                byte var88 = (byte)((var87.equals(
                                                                                                    var106
                                                                                                )) ? 1 : 0);


                                                                                                if (var88
                                                                                                    != (
                                                                                                        1120436384
                                                                                                            ^ var109
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var109
                                                                                                        )
                                                                                                        == 373556482) {
                                                                                                        var109 = 460748806
                                                                                                            ^ var109;
                                                                                                        return (((byte)(
                                                                                                            1505687719
                                                                                                                ^ var109
                                                                                                        )) != 0);



                                                                                                    }

                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var109
                                                                                                                )
                                                                                                                != 62111665
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var109
                                                                                                            )
                                                                                                            == (
                                                                                                                996695867
                                                                                                                    ^ var109
                                                                                                            )) {
                                                                                                            int var129 = 1393081879
                                                                                                                ^ var109;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var109
                                                                                                                    )
                                                                                                                    == 373556482
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var109
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        444608467
                                                                                                                            ^ var109
                                                                                                                    )) {
                                                                                                                var129 = 1234015045
                                                                                                                    ^ var109;
                                                                                                                throw new IllegalAccessException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var109
                                                                                                    )) {
                                                                                                        case 23346174:
                                                                                                            var109 ^= 885966056;
                                                                                                            return (((byte)(
                                                                                                                1980122184
                                                                                                                    ^ var109
                                                                                                            )) != 0);



                                                                                                        case 557836008:
                                                                                                            break;
                                                                                                        case 1131330736:
                                                                                                        default:
                                                                                                            break label574;
                                                                                                        case 1820892925:
                                                                                                            return (((byte)(
                                                                                                                1980122184
                                                                                                                    ^ var109
                                                                                                            )) != 0);



                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var109
                                                                                                )
                                                                                                == -196137335) {
                                                                                                var109 = 1449502478
                                                                                                    ^ var109;
                                                                                                return (((byte)(
                                                                                                    1760314078 ^ var109
                                                                                                )) != 0);


                                                                                            }
                                                                                            break label601;
                                                                                        case 932947511:
                                                                                            break;
                                                                                        case 1341512017:
                                                                                        default:
                                                                                            break label601;
                                                                                    }
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                == 2030217993) {
                                                                                var109 = 257303191 ^ var109;
                                                                                return (((byte)(
                                                                                    544634871 ^ var109
                                                                                )) != 0);


                                                                            }
                                                                            break label569;
                                                                        }

                                                                        label529:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var109
                                                                            )) {
                                                                                case 102789043:
                                                                                    var109 ^= 1108375103;
                                                                                    break label529;
                                                                                case 763730529:
                                                                                default:
                                                                                    break label629;
                                                                                case 1231860216:
                                                                                    break label529;
                                                                                case 2074930169:
                                                                            }
                                                                        }
                                                                    } else {
                                                                        label536:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var109
                                                                            )) {
                                                                                case 90524938:
                                                                                    var109 ^= 1701393207;
                                                                                    break label536;
                                                                                case 1296259932:
                                                                                default:
                                                                                    break label566;
                                                                                case 1970288587:
                                                                                    break;
                                                                                case 2079335375:
                                                                                    break label536;
                                                                            }
                                                                        }
                                                                    }

                                                                    Minecraft var52 = f1797;
                                                                    EntityPlayerSP var53 = var52.thePlayer;
                                                                    IChatComponent var54 = var53.getDisplayName();
                                                                    IChatComponent var7 = var54;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != 1931366147) {
                                                                        break label566;
                                                                    }

                                                                    var109 ^= 1897032761;
                                                                    EntityPlayer var55 = par0;
                                                                    IChatComponent var56 = var55.getDisplayName();
                                                                    IChatComponent var8 = var56;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != -74633528) {
                                                                        break label567;
                                                                    }

                                                                    var109 ^= 1360913230;
                                                                    IChatComponent var57 = var7;
                                                                    if (var57 == null) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var109
                                                                            )) {
                                                                                case 133269160:
                                                                                    var109 ^= 2129958599;
                                                                                    return (((byte)(
                                                                                        815321168 ^ var109
                                                                                    )) != 0);


                                                                                case 318091139:
                                                                                default:
                                                                                    break label568;
                                                                                case 688594874:
                                                                                    break;
                                                                                case 1307628041:
                                                                                    return (((byte)(
                                                                                        815321168 ^ var109
                                                                                    )) != 0);


                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != 1935815866) {
                                                                        break label569;
                                                                    }

                                                                    var109 ^= 288969449;
                                                                    IChatComponent var58 = var8;
                                                                    if (var58 == null) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var109
                                                                            )) {
                                                                                case 146049249:
                                                                                    var109 ^= 1875756078;
                                                                                    return (((byte)(
                                                                                        815321168 ^ var109
                                                                                    )) != 0);


                                                                                case 197969794:
                                                                                    break;
                                                                                case 704094784:
                                                                                    return (((byte)(
                                                                                        815321168 ^ var109
                                                                                    )) != 0);


                                                                                case 1217899920:
                                                                                default:
                                                                                    break label570;
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != -89611278) {
                                                                        break label600;
                                                                    }

                                                                    var109 ^= 1557856800;
                                                                    IChatComponent var59 = var7;
                                                                    String var60 = var59.getFormattedText();
                                                                    String var9 = var60;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != 477147888) {
                                                                        break label601;
                                                                    }

                                                                    var109 ^= 253908983;
                                                                    IChatComponent var61 = var8;
                                                                    String var62 = var61.getFormattedText();
                                                                    String var10 = var62;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != 1700924744) {
                                                                        break label570;
                                                                    }

                                                                    var109 ^= 248095374;
                                                                    String var63 = var9;
                                                                    if (var63 == null) {
                                                                        var109 = m1609(var109, 855454583);
                                                                        return (((byte)(815321168 ^ var109)) != 0);
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        == 321853752) {
                                                                        var109 ^= 1888772677;
                                                                        String var64 = var10;
                                                                        if (var64 == null) {
                                                                            var109 = m1609(var109, 1114198322);
                                                                            return (((byte)(815321168 ^ var109)) != 0);
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -1752429805) {
                                                                            break label569;
                                                                        }

                                                                        var109 ^= 2064199236;
                                                                        String var65 = var9;
                                                                        char var66 = m1602(var65);
                                                                        char var11 = var66;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != 1338341680) {
                                                                            break label569;
                                                                        }

                                                                        var109 ^= 522448899;
                                                                        String var67 = var10;
                                                                        char var68 = m1602(var67);
                                                                        char var12 = var68;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -1227163352) {
                                                                            break label600;
                                                                        }

                                                                        var109 = 1988695498 ^ var109;
                                                                        char var69 = var11;
                                                                        if (var69 != (1616005871 ^ var109)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var109
                                                                                )
                                                                                != 43145083) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var109
                                                                                            )
                                                                                            != 43145083
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        != (1528513426 ^ var109)
                                                                                );

                                                                                int var131 = 1685343005 ^ var109;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var109 = 1563148464 ^ var109;
                                                                            char var70 = var12;
                                                                            if (var70 != (1031375455 ^ var109)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    != -338930951) {
                                                                                    break label566;
                                                                                }

                                                                                var109 ^= 1496162181;
                                                                                char var71 = var11;
                                                                                char var100 = var12;
                                                                                if (var71 == var100) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        == 580955859) {
                                                                                        var109 = 1597119391 ^ var109;
                                                                                        return (((byte)(
                                                                                            996544068 ^ var109
                                                                                        )) != 0);


                                                                                    }
                                                                                    break label570;
                                                                                }

                                                                                var109 = m1609(var109, 1786780697);
                                                                            } else {
                                                                                var109 = m1609(var109, 867009436);
                                                                            }
                                                                        } else {
                                                                            var109 = 1854292780 ^ var109;
                                                                        }

                                                                        String var73 = var9;
                                                                        String var74 = StringUtils.stripControlCodes(
                                                                            var73
                                                                        );
                                                                        String var13 = var74;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != 1990217240) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var109
                                                                                        )
                                                                                        != 1990217240
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    != (2003533341 ^ var109)
                                                                            );

                                                                            int var134 = 1443440762 ^ var109;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var109 = 2046731190 ^ var109;
                                                                        String var75 = var10;
                                                                        String var76 = StringUtils.stripControlCodes(
                                                                            var75
                                                                        );
                                                                        String var14 = var76;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != -1185590357) {
                                                                            break label574;
                                                                        }

                                                                        var109 = 1138250607 ^ var109;
                                                                        String var77 = var13;
                                                                        String var101 = var14;
                                                                        byte var78 = (byte)((m1603(var77, var101)) ? 1 : 0);
                                                                        if (var78 == (888338714 ^ var109)) {
                                                                            var109 = m1609(var109, 74066250);
                                                                            return (((byte)(815321168 ^ var109)) != 0);
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            == -1483224879) {
                                                                            var109 = 655438610 ^ var109;
                                                                            return (((byte)(333695497 ^ var109)) != 0);
                                                                        }
                                                                        break label568;
                                                                    }
                                                                    break label565;
                                                                }
                                                            case 2085122239:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            != 667165642
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        != (1896332849 ^ var109)
                                                                );

                                                                int var126 = 1189241222 ^ var109;
                                                                throw new IOException("double");
                                                            case 761486915:
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 321853752) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                            == (255844455 ^ var109)) {
                                                            int var163 = 748231837 ^ var109;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 777719923
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    == (134535475 ^ var109)) {
                                                                var163 = 145006401 ^ var109;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        == -1521179095
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        == (404874269 ^ var109)) {
                                                                    var163 = 121763133 ^ var109;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -1720578981) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                        == (1791618351 ^ var109)) {
                                                        int var155 = 1821834803 ^ var109;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1879160968
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                == (987976347 ^ var109)) {
                                                            var155 = 1100740750 ^ var109;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1931366147
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    == (397900923 ^ var109)) {
                                                                var155 = 1878497436 ^ var109;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        == -338930951
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                        == (1348400486 ^ var109)) {
                                                                    var155 = 284151884 ^ var109;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            == 1226540915
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                            == (1000454244 ^ var109)) {
                                                                        var155 = 2116157087 ^ var109;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                                == -1976741039
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                                == (2119754926 ^ var109)) {
                                                                            var155 = 638841433 ^ var109;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    == -640683464
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var109
                                                                                    )
                                                                                    == (448366995 ^ var109)) {
                                                                                var155 = 997546364 ^ var109;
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
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -74633528) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (848059124 ^ var109)) {
                                                    int var151 = 616843282 ^ var109;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -470182893
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                            == (1256294413 ^ var109)) {
                                                        var151 = 1182602104 ^ var109;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1481097738) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1244345524 ^ var109)) {
                                                int var148 = 967500001 ^ var109;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1483224879
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                        == (1937444242 ^ var109)) {
                                                    var148 = 1641643188 ^ var109;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1482151608
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                            == (422477036 ^ var109)) {
                                                        var148 = 1423246805 ^ var109;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -617582039) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1167872641 ^ var109)) {
                                            int var142 = 1034439351 ^ var109;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1935815866
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (475693594 ^ var109)) {
                                                var142 = 1442821773 ^ var109;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 2030217993
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                        == (1438670581 ^ var109)) {
                                                    var142 = 444084577 ^ var109;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1752429805
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                            == (2083622423 ^ var109)) {
                                                        var142 = 188202447 ^ var109;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1338341680
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                == (1838443136 ^ var109)) {
                                                            var142 = 874093536 ^ var109;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -871196768
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                                    == (1944494825 ^ var109)) {
                                                                var142 = 25920364 ^ var109;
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
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1671298809) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1603455711 ^ var109)) {
                                        int var138 = 2080614949 ^ var109;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1700924744
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (156094539 ^ var109)) {
                                            var138 = 1451471982 ^ var109;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 580955859
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1484500500 ^ var109)) {
                                                var138 = 391759022 ^ var109;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1197610747
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109)
                                                        == (462911614 ^ var109)) {
                                                    var138 = 977748065 ^ var109;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -1227163352) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (960562661 ^ var109)) {
                                int var166 = 1527435083 ^ var109;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -89611278
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (619111648 ^ var109)) {
                                    var166 = 1818911462 ^ var109;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 870238090
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (833254336 ^ var109)) {
                                        var166 = 1392550917 ^ var109;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -196137335) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1902551645 ^ var109)) {
                            int var135 = 1414451786 ^ var109;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1274595927
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (578446939 ^ var109)) {
                                var135 = 15078414 ^ var109;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 477147888
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (582747213 ^ var109)) {
                                    var135 = 753590926 ^ var109;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != -2067365247) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1618935307 ^ var109)) {
                        int var132 = 1279628074 ^ var109;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1185590357
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (2056375886 ^ var109)) {
                            var132 = 608859371 ^ var109;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 568432019) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != (2078913700 ^ var109));

            int var128 = 1025843767 ^ var109;
            throw new RuntimeException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 665270114) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1904058420 ^ var109)) {
                    int var10000 = 375725349 ^ var109;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -839400142
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1181845892 ^ var109)) {
                        var10000 = 1424227805 ^ var109;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -1338891709
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1025782645 ^ var109)) {
                            var10000 = 659910279 ^ var109;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1290342627
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (2045139574 ^ var109)) {
                                var10000 = 2029819230 ^ var109;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean hasTeamColor(EntityLivingBase par0) {
        int var50;
        label177: {
            label176: {
                label175: {
                    var50 = 2085795612 ^ 532578742 ^ 799260527;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1652313642) {
                        var50 = 1820941887 ^ var50;
                        EntityLivingBase var1 = par0;
                        Minecraft var2 = f1797;
                        EntityPlayerSP var33 = var2.thePlayer;
                        if (var1 == var33) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 104251345) {
                                var50 = 131403153 ^ var50;
                                return (((byte)(655612522 ^ var50)) != 0);
                            }
                            break label175;
                        }

                        var50 = m1609(var50, 850563472);
                        Minecraft var9 = f1797;
                        NetHandlerPlayClient var10 = var9.getNetHandler();
                        if (var10 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -1818086576) {
                                var50 = 455286363 ^ var50;
                                return (((byte)(156719153 ^ var50)) != 0);
                            }
                        } else {
                            var50 = 1648755376 ^ var50;
                            Minecraft var12 = f1797;
                            NetHandlerPlayClient var13 = var12.getNetHandler();
                            Minecraft var34 = f1797;
                            EntityPlayerSP var35 = var34.thePlayer;
                            UUID var36 = var35.getUniqueID();
                            NetworkPlayerInfo var14 = var13.getPlayerInfo(var36);
                            NetworkPlayerInfo var5 = var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -2121128237) {
                                break label175;
                            }

                            var50 = 1795573231 ^ var50;
                            NetworkPlayerInfo var15 = var5;
                            if (var15 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -643823192) {
                                    var50 = 1469366477 ^ var50;
                                    return (((byte)(1285603832 ^ var50)) != 0);
                                }
                                break label176;
                            }

                            var50 = 1019357164 ^ var50;
                            NetworkPlayerInfo var16 = var5;
                            ScorePlayerTeam var17 = var16.getPlayerTeam();
                            ScorePlayerTeam var6 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1068578505) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 949932889) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (329853888 ^ var50)) {
                                        int var65 = 1383586617 ^ var50;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1068578505
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1039087496 ^ var50)) {
                                            var65 = 1663800169 ^ var50;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var50 = 1571329851 ^ var50;
                            ScorePlayerTeam var18 = var6;
                            if (var18 == null) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                        case 62399512:
                                        default:
                                            break label176;
                                        case 201410842:
                                            return (((byte)(186892741 ^ var50)) != 0);
                                        case 219611899:
                                            var50 ^= 1904046119;
                                            return (((byte)(186892741 ^ var50)) != 0);
                                        case 1510283420:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -755658989) {
                                break label177;
                            }

                            var50 ^= 1859568223;
                            ScorePlayerTeam var19 = var6;
                            String var20 = var19.getColorPrefix();
                            int var21 = var20.length();
                            byte var37 = (byte)(344486847 ^ var50);
                            if (var21 < var37) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -1539072536) {
                                    var50 ^= 531346040;
                                    return (((byte)(186892741 ^ var50)) != 0);
                                }
                                break label176;
                            }

                            var50 = 1474900579 ^ var50;
                            Minecraft var22 = f1797;
                            WorldClient var23 = var22.theWorld;
                            Class<EntityArmorStand> var38 = EntityArmorStand.class;
                            EntityLivingBase var3 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 453644018) {
                                var50 = 1835330256 ^ var50;
                                AxisAlignedBB var42 = var3.getEntityBoundingBox();
                                EntityLivingBase var4 = par0;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1882019953) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1882019953) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (1934262217 ^ var50));

                                    int var62 = 569815362 ^ var50;
                                    throw new IllegalAccessException("double");
                                }

                                var50 = 1777248365 ^ var50;
                                Entity var24 = var23.findNearestEntityWithinAABB(var38, var42, var4);
                                EntityLivingBase var25 = (EntityLivingBase)var24;
                                EntityLivingBase var7 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1062738714) {
                                    var50 = 1036847244 ^ var50;
                                    EntityLivingBase var26 = var7;
                                    if (var26 == null) {
                                        var50 = m1609(var50, 1196467173);
                                        return (((byte)(1031186442 ^ var50)) != 0);
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -785358981) {
                                        var50 = 1618175956 ^ var50;
                                        EntityLivingBase var27 = var7;
                                        String var28 = var27.getName();
                                        ScorePlayerTeam var39 = var6;
                                        String var40 = var39.getColorPrefix();
                                        byte var43 = (byte)(441805883 ^ var50);
                                        byte var44 = (byte)(441805881 ^ var50);
                                        String var41 = var40.substring(var43, var44);
                                        return var28.contains(var41);
                                    }
                                    break label177;
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1652313642) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (110269126 ^ var50)) {
                            int var10000 = 1567703356 ^ var50;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1062738714
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (2118893972 ^ var50)) {
                                var10000 = 1498623203 ^ var50;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -760520232
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (504533680 ^ var50)) {
                                    var10000 = 971486433 ^ var50;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 453644018
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (698203196 ^ var50)) {
                                        var10000 = 85827975 ^ var50;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1253753224
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (642825339 ^ var50)) {
                                            var10000 = 863282958 ^ var50;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -1818086576
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1124002314 ^ var50)) {
                                                var10000 = 1421578368 ^ var50;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -2121128237) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (710923791 ^ var50)) {
                        int var69 = 1693571531 ^ var50;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 104251345
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1700209655 ^ var50)) {
                            var69 = 904243130 ^ var50;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -340443055
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (2105097651 ^ var50)) {
                                var69 = 1883930523 ^ var50;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1495141928
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (123616899 ^ var50)) {
                                    var69 = 330511188 ^ var50;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1539072536) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1100194529 ^ var50)) {
                    int var67 = 1196844701 ^ var50;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -643823192
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (676981719 ^ var50)) {
                        var67 = 1110369844 ^ var50;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -755658989) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (135133932 ^ var50)) {
                int var63 = 2108005356 ^ var50;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -785358981
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (635191324 ^ var50)) {
                    var63 = 119957083 ^ var50;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public static boolean isFriend(EntityPlayer par0) {
        int var7 = 1838656768 ^ 931423569 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1383876109) {
            var7 = 1570506350 ^ var7;
            List var1 = FriendCommand.friends;
            EntityPlayer var2 = par0;
            String var4 = var2.getName();
            return var1.contains(var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1097042561) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1524457618 ^ var7)) {
                int var10000 = 1872238537 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1383876109
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (67326407 ^ var7)) {
                    var10000 = 589909231 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public static boolean isTarget(EntityPlayer par0) {
        int var4 = 228182247 ^ 1548533496 ^ 799260527;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -206156925) {
            var4 = 566396572 ^ var4;
            return (((byte)(1605652460 ^ var4)) != 0);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -39682206) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1595063972 ^ var4)) {
                int var10000 = 994959156 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -206156925
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (299778610 ^ var4)) {
                    var10000 = 2107310366 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f1800[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1800[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1800[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1800[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1800[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1800[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1800[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1800[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1800[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1800[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1800[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1800[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1800[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1800[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1800[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1800[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1800[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var6 = 12062007 ^ 171535772 ^ Integer.parseInt("1260576492");
        int var3 = new Random(-974068578615003723L).nextInt();
        f1798 = 1599296232 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 220066362) {
            var6 = 898996940 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f1797 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 220066362) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (722229920 ^ var6)) {
                    int var10000 = 990507354 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1582226341
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2034161640 ^ var6)) {
                        var10000 = 1401184045 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String rpidpwsabm(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1605() {
        return new byte[]{
            42,
            54,
            24,
            53,
            28,
            38,
            6,
            78,
            81,
            55,
            33,
            47,
            88,
            106,
            45,
            34,
            15,
            89,
            45,
            52,
            103,
            110,
            40,
            1,
            24,
            76,
            24,
            39,
            20,
            69,
            104,
            117,
            30,
            125,
            96,
            112,
            122,
            70,
            94,
            112,
            117,
            122,
            51,
            66,
            99,
            100,
            2,
            102,
            45,
            31,
            127,
            5,
            87,
            78,
            87,
            80,
            18,
            109,
            105,
            38,
            75,
            56,
            121,
            33,
            91,
            41,
            102,
            33,
            91,
            120,
            87,
            3,
            6,
            61,
            26,
            99,
            90,
            67,
            85,
            51,
            21,
            110,
            9,
            93,
            2,
            1,
            113
        };
    }

    private static byte[] m1606() {
        return new byte[]{
            -27,
            -8,
            47,
            61,
            36,
            32,
            51,
            79,
            101,
            48,
            16,
            42,
            111,
            103,
            21,
            35,
            58,
            93,
            25,
            56,
            86,
            102,
            31,
            88,
            32,
            25,
            45,
            119,
            32,
            21,
            89,
            33,
            41,
            35
        };
    }

    private static byte[] m1607() {
        return new byte[]{-27, -5, 33, 36};
    }

    private static byte[] m1608() {
        return new byte[]{-26, -7, 40, 32};
    }

    private static int m1609(int par0, int par1) {
        return par0 ^ par1;
    }
}
