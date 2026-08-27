package dev.tenacity.module.impl.movement;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoHeadHitter extends Module {
    private BooleanSetting f1880;
    private BooleanSetting f1881;
    private NumberSetting f1882;
    private TimerUtil f1883;
    private static int f1884;
    private transient int f1885;
    private static String[] f1886 = new String[15];

    public AutoHeadHitter() {
        super("AutoHeadHitter", Category.MOVEMENT, "Automatically jumps when there is a block above you");
        int var40 = 2102478918 ^ 120009714;
        
        String var2 = "AutoHeadHitter";
        Category var3 = Category.MOVEMENT;
        String var4 = "Automatically jumps when there is a block above you";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                case 222688730:
                    var40 = 1478756502 ^ var40;
                case 781038506:
                    var40 = 1526464030 ^ 1323476523 ^ Integer.parseInt("910895895");
                    this.f1885 = 144094152 ^ f1884;
                    var40 = 1944796945 ^ var40;
                    var40 = 204879194 ^ var40;
                    AutoHeadHitter var12 = this;
                    String var23 = "Only while jumping";
                    boolean var5 = true;
                    BooleanSetting var17 = new BooleanSetting(var23, var5);
                    var12.f1880 = var17;
                    AutoHeadHitter var13 = this;
                    String var24 = "Ignore if sneaking";
                    boolean var29 = true;
                    BooleanSetting var18 = new BooleanSetting(var24, var29);
                    var13.f1881 = var18;
                    var40 = 999513727 ^ var40;
                    AutoHeadHitter var14 = this;
                    String var25 = "Jumps per second";
                    double var30 = 10.0;
                    double var6 = 1.0;
                    double var8 = 20.0;
                    double var10 = 1.0;
                    NumberSetting var19 = new NumberSetting(var25, var30, var6, var8, var10);
                    var14.f1882 = var19;
                    var40 = 101295716 ^ var40;
                    AutoHeadHitter var15 = this;
                    TimerUtil var20 = new TimerUtil();
                    var15.f1883 = var20;
                    var40 = 2051563880 ^ var40;
                    AutoHeadHitter var16 = this;
                    byte var21 = 3;
                    Setting[] var22 = new Setting[var21];
                    byte var26 = 0;
                    AutoHeadHitter var32 = this;
                    BooleanSetting var33 = var32.f1880;
                    var22[var26] = var33;
                    byte var27 = 1;
                    AutoHeadHitter var34 = this;
                    BooleanSetting var35 = var34.f1881;
                    var22[var27] = var35;
                    byte var28 = 2;
                    AutoHeadHitter var36 = this;
                    NumberSetting var37 = var36.f1882;
                    var22[var28] = var37;
                    var16.addSettings(var22);
                    var40 = 864569788 ^ var40;
                    return;
                case 1392777054:
                    break;
                case 1992744740:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var43;
        label283: {
            label253: {
                label252: {
                    label251: {
                        var43 = 581056575 ^ 212417223 ^ 298405181;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -32342487) {
                            var43 ^= 737469865;
                            Location var2 = par0;
                            byte var6 = var2.isPre();
                            if (var6 != (339126892 ^ var43)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1581952160) {
                                    break label251;
                                }

                                var43 = 1359177208 ^ var43;
                                AutoHeadHitter var7 = this;
                                BooleanSetting var8 = var7.f1880;
                                byte var9 = (byte)((var8.isEnabled()) ? 1 : 0);
                                if (var9 != (1161154452 ^ var43)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 699301026) {
                                        break label252;
                                    }

                                    var43 = 2111244289 ^ var43;
                                    Minecraft var10 = mc;
                                    GameSettings var11 = var10.gameSettings;
                                    KeyBinding var12 = var11.keyBindJump;
                                    byte var13 = (byte)((var12.isKeyDown()) ? 1 : 0);
                                    if (var13 == (954386325 ^ var43)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 211261485:
                                                    return;
                                                case 238508626:
                                                    var43 = 2067184300 ^ var43;
                                                    return;
                                                case 404960350:
                                                default:
                                                    break label251;
                                                case 1123076397:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -954843991) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -954843991) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (352590003 ^ var43));

                                        int var10000 = 1634282888 ^ var43;
                                        throw new IllegalAccessException("double");
                                    }

                                    var43 = 11621328 ^ var43;
                                } else {
                                    var43 ^= 2103860177;
                                }

                                AutoHeadHitter var14 = this;
                                BooleanSetting var15 = var14.f1881;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1029922263) {
                                    break label252;
                                }

                                var43 ^= 32220928;
                                byte var16 = (byte)((var15.isEnabled()) ? 1 : 0);
                                if (var16 != (968373061 ^ var43)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -842950103) {
                                        break label252;
                                    }

                                    var43 ^= 1626213965;
                                    Minecraft var17 = mc;
                                    EntityPlayerSP var18 = var17.thePlayer;
                                    byte var19 = (byte)((var18.isSneaking()) ? 1 : 0);
                                    if (var19 != (1498823944 ^ var43)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 219631465:
                                                    var43 = 444743729 ^ var43;
                                                    return;
                                                case 297514098:
                                                    break;
                                                case 511473269:
                                                    return;
                                                case 627616829:
                                                default:
                                                    break label283;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -894310334) {
                                        break label252;
                                    }

                                    var43 = 17634557 ^ var43;
                                } else {
                                    var43 = m1787(var43, 1642273456);
                                }

                                Minecraft var20 = mc;
                                GuiScreen var21 = var20.currentScreen;
                                if (var21 != null) {
                                    var43 = 462378188 ^ var43;
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1025945686) {
                                    break label253;
                                }

                                var43 = 1612400519 ^ var43;
                                Minecraft var22 = mc;
                                EntityPlayerSP var23 = var22.thePlayer;
                                byte var24 = (byte)((var23.onGround) ? 1 : 0);
                                if (var24 == (943746674 ^ var43)) {
                                    var43 = 2073301835 ^ var43;
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1039961199) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1039961199) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (167164084 ^ var43));

                                    int var62 = 1694625759 ^ var43;
                                    throw new IllegalAccessException("double");
                                }

                                var43 = 1683364218 ^ var43;
                                byte var25 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                if (var25 == (1544976136 ^ var43)) {
                                    var43 = 532810289 ^ var43;
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -525092798) {
                                    var43 = 1386991580 ^ var43;
                                    AutoHeadHitter var26 = this;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1978517152) {
                                        break label283;
                                    }

                                    var43 = 1509116280 ^ var43;
                                    byte var27 = (byte)((var26.m1785()) ? 1 : 0);
                                    if (var27 == (1464791468 ^ var43)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1166570142) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1166570142) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1528499724 ^ var43));

                                            int var60 = 1998590240 ^ var43;
                                            throw new RuntimeException("double");
                                        }

                                        var43 = 345672853 ^ var43;
                                        return;
                                    }

                                    var43 = m1787(var43, 1301566990);
                                    AutoHeadHitter var28 = this;
                                    TimerUtil var29 = var28.f1883;
                                    double var3 = 1000.0;
                                    AutoHeadHitter var5 = this;
                                    NumberSetting var37 = var5.f1882;
                                    Double var38 = var37.getValue();
                                    double var39 = var38;
                                    double var35 = var3 / var39;
                                    byte var30 = (byte)((var29.hasTimeElapsed(var35)) ? 1 : 0);
                                    if (var30 == (450537378 ^ var43)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 67616275:
                                                    var43 = 1804378608 ^ var43;
                                                    return;
                                                case 119287024:
                                                    break;
                                                case 892496099:
                                                default:
                                                    break label253;
                                                case 1342344830:
                                                    return;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -690668272) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -690668272) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1012994027 ^ var43)) {
                                                int var58 = 2014166939 ^ var43;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1968164205
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1720495225 ^ var43)
                                                    )
                                                 {
                                                    var58 = 1383732318 ^ var43;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var43 = 161649439 ^ var43;
                                    Minecraft var31 = mc;
                                    EntityPlayerSP var32 = var31.thePlayer;
                                    var32.jump();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1681807896) {
                                        var43 = 1608618950 ^ var43;
                                        AutoHeadHitter var33 = this;
                                        TimerUtil var34 = var33.f1883;
                                        var34.reset();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1691171802) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1691171802) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (2045315023 ^ var43));

                                            int var57 = 1951865463 ^ var43;
                                            throw new RuntimeException("double");
                                        }

                                        var43 = 1037017385 ^ var43;
                                        return;
                                    }
                                    break label251;
                                }
                            } else {
                                label227:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                        case 120192519:
                                            var43 = 1700834366 ^ var43;
                                            return;
                                        case 920225341:
                                        default:
                                            break label227;
                                        case 999400956:
                                            return;
                                        case 1239615288:
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -32342487) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (196629444 ^ var43)) {
                                int var70 = 2066159120 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -525092798
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1193089470 ^ var43)) {
                                    var70 = 1938062502 ^ var43;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1581952160) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (405261892 ^ var43)) {
                            int var68 = 420914228 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1681807896
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1366231587 ^ var43)) {
                                var68 = 1915275971 ^ var43;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 699301026) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (150021041 ^ var43)) {
                        int var64 = 961000394 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1029922263
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1187617005 ^ var43)) {
                            var64 = 1552667094 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -894310334
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1883350285 ^ var43)) {
                                var64 = 1687092562 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -842950103
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (388439991 ^ var43)) {
                                    var64 = 666511315 ^ var43;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1025945686) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1023383791 ^ var43));

            int var63 = 72723158 ^ var43;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1978517152) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (731699873 ^ var43));

        int var61 = 548101920 ^ var43;
        throw new IOException("double");
    }

    private boolean m1785() {
        int var41;
        label184: {
            var41 = 548852999 ^ 1483176580 ^ 298405181;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1221006835) {
                var41 ^= 598011391;
                Minecraft var2 = mc;
                EntityPlayerSP var22 = var2.thePlayer;
                double var23 = var22.posX;
                double var25 = Math.floor(var23);
                Minecraft var3 = mc;
                EntityPlayerSP var28 = var3.thePlayer;
                double var29 = var28.posY;
                int var31 = (int)var29;
                byte var4 = (byte)(1253838659 ^ var41);
                int var32 = var31 + var4;
                double var33 = var32;
                Minecraft var5 = mc;
                EntityPlayerSP var35 = var5.thePlayer;
                double var36 = var35.posZ;
                double var38 = Math.floor(var36);
                BlockPos var1 = new BlockPos(var25, var33, var38);
                BlockPos var6 = var1;
                label155:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1440774666) {
                    label179: {
                        var41 ^= 1927097351;
                        Minecraft var7 = mc;
                        WorldClient var8 = var7.theWorld;
                        BlockPos var18 = var6;
                        byte var9 = (byte)((var8.isBlockFullCube(var18)) ? 1 : 0);
                        if (var9 == (945890118 ^ var41)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1022813647) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 2011817753) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (6825223 ^ var41)) {
                                        int var48 = 1967832209 ^ var41;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1022813647
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1642743465 ^ var41)) {
                                            var48 = 1234821598 ^ var41;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var41 = 521099614 ^ var41;
                            Minecraft var10 = mc;
                            WorldClient var11 = var10.theWorld;
                            BlockPos var19 = var6;
                            byte var27 = (byte)(661551640 ^ var41);
                            byte var12 = (byte)((var11.isBlockNormalCube(var19, (var27 != 0))) ? 1 : 0);
                            if (var12 == (661551640 ^ var41)) {
                                var41 = 1791928939 ^ var41;
                                break label179;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 997445825) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 997445825) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (64809414 ^ var41));

                                int var10000 = 1500582405 ^ var41;
                                throw new RuntimeException("double");
                            }

                            var41 = 901591229 ^ var41;
                        } else {
                            label163:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                    case 222039094:
                                        var41 ^= 716335587;
                                        break label163;
                                    case 334798416:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1850706802) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (912513205 ^ var41));

                                        int var50 = 1215609008 ^ var41;
                                        throw new IOException("double");
                                    case 881842905:
                                        break;
                                    case 1539505915:
                                        break label163;
                                }
                            }
                        }

                        Minecraft var13 = mc;
                        WorldClient var14 = var13.theWorld;
                        BlockPos var20 = var6;
                        IBlockState var15 = var14.getBlockState(var20);
                        Block var16 = var15.getBlock();
                        Block var21 = Blocks.air;
                        if (var16 != var21) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1768270552) {
                                var41 = 415322289 ^ var41;
                                byte var58 = (byte)(168958485 ^ var41);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1351667872) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1351667872) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (1429449479 ^ var41));

                                    int var57 = 564946360 ^ var41;
                                    throw new IOException("double");
                                }

                                var41 = m1787(var41, 619652855);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var41) != 185240330) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var42) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var41)) {
                                        case -2146621519:
                                            var41 = 1940387984 ^ var41;
                                            break;
                                        case 2011817753:
                                            var41 = 1834705029 ^ var41;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 489874226) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                            case 51515555:
                                                var41 = 242199816 ^ var41;
                                                return (var58 != 0);
                                            case 1309900085:
                                            default:
                                                break label184;
                                            case 1462786625:
                                                break;
                                            case 2057853795:
                                                return (var58 != 0);
                                        }
                                    }
                                }
                            }
                            break label155;
                        }

                        label135:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                case 75067980:
                                    var41 ^= 1601411798;
                                    break label135;
                                case 537694114:
                                    break;
                                case 1119164233:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -2146621519) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (611821830 ^ var41));

                                    int var51 = 2056619501 ^ var41;
                                    throw new RuntimeException("double");
                                case 1944424805:
                                    break label135;
                            }
                        }
                    }

                    byte var17 = (byte)(1302384755 ^ var41);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1829143450) {
                        var41 = 6889757 ^ var41;
                        return (var17 != 0);
                    }
                    break label184;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1768270552) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1970391985 ^ var41)) {
                    int var52 = 796860863 ^ var41;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 489874226
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (699407883 ^ var41)) {
                        var52 = 1384016685 ^ var41;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1440774666
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (406398065 ^ var41)) {
                            var52 = 708845490 ^ var41;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1221006835
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1336698445 ^ var41)) {
                                var52 = 1124104928 ^ var41;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1829143450) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (103484418 ^ var41));

        int var56 = 2031626220 ^ var41;
        throw new RuntimeException("double");
    }

    static {
        f1886[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f1886[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f1886[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f1886[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f1886[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f1886[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f1886[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f1886[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f1886[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f1886[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f1886[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f1886[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f1886[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f1886[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f1886[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-1060976426166414810L).nextInt();
        f1884 = 55239652 ^ var3;
    }

    public static String ufytyiqsyw(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1786() {
        return new byte[]{
            20,
            112,
            48,
            46,
            39,
            108,
            48,
            101,
            44,
            3,
            25,
            113,
            41,
            105,
            93,
            20,
            9,
            90,
            76,
            114,
            119,
            75,
            72,
            46,
            75,
            101,
            69,
            119,
            18,
            99,
            48,
            26,
            100,
            47,
            58,
            77,
            49,
            121,
            78,
            31,
            14,
            15,
            21,
            41,
            98,
            101,
            6,
            74,
            83,
            47,
            76,
            94,
            57,
            45,
            101,
            7,
            39,
            42,
            15,
            53,
            127,
            44,
            6,
            87,
            52,
            2,
            114
        };
    }

    private static int m1787(int par0, int par1) {
        return par0 ^ par1;
    }
}
