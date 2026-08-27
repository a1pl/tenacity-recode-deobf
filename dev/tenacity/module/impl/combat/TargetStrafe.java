package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.client.addons.mobends.util.SmoothVector3f;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.movement.Flight;
import dev.tenacity.module.impl.movement.Speed;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Timer;
import net.minecraft.util.Vec3;
import org.lwjglx.input.Keyboard;
import org.lwjgl.opengl.GL11;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class TargetStrafe extends Module {
    private static final MultipleBoolSetting f1482;
    public static final NumberSetting radius;
    private static final NumberSetting f1483;
    public static final BooleanSetting space;
    public static final BooleanSetting auto3rdPerson;
    private BooleanSetting f1484;
    private ColorSetting f1485;
    private static int f1486;
    private static int f1487;
    private EaseOutExpo f1488;
    private boolean f1489;
    private static int f1490;
    private transient int f1491;
    private static byte[] f1492;
    private static String[] f1493;

    public TargetStrafe() {
        super("TargetStrafe", Category.COMBAT, "strafe around targets");
        int var48 = 147437246 ^ 550861112;
        
        String var2 = "TargetStrafe";
        Category var3 = Category.COMBAT;
        String var4 = "strafe around targets";
        
        var48 = m1276(var48, 269487658);
        var48 = 1084574864 ^ 1473065764 ^ Integer.parseInt("795131416");
        this.f1491 = 1109346726 ^ f1490;
        var48 = 486696995 ^ var48;
        var48 = 1256625223 ^ var48;
        TargetStrafe var7 = this;
        String var21 = "Render";
        boolean var5 = true;
        BooleanSetting var13 = new BooleanSetting(var21, var5);
        var7.f1484 = var13;
        var48 = 1997315601 ^ var48;
        TargetStrafe var8 = this;
        String var22 = "Color";
        int var6 = -16711712;
        Color var31 = new Color(var6);
        ColorSetting var14 = new ColorSetting(var22, var31);
        var8.f1485 = var14;
        var48 = 2092408868 ^ var48;
        TargetStrafe var9 = this;
        short var23 = 250;
        NumberSetting var32 = radius;
        Double var33 = var32.getValue();
        double var34 = var33;
        Direction var45 = Direction.FORWARDS;
        EaseOutExpo var15 = new EaseOutExpo(var23, var34, var45);
        var9.f1488 = var15;
        var48 = 1636666631 ^ var48;
        TargetStrafe var10 = this;
        byte var16 = 7;
        Setting[] var17 = new Setting[var16];
        byte var24 = 0;
        MultipleBoolSetting var36 = f1482;
        var17[var24] = var36;
        byte var25 = 1;
        NumberSetting var37 = radius;
        var17[var25] = var37;
        byte var26 = 2;
        NumberSetting var38 = f1483;
        var17[var26] = var38;
        byte var27 = 3;
        BooleanSetting var39 = space;
        var17[var27] = var39;
        byte var28 = 4;
        BooleanSetting var40 = auto3rdPerson;
        var17[var28] = var40;
        byte var29 = 5;
        TargetStrafe var41 = this;
        BooleanSetting var42 = var41.f1484;
        var17[var29] = var42;
        byte var30 = 6;
        TargetStrafe var43 = this;
        ColorSetting var44 = var43.f1485;
        var17[var30] = var44;
        var10.addSettings(var17);
        var48 = 2118044841 ^ var48;
        TargetStrafe var11 = this;
        ColorSetting var12 = var11.f1485;
        TargetStrafe var18 = this;
        BooleanSetting var19 = var18.f1484;
        Predicate var20 = ParentAttribute.BOOLEAN_CONDITION;
        var12.addParent(var19, var20);
        var48 = 1325129939 ^ var48;
    }


    public void onMotionEvent(Location par0) {
        int var99;
        label735: {
            label734: {
                label794: {
                    label732: {
                        label731: {
                            label730: {
                                label729: {
                                    label728: {
                                        label727: {
                                            label800: {
                                                label724: {
                                                    label723: {
                                                        label722: {
                                                            label801: {
                                                                label758: {
                                                                    var99 = 1813105670 ^ 22026313 ^ 472936371;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == -1953636381) {
                                                                        var99 = 1548515706 ^ var99;
                                                                        byte var2 = (byte)((canStrafe()) ? 1 : 0);
                                                                        label710:
                                                                        if (var2 != (759022214 ^ var99)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != 1777210417) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1777210417
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != (1222147668 ^ var99)
                                                                                );

                                                                                int var165 = 1265628939 ^ var99;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var99 ^= 487344365;
                                                                            BooleanSetting var16 = auto3rdPerson;
                                                                            byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                                                                            if (var17 != (808553067 ^ var99)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -2121510055) {
                                                                                    break label758;
                                                                                }

                                                                                var99 = 236930652 ^ var99;
                                                                                Minecraft var18 = mc;
                                                                                GameSettings var19 = var18.gameSettings;
                                                                                int var20 = var19.thirdPersonView;
                                                                                if (var20 == (1043254327 ^ var99)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -243899975) {
                                                                                        break label794;
                                                                                    }

                                                                                    var99 = 680344809 ^ var99;
                                                                                    Minecraft var21 = mc;
                                                                                    GameSettings var22 = var21.gameSettings;
                                                                                    byte var73 = (byte)(
                                                                                        379842783 ^ var99
                                                                                    );
                                                                                    var22.thirdPersonView = var73;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -1256225040) {
                                                                                        break label735;
                                                                                    }

                                                                                    var99 = 1030560482 ^ var99;
                                                                                    TargetStrafe var23 = this;
                                                                                    byte var74 = (byte)(
                                                                                        734980669 ^ var99
                                                                                    );
                                                                                    var23.f1489 = (var74 != 0);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 1584878049) {
                                                                                        break label734;
                                                                                    }

                                                                                    var99 = 1084947749 ^ var99;
                                                                                } else {
                                                                                    var99 = m1276(var99, 1430969134);
                                                                                }
                                                                            } else {
                                                                                var99 = m1276(var99, 1532337522);
                                                                            }

                                                                            byte var24 = (byte)(1801721625 ^ var99);
                                                                            byte var4 = var24;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != 1528871115) {
                                                                                break label722;
                                                                            }

                                                                            var99 = 1293172778 ^ var99;
                                                                            byte var25 = (byte)(644896562 ^ var99);
                                                                            byte var5 = var25;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != 864205209) {
                                                                                break label723;
                                                                            }

                                                                            var99 = 1552537744 ^ var99;
                                                                            Minecraft var26 = mc;
                                                                            EntityPlayerSP var27 = var26.thePlayer;
                                                                            byte var28 = (byte)((var27.isCollidedHorizontally) ? 1 : 0);
                                                                            if (var28 != (2063175587 ^ var99)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -674464485) {
                                                                                    break label794;
                                                                                }

                                                                                var99 = 1786217925 ^ var99;
                                                                                int var67 = f1486;
                                                                                int var68 = -var67;
                                                                                f1486 = var68;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -2073013456) {
                                                                                    break label801;
                                                                                }

                                                                                var99 ^= 1105549366;
                                                                                byte var69 = (byte)(1365987921 ^ var99);
                                                                                var4 = var69;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -1956998526) {
                                                                                    break label800;
                                                                                }

                                                                                var99 ^= 1094754420;
                                                                                int var70 = f1486;
                                                                                byte var83 = (byte)(271315493 ^ var99);
                                                                                byte var71;
                                                                                if (var70 == var83) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -2124443360) {
                                                                                        break label731;
                                                                                    }

                                                                                    var99 = 1685242673 ^ var99;
                                                                                    var71 = (byte)(1952002324 ^ var99);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -1563850581) {
                                                                                        break label710;
                                                                                    }

                                                                                    var99 = 2085625078 ^ var99;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )
                                                                                            != 126391053) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IllegalAccessException();
                                                                                    } catch (IllegalAccessException var90) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var99
                                                                                        )) {
                                                                                            case 1078554392:
                                                                                                var99 = 300765595
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            case 1804963602:
                                                                                                var99 = m1276(
                                                                                                    var99, 1419169178
                                                                                                );
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -819731520) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != -819731520
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        363537817
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var115 = 2072946540
                                                                                                ^ var99;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = m1276(var99, 291299041);
                                                                                    }
                                                                                } else {
                                                                                    var99 = 1751999467 ^ var99;
                                                                                    var71 = (byte)(2017890767 ^ var99);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -1036743045) {
                                                                                        break label734;
                                                                                    }

                                                                                    var99 = 1895707478 ^ var99;
                                                                                }

                                                                                var5 = var71;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != 1170543816) {
                                                                                    break label732;
                                                                                }

                                                                                var99 = m1276(var99, 225916051);

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )
                                                                                        != 91396454) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                } catch (IOException var89) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var99
                                                                                    )) {
                                                                                        case 175671835:
                                                                                            var99 = 160958152 ^ var99;
                                                                                            break;
                                                                                        case 779923536:
                                                                                            var99 = m1276(
                                                                                                var99, 1830322561
                                                                                            );
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalAccessException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != 1186511963) {
                                                                                    break label801;
                                                                                }

                                                                                var99 = m1276(var99, 536790297);
                                                                            } else {
                                                                                var99 = m1276(var99, 1524197175);
                                                                                MultipleBoolSetting var29 = f1482;
                                                                                String var75 = nwwqvkubaw(
                                                                                    m1273(), var99
                                                                                );
                                                                                BooleanSetting var30 = var29.getSetting(var75);
                                                                                byte var31 = (byte)((var30.isEnabled()) ? 1 : 0);
                                                                                if (var31 != (539027604 ^ var99)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 17253537) {
                                                                                        break label710;
                                                                                    }

                                                                                    var99 ^= 823028695;
                                                                                    Minecraft var32 = mc;
                                                                                    GameSettings var33 = var32.gameSettings;
                                                                                    KeyBinding var34 = var33.keyBindLeft;
                                                                                    byte var35 = (byte)((var34.isPressed()) ? 1 : 0);
                                                                                    if (var35 != (288260931 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1988879848) {
                                                                                            break label710;
                                                                                        }

                                                                                        var99 = 399643367 ^ var99;
                                                                                        byte var36 = (byte)(
                                                                                            117215653 ^ var99
                                                                                        );
                                                                                        f1486 = var36;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 937725216) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != 937725216
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        425642307
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var121 = 1493971255
                                                                                                ^ var99;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = 672195928 ^ var99;
                                                                                        byte var37 = (byte)(
                                                                                            787248381 ^ var99
                                                                                        );
                                                                                        var4 = var37;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 2003019745) {
                                                                                            break label794;
                                                                                        }

                                                                                        var99 = 561496052 ^ var99;
                                                                                    } else {
                                                                                        var99 = m1276(var99, 515197003);
                                                                                    }

                                                                                    Minecraft var38 = mc;
                                                                                    GameSettings var39 = var38.gameSettings;
                                                                                    KeyBinding var40 = var39.keyBindRight;
                                                                                    byte var41 = (byte)((var40.isPressed()) ? 1 : 0);
                                                                                    if (var41 != (261868296 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 2094946368) {
                                                                                            break label730;
                                                                                        }

                                                                                        var99 ^= 1804946936;
                                                                                        byte var42 = (byte)(
                                                                                            -1678673649 ^ var99
                                                                                        );
                                                                                        f1486 = var42;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 544487299) {
                                                                                            break label730;
                                                                                        }

                                                                                        var99 ^= 1285781945;
                                                                                        byte var43 = (byte)(
                                                                                            682491720 ^ var99
                                                                                        );
                                                                                        var4 = var43;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1164966473) {
                                                                                            break label801;
                                                                                        }

                                                                                        var99 = 1790068583 ^ var99;
                                                                                        byte var44 = (byte)(
                                                                                            1109375022 ^ var99
                                                                                        );
                                                                                        var5 = var44;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 285065586) {
                                                                                            break label729;
                                                                                        }

                                                                                        var99 = 1903091904 ^ var99;
                                                                                    } else {
                                                                                        var99 = 1022006246 ^ var99;
                                                                                    }
                                                                                } else {
                                                                                    var99 = m1276(var99, 324120698);
                                                                                }

                                                                                MultipleBoolSetting var45 = f1482;
                                                                                String var76 = nwwqvkubaw(
                                                                                    m1274(), var99
                                                                                );
                                                                                BooleanSetting var46 = var45.getSetting(var76);
                                                                                byte var47 = (byte)((var46.isEnabled()) ? 1 : 0);
                                                                                if (var47 == (863066350 ^ var99)) {
                                                                                    var99 = 2092816875 ^ var99;
                                                                                } else {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -1685403791) {
                                                                                        break label728;
                                                                                    }

                                                                                    var99 = 1711531650 ^ var99;
                                                                                    TargetStrafe var48 = this;
                                                                                    byte var49 = (byte)((var48.m1256()) ? 1 : 0);
                                                                                    if (var49 != (1433583212 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1416236190) {
                                                                                            break label723;
                                                                                        }

                                                                                        var99 = 148265278 ^ var99;
                                                                                        int var50 = f1486;
                                                                                        int var51 = -var50;
                                                                                        f1486 = var51;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -316196206) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != -316196206
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        1931607877
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var123 = 1246031385
                                                                                                ^ var99;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = 2052407308 ^ var99;
                                                                                        byte var52 = (byte)(
                                                                                            670148447 ^ var99
                                                                                        );
                                                                                        var4 = var52;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1066220273) {
                                                                                            break label727;
                                                                                        }

                                                                                        var99 = 327065680 ^ var99;
                                                                                        byte var53 = (byte)(
                                                                                            881788686 ^ var99
                                                                                        );
                                                                                        var5 = var53;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -1535625103) {
                                                                                            break label724;
                                                                                        }

                                                                                        var99 = 2068022795 ^ var99;
                                                                                    } else {
                                                                                        label692:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )) {
                                                                                                case 93193603:
                                                                                                    var99 ^= 448675689;
                                                                                                case 258682175:
                                                                                                    break label692;
                                                                                                case 723206848:
                                                                                                default:
                                                                                                    break label732;
                                                                                                case 1256706182:
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                MultipleBoolSetting var54 = f1482;
                                                                                String var77 = nwwqvkubaw(
                                                                                    m1275(), var99
                                                                                );
                                                                                BooleanSetting var55 = var54.getSetting(var77);
                                                                                byte var56 = (byte)((var55.isEnabled()) ? 1 : 0);
                                                                                if (var56 != (1338802437 ^ var99)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 2120484906) {
                                                                                        break label729;
                                                                                    }

                                                                                    var99 = 1814394143 ^ var99;
                                                                                    TargetStrafe var57 = this;
                                                                                    byte var58 = (byte)((var57.m1257()) ? 1 : 0);
                                                                                    if (var58 != (602534938 ^ var99)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 525312209) {
                                                                                            break label731;
                                                                                        }

                                                                                        var99 = 2138440232 ^ var99;
                                                                                        int var59 = f1486;
                                                                                        int var60 = -var59;
                                                                                        f1486 = var60;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != -453004910) {
                                                                                            break label723;
                                                                                        }

                                                                                        var99 = 285667664 ^ var99;
                                                                                        byte var61 = (byte)(
                                                                                            1301874531 ^ var99
                                                                                        );
                                                                                        var4 = var61;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1825061650) {
                                                                                            break label724;
                                                                                        }

                                                                                        var99 = 162559650 ^ var99;
                                                                                        byte var62 = (byte)(
                                                                                            1143566784 ^ var99
                                                                                        );
                                                                                        var5 = var62;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 558599682) {
                                                                                            break label710;
                                                                                        }

                                                                                        var99 = 855679826 ^ var99;
                                                                                    } else {
                                                                                        label677:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )) {
                                                                                                case 93678363:
                                                                                                    var99 ^= 1421878920;
                                                                                                    break label677;
                                                                                                case 605889093:
                                                                                                default:
                                                                                                    break label730;
                                                                                                case 1720778958:
                                                                                                    break;
                                                                                                case 2133361914:
                                                                                                    break label677;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    var99 = m1276(var99, 954553239);
                                                                                }
                                                                            }

                                                                            byte var63 = var4;
                                                                            if (var63 != (1999229586 ^ var99)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -1186032493) {
                                                                                    break label800;
                                                                                }

                                                                                var99 = 269682102 ^ var99;
                                                                                int var64 = f1487;
                                                                                byte var78 = var5;
                                                                                byte var79;
                                                                                if (var78 != (1731909412 ^ var99)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 970373411) {
                                                                                        break label710;
                                                                                    }

                                                                                    var99 = 952314544 ^ var99;
                                                                                    var79 = (byte)(1610218901 ^ var99);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -3150686) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != -3150686
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != (1865701997 ^ var99)
                                                                                        );

                                                                                        int var132 = 591209632 ^ var99;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var99 = 1021823209 ^ var99;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var99
                                                                                            )
                                                                                            != 713916) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IOException();
                                                                                    } catch (IOException var88) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var99
                                                                                        )) {
                                                                                            case 163941048:
                                                                                                var99 = 139566602
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            case 418491371:
                                                                                                var99 = 1786190368
                                                                                                    ^ var99;
                                                                                                break;
                                                                                            default:
                                                                                                throw new RuntimeException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != 1263106792) {
                                                                                        break label735;
                                                                                    }

                                                                                    var99 = 2000251428 ^ var99;
                                                                                } else {
                                                                                    var99 = m1276(var99, 462872437);
                                                                                    var79 = (byte)(-2091649106 ^ var99);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        != -446676341) {
                                                                                        break label727;
                                                                                    }

                                                                                    var99 = 50089256 ^ var99;
                                                                                }

                                                                                int var65 = var64 + var79;
                                                                                NumberSetting var80 = f1483;
                                                                                Double var81 = var80.getValue();
                                                                                int var82 = var81.intValue();
                                                                                int var66 = var65 % var82;
                                                                                f1487 = var66;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    != -226350133) {
                                                                                    break label728;
                                                                                }

                                                                                var99 = 798130008 ^ var99;
                                                                            } else {
                                                                                label645:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var99
                                                                                    )) {
                                                                                        case 33324900:
                                                                                            break label645;
                                                                                        case 115437779:
                                                                                            var99 ^= 652994739;
                                                                                            break label645;
                                                                                        case 448688521:
                                                                                            break;
                                                                                        case 656720134:
                                                                                        default:
                                                                                            break label722;
                                                                                    }
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == -1911434998) {
                                                                                label606:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var99
                                                                                    )) {
                                                                                        case 1554608:
                                                                                        default:
                                                                                            break label724;
                                                                                        case 121030252:
                                                                                            break;
                                                                                        case 241697117:
                                                                                            var99 ^= 1700712144;
                                                                                        case 1686103853:
                                                                                            break label606;
                                                                                    }
                                                                                }

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var99
                                                                                        )
                                                                                        != 99626510) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                } catch (IOException var87) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var99
                                                                                    )) {
                                                                                        case -1712096944:
                                                                                            var99 = m1276(
                                                                                                var99, 832999176
                                                                                            );
                                                                                            break;
                                                                                        case -1528322167:
                                                                                            var99 = m1276(
                                                                                                var99, 369366227
                                                                                            );
                                                                                            break;
                                                                                        default:
                                                                                            throw new IOException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == 348586257) {
                                                                                    var99 = 753232625 ^ var99;
                                                                                    return;
                                                                                }
                                                                                break label727;
                                                                            }
                                                                            break label801;
                                                                        } else {
                                                                            label717:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var99
                                                                                )) {
                                                                                    case 128419294:
                                                                                        var99 ^= 1653090053;
                                                                                    case 1128112357:
                                                                                        BooleanSetting var6 = auto3rdPerson;
                                                                                        byte var7 = (byte)((var6.isEnabled()) ? 1 : 0);
                                                                                        if (var7
                                                                                            == (1337320835 ^ var99)) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var99
                                                                                                )) {
                                                                                                    case 175121176:
                                                                                                        var99 = 1103654736
                                                                                                            ^ var99;
                                                                                                        return;
                                                                                                    case 273756623:
                                                                                                        break;
                                                                                                    case 966598673:
                                                                                                    default:
                                                                                                        break label758;
                                                                                                    case 1239101447:
                                                                                                        return;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 2108632090) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        != 2108632090
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != (
                                                                                                        1611792565
                                                                                                            ^ var99
                                                                                                    )
                                                                                            );

                                                                                            int var113 = 686516307
                                                                                                ^ var99;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var99 = 1630845286 ^ var99;
                                                                                        Minecraft var8 = mc;
                                                                                        GameSettings var9 = var8.gameSettings;
                                                                                        int var10 = var9.thirdPersonView;
                                                                                        if (var10
                                                                                            == (780229861 ^ var99)) {
                                                                                            var99 = m1276(
                                                                                                var99, 553440822
                                                                                            );
                                                                                            return;
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            != 1946871593) {
                                                                                            break label801;
                                                                                        }

                                                                                        var99 = 252055437 ^ var99;
                                                                                        TargetStrafe var11 = this;
                                                                                        byte var12 = (byte)((var11.f1489) ? 1 : 0);
                                                                                        if (var12
                                                                                            == (562516840 ^ var99)) {
                                                                                            var99 = 804968891 ^ var99;
                                                                                            return;
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == 205167425) {
                                                                                            var99 ^= 1510887954;
                                                                                            Minecraft var13 = mc;
                                                                                            GameSettings var14 = var13.gameSettings;
                                                                                            byte var3 = (byte)(
                                                                                                2072576378 ^ var99
                                                                                            );
                                                                                            var14.thirdPersonView = var3;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                == -599258157) {
                                                                                                var99 = 838227379
                                                                                                    ^ var99;
                                                                                                TargetStrafe var15 = this;
                                                                                                byte var72 = (byte)(
                                                                                                    1249858761 ^ var99
                                                                                                );
                                                                                                var15.f1489 = (var72 != 0);
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != 1408935498) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                != 1408935498
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            != (
                                                                                                                2079924026
                                                                                                                    ^ var99
                                                                                                            )
                                                                                                    );

                                                                                                    int var112 = 357494138
                                                                                                        ^ var99;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                var99 = 1141038618
                                                                                                    ^ var99;
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        break label717;
                                                                                    case 465105451:
                                                                                    default:
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    != 1944868504
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                != (496805851 ^ var99)
                                                                                        );

                                                                                        int var10000 = 694072029
                                                                                            ^ var99;
                                                                                        throw new IOException("double");
                                                                                    case 899749467:
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                != -599258157
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (1773098615 ^ var99)) {
                                                                            int var133 = 660363142 ^ var99;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    == 558599682
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == (687633127 ^ var99)) {
                                                                                var133 = 1125182321 ^ var99;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == -1988879848
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == (362913174 ^ var99)) {
                                                                                    var133 = 165257122 ^ var99;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == -1953636381
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == (688695056 ^ var99)) {
                                                                                        var133 = 1115505560 ^ var99;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                == 970373411
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var99
                                                                                                )
                                                                                                == (2095813566 ^ var99)
                                                                                            )
                                                                                         {
                                                                                            var133 = 1349705578 ^ var99;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    == -1712096944
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var99
                                                                                                    )
                                                                                                    == (
                                                                                                        1914633021
                                                                                                            ^ var99
                                                                                                    )) {
                                                                                                var133 = 1999559826
                                                                                                    ^ var99;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        == 17253537
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var99
                                                                                                        )
                                                                                                        == (
                                                                                                            1142142669
                                                                                                                ^ var99
                                                                                                        )) {
                                                                                                    var133 = 340395599
                                                                                                        ^ var99;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            == -1563850581
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var99
                                                                                                            )
                                                                                                            == (
                                                                                                                983314385
                                                                                                                    ^ var99
                                                                                                            )) {
                                                                                                        var133 = 1774873460
                                                                                                            ^ var99;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                == 205167425
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var99
                                                                                                                )
                                                                                                                == (
                                                                                                                    1617879502
                                                                                                                        ^ var99
                                                                                                                )) {
                                                                                                            var133 = 463572256
                                                                                                                ^ var99;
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

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            != -2121510055
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        != (1774461982 ^ var99)
                                                                );

                                                                int var114 = 1147708315 ^ var99;
                                                                throw new IOException("double");
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        != 1186511963
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                    == (70148103 ^ var99)) {
                                                                    int var148 = 1660895233 ^ var99;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == 1078554392
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (917138123 ^ var99)) {
                                                                        var148 = 920490644 ^ var99;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == 1946871593
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                == (369231694 ^ var99)) {
                                                                            var148 = 1639231418 ^ var99;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                                    == -2073013456
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var99
                                                                                    )
                                                                                    == (1756219165 ^ var99)) {
                                                                                var148 = 1430042877 ^ var99;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == -1911434998
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var99
                                                                                        )
                                                                                        == (2036170465 ^ var99)) {
                                                                                    var148 = 63557476 ^ var99;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == 1164966473
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var99
                                                                                            )
                                                                                            == (117113948 ^ var99)) {
                                                                                        var148 = 877175232 ^ var99;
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
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1528871115
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (931927564 ^ var99)) {
                                                                int var163 = 330471039 ^ var99;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == 163941048
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == (1842321238 ^ var99)) {
                                                                    var163 = 505613189 ^ var99;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -453004910) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                            == (1909333320 ^ var99)) {
                                                            int var159 = 1058442267 ^ var99;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 864205209
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                    == (2030781 ^ var99)) {
                                                                var159 = 1670489883 ^ var99;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == -1416236190
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                        == (1593001155 ^ var99)) {
                                                                    var159 = 470509842 ^ var99;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == 1804963602
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                            == (78609965 ^ var99)) {
                                                                        var159 = 1339332859 ^ var99;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -1535625103) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                        == (1251639307 ^ var99)) {
                                                        int var157 = 1312892898 ^ var99;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1825061650
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (1983271052 ^ var99)) {
                                                            var157 = 427076822 ^ var99;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 779923536) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1313366513 ^ var99)) {
                                                    int var145 = 1994788941 ^ var99;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1956998526
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                            == (848094733 ^ var99)) {
                                                        var145 = 1729272983 ^ var99;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1186032493
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                                == (805861806 ^ var99)) {
                                                            var145 = 330894801 ^ var99;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 348586257) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1956223911 ^ var99)) {
                                                int var154 = 636676412 ^ var99;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 1066220273
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (672320555 ^ var99)) {
                                                    var154 = 1299200766 ^ var99;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -446676341
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99)
                                                            == (2024427123 ^ var99)) {
                                                        var154 = 1649080715 ^ var99;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -1528322167) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (997679222 ^ var99)) {
                                            int var142 = 67257981 ^ var99;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -226350133
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (316291581 ^ var99)) {
                                                var142 = 1227232102 ^ var99;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1685403791
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1943702568 ^ var99)
                                                    )
                                                 {
                                                    var142 = 1106623284 ^ var99;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 2120484906) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1664113769 ^ var99)) {
                                        int var128 = 308109502 ^ var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 285065586
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (2135871226 ^ var99)) {
                                            var128 = 20851321 ^ var99;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 2094946368) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (289775006 ^ var99)) {
                                    int var126 = 2119885797 ^ var99;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 544487299
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (250428144 ^ var99)) {
                                        var126 = 1347253380 ^ var99;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -2124443360) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1769405201 ^ var99)) {
                                int var124 = 1169927168 ^ var99;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 525312209
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (317835721 ^ var99)) {
                                    var124 = 138622510 ^ var99;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1170543816) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != (462536126 ^ var99));

                    int var122 = 1573013726 ^ var99;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != -674464485) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1397246393 ^ var99)) {
                        int var118 = 97636659 ^ var99;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -243899975
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (2063563178 ^ var99)) {
                            var118 = 381100957 ^ var99;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == 2003019745
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (825975656 ^ var99)) {
                                var118 = 66076791 ^ var99;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1584878049) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (920741059 ^ var99)) {
                    int var116 = 1357485208 ^ var99;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1036743045
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (378472263 ^ var99)) {
                        var116 = 1503077995 ^ var99;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) != 1263106792) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (808529665 ^ var99)) {
                int var130 = 1155954047 ^ var99;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == -1256225040
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var99) == (1486957245 ^ var99)) {
                    var130 = 226729237 ^ var99;
                    throw new IOException("double");
                }
            }
        }
    }


    public void onRender3DEvent(Render3DEvent par0) {
        int var42 = 1253397373 ^ 1423976432 ^ 472936371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 321444336) {
            var42 = 655192514 ^ var42;
            TargetStrafe var2 = this;
            BooleanSetting var6 = var2.f1484;
            byte var7 = (byte)((var6.isEnabled()) ? 1 : 0);
            if (var7 != (627600124 ^ var42)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 725833697) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 725833697) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (462287277 ^ var42));

                    int var65 = 1832035555 ^ var42;
                    throw new IOException("double");
                } else {
                    label245: {
                        var42 = 1943150360 ^ var42;
                        TargetStrafe var8 = this;
                        EaseOutExpo var9 = var8.f1488;
                        double var10 = var9.getEndPoint();
                        NumberSetting var4 = radius;
                        Double var32 = var4.getValue();
                        double var33 = var32;
                        double var66;
                        int var12 = (var66 = var10 - var33) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                        if (var12 != (1455060452 ^ var42)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1244418270) {
                                break label245;
                            }

                            var42 = 29929706 ^ var42;
                            TargetStrafe var13 = this;
                            EaseOutExpo var14 = var13.f1488;
                            NumberSetting var3 = radius;
                            Double var25 = var3.getValue();
                            double var26 = var25;
                            var14.setEndPoint(var26);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1147787150) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1147787150) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (297276096 ^ var42));

                                int var51 = 1192119336 ^ var42;
                                throw new IOException("double");
                            }

                            var42 = 473610964 ^ var42;
                        } else {
                            var42 = m1276(var42, 502401598);
                        }

                        label209: {
                            label246: {
                                byte var15 = (byte)((canStrafe()) ? 1 : 0);
                                byte var5 = var15;
                                label196:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1514405586) {
                                    var42 ^= 33322087;
                                    TargetStrafe var16 = this;
                                    EaseOutExpo var17 = var16.f1488;
                                    byte var28 = var5;
                                    Direction var31;
                                    if (var28 != (1253313469 ^ var42)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1436573162) {
                                            break label246;
                                        }

                                        var42 ^= 1689410470;
                                        var31 = Direction.FORWARDS;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1882357977) {
                                            break label245;
                                        }

                                        var42 = 2141997203 ^ var42;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 238673453) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var43) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                case -1924086718:
                                                    var42 = 846532312 ^ var42;
                                                    break;
                                                case 1573632626:
                                                    var42 = 677798174 ^ var42;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 519615107) {
                                            break label246;
                                        }

                                        label203:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                case 25188580:
                                                    var42 ^= 817515141;
                                                    break label203;
                                                case 1172825280:
                                                default:
                                                    break label196;
                                                case 1230749683:
                                                    break;
                                                case 2016699537:
                                                    break label203;
                                            }
                                        }
                                    } else {
                                        var42 ^= 1008377120;
                                        var31 = Direction.BACKWARDS;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1250642709) {
                                            break label246;
                                        }

                                        var42 ^= 634112584;
                                    }

                                    Animation var18 = var17.setDirection(var31);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1691687254) {
                                        break label209;
                                    }

                                    var42 ^= 948890032;
                                    byte var19 = var5;
                                    if (var19 == (1810609509 ^ var42)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1599974187) {
                                            break label246;
                                        }

                                        var42 ^= 1277559241;
                                        TargetStrafe var20 = this;
                                        EaseOutExpo var21 = var20.f1488;
                                        byte var22 = (byte)((var21.isDone()) ? 1 : 0);
                                        if (var22 != (667792556 ^ var42)) {
                                            var42 = m1276(var42, 1019258597);
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1047373153) {
                                            break label246;
                                        }

                                        var42 ^= 1563528151;
                                    } else {
                                        label184:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                case 18400408:
                                                    var42 ^= 286755358;
                                                case 368840108:
                                                    break label184;
                                                case 451703597:
                                                default:
                                                    break label209;
                                                case 1090388245:
                                            }
                                        }
                                    }

                                    TargetStrafe var23 = this;
                                    float var29 = 5.0F;
                                    int var35 = -2047066245 ^ var42;
                                    var23.m1255(var29, var35);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -673055781) {
                                        break label245;
                                    }

                                    var42 ^= 1475752646;
                                    TargetStrafe var24 = this;
                                    float var30 = 3.0F;
                                    TargetStrafe var36 = this;
                                    ColorSetting var37 = var36.f1485;
                                    Color var38 = var37.getColor();
                                    int var39 = var38.getRGB();
                                    var24.m1255(var30, var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1750101481) {
                                        var42 = 906436596 ^ var42;
                                        return;
                                    }
                                    break label246;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1514405586) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (658054431 ^ var42));

                                int var52 = 186702046 ^ var42;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1250642709) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (733299878 ^ var42)) {
                                    int var58 = 826815213 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1924086718
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1753664530 ^ var42)) {
                                        var58 = 1591042536 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1750101481
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (51931586 ^ var42)) {
                                            var58 = 1481863993 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1599974187
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1082023654 ^ var42)) {
                                                var58 = 408120143 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 519615107
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1932218720 ^ var42)
                                                    )
                                                 {
                                                    var58 = 1190447312 ^ var42;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1047373153
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (659162251 ^ var42)) {
                                                        var58 = 1868968357 ^ var42;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1436573162
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                == (1950559391 ^ var42)) {
                                                            var58 = 1400798390 ^ var42;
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

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1691687254) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (36108078 ^ var42));

                        int var57 = 623241464 ^ var42;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1882357977) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1391052801 ^ var42)) {
                            int var53 = 170560323 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1244418270
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1128025231 ^ var42)) {
                                var53 = 1386243242 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -664235448
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (690368447 ^ var42)) {
                                    var53 = 1595281492 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -673055781
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (746581434 ^ var42)) {
                                        var53 = 72606871 ^ var42;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                var42 = 1046837429 ^ var42;
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 321444336) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (54160438 ^ var42));

            int var10000 = 1035948109 ^ var42;
            throw new RuntimeException("double");
        }
    }

    public static boolean strafe(SmoothVector3f par0) {
        int var7 = 1493570795 ^ 2006787277 ^ 1580148245;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2053066341) {
            var7 = 515962646 ^ var7;
            SmoothVector3f var1 = par0;
            float var2 = MovementUtils.getSpeed();
            double var4 = var2;
            return strafe(var1, var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1940326699) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (883996522 ^ var7)) {
                int var10000 = 1434304386 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2053066341
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1353532176 ^ var7)) {
                    var10000 = 290685476 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static boolean strafe(SmoothVector3f par0, double par1) {
        int var29 = 844939051 ^ 514092769 ^ 1580148245;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1765818629) {
            var29 = 1541470801 ^ var29;
            byte var3 = (byte)((canStrafe()) ? 1 : 0);
            if (var3 == (691473806 ^ var29)) {
                var29 = m1276(var29, 1786009618);
                return (((byte)(1128486300 ^ var29)) != 0);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1236823153) {
                label142: {
                    var29 = 565519784 ^ var29;
                    SmoothVector3f var11 = par0;
                    double var4 = par1;
                    EntityLivingBase var6 = KillAura.target;
                    Vec3 var14 = var6.getPositionVector();
                    float var15 = RotationUtils.getYaw(var14);
                    int var7 = f1486;
                    double var16 = var7;
                    Minecraft var8 = mc;
                    EntityPlayerSP var18 = var8.thePlayer;
                    EntityLivingBase var9 = KillAura.target;
                    label118:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1141981488) {
                        var29 ^= 879898722;
                        float var19 = var18.getDistanceToEntity(var9);
                        double var20 = var19;
                        NumberSetting var10 = radius;
                        Double var25 = var10.getValue();
                        double var26 = var25;
                        double var48;
                        int var22 = (var48 = var20 - var26) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
                        double var23;
                        if (var22 <= (1022367812 ^ var29)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -410992095) {
                                break label118;
                            }

                            var29 = 1206852183 ^ var29;
                            var23 = 0.0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -654831461) {
                                break label142;
                            }

                            var29 = 1646967804 ^ var29;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 14156042) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var30) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                    case -911356040:
                                        var29 = 1851017153 ^ var29;
                                        break;
                                    case -895510751:
                                        var29 = 1311902922 ^ var29;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1156583053) {
                                break label142;
                            }

                            var29 = 167561732 ^ var29;
                        } else {
                            var29 = 1614861585 ^ var29;
                            var23 = 1.0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -444175702) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -444175702) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (63020606 ^ var29));

                                int var47 = 237085362 ^ var29;
                                throw new IOException("double");
                            }

                            var29 = 573438335 ^ var29;
                        }

                        setSpeed(var11, var4, var15, var16, var23);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -186015405) {
                            var29 = 1976655368 ^ var29;
                            return (((byte)(189557283 ^ var29)) != 0);
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -895510751) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1642019154 ^ var29)) {
                            int var43 = 1060258588 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -186015405
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (300832309 ^ var29)) {
                                var43 = 1515119507 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1141981488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (476303500 ^ var29)) {
                                    var43 = 1903623644 ^ var29;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -410992095
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (2034624914 ^ var29)) {
                                        var43 = 1464302656 ^ var29;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1156583053) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1618055964 ^ var29)) {
                        int var41 = 727032863 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -654831461
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1155051084 ^ var29)) {
                            var41 = 1876485338 ^ var29;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1236823153) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (874917347 ^ var29)) {
                        int var39 = 2048992205 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 437955810
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (112392609 ^ var29)) {
                            var39 = 1221349327 ^ var29;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -911356040) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (723375115 ^ var29)) {
                    int var10000 = 919619365 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1765818629
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (561311671 ^ var29)) {
                        var10000 = 1694377808 ^ var29;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public static boolean canStrafe() {
        int var33;
        label256: {
            label255: {
                label278: {
                    label253: {
                        label279: {
                            var33 = 633375909 ^ 754854962 ^ 1580148245;
                            var33 = 1009008947 ^ var33;
                            Client var0 = Client.INSTANCE;
                            ModuleManager var3 = var0.getModuleCollection();
                            Class<KillAura> var1 = KillAura.class;
                            Module var4 = var3.getModule(var1);
                            KillAura var5 = (KillAura)var4;
                            KillAura var2 = var5;
                            label240:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1504591243) {
                                var33 ^= 199558600;
                                Client var6 = Client.INSTANCE;
                                Class<TargetStrafe> var25 = TargetStrafe.class;
                                byte var7 = (byte)((var6.isEnabled(var25)) ? 1 : 0);
                                if (var7 == (1624294009 ^ var33)) {
                                    var33 = 1930606986 ^ var33;
                                    return (((byte)(331512819 ^ var33)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 109450187) {
                                    break label279;
                                }

                                var33 ^= 1365816052;
                                KillAura var8 = var2;
                                byte var9 = (byte)((var8.isEnabled()) ? 1 : 0);
                                if (var9 == (834171021 ^ var33)) {
                                    var33 = 578423678 ^ var33;
                                    return (((byte)(331512819 ^ var33)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1916566423) {
                                    break label253;
                                }

                                var33 ^= 454697910;
                                byte var10 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                if (var10 == (715281211 ^ var33)) {
                                    var33 = 962603208 ^ var33;
                                    return (((byte)(331512819 ^ var33)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1427282393) {
                                    break label278;
                                }

                                var33 ^= 46680893;
                                BooleanSetting var11 = space;
                                byte var12 = (byte)((var11.isEnabled()) ? 1 : 0);
                                if (var12 != (678041606 ^ var33)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1129365553) {
                                        break label278;
                                    }

                                    var33 ^= 674737568;
                                    byte var13 = (byte)(6141343 ^ var33);
                                    byte var14 = (byte)((Keyboard.isKeyDown(var13)) ? 1 : 0);
                                    if (var14 == (6141350 ^ var33)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 49130800) {
                                            var33 = 329240149 ^ var33;
                                            return (((byte)(331512819 ^ var33)) != 0);
                                        }
                                        break label256;
                                    }

                                    label247:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                            case 5757462:
                                                var33 ^= 12402883;
                                                break label247;
                                            case 463878883:
                                                break;
                                            case 1251272791:
                                                break label247;
                                            case 1384597053:
                                            default:
                                                break label240;
                                        }
                                    }
                                } else {
                                    label238:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                            case 239970017:
                                                var33 ^= 680193379;
                                                break label238;
                                            case 929863375:
                                                break;
                                            case 1675508410:
                                            default:
                                                break label253;
                                            case 1977753704:
                                                break label238;
                                        }
                                    }
                                }

                                Client var15 = Client.INSTANCE;
                                Class<Speed> var26 = Speed.class;
                                byte var16 = (byte)((var15.isEnabled(var26)) ? 1 : 0);
                                if (var16 == (14742885 ^ var33)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 117943080) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 117943080) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1896137371 ^ var33));

                                        int var42 = 452914086 ^ var33;
                                        throw new RuntimeException("double");
                                    }

                                    var33 = 1121704004 ^ var33;
                                    Client var17 = Client.INSTANCE;
                                    Class<Flight> var27 = Flight.class;
                                    byte var18 = (byte)((var17.isEnabled(var27)) ? 1 : 0);
                                    if (var18 == (1111174433 ^ var33)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 299460874) {
                                            var33 = 1414733302 ^ var33;
                                            return (((byte)(375926999 ^ var33)) != 0);
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1287551304) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (928549107 ^ var33)) {
                                                int var40 = 550040717 ^ var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 299460874
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (675070124 ^ var33)) {
                                                    var40 = 950848959 ^ var33;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    var33 = 207419524 ^ var33;
                                } else {
                                    label230:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                            case 13821678:
                                                var33 ^= 1317478592;
                                            case 191363189:
                                                break label230;
                                            case 309187348:
                                            default:
                                                break label255;
                                            case 845523169:
                                        }
                                    }
                                }

                                EntityLivingBase var20 = KillAura.target;
                                if (var20 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1933487402) {
                                        break label278;
                                    }

                                    var33 ^= 758744224;
                                    KillAura var21 = var2;
                                    EntityLivingBase var28 = KillAura.target;
                                    byte var22 = (byte)((var21.isValid(var28)) ? 1 : 0);
                                    if (var22 != (1667125509 ^ var33)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 452102187) {
                                            var33 ^= 1402425314;
                                            byte var23 = (byte)(818487014 ^ var33);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2042038471) {
                                                var33 = 709979268 ^ var33;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 59197191) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var32) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                                        case -725380328:
                                                            var33 = 1564682841 ^ var33;
                                                            break;
                                                        case 1618923568:
                                                            var33 = 1272218172 ^ var33;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1054523858) {
                                                    var33 = m1276(var33, 961394813);
                                                    return (var23 != 0);
                                                }
                                            }
                                            break label255;
                                        }
                                        break label278;
                                    }

                                    var33 ^= 838776535;
                                } else {
                                    label222:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                            case 132735880:
                                                var33 ^= 482816631;
                                                break label222;
                                            case 638329915:
                                            default:
                                                break label279;
                                            case 1456953141:
                                                break label222;
                                            case 1997100207:
                                        }
                                    }
                                }

                                byte var56 = (byte)(1386276818 ^ var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1794687342) {
                                    var33 = 741738389 ^ var33;
                                    return (var56 != 0);
                                }
                                break label256;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1504591243) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (550796166 ^ var33));

                            int var10000 = 1672845931 ^ var33;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1642864744) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (564690741 ^ var33)) {
                                int var54 = 1928447907 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 109450187
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1594514511 ^ var33)) {
                                    var54 = 1819691332 ^ var33;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1916566423) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (2143175035 ^ var33));

                    int var53 = 148577922 ^ var33;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -189332933) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (552502229 ^ var33)) {
                        int var47 = 1585367178 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1618923568
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1662441952 ^ var33)) {
                            var47 = 185422075 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 452102187
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1681278599 ^ var33)) {
                                var47 = 845909631 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1427282393
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (342768016 ^ var33)) {
                                    var47 = 1485235694 ^ var33;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1933487402
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1166733049 ^ var33)) {
                                        var47 = 1449261748 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1129365553
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1004165358 ^ var33)) {
                                            var47 = 82034304 ^ var33;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -2042038471) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (636156709 ^ var33)) {
                    int var43 = 1428431079 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1054523858
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1942183702 ^ var33)) {
                        var43 = 397897261 ^ var33;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1794687342) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2027466085 ^ var33)) {
                int var45 = 233940750 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 49130800
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (716273474 ^ var33)) {
                    var45 = 1353602068 ^ var33;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static void setSpeed(SmoothVector3f par0, double par1, float par2, double par3, double par4) {
        int var392 = 1945662458 ^ 1250736979 ^ 1580148245;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 987723235) {
            label606: {
                label605: {
                    label604: {
                        label603: {
                            label663: {
                                label600: {
                                    label660: {
                                        label598: {
                                            label597: {
                                                label661: {
                                                    label595: {
                                                        label594: {
                                                            label593: {
                                                                label631: {
                                                                    var392 = 649364418 ^ var392;
                                                                    EntityLivingBase var8 = KillAura.target;
                                                                    EntityLivingBase var22 = var8;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == 259746802) {
                                                                        var392 = 647032980 ^ var392;
                                                                        NumberSetting var43 = radius;
                                                                        Double var44 = var43.getValue();
                                                                        double var45 = var44;
                                                                        double var23 = var45;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            != 1006432083) {
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != 1407594065
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == (694789786 ^ var392)) {
                                                                                    int var462 = 1130456778 ^ var392;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == 1006432083
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == (687337168 ^ var392)) {
                                                                                        var462 = 202951052 ^ var392;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        var392 = 576586451 ^ var392;
                                                                        NumberSetting var47 = f1483;
                                                                        Double var48 = var47.getValue();
                                                                        int var49 = var48.intValue();
                                                                        int var25 = var49;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            != 688716234) {
                                                                            break label631;
                                                                        }

                                                                        var392 = 2098606671 ^ var392;
                                                                        double var50 = Math.PI * 2;
                                                                        int var11 = var25;
                                                                        double var196 = var11;
                                                                        double var52 = var50 / var196;
                                                                        double var26 = var52;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            != -1044550735) {
                                                                            break label593;
                                                                        }

                                                                        var392 = 1094847944 ^ var392;
                                                                        double var54 = var26;
                                                                        int var198 = f1487;
                                                                        double var199 = var198;
                                                                        double var56 = var54 * var199;
                                                                        double var58 = StrictMath.sin(var56);
                                                                        double var201 = var23;
                                                                        double var60 = var58 * var201;
                                                                        double var203 = par4;
                                                                        double var62 = var60 * var203;
                                                                        double var28 = var62;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            != -877853197) {
                                                                            break label594;
                                                                        }

                                                                        var392 = 1221998192 ^ var392;
                                                                        double var64 = var26;
                                                                        int var205 = f1487;
                                                                        double var206 = var205;
                                                                        double var66 = var64 * var206;
                                                                        double var68 = StrictMath.cos(var66);
                                                                        double var208 = var23;
                                                                        double var70 = var68 * var208;
                                                                        double var30 = var70;
                                                                        label572:
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            == -1927498127) {
                                                                            label617: {
                                                                                var392 = 116349291 ^ var392;
                                                                                double var72 = par4;
                                                                                double var210 = 0.0;
                                                                                double var464;
                                                                                int var74 = (var464 = var72 - var210)
                                                                                        == 0.0
                                                                                    ? 0
                                                                                    : (var464 < 0.0 ? -1 : 1);
                                                                                if (var74 == (927780773 ^ var392)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -1167688407) {
                                                                                        break label660;
                                                                                    }

                                                                                    var392 = 196874784 ^ var392;
                                                                                    double var75 = par4;
                                                                                    double var212 = 0.0;
                                                                                    double var465;
                                                                                    int var77 = (
                                                                                                var465 = var75 - var212
                                                                                            )
                                                                                            == 0.0
                                                                                        ? 0
                                                                                        : (var465 < 0.0 ? -1 : 1);
                                                                                    if (var77 == (1022418309 ^ var392)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -410588119) {
                                                                                            break label572;
                                                                                        }

                                                                                        var392 = 811781117 ^ var392;
                                                                                        SmoothVector3f var78 = par0;
                                                                                        double var9 = 0.0;
                                                                                        var78.setX(var9);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1687204800) {
                                                                                            break label663;
                                                                                        }

                                                                                        var392 = 1069833642 ^ var392;
                                                                                        SmoothVector3f var79 = par0;
                                                                                        double var174 = 0.0;
                                                                                        var79.setZ(var174);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -1699586415) {
                                                                                            break label606;
                                                                                        }

                                                                                        var392 = m1276(
                                                                                            var392, 259390142
                                                                                        );

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var392
                                                                                                )
                                                                                                != 75832290) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new RuntimeException();
                                                                                        } catch (RuntimeException var394) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var392
                                                                                            )) {
                                                                                                case -1837222182:
                                                                                                    var392 = m1276(
                                                                                                        var392,
                                                                                                        1094092142
                                                                                                    );
                                                                                                    break;
                                                                                                case -518157471:
                                                                                                    var392 = m1276(
                                                                                                        var392,
                                                                                                        794489561
                                                                                                    );
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                != -1681252952) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var392
                                                                                                            )
                                                                                                            != -1681252952
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var392
                                                                                                        )
                                                                                                        != (
                                                                                                            663870667
                                                                                                                ^ var392
                                                                                                        )
                                                                                                );

                                                                                                int var414 = 219665362
                                                                                                    ^ var392;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var392 = m1276(
                                                                                                var392, 1819553555
                                                                                            );
                                                                                            break label617;
                                                                                        }
                                                                                    }

                                                                                    var392 = 724754483 ^ var392;
                                                                                } else {
                                                                                    var392 = 546238995 ^ var392;
                                                                                }

                                                                                byte var117 = (byte)((ServerUtils.isGeniuneHypixel()) ? 1 : 0);
                                                                                if (var117 != (398605750 ^ var392)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -1106121296) {
                                                                                        break label593;
                                                                                    }

                                                                                    var392 = 1415012624 ^ var392;
                                                                                    double var118 = par1;
                                                                                    double var236 = 0.3375;
                                                                                    double var120 = Math.min(
                                                                                        var118, var236
                                                                                    );
                                                                                    par1 = var120;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != 480961842) {
                                                                                        break label661;
                                                                                    }

                                                                                    var392 = 1116568018 ^ var392;
                                                                                } else {
                                                                                    label581:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var392
                                                                                        )) {
                                                                                            case 235421778:
                                                                                                var392 ^= 383391938;
                                                                                                break label581;
                                                                                            case 256616085:
                                                                                            default:
                                                                                                break label595;
                                                                                            case 373063559:
                                                                                                break label581;
                                                                                            case 416650738:
                                                                                        }
                                                                                    }
                                                                                }

                                                                                byte var122 = (byte)(18359668 ^ var392);
                                                                                byte var386 = var122;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    != 146877344) {
                                                                                    break label595;
                                                                                }

                                                                                var392 = 308978067 ^ var392;
                                                                                MultipleBoolSetting var123 = f1482;
                                                                                String var178 = nwwqvkubaw(
                                                                                    m1271(), var392
                                                                                );
                                                                                BooleanSetting var124 = var123.getSetting(var178);
                                                                                byte var125 = (byte)((var124.isEnabled()) ? 1 : 0);
                                                                                if (var125 != (326272231 ^ var392)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -1684789448) {
                                                                                        break label572;
                                                                                    }

                                                                                    var392 = 1743391792 ^ var392;
                                                                                    Minecraft var238 = mc;
                                                                                    EntityPlayerSP var239 = var238.thePlayer;
                                                                                    double var240 = var239.posX;
                                                                                    Minecraft var301 = mc;
                                                                                    EntityPlayerSP var302 = var301.thePlayer;
                                                                                    double var303 = var302.posY;
                                                                                    Minecraft var17 = mc;
                                                                                    EntityPlayerSP var341 = var17.thePlayer;
                                                                                    float var342 = var341.getEyeHeight();
                                                                                    double var343 = var342;
                                                                                    double var305 = var303 + var343;
                                                                                    Minecraft var345 = mc;
                                                                                    EntityPlayerSP var346 = var345.thePlayer;
                                                                                    double var347 = var346.posZ;
                                                                                    Vec3 var126 = new Vec3(
                                                                                        var240, var305, var347
                                                                                    );
                                                                                    Vec3 var34 = var126;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -1530640709) {
                                                                                        break label597;
                                                                                    }

                                                                                    var392 = 1430806207 ^ var392;
                                                                                    float var127 = 0.0F;
                                                                                    float var179 = 90.0F;
                                                                                    Vec3 var128 = RotationUtils.yawPitchToVec(
                                                                                        var127, var179
                                                                                    );
                                                                                    Vec3 var389 = var128;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != 243708737) {
                                                                                        break label604;
                                                                                    }

                                                                                    var392 = 1566565352 ^ var392;
                                                                                    Minecraft var129 = mc;
                                                                                    WorldClient var130 = var129.theWorld;
                                                                                    Vec3 var180 = var34;
                                                                                    Vec3 var242 = var34;
                                                                                    Vec3 var12 = var389;
                                                                                    double var286 = var12.xCoord;
                                                                                    double var15 = 5.0;
                                                                                    double var288 = var286 * var15;
                                                                                    Vec3 var335 = var389;
                                                                                    double var336 = var335.yCoord;
                                                                                    double var18 = 5.0;
                                                                                    double var338 = var336 * var18;
                                                                                    Vec3 var375 = var389;
                                                                                    double var376 = var375.zCoord;
                                                                                    double var20 = 5.0;
                                                                                    double var378 = var376 * var20;
                                                                                    Vec3 var243 = var242.addVector(
                                                                                        var288, var338, var378
                                                                                    );
                                                                                    byte var290 = (byte)(
                                                                                        2089760128 ^ var392
                                                                                    );
                                                                                    byte var307 = (byte)(
                                                                                        2089760128 ^ var392
                                                                                    );
                                                                                    byte var340 = (byte)(
                                                                                        2089760128 ^ var392
                                                                                    );
                                                                                    MovingObjectPosition var131 = var130.rayTraceBlocks(
                                                                                        var180,
                                                                                        var243,
                                                                                        (var290 != 0),
                                                                                        (var307 != 0),
                                                                                        (var340 != 0)
                                                                                    );
                                                                                    if (var131 == null) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -461788157) {
                                                                                            break label603;
                                                                                        }

                                                                                        var392 = 1460680896 ^ var392;
                                                                                        SmoothVector3f var132 = par0;
                                                                                        double var181 = 0.0;
                                                                                        var132.setX(var181);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1559783937) {
                                                                                            break label604;
                                                                                        }

                                                                                        var392 = 1387123263 ^ var392;
                                                                                        SmoothVector3f var133 = par0;
                                                                                        double var183 = 0.0;
                                                                                        var133.setZ(var183);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -912851973) {
                                                                                            break label606;
                                                                                        }

                                                                                        var392 = 257123236 ^ var392;
                                                                                        byte var134 = (byte)(
                                                                                            1986116826 ^ var392
                                                                                        );
                                                                                        var386 = var134;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -1290934565) {
                                                                                            break label572;
                                                                                        }

                                                                                        var392 = 251714287 ^ var392;
                                                                                    } else {
                                                                                        var392 = 99505076 ^ var392;
                                                                                    }
                                                                                } else {
                                                                                    var392 = 1779688147 ^ var392;
                                                                                }

                                                                                byte var135 = var386;
                                                                                if (var135 == (2036426292 ^ var392)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -888458845) {
                                                                                        break label663;
                                                                                    }

                                                                                    var392 = 1971269153 ^ var392;
                                                                                    MultipleBoolSetting var136 = f1482;
                                                                                    String var185 = nwwqvkubaw(
                                                                                        m1272(), var392
                                                                                    );
                                                                                    BooleanSetting var137 = var136.getSetting(
                                                                                        var185
                                                                                    );
                                                                                    byte var138 = (byte)((var137.isEnabled()) ? 1 : 0);
                                                                                    double var387;
                                                                                    if (var138 != (203311125 ^ var392)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1626489000) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var392
                                                                                                        )
                                                                                                        != 1626489000
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var392
                                                                                                    )
                                                                                                    != (
                                                                                                        583728763
                                                                                                            ^ var392
                                                                                                    )
                                                                                            );

                                                                                            int var424 = 1935128191
                                                                                                ^ var392;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var392 = 1815469926 ^ var392;
                                                                                        EntityLivingBase var154 = var22;
                                                                                        double var155 = var154.posX;
                                                                                        EntityLivingBase var255 = var22;
                                                                                        float var256 = var255.rotationYaw;
                                                                                        double var257 = var256;
                                                                                        double var259 = StrictMath.toRadians(
                                                                                            var257
                                                                                        );
                                                                                        double var261 = StrictMath.sin(
                                                                                            var259
                                                                                        );
                                                                                        double var263 = -var261;
                                                                                        double var321 = -2.0;
                                                                                        double var265 = var263 * var321;
                                                                                        double var157 = var155 + var265;
                                                                                        double var37 = var157;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 22854555) {
                                                                                            break label605;
                                                                                        }

                                                                                        var392 ^= 1337528651;
                                                                                        EntityLivingBase var159 = var22;
                                                                                        double var160 = var159.posZ;
                                                                                        EntityLivingBase var267 = var22;
                                                                                        float var268 = var267.rotationYaw;
                                                                                        double var269 = var268;
                                                                                        double var271 = StrictMath.toRadians(
                                                                                            var269
                                                                                        );
                                                                                        double var273 = StrictMath.cos(
                                                                                            var271
                                                                                        );
                                                                                        double var323 = -2.0;
                                                                                        double var275 = var273 * var323;
                                                                                        double var162 = var160 + var275;
                                                                                        double var41 = var162;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 2090086849) {
                                                                                            break label598;
                                                                                        }

                                                                                        var392 ^= 1578014396;
                                                                                        double var164 = var37;
                                                                                        Minecraft var277 = mc;
                                                                                        EntityPlayerSP var278 = var277.thePlayer;
                                                                                        double var279 = var278.posX;
                                                                                        double var166 = var164 - var279;
                                                                                        EntityLivingBase var281 = var22;
                                                                                        double var282 = var281.posY;
                                                                                        Minecraft var325 = mc;
                                                                                        EntityPlayerSP var326 = var325.thePlayer;
                                                                                        double var327 = var326.posY;
                                                                                        Minecraft var363 = mc;
                                                                                        EntityPlayerSP var364 = var363.thePlayer;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -1931443165) {
                                                                                            break label631;
                                                                                        }

                                                                                        var392 ^= 947494984;
                                                                                        float var365 = var364.getEyeHeight();
                                                                                        double var366 = var365;
                                                                                        double var329 = var327 + var366;
                                                                                        double var284 = var282 - var329;
                                                                                        double var331 = var41;
                                                                                        Minecraft var368 = mc;
                                                                                        EntityPlayerSP var369 = var368.thePlayer;
                                                                                        double var370 = var369.posZ;
                                                                                        double var333 = var331 - var370;
                                                                                        Minecraft var372 = mc;
                                                                                        EntityPlayerSP var373 = var372.thePlayer;
                                                                                        float var374 = var373.rotationYaw;
                                                                                        Minecraft var383 = mc;
                                                                                        EntityPlayerSP var384 = var383.thePlayer;
                                                                                        float var385 = var384.rotationPitch;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1328383586) {
                                                                                            break label597;
                                                                                        }

                                                                                        var392 = 1188421772 ^ var392;
                                                                                        float[] var168 = RotationUtils.getRotationsTo(
                                                                                            var166,
                                                                                            var284,
                                                                                            var333,
                                                                                            var374,
                                                                                            var385
                                                                                        );
                                                                                        byte var195 = (byte)(
                                                                                            254824512 ^ var392
                                                                                        );
                                                                                        float var169 = var168[var195];
                                                                                        double var170 = var169;
                                                                                        double var172 = StrictMath.toRadians(
                                                                                            var170
                                                                                        );
                                                                                        var387 = var172;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 2038596096) {
                                                                                            break label604;
                                                                                        }

                                                                                        var392 = 1540290885 ^ var392;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -1477097430) {
                                                                                            break label603;
                                                                                        }

                                                                                        var392 = m1276(
                                                                                            var392, 833697971
                                                                                        );

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var392
                                                                                                )
                                                                                                != 71978783) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IOException();
                                                                                        } catch (IOException var395) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var392
                                                                                            )) {
                                                                                                case 712805811:
                                                                                                    var392 = m1276(
                                                                                                        var392,
                                                                                                        126524849
                                                                                                    );
                                                                                                    break;
                                                                                                case 737528249:
                                                                                                    var392 = 1203483952
                                                                                                        ^ var392;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 371744827) {
                                                                                            break label597;
                                                                                        }

                                                                                        label553:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var392
                                                                                            )) {
                                                                                                case 257795464:
                                                                                                    var392 ^= 1702245000;
                                                                                                    break label553;
                                                                                                case 584851264:
                                                                                                    break;
                                                                                                case 974746778:
                                                                                                    break label553;
                                                                                                case 1227190370:
                                                                                                default:
                                                                                                    break label605;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var392 = m1276(
                                                                                            var392, 1068881540
                                                                                        );
                                                                                        EntityLivingBase var139 = var22;
                                                                                        double var140 = var139.posX;
                                                                                        double var244 = var28;
                                                                                        double var142 = var140 + var244;
                                                                                        Minecraft var246 = mc;
                                                                                        EntityPlayerSP var247 = var246.thePlayer;
                                                                                        double var248 = var247.posX;
                                                                                        double var144 = var142 - var248;
                                                                                        EntityLivingBase var250 = var22;
                                                                                        double var251 = var250.posY;
                                                                                        Minecraft var308 = mc;
                                                                                        EntityPlayerSP var309 = var308.thePlayer;
                                                                                        double var310 = var309.posY;
                                                                                        Minecraft var349 = mc;
                                                                                        EntityPlayerSP var350 = var349.thePlayer;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -1654852471) {
                                                                                            break label603;
                                                                                        }

                                                                                        var392 = 2043450814 ^ var392;
                                                                                        float var351 = var350.getEyeHeight();
                                                                                        double var352 = var351;
                                                                                        double var312 = var310 + var352;
                                                                                        double var253 = var251 - var312;
                                                                                        EntityLivingBase var314 = var22;
                                                                                        double var315 = var314.posZ;
                                                                                        double var354 = var30;
                                                                                        double var317 = var315 + var354;
                                                                                        Minecraft var356 = mc;
                                                                                        EntityPlayerSP var357 = var356.thePlayer;
                                                                                        double var358 = var357.posZ;
                                                                                        double var319 = var317 - var358;
                                                                                        Minecraft var360 = mc;
                                                                                        EntityPlayerSP var361 = var360.thePlayer;
                                                                                        float var362 = var361.rotationYaw;
                                                                                        Minecraft var380 = mc;
                                                                                        EntityPlayerSP var381 = var380.thePlayer;
                                                                                        float var382 = var381.rotationPitch;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1396201850) {
                                                                                            break label604;
                                                                                        }

                                                                                        var392 = 847566079 ^ var392;
                                                                                        float[] var146 = RotationUtils.getRotationsTo(
                                                                                            var144,
                                                                                            var253,
                                                                                            var319,
                                                                                            var362,
                                                                                            var382
                                                                                        );
                                                                                        byte var186 = (byte)(
                                                                                            2028199888 ^ var392
                                                                                        );
                                                                                        float var147 = var146[var186];
                                                                                        double var148 = var147;
                                                                                        double var150 = StrictMath.toRadians(
                                                                                            var148
                                                                                        );
                                                                                        var387 = var150;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != -954270077) {
                                                                                            break label597;
                                                                                        }

                                                                                        var392 ^= 2136007007;
                                                                                    }

                                                                                    SmoothVector3f var152 = par0;
                                                                                    double var187 = par1;
                                                                                    double var291 = var387;
                                                                                    double var293 = StrictMath.sin(
                                                                                        var291
                                                                                    );
                                                                                    double var295 = -var293;
                                                                                    double var189 = var187 * var295;
                                                                                    var152.setX(var189);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != 1033499768) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var392
                                                                                                    )
                                                                                                    != 1033499768
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                != (1358117144 ^ var392)
                                                                                        );

                                                                                        int var425 = 1985881493
                                                                                            ^ var392;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var392 ^= 1422604413;
                                                                                    SmoothVector3f var153 = par0;
                                                                                    double var191 = par1;
                                                                                    double var297 = var387;
                                                                                    double var299 = StrictMath.cos(
                                                                                        var297
                                                                                    );
                                                                                    double var193 = var191 * var299;
                                                                                    var153.setZ(var193);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        != -1681901678) {
                                                                                        break label631;
                                                                                    }

                                                                                    var392 ^= 745892436;
                                                                                } else {
                                                                                    var392 = 107743890 ^ var392;
                                                                                }
                                                                            }

                                                                            EntityLivingBase var80 = var22;
                                                                            double var81 = var80.posX;
                                                                            double var214 = var28;
                                                                            double var83 = var81 + var214;
                                                                            Minecraft var216 = mc;
                                                                            EntityPlayerSP var217 = var216.thePlayer;
                                                                            double var218 = var217.posX;
                                                                            double var85 = var83 - var218;
                                                                            double var87 = Math.abs(var85);
                                                                            double var32 = var87;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var392
                                                                                )
                                                                                == -127179469) {
                                                                                var392 = 2009983095 ^ var392;
                                                                                EntityLivingBase var89 = var22;
                                                                                double var90 = var89.posZ;
                                                                                double var220 = var30;
                                                                                double var92 = var90 + var220;
                                                                                Minecraft var222 = mc;
                                                                                EntityPlayerSP var223 = var222.thePlayer;
                                                                                double var224 = var223.posZ;
                                                                                double var94 = var92 - var224;
                                                                                double var96 = Math.abs(var94);
                                                                                double var35 = var96;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    != 1174677128) {
                                                                                    break label661;
                                                                                }

                                                                                var392 = 146337646 ^ var392;
                                                                                double var98 = var32;
                                                                                double var226 = var32;
                                                                                double var100 = var98 * var226;
                                                                                double var228 = var35;
                                                                                double var13 = var35;
                                                                                double var230 = var228 * var13;
                                                                                double var102 = var100 + var230;
                                                                                double var104 = StrictMath.sqrt(var102);
                                                                                double var39 = var104;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == 63135224) {
                                                                                    var392 ^= 1833166989;
                                                                                    double var106 = var39;
                                                                                    double var232 = 0.7;
                                                                                    double var466;
                                                                                    int var108 = (
                                                                                                var466 = var106
                                                                                                    - var232
                                                                                            )
                                                                                            == 0.0
                                                                                        ? 0
                                                                                        : (var466 < 0.0 ? -1 : 1);
                                                                                    if (var108 <= (1832616754 ^ var392)
                                                                                        )
                                                                                     {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            != 1776032147) {
                                                                                            break label600;
                                                                                        }

                                                                                        var392 ^= 1945795447;
                                                                                        int var114 = f1487;
                                                                                        int var176 = f1486;
                                                                                        int var115 = var114 + var176;
                                                                                        int var177 = var25;
                                                                                        int var116 = var115 % var177;
                                                                                        f1487 = var116;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == -166739416) {
                                                                                            var392 = m1276(
                                                                                                var392, 189552302
                                                                                            );

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var392
                                                                                                    )
                                                                                                    != 163747690) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                            } catch (RuntimeException var393) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var392
                                                                                                )) {
                                                                                                    case -1402112168:
                                                                                                        var392 = 357159017
                                                                                                            ^ var392;
                                                                                                        break;
                                                                                                    case 777877449:
                                                                                                        var392 = m1276(
                                                                                                            var392,
                                                                                                            621793403
                                                                                                        );
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new RuntimeException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == 103019536) {
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var392
                                                                                                    )) {
                                                                                                        case 12072541:
                                                                                                            var392 = 716749640
                                                                                                                ^ var392;
                                                                                                            return;
                                                                                                        case 830622953:
                                                                                                            break;
                                                                                                        case 2098010059:
                                                                                                            return;
                                                                                                        case 2107430273:
                                                                                                        default:
                                                                                                            break label600;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break label594;
                                                                                        }
                                                                                    } else {
                                                                                        label517:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var392
                                                                                            )) {
                                                                                                case 61022987:
                                                                                                    var392 ^= 1461285116;
                                                                                                    break label517;
                                                                                                case 1051467654:
                                                                                                default:
                                                                                                    break label597;
                                                                                                case 1143124928:
                                                                                                    break label517;
                                                                                                case 2036253220:
                                                                                            }
                                                                                        }

                                                                                        double var109 = var39;
                                                                                        double var234 = 3.0;
                                                                                        double var467;
                                                                                        int var111 = (
                                                                                                    var467 = var109
                                                                                                        - var234
                                                                                                )
                                                                                                == 0.0
                                                                                            ? 0
                                                                                            : (var467 < 0.0 ? -1 : 1);
                                                                                        if (var111
                                                                                            <= (975369166 ^ var392)) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var392
                                                                                                )) {
                                                                                                    case 10715773:
                                                                                                        var392 = 274609668
                                                                                                            ^ var392;
                                                                                                        return;
                                                                                                    case 420561755:
                                                                                                    default:
                                                                                                        break label598;
                                                                                                    case 794881983:
                                                                                                        return;
                                                                                                    case 2030705316:
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == -786981263) {
                                                                                            var392 = 640445089 ^ var392;
                                                                                            EntityLivingBase var112 = var22;
                                                                                            int var113 = m1258(var112);
                                                                                            f1487 = var113;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == -529216648) {
                                                                                                var392 = 913464485
                                                                                                    ^ var392;
                                                                                                return;
                                                                                            }
                                                                                            break label660;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            break label631;
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                                != -1927498127
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            == (391808776 ^ var392)) {
                                                                            int var417 = 1922135660 ^ var392;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == -1684789448
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == (120396358 ^ var392)) {
                                                                                var417 = 781302372 ^ var392;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        == -410588119
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        == (381597984 ^ var392)) {
                                                                                    var417 = 1573626739 ^ var392;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == -1290934565
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == (908749324 ^ var392)) {
                                                                                        var417 = 5329843 ^ var392;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == 259746802
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == (1667531837 ^ var392)
                                                                                            )
                                                                                         {
                                                                                            var417 = 1321355053
                                                                                                ^ var392;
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
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            != 63135224
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == (2113474179 ^ var392)) {
                                                                        int var452 = 1369854675 ^ var392;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                                == -786981263
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                                == (120102461 ^ var392)) {
                                                                            var452 = 1712114562 ^ var392;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == -1681901678
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var392
                                                                                    )
                                                                                    == (18212566 ^ var392)) {
                                                                                var452 = 869346010 ^ var392;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        == 777877449
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var392
                                                                                        )
                                                                                        == (716878830 ^ var392)) {
                                                                                    var452 = 1209046452 ^ var392;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == -1931443165
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var392
                                                                                            )
                                                                                            == (1244189613 ^ var392)) {
                                                                                        var452 = 1468507354 ^ var392;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == -1402112168
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var392
                                                                                                )
                                                                                                == (874540584 ^ var392)
                                                                                            )
                                                                                         {
                                                                                            var452 = 1893078699
                                                                                                ^ var392;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var392
                                                                                                    )
                                                                                                    == -127179469
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var392
                                                                                                    )
                                                                                                    == (
                                                                                                        22252729
                                                                                                            ^ var392
                                                                                                    )) {
                                                                                                var452 = 1921347354
                                                                                                    ^ var392;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var392
                                                                                                        )
                                                                                                        == -166739416
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var392
                                                                                                        )
                                                                                                        == (
                                                                                                            1055641129
                                                                                                                ^ var392
                                                                                                        )) {
                                                                                                    var452 = 2104811848
                                                                                                        ^ var392;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var392
                                                                                                            )
                                                                                                            == -518157471
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var392
                                                                                                            )
                                                                                                            == (
                                                                                                                1127088932
                                                                                                                    ^ var392
                                                                                                            )) {
                                                                                                        var452 = 1597772584
                                                                                                            ^ var392;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var392
                                                                                                                )
                                                                                                                == 688716234
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var392
                                                                                                                )
                                                                                                                == (
                                                                                                                    228543263
                                                                                                                        ^ var392
                                                                                                                )) {
                                                                                                            var452 = 986067776
                                                                                                                ^ var392;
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
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        != -1044550735
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                    == (720668197 ^ var392)) {
                                                                    int var450 = 149021012 ^ var392;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            == -1106121296
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                            == (2097381673 ^ var392)) {
                                                                        var450 = 1062860372 ^ var392;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -877853197
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                == (975147995 ^ var392)) {
                                                                int var448 = 1440575426 ^ var392;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == 103019536
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == (1999275232 ^ var392)) {
                                                                    var448 = 195811117 ^ var392;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 146877344) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                            != (1112128713 ^ var392)
                                                    );

                                                    int var447 = 1552669802 ^ var392;
                                                    throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 1174677128) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                        == (835782205 ^ var392)) {
                                                        int var445 = 125375312 ^ var392;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 480961842
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                == (361877627 ^ var392)) {
                                                            var445 = 1311424208 ^ var392;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -1530640709) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (976573750 ^ var392)) {
                                                    int var436 = 2005856613 ^ var392;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 1328383586
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                            == (1716290301 ^ var392)) {
                                                        var436 = 1048822578 ^ var392;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 371744827
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                == (245342691 ^ var392)) {
                                                            var436 = 2004548965 ^ var392;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                    == -1837222182
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                    == (191501744 ^ var392)) {
                                                                var436 = 1611311656 ^ var392;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == -954270077
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                                        == (670963979 ^ var392)) {
                                                                    var436 = 485749951 ^ var392;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 2090086849) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != (1468869927 ^ var392));

                                        int var444 = 1002147253 ^ var392;
                                        throw new IllegalAccessException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -529216648) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (861948334 ^ var392)) {
                                            int var441 = 1386544034 ^ var392;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == -1167688407
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1150165281 ^ var392)) {
                                                var441 = 492250048 ^ var392;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 712805811
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392)
                                                        == (381684920 ^ var392)) {
                                                    var441 = 1310950729 ^ var392;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 1776032147) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != (1864260860 ^ var392));

                                int var435 = 922182321 ^ var392;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -888458845) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1896958059 ^ var392)) {
                                    int var433 = 331028449 ^ var392;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 1687204800
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1135330832 ^ var392)) {
                                        var433 = 864369430 ^ var392;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -1477097430) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (698272381 ^ var392)) {
                                int var430 = 51012946 ^ var392;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == -1654852471
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1036777747 ^ var392)) {
                                    var430 = 1473715070 ^ var392;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == -461788157
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1719030688 ^ var392)) {
                                        var430 = 2073053387 ^ var392;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 2038596096) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (2031505260 ^ var392)) {
                            int var426 = 994911339 ^ var392;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 243708737
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (525360587 ^ var392)) {
                                var426 = 1491305267 ^ var392;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 1396201850
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1347439645 ^ var392)) {
                                    var426 = 814855234 ^ var392;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 1559783937
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (103051583 ^ var392)) {
                                        var426 = 1209237 ^ var392;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 22854555) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1146349063 ^ var392)) {
                        int var422 = 645664726 ^ var392;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == 737528249
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (1770058385 ^ var392)) {
                            var422 = 715296029 ^ var392;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != -912851973) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (937423047 ^ var392)) {
                    int var415 = 1897082453 ^ var392;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == -1699586415
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) == (73614964 ^ var392)) {
                        var415 = 1085603743 ^ var392;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != 987723235) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var392) != (2098395721 ^ var392));

            int var10000 = 1015944815 ^ var392;
            throw new IOException("double");
        }
    }

    private void m1255(float par0, int par1) {
        int var283;
        label474: {
            label518: {
                label471: {
                    label470: {
                        label469: {
                            label468: {
                                label467: {
                                    label466: {
                                        label486: {
                                            var283 = 1179326491 ^ 148254716 ^ 472936371;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1788165470) {
                                                var283 = 869082962 ^ var283;
                                                EntityLivingBase var3 = KillAura.target;
                                                EntityLivingBase var9 = var3;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 184809523) {
                                                    break label486;
                                                }

                                                var283 = 77437767 ^ var283;
                                                EntityLivingBase var42 = var9;
                                                if (var42 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 804200971) {
                                                        var283 = 1988189181 ^ var283;
                                                        return;
                                                    }
                                                    break label469;
                                                }

                                                var283 = m1276(var283, 644863017);
                                                GL11.glPushMatrix();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 479298370) {
                                                    break label466;
                                                }

                                                var283 = 855634771 ^ var283;
                                                int var43 = par1;
                                                TargetStrafe var4 = this;
                                                EaseOutExpo var148 = var4.f1488;
                                                Double var149 = var148.getOutput();
                                                float var150 = var149.floatValue();
                                                double var151 = var150;
                                                NumberSetting var6 = radius;
                                                Double var225 = var6.getValue();
                                                double var226 = var225;
                                                double var153 = var151 / var226;
                                                double var228 = 2.0;
                                                double var155 = var153 / var228;
                                                float var157 = (float)var155;
                                                RenderUtil.color(var43, var157);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -1955718693) {
                                                    break label467;
                                                }

                                                var283 = 471243973 ^ var283;
                                                short var44 = (short)(1836798495 ^ var283);
                                                GL11.glDisable(var44);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 1809514483) {
                                                    var283 = 272562920 ^ var283;
                                                    short var45 = (short)(2101718631 ^ var283);
                                                    GL11.glDisable(var45);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -366139213) {
                                                        break label466;
                                                    }

                                                    var283 = 1262979653 ^ var283;
                                                    byte var46 = (byte)(906112851 ^ var283);
                                                    GL11.glDepthMask((var46 != 0));
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1341031783) {
                                                        var283 = 1362264300 ^ var283;
                                                        float var47 = par0;
                                                        GL11.glLineWidth(var47);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 965049851) {
                                                            break label468;
                                                        }

                                                        var283 = 378861356 ^ var283;
                                                        short var48 = (short)(1906594673 ^ var283);
                                                        GL11.glEnable(var48);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -1927101285) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != -1927101285
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != (1222532729 ^ var283)
                                                            );

                                                            int var317 = 1147082104 ^ var283;
                                                            throw new IOException("double");
                                                        }

                                                        var283 = 1852972117 ^ var283;
                                                        short var49 = (short)(534138854 ^ var283);
                                                        GL11.glEnable(var49);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -21879248) {
                                                            break label469;
                                                        }

                                                        var283 = 2036864876 ^ var283;
                                                        byte var50 = (byte)(1723749289 ^ var283);
                                                        GL11.glBegin(var50);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 905092435) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != 905092435
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != (714084938 ^ var283)
                                                            );

                                                            int var316 = 1387795972 ^ var283;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var283 = 1093431297 ^ var283;
                                                        EntityLivingBase var51 = KillAura.target;
                                                        EntityLivingBase var10 = var51;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 1016143193) {
                                                            break label486;
                                                        }

                                                        var283 = 1328030060 ^ var283;
                                                        Minecraft var52 = mc;
                                                        Timer var53 = var52.timer;
                                                        float var54 = var53.elapsedPartialTicks;
                                                        float var11 = var54;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 1171265083) {
                                                            break label467;
                                                        }

                                                        var283 = 19751688 ^ var283;
                                                        NumberSetting var55 = radius;
                                                        Double var56 = var55.getValue();
                                                        double var57 = var56;
                                                        double var12 = var57;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 1287327355) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != 1287327355
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != (1575031717 ^ var283)
                                                            );

                                                            int var315 = 1526359625 ^ var283;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var283 = 400992980 ^ var283;
                                                        double var59 = Math.PI * 2;
                                                        NumberSetting var5 = f1483;
                                                        Double var159 = var5.getValue();
                                                        double var160 = var159;
                                                        double var61 = var59 / var160;
                                                        double var14 = var61;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -208774949) {
                                                            var283 = 566763020 ^ var283;
                                                            EntityLivingBase var63 = var10;
                                                            double var64 = var63.posX;
                                                            double var16 = var64;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -36788038) {
                                                                break label486;
                                                            }

                                                            var283 = 629982941 ^ var283;
                                                            EntityLivingBase var66 = var10;
                                                            double var67 = var66.posY;
                                                            double var18 = var67;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -777478573
                                                                )
                                                             {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            != -777478573
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        == (1885693739 ^ var283)) {
                                                                        int var313 = 462713005 ^ var283;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                == 260578385
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                == (729545493 ^ var283)) {
                                                                            var313 = 1563729882 ^ var283;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var283 = 1397635831 ^ var283;
                                                            EntityLivingBase var69 = var10;
                                                            double var70 = var69.posZ;
                                                            double var20 = var70;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 1272531433
                                                                )
                                                             {
                                                                break label470;
                                                            }

                                                            var283 = 1505810819 ^ var283;
                                                            EntityLivingBase var72 = var10;
                                                            double var73 = var72.lastTickPosX;
                                                            double var22 = var73;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                == -2048948749) {
                                                                var283 = 1823547654 ^ var283;
                                                                EntityLivingBase var75 = var10;
                                                                double var76 = var75.lastTickPosY;
                                                                double var24 = var76;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != -531198528) {
                                                                    break label486;
                                                                }

                                                                var283 = 1521011623 ^ var283;
                                                                EntityLivingBase var78 = var10;
                                                                double var79 = var78.lastTickPosZ;
                                                                double var26 = var79;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != 890294522) {
                                                                    break label468;
                                                                }

                                                                var283 = 1739127231 ^ var283;
                                                                Minecraft var81 = mc;
                                                                RenderManager var82 = var81.getRenderManager();
                                                                double var83 = var82.renderPosX;
                                                                double var28 = var83;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != 139926785) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                != 139926785
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            != (1006730501 ^ var283)
                                                                    );

                                                                    int var310 = 1155368573 ^ var283;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var283 = 1898561169 ^ var283;
                                                                Minecraft var85 = mc;
                                                                RenderManager var86 = var85.getRenderManager();
                                                                double var87 = var86.renderPosY;
                                                                double var30 = var87;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != -2128942710) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                != -2128942710
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            != (8241917 ^ var283)
                                                                    );

                                                                    int var309 = 1316313831 ^ var283;
                                                                    throw new IllegalAccessException("double");
                                                                }

                                                                var283 = 1873621634 ^ var283;
                                                                Minecraft var89 = mc;
                                                                RenderManager var90 = var89.getRenderManager();
                                                                double var91 = var90.renderPosZ;
                                                                double var32 = var91;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != -59540071) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                != -59540071
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            != (1341952850 ^ var283)
                                                                    );

                                                                    int var308 = 1785670451 ^ var283;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var283 = 412445452 ^ var283;
                                                                double var93 = var24;
                                                                double var162 = var18;
                                                                double var7 = var24;
                                                                double var164 = var162 - var7;
                                                                float var231 = var11;
                                                                double var232 = var231;
                                                                double var166 = var164 * var232;
                                                                double var95 = var93 + var166;
                                                                double var168 = var30;
                                                                double var97 = var95 - var168;
                                                                double var34 = var97;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != 953689593) {
                                                                    break label468;
                                                                }

                                                                var283 ^= 2075638316;
                                                                double var99 = 0.0;
                                                                double var36 = var99;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    != -446303078) {
                                                                    break label468;
                                                                }

                                                                var283 = 318952762 ^ var283;

                                                                while (true) {
                                                                    double var101 = var36;
                                                                    double var170 = Math.PI * 2;
                                                                    double var336;
                                                                    int var103 = (var336 = var101 - var170) == 0.0
                                                                        ? 0
                                                                        : (var336 < 0.0 ? -1 : 1);
                                                                    if (var103 >= (1336830889 ^ var283)) {
                                                                        var283 = 2116285051 ^ var283;
                                                                        double var104 = var22;
                                                                        double var172 = var16;
                                                                        double var234 = var22;
                                                                        double var174 = var172 - var234;
                                                                        float var236 = var11;
                                                                        double var237 = var236;
                                                                        double var176 = var174 * var237;
                                                                        double var106 = var104 + var176;
                                                                        double var178 = var28;
                                                                        double var108 = var106 - var178;
                                                                        double var262 = var108;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            == -1939026287) {
                                                                            var283 = 159616361 ^ var283;
                                                                            double var110 = var26;
                                                                            double var180 = var20;
                                                                            double var239 = var26;
                                                                            double var182 = var180 - var239;
                                                                            float var241 = var11;
                                                                            double var242 = var241;
                                                                            double var184 = var182 * var242;
                                                                            double var112 = var110 + var184;
                                                                            double var186 = var12;
                                                                            double var114 = var112 + var186;
                                                                            double var188 = var32;
                                                                            double var116 = var114 - var188;
                                                                            double var38 = var116;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                != -1066359335) {
                                                                                break label471;
                                                                            }

                                                                            var283 = 1840371620 ^ var283;
                                                                            double var118 = var262;
                                                                            double var190 = var34;
                                                                            double var244 = var38;
                                                                            GL11.glVertex3d(var118, var190, var244);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                != -1375856390) {
                                                                                break label518;
                                                                            }

                                                                            var283 = 1650536188 ^ var283;
                                                                            GL11.glEnd();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                != -1091080423) {
                                                                                break label469;
                                                                            }

                                                                            var283 = 1987394199 ^ var283;
                                                                            short var120 = (short)(1101782166 ^ var283);
                                                                            GL11.glDisable(var120);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                != 224312226) {
                                                                                break label518;
                                                                            }

                                                                            var283 = 327073254 ^ var283;
                                                                            short var121 = (short)(1389715890 ^ var283);
                                                                            GL11.glDisable(var121);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                != -1767156590) {
                                                                                break label469;
                                                                            }

                                                                            var283 = 1112737879 ^ var283;
                                                                            byte var122 = (byte)(277242564 ^ var283);
                                                                            GL11.glDepthMask((var122 != 0));
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var283
                                                                                )
                                                                                == -2077026776) {
                                                                                var283 = 1930506276 ^ var283;
                                                                                short var123 = (short)(
                                                                                    1670863248 ^ var283
                                                                                );
                                                                                GL11.glEnable(var123);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var283
                                                                                    )
                                                                                    != 481990411) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var283
                                                                                                )
                                                                                                != -1679426080
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var283
                                                                                            )
                                                                                            == (1414286083 ^ var283)) {
                                                                                            int var301 = 394237142
                                                                                                ^ var283;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var283
                                                                                                    )
                                                                                                    == 481990411
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var283
                                                                                                    )
                                                                                                    == (
                                                                                                        1970357204
                                                                                                            ^ var283
                                                                                                    )) {
                                                                                                var301 = 1116322588
                                                                                                    ^ var283;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var283 = 1563593886 ^ var283;
                                                                                short var124 = (short)(
                                                                                    1051055006 ^ var283
                                                                                );
                                                                                GL11.glEnable(var124);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var283
                                                                                    )
                                                                                    == -181472263) {
                                                                                    var283 = 1783145585 ^ var283;
                                                                                    float var125 = 1.0F;
                                                                                    float var158 = 1.0F;
                                                                                    float var192 = 1.0F;
                                                                                    float var230 = 1.0F;
                                                                                    GL11.glColor4f(
                                                                                        var125, var158, var192, var230
                                                                                    );
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var283
                                                                                        )
                                                                                        != -1486106510) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var283
                                                                                                    )
                                                                                                    != -1486106510
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var283
                                                                                                )
                                                                                                != (1573411310 ^ var283)
                                                                                        );

                                                                                        int var300 = 215166744 ^ var283;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var283 = 1088944886 ^ var283;
                                                                                    GL11.glPopMatrix();
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var283
                                                                                        )
                                                                                        == -1605105728) {
                                                                                        var283 = 905675634 ^ var283;
                                                                                        return;
                                                                                    }
                                                                                    break label474;
                                                                                }
                                                                                break label467;
                                                                            }
                                                                        }
                                                                        break;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != 2104712522) {
                                                                        break label471;
                                                                    }

                                                                    var283 = 739013351 ^ var283;
                                                                    double var126 = var22;
                                                                    double var193 = var16;
                                                                    double var246 = var22;
                                                                    double var195 = var193 - var246;
                                                                    float var248 = var11;
                                                                    double var249 = var248;
                                                                    double var197 = var195 * var249;
                                                                    double var128 = var126 + var197;
                                                                    double var199 = var36;
                                                                    double var201 = StrictMath.sin(var199);
                                                                    double var251 = var12;
                                                                    double var203 = var201 * var251;
                                                                    double var130 = var128 + var203;
                                                                    double var205 = var28;
                                                                    double var132 = var130 - var205;
                                                                    double var264 = var132;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != 487639667) {
                                                                        break label474;
                                                                    }

                                                                    var283 = 1400108197 ^ var283;
                                                                    double var134 = var26;
                                                                    double var207 = var20;
                                                                    double var253 = var26;
                                                                    double var209 = var207 - var253;
                                                                    float var255 = var11;
                                                                    double var256 = var255;
                                                                    double var211 = var209 * var256;
                                                                    double var136 = var134 + var211;
                                                                    double var213 = var36;
                                                                    double var215 = StrictMath.cos(var213);
                                                                    double var258 = var12;
                                                                    double var217 = var215 * var258;
                                                                    double var138 = var136 + var217;
                                                                    double var219 = var32;
                                                                    double var140 = var138 - var219;
                                                                    double var40 = var140;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != -2037420199) {
                                                                        break label466;
                                                                    }

                                                                    var283 = 2054844077 ^ var283;
                                                                    double var142 = var264;
                                                                    double var221 = var34;
                                                                    double var260 = var40;
                                                                    GL11.glVertex3d(var142, var221, var260);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != 1432099378) {
                                                                        break;
                                                                    }

                                                                    var283 = 1020524121 ^ var283;
                                                                    double var144 = var36;
                                                                    double var223 = var14;
                                                                    double var146 = var144 + var223;
                                                                    var36 = var146;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        != -1279022853) {
                                                                        break label470;
                                                                    }

                                                                    var283 = m1276(var283, 1533799142);

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var283)
                                                                            != 123087073) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var268) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                            var283
                                                                        )) {
                                                                            case 337016720:
                                                                                var283 = 3389276 ^ var283;
                                                                                break;
                                                                            case 1755119561:
                                                                                var283 = m1276(var283, 799204951);
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            != 361483632) {
                                                                            break label471;
                                                                        }

                                                                        var283 = m1276(var283, 1293881863);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -1939026287) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1233159873 ^ var283)) {
                                                    int var10000 = 1683935604 ^ var283;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 1809514483
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                            == (1232343478 ^ var283)) {
                                                        var10000 = 1385686060 ^ var283;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 337016720
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                == (1085644286 ^ var283)) {
                                                            var10000 = 273603872 ^ var283;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    == -2048948749
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                    == (422164460 ^ var283)) {
                                                                var10000 = 1369489164 ^ var283;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        == -208774949
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                        == (1623085741 ^ var283)) {
                                                                    var10000 = 1901881736 ^ var283;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            == -1341031783
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                            == (371339875 ^ var283)) {
                                                                        var10000 = 1211155535 ^ var283;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                == 1432099378
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                                == (2092903243 ^ var283)) {
                                                                            var10000 = 192501048 ^ var283;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var283
                                                                                    )
                                                                                    == -2077026776
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var283
                                                                                    )
                                                                                    == (789246713 ^ var283)) {
                                                                                var10000 = 1676495516 ^ var283;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var283
                                                                                        )
                                                                                        == -1788165470
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var283
                                                                                        )
                                                                                        == (1213414365 ^ var283)) {
                                                                                    var10000 = 319749540 ^ var283;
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
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 184809523) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1175799151 ^ var283)) {
                                                int var332 = 638313096 ^ var283;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -36788038
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                        == (1465245475 ^ var283)) {
                                                    var332 = 237945889 ^ var283;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -531198528
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                            == (97716127 ^ var283)) {
                                                        var332 = 1517471657 ^ var283;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 1016143193
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                                == (626755135 ^ var283)) {
                                                            var332 = 2051899527 ^ var283;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -2037420199) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1116970908 ^ var283)) {
                                            int var325 = 2065023114 ^ var283;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 479298370
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (613714010 ^ var283)) {
                                                var325 = 1438045356 ^ var283;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -366139213
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283)
                                                        == (125527466 ^ var283)) {
                                                    var325 = 1284317955 ^ var283;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -181472263) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (23557414 ^ var283)) {
                                        int var322 = 624570834 ^ var283;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 1171265083
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (54306122 ^ var283)) {
                                            var322 = 1886871871 ^ var283;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1955718693
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1631752044 ^ var283)) {
                                                var322 = 478889978 ^ var283;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 965049851) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (797738340 ^ var283)) {
                                    int var318 = 1667263901 ^ var283;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 953689593
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (142551192 ^ var283)) {
                                        var318 = 1846505374 ^ var283;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -446303078
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1111713504 ^ var283)) {
                                            var318 = 865799884 ^ var283;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 890294522
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1805490730 ^ var283)) {
                                                var318 = 273957758 ^ var283;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 804200971) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1391105329 ^ var283)) {
                                int var328 = 1843248612 ^ var283;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1091080423
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (391776229 ^ var283)) {
                                    var328 = 826898583 ^ var283;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -21879248
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (433433181 ^ var283)) {
                                        var328 = 628894279 ^ var283;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1767156590
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1575707153 ^ var283)) {
                                            var328 = 856485725 ^ var283;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 1272531433) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1816560141 ^ var283)) {
                            int var311 = 934944854 ^ var283;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1279022853
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (509485252 ^ var283)) {
                                var311 = 1916515594 ^ var283;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 361483632) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1963860882 ^ var283)) {
                        int var305 = 480949783 ^ var283;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1066359335
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (208953408 ^ var283)) {
                            var305 = 1052123958 ^ var283;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 2104712522
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1193018003 ^ var283)) {
                                var305 = 1550819805 ^ var283;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != 224312226) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1810044845 ^ var283)) {
                    int var303 = 1324892582 ^ var283;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == -1375856390
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (1340629514 ^ var283)) {
                        var303 = 1116277687 ^ var283;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) != -1605105728) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (828973418 ^ var283)) {
                int var298 = 562965434 ^ var283;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == 487639667
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var283) == (549729800 ^ var283)) {
                    var298 = 1154445227 ^ var283;
                    throw new IOException("double");
                }
            }
        }
    }

    private boolean m1256() {
        int var111;
        label411: {
            label446: {
                label409: {
                    label408: {
                        label407: {
                            label406: {
                                label405: {
                                    label424: {
                                        var111 = 282180676 ^ 1079739164 ^ 472936371;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 1708296026) {
                                            var111 = 355611742 ^ var111;
                                            EntityLivingBase var1 = KillAura.target;
                                            Vec3 var18 = var1.getPositionVector();
                                            float var19 = RotationUtils.getYaw(var18);
                                            double var20 = var19;
                                            double var22 = Math.toRadians(var20);
                                            double var10 = var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -868014678) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -868014678) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != (635607120 ^ var111)
                                                );

                                                int var151 = 780345651 ^ var111;
                                                throw new IllegalAccessException("double");
                                            }

                                            var111 = 627150069 ^ var111;
                                            double var24 = var10;
                                            double var26 = Math.sin(var24);
                                            double var28 = -var26;
                                            double var3 = 2.0;
                                            double var30 = var28 * var3;
                                            double var12 = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -414236157) {
                                                break label424;
                                            }

                                            var111 = 413341179 ^ var111;
                                            double var32 = var10;
                                            double var34 = Math.cos(var32);
                                            double var86 = 2.0;
                                            double var36 = var34 * var86;
                                            double var14 = var36;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 576187867) {
                                                break label405;
                                            }

                                            var111 = 1754166221 ^ var111;
                                            byte var38 = (byte)(214208118 ^ var111);
                                            int var16 = var38;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1713664944) {
                                                break label406;
                                            }

                                            var111 ^= 1068181498;

                                            while (true) {
                                                int var39 = var16;
                                                short var2 = (short)(862955660 ^ var111);
                                                if (var39 > var2) {
                                                    var111 ^= 181379715;
                                                    Minecraft var40 = mc;
                                                    EntityPlayerSP var41 = var40.thePlayer;
                                                    byte var42 = (byte)((var41.isCollidedVertically) ? 1 : 0);
                                                    if (var42 == (966789903 ^ var111)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -855615367) {
                                                            break label408;
                                                        }

                                                        var111 ^= 1062539674;
                                                        Minecraft var43 = mc;
                                                        EntityPlayerSP var44 = var43.thePlayer;
                                                        byte var45 = (byte)((var44.onGround) ? 1 : 0);
                                                        if (var45 == (116726421 ^ var111)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 933811368) {
                                                                break label406;
                                                            }

                                                            var111 ^= 1719105933;
                                                            Minecraft var46 = mc;
                                                            EntityPlayerSP var47 = var46.thePlayer;
                                                            float var48 = var47.fallDistance;
                                                            float var82 = 0.0F;
                                                            float var152;
                                                            int var49 = (var152 = var48 - var82) == 0.0F
                                                                ? 0
                                                                : (var152 < 0.0F ? -1 : 1);
                                                            if (var49 != (1619157784 ^ var111)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                                    != 68360387) {
                                                                    break label446;
                                                                }

                                                                var111 ^= 934491613;
                                                                Minecraft var50 = mc;
                                                                EntityPlayerSP var51 = var50.thePlayer;
                                                                double var52 = var51.motionY;
                                                                double var88 = 0.0;
                                                                double var153;
                                                                int var54 = (var153 = var52 - var88) == 0.0
                                                                    ? 0
                                                                    : (var153 < 0.0 ? -1 : 1);
                                                                if (var54 != (1462851269 ^ var111)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                                        != -1182091734) {
                                                                        break;
                                                                    }

                                                                    var111 ^= 2031170741;
                                                                    Minecraft var55 = mc;
                                                                    EntityPlayerSP var56 = var55.thePlayer;
                                                                    byte var57 = (byte)((var56.isAirBorne) ? 1 : 0);
                                                                    if (var57 != (773874288 ^ var111)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                                            != 1896027009) {
                                                                            break label408;
                                                                        }

                                                                        var111 ^= 1409965944;
                                                                        Minecraft var58 = mc;
                                                                        EntityPlayerSP var59 = var58.thePlayer;
                                                                        PlayerCapabilities var60 = var59.capabilities;
                                                                        byte var61 = (byte)((var60.isFlying) ? 1 : 0);
                                                                        if (var61 == (2049588488 ^ var111)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var111
                                                                                )
                                                                                != -783161277) {
                                                                                break label446;
                                                                            }

                                                                            var111 ^= 1868376489;
                                                                            Minecraft var62 = mc;
                                                                            EntityPlayerSP var63 = var62.thePlayer;
                                                                            byte var64 = (byte)((var63.isInWater()) ? 1 : 0);
                                                                            if (var64 == (360125601 ^ var111)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var111
                                                                                    )
                                                                                    != -1413962488) {
                                                                                    break label411;
                                                                                }

                                                                                var111 = 1885090339 ^ var111;
                                                                                Minecraft var65 = mc;
                                                                                EntityPlayerSP var66 = var65.thePlayer;
                                                                                byte var67 = (byte)((var66.isOnLadder()) ? 1 : 0);
                                                                                if (var67 == (1697326722 ^ var111)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var111
                                                                                        )
                                                                                        != 693711891) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var111
                                                                                                    )
                                                                                                    != 693711891
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var111
                                                                                                )
                                                                                                != (514333109 ^ var111)
                                                                                        );

                                                                                        int var127 = 2059886948
                                                                                            ^ var111;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var111 = 1080672265 ^ var111;
                                                                                    Minecraft var68 = mc;
                                                                                    EntityPlayerSP var69 = var68.thePlayer;
                                                                                    Potion var83 = Potion.invisibility;
                                                                                    int var84 = var83.id;
                                                                                    byte var70 = (byte)((var69.isPotionActive(
                                                                                        var84
                                                                                    )) ? 1 : 0);


                                                                                    if (var70 == (625141387 ^ var111)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var111
                                                                                            )
                                                                                            != 706163801) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var111
                                                                                                        )
                                                                                                        != 706163801
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var111
                                                                                                    )
                                                                                                    != (
                                                                                                        575695339
                                                                                                            ^ var111
                                                                                                    )
                                                                                            );

                                                                                            int var126 = 912178200
                                                                                                ^ var111;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var111 = 271192281 ^ var111;
                                                                                        byte var81 = (byte)(
                                                                                            896071251 ^ var111
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var111
                                                                                            )
                                                                                            != -1421364591) {
                                                                                            break label406;
                                                                                        }

                                                                                        var111 = m1276(
                                                                                            var111, 1489127607
                                                                                        );

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var111
                                                                                                )
                                                                                                != 75152497) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var112) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var111
                                                                                            )) {
                                                                                                case -910073656:
                                                                                                    var111 = m1276(
                                                                                                        var111,
                                                                                                        1133601404
                                                                                                    );
                                                                                                    break;
                                                                                                case 1834350379:
                                                                                                    var111 = 923005056
                                                                                                        ^ var111;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var111
                                                                                                )
                                                                                                != -716541142) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var111
                                                                                                            )
                                                                                                            != -716541142
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var111
                                                                                                        )
                                                                                                        != (
                                                                                                            538793629
                                                                                                                ^ var111
                                                                                                        )
                                                                                                );

                                                                                                int var125 = 984320076
                                                                                                    ^ var111;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }

                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var111
                                                                                            )) {
                                                                                                case 158282649:
                                                                                                    break;
                                                                                                case 262692170:
                                                                                                    var111 = 122729614
                                                                                                        ^ var111;
                                                                                                    return (var81 != 0);
                                                                                                case 1623323573:
                                                                                                default:
                                                                                                    break label405;
                                                                                                case 1956540378:
                                                                                                    return (var81 != 0);
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    var111 = 115640425 ^ var111;
                                                                                } else {
                                                                                    var111 = 1183664224 ^ var111;
                                                                                }
                                                                            } else {
                                                                                var111 ^= 919697987;
                                                                            }
                                                                        } else {
                                                                            label368:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var111
                                                                                )) {
                                                                                    case 212970517:
                                                                                        var111 ^= 1502368746;
                                                                                    case 506542037:
                                                                                        break label368;
                                                                                    case 1921299353:
                                                                                        break;
                                                                                    case 2134013936:
                                                                                    default:
                                                                                        break label424;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        var111 = m1276(var111, 226888850);
                                                                    }
                                                                } else {
                                                                    label308:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var111
                                                                        )) {
                                                                            case 58463440:
                                                                                break label308;
                                                                            case 149933868:
                                                                                var111 ^= 1956067367;
                                                                                break label308;
                                                                            case 544478872:
                                                                            default:
                                                                                break label411;
                                                                            case 659844167:
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                var111 = m1276(var111, 1126436346);
                                                            }
                                                        } else {
                                                            label388:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var111)) {
                                                                    case 109432350:
                                                                        var111 ^= 626226295;
                                                                        break label388;
                                                                    case 425781760:
                                                                        break;
                                                                    case 969850181:
                                                                        break label388;
                                                                    case 2016216807:
                                                                    default:
                                                                        break label409;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        label382:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var111)) {
                                                                case 262548685:
                                                                    var111 ^= 436626925;
                                                                    break label382;
                                                                case 924620926:
                                                                    break;
                                                                case 1000313482:
                                                                default:
                                                                    break label407;
                                                                case 1075385392:
                                                                    break label382;
                                                            }
                                                        }
                                                    }

                                                    byte var154 = (byte)(598109922 ^ var111);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 489912081) {
                                                        var111 = 2120193033 ^ var111;
                                                        return (var154 != 0);
                                                    }
                                                    break label407;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -1686287263) {
                                                    break label411;
                                                }

                                                var111 ^= 519504953;
                                                Minecraft var90 = mc;
                                                EntityPlayerSP var91 = var90.thePlayer;
                                                double var92 = var91.posX;
                                                double var5 = var12;
                                                double var94 = var92 + var5;
                                                Minecraft var96 = mc;
                                                EntityPlayerSP var97 = var96.thePlayer;
                                                double var98 = var97.posY;
                                                int var7 = var16;
                                                double var102 = var7;
                                                double var100 = var98 - var102;
                                                Minecraft var104 = mc;
                                                EntityPlayerSP var105 = var104.thePlayer;
                                                double var106 = var105.posZ;
                                                double var8 = var14;
                                                double var108 = var106 + var8;
                                                BlockPos var71 = new BlockPos(var94, var100, var108);
                                                BlockPos var17 = var71;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1824877993) {
                                                    break label424;
                                                }

                                                var111 = 1013299159 ^ var111;
                                                Minecraft var72 = mc;
                                                WorldClient var73 = var72.theWorld;
                                                BlockPos var85 = var17;
                                                IBlockState var74 = var73.getBlockState(var85);
                                                Block var75 = var74.getBlock();
                                                byte var76 = (byte)((var75 instanceof BlockAir) ? 1 : 0);
                                                if (var76 == (301800034 ^ var111)) {
                                                    var111 = 1415154181 ^ var111;
                                                    return (((byte)(1168412775 ^ var111)) != 0);
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -1880567024) {
                                                    break label405;
                                                }

                                                var111 = 399664666 ^ var111;
                                                BlockPos var78 = var17;
                                                int var79 = var78.getY();
                                                if (var79 == (103775352 ^ var111)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 830202816) {
                                                        var111 = 164021289 ^ var111;
                                                        return (((byte)(266975312 ^ var111)) != 0);
                                                    }
                                                    break label408;
                                                }

                                                var111 ^= 710942021;
                                                var16 += 743399740 ^ var111;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1652230633) {
                                                    break label409;
                                                }

                                                var111 = m1276(var111, 671179256);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var111) != 67708150) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var113) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var111)) {
                                                        case -184942232:
                                                            var111 = m1276(var111, 1984180621);
                                                            break;
                                                        case 577766952:
                                                            var111 = 1821733221 ^ var111;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1188793603) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1188793603
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                                != (1927960718 ^ var111)
                                                        );

                                                        int var10000 = 1862894464 ^ var111;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var111 = 1538578476 ^ var111;
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1708296026) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1809198667 ^ var111)) {
                                                int var128 = 1421825571 ^ var111;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -1182091734
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                        == (1087626548 ^ var111)) {
                                                    var128 = 1157983525 ^ var111;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1824877993) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (575691564 ^ var111)) {
                                            int var149 = 2141553737 ^ var111;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -414236157
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (45924702 ^ var111)) {
                                                var149 = 820924893 ^ var111;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -1880567024) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1495634193 ^ var111)) {
                                        int var147 = 970929244 ^ var111;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 576187867
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1444707370 ^ var111)) {
                                            var147 = 438130475 ^ var111;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -1421364591) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (922821654 ^ var111)) {
                                    int var142 = 1027608782 ^ var111;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 933811368
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1337952934 ^ var111)) {
                                        var142 = 1996285767 ^ var111;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 1713664944
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1333956849 ^ var111)) {
                                            var142 = 791416485 ^ var111;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 2135802504
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1799072604 ^ var111)) {
                                                var142 = 455251947 ^ var111;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 577766952
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111)
                                                        == (1074361259 ^ var111)) {
                                                    var142 = 1151313017 ^ var111;
                                                    throw new IOException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 489912081) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (268197834 ^ var111)) {
                                int var140 = 1840841430 ^ var111;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 1834350379
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (822158732 ^ var111)) {
                                    var140 = 258553448 ^ var111;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1896027009) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1610889478 ^ var111)) {
                            int var136 = 38889963 ^ var111;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -855615367
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1708833744 ^ var111)) {
                                var136 = 1889830674 ^ var111;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -184942232
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (2146443600 ^ var111)) {
                                    var136 = 949978189 ^ var111;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 830202816
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (268814911 ^ var111)) {
                                        var136 = 1231504686 ^ var111;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 1652230633) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != (521887398 ^ var111));

                int var135 = 305322733 ^ var111;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != 68360387) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1173204089 ^ var111)) {
                    int var133 = 583895240 ^ var111;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -783161277
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1602439783 ^ var111)) {
                        var133 = 1269507248 ^ var111;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) != -1686287263) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1391256629 ^ var111)) {
                int var130 = 930534002 ^ var111;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == -1413962488
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1899395503 ^ var111)) {
                    var130 = 148854782 ^ var111;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == 757367610
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var111) == (1779814457 ^ var111)) {
                        var130 = 601903228 ^ var111;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private boolean m1257() {
        int var61 = 458542871 ^ 1443202434 ^ 472936371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1962333902) {
            var61 = 421127798 ^ var61;
            EntityLivingBase var1 = KillAura.target;
            Vec3 var16 = var1.getPositionVector();
            float var17 = RotationUtils.getYaw(var16);
            double var18 = var17;
            double var20 = Math.toRadians(var18);
            double var9 = var20;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1137056386) {
                var61 ^= 1210597799;
                double var22 = var9;
                double var24 = Math.sin(var22);
                double var26 = -var24;
                double var2 = 2.0;
                double var28 = var26 * var2;
                double var11 = var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 42211256) {
                    var61 = 1254526050 ^ var61;
                    double var30 = var9;
                    double var32 = Math.cos(var30);
                    double var43 = 2.0;
                    double var34 = var32 * var43;
                    double var13 = var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1420850346) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1420850346) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (836597883 ^ var61));

                        int var68 = 308948826 ^ var61;
                        throw new IOException("double");
                    }

                    var61 = 353472238 ^ var61;
                    Minecraft var45 = mc;
                    EntityPlayerSP var46 = var45.thePlayer;
                    double var47 = var46.posX;
                    double var4 = var11;
                    double var49 = var47 + var4;
                    Minecraft var51 = mc;
                    EntityPlayerSP var52 = var51.thePlayer;
                    double var53 = var52.posY;
                    Minecraft var6 = mc;
                    EntityPlayerSP var55 = var6.thePlayer;
                    double var56 = var55.posZ;
                    double var7 = var13;
                    double var58 = var56 + var7;
                    BlockPos var36 = new BlockPos(var49, var53, var58);
                    BlockPos var15 = var36;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -63175718) {
                        var61 = 262426320 ^ var61;
                        Minecraft var37 = mc;
                        WorldClient var38 = var37.theWorld;
                        BlockPos var42 = var15;
                        IBlockState var39 = var38.getBlockState(var42);
                        Block var40 = var39.getBlock();
                        return var40 instanceof BlockLiquid;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 42211256) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1674706646 ^ var61)) {
                    int var65 = 1565365575 ^ var61;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -63175718
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (599237973 ^ var61)) {
                        var65 = 1592774970 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1137056386
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1218936887 ^ var61)) {
                            var65 = 1931720046 ^ var61;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1962333902) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (292914246 ^ var61));

            int var10000 = 895034531 ^ var61;
            throw new RuntimeException("double");
        }
    }

    private static int m1258(Entity par0) {
        int var28 = 505944257 ^ 62808917 ^ 1580148245;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 499837962) {
            var28 = 233299819 ^ var28;
            Minecraft var1 = mc;
            EntityPlayerSP var10 = var1.thePlayer;
            double var11 = var10.posX;
            double var6 = var11;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1928599378) {
                var28 ^= 782309254;
                Minecraft var13 = mc;
                EntityPlayerSP var14 = var13.thePlayer;
                double var15 = var14.posZ;
                double var8 = var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 133999459) {
                    var28 = 1127858457 ^ var28;
                    Entity var17 = par0;
                    List var18 = m1259(var17);
                    Stream var19 = var18.stream();
                    double var2 = var6;
                    double var4 = var8;
                    ToDoubleFunction var24 = par21 -> {
                        int var13x = 610154227 ^ 1502652068 ^ 1580148245;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13x) == 520991249) {
                            var13x = 54075082 ^ var13x;
                            TargetStrafe.Point var5 = par21;
                            double var6x = var2;
                            double var8x = (double)var4;
                            return TargetStrafe.Point.access$100(var5, var6x, var8x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13x) != 113591361) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13x) == (83582925 ^ var13x)) {
                                int var10000x = 1581163513 ^ var13x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13x) == 520991249
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13x) == (260079944 ^ var13x)) {
                                    var10000x = 1999754934 ^ var13x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    Comparator var25 = Comparator.comparingDouble(var24);
                    Optional var20 = var19.min(var25);
                    Object var21 = var20.get();
                    TargetStrafe.Point var22 = (TargetStrafe.Point)var21;
                    return TargetStrafe.Point.access$000(var22);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 506635177) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (205906829 ^ var28)) {
                    int var31 = 204606125 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1928599378
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (879567745 ^ var28)) {
                        var31 = 1953100069 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 133999459
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (422019323 ^ var28)) {
                            var31 = 1163246468 ^ var28;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 499837962) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (117208914 ^ var28));

            int var10000 = 1689665386 ^ var28;
            throw new RuntimeException("double");
        }
    }

    private static List<TargetStrafe.Point> m1259(Entity par0) {
        int var85;
        label222: {
            label231: {
                var85 = 389297685 ^ 1675757479 ^ 1580148245;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1472773433) {
                    var85 ^= 1071407593;
                    NumberSetting var1 = radius;
                    Double var26 = var1.getValue();
                    double var27 = var26;
                    double var11 = var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1456754064) {
                        var85 = 603983740 ^ var85;
                        ArrayList var29 = new ArrayList();
                        ArrayList var13 = var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1993619055) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1993619055) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (417752375 ^ var85));

                            int var109 = 834291881 ^ var85;
                            throw new IllegalAccessException("double");
                        }

                        var85 = 547907078 ^ var85;
                        NumberSetting var30 = f1483;
                        Double var31 = var30.getValue();
                        int var32 = var31.intValue();
                        int var14 = var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1939277408) {
                            break label231;
                        }

                        var85 = 2110813154 ^ var85;
                        Entity var33 = par0;
                        double var34 = var33.posX;
                        double var15 = var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1659594419) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1659594419) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (924202715 ^ var85));

                            int var106 = 936422067 ^ var85;
                            throw new IOException("double");
                        }

                        var85 = 1580849740 ^ var85;
                        Entity var36 = par0;
                        double var37 = var36.posZ;
                        double var17 = var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1826245423) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1826245423) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (1615493309 ^ var85));

                            int var105 = 886036217 ^ var85;
                            throw new RuntimeException("double");
                        }

                        var85 = 2043819712 ^ var85;
                        double var39 = Math.PI * 2;
                        int var2 = var14;
                        double var58 = var2;
                        double var41 = var39 / var58;
                        double var19 = var41;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1572078290) {
                            break label231;
                        }

                        var85 = 1503030268 ^ var85;
                        byte var43 = (byte)(304147366 ^ var85);
                        int var21 = var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1861788368) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1861788368) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (1995928402 ^ var85));

                            int var104 = 1249714213 ^ var85;
                            throw new IllegalAccessException("double");
                        }

                        var85 = 860586583 ^ var85;

                        label219:
                        while (true) {
                            int var44 = var21;
                            int var56 = var14;
                            if (var44 > var56) {
                                var85 = 1239820001 ^ var85;
                                return var13;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 190533513) {
                                break;
                            }

                            var85 ^= 913923609;
                            double var46 = var11;
                            int var60 = var21;
                            double var61 = var60;
                            double var5 = var19;
                            double var63 = var61 * var5;
                            double var65 = StrictMath.cos(var63);
                            double var48 = var46 * var65;
                            double var22 = var48;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1198407872) {
                                break label222;
                            }

                            var85 = 1029569379 ^ var85;
                            double var50 = var11;
                            int var67 = var21;
                            double var68 = var67;
                            double var76 = var19;
                            double var70 = var68 * var76;
                            double var72 = StrictMath.sin(var70);
                            double var52 = var50 * var72;
                            double var24 = var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1384014937) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1147828355) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (65669276 ^ var85)) {
                                        int var98 = 103411547 ^ var85;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1384014937
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1144765783 ^ var85)) {
                                            var98 = 1500841298 ^ var85;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var85 = 1231131794 ^ var85;
                            ArrayList var54 = var13;
                            double var3 = var15;
                            double var7 = var22;
                            double var74 = var3 + var7;
                            double var78 = var17;
                            double var9 = var24;
                            double var80 = var78 + var9;
                            int var82 = var21;
                            TargetStrafe.Point var57 = new TargetStrafe.Point(var74, var80, var82);
                            boolean var55 = var54.add(var57);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 426950859) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 426950859) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (2034229672 ^ var85));

                                int var97 = 404582062 ^ var85;
                                throw new IOException("double");
                            }

                            var85 = 1905001272 ^ var85;
                            var21 += 312630048 ^ var85;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1793926904) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1793926904) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (289563367 ^ var85));

                                int var96 = 1344614872 ^ var85;
                                throw new RuntimeException("double");
                            }

                            label193:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                    case 68846125:
                                        var85 ^= 825662866;
                                        break label193;
                                    case 268293065:
                                        break;
                                    case 929978403:
                                    default:
                                        break label231;
                                    case 1776181181:
                                        break label193;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var85) != 82862958) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var86) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var85)) {
                                    case -187435862:
                                        var85 = 1090696204 ^ var85;
                                        break;
                                    case 480654745:
                                        var85 = m1276(var85, 1007422506);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -54111032) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -187435862) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (79590904 ^ var85)) {
                                            int var10000 = 570506317 ^ var85;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -54111032
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (519415425 ^ var85)) {
                                                var10000 = 690734410 ^ var85;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                        case 32634055:
                                            break;
                                        case 221779728:
                                            var85 ^= 1056154472;
                                        case 607587732:
                                            continue label219;
                                        case 1878687676:
                                        default:
                                            break label222;
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1472773433) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1611488761 ^ var85)) {
                        int var101 = 355024134 ^ var85;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1456754064
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1935628641 ^ var85)) {
                            var101 = 581430643 ^ var85;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 190533513
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1866681247 ^ var85)) {
                                var101 = 1499432897 ^ var85;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1572078290) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (318276400 ^ var85)) {
                    int var107 = 1516588736 ^ var85;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1939277408
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1310649020 ^ var85)) {
                        var107 = 1536637190 ^ var85;
                        throw new IOException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1198407872) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (946234454 ^ var85));

        int var100 = 19065542 ^ var85;
        throw new IllegalAccessException("double");
    }

    public float getTargetYaw() {
        int var4 = 2097269259 ^ 985908275 ^ 472936371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -544011174) {
            var4 = 1830030063 ^ var4;
            return Float.NaN;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1221371103) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (679355382 ^ var4)) {
                int var10000 = 1476033404 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -544011174
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1585622304 ^ var4)) {
                    var10000 = 825985802 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    static {
        int var52;
        label59: {
            f1493 = new String[13];
            f1493[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1493[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
            f1493[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
            f1493[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
            f1493[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
            f1493[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
            f1493[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
            f1493[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
            f1493[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1493[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
            f1493[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
            f1493[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
            f1493[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
            var52 = 683652321 ^ 541630635 ^ Integer.parseInt("795131416");
            f1492 = m1261();
            int var48 = new Random(2029038587657476852L).nextInt();
            f1490 = 1449529046 ^ var48;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1016943249) {
                var52 = 87460737 ^ var52;
                String var1 = nwwqvkubaw(m1262(), var52);
                byte var2 = (byte)(581247447 ^ var52);
                BooleanSetting[] var16 = new BooleanSetting[var2];
                byte var3 = (byte)(581247443 ^ var52);
                String var5 = nwwqvkubaw(m1263(), var52);
                byte var6 = (byte)(581247443 ^ var52);
                BooleanSetting var4 = new BooleanSetting(var5, (var6 != 0));
                var16[var3] = var4;
                byte var23 = (byte)(581247442 ^ var52);
                String var37 = nwwqvkubaw(m1264(), var52);
                byte var40 = (byte)(581247443 ^ var52);
                BooleanSetting var30 = new BooleanSetting(var37, (var40 != 0));
                var16[var23] = var30;
                byte var24 = (byte)(581247441 ^ var52);
                String var38 = nwwqvkubaw(m1265(), var52);
                byte var41 = (byte)(581247443 ^ var52);
                BooleanSetting var31 = new BooleanSetting(var38, (var41 != 0));
                var16[var24] = var31;
                byte var25 = (byte)(581247440 ^ var52);
                String var39 = nwwqvkubaw(m1266(), var52);
                byte var42 = (byte)(581247442 ^ var52);
                BooleanSetting var32 = new BooleanSetting(var39, (var42 != 0));
                var16[var25] = var32;
                MultipleBoolSetting var0 = new MultipleBoolSetting(var1, var16);
                f1482 = var0;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 355012249) {
                    break label59;
                }

                var52 ^= 818580315;
                String var12 = nwwqvkubaw(m1270(), var52);
                double var17 = 2.0;
                double var26 = 8.0;
                double var33 = 0.5;
                double var43 = 0.5;
                NumberSetting var7 = new NumberSetting(var12, var17, var26, var33, var43);
                radius = var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1820502976) {
                    break label59;
                }

                var52 = 166086185 ^ var52;
                String var13 = nwwqvkubaw(m1269(), var52);
                double var19 = 12.0;
                double var28 = 16.0;
                double var35 = 3.0;
                double var45 = 1.0;
                NumberSetting var8 = new NumberSetting(var13, var19, var28, var35, var45);
                f1483 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -598776568) {
                    var52 ^= 2081592411;
                    String var14 = nwwqvkubaw(m1267(), var52);
                    byte var21 = (byte)(1738242299 ^ var52);
                    BooleanSetting var9 = new BooleanSetting(var14, (var21 != 0));
                    space = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1021036499) {
                        var52 = 1541150103 ^ var52;
                        String var15 = nwwqvkubaw(m1268(), var52);
                        byte var22 = (byte)(1011314029 ^ var52);
                        BooleanSetting var10 = new BooleanSetting(var15, (var22 != 0));
                        auto3rdPerson = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -499422359) {
                            var52 = 583605985 ^ var52;
                            byte var11 = (byte)(512652173 ^ var52);
                            f1486 = var11;
                            return;
                        }
                        break label59;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -598776568) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1554282951 ^ var52)) {
                    int var10000 = 1142483876 ^ var52;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1021036499
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (850196786 ^ var52)) {
                        var10000 = 631942031 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -193749920
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1649573877 ^ var52)) {
                            var10000 = 1155099054 ^ var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1016943249
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (837131472 ^ var52)) {
                                var10000 = 813724107 ^ var52;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1820502976) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (787215891 ^ var52)) {
                int var57 = 551673677 ^ var52;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -499422359
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (2129379646 ^ var52)) {
                    var57 = 249385056 ^ var52;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 355012249
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1483877907 ^ var52)) {
                        var57 = 846795106 ^ var52;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public static String nwwqvkubaw(byte[] par0, int par1) {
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
            byte[] var27 = f1492;
            int var31 = var7;
            byte[] var34 = f1492;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1261() {
        return new byte[]{
            110,
            7,
            39,
            23,
            9,
            23,
            80,
            126,
            7,
            76,
            12,
            126,
            69,
            55,
            87,
            114,
            51,
            43,
            91,
            74,
            20,
            93,
            94,
            2,
            76,
            56,
            77,
            118,
            126,
            62,
            52,
            125,
            16,
            51,
            39,
            102,
            16,
            80,
            22,
            73,
            114,
            75,
            79,
            118,
            63,
            19,
            122,
            16,
            65,
            59,
            52,
            41,
            8,
            23,
            46,
            41,
            13,
            71,
            97,
            51,
            97,
            37,
            29,
            44,
            16,
            74,
            22,
            30,
            18,
            7,
            15,
            44,
            27,
            18,
            84,
            11,
            27,
            127,
            85,
            124,
            79,
            93,
            44,
            31,
            78,
            88,
            102,
            28,
            124,
            17,
            105,
            93,
            40,
            7,
            59,
            92,
            42,
            82,
            57,
            117,
            104,
            26,
            92,
            90,
            117,
            19,
            108,
            56,
            112,
            63,
            44,
            39,
            30,
            33,
            85,
            75,
            119,
            120,
            10,
            16,
            39,
            126,
            2,
            124
        };
    }

    private static byte[] m1262() {
        return new byte[]{-91, -64, 22, 100, 61, 68, 100, 43, 52, 9, 52, 59, 119, 106, 96, 48, 7, 125};
    }

    private static byte[] m1263() {
        return new byte[]{-91, -64, 22, 96, 61, 68, 100, 45, 52, 28, 52, 60};
    }

    private static byte[] m1264() {
        return new byte[]{-91, -64, 22, 103, 61, 69, 100, 34, 52, 16, 52, 33, 119, 103};
    }

    private static byte[] m1265() {
        return new byte[]{-91, -64, 22, 105, 61, 73, 100, 59, 52, 12, 52, 38, 119, 103, 96, 53};
    }

    private static byte[] m1266() {
        return new byte[]{
            -91,
            -64,
            22,
            102,
            61,
            79,
            100,
            36,
            52,
            13,
            52,
            61,
            119,
            108,
            96,
            42,
            7,
            116,
            110,
            19,
            37,
            13,
            106,
            89,
            120,
            105
        };
    }

    private static byte[] m1267() {
        return new byte[]{
            -95,
            -49,
            20,
            125,
            59,
            70,
            98,
            61,
            62,
            1,
            61,
            32,
            118,
            125,
            101,
            35,
            1,
            57,
            98,
            1,
            37,
            26,
            109,
            91,
            126,
            111,
            127,
            33,
            71,
            38,
            5,
            33,
            35,
            110,
            21,
            43
        };
    }

    private static byte[] m1268() {
        return new byte[]{
            -95,
            -56,
            22,
            103,
            58,
            83,
            100,
            58,
            53,
            26,
            61,
            110,
            116,
            53,
            100,
            49,
            7,
            127,
            105,
            83,
            37,
            61,
            111,
            86,
            127,
            123,
            121,
            53,
            76,
            104,
            5,
            35
        };
    }

    private static byte[] m1269() {
        return new byte[]{-92, -50, 21, 119, 59, 75, 104, 35, 54, 22, 58, 56, 117, 118};
    }

    private static byte[] m1270() {
        return new byte[]{-93, -56, 30, 118, 57, 78, 96, 46, 55, 22, 60, 50, 118, 116};
    }

    private static byte[] m1271() {
        return new byte[]{-93, -54, 17, 96, 62, 65, 98, 42, 54, 26, 62, 59};
    }

    private static byte[] m1272() {
        return new byte[]{-94, -56, 20, 102, 56, 67, 97, 36, 50, 23, 60, 35, 118, 98};
    }

    private static byte[] m1273() {
        return new byte[]{
            -91,
            -53,
            30,
            100,
            59,
            79,
            102,
            32,
            51,
            13,
            63,
            53,
            117,
            106,
            96,
            40,
            3,
            115,
            110,
            24,
            45,
            15,
            108,
            89,
            122,
            109
        };
    }

    private static byte[] m1274() {
        return new byte[]{-88, -50, 20, 98, 63, 69, 99, 44, 55, 17, 58, 62};
    }

    private static byte[] m1275() {
        return new byte[]{-95, -53, 20, 99, 49, 78, 98, 59, 52, 14, 61, 36, 118, 107, 111, 49};
    }

    private static int m1276(int par0, int par1) {
        return par0 ^ par1;
    }

    private static class Point {
        private double f2413;
        private double f2414;
        private int f2415;
        private static int f2416;
        private transient int f2417;
        private static String f2418 = ByteBuffer.wrap(m2438()).asCharBuffer().toString();
        private static String[] f2419 = new String[18];

        private double m2437(double par0, double par1) {
            int var44 = 1369102695 ^ 1518574719 ^ 1125442809;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1080889098) {
                var44 = 1969409226 ^ var44;
                double var5 = par0;
                TargetStrafe.Point var7 = this;
                double var32 = var7.f2413;
                double var14 = var5 - var32;
                double var16 = Math.abs(var14);
                double var10 = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -344233639) {
                    var44 = 250320743 ^ var44;
                    double var18 = par1;
                    TargetStrafe.Point var34 = this;
                    double var35 = var34.f2414;
                    double var20 = var18 - var35;
                    double var22 = Math.abs(var20);
                    double var12 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1675111839) {
                        var44 = 727973780 ^ var44;
                        double var24 = var10;
                        double var37 = var10;
                        double var26 = var24 * var37;
                        double var39 = var12;
                        double var8 = var12;
                        double var41 = var39 * var8;
                        double var28 = var26 + var41;
                        return StrictMath.sqrt(var28);
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1675111839) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1851998994 ^ var44));

                    int var50 = 16574576 ^ var44;
                    throw new IOException("double");
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -344233639) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1449269854 ^ var44));

                    int var49 = 298502547 ^ var44;
                    throw new IOException("double");
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -952619328) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1568026485 ^ var44)) {
                        int var10000 = 77515789 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1080889098
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1921303641 ^ var44)) {
                            var10000 = 773551123 ^ var44;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        public double getX() {
            int var5 = 1770020360 ^ 1936713258 ^ 1125442809;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -807737638) {
                var5 = 8719580 ^ var5;
                TargetStrafe.Point var1 = this;
                return var1.f2413;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -807737638) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1320865828 ^ var5)) {
                    int var10000 = 2075179693 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -873299910
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1903133762 ^ var5)) {
                        var10000 = 480798788 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        public double getZ() {
            int var5 = 400622028 ^ 1573538016 ^ 1125442809;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1241345704) {
                var5 = 1936194111 ^ var5;
                TargetStrafe.Point var1 = this;
                return var1.f2414;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -758988973) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (359418545 ^ var5)) {
                    int var10000 = 1743770991 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1241345704
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (577337101 ^ var5)) {
                        var10000 = 637938076 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }

        public int getIteration() {
            int var5 = 2073871788 ^ 1506648748 ^ 1125442809;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 170663883) {
                var5 = 1903213617 ^ var5;
                TargetStrafe.Point var1 = this;
                return var1.f2415;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 170663883) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2143571140 ^ var5)) {
                    int var10000 = 1322442944 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2119565760
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2098005848 ^ var5)) {
                        var10000 = 1181014134 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        public Point(double par0, double par1, int par2) {
        super();
            int var17 = 1329409409 ^ 555202458;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                    case 91415742:
                        var17 = 1601495174 ^ var17;
                    case 98934456:
                        var17 = 711616329 ^ 486346461 ^ Integer.parseInt("130618121");
                        this.f2417 = 941911333 ^ f2416;
                        var17 = m2439(var17, 414906274);
                        TargetStrafe.Point var9 = this;
                        double var7 = par0;
                        var9.f2413 = var7;
                        TargetStrafe.Point var10 = this;
                        double var12 = (double)par2;
                        var10.f2414 = var12;
                        TargetStrafe.Point var11 = this;
                        int var14 = par2;
                        var11.f2415 = var14;
                        return;
                    case 842777190:
                        break;
                    case 888845768:
                    default:
                        throw new IllegalAccessException();
                }
            }
        }

        static {
            f2419[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2419[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(1748708853682294080L).nextInt();
            f2416 = -1966894265 ^ var3;
        }

        public static String djnyxntrtu(byte[] par0, int par1) {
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
            String var29 = f2418;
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

        private static byte[] m2438() {
            return new byte[0];
        }

        private static int m2439(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
