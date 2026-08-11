package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C442 extends C73 {
    private static final Minecraft f2773;
    public final C61 minDelay;
    public final C61 maxDelay;
    public final C61 range;
    public final C297 weaponsOnly;
    public final C297 allowTools;
    public final C53 showPosition;
    private C74.BlockHandle f2774;
    private int f2775;
    private Vec3 f2776;
    private boolean f2777;
    private int f2778;
    private Vec3 f2779;
    private Vec3 f2780;
    private static int f2781;
    private transient int f2782;
    private static byte[] f2783 = m2812();
    private static String[] f2784 = new String[19];

    public C442() {
        super("LagRange", C16.EXPLOIT, "Extends reach by lagging your position");
        int var101 = 458963257 ^ 73180477;
        
        String var2 = "LagRange";
        C16 var3 = C16.EXPLOIT;
        String var4 = "Extends reach by lagging your position";
        
        var101 = 869292867 ^ var101;
        var101 = 1417562747 ^ 1536577845 ^ Integer.parseInt("591387657");
        this.f2782 = 83323872 ^ f2781;
        var101 = 1025404791 ^ var101;
        var101 = 2004925674 ^ var101;
        C442 var15 = this;
        String var47 = "Min Delay";
        double var5 = 80.0;
        double var8 = 500.0;
        double var11 = 0.0;
        double var13 = 10.0;
        C61 var30 = new C61(var47, var5, var8, var11, var13);
        var15.minDelay = var30;
        var101 = 1873549550 ^ var101;
        C442 var16 = this;
        String var48 = "Max Delay";
        double var61 = 160.0;
        double var83 = 500.0;
        double var90 = 50.0;
        double var96 = 10.0;
        C61 var31 = new C61(var48, var61, var83, var90, var96);
        var16.maxDelay = var31;
        var101 = 2028022030 ^ var101;
        C442 var17 = this;
        String var49 = "Range";
        double var63 = 10.0;
        double var85 = 100.0;
        double var92 = 3.0;
        double var98 = 0.5;
        C61 var32 = new C61(var49, var63, var85, var92, var98);
        var17.range = var32;
        var101 = 185975929 ^ var101;
        C442 var18 = this;
        String var50 = "Weapons Only";
        boolean var65 = true;
        C297 var33 = new C297(var50, var65);
        var18.weaponsOnly = var33;
        var101 = 1747813868 ^ var101;
        C442 var19 = this;
        String var51 = "Allow Tools";
        boolean var66 = false;
        C297 var34 = new C297(var51, var66);
        var19.allowTools = var34;
        var101 = 1288401945 ^ var101;
        C442 var20 = this;
        String var52 = "Show Position";
        String var67 = "None";
        byte var7 = 2;
        String[] var80 = new String[var7];
        byte var10 = 0;
        String var94 = "None";
        var80[var10] = var94;
        byte var87 = 1;
        String var95 = "Default";
        var80[var87] = var95;
        C53 var35 = new C53(var52, var67, var80);
        var20.showPosition = var35;
        var101 = 1835373767 ^ var101;
        C442 var21 = this;
        byte var36 = 0;
        var21.f2775 = var36;
        var101 = 408414791 ^ var101;
        C442 var22 = this;
        double var53 = 0.0;
        double var81 = 0.0;
        double var88 = 0.0;
        Vec3 var37 = new Vec3(var53, var81, var88);
        var22.f2776 = var37;
        var101 = 1892131062 ^ var101;
        C442 var23 = this;
        boolean var38 = false;
        var23.f2777 = var38;
        var101 = 2029910956 ^ var101;
        C442 var24 = this;
        byte var39 = 0;
        var24.f2778 = var39;
        var101 = 283510304 ^ var101;
        C442 var25 = this;
        Object var40 = null;
        var25.f2779 = (Vec3)var40;
        var101 = 267993545 ^ var101;
        C442 var26 = this;
        Object var41 = null;
        var26.f2780 = (Vec3)var41;
        var101 = 476958658 ^ var101;
        C442 var27 = this;
        C297 var28 = var27.allowTools;
        C442 var42 = this;
        C297 var43 = var42.weaponsOnly;
        Predicate var46 = C383.BOOLEAN_CONDITION;
        var28.addParent(var43, var46);
        var101 = 1445275515 ^ var101;
        C442 var29 = this;
        byte var44 = 6;
        C41[] var45 = new C41[var44];
        byte var55 = 0;
        C442 var68 = this;
        C61 var69 = var68.minDelay;
        var45[var55] = var69;
        byte var56 = 1;
        C442 var70 = this;
        C61 var71 = var70.maxDelay;
        var45[var56] = var71;
        byte var57 = 2;
        C442 var72 = this;
        C61 var73 = var72.range;
        var45[var57] = var73;
        byte var58 = 3;
        C442 var74 = this;
        C297 var75 = var74.weaponsOnly;
        var45[var58] = var75;
        byte var59 = 4;
        C442 var76 = this;
        C297 var77 = var76.allowTools;
        var45[var59] = var77;
        byte var60 = 5;
        C442 var78 = this;
        C53 var79 = var78.showPosition;
        var45[var60] = var79;
        var29.addSettings(var45);
        var101 = 985724009 ^ var101;
    }

    private void m2799() {
        int var43;
        label386: {
            label349: {
                label348: {
                    label393: {
                        label365: {
                            var43 = 435994536 ^ 1896769616 ^ 1518650146;
                            label324:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1817139503) {
                                var43 ^= 523874777;
                                C442 var1 = this;
                                C74.BlockHandle var10 = var1.f2774;
                                if (var10 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1786587161) {
                                        var43 = 1709132288 ^ var43;
                                        return;
                                    }
                                    break label386;
                                }

                                var43 ^= 2000482267;
                                C442 var11 = this;
                                int var12 = var11.f2775;
                                List var15;
                                if (var12 > (1517505240 ^ var43)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -744859966) {
                                        break label349;
                                    }

                                    var43 ^= 530084594;
                                    C442 var13 = this;
                                    C74.BlockHandle var14 = var13.f2774;
                                    C442 var2 = this;
                                    int var32 = var2.f2778;
                                    long var33 = var32;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 794411346) {
                                        break label324;
                                    }

                                    var43 ^= 965577106;
                                    var15 = var14.flushOlderThan(var33);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -483029565) {
                                        break label386;
                                    }

                                    label339:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                            case 17204274:
                                                var43 ^= 412711290;
                                            case 685669092:
                                                break label339;
                                            case 745854372:
                                            default:
                                                break label349;
                                            case 1962900881:
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 61861896) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var44) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                            case -708265439:
                                                var43 = 1691630273 ^ var43;
                                                break;
                                            case 670975507:
                                                var43 = 982705479 ^ var43;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -211194838) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -211194838) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (411750952 ^ var43));

                                            int var10000 = 10086031 ^ var43;
                                            throw new IOException("double");
                                        }

                                        var43 = m2816(var43, 1879996283);
                                    }
                                } else {
                                    label332:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                            case 3513997:
                                                break label332;
                                            case 255802225:
                                                var43 ^= 943426383;
                                                break label332;
                                            case 753058044:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1065205832) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (334962302 ^ var43)
                                                );

                                                int var55 = 1000476691 ^ var43;
                                                throw new RuntimeException("double");
                                            case 1445553551:
                                        }
                                    }

                                    C442 var30 = this;
                                    C74.BlockHandle var31 = var30.f2774;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 306580667) {
                                        break label365;
                                    }

                                    var43 ^= 194000083;
                                    var15 = var31.flushAll();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1321708067) {
                                        break label393;
                                    }

                                    var43 ^= 1203482554;
                                }

                                List var6 = var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1931139057) {
                                    break label348;
                                }

                                var43 = 696930153 ^ var43;
                                List var16 = var6;
                                Iterator var17 = var16.iterator();
                                Iterator var7 = var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1061727416) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1061727416) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1993015665 ^ var43));

                                    int var64 = 840482942 ^ var43;
                                    throw new IOException("double");
                                }

                                var43 = 1308548855 ^ var43;

                                label317:
                                while (true) {
                                    Iterator var18 = var7;
                                    byte var19 = var18.hasNext();
                                    if (var19 == (1243073376 ^ var43)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 14591766:
                                                    return;
                                                case 260984861:
                                                    var43 = 1308128105 ^ var43;
                                                    return;
                                                case 506560356:
                                                default:
                                                    break label348;
                                                case 793519106:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1354652418) {
                                        break label365;
                                    }

                                    var43 ^= 1195481353;
                                    Iterator var20 = var7;
                                    Object var21 = var20.next();
                                    Packet var22 = (Packet)var21;
                                    Packet var8 = var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1790088008) {
                                        break label348;
                                    }

                                    var43 ^= 77809383;
                                    Packet var23 = var8;
                                    byte var24 = var23 instanceof C03PacketPlayer;
                                    if (var24 != (167056526 ^ var43)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1336452208) {
                                            break label393;
                                        }

                                        var43 = 121245851 ^ var43;
                                        Packet var25 = var8;
                                        C03PacketPlayer var26 = (C03PacketPlayer)var25;
                                        C03PacketPlayer var9 = var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1987584168) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1987584168) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (385323260 ^ var43));

                                            int var63 = 1166496874 ^ var43;
                                            throw new IOException("double");
                                        }

                                        var43 = 1493619425 ^ var43;
                                        C03PacketPlayer var27 = var9;
                                        byte var28 = var27.isMoving();
                                        if (var28 != (1472845556 ^ var43)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1102137438) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1102137438) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (807155533 ^ var43)
                                                );

                                                int var58 = 1773701143 ^ var43;
                                                throw new IOException("double");
                                            }

                                            var43 = 849087569 ^ var43;
                                            C442 var29 = this;
                                            C03PacketPlayer var3 = var9;
                                            double var36 = var3.getPositionX();
                                            C03PacketPlayer var4 = var9;
                                            double var38 = var4.getPositionY();
                                            C03PacketPlayer var5 = var9;
                                            double var40 = var5.getPositionZ();
                                            Vec3 var35 = new Vec3(var36, var38, var40);
                                            var29.f2776 = var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 716100907) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -708265439) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                        == (2084824767 ^ var43)) {
                                                        int var56 = 769296820 ^ var43;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 716100907
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                                == (2119076317 ^ var43)) {
                                                            var56 = 544330869 ^ var43;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var43 = 2097789856 ^ var43;
                                        } else {
                                            var43 = m2816(var43, 1335212017);
                                        }
                                    } else {
                                        label290:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 55238182:
                                                    var43 ^= 296318347;
                                                case 1516143933:
                                                    break label290;
                                                case 2010881214:
                                                default:
                                                    break label393;
                                                case 2041965786:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1025308632) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 670975507) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1655807090 ^ var43)) {
                                                int var61 = 364728073 ^ var43;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1025308632
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (401915293 ^ var43)) {
                                                    var61 = 1618611810 ^ var43;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var43 = m2816(var43, 1708827325);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 53831346) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var45) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                            case -331997757:
                                                var43 = 863918948 ^ var43;
                                                break;
                                            case 1288096450:
                                                var43 = 123748740 ^ var43;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 2009384674) {
                                            break label393;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 151119570:
                                                    var43 ^= 82793404;
                                                case 1524468629:
                                                    continue label317;
                                                case 1679557295:
                                                default:
                                                    break label317;
                                                case 1982178349:
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 794411346) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1564509631 ^ var43)) {
                                    int var59 = 1096773064 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1817139503
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1720597445 ^ var43)) {
                                        var59 = 1519350028 ^ var43;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1288096450) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1352232480 ^ var43)) {
                                int var70 = 304871492 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 306580667
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (513993753 ^ var43)) {
                                    var70 = 1285828395 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1354652418
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (889527538 ^ var43)) {
                                        var70 = 1130015943 ^ var43;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -331997757
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (396216283 ^ var43)) {
                                            var70 = 1279081435 ^ var43;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1321708067) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1549914806 ^ var43)) {
                            int var67 = 558389808 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1336452208
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1291887844 ^ var43)) {
                                var67 = 684621384 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 2009384674
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (106626258 ^ var43)) {
                                    var67 = 551572028 ^ var43;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1931139057) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (36222624 ^ var43)) {
                        int var65 = 558351265 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1790088008
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (944224319 ^ var43)) {
                            var65 = 1377956003 ^ var43;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -744859966) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1858083999 ^ var43));

            int var54 = 622189145 ^ var43;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1786587161) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1296954334 ^ var43)) {
                int var74 = 599431872 ^ var43;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -483029565
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1328097566 ^ var43)) {
                    var74 = 1002546041 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1149728794
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1250328263 ^ var43)) {
                        var74 = 587982867 ^ var43;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private boolean m2800(Packet<?> par0) {
        int var27 = 351054048 ^ 470352070 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1827973086) {
            var27 = 1139378344 ^ var27;
            Packet var2 = par0;
            byte var8 = var2 instanceof C00PacketKeepAlive;
            if (var8 != (294183852 ^ var27)) {
                var27 = 1549620035 ^ var27;
                return (boolean)((byte)(1305850095 ^ var27));
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1941496480) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1941496480) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (858639879 ^ var27));

                int var39 = 506385270 ^ var27;
                throw new IllegalAccessException("double");
            }

            var27 = 1683042856 ^ var27;
            Packet var9 = par0;
            byte var10 = var9 instanceof C01PacketChatMessage;
            if (var10 != (1977209220 ^ var27)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1362195421) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1362195421) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (565790281 ^ var27));

                    int var38 = 1425498204 ^ var27;
                    throw new IllegalAccessException("double");
                }

                var27 = 940335467 ^ var27;
                return (boolean)((byte)(1305850095 ^ var27));
            }

            var27 = m2816(var27, 35198095);
            Packet var11 = par0;
            byte var12 = var11 instanceof C03PacketPlayer;
            if (var12 == (2009122059 ^ var27)) {
                var27 = m2816(var27, 1131288242);
                return (boolean)((byte)(883872697 ^ var27));
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1106892709) {
                var27 ^= 276390992;
                Packet var13 = par0;
                C03PacketPlayer var14 = (C03PacketPlayer)var13;
                C03PacketPlayer var7 = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1036847835) {
                    var27 ^= 425699120;
                    C03PacketPlayer var15 = var7;
                    byte var16 = var15.isMoving();
                    if (var16 == (2129004139 ^ var27)) {
                        var27 = 1246287314 ^ var27;
                        return (boolean)((byte)(883872697 ^ var27));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -147836069) {
                        var27 = 1090263601 ^ var27;
                        C442 var17 = this;
                        C03PacketPlayer var4 = var7;
                        double var20 = var4.getPositionX();
                        C03PacketPlayer var5 = var7;
                        double var22 = var5.getPositionY();
                        C03PacketPlayer var6 = var7;
                        double var24 = var6.getPositionZ();
                        Vec3 var3 = new Vec3(var20, var22, var24);
                        var17.f2776 = var3;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -254745903) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -254745903) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (41860882 ^ var27));

                            int var37 = 856516626 ^ var27;
                            throw new IOException("double");
                        }

                        var27 = 179621859 ^ var27;
                        return (boolean)((byte)(883872697 ^ var27));
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1036847835) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (779812980 ^ var27)) {
                int var10000 = 1422848594 ^ var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -147836069
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1414919343 ^ var27)) {
                    var10000 = 1894384493 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1106892709
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (291940991 ^ var27)) {
                        var10000 = 1665233632 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1518953015
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1483206337 ^ var27)) {
                            var10000 = 246071713 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1827973086
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1870310297 ^ var27)) {
                                var10000 = 614608651 ^ var27;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    private void m2801(int par0) {
        int var6 = 1090400977 ^ 1130013853 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -922571918) {
            var6 ^= 1345574438;
            C442 var2 = this;
            int var3 = par0;
            var2.f2775 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1218189888) {
                var6 = 133285527 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1218189888) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2134894372 ^ var6)) {
                int var10000 = 1606175905 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1997680376
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (216113516 ^ var6)) {
                    var10000 = 232726229 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -922571918
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1959704477 ^ var6)) {
                        var10000 = 875521764 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private int m2802() {
        int var49;
        label108: {
            var49 = 1292404178 ^ 2038965436 ^ 1518650146;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1881346659) {
                var49 ^= 259305403;
                C442 var1 = this;
                C61 var8 = var1.minDelay;
                Double var9 = var8.getValue();
                double var10 = var9;
                C442 var3 = this;
                C61 var31 = var3.maxDelay;
                Double var32 = var31.getValue();
                double var33 = var32;
                double var12 = Math.min(var10, var33);
                int var14 = (int)var12;
                int var6 = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 193359803) {
                    var49 ^= 991999322;
                    C442 var15 = this;
                    C61 var16 = var15.minDelay;
                    Double var17 = var16.getValue();
                    double var18 = var17;
                    C442 var35 = this;
                    C61 var36 = var35.maxDelay;
                    Double var37 = var36.getValue();
                    double var38 = var37;
                    double var20 = Math.max(var18, var38);
                    int var22 = (int)var20;
                    int var7 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -763116182) {
                        var49 ^= 618114201;
                        int var23 = var6;
                        int var2 = var7;
                        if (var23 != var2) {
                            var49 = m2816(var49, 1248052521);
                            int var24 = var6;
                            double var26 = Math.random();
                            int var4 = var7;
                            int var5 = var6;
                            int var40 = var4 - var5;
                            byte var44 = (byte)(887361820 ^ var49);
                            int var41 = var40 + var44;
                            double var42 = var41;
                            double var28 = var26 * var42;
                            int var30 = (int)var28;
                            int var60 = var24 + var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1491040023) {
                                var49 = 666177600 ^ var49;
                                return var60;
                            }
                            break label108;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -197221981) {
                            var49 ^= 998753079;
                            int var25 = var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 671135770) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                        case 95447445:
                                            var49 ^= 1032576321;
                                        case 1219666784:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 160345940) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var48) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                    case -1000451565:
                                                        var49 = m2816(var49, 355873869);
                                                        break;
                                                    case -509855350:
                                                        var49 = 831420734 ^ var49;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1844441211) {
                                                var49 = 2129461074 ^ var49;
                                                return var25;
                                            }
                                            break label108;
                                        case 1179477612:
                                            break;
                                        case 2012876328:
                                        default:
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1702360344) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2055619750 ^ var49)) {
                                                    int var56 = 663324214 ^ var49;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1000451565
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                            == (2134029615 ^ var49)) {
                                                        var56 = 645644585 ^ var49;
                                                        throw new RuntimeException("double");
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -197221981) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (76201503 ^ var49)) {
                    int var10000 = 1494112323 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1881346659
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (350444040 ^ var49)) {
                        var10000 = 174654288 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 193359803
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2085789463 ^ var49)) {
                            var10000 = 591542333 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -763116182
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (355630813 ^ var49)) {
                                var10000 = 1059529087 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 671135770
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (741642603 ^ var49)) {
                                    var10000 = 1236879227 ^ var49;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1491040023) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2003528134 ^ var49)) {
                int var58 = 1216717922 ^ var49;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1844441211
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (32110580 ^ var49)) {
                    var58 = 961065991 ^ var49;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private boolean m2803(EntityPlayer par0) {
        int var31;
        label162: {
            var31 = 1441332697 ^ 1169305898 ^ 1518650146;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1458601610) {
                var31 ^= 1285504575;
                EntityPlayer var2 = par0;
                Minecraft var3 = f2773;
                EntityPlayerSP var23 = var3.thePlayer;
                if (var2 == var23) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 839487344) {
                        var31 = 615567009 ^ var31;
                        return (boolean)((byte)(586284879 ^ var31));
                    }
                } else {
                    var31 = 23729282 ^ var31;
                    Minecraft var4 = f2773;
                    EntityPlayerSP var5 = var4.thePlayer;
                    Entity var6 = var5.ridingEntity;
                    if (var6 == null) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                case 112751678:
                                    var31 ^= 2111158413;
                                    break label162;
                                case 291758867:
                                    break;
                                case 1248068216:
                                    break label162;
                                case 2054484697:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1385933283) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (224704017 ^ var31));

                                    int var46 = 1090740872 ^ var31;
                                    throw new IllegalAccessException("double");
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 962145120) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 962145120) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1130414087 ^ var31));

                        int var45 = 527480396 ^ var31;
                        throw new IllegalAccessException("double");
                    }

                    var31 = 381500989 ^ var31;
                    EntityPlayer var7 = par0;
                    Minecraft var24 = f2773;
                    EntityPlayerSP var25 = var24.thePlayer;
                    Entity var26 = var25.ridingEntity;
                    if (var7 != var26) {
                        var31 = m2816(var31, 1802012336);
                        break label162;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1934566776) {
                        var31 = 2076536429 ^ var31;
                        return (boolean)((byte)(1783854396 ^ var31));
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1500146168) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1591643502 ^ var31)) {
                    int var10000 = 407826580 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 839487344
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (27333455 ^ var31)) {
                        var10000 = 920319478 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -629923750
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1875097391 ^ var31)) {
                            var10000 = 1319155234 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1458601610
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (471487943 ^ var31)) {
                                var10000 = 300180748 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1934566776
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1330626811 ^ var31)) {
                                    var10000 = 1617333016 ^ var31;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        EntityPlayer var9 = par0;
        int var10 = var9.deathTime;
        if (var10 > (2063506913 ^ var31)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -671813877) {
                var31 = 503571158 ^ var31;
                return (boolean)((byte)(1694334775 ^ var31));
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -671813877) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (605432158 ^ var31)) {
                    int var51 = 1403056159 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -70487479
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1685980525 ^ var31)) {
                        var51 = 749555179 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 669776315
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (2064775587 ^ var31)) {
                            var51 = 894239172 ^ var31;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            var31 = 404405918 ^ var31;
            EntityPlayer var11 = par0;
            byte var12 = C296.isFriend(var11);
            if (var12 != (1659118463 ^ var31)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 388045819) {
                    var31 = 1983287742 ^ var31;
                    return (boolean)((byte)(349352641 ^ var31));
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 388045819) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1917815693 ^ var31));

                int var50 = 539068752 ^ var31;
                throw new RuntimeException("double");
            } else {
                var31 = 1798059415 ^ var31;
                EntityPlayer var14 = par0;
                byte var15 = C247.isSameTeam(var14);
                if (var15 != (164108008 ^ var31)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1312864064) {
                        var31 = 1384551139 ^ var31;
                        return (boolean)((byte)(1531872267 ^ var31));
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1312864064) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (115060694 ^ var31));

                    int var49 = 747913552 ^ var31;
                    throw new IllegalAccessException("double");
                } else {
                    var31 = m2816(var31, 1225026959);
                    EntityPlayer var16 = par0;
                    byte var17 = C340.isBot(var16);
                    if (var17 == (1087142759 ^ var31)) {
                        var31 = m2816(var31, 2009646618);
                        return (boolean)((byte)(923057532 ^ var31));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 107207482) {
                        var31 = 2142631214 ^ var31;
                        return (boolean)((byte)(1064930889 ^ var31));
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1205474327) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (95487797 ^ var31)) {
                            int var47 = 1583867872 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 107207482
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (893139205 ^ var31)) {
                                var47 = 769108051 ^ var31;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean m2804(Packet<?> par0) {
        int var32;
        label268: {
            label294: {
                label281: {
                    var32 = 932427390 ^ 831919046 ^ 1518650146;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -469027630) {
                        var32 = 1009501197 ^ var32;
                        Packet var2 = par0;
                        byte var5 = var2 instanceof C02PacketUseEntity;
                        if (var5 != (1621795479 ^ var32)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 89461947) {
                                var32 = 670874094 ^ var32;
                                return (boolean)((byte)(1196825464 ^ var32));
                            }
                            break label281;
                        }

                        label263:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                case 189463470:
                                    var32 ^= 1447149484;
                                case 1826113355:
                                    Packet var7 = par0;
                                    byte var8 = var7 instanceof C07PacketPlayerDigging;
                                    if (var8 != (921378107 ^ var32)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1218909735) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1218909735) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2080477925 ^ var32)) {
                                                    int var41 = 675233857 ^ var32;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -423862624
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                            == (953701840 ^ var32)) {
                                                        var41 = 1953699423 ^ var32;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var32 = 251951832 ^ var32;
                                        Packet var20 = par0;
                                        C07PacketPlayerDigging var21 = (C07PacketPlayerDigging)var20;
                                        C07PacketPlayerDigging.Action var22 = var21.getStatus();
                                        C07PacketPlayerDigging.Action var3 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                                        if (var22 != var3) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -814006503) {
                                                break label294;
                                            }

                                            var32 = 1969183411 ^ var32;
                                            byte var61 = (byte)(1286618449 ^ var32);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1703012994) {
                                                break label268;
                                            }

                                            var32 = 293172187 ^ var32;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var32) != 95835620) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var27) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var32)) {
                                                    case -350168654:
                                                        var32 = m2816(var32, 1871417555);
                                                        break;
                                                    case -297110438:
                                                        var32 = 1864811886 ^ var32;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1753456855) {
                                                var32 = 1301721430 ^ var32;
                                                return (boolean)var61;
                                            }
                                            break label281;
                                        }

                                        var32 = m2816(var32, 61656522);
                                        byte var23 = (byte)(977513001 ^ var32);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -769830583) {
                                            var32 = 1161466010 ^ var32;
                                            return (boolean)var23;
                                        }
                                    } else {
                                        var32 = 97357114 ^ var32;
                                        Packet var9 = par0;
                                        byte var10 = var9 instanceof C08PacketPlayerBlockPlacement;
                                        if (var10 == (858165249 ^ var32)) {
                                            var32 = 2140400213 ^ var32;
                                            return (boolean)((byte)(1286961748 ^ var32));
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1724612599) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1724612599) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1227826818 ^ var32)) {
                                                    int var54 = 1444233429 ^ var32;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -297110438
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                            == (361906677 ^ var32)) {
                                                        var54 = 2076850749 ^ var32;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var32 = 1021225659 ^ var32;
                                        Packet var11 = par0;
                                        C08PacketPlayerBlockPlacement var12 = (C08PacketPlayerBlockPlacement)var11;
                                        ItemStack var13 = var12.getStack();
                                        ItemStack var4 = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 2143409616) {
                                            var32 = 184477072 ^ var32;
                                            ItemStack var14 = var4;
                                            if (var14 != null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 674691408) {
                                                    break label281;
                                                }

                                                var32 = 1306869569 ^ var32;
                                                ItemStack var15 = var4;
                                                Item var16 = var15.getItem();
                                                byte var17 = var16 instanceof ItemSword;
                                                if (var17 != (1222893675 ^ var32)) {
                                                    var32 = m2816(var32, 51953722);
                                                    byte var18 = (byte)(1274749009 ^ var32);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1608057482) {
                                                        var32 = 612590028 ^ var32;
                                                        return (boolean)var18;
                                                    }
                                                    break label294;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1193214810) {
                                                    break label268;
                                                }

                                                var32 = 1269986356 ^ var32;
                                            } else {
                                                var32 = 106384245 ^ var32;
                                            }

                                            byte var60 = (byte)(55678046 ^ var32);
                                            label241:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 445424376) {
                                                label247:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                        case 52197448:
                                                            var32 ^= 297116273;
                                                            break label247;
                                                        case 98622629:
                                                            break;
                                                        case 1056446448:
                                                            break label247;
                                                        case 1783340714:
                                                        default:
                                                            break label241;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var32) != 77216285) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var28) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var32)) {
                                                        case -1759399568:
                                                            var32 = 226673692 ^ var32;
                                                            break;
                                                        case -423862624:
                                                            var32 = 61962726 ^ var32;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -80244336) {
                                                    var32 = 1881060271 ^ var32;
                                                    return (boolean)var60;
                                                }
                                                break label263;
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1759399568) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (915083538 ^ var32)) {
                                                    int var47 = 1321818527 ^ var32;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 445424376
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                            == (1521669848 ^ var32)) {
                                                        var47 = 546506644 ^ var32;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    break label263;
                                case 1034544338:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -70658661) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1714571402 ^ var32));

                                    int var10000 = 676819313 ^ var32;
                                    throw new IllegalAccessException("double");
                                case 1233514667:
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -350168654) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1639739552 ^ var32)) {
                            int var49 = 1861130401 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 2143409616
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1593540823 ^ var32)) {
                                var49 = 1465523443 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -80244336
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1094879418 ^ var32)) {
                                    var49 = 1949418560 ^ var32;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -469027630
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2015332038 ^ var32)) {
                                        var49 = 1643306213 ^ var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -769830583
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1433295457 ^ var32)) {
                                            var49 = 596200768 ^ var32;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 89461947) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (75474559 ^ var32)) {
                        int var56 = 1774128432 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 674691408
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1081642182 ^ var32)) {
                            var56 = 828078115 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1753456855
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (123913228 ^ var32)) {
                                var56 = 956051425 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1705759394
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1461387725 ^ var32)) {
                                    var56 = 1361329314 ^ var32;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -814006503) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1025646016 ^ var32)) {
                    int var45 = 1017210457 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1608057482
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (787288975 ^ var32)) {
                        var45 = 950638274 ^ var32;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1193214810) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1840353978 ^ var32)) {
                int var43 = 1945226191 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1703012994
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (60512802 ^ var32)) {
                    var43 = 326361249 ^ var32;
                    throw new IOException("double");
                }
            }
        }
    }

    private boolean m2805() {
        int var15;
        label109: {
            var15 = 1611222697 ^ 1750886601 ^ 1518650146;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1769002478) {
                var15 ^= 2118605270;
                C442 var1 = this;
                C297 var2 = var1.weaponsOnly;
                byte var3 = var2.isEnabled();
                if (var3 == (748076180 ^ var15)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1689642145) {
                        var15 = 1681000744 ^ var15;
                        return (boolean)((byte)(1218753981 ^ var15));
                    }
                    break label109;
                }

                label96:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                        case 107225544:
                            var15 ^= 2081418862;
                        case 1667606946:
                            byte var4 = C88.hasRawUnbreakingEnchant();
                            if (var4 != (1352225530 ^ var15)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2067097646) {
                                    var15 = 160599283 ^ var15;
                                    return (boolean)((byte)(1493949960 ^ var15));
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2067097646) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (364744013 ^ var15)) {
                                        int var20 = 691755737 ^ var15;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -125371391
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1116798827 ^ var15)) {
                                            var20 = 844919702 ^ var15;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var15 = m2816(var15, 1133375269);
                            C442 var5 = this;
                            C297 var6 = var5.allowTools;
                            byte var7 = var6.isEnabled();
                            if (var7 == (320126431 ^ var15)) {
                                var15 = m2816(var15, 1624198298);
                                return (boolean)((byte)(1943793989 ^ var15));
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1733955848) {
                                var15 ^= 987756878;
                                byte var8 = C88.isHoldingTool();
                                if (var8 == (701187217 ^ var15)) {
                                    var15 = m2816(var15, 1511044564);
                                    return (boolean)((byte)(1943793989 ^ var15));
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1314530441) {
                                    var15 = 383490833 ^ var15;
                                    return (boolean)((byte)(1058070401 ^ var15));
                                }
                            }
                            break label109;
                        case 1786969599:
                        default:
                            break label96;
                        case 1947343585:
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1769002478) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (2000658332 ^ var15));

            int var10000 = 653386532 ^ var15;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1629517269) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (578482444 ^ var15)) {
                int var22 = 980520117 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1733955848
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (705340731 ^ var15)) {
                    var22 = 220746952 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1314530441
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (532755274 ^ var15)) {
                        var22 = 1073397039 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1689642145
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1841627273 ^ var15)) {
                            var22 = 192042836 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1160097250
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1985122756 ^ var15)) {
                                var22 = 552951130 ^ var15;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onPacketSendEvent(C57 par0) {
        int var28;
        label144: {
            label143: {
                label142: {
                    var28 = 1609755529 ^ 1977817025 ^ 1518650146;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -2069234861) {
                        var28 ^= 1309217908;
                        C442 var2 = this;
                        byte var5 = var2.isEnabled();
                        if (var5 == (1050422046 ^ var28)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -186558223) {
                                var28 = 651586723 ^ var28;
                                return;
                            }
                        } else {
                            var28 = m2816(var28, 778431798);
                            C57 var6 = par0;
                            Packet var7 = var6.getPacket();
                            Packet var4 = var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -2016530112) {
                                break label142;
                            }

                            var28 = 2023532648 ^ var28;
                            C442 var8 = this;
                            Packet var3 = var4;
                            byte var9 = var8.m2804(var3);
                            if (var9 != (1751477824 ^ var28)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1126920707) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1126920707) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1343524039 ^ var28));

                                    int var43 = 1213462253 ^ var28;
                                    throw new RuntimeException("double");
                                }

                                var28 = 1334928067 ^ var28;
                                C442 var10 = this;
                                byte var19 = (byte)(670305411 ^ var28);
                                var10.m2801(var19);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1067475993) {
                                    break label144;
                                }

                                var28 = 824481950 ^ var28;
                                C442 var11 = this;
                                byte var20 = (byte)(382768157 ^ var28);
                                var11.f2778 = var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1232822040) {
                                    var28 = 1854576159 ^ var28;
                                    C442 var12 = this;
                                    var12.m2799();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1026551789) {
                                        var28 = 1622640578 ^ var28;
                                        return;
                                    }
                                    break label143;
                                }
                                break label142;
                            }

                            var28 = 1947894798 ^ var28;
                            Packet var13 = var4;
                            byte var14 = var13 instanceof C03PacketPlayer;
                            if (var14 == (478145102 ^ var28)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                        case 121096584:
                                            var28 = 1726903789 ^ var28;
                                            return;
                                        case 396539248:
                                            return;
                                        case 936508275:
                                        default:
                                            break label143;
                                        case 1416866937:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -469806480) {
                                break label144;
                            }

                            var28 = 1396087681 ^ var28;
                            C442 var15 = this;
                            int var16 = var15.f2775;
                            if (var16 != (1330213327 ^ var28)) {
                                var28 = 903409260 ^ var28;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 2051772026) {
                                var28 = 223286275 ^ var28;
                                C442 var17 = this;
                                Packet var21 = var4;
                                boolean var18 = var17.m2800(var21);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 271789666) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 271789666) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (241995837 ^ var28));

                                    int var37 = 1293826319 ^ var28;
                                    throw new IOException("double");
                                }

                                var28 = 949484143 ^ var28;
                                return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -2069234861) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (224902651 ^ var28)) {
                            int var10000 = 2028935218 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -186558223
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (900255844 ^ var28)) {
                                var10000 = 1415794364 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 2051772026
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (581408640 ^ var28)) {
                                    var10000 = 2089687292 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1034797592
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (698600218 ^ var28)) {
                                        var10000 = 1393150173 ^ var28;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1232822040) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2127442339 ^ var28)) {
                        int var44 = 1457838002 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -2016530112
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1868967631 ^ var28)) {
                            var44 = 819809713 ^ var28;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -949211648) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1820076925 ^ var28)) {
                    int var38 = 529782459 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1026551789
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2133096345 ^ var28)) {
                        var38 = 1751582943 ^ var28;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -728957669) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (359043010 ^ var28)) {
                int var40 = 1540950930 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -469806480
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (65299856 ^ var28)) {
                    var40 = 1450175862 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1067475993
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (252991202 ^ var28)) {
                        var40 = 834444120 ^ var28;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onTickEvent(C322 par0) {
        int var187 = 264047818 ^ 315773524 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 1063054818) {
            var187 = 2035862116 ^ var187;
            C442 var2 = this;
            byte var29 = var2.isEnabled();
            if (var29 == (1051940824 ^ var187)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -174407999) {
                    var187 = 2053634031 ^ var187;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != -174407999) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != (1679182928 ^ var187));

                    int var288 = 330066951 ^ var187;
                    throw new IllegalAccessException("double");
                }
            } else {
                label1060: {
                    label966: {
                        label965: {
                            label1050: {
                                label963: {
                                    label962: {
                                        label1051: {
                                            label1061: {
                                                label958: {
                                                    label957: {
                                                        label956: {
                                                            label955: {
                                                                label954: {
                                                                    label953: {
                                                                        label952: {
                                                                            label951: {
                                                                                label1004: {
                                                                                    var187 = 905216426 ^ var187;
                                                                                    Minecraft var30 = f2773;
                                                                                    EntityPlayerSP var31 = var30.thePlayer;
                                                                                    if (var31 == null) {
                                                                                        label818:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var187
                                                                                            )) {
                                                                                                case 98247739:
                                                                                                    var187 = 1068895517
                                                                                                        ^ var187;
                                                                                                    return;
                                                                                                case 244662917:
                                                                                                    break;
                                                                                                case 303426153:
                                                                                                default:
                                                                                                    break label818;
                                                                                                case 1191500931:
                                                                                                    return;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        label1005: {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != 1514058640) {
                                                                                                break label1004;
                                                                                            }

                                                                                            var187 ^= 1374477862;
                                                                                            Minecraft var32 = f2773;
                                                                                            WorldClient var33 = var32.theWorld;
                                                                                            if (var33 == null) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -715636062) {
                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 1109425931
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            == (
                                                                                                                639736845
                                                                                                                    ^ var187
                                                                                                            )) {
                                                                                                            int var282 = 1955328485
                                                                                                                ^ var187;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var187
                                                                                                                    )
                                                                                                                    == -715636062
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var187
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1904051081
                                                                                                                            ^ var187
                                                                                                                    )) {
                                                                                                                var282 = 1457071109
                                                                                                                    ^ var187;
                                                                                                                throw new IOException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                var187 = 1851446075
                                                                                                    ^ var187;
                                                                                                return;
                                                                                            }

                                                                                            label947:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var187
                                                                                                )) {
                                                                                                    case 262879881:
                                                                                                        var187 ^= 1888165390;
                                                                                                    case 1518459196:
                                                                                                        break label947;
                                                                                                    case 1774256910:
                                                                                                        break;
                                                                                                    case 1873460608:
                                                                                                    default:
                                                                                                        break label951;
                                                                                                }
                                                                                            }

                                                                                            C322 var34 = par0;
                                                                                            byte var35 = var34.isPre();
                                                                                            if (var35
                                                                                                == (706745946 ^ var187)
                                                                                                )
                                                                                             {
                                                                                                var187 = m2816(
                                                                                                    var187, 1113856443
                                                                                                );
                                                                                                return;
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != 1359000273) {
                                                                                                break label952;
                                                                                            }

                                                                                            var187 ^= 1491418628;
                                                                                            C442 var36 = this;
                                                                                            var36.m2808();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -1775680781) {
                                                                                                break label953;
                                                                                            }

                                                                                            var187 = 1831044168
                                                                                                ^ var187;
                                                                                            C442 var37 = this;
                                                                                            byte var3 = (byte)(
                                                                                                535211030 ^ var187
                                                                                            );
                                                                                            var37.m2801(var3);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -13279056) {
                                                                                                break label954;
                                                                                            }

                                                                                            var187 = 650304942 ^ var187;
                                                                                            C442 var38 = this;
                                                                                            byte var123 = (byte)(
                                                                                                958689720 ^ var187
                                                                                            );
                                                                                            var38.f2777 = (boolean)var123;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -920416831) {
                                                                                                break label953;
                                                                                            }

                                                                                            var187 = 1602215392
                                                                                                ^ var187;
                                                                                            C361 var39 = C361.INSTANCE;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != 853369539) {
                                                                                                break label955;
                                                                                            }

                                                                                            var187 = 1931763597
                                                                                                ^ var187;
                                                                                            C344 var40 = var39.getModuleCollection();
                                                                                            Class<C405> var124 = C405.class;
                                                                                            C73 var41 = var40.getModule(
                                                                                                var124
                                                                                            );
                                                                                            C405 var42 = (C405)var41;
                                                                                            C405 var12 = var42;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -1409311064) {
                                                                                                break label952;
                                                                                            }

                                                                                            byte var122;
                                                                                            label985: {
                                                                                                var187 ^= 341852717;
                                                                                                C405 var43 = var12;
                                                                                                if (var43 != null) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        != 150835136) {
                                                                                                        break label953;
                                                                                                    }

                                                                                                    var187 ^= 83164683;
                                                                                                    C405 var44 = var12;
                                                                                                    byte var45 = var44.isEnabled();
                                                                                                    if (var45
                                                                                                        != (
                                                                                                            99307507
                                                                                                                ^ var187
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != 794460056
                                                                                                            )
                                                                                                         {
                                                                                                            break label1051;
                                                                                                        }

                                                                                                        var187 ^= 1569833510;
                                                                                                        C405 var46 = var12;
                                                                                                        byte var47 = var46.isReady();
                                                                                                        if (var47
                                                                                                            != (
                                                                                                                1484426709
                                                                                                                    ^ var187
                                                                                                            )) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != -1009488214
                                                                                                                )
                                                                                                             {
                                                                                                                break label1050;
                                                                                                            }

                                                                                                            var187 ^= 995201947;
                                                                                                            var122 = (byte)(
                                                                                                                1663770191
                                                                                                                    ^ var187
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 425259635
                                                                                                                )
                                                                                                             {
                                                                                                                break label965;
                                                                                                            }

                                                                                                            var187 = 1073204771
                                                                                                                ^ var187;

                                                                                                            try {
                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var187
                                                                                                                    )
                                                                                                                    != 65769231
                                                                                                                    )
                                                                                                                 {
                                                                                                                    throw null;
                                                                                                                }

                                                                                                                throw new IllegalAccessException();
                                                                                                            } catch (IllegalAccessException var190) {
                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                    var187
                                                                                                                )) {
                                                                                                                    case -421100694:
                                                                                                                        var187 = 1916401519
                                                                                                                            ^ var187;
                                                                                                                        break;
                                                                                                                    case 654689505:
                                                                                                                        var187 = m2816(
                                                                                                                            var187,
                                                                                                                            168140702
                                                                                                                        );
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "Error in hash"
                                                                                                                        );
                                                                                                                }
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 1999190033
                                                                                                                )
                                                                                                             {
                                                                                                                break label965;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var187
                                                                                                                )) {
                                                                                                                    case 182179190:
                                                                                                                        var187 ^= 2045504296;
                                                                                                                    case 373339194:
                                                                                                                        break label985;
                                                                                                                    case 750161011:
                                                                                                                        break;
                                                                                                                    case 1274731797:
                                                                                                                    default:
                                                                                                                        break label1060;
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        var187 = m2816(
                                                                                                            var187,
                                                                                                            2064036986
                                                                                                        );
                                                                                                    } else {
                                                                                                        var187 = 647460444
                                                                                                            ^ var187;
                                                                                                    }
                                                                                                } else {
                                                                                                    var187 = m2816(
                                                                                                        var187,
                                                                                                        576948311
                                                                                                    );
                                                                                                }

                                                                                                var122 = (byte)(
                                                                                                    595343791 ^ var187
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != 467783033) {
                                                                                                    break label956;
                                                                                                }

                                                                                                var187 = 1953691013
                                                                                                    ^ var187;
                                                                                            }

                                                                                            byte var13 = var122;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -1200201390) {
                                                                                                break label951;
                                                                                            }

                                                                                            var187 ^= 889284378;
                                                                                            byte var48 = var13;
                                                                                            if (var48
                                                                                                == (1645194032 ^ var187)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != 276650371) {
                                                                                                    break label952;
                                                                                                }

                                                                                                var187 ^= 1477431681;
                                                                                                Minecraft var49 = f2773;
                                                                                                PlayerControllerMP var50 = var49.playerController;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -805055095) {
                                                                                                    break label1051;
                                                                                                }

                                                                                                var187 = 1452992897
                                                                                                    ^ var187;
                                                                                                byte var51 = var50.getIsHittingBlock();
                                                                                                label918:
                                                                                                if (var51
                                                                                                    == (
                                                                                                        1822069552
                                                                                                            ^ var187
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        != 1691654531) {
                                                                                                        break label962;
                                                                                                    }

                                                                                                    var187 = 575205143
                                                                                                        ^ var187;
                                                                                                    Minecraft var52 = f2773;
                                                                                                    EntityPlayerSP var53 = var52.thePlayer;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        != 1989402938) {
                                                                                                        break label953;
                                                                                                    }

                                                                                                    var187 ^= 2094183210;
                                                                                                    byte var54 = var53.isUsingItem();
                                                                                                    if (var54
                                                                                                        != (
                                                                                                            838913805
                                                                                                                ^ var187
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -1878624151
                                                                                                            )
                                                                                                         {
                                                                                                            break label953;
                                                                                                        }

                                                                                                        var187 = 1850339145
                                                                                                            ^ var187;
                                                                                                        Minecraft var55 = f2773;
                                                                                                        EntityPlayerSP var56 = var55.thePlayer;
                                                                                                        byte var57 = var56.isBlocking();
                                                                                                        if (var57
                                                                                                            == (
                                                                                                                1548296260
                                                                                                                    ^ var187
                                                                                                            )) {
                                                                                                            var187 = 2038360252
                                                                                                                ^ var187;
                                                                                                            break label918;
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -498531806
                                                                                                            )
                                                                                                         {
                                                                                                            break label962;
                                                                                                        }

                                                                                                        var187 = 520988592
                                                                                                            ^ var187;
                                                                                                    } else {
                                                                                                        label914:
                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var187
                                                                                                            )) {
                                                                                                                case 14787369:
                                                                                                                    var187 ^= 1900300537;
                                                                                                                case 1008456608:
                                                                                                                    break label914;
                                                                                                                case 1230446732:
                                                                                                                default:
                                                                                                                    break label963;
                                                                                                                case 1819267480:
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    C442 var58 = this;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        != 438583202) {
                                                                                                        break label958;
                                                                                                    }

                                                                                                    var187 ^= 1828017352;
                                                                                                    byte var59 = var58.m2805();
                                                                                                    if (var59
                                                                                                        == (
                                                                                                            800183100
                                                                                                                ^ var187
                                                                                                        )) {
                                                                                                        var187 ^= 176561092;
                                                                                                    } else {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != 2106497505
                                                                                                            )
                                                                                                         {
                                                                                                            break label952;
                                                                                                        }

                                                                                                        var187 ^= 427947489;
                                                                                                        Minecraft var60 = f2773;
                                                                                                        WorldClient var61 = var60.theWorld;
                                                                                                        List var62 = var61.loadedEntityList;
                                                                                                        Stream var63 = var62.stream();
                                                                                                        Predicate var125 = par0x -> {
                                                                                                            int var5x = 307103982
                                                                                                                ^ 805684148
                                                                                                                ^ 1584638146;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var5x
                                                                                                                )
                                                                                                                == -507306813
                                                                                                                )
                                                                                                             {
                                                                                                                var5x = 1795212455
                                                                                                                    ^ var5x;
                                                                                                                Entity var1 = par0x;
                                                                                                                return var1 instanceof EntityPlayer;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var5x
                                                                                                                        )
                                                                                                                        != -1178256904
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var5x
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1214269941
                                                                                                                            ^ var5x
                                                                                                                    )) {
                                                                                                                    int var10000x = 1873270430
                                                                                                                        ^ var5x;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var5x
                                                                                                                            )
                                                                                                                            == -507306813
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var5x
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1207281253
                                                                                                                                    ^ var5x
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var10000x = 231554064
                                                                                                                            ^ var5x;
                                                                                                                        throw new RuntimeException();
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        };
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -1316931863
                                                                                                            )
                                                                                                         {
                                                                                                            break label1050;
                                                                                                        }

                                                                                                        var187 ^= 1870688144;
                                                                                                        Stream var64 = var63.filter(
                                                                                                            var125
                                                                                                        );
                                                                                                        Function var126 = par0x -> {
                                                                                                            int var5x = 109780107
                                                                                                                ^ 1250330289
                                                                                                                ^ 1584638146;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var5x
                                                                                                                )
                                                                                                                == -1812883520
                                                                                                                )
                                                                                                             {
                                                                                                                var5x = 1264546042
                                                                                                                    ^ var5x;
                                                                                                                Entity var1 = par0x;
                                                                                                                return (EntityPlayer)var1;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var5x
                                                                                                                        )
                                                                                                                        != -922087406
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var5x
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1655721339
                                                                                                                            ^ var5x
                                                                                                                    )) {
                                                                                                                    int var10000x = 1587541364
                                                                                                                        ^ var5x;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var5x
                                                                                                                            )
                                                                                                                            == -1812883520
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var5x
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1890030376
                                                                                                                                    ^ var5x
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var10000x = 1593726712
                                                                                                                            ^ var5x;
                                                                                                                        throw new IllegalAccessException();
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        };
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -847099286
                                                                                                            )
                                                                                                         {
                                                                                                            break label1005;
                                                                                                        }

                                                                                                        var187 = 742128638
                                                                                                            ^ var187;
                                                                                                        Stream var65 = var64.map(
                                                                                                            var126
                                                                                                        );
                                                                                                        C442 var127 = this;
                                                                                                        Predicate var128 = var127::m2803;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -1403152997
                                                                                                            )
                                                                                                         {
                                                                                                            break label954;
                                                                                                        }

                                                                                                        var187 = 2051253485
                                                                                                            ^ var187;
                                                                                                        Stream var66 = var65.filter(
                                                                                                            var128
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != 2118169328
                                                                                                            )
                                                                                                         {
                                                                                                            break label1050;
                                                                                                        }

                                                                                                        var187 ^= 1821688286;
                                                                                                        Collector var129 = Collectors.toList();
                                                                                                        Object var67 = var66.collect(
                                                                                                            var129
                                                                                                        );
                                                                                                        List var68 = (List)var67;
                                                                                                        List var14 = var68;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != 451329027
                                                                                                            )
                                                                                                         {
                                                                                                            break label965;
                                                                                                        }

                                                                                                        var187 = 732406527
                                                                                                            ^ var187;
                                                                                                        List var69 = var14;
                                                                                                        byte var70 = var69.isEmpty();
                                                                                                        if (var70
                                                                                                            != (
                                                                                                                1224439167
                                                                                                                    ^ var187
                                                                                                            )) {
                                                                                                            var187 = 1842134407
                                                                                                                ^ var187;
                                                                                                        } else {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 1205578746
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != 1205578746
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            1895944430
                                                                                                                                ^ var187
                                                                                                                        )
                                                                                                                );

                                                                                                                int var230 = 640125413
                                                                                                                    ^ var187;
                                                                                                                throw new IOException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }

                                                                                                            var187 = 461315477
                                                                                                                ^ var187;
                                                                                                            Minecraft var71 = f2773;
                                                                                                            EntityPlayerSP var72 = var71.thePlayer;
                                                                                                            float var73 = var72.getEyeHeight();
                                                                                                            double var74 = var73;
                                                                                                            double var15 = var74;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != -1675409582
                                                                                                                )
                                                                                                             {
                                                                                                                while (true) {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != -1675409582
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            145738573
                                                                                                                                ^ var187
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var228 = 660941377
                                                                                                                            ^ var187;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                == -542974039
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    2058937292
                                                                                                                                        ^ var187
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var228 = 455224603
                                                                                                                                ^ var187;
                                                                                                                            throw new IllegalAccessException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }

                                                                                                            var187 = 397108236
                                                                                                                ^ var187;
                                                                                                            C442 var76 = this;
                                                                                                            Vec3 var77 = var76.f2776;
                                                                                                            double var130 = 0.0;
                                                                                                            double var5 = var15;
                                                                                                            double var8 = 0.0;
                                                                                                            Vec3 var78 = var77.addVector(
                                                                                                                var130,
                                                                                                                var5,
                                                                                                                var8
                                                                                                            );
                                                                                                            Vec3 var17 = var78;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 561538866
                                                                                                                )
                                                                                                             {
                                                                                                                break label1050;
                                                                                                            }

                                                                                                            var187 ^= 2051153427;
                                                                                                            Minecraft var4 = f2773;
                                                                                                            EntityPlayerSP var147 = var4.thePlayer;
                                                                                                            double var148 = var147.lastTickPosX;
                                                                                                            Minecraft var7 = f2773;
                                                                                                            EntityPlayerSP var163 = var7.thePlayer;
                                                                                                            double var164 = var163.lastTickPosY;
                                                                                                            double var10 = var15;
                                                                                                            double var166 = var164
                                                                                                                + var10;
                                                                                                            Minecraft var174 = f2773;
                                                                                                            EntityPlayerSP var175 = var174.thePlayer;
                                                                                                            double var176 = var175.lastTickPosZ;
                                                                                                            Vec3 var79 = new Vec3(
                                                                                                                var148,
                                                                                                                var166,
                                                                                                                var176
                                                                                                            );
                                                                                                            Vec3 var18 = var79;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != -211249239
                                                                                                                )
                                                                                                             {
                                                                                                                break label951;
                                                                                                            }

                                                                                                            var187 = 1453169746
                                                                                                                ^ var187;
                                                                                                            Minecraft var150 = f2773;
                                                                                                            EntityPlayerSP var151 = var150.thePlayer;
                                                                                                            double var152 = var151.posX;
                                                                                                            Minecraft var168 = f2773;
                                                                                                            EntityPlayerSP var169 = var168.thePlayer;
                                                                                                            double var170 = var169.posY;
                                                                                                            double var178 = var15;
                                                                                                            double var172 = var170
                                                                                                                + var178;
                                                                                                            Minecraft var180 = f2773;
                                                                                                            EntityPlayerSP var181 = var180.thePlayer;
                                                                                                            double var182 = var181.posZ;
                                                                                                            Vec3 var80 = new Vec3(
                                                                                                                var152,
                                                                                                                var172,
                                                                                                                var182
                                                                                                            );
                                                                                                            Vec3 var19 = var80;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 1199863099
                                                                                                                )
                                                                                                             {
                                                                                                                break label954;
                                                                                                            }

                                                                                                            var187 = 1634282584
                                                                                                                ^ var187;
                                                                                                            List var81 = var14;
                                                                                                            Iterator var82 = var81.iterator();
                                                                                                            Iterator var20 = var82;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 1288509432
                                                                                                                )
                                                                                                             {
                                                                                                                break label966;
                                                                                                            }

                                                                                                            var187 = 1175568596
                                                                                                                ^ var187;

                                                                                                            label907:
                                                                                                            while (true) {
                                                                                                                Iterator var83 = var20;
                                                                                                                byte var84 = var83.hasNext();
                                                                                                                if (var84
                                                                                                                    != (
                                                                                                                        1334338091
                                                                                                                            ^ var187
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 2084770138
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1051;
                                                                                                                    }

                                                                                                                    var187 ^= 982486792;
                                                                                                                    Iterator var85 = var20;
                                                                                                                    Object var86 = var85.next();
                                                                                                                    EntityPlayer var87 = (EntityPlayer)var86;
                                                                                                                    EntityPlayer var21 = var87;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != -1472239333
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label953;
                                                                                                                    }

                                                                                                                    var187 = 418117686
                                                                                                                        ^ var187;
                                                                                                                    EntityPlayer var88 = var21;
                                                                                                                    Vec3 var132 = var19;
                                                                                                                    double var89 = C277.distanceToBox(
                                                                                                                        var88,
                                                                                                                        var132
                                                                                                                    );
                                                                                                                    double var22 = var89;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 1868605611
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != 1868605611
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    587033286
                                                                                                                                        ^ var187
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var225 = 1556463723
                                                                                                                            ^ var187;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var187 = 1276744231
                                                                                                                        ^ var187;
                                                                                                                    double var91 = var22;
                                                                                                                    C442 var154 = this;
                                                                                                                    C61 var155 = var154.range;
                                                                                                                    Double var156 = var155.getValue();
                                                                                                                    double var157 = var156;
                                                                                                                    double var289;
                                                                                                                    int var93 = (
                                                                                                                                var289 = var91
                                                                                                                                    - var157
                                                                                                                            )
                                                                                                                            == 0.0
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var289
                                                                                                                                    < 0.0
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var93
                                                                                                                        > (
                                                                                                                            569739058
                                                                                                                                ^ var187
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != 262945169
                                                                                                                            )
                                                                                                                         {
                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var187
                                                                                                                                        )
                                                                                                                                        != 262945169
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        524514005
                                                                                                                                            ^ var187
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var223 = 1026299115
                                                                                                                                        ^ var187;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var187
                                                                                                                                            )
                                                                                                                                            == -528115821
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var187
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1645799642
                                                                                                                                                    ^ var187
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var223 = 1358081284
                                                                                                                                            ^ var187;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        var187 = 2079545222
                                                                                                                            ^ var187;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != -801733214
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label966;
                                                                                                                        }

                                                                                                                        var187 = 1480788721
                                                                                                                            ^ var187;

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                != 35749605
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IOException();
                                                                                                                        } catch (IOException var192) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var187
                                                                                                                            )) {
                                                                                                                                case -2028744958:
                                                                                                                                    var187 = 943661441
                                                                                                                                        ^ var187;
                                                                                                                                    break;
                                                                                                                                case 305058344:
                                                                                                                                    var187 = 1788379684
                                                                                                                                        ^ var187;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                != 1189790475
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label965;
                                                                                                                            }

                                                                                                                            var187 ^= 659896906;
                                                                                                                            continue;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    var187 = m2816(
                                                                                                                        var187,
                                                                                                                        606303363
                                                                                                                    );
                                                                                                                    EntityPlayer var94 = var21;
                                                                                                                    Vec3 var133 = var18;
                                                                                                                    double var95 = C277.distanceToBox(
                                                                                                                        var94,
                                                                                                                        var133
                                                                                                                    );
                                                                                                                    double var24 = var95;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 783785352
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label965;
                                                                                                                    }

                                                                                                                    var187 = 380661042
                                                                                                                        ^ var187;
                                                                                                                    EntityPlayer var97 = var21;
                                                                                                                    Vec3 var134 = var17;
                                                                                                                    double var98 = C277.distanceToBox(
                                                                                                                        var97,
                                                                                                                        var134
                                                                                                                    );
                                                                                                                    double var26 = var98;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != -1691028456
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1061;
                                                                                                                    }

                                                                                                                    var187 = 2057791396
                                                                                                                        ^ var187;
                                                                                                                    double var100 = var22;
                                                                                                                    double var159 = var24;
                                                                                                                    double var290;
                                                                                                                    int var102 = (
                                                                                                                                var290 = var100
                                                                                                                                    - var159
                                                                                                                            )
                                                                                                                            == 0.0
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var290
                                                                                                                                    < 0.0
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var102
                                                                                                                        >= (
                                                                                                                            1774319911
                                                                                                                                ^ var187
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != 1309657403
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label963;
                                                                                                                        }

                                                                                                                        var187 = 1995956125
                                                                                                                            ^ var187;
                                                                                                                        double var103 = var22;
                                                                                                                        double var161 = var26;
                                                                                                                        double var291;
                                                                                                                        int var105 = (
                                                                                                                                    var291 = var103
                                                                                                                                        - var161
                                                                                                                                )
                                                                                                                                == 0.0
                                                                                                                            ? 0
                                                                                                                            : (
                                                                                                                                var291
                                                                                                                                        < 0.0
                                                                                                                                    ? -1
                                                                                                                                    : 1
                                                                                                                            );
                                                                                                                        if (var105
                                                                                                                            >= (
                                                                                                                                523642554
                                                                                                                                    ^ var187
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var187 = m2816(
                                                                                                                                var187,
                                                                                                                                1983971127
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                != 1270271083
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label952;
                                                                                                                            }

                                                                                                                            label756:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var187
                                                                                                                                )) {
                                                                                                                                    case 206974199:
                                                                                                                                        var187 ^= 234062100;
                                                                                                                                        break label756;
                                                                                                                                    case 600576160:
                                                                                                                                        break;
                                                                                                                                    case 1062994917:
                                                                                                                                    default:
                                                                                                                                        break label958;
                                                                                                                                    case 1511599059:
                                                                                                                                        break label756;
                                                                                                                                }
                                                                                                                            }

                                                                                                                            try {
                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != 46284589
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    throw null;
                                                                                                                                }

                                                                                                                                throw new IllegalAccessException();
                                                                                                                            } catch (IllegalAccessException var191) {
                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                    var187
                                                                                                                                )) {
                                                                                                                                    case -528115821:
                                                                                                                                        var187 ^= 1058013345;
                                                                                                                                        break;
                                                                                                                                    case 606782667:
                                                                                                                                        var187 ^= 663087818;
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "Error in hash"
                                                                                                                                        );
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != 403018394
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1050;
                                                                                                                                }

                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var187
                                                                                                                                    )) {
                                                                                                                                        case 30481024:
                                                                                                                                            var187 ^= 210292856;
                                                                                                                                            continue label907;
                                                                                                                                        case 86679951:
                                                                                                                                            break;
                                                                                                                                        case 432830357:
                                                                                                                                            continue label907;
                                                                                                                                        case 1520072756:
                                                                                                                                        default:
                                                                                                                                            break label1004;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != -105826864
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var187
                                                                                                                                        )
                                                                                                                                        != -105826864
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        1205082386
                                                                                                                                            ^ var187
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var217 = 1623175126
                                                                                                                                ^ var187;
                                                                                                                            throw new IOException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var187 = 1239140510
                                                                                                                            ^ var187;
                                                                                                                    } else {
                                                                                                                        label898:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var187
                                                                                                                            )) {
                                                                                                                                case 183707730:
                                                                                                                                    break label898;
                                                                                                                                case 216513402:
                                                                                                                                    var187 ^= 1059854083;
                                                                                                                                    break label898;
                                                                                                                                case 1213883872:
                                                                                                                                default:
                                                                                                                                    break label952;
                                                                                                                                case 1406698458:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    C442 var106 = this;
                                                                                                                    C442 var135 = this;
                                                                                                                    int var136 = var135.m2802();
                                                                                                                    var106.f2778 = var136;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != -1217433310
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1051;
                                                                                                                    }

                                                                                                                    var187 = 1989851786
                                                                                                                        ^ var187;
                                                                                                                    C442 var107 = this;
                                                                                                                    int var108 = var107.f2778;
                                                                                                                    byte var137 = (byte)(
                                                                                                                        544691356
                                                                                                                            ^ var187
                                                                                                                    );
                                                                                                                    int var109 = var108
                                                                                                                        / var137;
                                                                                                                    byte var138 = (byte)(
                                                                                                                        544691386
                                                                                                                            ^ var187
                                                                                                                    );
                                                                                                                    int var110 = Math.min(
                                                                                                                        var109,
                                                                                                                        var138
                                                                                                                    );
                                                                                                                    int var28 = var110;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 62563697
                                                                                                                        )
                                                                                                                     {
                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != 606782667
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1848172575
                                                                                                                                        ^ var187
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var221 = 1152883977
                                                                                                                                    ^ var187;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var187
                                                                                                                                        )
                                                                                                                                        == 62563697
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var187
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1182688070
                                                                                                                                                ^ var187
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var221 = 42351258
                                                                                                                                        ^ var187;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    var187 = 607326972
                                                                                                                        ^ var187;
                                                                                                                    C442 var111 = this;
                                                                                                                    int var139 = var28;
                                                                                                                    var111.m2801(
                                                                                                                        var139
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 572666512
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var187
                                                                                                                                    )
                                                                                                                                    != 572666512
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var187
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1504646287
                                                                                                                                        ^ var187
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var220 = 879631649
                                                                                                                            ^ var187;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var187 = 1366215229
                                                                                                                        ^ var187;
                                                                                                                    C442 var112 = this;
                                                                                                                    byte var140 = (byte)(
                                                                                                                        1428851822
                                                                                                                            ^ var187
                                                                                                                    );
                                                                                                                    var112.f2777 = (boolean)var140;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != -1454087302
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1051;
                                                                                                                    }

                                                                                                                    var187 ^= 1998880071;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 276269377
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1060;
                                                                                                                    }

                                                                                                                    var187 = 875902652
                                                                                                                        ^ var187;

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var187
                                                                                                                            )
                                                                                                                            != 185844885
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new RuntimeException();
                                                                                                                    } catch (RuntimeException var189) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var187
                                                                                                                        )) {
                                                                                                                            case -1310835552:
                                                                                                                                var187 = 377679917
                                                                                                                                    ^ var187;
                                                                                                                                break;
                                                                                                                            case -228230317:
                                                                                                                                var187 = m2816(
                                                                                                                                    var187,
                                                                                                                                    2130024659
                                                                                                                                );
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IOException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var187
                                                                                                                        )
                                                                                                                        != 97107400
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label957;
                                                                                                                    }

                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var187
                                                                                                                        )) {
                                                                                                                            case 11379844:
                                                                                                                                var187 ^= 630128449;
                                                                                                                                break label907;
                                                                                                                            case 386086560:
                                                                                                                                break;
                                                                                                                            case 867660239:
                                                                                                                            default:
                                                                                                                                break label965;
                                                                                                                            case 1058959561:
                                                                                                                                break label907;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                var187 ^= 1790946003;
                                                                                                                break;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    var187 = 1236097992
                                                                                                        ^ var187;
                                                                                                }
                                                                                            } else {
                                                                                                var187 = m2816(
                                                                                                    var187, 1194877896
                                                                                                );
                                                                                            }

                                                                                            Minecraft var113 = f2773;
                                                                                            EntityPlayerSP var114 = var113.thePlayer;
                                                                                            byte var115 = var114.isDead;
                                                                                            if (var115
                                                                                                != (624412920 ^ var187)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != 700336065) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != 700336065
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != (
                                                                                                                988650082
                                                                                                                    ^ var187
                                                                                                            )
                                                                                                    );

                                                                                                    int var242 = 530961525
                                                                                                        ^ var187;
                                                                                                    throw new IOException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                var187 ^= 55951885;
                                                                                                C442 var116 = this;
                                                                                                byte var141 = (byte)(
                                                                                                    643959541 ^ var187
                                                                                                );
                                                                                                var116.m2801(var141);
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != 856709033) {
                                                                                                    break label1005;
                                                                                                }

                                                                                                var187 ^= 349782555;
                                                                                            } else {
                                                                                                label811:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var187
                                                                                                    )) {
                                                                                                        case 136065111:
                                                                                                            var187 ^= 395083798;
                                                                                                            break label811;
                                                                                                        case 144599233:
                                                                                                            break;
                                                                                                        case 280718464:
                                                                                                            break label811;
                                                                                                        case 887865310:
                                                                                                        default:
                                                                                                            break label957;
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            C442 var117 = this;
                                                                                            Vec3 var118 = var117.f2776;
                                                                                            Vec3 var184 = var118;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -1780856975) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != -1780856975
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        != (
                                                                                                            786399172
                                                                                                                ^ var187
                                                                                                        )
                                                                                                );

                                                                                                int var247 = 830996468
                                                                                                    ^ var187;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var187 = 641496304 ^ var187;
                                                                                            C442 var119 = this;
                                                                                            C442 var142 = this;
                                                                                            Vec3 var143 = var142.f2780;
                                                                                            Vec3 var144;
                                                                                            if (var143 != null) {
                                                                                                var187 = m2816(
                                                                                                    var187, 1460966036
                                                                                                );
                                                                                                C442 var146 = this;
                                                                                                var144 = var146.f2780;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != 480080978) {
                                                                                                    break label953;
                                                                                                }

                                                                                                var187 ^= 863158395;
                                                                                            } else {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -1539710736) {
                                                                                                    break label956;
                                                                                                }

                                                                                                var187 = 1195448484
                                                                                                    ^ var187;
                                                                                                var144 = var184;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -1640946222) {
                                                                                                    break label955;
                                                                                                }

                                                                                                label801:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var187
                                                                                                    )) {
                                                                                                        case 38778094:
                                                                                                            var187 ^= 719103929;
                                                                                                            break label801;
                                                                                                        case 569964174:
                                                                                                        default:
                                                                                                            break label1061;
                                                                                                        case 779312930:
                                                                                                            break label801;
                                                                                                        case 1591425404:
                                                                                                    }
                                                                                                }

                                                                                                try {
                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var187
                                                                                                        )
                                                                                                        != 178463951) {
                                                                                                        throw null;
                                                                                                    }

                                                                                                    throw new RuntimeException();
                                                                                                } catch (RuntimeException var188) {
                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                        var187
                                                                                                    )) {
                                                                                                        case -925624293:
                                                                                                            var187 = m2816(
                                                                                                                var187,
                                                                                                                1131131809
                                                                                                            );
                                                                                                            break;
                                                                                                        case -542974039:
                                                                                                            var187 = m2816(
                                                                                                                var187,
                                                                                                                25520983
                                                                                                            );
                                                                                                            break;
                                                                                                        default:
                                                                                                            throw new IOException(
                                                                                                                "Error in hash"
                                                                                                            );
                                                                                                    }
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -745962223) {
                                                                                                    break label953;
                                                                                                }

                                                                                                var187 = m2816(
                                                                                                    var187, 1250975315
                                                                                                );
                                                                                            }

                                                                                            var119.f2779 = var144;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == -2029291637) {
                                                                                                var187 = 1805056171
                                                                                                    ^ var187;
                                                                                                C442 var120 = this;
                                                                                                Vec3 var145 = var184;
                                                                                                var120.f2780 = var145;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    != -608390448) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                != -608390448
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            != (
                                                                                                                357600757
                                                                                                                    ^ var187
                                                                                                            )
                                                                                                    );

                                                                                                    int var246 = 2111233665
                                                                                                        ^ var187;
                                                                                                    throw new RuntimeException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                var187 = 505926304
                                                                                                    ^ var187;
                                                                                                C442 var121 = this;
                                                                                                var121.m2799();
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == 713172944) {
                                                                                                    var187 = 1830046491
                                                                                                        ^ var187;
                                                                                                    return;
                                                                                                }
                                                                                                break label958;
                                                                                            }
                                                                                            break label957;
                                                                                        }
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                != -847099286
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == (2121860276 ^ var187)) {
                                                                                            int var286 = 1274524578
                                                                                                ^ var187;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == 856709033
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == (
                                                                                                        370117895
                                                                                                            ^ var187
                                                                                                    )) {
                                                                                                var286 = 471448766
                                                                                                    ^ var187;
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
                                                                                                var187
                                                                                            )
                                                                                            != -2028744958
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var187
                                                                                        )
                                                                                        == (959520020 ^ var187)) {
                                                                                        int var284 = 163827773 ^ var187;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == 1514058640
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == (755446564 ^ var187)
                                                                                            )
                                                                                         {
                                                                                            var284 = 1080160565
                                                                                                ^ var187;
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
                                                                                            var187
                                                                                        )
                                                                                        != -1200201390
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    == (994225698 ^ var187)) {
                                                                                    int var258 = 1164077443 ^ var187;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == -211249239
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == (1646875302 ^ var187)) {
                                                                                        var258 = 728035939 ^ var187;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    != -1409311064
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var187
                                                                                )
                                                                                == (146193542 ^ var187)) {
                                                                                int var276 = 494899399 ^ var187;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var187
                                                                                        )
                                                                                        == 1270271083
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var187
                                                                                        )
                                                                                        == (1350876035 ^ var187)) {
                                                                                    var276 = 988259356 ^ var187;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == 1359000273
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == (848886031 ^ var187)) {
                                                                                        var276 = 600172505 ^ var187;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == 2106497505
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == (615813898 ^ var187)
                                                                                            )
                                                                                         {
                                                                                            var276 = 2104303696
                                                                                                ^ var187;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == -925624293
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == (
                                                                                                        1188885386
                                                                                                            ^ var187
                                                                                                    )) {
                                                                                                var276 = 583588798
                                                                                                    ^ var187;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        == 276650371
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        == (
                                                                                                            898234965
                                                                                                                ^ var187
                                                                                                        )) {
                                                                                                    var276 = 1919362969
                                                                                                        ^ var187;
                                                                                                    throw new IllegalAccessException(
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

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                                != -745962223
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                            == (182360004 ^ var187)) {
                                                                            int var267 = 122630749 ^ var187;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    == -1878624151
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    == (239356738 ^ var187)) {
                                                                                var267 = 2133257289 ^ var187;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var187
                                                                                        )
                                                                                        == -920416831
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var187
                                                                                        )
                                                                                        == (885025709 ^ var187)) {
                                                                                    var267 = 31275017 ^ var187;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == 1989402938
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var187
                                                                                            )
                                                                                            == (802416407 ^ var187)) {
                                                                                        var267 = 1108824322 ^ var187;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == -1472239333
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var187
                                                                                                )
                                                                                                == (1729942547 ^ var187)
                                                                                            )
                                                                                         {
                                                                                            var267 = 195842343 ^ var187;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == 480080978
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var187
                                                                                                    )
                                                                                                    == (
                                                                                                        618520115
                                                                                                            ^ var187
                                                                                                    )) {
                                                                                                var267 = 263206382
                                                                                                    ^ var187;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        == -1775680781
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var187
                                                                                                        )
                                                                                                        == (
                                                                                                            1231938544
                                                                                                                ^ var187
                                                                                                        )) {
                                                                                                    var267 = 761020788
                                                                                                        ^ var187;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            == 150835136
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var187
                                                                                                            )
                                                                                                            == (
                                                                                                                363367439
                                                                                                                    ^ var187
                                                                                                            )) {
                                                                                                        var267 = 635473332
                                                                                                            ^ var187;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                == -421100694
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var187
                                                                                                                )
                                                                                                                == (
                                                                                                                    1666825502
                                                                                                                        ^ var187
                                                                                                                )) {
                                                                                                            var267 = 148422179
                                                                                                                ^ var187;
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
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                            != -13279056
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        == (625099825 ^ var187)) {
                                                                        int var264 = 843785960 ^ var187;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                                == 1199863099
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                                == (1063716219 ^ var187)) {
                                                                            var264 = 1683456688 ^ var187;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    == -1403152997
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var187
                                                                                    )
                                                                                    == (908091344 ^ var187)) {
                                                                                var264 = 423604785 ^ var187;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        != 853369539
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                    == (402263000 ^ var187)) {
                                                                    int var262 = 1493497994 ^ var187;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                            == -1640946222
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                            == (826673869 ^ var187)) {
                                                                        var262 = 1450303174 ^ var187;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 467783033
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                == (2010736796 ^ var187)) {
                                                                int var260 = 469644653 ^ var187;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        == -1539710736
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        == (1021970060 ^ var187)) {
                                                                    var260 = 3871094 ^ var187;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 97107400) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                            == (913412389 ^ var187)) {
                                                            int var244 = 618010046 ^ var187;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                    == -2029291637
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                    == (304225127 ^ var187)) {
                                                                var244 = 626021188 ^ var187;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 713172944) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                        == (2065179166 ^ var187)) {
                                                        int var248 = 1686016655 ^ var187;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 438583202
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                == (375244268 ^ var187)) {
                                                            var248 = 1876553694 ^ var187;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != -1691028456) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != (1000461927 ^ var187));

                                            int var243 = 497030716 ^ var187;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 794460056) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (971280490 ^ var187)) {
                                                int var252 = 963211834 ^ var187;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -1483809927
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                        == (1554958622 ^ var187)) {
                                                    var252 = 1093695444 ^ var187;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -1217433310
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                            == (2077162313 ^ var187)) {
                                                        var252 = 631890389 ^ var187;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -805055095
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                == (480149574 ^ var187)) {
                                                            var252 = 45992663 ^ var187;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 2084770138
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                    == (971286808 ^ var187)) {
                                                                var252 = 913208805 ^ var187;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        == -1454087302
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                                        == (2090091298 ^ var187)) {
                                                                    var252 = 255625974 ^ var187;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 1691654531) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (698504893 ^ var187)) {
                                            int var250 = 1237703896 ^ var187;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -498531806
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (713970173 ^ var187)) {
                                                var250 = 1299387514 ^ var187;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 1309657403) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != (500949215 ^ var187));

                                int var218 = 1828662976 ^ var187;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 2118169328) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (425806150 ^ var187)) {
                                    int var237 = 1916602732 ^ var187;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -1009488214
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1561504003 ^ var187)) {
                                        var237 = 911292587 ^ var187;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -1316931863
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1107873536 ^ var187)) {
                                            var237 = 1090848452 ^ var187;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 403018394
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1824071943 ^ var187)) {
                                                var237 = 1874593484 ^ var187;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 561538866
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                        == (1055826203 ^ var187)) {
                                                    var237 = 2034495887 ^ var187;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 648348090) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (18416793 ^ var187)) {
                                int var231 = 367461583 ^ var187;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 783785352
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1116917911 ^ var187)) {
                                    var231 = 34307228 ^ var187;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 1189790475
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1171652655 ^ var187)) {
                                        var231 = 1690402968 ^ var187;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 425259635
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (2059672641 ^ var187)) {
                                            var231 = 1028715607 ^ var187;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 1999190033
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (550674929 ^ var187)) {
                                                var231 = 807273518 ^ var187;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == 451329027
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187)
                                                        == (1506885517 ^ var187)) {
                                                    var231 = 576886979 ^ var187;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 1288509432) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1939642821 ^ var187)) {
                            int var226 = 2104822572 ^ var187;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -801733214
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (505341351 ^ var187)) {
                                var226 = 774486608 ^ var187;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 276269377) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != (25093077 ^ var187));

                int var219 = 1429006702 ^ var187;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) != 1063054818) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (291022655 ^ var187)) {
                    int var10000 = 2038412491 ^ var187;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == -228230317
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var187) == (1631995079 ^ var187)) {
                        var10000 = 644605508 ^ var187;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onRender3DEvent(C365 par0) {
        int var516 = 562021099 ^ 307530593 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1299993923) {
            label692: {
                label608: {
                    label607: {
                        label606: {
                            label605: {
                                label604: {
                                    label603: {
                                        label693: {
                                            label684: {
                                                label597: {
                                                    label596: {
                                                        label595: {
                                                            label594: {
                                                                label593: {
                                                                    var516 = 379403280 ^ var516;
                                                                    C442 var2 = this;
                                                                    byte var27 = var2.isEnabled();
                                                                    if (var27 != (2134030008 ^ var516)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -107629117) {
                                                                            break label593;
                                                                        }

                                                                        var516 = 1563837378 ^ var516;
                                                                        C442 var28 = this;
                                                                        C53 var29 = var28.showPosition;
                                                                        String var3 = okupdxywqo(m2813(), var516);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 271035345) {
                                                                            break label594;
                                                                        }

                                                                        var516 = 1244117178 ^ var516;
                                                                        byte var30 = var29.is(var3);
                                                                        if (var30 != (1747144128 ^ var516)) {
                                                                            var516 = 268333096 ^ var516;
                                                                            return;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 1092251139) {
                                                                            break label595;
                                                                        }

                                                                        var516 = 2086249156 ^ var516;
                                                                        C442 var31 = this;
                                                                        byte var32 = var31.f2777;
                                                                        if (var32 == (343600900 ^ var516)) {
                                                                            var516 = m2816(var516, 1940378348);
                                                                            return;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -1546160096) {
                                                                            break label596;
                                                                        }

                                                                        var516 ^= 319342165;
                                                                        C442 var33 = this;
                                                                        Vec3 var34 = var33.f2779;
                                                                        if (var34 == null) {
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var516
                                                                                )) {
                                                                                    case 117113289:
                                                                                        var516 = 1622086841 ^ var516;
                                                                                        return;
                                                                                    case 1364354315:
                                                                                        break;
                                                                                    case 1545063310:
                                                                                    default:
                                                                                        break label597;
                                                                                    case 1732787525:
                                                                                        return;
                                                                                }
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 999377544) {
                                                                            break label596;
                                                                        }

                                                                        var516 = 1927896132 ^ var516;
                                                                        C442 var35 = this;
                                                                        Vec3 var36 = var35.f2780;
                                                                        if (var36 == null) {
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var516
                                                                                )) {
                                                                                    case 64833347:
                                                                                        var516 = 306596093 ^ var516;
                                                                                        return;
                                                                                    case 136576578:
                                                                                    default:
                                                                                        break label684;
                                                                                    case 326497942:
                                                                                        return;
                                                                                    case 1613092416:
                                                                                }
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -1394890581) {
                                                                            break label693;
                                                                        }

                                                                        var516 = 368999273 ^ var516;
                                                                        Minecraft var37 = f2773;
                                                                        GameSettings var38 = var37.gameSettings;
                                                                        int var39 = var38.thirdPersonView;
                                                                        if (var39 == (1617235580 ^ var516)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 52982755) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != 52982755
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (296737191 ^ var516)
                                                                                );

                                                                                int var586 = 1123833737 ^ var516;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var516 = 129512340 ^ var516;
                                                                            return;
                                                                        }

                                                                        var516 = m2816(var516, 451340390);
                                                                        C365 var40 = par0;
                                                                        float var41 = var40.getTicks();
                                                                        float var9 = var41;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -736153389) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != -736153389
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != (833650382 ^ var516)
                                                                            );

                                                                            int var585 = 338328588 ^ var516;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var516 = 1906770636 ^ var516;
                                                                        C442 var42 = this;
                                                                        Vec3 var43 = var42.f2780;
                                                                        double var44 = var43.xCoord;
                                                                        C442 var4 = this;
                                                                        Vec3 var196 = var4.f2779;
                                                                        double var197 = var196.xCoord;
                                                                        float var6 = var9;
                                                                        double var46 = m2807(var44, var197, var6);
                                                                        double var10 = var46;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 1495738032) {
                                                                            break label603;
                                                                        }

                                                                        var516 = 449931184 ^ var516;
                                                                        C442 var48 = this;
                                                                        Vec3 var49 = var48.f2780;
                                                                        double var50 = var49.yCoord;
                                                                        C442 var199 = this;
                                                                        Vec3 var200 = var199.f2779;
                                                                        double var201 = var200.yCoord;
                                                                        float var347 = var9;
                                                                        double var52 = m2807(var50, var201, var347);
                                                                        double var12 = var52;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -1884546256) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != -1884546256
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != (47061613 ^ var516)
                                                                            );

                                                                            int var582 = 1109603555 ^ var516;
                                                                            throw new IllegalAccessException("double");
                                                                        }

                                                                        var516 = 2047155929 ^ var516;
                                                                        C442 var54 = this;
                                                                        Vec3 var55 = var54.f2780;
                                                                        double var56 = var55.zCoord;
                                                                        C442 var203 = this;
                                                                        Vec3 var204 = var203.f2779;
                                                                        double var205 = var204.zCoord;
                                                                        float var348 = var9;
                                                                        double var58 = m2807(var56, var205, var348);
                                                                        double var14 = var58;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 1602547195) {
                                                                            break label604;
                                                                        }

                                                                        var516 = 1224145567 ^ var516;
                                                                        Minecraft var60 = f2773;
                                                                        EntityPlayerSP var61 = var60.thePlayer;
                                                                        float var62 = var61.getCollisionBorderSize();
                                                                        float var16 = var62;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != 406010113) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != 406010113
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != (776451182 ^ var516)
                                                                            );

                                                                            int var579 = 1326139202 ^ var516;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var516 = 633979701 ^ var516;
                                                                        Minecraft var63 = f2773;
                                                                        EntityPlayerSP var64 = var63.thePlayer;
                                                                        float var65 = var64.width;
                                                                        double var66 = var65;
                                                                        double var207 = 2.0;
                                                                        double var68 = var66 / var207;
                                                                        float var209 = var16;
                                                                        double var210 = var209;
                                                                        double var70 = var68 + var210;
                                                                        double var17 = var70;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == 914170024) {
                                                                            var516 = 1029814020 ^ var516;
                                                                            Minecraft var72 = f2773;
                                                                            EntityPlayerSP var73 = var72.thePlayer;
                                                                            float var74 = var73.height;
                                                                            float var193 = var16;
                                                                            float var75 = var74 + var193;
                                                                            double var76 = var75;
                                                                            double var19 = var76;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -579823479) {
                                                                                break label594;
                                                                            }

                                                                            var516 = 1432077242 ^ var516;
                                                                            double var78 = var10;
                                                                            Minecraft var212 = f2773;
                                                                            RenderManager var213 = var212.getRenderManager();
                                                                            double var214 = var213.renderPosX;
                                                                            double var80 = var78 - var214;
                                                                            double var21 = var80;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 2007926107) {
                                                                                break label605;
                                                                            }

                                                                            var516 = 913339109 ^ var516;
                                                                            double var82 = var12;
                                                                            Minecraft var216 = f2773;
                                                                            RenderManager var217 = var216.getRenderManager();
                                                                            double var218 = var217.renderPosY;
                                                                            double var84 = var82 - var218;
                                                                            double var23 = var84;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -1003679118) {
                                                                                break label606;
                                                                            }

                                                                            var516 = 658022831 ^ var516;
                                                                            double var86 = var14;
                                                                            Minecraft var220 = f2773;
                                                                            RenderManager var221 = var220.getRenderManager();
                                                                            double var222 = var221.renderPosZ;
                                                                            double var88 = var86 - var222;
                                                                            double var25 = var88;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -35119349) {
                                                                                break label596;
                                                                            }

                                                                            var516 = 882576544 ^ var516;
                                                                            C335.enableRenderState();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1496349194) {
                                                                                break label604;
                                                                            }

                                                                            var516 = 1728693473 ^ var516;
                                                                            float var90 = 1.5F;
                                                                            GL11.glLineWidth(var90);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1635671297) {
                                                                                break label605;
                                                                            }

                                                                            var516 = 502944805 ^ var516;
                                                                            float var91 = 0.3F;
                                                                            float var194 = 0.6F;
                                                                            float var224 = 1.0F;
                                                                            float var5 = 0.35F;
                                                                            GL11.glColor4f(var91, var194, var224, var5);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -1901265879) {
                                                                                break label607;
                                                                            }

                                                                            var516 = 1723616552 ^ var516;
                                                                            byte var92 = (byte)(1466553002 ^ var516);
                                                                            GL11.glBegin(var92);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -1152477846) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -1152477846
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (1279611800 ^ var516)
                                                                                );

                                                                                int var570 = 534115876 ^ var516;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var516 = 14369960 ^ var516;
                                                                            double var93 = var21;
                                                                            double var225 = var17;
                                                                            double var95 = var93 - var225;
                                                                            double var227 = var23;
                                                                            double var349 = var25;
                                                                            double var7 = var17;
                                                                            double var351 = var349 - var7;
                                                                            GL11.glVertex3d(var95, var227, var351);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -1114329046) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -1114329046
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (729069699 ^ var516)
                                                                                );

                                                                                int var569 = 1333666697 ^ var516;
                                                                                throw new IOException("double");
                                                                            }

                                                                            var516 = 1442567813 ^ var516;
                                                                            double var97 = var21;
                                                                            double var229 = var17;
                                                                            double var99 = var97 + var229;
                                                                            double var231 = var23;
                                                                            double var353 = var25;
                                                                            double var469 = var17;
                                                                            double var355 = var353 - var469;
                                                                            GL11.glVertex3d(var99, var231, var355);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 306840576) {
                                                                                break label597;
                                                                            }

                                                                            var516 = 396500333 ^ var516;
                                                                            double var101 = var21;
                                                                            double var233 = var17;
                                                                            double var103 = var101 + var233;
                                                                            double var235 = var23;
                                                                            double var357 = var25;
                                                                            double var471 = var17;
                                                                            double var359 = var357 + var471;
                                                                            GL11.glVertex3d(var103, var235, var359);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -1352994968) {
                                                                                break label606;
                                                                            }

                                                                            var516 = 1213878728 ^ var516;
                                                                            double var105 = var21;
                                                                            double var237 = var17;
                                                                            double var107 = var105 - var237;
                                                                            double var239 = var23;
                                                                            double var361 = var25;
                                                                            double var473 = var17;
                                                                            double var363 = var361 + var473;
                                                                            GL11.glVertex3d(var107, var239, var363);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -309829334) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -309829334
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (534315802 ^ var516)
                                                                                );

                                                                                int var568 = 682604133 ^ var516;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var516 = 565863822 ^ var516;
                                                                            double var109 = var21;
                                                                            double var241 = var17;
                                                                            double var111 = var109 - var241;
                                                                            double var243 = var23;
                                                                            double var365 = var19;
                                                                            double var245 = var243 + var365;
                                                                            double var367 = var25;
                                                                            double var475 = var17;
                                                                            double var369 = var367 - var475;
                                                                            GL11.glVertex3d(var111, var245, var369);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -530887333) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -530887333
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (1850805409 ^ var516)
                                                                                );

                                                                                int var567 = 325603295 ^ var516;
                                                                                throw new RuntimeException("double");
                                                                            }

                                                                            var516 = 747950735 ^ var516;
                                                                            double var113 = var21;
                                                                            double var247 = var17;
                                                                            double var115 = var113 + var247;
                                                                            double var249 = var23;
                                                                            double var371 = var19;
                                                                            double var251 = var249 + var371;
                                                                            double var373 = var25;
                                                                            double var477 = var17;
                                                                            double var375 = var373 - var477;
                                                                            GL11.glVertex3d(var115, var251, var375);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != -2063738590) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -2063738590
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (1734974173 ^ var516)
                                                                                );

                                                                                int var566 = 989359882 ^ var516;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var516 = 1505201536 ^ var516;
                                                                            double var117 = var21;
                                                                            double var253 = var17;
                                                                            double var119 = var117 + var253;
                                                                            double var255 = var23;
                                                                            double var377 = var19;
                                                                            double var257 = var255 + var377;
                                                                            double var379 = var25;
                                                                            double var479 = var17;
                                                                            double var381 = var379 + var479;
                                                                            GL11.glVertex3d(var119, var257, var381);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1229042976) {
                                                                                break label606;
                                                                            }

                                                                            var516 = 1764540991 ^ var516;
                                                                            double var121 = var21;
                                                                            double var259 = var17;
                                                                            double var123 = var121 - var259;
                                                                            double var261 = var23;
                                                                            double var383 = var19;
                                                                            double var263 = var261 + var383;
                                                                            double var385 = var25;
                                                                            double var481 = var17;
                                                                            double var387 = var385 + var481;
                                                                            GL11.glVertex3d(var123, var263, var387);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 2598107) {
                                                                                break label684;
                                                                            }

                                                                            var516 ^= 1201165412;
                                                                            GL11.glEnd();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1021642745) {
                                                                                break label693;
                                                                            }

                                                                            var516 = 1226230020 ^ var516;
                                                                            float var125 = 0.3F;
                                                                            float var195 = 0.6F;
                                                                            float var265 = 1.0F;
                                                                            float var346 = 0.8F;
                                                                            GL11.glColor4f(
                                                                                var125, var195, var265, var346
                                                                            );
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1951616987) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != 1951616987
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != (247603809 ^ var516)
                                                                                );

                                                                                int var565 = 1966738480 ^ var516;
                                                                                throw new IOException("double");
                                                                            }

                                                                            var516 = 1109423441 ^ var516;
                                                                            byte var126 = (byte)(749345960 ^ var516);
                                                                            GL11.glBegin(var126);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1699800401) {
                                                                                break label594;
                                                                            }

                                                                            var516 = 1713161570 ^ var516;
                                                                            double var127 = var21;
                                                                            double var266 = var17;
                                                                            double var129 = var127 - var266;
                                                                            double var268 = var23;
                                                                            double var389 = var25;
                                                                            double var483 = var17;
                                                                            double var391 = var389 - var483;
                                                                            GL11.glVertex3d(var129, var268, var391);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 1438043714) {
                                                                                break label607;
                                                                            }

                                                                            var516 = 1207984325 ^ var516;
                                                                            double var131 = var21;
                                                                            double var270 = var17;
                                                                            double var133 = var131 + var270;
                                                                            double var272 = var23;
                                                                            double var393 = var25;
                                                                            double var485 = var17;
                                                                            double var395 = var393 - var485;
                                                                            GL11.glVertex3d(var133, var272, var395);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                != 364234856) {
                                                                                break label595;
                                                                            }

                                                                            var516 = 1150932420 ^ var516;
                                                                            double var135 = var21;
                                                                            double var274 = var17;
                                                                            double var137 = var135 + var274;
                                                                            double var276 = var23;
                                                                            double var397 = var25;
                                                                            double var487 = var17;
                                                                            double var399 = var397 + var487;
                                                                            GL11.glVertex3d(var137, var276, var399);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var516
                                                                                )
                                                                                == 830170698) {
                                                                                var516 = 1748357246 ^ var516;
                                                                                double var139 = var21;
                                                                                double var278 = var17;
                                                                                double var141 = var139 - var278;
                                                                                double var280 = var23;
                                                                                double var401 = var25;
                                                                                double var489 = var17;
                                                                                double var403 = var401 + var489;
                                                                                GL11.glVertex3d(var141, var280, var403);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != 1893066169) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var516
                                                                                                )
                                                                                                != 1893066169
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != (1600702717 ^ var516)
                                                                                    );

                                                                                    int var564 = 1156629238 ^ var516;
                                                                                    throw new RuntimeException("double");
                                                                                }

                                                                                var516 = 1631757801 ^ var516;
                                                                                GL11.glEnd();
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != 2059455218) {
                                                                                    break label595;
                                                                                }

                                                                                var516 = 51273756 ^ var516;
                                                                                byte var143 = (byte)(
                                                                                    1280735552 ^ var516
                                                                                );
                                                                                GL11.glBegin(var143);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != 1655949842) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var516
                                                                                                )
                                                                                                != 1655949842
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != (849423584 ^ var516)
                                                                                    );

                                                                                    int var563 = 1923720051 ^ var516;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                var516 = 694371404 ^ var516;
                                                                                double var144 = var21;
                                                                                double var282 = var17;
                                                                                double var146 = var144 - var282;
                                                                                double var284 = var23;
                                                                                double var405 = var19;
                                                                                double var286 = var284 + var405;
                                                                                double var407 = var25;
                                                                                double var491 = var17;
                                                                                double var409 = var407 - var491;
                                                                                GL11.glVertex3d(var146, var286, var409);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    != 699000947) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var516
                                                                                                )
                                                                                                != 699000947
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != (1200965674 ^ var516)
                                                                                    );

                                                                                    int var562 = 805547275 ^ var516;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                var516 = 1623379627 ^ var516;
                                                                                double var148 = var21;
                                                                                double var288 = var17;
                                                                                double var150 = var148 + var288;
                                                                                double var290 = var23;
                                                                                double var411 = var19;
                                                                                double var292 = var290 + var411;
                                                                                double var413 = var25;
                                                                                double var493 = var17;
                                                                                double var415 = var413 - var493;
                                                                                GL11.glVertex3d(var150, var292, var415);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    == 801086760) {
                                                                                    var516 = 872208461 ^ var516;
                                                                                    double var152 = var21;
                                                                                    double var294 = var17;
                                                                                    double var154 = var152 + var294;
                                                                                    double var296 = var23;
                                                                                    double var417 = var19;
                                                                                    double var298 = var296 + var417;
                                                                                    double var419 = var25;
                                                                                    double var495 = var17;
                                                                                    double var421 = var419 + var495;
                                                                                    GL11.glVertex3d(
                                                                                        var154, var298, var421
                                                                                    );
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != -1336320191) {
                                                                                        break label608;
                                                                                    }

                                                                                    var516 = 475388642 ^ var516;
                                                                                    double var156 = var21;
                                                                                    double var300 = var17;
                                                                                    double var158 = var156 - var300;
                                                                                    double var302 = var23;
                                                                                    double var423 = var19;
                                                                                    double var304 = var302 + var423;
                                                                                    double var425 = var25;
                                                                                    double var497 = var17;
                                                                                    double var427 = var425 + var497;
                                                                                    GL11.glVertex3d(
                                                                                        var158, var304, var427
                                                                                    );
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != 1391954001) {
                                                                                        break label692;
                                                                                    }

                                                                                    var516 = 234724697 ^ var516;
                                                                                    GL11.glEnd();
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        != 1025204889) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var516
                                                                                                    )
                                                                                                    != 1025204889
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var516
                                                                                                )
                                                                                                != (1708051494 ^ var516)
                                                                                        );

                                                                                        int var557 = 833188704 ^ var516;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var516 = 1567421839 ^ var516;
                                                                                    byte var160 = (byte)(
                                                                                        2060425693 ^ var516
                                                                                    );
                                                                                    GL11.glBegin(var160);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var516
                                                                                        )
                                                                                        == -696463645) {
                                                                                        var516 = 1108248830 ^ var516;
                                                                                        double var161 = var21;
                                                                                        double var306 = var17;
                                                                                        double var163 = var161 - var306;
                                                                                        double var308 = var23;
                                                                                        double var429 = var25;
                                                                                        double var499 = var17;
                                                                                        double var431 = var429 - var499;
                                                                                        GL11.glVertex3d(
                                                                                            var163, var308, var431
                                                                                        );
                                                                                        double var165 = var21;
                                                                                        double var310 = var17;
                                                                                        double var167 = var165 - var310;
                                                                                        double var312 = var23;
                                                                                        double var433 = var19;
                                                                                        double var314 = var312 + var433;
                                                                                        double var435 = var25;
                                                                                        double var501 = var17;
                                                                                        double var437 = var435 - var501;
                                                                                        GL11.glVertex3d(
                                                                                            var167, var314, var437
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != -972519151) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var516
                                                                                                        )
                                                                                                        != -972519151
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var516
                                                                                                    )
                                                                                                    != (
                                                                                                        219609254
                                                                                                            ^ var516
                                                                                                    )
                                                                                            );

                                                                                            int var556 = 106419803
                                                                                                ^ var516;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var516 = 1415053177 ^ var516;
                                                                                        double var169 = var21;
                                                                                        double var316 = var17;
                                                                                        double var171 = var169 + var316;
                                                                                        double var318 = var23;
                                                                                        double var439 = var25;
                                                                                        double var503 = var17;
                                                                                        double var441 = var439 - var503;
                                                                                        GL11.glVertex3d(
                                                                                            var171, var318, var441
                                                                                        );
                                                                                        double var173 = var21;
                                                                                        double var320 = var17;
                                                                                        double var175 = var173 + var320;
                                                                                        double var322 = var23;
                                                                                        double var443 = var19;
                                                                                        double var324 = var322 + var443;
                                                                                        double var445 = var25;
                                                                                        double var505 = var17;
                                                                                        double var447 = var445 - var505;
                                                                                        GL11.glVertex3d(
                                                                                            var175, var324, var447
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != 1689744091) {
                                                                                            break label692;
                                                                                        }

                                                                                        var516 = 1313442179 ^ var516;
                                                                                        double var177 = var21;
                                                                                        double var326 = var17;
                                                                                        double var179 = var177 + var326;
                                                                                        double var328 = var23;
                                                                                        double var449 = var25;
                                                                                        double var507 = var17;
                                                                                        double var451 = var449 + var507;
                                                                                        GL11.glVertex3d(
                                                                                            var179, var328, var451
                                                                                        );
                                                                                        double var181 = var21;
                                                                                        double var330 = var17;
                                                                                        double var183 = var181 + var330;
                                                                                        double var332 = var23;
                                                                                        double var453 = var19;
                                                                                        double var334 = var332 + var453;
                                                                                        double var455 = var25;
                                                                                        double var509 = var17;
                                                                                        double var457 = var455 + var509;
                                                                                        GL11.glVertex3d(
                                                                                            var183, var334, var457
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != 385564353) {
                                                                                            break label608;
                                                                                        }

                                                                                        var516 = 259910027 ^ var516;
                                                                                        double var185 = var21;
                                                                                        double var336 = var17;
                                                                                        double var187 = var185 - var336;
                                                                                        double var338 = var23;
                                                                                        double var459 = var25;
                                                                                        double var511 = var17;
                                                                                        double var461 = var459 + var511;
                                                                                        GL11.glVertex3d(
                                                                                            var187, var338, var461
                                                                                        );
                                                                                        double var189 = var21;
                                                                                        double var340 = var17;
                                                                                        double var191 = var189 - var340;
                                                                                        double var342 = var23;
                                                                                        double var463 = var19;
                                                                                        double var344 = var342 + var463;
                                                                                        double var465 = var25;
                                                                                        double var513 = var17;
                                                                                        double var467 = var465 + var513;
                                                                                        GL11.glVertex3d(
                                                                                            var191, var344, var467
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            != 1830056601) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var516
                                                                                                        )
                                                                                                        != 1830056601
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var516
                                                                                                    )
                                                                                                    != (
                                                                                                        35174435
                                                                                                            ^ var516
                                                                                                    )
                                                                                            );

                                                                                            int var555 = 157059807
                                                                                                ^ var516;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var516 = 546129991 ^ var516;
                                                                                        GL11.glEnd();
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var516
                                                                                            )
                                                                                            == 1769877664) {
                                                                                            var516 = 258994841 ^ var516;
                                                                                            C335.disableRenderState();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var516
                                                                                                )
                                                                                                == 302097512) {
                                                                                                var516 = 707273202
                                                                                                    ^ var516;
                                                                                                return;
                                                                                            }

                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var516
                                                                                                        )
                                                                                                        != 302097512
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var516
                                                                                                    )
                                                                                                    != (
                                                                                                        539516140
                                                                                                            ^ var516
                                                                                                    )
                                                                                            );

                                                                                            int var554 = 906176354
                                                                                                ^ var516;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                        break label606;
                                                                                    }
                                                                                    break label603;
                                                                                }
                                                                                break label593;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        label555:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var516
                                                                            )) {
                                                                                case 108150070:
                                                                                    var516 = 418351952 ^ var516;
                                                                                    return;
                                                                                case 1037485346:
                                                                                    break;
                                                                                case 1703906454:
                                                                                default:
                                                                                    break label555;
                                                                                case 1760464640:
                                                                                    return;
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                                != 830170698
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == (1730942788 ^ var516)) {
                                                                            int var602 = 709314815 ^ var516;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    == 914170024
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var516
                                                                                    )
                                                                                    == (1310106604 ^ var516)) {
                                                                                var602 = 2112199689 ^ var516;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            != -107629117
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        == (1717840939 ^ var516)) {
                                                                        int var600 = 1177899161 ^ var516;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                                == 801086760
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                                == (1076711017 ^ var516)) {
                                                                            var600 = 1482113164 ^ var516;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        != 271035345
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                    == (34913784 ^ var516)) {
                                                                    int var597 = 939348032 ^ var516;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == 1699800401
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == (1418612021 ^ var516)) {
                                                                        var597 = 1951739395 ^ var516;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                                == -579823479
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                                == (134645450 ^ var516)) {
                                                                            var597 = 1552121190 ^ var516;
                                                                            throw new RuntimeException();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1092251139
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                == (254356585 ^ var516)) {
                                                                int var594 = 149165931 ^ var516;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        == 2059455218
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        == (1811992121 ^ var516)) {
                                                                    var594 = 622169645 ^ var516;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == 364234856
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                            == (70797874 ^ var516)) {
                                                                        var594 = 1567871913 ^ var516;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 999377544) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                            == (699158794 ^ var516)) {
                                                            int var591 = 1049295936 ^ var516;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                    == -1546160096
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                    == (2076875398 ^ var516)) {
                                                                var591 = 1031401393 ^ var516;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        == -35119349
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                                        == (1003469318 ^ var516)) {
                                                                    var591 = 243470681 ^ var516;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 306840576) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != (864221313 ^ var516)
                                                );

                                                int var590 = 506717125 ^ var516;
                                                throw new IOException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 2598107) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != (865618914 ^ var516));

                                            int var589 = 1378570813 ^ var516;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != -1394890581) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1056047227 ^ var516)) {
                                                int var587 = 1478243794 ^ var516;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1021642745
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516)
                                                        == (2003037749 ^ var516)) {
                                                    var587 = 537417414 ^ var516;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1495738032) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (809975159 ^ var516)) {
                                            int var583 = 1794956888 ^ var516;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == -696463645
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (846468625 ^ var516)) {
                                                var583 = 889081455 ^ var516;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1496349194) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1133368431 ^ var516)) {
                                        int var580 = 2098729434 ^ var516;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1602547195
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1671142029 ^ var516)) {
                                            var580 = 667105715 ^ var516;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 2007926107) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (592127976 ^ var516)) {
                                    int var577 = 81204145 ^ var516;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1635671297
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (275106987 ^ var516)) {
                                        var577 = 1621064699 ^ var516;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1769877664) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (521329841 ^ var516)) {
                                int var573 = 710533962 ^ var516;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == -1003679118
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1348371344 ^ var516)) {
                                    var573 = 600452026 ^ var516;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1229042976
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1113664031 ^ var516)) {
                                        var573 = 1114757903 ^ var516;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == -1352994968
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1416432239 ^ var516)) {
                                            var573 = 193530749 ^ var516;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != -1901265879) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1711278904 ^ var516)) {
                            int var571 = 1563225614 ^ var516;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1438043714
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1089305450 ^ var516)) {
                                var571 = 1117803740 ^ var516;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 385564353) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (38691900 ^ var516)) {
                        int var560 = 436353036 ^ var516;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == -1336320191
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (472380089 ^ var516)) {
                            var560 = 1867339724 ^ var516;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1391954001) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (653332916 ^ var516)) {
                    int var558 = 632261294 ^ var516;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1689744091
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1651671310 ^ var516)) {
                        var558 = 218502784 ^ var516;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) != 1055518531) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (1417536307 ^ var516)) {
                    int var10000 = 1866296969 ^ var516;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == 1299993923
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var516) == (643131893 ^ var516)) {
                        var10000 = 1190168269 ^ var516;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var20 = 620656790 ^ 1695936576 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -612737120) {
            label81: {
                var20 = 413082698 ^ var20;
                C442 var1 = this;
                var1.m2808();
                label58:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 528711152) {
                    var20 ^= 1972555782;
                    Minecraft var6 = f2773;
                    EntityPlayerSP var7 = var6.thePlayer;
                    if (var7 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1290404413) {
                            break label58;
                        }

                        var20 = 2064744641 ^ var20;
                        C442 var8 = this;
                        Minecraft var3 = f2773;
                        EntityPlayerSP var10 = var3.thePlayer;
                        double var11 = var10.posX;
                        Minecraft var4 = f2773;
                        EntityPlayerSP var13 = var4.thePlayer;
                        double var14 = var13.posY;
                        Minecraft var5 = f2773;
                        EntityPlayerSP var16 = var5.thePlayer;
                        double var17 = var16.posZ;
                        Vec3 var2 = new Vec3(var11, var14, var17);
                        var8.f2776 = var2;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1805253576) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1805253576) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (169550366 ^ var20));

                            int var24 = 112558412 ^ var20;
                            throw new IllegalAccessException("double");
                        }

                        var20 = 1166794775 ^ var20;
                    } else {
                        label65:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                case 90121494:
                                    var20 ^= 1050304726;
                                case 249197315:
                                    break label65;
                                case 999405492:
                                    break;
                                case 1759465056:
                                default:
                                    break label81;
                            }
                        }
                    }

                    C442 var9 = this;
                    var9.onEnable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1204222834) {
                        var20 = 1292348648 ^ var20;
                        return;
                    }
                    break label81;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 528711152) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (416935165 ^ var20)) {
                        int var25 = 1933451650 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1290404413
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (293483150 ^ var20)) {
                            var25 = 658955543 ^ var20;
                            throw new RuntimeException();
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1204222834) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (323998500 ^ var20));

            int var27 = 1716945982 ^ var20;
            throw new IllegalAccessException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -612737120) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (523220049 ^ var20));

            int var10000 = 868850223 ^ var20;
            throw new IOException("double");
        }
    }

    @Override
    public void onWorldEvent(C102 par0) {
        int var5 = 5972675 ^ 2130202005 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 557671329) {
            var5 ^= 347509086;
            C442 var2 = this;
            var2.m2806();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2071336623) {
                var5 = 1168273468 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 557671329) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1381744947 ^ var5)) {
                int var10000 = 956067515 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2071336623
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2057027118 ^ var5)) {
                    var10000 = 1213691458 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var5 = 896468123 ^ 2083054819 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1642521904) {
            var5 ^= 1214669266;
            C442 var1 = this;
            var1.m2806();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -584444862) {
                var5 ^= 1908702259;
                C442 var2 = this;
                var2.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1393161689) {
                    var5 = 1999296210 ^ var5;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -584444862) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1969069896 ^ var5)) {
                int var10000 = 870237622 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1393161689
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (174060887 ^ var5)) {
                    var10000 = 636020252 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1642521904
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (774677963 ^ var5)) {
                        var10000 = 15510852 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private void m2806() {
        int var20;
        var20 = 482245328 ^ 439994383 ^ 1518650146;
        label117:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -535064598) {
            var20 = 12898147 ^ var20;
            C442 var1 = this;
            byte var2 = (byte)(1556594334 ^ var20);
            var1.m2801(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -432147214) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -432147214) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1848645741 ^ var20));

                int var37 = 1983139141 ^ var20;
                throw new IllegalAccessException("double");
            }

            var20 = 284750204 ^ var20;
            C442 var3 = this;
            var3.m2799();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1643806482) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1643806482) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (999529434 ^ var20));

                int var36 = 1702551066 ^ var20;
                throw new IllegalAccessException("double");
            }

            var20 = 766975815 ^ var20;
            C442 var4 = this;
            C74.BlockHandle var5 = var4.f2774;
            if (var5 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 205686059) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 205686059) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1665028158 ^ var20)) {
                            int var10000 = 373901571 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1143919368
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1095614950 ^ var20)) {
                                var10000 = 296321962 ^ var20;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var20 = 1488517297 ^ var20;
                C442 var6 = this;
                C74.BlockHandle var7 = var6.f2774;
                var7.release();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -914014047) {
                    break label117;
                }

                var20 ^= 249660561;
            } else {
                var20 = m2816(var20, 1448705056);
            }

            C442 var8 = this;
            Object var13 = null;
            var8.f2774 = (C74.BlockHandle)var13;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1098292183) {
                var20 = 2105587687 ^ var20;
                C442 var9 = this;
                byte var14 = (byte)(1246862178 ^ var20);
                var9.f2777 = (boolean)var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1384962834) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1384962834) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1208896063 ^ var20));

                    int var35 = 1654966638 ^ var20;
                    throw new RuntimeException("double");
                }

                var20 = 1537082022 ^ var20;
                C442 var10 = this;
                byte var15 = (byte)(298817988 ^ var20);
                var10.f2778 = var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1904423392) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1904423392) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (222482706 ^ var20));

                    int var34 = 1456963855 ^ var20;
                    throw new RuntimeException("double");
                }

                var20 = 1953771898 ^ var20;
                C442 var11 = this;
                Object var16 = null;
                var11.f2779 = (Vec3)var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 769476083) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 769476083) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (811798127 ^ var20));

                    int var33 = 1967209265 ^ var20;
                    throw new IOException("double");
                }

                var20 = 19380848 ^ var20;
                C442 var12 = this;
                Object var17 = null;
                var12.f2780 = (Vec3)var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 618698355) {
                    var20 = 1813629103 ^ var20;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -914014047) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1065448922 ^ var20)) {
                int var29 = 1510622911 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1098292183
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (242775286 ^ var20)) {
                    var29 = 595730990 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -535064598
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1142328299 ^ var20)) {
                        var29 = 826409041 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 618698355
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1386562053 ^ var20)) {
                            var29 = 63377596 ^ var20;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public String getSuffix() {
        int var12 = 1928114692 ^ 699706250 ^ 1518650146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 250008928) {
            var12 ^= 1661408991;
            C442 var1 = this;
            int var2 = var1.f2778;
            if (var2 <= (1658571891 ^ var12)) {
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                        case 260685509:
                            var12 ^= 1771869516;
                        case 589498476:
                            String var24 = okupdxywqo(m2815(), var12);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1513802232) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1513802232) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1049102629 ^ var12));

                                int var23 = 1038728550 ^ var12;
                                throw new RuntimeException("double");
                            }

                            var12 = 341049320 ^ var12;
                            return var24;
                        case 1037296415:
                            break;
                        case 1098985812:
                        default:
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -123390280) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (304222292 ^ var12)) {
                                    int var21 = 1965635787 ^ var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -920119784
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (40384238 ^ var12)) {
                                        var21 = 1743902551 ^ var12;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                    }
                }
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 383673243) {
                var12 ^= 1798112703;
                StringBuilder var3 = new StringBuilder();
                C442 var7 = this;
                int var8 = var7.f2778;
                StringBuilder var4 = var3.append(var8);
                String var9 = okupdxywqo(m2814(), var12);
                StringBuilder var5 = var4.append(var9);
                String var6 = var5.toString();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1337347680) {
                    var12 = 282315535 ^ var12;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 12037244) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var13) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                            case -920119784:
                                var12 = m2816(var12, 294074695);
                                break;
                            case -770127213:
                                var12 = 1927357142 ^ var12;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1158798368) {
                        var12 = 397843795 ^ var12;
                        return var6;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 383673243) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (163056638 ^ var12)) {
                int var10000 = 1230671158 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 250008928
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2017345081 ^ var12)) {
                    var10000 = 1662661458 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -770127213
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (11681586 ^ var12)) {
                        var10000 = 1406693135 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1158798368
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (421765426 ^ var12)) {
                            var10000 = 1577710979 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1337347680
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1256410848 ^ var12)) {
                                var10000 = 1065918475 ^ var12;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    private static double m2807(double par0, double par1, float par2) {
        int var21 = 973449435 ^ 548464805 ^ 1584638146;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 641156578) {
            var21 = 1296813322 ^ var21;
            double var5 = par0;
            double var7 = (double)par2;
            double var9 = par0;
            double var13 = var7 - var9;
            float var17 = par21;
            double var18 = var17;
            double var15 = var13 * var18;
            return var5 + var15;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1281961392) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1810404858 ^ var21)) {
                int var10000 = 1460612282 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 641156578
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (79003077 ^ var21)) {
                    var10000 = 950334734 ^ var21;
                    throw new RuntimeException();
                }
            }
        }
    }

    private void m2808() {
        int var14;
        var14 = 2047257750 ^ 739258610 ^ 1518650146;
        label58:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1687353904) {
            var14 ^= 1890075794;
            C442 var1 = this;
            C74.BlockHandle var5 = var1.f2774;
            if (var5 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -506405213) {
                    break label58;
                }

                var14 ^= 636688953;
                C442 var6 = this;
                C74.BlockHandle var7 = var6.f2774;
                byte var8 = var7.isActive();
                if (var8 != (1506345453 ^ var14)) {
                    var14 = 645845931 ^ var14;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -834138262) {
                    break label58;
                }

                var14 = 358866678 ^ var14;
            } else {
                var14 = m2816(var14, 814793935);
            }

            C442 var9 = this;
            C442 var2 = this;
            byte var3 = (byte)(1286266654 ^ var14);
            C442 var4 = this;
            Predicate var11 = par0 -> {
                int var9x;
                var9x = 425418137 ^ 545974779 ^ 1518650146;
                label119:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 447461891) {
                    var9x ^= 1191139325;
                    C442 var2x = this;
                    int var3x = var2x.f2775;
                    if (var3x > (631906493 ^ var9x)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 760284649) {
                            break label119;
                        }

                        var9x = 696328099 ^ var9x;
                        Packet var4x = par0;
                        byte var5x = var4x instanceof C03PacketPlayer;
                        if (var5x != (204160798 ^ var9x)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 1633286384) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 1633286384) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (138305343 ^ var9x));

                                int var18x = 1632542443 ^ var9x;
                                throw new RuntimeException("double");
                            }

                            var9x = 1999789409 ^ var9x;
                            byte var6x = (byte)(2065261182 ^ var9x);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -657779717) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -657779717) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (1518591844 ^ var9x));

                                int var17x = 1233374838 ^ var9x;
                                throw new IOException("double");
                            }

                            var9x = 312583824 ^ var9x;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x) != 215323703) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var10x) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9x)) {
                                    case -1780857448:
                                        var9x = 374301117 ^ var9x;
                                        break;
                                    case 1304831867:
                                        var9x = 1833758177 ^ var9x;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 664881264) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 664881264) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (2097485298 ^ var9x));

                                    int var16x = 1424105057 ^ var9x;
                                    throw new IllegalAccessException("double");
                                }
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x)) {
                                    case 77914761:
                                        var9x = 423717402 ^ var9x;
                                        return (boolean)var6x;
                                    case 592690760:
                                        return (boolean)var6x;
                                    case 681563606:
                                    default:
                                        break label119;
                                    case 2007801886:
                                }
                            }
                        }

                        label134:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x)) {
                                case 39578591:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -307619680) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (188187476 ^ var9x));

                                    int var10000x = 40746563 ^ var9x;
                                    throw new IllegalAccessException("double");
                                case 127125089:
                                    var9x ^= 601728092;
                                case 1171996046:
                                    break label134;
                                case 1594622293:
                            }
                        }
                    } else {
                        var9x = m2816(var9x, 173849599);
                    }

                    byte var23 = (byte)(804690754 ^ var9x);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 2142558737) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 2142558737) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (164705635 ^ var9x));

                        int var22 = 1996873453 ^ var9x;
                        throw new IllegalAccessException("double");
                    }

                    var9x = 843307094 ^ var9x;
                    return (boolean)var23;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1780857448) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1583686747 ^ var9x)) {
                        int var19x = 146670756 ^ var9x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 760284649
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (797626201 ^ var9x)) {
                            var19x = 223109366 ^ var9x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 447461891
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (670792770 ^ var9x)) {
                                var19x = 293276875 ^ var9x;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            };
            C74.BlockHandle var10 = C74.blockOutbound(var2, var3, var11);
            var9.f2774 = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1700198618) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1700198618) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1591355196 ^ var14));

                int var21 = 960268348 ^ var14;
                throw new IllegalAccessException("double");
            }

            var14 = 857541981 ^ var14;
            return;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1687353904) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1010095842 ^ var14)) {
                int var10000 = 1002086434 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -37842381
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (631498379 ^ var14)) {
                    var10000 = 1243708378 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -834138262
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (467899567 ^ var14)) {
                        var10000 = 551521012 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -506405213
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (680446500 ^ var14)) {
                            var10000 = 173222586 ^ var14;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    static {
        f2784[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2784[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2784[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2784[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2784[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2784[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2784[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2784[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2784[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2784[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2784[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2784[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2784[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2784[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2784[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2784[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2784[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2784[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2784[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 918932375 ^ 468116701 ^ Integer.parseInt("591387657");
        int var3 = new Random(-5299492068434711082L).nextInt();
        f2781 = 1730068859 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1894226456) {
            var6 = 1293815625 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2773 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1894226456) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1704185503 ^ var6)) {
                    int var10000 = 1112486911 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 404217938
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1884715094 ^ var6)) {
                        var10000 = 343863081 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String okupdxywqo(byte[] par0, int par1) {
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
            byte[] var28 = f2783;
            int var31 = var9;
            byte[] var34 = f2783;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2812() {
        return new byte[]{
            3,
            96,
            63,
            100,
            90,
            122,
            100,
            33,
            118,
            103,
            101,
            29,
            78,
            27,
            23,
            122,
            77,
            95,
            85,
            53,
            61,
            19,
            24,
            93,
            22,
            93,
            34,
            52,
            86,
            99,
            106,
            47,
            110,
            58,
            58,
            41,
            117,
            82,
            125,
            121,
            56,
            76,
            19,
            100,
            61,
            10,
            42,
            95,
            95,
            126,
            114,
            75,
            69,
            16,
            127,
            15,
            58,
            38,
            37,
            82,
            18,
            52,
            91,
            113,
            23,
            39,
            63,
            91,
            114,
            12,
            4,
            121,
            113,
            68,
            113,
            116,
            90,
            95,
            40,
            116,
            94,
            51,
            93,
            56
        };
    }

    private static byte[] m2813() {
        return new byte[]{-56, -88, 15, 29, 111, 37, 87, 124, 70, 55};
    }

    private static byte[] m2814() {
        return new byte[]{-52, -87, 8, 56, 108, 49};
    }

    private static byte[] m2815() {
        return new byte[]{-52, -89, 6, 102, 104, 34, 86, 101};
    }

    private static int m2816(int par0, int par1) {
        return par0 ^ par1;
    }
}
