package dev.tenacity.module.impl.combat;


import dev.tenacity.utils.player.SwingUtils;
import dev.tenacity.utils.player.ActionScheduler;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.module.Category;
import dev.tenacity.commands.impl.FriendCommand;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class IdleFighter extends Module {
    private EntityLivingBase f641;
    private List<EntityLivingBase> f642;
    private MultipleBoolSetting f643;
    private NumberSetting f644;
    private NumberSetting f645;
    private NumberSetting f646;
    private TimerUtil f647;
    private static int f648;
    private transient int f649;
    private static String[] f650 = new String[17];

    public IdleFighter() {
        super("IdleFighter", Category.COMBAT, "Automatically finds the nearest player and attempts to kill them");
        int var79 = 4192960 ^ 2091910993;
        
        String var2 = "IdleFighter";
        Category var3 = Category.COMBAT;
        String var4 = "Automatically finds the nearest player and attempts to kill them";
        
        var79 = m458(var79, 7548779);
        var79 = 72703942 ^ 496833521 ^ Integer.parseInt("1697947341");
        this.f649 = 942226600 ^ f648;
        var79 = m458(var79, 1464165087);
        var79 = 737826000 ^ var79;
        IdleFighter var10 = this;
        ArrayList var17 = new ArrayList();
        var10.f642 = var17;
        var79 = 97856679 ^ var79;
        IdleFighter var11 = this;
        String var25 = "Targets";
        byte var5 = 4;
        BooleanSetting[] var33 = new BooleanSetting[var5];
        byte var6 = 0;
        String var8 = "Players";
        boolean var9 = true;
        BooleanSetting var7 = new BooleanSetting(var8, var9);
        var33[var6] = var7;
        byte var48 = 1;
        String var66 = "Animals";
        boolean var69 = false;
        BooleanSetting var57 = new BooleanSetting(var66, var69);
        var33[var48] = var57;
        byte var49 = 2;
        String var67 = "Mobs";
        boolean var70 = false;
        BooleanSetting var58 = new BooleanSetting(var67, var70);
        var33[var49] = var58;
        byte var50 = 3;
        String var68 = "Invisibles";
        boolean var71 = false;
        BooleanSetting var59 = new BooleanSetting(var68, var71);
        var33[var50] = var59;
        MultipleBoolSetting var18 = new MultipleBoolSetting(var25, var33);
        var11.f643 = var18;
        var79 = 1479794077 ^ var79;
        IdleFighter var12 = this;
        String var26 = "Min CPS";
        double var34 = 10.0;
        double var51 = 20.0;
        double var60 = 1.0;
        double var72 = 1.0;
        NumberSetting var19 = new NumberSetting(var26, var34, var51, var60, var72);
        var12.f644 = var19;
        var79 = 1458672588 ^ var79;
        IdleFighter var13 = this;
        String var27 = "Max CPS";
        double var36 = 10.0;
        double var53 = 20.0;
        double var62 = 1.0;
        double var74 = 1.0;
        NumberSetting var20 = new NumberSetting(var27, var36, var53, var62, var74);
        var13.f645 = var20;
        var79 = 1801645092 ^ var79;
        IdleFighter var14 = this;
        String var28 = "Reach";
        double var38 = 4.0;
        double var55 = 6.0;
        double var64 = 3.0;
        double var76 = 0.1;
        NumberSetting var21 = new NumberSetting(var28, var38, var55, var64, var76);
        var14.f646 = var21;
        var79 = 1543149305 ^ var79;
        IdleFighter var15 = this;
        TimerUtil var22 = new TimerUtil();
        var15.f647 = var22;
        var79 = 1538368296 ^ var79;
        IdleFighter var16 = this;
        byte var23 = 4;
        Setting[] var24 = new Setting[var23];
        byte var29 = 0;
        IdleFighter var40 = this;
        MultipleBoolSetting var41 = var40.f643;
        var24[var29] = var41;
        byte var30 = 1;
        IdleFighter var42 = this;
        NumberSetting var43 = var42.f644;
        var24[var30] = var43;
        byte var31 = 2;
        IdleFighter var44 = this;
        NumberSetting var45 = var44.f645;
        var24[var31] = var45;
        byte var32 = 3;
        IdleFighter var46 = this;
        NumberSetting var47 = var46.f646;
        var24[var32] = var47;
        var16.addSettings(var24);
        var79 = 1154627270 ^ var79;
    }


    public void onMotionEvent(Location par0) {
        int var153;
        label551: {
            label498: {
                label497: {
                    label496: {
                        label547: {
                            label494: {
                                label493: {
                                    label492: {
                                        var153 = 490557879 ^ 1636882692 ^ 2096148222;
                                        label491:
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 48837224) {
                                            var153 = 1796017813 ^ var153;
                                            IdleFighter var2 = this;
                                            NumberSetting var13 = var2.f644;
                                            Double var14 = var13.getValue();
                                            double var15 = var14;
                                            IdleFighter var4 = this;
                                            NumberSetting var96 = var4.f645;
                                            Double var97 = var96.getValue();
                                            double var98 = var97;
                                            double var205;
                                            int var17 = (var205 = var15 - var98) == 0.0 ? 0 : (var205 < 0.0 ? -1 : 1);
                                            if (var17 > (1800415448 ^ var153)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1518421699) {
                                                    break label551;
                                                }

                                                var153 = 119297145 ^ var153;
                                                IdleFighter var18 = this;
                                                NumberSetting var19 = var18.f644;
                                                IdleFighter var3 = this;
                                                NumberSetting var57 = var3.f644;
                                                Double var58 = var57.getValue();
                                                double var59 = var58;
                                                double var5 = 1.0;
                                                double var61 = var59 - var5;
                                                var19.setValue(var61);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1650713867) {
                                                    break label492;
                                                }

                                                var153 = 247977496 ^ var153;
                                            } else {
                                                var153 = 165380705 ^ var153;
                                            }

                                            KeyBinding var22;
                                            byte var71;
                                            label506: {
                                                Minecraft var20 = mc;
                                                GameSettings var21 = var20.gameSettings;
                                                var22 = var21.keyBindForward;
                                                IdleFighter var63 = this;
                                                EntityLivingBase var64 = var63.f641;
                                                if (var64 != null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 341661131) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 341661131
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                != (1801673506 ^ var153)
                                                        );

                                                        int var171 = 367785939 ^ var153;
                                                        throw new IOException("double");
                                                    }

                                                    var153 = 2042107526 ^ var153;
                                                    Minecraft var65 = mc;
                                                    EntityPlayerSP var66 = var65.thePlayer;
                                                    IdleFighter var100 = this;
                                                    EntityLivingBase var101 = var100.f641;
                                                    float var67 = var66.getDistanceToEntity(var101);
                                                    double var68 = var67;
                                                    IdleFighter var116 = this;
                                                    NumberSetting var117 = var116.f646;
                                                    Double var118 = var117.getValue();
                                                    double var119 = var118;
                                                    double var206;
                                                    int var70 = (var206 = var68 - var119) == 0.0
                                                        ? 0
                                                        : (var206 < 0.0 ? -1 : 1);
                                                    if (var70 > (456375359 ^ var153)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -643964424) {
                                                            break label551;
                                                        }

                                                        var153 = 1672265724 ^ var153;
                                                        var71 = (byte)(2023687106 ^ var153);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -990372325) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                        != -990372325
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    != (1962761869 ^ var153)
                                                            );

                                                            int var10000 = 528005611 ^ var153;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var153 = m458(var153, 1132103840);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var153) != 67929578) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var152) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var153)) {
                                                                case -550741223:
                                                                    var153 = m458(var153, 1372363436);
                                                                    break;
                                                                case 760632666:
                                                                    var153 = m458(var153, 797170532);
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1363709563) {
                                                            break label498;
                                                        }

                                                        var153 = m458(var153, 1919374148);
                                                        break label506;
                                                    }

                                                    var153 = m458(var153, 329414045);
                                                } else {
                                                    var153 = m458(var153, 1780114203);
                                                }

                                                var71 = (byte)(143772066 ^ var153);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1150176528) {
                                                    break label492;
                                                }

                                                var153 = 283085609 ^ var153;
                                            }

                                            var22.pressed = (var71 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1032711080) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1032711080) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != (1090720082 ^ var153)
                                                );

                                                int var201 = 210047325 ^ var153;
                                                throw new RuntimeException("double");
                                            }

                                            KeyBinding var25;
                                            byte var95;
                                            label509: {
                                                var153 = 534858867 ^ var153;
                                                Minecraft var23 = mc;
                                                GameSettings var24 = var23.gameSettings;
                                                var25 = var24.keyBindJump;
                                                Minecraft var72 = mc;
                                                EntityPlayerSP var73 = var72.thePlayer;
                                                byte var74 = (byte)((var73.isCollidedHorizontally) ? 1 : 0);
                                                if (var74 == (128913144 ^ var153)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1031305152) {
                                                        break label493;
                                                    }

                                                    var153 = 2056997169 ^ var153;
                                                    Minecraft var75 = mc;
                                                    EntityPlayerSP var76 = var75.thePlayer;
                                                    byte var77 = (byte)((var76.isInWater()) ? 1 : 0);
                                                    if (var77 == (2100578249 ^ var153)) {
                                                        label481:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var153)) {
                                                                case 43333153:
                                                                    var153 ^= 312154594;
                                                                    break label481;
                                                                case 1398098127:
                                                                default:
                                                                    break label494;
                                                                case 1873858912:
                                                                    break label481;
                                                                case 1990061633:
                                                            }
                                                        }

                                                        var95 = (byte)(1873763883 ^ var153);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 2105209179) {
                                                            break label491;
                                                        }

                                                        var153 = 1902179510 ^ var153;
                                                        break label509;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -375243189) {
                                                        break label494;
                                                    }

                                                    var153 ^= 392254900;
                                                } else {
                                                    var153 = m458(var153, 1845107845);
                                                }

                                                var95 = (byte)(1783960188 ^ var153);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1386779627) {
                                                    break label491;
                                                }

                                                var153 = m458(var153, 904143430);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var153) != 157749955) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var151) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var153)) {
                                                        case -84116205:
                                                            var153 = 704391565 ^ var153;
                                                            break;
                                                        case -41319974:
                                                            var153 = 152213012 ^ var153;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1256377990) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    != -1256377990
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                != (939617983 ^ var153)
                                                        );

                                                        int var195 = 315610143 ^ var153;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var153 = m458(var153, 1215040690);
                                                }
                                            }

                                            var25.pressed = (var95 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -159558424) {
                                                break label547;
                                            }

                                            var153 = 706002326 ^ var153;
                                            Location var26 = par0;
                                            byte var27 = var26.isPre();
                                            if (var27 == (886773515 ^ var153)) {
                                                var153 = 359132369 ^ var153;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1495746471) {
                                                break label496;
                                            }

                                            var153 = 1187334989 ^ var153;
                                            IdleFighter var28 = this;
                                            var28.m449();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1863130573) {
                                                break label493;
                                            }

                                            var153 = 1653371584 ^ var153;
                                            IdleFighter var29 = this;
                                            List var30 = var29.f642;
                                            byte var31 = (byte)((var30.isEmpty()) ? 1 : 0);
                                            if (var31 != (278015622 ^ var153)) {
                                                var153 = 1345690944 ^ var153;
                                                IdleFighter var56 = this;
                                                Object var94 = null;
                                                var56.f641 = (EntityLivingBase)var94;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 87924274) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 87924274) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                            == (1709575595 ^ var153)) {
                                                            int var184 = 548671439 ^ var153;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    == -2007135847
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    == (255830151 ^ var153)) {
                                                                var184 = 1433205098 ^ var153;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var153 = 1629177884 ^ var153;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -2070842320) {
                                                break label547;
                                            }

                                            var153 = 1631987240 ^ var153;
                                            IdleFighter var32 = this;
                                            IdleFighter var78 = this;
                                            List var79 = var78.f642;
                                            byte var102 = (byte)(1909721262 ^ var153);
                                            Object var80 = var79.get(var102);
                                            EntityLivingBase var81 = (EntityLivingBase)var80;
                                            var32.f641 = var81;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1902099085) {
                                                break label497;
                                            }

                                            var153 = 498143044 ^ var153;
                                            IdleFighter var33 = this;
                                            EntityLivingBase var34 = var33.f641;
                                            double var35 = var34.posX;
                                            IdleFighter var103 = this;
                                            EntityLivingBase var104 = var103.f641;
                                            double var105 = var104.posY;
                                            IdleFighter var7 = this;
                                            EntityLivingBase var128 = var7.f641;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 1663582035) {
                                                var153 = 1747553799 ^ var153;
                                                float var129 = var128.getEyeHeight();
                                                double var130 = var129;
                                                double var9 = 2.0;
                                                double var132 = var130 / var9;
                                                double var107 = var105 + var132;
                                                IdleFighter var134 = this;
                                                EntityLivingBase var135 = var134.f641;
                                                double var136 = var135.posZ;
                                                Minecraft var142 = mc;
                                                EntityPlayerSP var143 = var142.thePlayer;
                                                float var144 = var143.rotationYaw;
                                                Minecraft var11 = mc;
                                                EntityPlayerSP var145 = var11.thePlayer;
                                                float var146 = var145.rotationPitch;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 576999272) {
                                                    break label547;
                                                }

                                                var153 = 1809211953 ^ var153;
                                                float[] var37 = RotationUtils.getRotationsTo(
                                                    var35, var107, var136, var144, var146
                                                );
                                                float[] var12 = var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 2094489315) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 2094489315) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                            != (805476799 ^ var153)
                                                    );

                                                    int var181 = 1247850635 ^ var153;
                                                    throw new IOException("double");
                                                }

                                                var153 = 350749909 ^ var153;
                                                Minecraft var38 = mc;
                                                EntityPlayerSP var39 = var38.thePlayer;
                                                float[] var82 = var12;
                                                byte var109 = (byte)(2071129865 ^ var153);
                                                float var83 = var82[var109];
                                                var39.rotationYaw = var83;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -610830261) {
                                                    var153 = 151280106 ^ var153;
                                                    Minecraft var40 = mc;
                                                    EntityPlayerSP var41 = var40.thePlayer;
                                                    float[] var84 = var12;
                                                    byte var110 = (byte)(1920382690 ^ var153);
                                                    float var85 = var84[var110];
                                                    var41.rotationPitch = var85;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1816807653) {
                                                        break label496;
                                                    }

                                                    var153 = 1705795112 ^ var153;
                                                    Minecraft var42 = mc;
                                                    EntityPlayerSP var43 = var42.thePlayer;
                                                    IdleFighter var86 = this;
                                                    EntityLivingBase var87 = var86.f641;
                                                    float var44 = var43.getDistanceToEntity(var87);
                                                    double var45 = var44;
                                                    IdleFighter var111 = this;
                                                    NumberSetting var112 = var111.f646;
                                                    Double var113 = var112.getValue();
                                                    double var114 = var113;
                                                    double var207;
                                                    int var47 = (var207 = var45 - var114) == 0.0
                                                        ? 0
                                                        : (var207 < 0.0 ? -1 : 1);
                                                    if (var47 <= (400222411 ^ var153)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1093188008) {
                                                            break label547;
                                                        }

                                                        var153 = 1667881441 ^ var153;
                                                        IdleFighter var48 = this;
                                                        TimerUtil var49 = var48.f647;
                                                        double var88 = 1000.0;
                                                        IdleFighter var121 = this;
                                                        NumberSetting var122 = var121.f644;
                                                        Double var123 = var122.getValue();
                                                        double var124 = var123;
                                                        IdleFighter var8 = this;
                                                        NumberSetting var138 = var8.f645;
                                                        Double var139 = var138.getValue();
                                                        double var140 = var139;
                                                        double var126 = MathUtils.getRandomInRange(var124, var140);
                                                        double var90 = var88 / var126;
                                                        byte var50 = (byte)((var49.hasTimeElapsed(var90)) ? 1 : 0);
                                                        if (var50 != (1957900586 ^ var153)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                != -1516664493) {
                                                                break label496;
                                                            }

                                                            var153 = 1385678292 ^ var153;
                                                            IdleFighter var51 = this;
                                                            EntityLivingBase var52 = var51.f641;
                                                            IdleFighter var92 = this;
                                                            Runnable var93 = () -> {
                                                                int var7x = 1380987017 ^ 663316698 ^ 2096148222;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                    == 1229960552) {
                                                                    var7x = 2092438607 ^ var7x;
                                                                    Minecraft var1 = mc;
                                                                    EntityPlayerSP var3x = var1.thePlayer;
                                                                    IdleFighter var2x = this;
                                                                    EntityLivingBase var4x = var2x.f641;
                                                                    SwingUtils.sendFixedAttack(var3x, var4x);
                                                                } else {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                                != 1229960552
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                            == (118594156 ^ var7x)) {
                                                                            int var10000x = 614388069 ^ var7x;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                                    == -1399908589
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var7x
                                                                                    )
                                                                                    == (1048066461 ^ var7x)) {
                                                                                var10000x = 344017429 ^ var7x;
                                                                                throw new IllegalAccessException();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            };
                                                            boolean var53 = ActionScheduler.runAttack(var52, var93);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 824682481) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                            != 824682481
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                        != (987767455 ^ var153)
                                                                );

                                                                int var174 = 1375498620 ^ var153;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var153 = 2095984050 ^ var153;
                                                            IdleFighter var54 = this;
                                                            TimerUtil var55 = var54.f647;
                                                            var55.reset();
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -698955166
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                            != -698955166
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                        != (697965107 ^ var153)
                                                                );

                                                                int var173 = 1153518920 ^ var153;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var153 = 1461153760 ^ var153;
                                                        } else {
                                                            var153 = m458(var153, 2037286790);
                                                        }
                                                    } else {
                                                        label423:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var153)) {
                                                                case 238564563:
                                                                    var153 ^= 436690535;
                                                                    break label423;
                                                                case 281768824:
                                                                default:
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                                != -84116205
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                            != (526475683 ^ var153)
                                                                    );

                                                                    int var175 = 191575359 ^ var153;
                                                                    throw new IOException("double");
                                                                case 1573267142:
                                                                    break label423;
                                                                case 1661968922:
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1861072224) {
                                                        break label498;
                                                    }

                                                    label415:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var153)) {
                                                            case 182295600:
                                                                var153 ^= 1564572499;
                                                                break label415;
                                                            case 552283369:
                                                                break;
                                                            case 1001328026:
                                                                break label415;
                                                            case 1609322232:
                                                            default:
                                                                break label551;
                                                        }
                                                    }

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var153) != 204447618) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var150) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var153)) {
                                                            case -2065272838:
                                                                var153 = m458(var153, 490156992);
                                                                break;
                                                            case -2007135847:
                                                                var153 = m458(var153, 2090880780);
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1835004410) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                        != 1835004410
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    != (130235577 ^ var153)
                                                            );

                                                            int var178 = 1670278524 ^ var153;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var153)) {
                                                            case 108884273:
                                                                var153 = 1813448165 ^ var153;
                                                                return;
                                                            case 288439928:
                                                                break;
                                                            case 954148390:
                                                                return;
                                                            case 1649574021:
                                                            default:
                                                                break label497;
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1386779627) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1841652314 ^ var153)) {
                                                int var196 = 114213263 ^ var153;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -610830261
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                        == (1210008803 ^ var153)) {
                                                    var196 = 877090904 ^ var153;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 1663582035
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                            == (252108207 ^ var153)) {
                                                        var196 = 1255189519 ^ var153;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 2105209179
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                == (2054945712 ^ var153)) {
                                                            var196 = 770416794 ^ var153;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 48837224
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                                    == (717269538 ^ var153)) {
                                                                var196 = 2035844962 ^ var153;
                                                                throw new IOException();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1650713867) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (930755491 ^ var153)) {
                                            int var202 = 224177085 ^ var153;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 1150176528
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (2014158197 ^ var153)) {
                                                var202 = 607378572 ^ var153;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 760632666
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153)
                                                        == (1778831898 ^ var153)) {
                                                    var202 = 727403265 ^ var153;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1863130573) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (2110423047 ^ var153)) {
                                        int var186 = 214725589 ^ var153;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 1031305152
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (2071827620 ^ var153)) {
                                            var186 = 1163545419 ^ var153;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -375243189) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != (1313737728 ^ var153));

                            int var172 = 1314516816 ^ var153;
                            throw new RuntimeException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -2070842320) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (186175968 ^ var153)) {
                                int var191 = 1872141347 ^ var153;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -159558424
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1307158263 ^ var153)) {
                                    var191 = 821067984 ^ var153;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -1093188008
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1766712393 ^ var153)) {
                                        var191 = 683129846 ^ var153;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 576999272
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (662168920 ^ var153)) {
                                            var191 = 1517937714 ^ var153;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1495746471) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1565893295 ^ var153)) {
                            int var188 = 980011641 ^ var153;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -1516664493
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1566725950 ^ var153)) {
                                var188 = 1795766552 ^ var153;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -1816807653
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (879274713 ^ var153)) {
                                    var188 = 1458036961 ^ var153;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != -1902099085) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1590907080 ^ var153)) {
                        int var182 = 129758661 ^ var153;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -41319974
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (706491114 ^ var153)) {
                            var182 = 397353189 ^ var153;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1861072224) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (84830425 ^ var153)) {
                    int var179 = 1625985353 ^ var153;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == 1363709563
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (1581630511 ^ var153)) {
                        var179 = 1327594887 ^ var153;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) != 1518421699) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (104028934 ^ var153)) {
                int var176 = 1709338819 ^ var153;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == -643964424
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var153) == (512884982 ^ var153)) {
                    var176 = 1168666378 ^ var153;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var12 = 1117986928 ^ 1516013887 ^ 2096148222;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 544750987) {
            var12 ^= 67597216;
            IdleFighter var1 = this;
            Object var2 = null;
            var1.f641 = (EntityLivingBase)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 4432011) {
                var12 ^= 341754815;
                Minecraft var3 = mc;
                GameSettings var4 = var3.gameSettings;
                KeyBinding var5 = var4.keyBindForward;
                byte var9 = (byte)(1951840174 ^ var12);
                var5.pressed = (var9 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1565147789) {
                    var12 ^= 284466515;
                    IdleFighter var6 = this;
                    List var7 = var6.f642;
                    var7.clear();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 621893611) {
                        var12 ^= 1076905863;
                        IdleFighter var8 = this;
                        var8.onDisable();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 613641169) {
                            var12 = 2115197264 ^ var12;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 544750987) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1487857244 ^ var12)) {
                int var10000 = 1449017989 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 4432011
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1472592483 ^ var12)) {
                    var10000 = 1652325832 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 613641169
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2122697262 ^ var12)) {
                        var10000 = 1510994828 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 621893611
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2034377083 ^ var12)) {
                            var10000 = 1316249105 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -737566382
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1621685521 ^ var12)) {
                                var10000 = 558283727 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1565147789
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1464772562 ^ var12)) {
                                    var10000 = 1753340152 ^ var12;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void m449() {
        int var41;
        label227: {
            label248: {
                label225: {
                    label224: {
                        var41 = 1828925339 ^ 1061064062 ^ 2096148222;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1986552025) {
                            var41 = 890506568 ^ var41;
                            IdleFighter var1 = this;
                            List var6 = var1.f642;
                            var6.clear();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -557315432) {
                                break label224;
                            }

                            var41 = 681012359 ^ var41;
                            Minecraft var7 = mc;
                            WorldClient var8 = var7.theWorld;
                            List var9 = var8.getLoadedEntityList();
                            Iterator var10 = var9.iterator();
                            Iterator var3 = var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1703711071) {
                                var41 ^= 186418286;

                                label219:
                                while (true) {
                                    Iterator var11 = var3;
                                    byte var12 = (byte)((var11.hasNext()) ? 1 : 0);
                                    if (var12 == (944957882 ^ var41)) {
                                        var41 = m458(var41, 243613919);
                                        IdleFighter var13 = this;
                                        List var14 = var13.f642;
                                        Minecraft var2 = mc;
                                        EntityPlayerSP var32 = var2.thePlayer;
                                        Class var38 = var32.getClass();
                                        ToDoubleFunction var33 = var32::getDistanceToEntity;
                                        Comparator var34 = Comparator.comparingDouble(var33);
                                        var14.sort(var34);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1229108439) {
                                            var41 = 78091437 ^ var41;
                                            return;
                                        }
                                        break label224;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1030271535) {
                                        break;
                                    }

                                    var41 ^= 675540977;
                                    Iterator var15 = var3;
                                    Object var16 = var15.next();
                                    Entity var17 = (Entity)var16;
                                    Entity var4 = var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -2138557864) {
                                        break;
                                    }

                                    var41 ^= 872816530;
                                    Entity var18 = var4;
                                    byte var19 = (byte)((var18 instanceof EntityLivingBase) ? 1 : 0);
                                    if (var19 != (605493721 ^ var41)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 548982473) {
                                            break;
                                        }

                                        var41 = 562775872 ^ var41;
                                        Entity var20 = var4;
                                        EntityLivingBase var21 = (EntityLivingBase)var20;
                                        EntityLivingBase var5 = var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 753071304) {
                                            break label248;
                                        }

                                        var41 = 455103583 ^ var41;
                                        IdleFighter var22 = this;
                                        Entity var35 = var4;
                                        byte var23 = (byte)((var22.m450(var35)) ? 1 : 0);
                                        if (var23 == (515640006 ^ var41)) {
                                            var41 = m458(var41, 1776973628);
                                        } else {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -169847248) {
                                                break;
                                            }

                                            var41 ^= 2003083115;
                                            Minecraft var24 = mc;
                                            EntityPlayerSP var25 = var24.thePlayer;
                                            EntityLivingBase var36 = var5;
                                            if (var25 != var36) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1321512299) {
                                                    break label225;
                                                }

                                                var41 = 335855320 ^ var41;
                                                EntityLivingBase var26 = var5;
                                                String var27 = var26.getName();
                                                byte var28 = (byte)((FriendCommand.isFriend(var27)) ? 1 : 0);
                                                if (var28 == (2111581045 ^ var41)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -287220821) {
                                                        break label248;
                                                    }

                                                    var41 = 178648134 ^ var41;
                                                    IdleFighter var29 = this;
                                                    List var30 = var29.f642;
                                                    EntityLivingBase var37 = var5;
                                                    boolean var31 = var30.add(var37);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1144063589) {
                                                        break label227;
                                                    }

                                                    var41 ^= 3121865;
                                                } else {
                                                    var41 = m458(var41, 176838287);
                                                }
                                            } else {
                                                label193:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                        case 123186182:
                                                            break;
                                                        case 219400231:
                                                            var41 ^= 512682071;
                                                        case 1234371591:
                                                            break label193;
                                                        case 2057307819:
                                                        default:
                                                            break label227;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        label204:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                case 99411459:
                                                    var41 ^= 1396794403;
                                                    break label204;
                                                case 745937469:
                                                default:
                                                    break label225;
                                                case 1388512096:
                                                    break label204;
                                                case 1787911185:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1162612781) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1162612781) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1232738961 ^ var41)) {
                                                int var47 = 1258058680 ^ var41;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1924122759
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1482441908 ^ var41)
                                                    )
                                                 {
                                                    var47 = 465110282 ^ var41;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    label215:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                            case 121103170:
                                                var41 ^= 1443792918;
                                                break label215;
                                            case 927019425:
                                            default:
                                                break label219;
                                            case 1481800544:
                                                break label215;
                                            case 2052226390:
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var41) != 10255649) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var42) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var41)) {
                                            case -1924122759:
                                                var41 = m458(var41, 1127587664);
                                                break;
                                            case 180858721:
                                                var41 = 1405578323 ^ var41;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1795371525) {
                                            break label224;
                                        }

                                        var41 = 1254977541 ^ var41;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -169847248) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (302565914 ^ var41)) {
                                int var51 = 356591366 ^ var41;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1030271535
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1710993701 ^ var41)) {
                                    var51 = 1440100262 ^ var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -2138557864
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (389862920 ^ var41)) {
                                        var51 = 218525559 ^ var41;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1986552025
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (90044289 ^ var41)) {
                                            var51 = 1287389351 ^ var41;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 548982473
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (885475039 ^ var41)) {
                                                var51 = 2073860417 ^ var41;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1703711071
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (270236808 ^ var41)) {
                                                    var51 = 8183614 ^ var41;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1820201407
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                            == (1399754793 ^ var41)) {
                                                        var51 = 1295434754 ^ var41;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 180858721) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (196182757 ^ var41)) {
                            int var58 = 1759984290 ^ var41;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1795371525
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (254114314 ^ var41)) {
                                var58 = 1480443556 ^ var41;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1229108439
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (258344960 ^ var41)) {
                                    var58 = 254862814 ^ var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -557315432
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (941691434 ^ var41)) {
                                        var58 = 133636651 ^ var41;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1321512299) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (1943882674 ^ var41));

                int var46 = 1632906972 ^ var41;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -287220821) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (88947921 ^ var41)) {
                    int var49 = 1200377898 ^ var41;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 753071304
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1598042758 ^ var41)) {
                        var49 = 1674704107 ^ var41;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1144063589) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (306505593 ^ var41));

        int var10000 = 768572061 ^ var41;
        throw new RuntimeException("double");
    }

    private boolean m450(Entity par0) {
        int var49;
        label257: {
            label280: {
                var49 = 2005042824 ^ 1160186899 ^ 2096148222;
                label230:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1923687210) {
                    var49 ^= 1952292894;
                    Entity var2 = par0;
                    byte var4 = (byte)((var2 instanceof EntityPlayer) ? 1 : 0);
                    if (var4 != (973636731 ^ var49)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -800840743) {
                            break label280;
                        }

                        var49 ^= 466309517;
                        IdleFighter var5 = this;
                        MultipleBoolSetting var6 = var5.f643;
                        String var3 = erpycuvvca(m454(), m452(), var49);
                        BooleanSetting var7 = var6.getSetting(var3);
                        byte var8 = (byte)((var7.isEnabled()) ? 1 : 0);
                        if (var8 != (566482422 ^ var49)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 236892081) {
                                break label257;
                            }

                            var49 ^= 491957972;
                            Entity var9 = par0;
                            byte var10 = (byte)((var9.isInvisible()) ? 1 : 0);
                            if (var10 == (1016167202 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -460596975) {
                                    var49 = 1649140659 ^ var49;
                                    return (((byte)(1591384208 ^ var49)) != 0);
                                }
                                break label280;
                            }

                            label237:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                    case 89776640:
                                        var49 ^= 817358148;
                                        break label237;
                                    case 715810476:
                                    default:
                                        break label257;
                                    case 1152969740:
                                        break;
                                    case 1398756280:
                                        break label237;
                                }
                            }
                        } else {
                            label250:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                    case 23809871:
                                        var49 ^= 770001808;
                                    case 303407702:
                                        break label250;
                                    case 501364115:
                                    default:
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -153828214) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1546423232 ^ var49)) {
                                                int var10000 = 519183297 ^ var49;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1266653448
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (551150403 ^ var49)) {
                                                    var10000 = 736902388 ^ var49;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    case 826572101:
                                }
                            }
                        }
                    } else {
                        label244:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                case 7387814:
                                    var49 ^= 908991005;
                                    break label244;
                                case 768045842:
                                default:
                                    break label230;
                                case 1583112946:
                                    break;
                                case 2037267493:
                                    break label244;
                            }
                        }
                    }

                    Entity var12 = par0;
                    byte var13 = (byte)((var12 instanceof EntityPlayer) ? 1 : 0);
                    if (var13 != (203857510 ^ var49)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1630860080) {
                            break label257;
                        }

                        var49 = 563471420 ^ var49;
                        IdleFighter var14 = this;
                        MultipleBoolSetting var15 = var14.f643;
                        String var43 = erpycuvvca(m457(), m452(), var49);
                        BooleanSetting var16 = var15.getSetting(var43);
                        byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                        if (var17 != (766736986 ^ var49)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1838928593) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1838928593) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (996591418 ^ var49));

                                int var59 = 42361787 ^ var49;
                                throw new IllegalAccessException("double");
                            }

                            var49 = 1263648787 ^ var49;
                            Entity var18 = par0;
                            byte var19 = (byte)((var18.isInvisible()) ? 1 : 0);
                            if (var19 != (1726134857 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 924176971) {
                                    var49 = 242205783 ^ var49;
                                    return (((byte)(1754103327 ^ var49)) != 0);
                                }
                                break label257;
                            }

                            var49 = m458(var49, 1869428417);
                        } else {
                            var49 = 607975122 ^ var49;
                        }
                    } else {
                        var49 = m458(var49, 94966510);
                    }

                    label264: {
                        Entity var21 = par0;
                        byte var22 = (byte)((var21 instanceof EntityAnimal) ? 1 : 0);
                        if (var22 != (160402568 ^ var49)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1283220544) {
                                break label280;
                            }

                            var49 ^= 1201835133;
                            IdleFighter var23 = this;
                            MultipleBoolSetting var24 = var23.f643;
                            String var44 = erpycuvvca(m453(), m452(), var49);
                            BooleanSetting var25 = var24.getSetting(var44);
                            byte var26 = (byte)((var25.isEnabled()) ? 1 : 0);
                            if (var26 != (1311572213 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1902643114) {
                                    var49 = 1167468054 ^ var49;
                                    return (((byte)(196814562 ^ var49)) != 0);
                                }
                                break label264;
                            }

                            var49 ^= 350893048;
                        } else {
                            label220:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                    case 42346952:
                                        var49 ^= 1397276549;
                                        break label220;
                                    case 196157414:
                                    default:
                                        break label264;
                                    case 945566004:
                                        break;
                                    case 1041606582:
                                        break label220;
                                }
                            }
                        }

                        Entity var28 = par0;
                        byte var29 = (byte)((var28 instanceof EntityMob) ? 1 : 0);
                        if (var29 != (1523004173 ^ var49)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -700868502) {
                                break label280;
                            }

                            var49 ^= 2110381624;
                            IdleFighter var30 = this;
                            MultipleBoolSetting var31 = var30.f643;
                            String var45 = erpycuvvca(m455(), m452(), var49);
                            BooleanSetting var32 = var31.getSetting(var45);
                            byte var33 = (byte)((var32.isEnabled()) ? 1 : 0);
                            if (var33 != (655289653 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 947349929) {
                                    var49 = 502407850 ^ var49;
                                    return (((byte)(989646750 ^ var49)) != 0);
                                }
                                break label264;
                            }

                            var49 = m458(var49, 94309331);
                        } else {
                            var49 = 2018956779 ^ var49;
                        }

                        Entity var35 = par0;
                        byte var36 = (byte)((var35.isInvisible()) ? 1 : 0);
                        if (var36 == (579987174 ^ var49)) {
                            var49 = 1705243768 ^ var49;
                            return (((byte)(1194463902 ^ var49)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 344930097) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 965776626) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (359255577 ^ var49)) {
                                    int var73 = 1871601144 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 344930097
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (414449507 ^ var49)) {
                                        var73 = 35400804 ^ var49;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var49 = 144973736 ^ var49;
                        IdleFighter var37 = this;
                        MultipleBoolSetting var38 = var37.f643;
                        String var46 = erpycuvvca(m456(), m452(), var49);
                        BooleanSetting var39 = var38.getSetting(var46);
                        byte var40 = (byte)((var39.isEnabled()) ? 1 : 0);
                        if (var40 == (708180302 ^ var49)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                    case 29931826:
                                        var49 ^= 1829235664;
                                        return (((byte)(1194463902 ^ var49)) != 0);
                                    case 395164506:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1147924723) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (162700442 ^ var49));

                                        int var72 = 2098763896 ^ var49;
                                        throw new IOException("double");
                                    case 1166502858:
                                        return (((byte)(1194463902 ^ var49)) != 0);
                                    case 1361543958:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1370475121) {
                            var49 = 593103471 ^ var49;
                            return (((byte)(158331680 ^ var49)) != 0);
                        }
                        break label280;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1902643114) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1464783397 ^ var49)) {
                            int var64 = 1996856787 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 947349929
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1608408934 ^ var49)) {
                                var64 = 1361446741 ^ var49;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1923687210) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (49269249 ^ var49));

                int var58 = 1148690528 ^ var49;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1370475121) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (950139515 ^ var49)) {
                    int var66 = 1926891506 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1283220544
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (642930167 ^ var49)) {
                        var66 = 1971149889 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -800840743
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1960204633 ^ var49)) {
                            var66 = 1280671305 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -700868502
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1293680402 ^ var49)) {
                                var66 = 40439165 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1574516504
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1765381365 ^ var49)) {
                                    var66 = 746900234 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -460596975
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1737464871 ^ var49)) {
                                        var66 = 1870568387 ^ var49;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 236892081) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1017610084 ^ var49)) {
                int var60 = 772253301 ^ var49;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -672760583
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1354521430 ^ var49)) {
                    var60 = 1269711712 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1630860080
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (29389100 ^ var49)) {
                        var60 = 1110972722 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 924176971
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1894778749 ^ var49)) {
                            var60 = 48078100 ^ var49;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }
    }

    static {
        f650[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f650[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f650[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f650[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f650[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f650[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f650[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f650[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f650[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f650[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f650[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f650[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f650[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f650[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f650[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f650[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f650[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(9048513033691599358L).nextInt();
        f648 = 1492405795 ^ var3;
    }

    public static String erpycuvvca(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m452() {
        return new byte[]{
            92,
            70,
            36,
            87,
            82,
            106,
            96,
            22,
            70,
            114,
            65,
            65,
            25,
            44,
            92,
            23,
            119,
            105,
            36,
            55,
            73,
            32,
            14,
            111,
            97,
            118,
            47,
            116,
            13,
            13,
            45,
            7,
            47,
            92,
            102,
            113,
            83,
            117,
            13,
            82,
            53,
            53,
            106,
            39,
            69,
            50,
            109,
            47,
            8,
            32,
            73,
            86,
            98,
            24,
            114,
            76,
            22,
            114,
            36,
            58,
            26,
            90,
            47,
            31,
            9,
            99,
            58,
            11,
            46,
            81,
            48,
            42,
            82,
            95,
            106,
            55,
            125,
            42,
            55,
            93,
            85,
            107,
            51,
            110,
            11,
            96,
            57
        };
    }

    private static byte[] m453() {
        return new byte[]{-109, -118, 21, 39, 103, 51, 82, 77, 119, 44, 112, 19, 40, 113, 105, 83};
    }

    private static byte[] m454() {
        return new byte[]{-105, -113, 18, 51, 106, 52, 84, 69, 116, 62, 119, 18, 45, 102, 110, 80};
    }

    private static byte[] m455() {
        return new byte[]{-108, -116, 17, 40, 106, 60, 86, 65, 117, 55};
    }

    private static byte[] m456() {
        return new byte[]{
            -107, -119, 28, 47, 106, 52, 83, 80, 116, 44, 113, 10, 40, 125, 108, 70, 71, 55, 19, 98, 113, 98
        };
    }

    private static byte[] m457() {
        return new byte[]{
            -107, -113, 18, 41, 97, 50, 89, 88, 112, 44, 119, 4, 46, 118, 106, 76, 79, 51, 19, 100, 127, 100
        };
    }

    private static int m458(int par0, int par1) {
        return par1 ^ par0;
    }
}
