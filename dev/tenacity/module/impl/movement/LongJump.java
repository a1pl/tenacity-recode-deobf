package dev.tenacity.module.impl.movement;


import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.utils.client.addons.api.bindings.PlayerBinding;
import dev.tenacity.utils.client.addons.mobends.client.renderer.SwordTrail;
import dev.tenacity.utils.client.addons.mobends.util.SmoothVector3f;
import dev.tenacity.utils.client.addons.rise.RotationUtils;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class LongJump extends Module {
    private static final int f1438 = 4;
    private ModeSetting f1439;
    private ModeSetting f1440;
    private BooleanSetting f1441;
    private int f1442;
    private double f1443;
    private float f1444;
    private int f1445;
    private int f1446;
    private boolean f1447;
    private TimerUtil f1448;
    private boolean f1449;
    private boolean f1450;
    private boolean f1451;
    private int f1452;
    private int f1453;
    private int f1454;
    private float f1455;
    private PacketUtils.BlockHandle f1456;
    private static int f1457;
    private transient int f1458;
    private static String[] f1459 = new String[15];


    public void onMotionEvent(Location par0) {
        int var204;
        label1304: {
            label1305: {
                label1330: {
                    label1307: {
                        label1331: {
                            label1200: {
                                label1309: {
                                    label1198: {
                                        label1310: {
                                            label1332: {
                                                label1312: {
                                                    label1193: {
                                                        label1192: {
                                                            label1191: {
                                                                label1190: {
                                                                    label1189: {
                                                                        label1188: {
                                                                            label1333: {
                                                                                label1313: {
                                                                                    label1314: {
                                                                                        label1315: {
                                                                                            label1316: {
                                                                                                label1181: {
                                                                                                    label1239: {
                                                                                                        var204 = 774084276
                                                                                                            ^ 929780962
                                                                                                            ^ 705372952;
                                                                                                        label1004:
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var204
                                                                                                            )
                                                                                                            == -1709241743
                                                                                                            )
                                                                                                         {
                                                                                                            var204 = 864682507
                                                                                                                ^ var204;
                                                                                                            LongJump var2 = this;
                                                                                                            LongJump var3 = this;
                                                                                                            ModeSetting var108 = var3.f1439;
                                                                                                            String var4 = osgasowlhn(
                                                                                                                m1232(),
                                                                                                                m1228(),
                                                                                                                var204
                                                                                                            );
                                                                                                            byte var109 = (byte)((var108.is(
                                                                                                                var4
                                                                                                            )) ? 1 : 0);


                                                                                                            String var145;
                                                                                                            if (var109
                                                                                                                != (
                                                                                                                    13230917
                                                                                                                        ^ var204
                                                                                                                )) {
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    != 105847336
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1307;
                                                                                                                }

                                                                                                                var204 = 993622189
                                                                                                                    ^ var204;
                                                                                                                StringBuilder var110 = new StringBuilder();
                                                                                                                String var146 = osgasowlhn(
                                                                                                                    m1234(),
                                                                                                                    m1228(),
                                                                                                                    var204
                                                                                                                );
                                                                                                                StringBuilder var111 = var110.append(
                                                                                                                    var146
                                                                                                                );
                                                                                                                LongJump var147 = this;
                                                                                                                ModeSetting var148 = var147.f1440;
                                                                                                                String var149 = var148.getMode();
                                                                                                                StringBuilder var112 = var111.append(
                                                                                                                    var149
                                                                                                                );
                                                                                                                var145 = var112.toString();
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    != -544940223
                                                                                                                    )
                                                                                                                 {
                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -544940223
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                62990525
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var10000 = 279640678
                                                                                                                        ^ var204;
                                                                                                                    throw new RuntimeException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                var204 = 513744898
                                                                                                                    ^ var204;

                                                                                                                try {
                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var204
                                                                                                                        )
                                                                                                                        != 143153530
                                                                                                                        )
                                                                                                                     {
                                                                                                                        throw null;
                                                                                                                    }

                                                                                                                    throw new IOException();
                                                                                                                } catch (IOException var200) {
                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                        var204
                                                                                                                    )) {
                                                                                                                        case 463752393:
                                                                                                                            var204 = 2118146409
                                                                                                                                ^ var204;
                                                                                                                            break;
                                                                                                                        case 729669457:
                                                                                                                            var204 = 2019257114
                                                                                                                                ^ var204;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            throw new RuntimeException(
                                                                                                                                "Error in hash"
                                                                                                                            );
                                                                                                                    }
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    != -374962302
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1312;
                                                                                                                }

                                                                                                                label1175:
                                                                                                                while (true) {
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var204
                                                                                                                    )) {
                                                                                                                        case 76941797:
                                                                                                                            var204 ^= 1120490770;
                                                                                                                            break label1175;
                                                                                                                        case 815937601:
                                                                                                                            break;
                                                                                                                        case 882901960:
                                                                                                                        default:
                                                                                                                            break label1332;
                                                                                                                        case 1150583217:
                                                                                                                            break label1175;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                var204 = 825631217
                                                                                                                    ^ var204;
                                                                                                                LongJump var143 = this;
                                                                                                                ModeSetting var144 = var143.f1439;
                                                                                                                var145 = var144.getMode();
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    != -1879173727
                                                                                                                    )
                                                                                                                 {
                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -1879173727
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                1889720727
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var298 = 1068712933
                                                                                                                        ^ var204;
                                                                                                                    throw new IOException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                var204 = 771901270
                                                                                                                    ^ var204;
                                                                                                            }

                                                                                                            var2.setSuffix(
                                                                                                                var145
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var204
                                                                                                                )
                                                                                                                != -1298672
                                                                                                                )
                                                                                                             {
                                                                                                                break label1239;
                                                                                                            }

                                                                                                            var204 ^= 567622185;
                                                                                                            LongJump var16 = this;
                                                                                                            ModeSetting var17 = var16.f1439;
                                                                                                            String var113 = osgasowlhn(
                                                                                                                m1236(),
                                                                                                                m1228(),
                                                                                                                var204
                                                                                                            );
                                                                                                            byte var18 = (byte)((var17.is(
                                                                                                                var113
                                                                                                            )) ? 1 : 0);


                                                                                                            if (var18
                                                                                                                != (
                                                                                                                    1042857931
                                                                                                                        ^ var204
                                                                                                                )) {
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    == -247071143
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var204 ^= 824551411;
                                                                                                                    LongJump var19 = this;
                                                                                                                    Location var114 = par0;
                                                                                                                    var19.m1220(
                                                                                                                        var114
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var204
                                                                                                                        )
                                                                                                                        == 2020131264
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var204 = 1202147355
                                                                                                                            ^ var204;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    break label1331;
                                                                                                                }
                                                                                                                break label1333;
                                                                                                            }

                                                                                                            label1167:
                                                                                                            while (true) {
                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var204
                                                                                                                )) {
                                                                                                                    case 64394269:
                                                                                                                    default:
                                                                                                                        break label1181;
                                                                                                                    case 141479345:
                                                                                                                        var204 ^= 506860846;
                                                                                                                        break label1167;
                                                                                                                    case 150863121:
                                                                                                                        break;
                                                                                                                    case 1389091300:
                                                                                                                        break label1167;
                                                                                                                }
                                                                                                            }

                                                                                                            byte var14;
                                                                                                            LongJump var20 = this;
                                                                                                            ModeSetting var21 = var20.f1439;
                                                                                                            String var22 = var21.getMode();
                                                                                                            String var13 = var22;
                                                                                                            byte var23 = (byte)(
                                                                                                                -538880742
                                                                                                                    ^ var204
                                                                                                            );
                                                                                                            var14 = var23;
                                                                                                            String var24 = var13;
                                                                                                            int var25 = var24.hashCode();
                                                                                                            int var191 = var25
                                                                                                                ^ var204;
                                                                                                            label1160:
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var191
                                                                                                            )) {
                                                                                                                case 217523427:
                                                                                                                    label1158:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var204
                                                                                                                        )) {
                                                                                                                            case 172653792:
                                                                                                                                break;
                                                                                                                            case 238766853:
                                                                                                                                var204 ^= 151728881;
                                                                                                                                break label1158;
                                                                                                                            case 850650941:
                                                                                                                            default:
                                                                                                                                break label1331;
                                                                                                                            case 900271593:
                                                                                                                                break label1158;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    String var102 = var13;
                                                                                                                    String var141 = osgasowlhn(
                                                                                                                        m1231(),
                                                                                                                        m1228(),
                                                                                                                        var204
                                                                                                                    );
                                                                                                                    byte var103 = (byte)((var102.equals(
                                                                                                                        var141
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var103
                                                                                                                        != (
                                                                                                                            689281044
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 1219281057
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1192;
                                                                                                                        }

                                                                                                                        var204 = 910124359
                                                                                                                            ^ var204;
                                                                                                                        byte var104 = (byte)(
                                                                                                                            522911059
                                                                                                                                ^ var204
                                                                                                                        );
                                                                                                                        var14 = var104;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -111678824
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -111678824
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        1911801980
                                                                                                                                            ^ var204
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var225 = 1931703881
                                                                                                                                ^ var204;
                                                                                                                            throw new IllegalAccessException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var204 = 557366874
                                                                                                                            ^ var204;

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 138633203
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var199) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case -258860983:
                                                                                                                                    var204 = 1468203453
                                                                                                                                        ^ var204;
                                                                                                                                    break;
                                                                                                                                case 13088843:
                                                                                                                                    var204 = 160019901
                                                                                                                                        ^ var204;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 1284117923
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1191;
                                                                                                                        }

                                                                                                                        var204 ^= 836591948;
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case 10760882:
                                                                                                                                default:
                                                                                                                                    break label1193;
                                                                                                                                case 10965852:
                                                                                                                                    break;
                                                                                                                                case 261750707:
                                                                                                                                    var204 ^= 1901706220;
                                                                                                                                case 296516157:
                                                                                                                                    break label1160;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 238741266:
                                                                                                                    var204 = 2041248334
                                                                                                                        ^ var204;
                                                                                                                    String var26 = var13;
                                                                                                                    String var115 = osgasowlhn(
                                                                                                                        m1233(),
                                                                                                                        m1228(),
                                                                                                                        var204
                                                                                                                    );
                                                                                                                    byte var27 = (byte)((var26.equals(
                                                                                                                        var115
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var27
                                                                                                                        != (
                                                                                                                            1504989355
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -844987046
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1307;
                                                                                                                        }

                                                                                                                        var204 = 83084079
                                                                                                                            ^ var204;
                                                                                                                        byte var28 = (byte)(
                                                                                                                            1564971910
                                                                                                                                ^ var204
                                                                                                                        );
                                                                                                                        var14 = var28;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -365126622
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1330;
                                                                                                                        }

                                                                                                                        var204 ^= 84652156;
                                                                                                                    } else {
                                                                                                                        var204 = 33059667
                                                                                                                            ^ var204;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 238892833:
                                                                                                                    label1144:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var204
                                                                                                                        )) {
                                                                                                                            case 238766853:
                                                                                                                                var204 ^= 518736373;
                                                                                                                            case 887022284:
                                                                                                                                break label1144;
                                                                                                                            case 1179126506:
                                                                                                                            default:
                                                                                                                                break label1305;
                                                                                                                            case 1455389623:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    String var105 = var13;
                                                                                                                    String var142 = osgasowlhn(
                                                                                                                        m1235(),
                                                                                                                        m1228(),
                                                                                                                        var204
                                                                                                                    );
                                                                                                                    byte var106 = (byte)((var105.equals(
                                                                                                                        var142
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var106
                                                                                                                        != (
                                                                                                                            1056301840
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -139519871
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1188;
                                                                                                                        }

                                                                                                                        var204 ^= 1966040060;
                                                                                                                        byte var107 = (byte)(
                                                                                                                            1272611053
                                                                                                                                ^ var204
                                                                                                                        );
                                                                                                                        var14 = var107;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 1590953826
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1200;
                                                                                                                        }

                                                                                                                        var204 = m1246(
                                                                                                                            var204,
                                                                                                                            123061112
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 72736353
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var198) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case 1143515137:
                                                                                                                                    var204 = m1246(
                                                                                                                                        var204,
                                                                                                                                        1953059846
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                case 1685724322:
                                                                                                                                    var204 = 274924178
                                                                                                                                        ^ var204;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -413005774
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1312;
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case 67756311:
                                                                                                                                    var204 ^= 77619966;
                                                                                                                                case 893843155:
                                                                                                                                    break label1160;
                                                                                                                                case 1332175031:
                                                                                                                                default:
                                                                                                                                    break label1190;
                                                                                                                                case 1685459818:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var204 ^= 1723449576;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                default:
                                                                                                                    var204 ^= 2018674973;
                                                                                                            }

                                                                                                            byte var29 = var14;
                                                                                                            var191 = var29
                                                                                                                ^ var204;
                                                                                                            label1129:
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var191
                                                                                                            )) {
                                                                                                                case 185851384:
                                                                                                                    label1062:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var204
                                                                                                                        )) {
                                                                                                                            case 185851388:
                                                                                                                                var204 ^= 1303629566;
                                                                                                                                break label1062;
                                                                                                                            case 715664630:
                                                                                                                            default:
                                                                                                                                break label1315;
                                                                                                                            case 1575078261:
                                                                                                                                break;
                                                                                                                            case 1926889154:
                                                                                                                                break label1062;
                                                                                                                        }
                                                                                                                    }

                                                                                                                    LongJump var30 = this;
                                                                                                                    int var31 = var30.getBowSlot();
                                                                                                                    int var15 = var31;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var204
                                                                                                                        )
                                                                                                                        != -1342216144
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1314;
                                                                                                                    }

                                                                                                                    var204 ^= 1170582904;
                                                                                                                    LongJump var32 = this;
                                                                                                                    byte var33 = (byte)((var32.f1447) ? 1 : 0);
                                                                                                                    label1045:
                                                                                                                    if (var33
                                                                                                                        != (
                                                                                                                            1345994878
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -2116942862
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1191;
                                                                                                                        }

                                                                                                                        var204 ^= 640304372;
                                                                                                                        Minecraft var34 = mc;
                                                                                                                        EntityPlayerSP var35 = var34.thePlayer;
                                                                                                                        byte var36 = (byte)((var35.onGround) ? 1 : 0);
                                                                                                                        if (var36
                                                                                                                            != (
                                                                                                                                1980761226
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -1333779373
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1310;
                                                                                                                            }

                                                                                                                            var204 = 488790199
                                                                                                                                ^ var204;
                                                                                                                            LongJump var37 = this;
                                                                                                                            TimerUtil var38 = var37.f1448;
                                                                                                                            long var116 = 1000L;
                                                                                                                            byte var39 = (byte)((var38.hasTimeElapsed(
                                                                                                                                var116
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var39
                                                                                                                                != (
                                                                                                                                    1798462525
                                                                                                                                        ^ var204
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 1502798315
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != 1502798315
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                1464970168
                                                                                                                                                    ^ var204
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var245 = 591784585
                                                                                                                                        ^ var204;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var204 = 1810923364
                                                                                                                                    ^ var204;
                                                                                                                                LongJump var40 = this;
                                                                                                                                var40.toggle();
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 101784264
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1310;
                                                                                                                                }

                                                                                                                                var204 ^= 1233874972;
                                                                                                                            } else {
                                                                                                                                var204 = 578490232
                                                                                                                                    ^ var204;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var204 = m1246(
                                                                                                                                var204,
                                                                                                                                1062819791
                                                                                                                            );
                                                                                                                        }

                                                                                                                        Minecraft var41 = mc;
                                                                                                                        EntityPlayerSP var42 = var41.thePlayer;
                                                                                                                        byte var43 = (byte)((var42.onGround) ? 1 : 0);
                                                                                                                        if (var43
                                                                                                                            != (
                                                                                                                                1229542213
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 1246403114
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1190;
                                                                                                                            }

                                                                                                                            var204 ^= 947114978;
                                                                                                                            Minecraft var44 = mc;
                                                                                                                            EntityPlayerSP var45 = var44.thePlayer;
                                                                                                                            double var46 = var45.motionY;
                                                                                                                            double var150 = 0.003;
                                                                                                                            double var299;
                                                                                                                            int var48 = (
                                                                                                                                        var299 = var46
                                                                                                                                            - var150
                                                                                                                                    )
                                                                                                                                    == 0.0
                                                                                                                                ? 0
                                                                                                                                : (
                                                                                                                                    var299
                                                                                                                                            < 0.0
                                                                                                                                        ? -1
                                                                                                                                        : 1
                                                                                                                                );
                                                                                                                            if (var48
                                                                                                                                > (
                                                                                                                                    1899659431
                                                                                                                                        ^ var204
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != -1982593733
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1315;
                                                                                                                                }

                                                                                                                                var204 ^= 1158450488;
                                                                                                                                Minecraft var49 = mc;
                                                                                                                                EntityPlayerSP var50 = var49.thePlayer;
                                                                                                                                double var118 = 0.575F;
                                                                                                                                var50.motionY = var118;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != -1582273287
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1332;
                                                                                                                                }

                                                                                                                                var204 = 2032163740
                                                                                                                                    ^ var204;

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 89852851
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var197) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var204
                                                                                                                                    )) {
                                                                                                                                        case -1267396527:
                                                                                                                                            var204 = 34877025
                                                                                                                                                ^ var204;
                                                                                                                                            break;
                                                                                                                                        case 1756540954:
                                                                                                                                            var204 = 2039274088
                                                                                                                                                ^ var204;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -1529584807
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var204
                                                                                                                                                    )
                                                                                                                                                    != -1529584807
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1805001937
                                                                                                                                                        ^ var204
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var250 = 1945218757
                                                                                                                                            ^ var204;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var204
                                                                                                                                    )) {
                                                                                                                                        case 99304597:
                                                                                                                                            var204 ^= 690823147;
                                                                                                                                            break label1045;
                                                                                                                                        case 216560617:
                                                                                                                                        default:
                                                                                                                                            break label1314;
                                                                                                                                        case 2029166596:
                                                                                                                                            break label1045;
                                                                                                                                        case 2056467823:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            var204 ^= 141324490;
                                                                                                                        } else {
                                                                                                                            var204 ^= 807379752;
                                                                                                                        }

                                                                                                                        double var71 = MovementUtils.getBaseMoveSpeed();
                                                                                                                        double var162 = 1.8;
                                                                                                                        double var73 = var71
                                                                                                                            * var162;
                                                                                                                        MovementUtils.setSpeed(
                                                                                                                            var73
                                                                                                                        );
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -893942933
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1312;
                                                                                                                        }

                                                                                                                        var204 ^= 1692492781;
                                                                                                                    } else {
                                                                                                                        label1052:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case 132843718:
                                                                                                                                default:
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != -134743600
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1651448822
                                                                                                                                                    ^ var204
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var242 = 208004480
                                                                                                                                                ^ var204;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var204
                                                                                                                                                    )
                                                                                                                                                    == 581173241
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var204
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1959968265
                                                                                                                                                            ^ var204
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var242 = 572663649
                                                                                                                                                    ^ var204;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var204
                                                                                                                                                        )
                                                                                                                                                        == 697819377
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var204
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            145981118
                                                                                                                                                                ^ var204
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var242 = 1382158773
                                                                                                                                                        ^ var204;
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                case 191925454:
                                                                                                                                    var204 ^= 1301140478;
                                                                                                                                case 1070665441:
                                                                                                                                    break label1052;
                                                                                                                                case 1857239173:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    LongJump var51 = this;
                                                                                                                    byte var52 = (byte)((var51.f1447) ? 1 : 0);
                                                                                                                    if (var52
                                                                                                                        == (
                                                                                                                            498570112
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -306406400
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1313;
                                                                                                                        }

                                                                                                                        var204 ^= 832408425;
                                                                                                                        LongJump var53 = this;
                                                                                                                        int var54 = var53.f1446;
                                                                                                                        var191 = var54
                                                                                                                            ^ var204;
                                                                                                                        label1007:
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 93437033:
                                                                                                                                label1023:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var204
                                                                                                                                    )) {
                                                                                                                                        case 93437033:
                                                                                                                                            var204 ^= 1195344040;
                                                                                                                                            break label1023;
                                                                                                                                        case 180935661:
                                                                                                                                        default:
                                                                                                                                            break label1189;
                                                                                                                                        case 449894163:
                                                                                                                                            break label1023;
                                                                                                                                        case 1530048681:
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                LongJump var55 = this;
                                                                                                                                int var56 = var55.f1445;
                                                                                                                                int var120 = var15;
                                                                                                                                if (var56
                                                                                                                                    != var120
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 1487716875
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1192;
                                                                                                                                    }

                                                                                                                                    var204 ^= 1518547086;
                                                                                                                                    LongJump var57 = this;
                                                                                                                                    int var121 = var15;
                                                                                                                                    byte var152 = (byte)(
                                                                                                                                        831957235
                                                                                                                                            ^ var204
                                                                                                                                    );
                                                                                                                                    SlotSelector.Lease var58 = SlotSelector.selectSilent(
                                                                                                                                        var57,
                                                                                                                                        var121,
                                                                                                                                        var152
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -1934276999
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1193;
                                                                                                                                    }

                                                                                                                                    var204 ^= 799428758;
                                                                                                                                } else {
                                                                                                                                    label956:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 259636712:
                                                                                                                                                var204 ^= 1965383704;
                                                                                                                                                break label956;
                                                                                                                                            case 514574190:
                                                                                                                                            default:
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var204
                                                                                                                                                            )
                                                                                                                                                            != 1163018522
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var204
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            208681734
                                                                                                                                                                ^ var204
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var266 = 1643856022
                                                                                                                                                    ^ var204;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            case 1623175168:
                                                                                                                                                break;
                                                                                                                                            case 2106755542:
                                                                                                                                                break label956;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                Minecraft var153 = mc;
                                                                                                                                EntityPlayerSP var154 = var153.thePlayer;
                                                                                                                                InventoryPlayer var155 = var154.inventory;
                                                                                                                                int var5 = var15;
                                                                                                                                ItemStack var156 = var155.getStackInSlot(
                                                                                                                                    var5
                                                                                                                                );
                                                                                                                                C08PacketPlayerBlockPlacement var59 = new C08PacketPlayerBlockPlacement(
                                                                                                                                    var156
                                                                                                                                );
                                                                                                                                PacketUtils.sendPacketNoEvent(
                                                                                                                                    var59
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != -242761016
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1190;
                                                                                                                                }

                                                                                                                                var204 ^= 342037293;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 1386175392
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1191;
                                                                                                                                }

                                                                                                                                var204 = 794892138
                                                                                                                                    ^ var204;

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 135458120
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                } catch (IOException var192) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var204
                                                                                                                                    )) {
                                                                                                                                        case 697819377:
                                                                                                                                            var204 = 67506491
                                                                                                                                                ^ var204;
                                                                                                                                            break;
                                                                                                                                        case 1501553954:
                                                                                                                                            var204 = 1780158849
                                                                                                                                                ^ var204;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 161966377
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1191;
                                                                                                                                }

                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var204
                                                                                                                                    )) {
                                                                                                                                        case 5679683:
                                                                                                                                            var204 ^= 651205096;
                                                                                                                                        case 776682937:
                                                                                                                                            break label1007;
                                                                                                                                        case 1551845926:
                                                                                                                                        default:
                                                                                                                                            break label1304;
                                                                                                                                        case 1819885375:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            case 93437039:
                                                                                                                                var204 = m1246(
                                                                                                                                    var204,
                                                                                                                                    328456659
                                                                                                                                );
                                                                                                                                Location var65 = par0;
                                                                                                                                float var125 = -89.93F;
                                                                                                                                var65.setPitch(
                                                                                                                                    var125
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != -36828719
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1192;
                                                                                                                                }

                                                                                                                                var204 = 1367568693
                                                                                                                                    ^ var204;
                                                                                                                                Location var158 = par0;
                                                                                                                                double var159 = var158.getX();
                                                                                                                                Location var6 = par0;
                                                                                                                                double var176 = var6.getY();
                                                                                                                                Location var8 = par0;
                                                                                                                                double var181 = var8.getZ();
                                                                                                                                Location var10 = par0;
                                                                                                                                float var184 = var10.getYaw();
                                                                                                                                LongJump var11 = this;
                                                                                                                                float var185 = var11.f1444;
                                                                                                                                Location var12 = par0;
                                                                                                                                boolean var186 = var12.isOnGround();
                                                                                                                                C03PacketPlayer.C06PacketPlayerPosLook var66 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                                                                                                                    var159,
                                                                                                                                    var176,
                                                                                                                                    var181,
                                                                                                                                    var184,
                                                                                                                                    var185,
                                                                                                                                    var186
                                                                                                                                );
                                                                                                                                PacketUtils.sendPacketNoEvent(
                                                                                                                                    var66
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 1909817467
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != 1909817467
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                655271905
                                                                                                                                                    ^ var204
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var254 = 1940447517
                                                                                                                                        ^ var204;
                                                                                                                                    throw new IOException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var204 = 1965585788
                                                                                                                                    ^ var204;
                                                                                                                                C07PacketPlayerDigging.Action var161 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                                                                                                                                byte var7 = (byte)(
                                                                                                                                    -454215028
                                                                                                                                        ^ var204
                                                                                                                                );
                                                                                                                                byte var183 = (byte)(
                                                                                                                                    -454215028
                                                                                                                                        ^ var204
                                                                                                                                );
                                                                                                                                byte var9 = (byte)(
                                                                                                                                    -454215028
                                                                                                                                        ^ var204
                                                                                                                                );
                                                                                                                                BlockPos var169 = new BlockPos(
                                                                                                                                    var7,
                                                                                                                                    var183,
                                                                                                                                    var9
                                                                                                                                );
                                                                                                                                EnumFacing var178 = EnumFacing.DOWN;
                                                                                                                                C07PacketPlayerDigging var67 = new C07PacketPlayerDigging(
                                                                                                                                    var161,
                                                                                                                                    var169,
                                                                                                                                    var178
                                                                                                                                );
                                                                                                                                PacketUtils.sendPacketNoEvent(
                                                                                                                                    var67
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != -661247080
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != -661247080
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                985567581
                                                                                                                                                    ^ var204
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var253 = 1085472841
                                                                                                                                        ^ var204;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var204 = 17284006
                                                                                                                                    ^ var204;
                                                                                                                                LongJump var68 = this;
                                                                                                                                int var69 = var68.f1445;
                                                                                                                                int var126 = var15;
                                                                                                                                if (var69
                                                                                                                                    != var126
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -794036568
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1189;
                                                                                                                                    }

                                                                                                                                    var204 ^= 396825059;
                                                                                                                                    LongJump var70 = this;
                                                                                                                                    SlotSelector.release(
                                                                                                                                        var70
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 1838381488
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1239;
                                                                                                                                    }

                                                                                                                                    var204 ^= 173415419;
                                                                                                                                } else {
                                                                                                                                    var204 = m1246(
                                                                                                                                        var204,
                                                                                                                                        502336024
                                                                                                                                    );
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                var204 ^= 734948388;
                                                                                                                        }

                                                                                                                        Minecraft var60 = mc;
                                                                                                                        EntityPlayerSP var61 = var60.thePlayer;
                                                                                                                        int var62 = var61.hurtTime;
                                                                                                                        if (var62
                                                                                                                            != (
                                                                                                                                132412621
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 1059300968
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1333;
                                                                                                                            }

                                                                                                                            var204 ^= 1422226601;
                                                                                                                            LongJump var63 = this;
                                                                                                                            byte var122 = (byte)(
                                                                                                                                1394671717
                                                                                                                                    ^ var204
                                                                                                                            );
                                                                                                                            var63.f1447 = (var122 != 0);
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -1727528158
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1188;
                                                                                                                            }

                                                                                                                            var204 ^= 546685713;
                                                                                                                        } else {
                                                                                                                            var204 ^= 1951446968;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var204 ^= 1845711093;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 185851388:
                                                                                                                    var204 = 261136424
                                                                                                                        ^ var204;
                                                                                                                    byte var92 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                                                                                                    if (var92
                                                                                                                        != (
                                                                                                                            1474069456
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -1092346238
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1004;
                                                                                                                        }

                                                                                                                        var204 = 1834506200
                                                                                                                            ^ var204;
                                                                                                                        Minecraft var93 = mc;
                                                                                                                        EntityPlayerSP var94 = var93.thePlayer;
                                                                                                                        byte var95 = (byte)((var94.onGround) ? 1 : 0);
                                                                                                                        if (var95
                                                                                                                            != (
                                                                                                                                981783560
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -735666111
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1181;
                                                                                                                            }

                                                                                                                            var204 = 1700861612
                                                                                                                                ^ var204;
                                                                                                                            double var96 = MovementUtils.getBaseMoveSpeed();
                                                                                                                            double var167 = 2.0;
                                                                                                                            double var98 = var96
                                                                                                                                * var167;
                                                                                                                            MovementUtils.setSpeed(
                                                                                                                                var98
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -13757150
                                                                                                                                )
                                                                                                                             {
                                                                                                                                while (true) {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != -13757150
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1844781235
                                                                                                                                                ^ var204
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var237 = 1991838120
                                                                                                                                            ^ var204;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                == 1321167401
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1794270993
                                                                                                                                                        ^ var204
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var237 = 1523654133
                                                                                                                                                ^ var204;
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            var204 = 186766250
                                                                                                                                ^ var204;
                                                                                                                            Minecraft var100 = mc;
                                                                                                                            EntityPlayerSP var101 = var100.thePlayer;
                                                                                                                            var101.jump();
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -1507817358
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1189;
                                                                                                                            }

                                                                                                                            var204 = 1740809526
                                                                                                                                ^ var204;

                                                                                                                            try {
                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    != 48025130
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    throw null;
                                                                                                                                }

                                                                                                                                throw new IllegalAccessException();
                                                                                                                            } catch (IllegalAccessException var196) {
                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                    var204
                                                                                                                                )) {
                                                                                                                                    case -1741315647:
                                                                                                                                        var204 = 574135028
                                                                                                                                            ^ var204;
                                                                                                                                        break;
                                                                                                                                    case 1905229266:
                                                                                                                                        var204 = 1594868086
                                                                                                                                            ^ var204;
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        throw new IOException(
                                                                                                                                            "Error in hash"
                                                                                                                                        );
                                                                                                                                }
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -1980664224
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1305;
                                                                                                                            }

                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )) {
                                                                                                                                    case 23620501:
                                                                                                                                        var204 ^= 1653271993;
                                                                                                                                        break label1129;
                                                                                                                                    case 74190081:
                                                                                                                                        break;
                                                                                                                                    case 223699563:
                                                                                                                                        break label1129;
                                                                                                                                    case 1677904515:
                                                                                                                                    default:
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var204
                                                                                                                                                    )
                                                                                                                                                    != 1143515137
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1484767974
                                                                                                                                                        ^ var204
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var235 = 290048553
                                                                                                                                            ^ var204;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var204 ^= 1227888509;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var204 = 610812069
                                                                                                                            ^ var204;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 185851390:
                                                                                                                    var204 ^= 1721834789;
                                                                                                                    byte var75 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                                                                                                    if (var75
                                                                                                                        != (
                                                                                                                            1055735517
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != -144050455
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1310;
                                                                                                                        }

                                                                                                                        var204 ^= 1700438185;
                                                                                                                        double var76 = 2.3E-4;
                                                                                                                        byte var78 = (byte)((MovementUtils.isOnGround(
                                                                                                                            var76
                                                                                                                        )) ? 1 : 0);


                                                                                                                        if (var78
                                                                                                                            != (
                                                                                                                                1538760308
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != -574819422
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1192;
                                                                                                                            }

                                                                                                                            var204 ^= 1347086475;
                                                                                                                            Minecraft var79 = mc;
                                                                                                                            EntityPlayerSP var80 = var79.thePlayer;
                                                                                                                            double var127 = 0.41;
                                                                                                                            var80.motionY = var127;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 1609283576
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1309;
                                                                                                                            }

                                                                                                                            var204 ^= 1644012991;
                                                                                                                        } else {
                                                                                                                            label1107:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )) {
                                                                                                                                    case 28547255:
                                                                                                                                        var204 ^= 834096436;
                                                                                                                                    case 30367737:
                                                                                                                                        break label1107;
                                                                                                                                    case 263590308:
                                                                                                                                    default:
                                                                                                                                        break label1309;
                                                                                                                                    case 1562002362:
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        label1231: {
                                                                                                                            LongJump var81 = this;
                                                                                                                            int var82 = var81.f1442;
                                                                                                                            var191 = var82
                                                                                                                                ^ var204;
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 224523085:
                                                                                                                                    var204 = m1246(
                                                                                                                                        var204,
                                                                                                                                        1099377137
                                                                                                                                    );
                                                                                                                                    LongJump var83 = this;
                                                                                                                                    double var129 = MovementUtils.getBaseMoveSpeed();
                                                                                                                                    var83.f1443 = var129;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 1547687305
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1192;
                                                                                                                                    }

                                                                                                                                    var204 ^= 2056874095;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -1997236494
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1188;
                                                                                                                                    }

                                                                                                                                    var204 = 1967844641
                                                                                                                                        ^ var204;

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != 107189162
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                    } catch (IllegalAccessException var194) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 581173241:
                                                                                                                                                var204 = 2098618790
                                                                                                                                                    ^ var204;
                                                                                                                                                break;
                                                                                                                                            case 829901331:
                                                                                                                                                var204 = 1064105755
                                                                                                                                                    ^ var204;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -904858934
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1188;
                                                                                                                                    }

                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 217072526:
                                                                                                                                                var204 ^= 828586121;
                                                                                                                                                break label1231;
                                                                                                                                            case 673675177:
                                                                                                                                            default:
                                                                                                                                                break label1330;
                                                                                                                                            case 1496717358:
                                                                                                                                                break;
                                                                                                                                            case 1786794396:
                                                                                                                                                break label1231;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                case 224523087:
                                                                                                                                    label1085:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 224523084:
                                                                                                                                                var204 ^= 1528096231;
                                                                                                                                                break label1085;
                                                                                                                                            case 328261755:
                                                                                                                                                break;
                                                                                                                                            case 1911071248:
                                                                                                                                                break label1085;
                                                                                                                                            case 2002669643:
                                                                                                                                            default:
                                                                                                                                                break label1191;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    LongJump var91 = this;
                                                                                                                                    double var137 = MovementUtils.getBaseMoveSpeed();
                                                                                                                                    double var172 = 0.132535;
                                                                                                                                    double var179 = Math.random();
                                                                                                                                    double var174 = var172
                                                                                                                                        * var179;
                                                                                                                                    double var139 = var137
                                                                                                                                        + var174;
                                                                                                                                    var91.f1443 = var139;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -2002668231
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1313;
                                                                                                                                    }

                                                                                                                                    var204 ^= 181153765;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -557790703
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1200;
                                                                                                                                    }

                                                                                                                                    label1077:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 66226999:
                                                                                                                                                var204 ^= 1806517171;
                                                                                                                                                break label1077;
                                                                                                                                            case 719948229:
                                                                                                                                            default:
                                                                                                                                                break label1188;
                                                                                                                                            case 850692192:
                                                                                                                                                break label1077;
                                                                                                                                            case 1413635167:
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            != 199438407
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IOException();
                                                                                                                                    } catch (IOException var195) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case -2085955702:
                                                                                                                                                var204 = m1246(
                                                                                                                                                    var204,
                                                                                                                                                    602199220
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 856968880:
                                                                                                                                                var204 = m1246(
                                                                                                                                                    var204,
                                                                                                                                                    1978861459
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -1668517333
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1304;
                                                                                                                                    }

                                                                                                                                    var204 ^= 464562325;
                                                                                                                                    break label1231;
                                                                                                                                case 224523089:
                                                                                                                                    label1070:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var204
                                                                                                                                        )) {
                                                                                                                                            case 224523084:
                                                                                                                                                var204 ^= 1475551271;
                                                                                                                                            case 1078719019:
                                                                                                                                                break label1070;
                                                                                                                                            case 1479067938:
                                                                                                                                            default:
                                                                                                                                                break label1316;
                                                                                                                                            case 1691846549:
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    LongJump var90 = this;
                                                                                                                                    double var133 = MovementUtils.getBaseMoveSpeed();
                                                                                                                                    double var170 = 2.0;
                                                                                                                                    double var135 = var133
                                                                                                                                        / var170;
                                                                                                                                    var90.f1443 = var135;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != -274752711
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1312;
                                                                                                                                    }

                                                                                                                                    var204 ^= 1439880631;
                                                                                                                                    break label1231;
                                                                                                                            }

                                                                                                                            label1095:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )) {
                                                                                                                                    case 214264924:
                                                                                                                                    default:
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var204
                                                                                                                                                    )
                                                                                                                                                    != 463752393
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var204
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    498302348
                                                                                                                                                        ^ var204
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var226 = 1823115287
                                                                                                                                            ^ var204;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    case 224523084:
                                                                                                                                        var204 ^= 35779984;
                                                                                                                                    case 1653413243:
                                                                                                                                        break label1095;
                                                                                                                                    case 2020428975:
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        LongJump var84 = this;
                                                                                                                        double var85 = var84.f1443;
                                                                                                                        double var164 = MovementUtils.getBaseMoveSpeed();
                                                                                                                        double var87 = Math.max(
                                                                                                                            var85,
                                                                                                                            var164
                                                                                                                        );
                                                                                                                        MovementUtils.setSpeed(
                                                                                                                            var87
                                                                                                                        );
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 1091122819
                                                                                                                            )
                                                                                                                         {
                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var204
                                                                                                                                        )
                                                                                                                                        != 1091122819
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var204
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        685231846
                                                                                                                                            ^ var204
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var230 = 1063731620
                                                                                                                                        ^ var204;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            == 1685724322
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var204
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                190963602
                                                                                                                                                    ^ var204
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var230 = 219765290
                                                                                                                                            ^ var204;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        var204 ^= 4898457;
                                                                                                                        LongJump var89 = this;
                                                                                                                        int var131 = var89.f1442;
                                                                                                                        byte var166 = (byte)(
                                                                                                                            1751881800
                                                                                                                                ^ var204
                                                                                                                        );
                                                                                                                        int var132 = var131
                                                                                                                            + var166;
                                                                                                                        var89.f1442 = var132;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 1130152523
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1312;
                                                                                                                        }

                                                                                                                        var204 = m1246(
                                                                                                                            var204,
                                                                                                                            1989502835
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var204
                                                                                                                                )
                                                                                                                                != 202248318
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new RuntimeException();
                                                                                                                        } catch (RuntimeException var193) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case -134743600:
                                                                                                                                    var204 = m1246(
                                                                                                                                        var204,
                                                                                                                                        982213029
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                case 1321167401:
                                                                                                                                    var204 = 228750298
                                                                                                                                        ^ var204;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IOException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            != 598537465
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1198;
                                                                                                                        }

                                                                                                                        var204 = m1246(
                                                                                                                            var204,
                                                                                                                            1472290282
                                                                                                                        );
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var204
                                                                                                                            )) {
                                                                                                                                case 166434593:
                                                                                                                                    var204 ^= 1297743272;
                                                                                                                                    break label1129;
                                                                                                                                case 1867995516:
                                                                                                                                    break;
                                                                                                                                case 1888979929:
                                                                                                                                default:
                                                                                                                                    break label1198;
                                                                                                                                case 1932443219:
                                                                                                                                    break label1129;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                default:
                                                                                                                    var204 = m1246(
                                                                                                                        var204,
                                                                                                                        737730701
                                                                                                                    );
                                                                                                            }

                                                                                                            LongJump var64 = this;
                                                                                                            int var123 = var64.f1446;
                                                                                                            byte var157 = (byte)(
                                                                                                                1941226356
                                                                                                                    ^ var204
                                                                                                            );
                                                                                                            int var124 = var123
                                                                                                                + var157;
                                                                                                            var64.f1446 = var124;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var204
                                                                                                                )
                                                                                                                == -1650058325
                                                                                                                )
                                                                                                             {
                                                                                                                var204 = 650568853
                                                                                                                    ^ var204;
                                                                                                                return;
                                                                                                            }
                                                                                                            break label1316;
                                                                                                        }

                                                                                                        while (true) {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    != -1709241743
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var204
                                                                                                                )
                                                                                                                == (
                                                                                                                    484771071
                                                                                                                        ^ var204
                                                                                                                )) {
                                                                                                                int var239 = 908354466
                                                                                                                    ^ var204;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var204
                                                                                                                        )
                                                                                                                        == -1092346238
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var204
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            651412310
                                                                                                                                ^ var204
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var239 = 990247694
                                                                                                                        ^ var204;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            == 1632683849
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var204
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                653730270
                                                                                                                                    ^ var204
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var239 = 774980004
                                                                                                                            ^ var204;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var204
                                                                                                                )
                                                                                                                != -1298672
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var204
                                                                                                            )
                                                                                                            == (
                                                                                                                742397896
                                                                                                                    ^ var204
                                                                                                            )) {
                                                                                                            int var296 = 208742610
                                                                                                                ^ var204;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    == 1838381488
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var204
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        357481520
                                                                                                                            ^ var204
                                                                                                                    )) {
                                                                                                                var296 = 2076813307
                                                                                                                    ^ var204;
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
                                                                                                                var204
                                                                                                            )
                                                                                                            != -735666111
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var204
                                                                                                        )
                                                                                                        != (
                                                                                                            1669751736
                                                                                                                ^ var204
                                                                                                        )
                                                                                                );

                                                                                                int var290 = 1102096111
                                                                                                    ^ var204;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var204
                                                                                                        )
                                                                                                        != -1650058325
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    != (
                                                                                                        764992303
                                                                                                            ^ var204
                                                                                                    )
                                                                                            );

                                                                                            int var278 = 1618460368
                                                                                                ^ var204;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    != -1982593733
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                != (1651676476 ^ var204)
                                                                                        );

                                                                                        int var252 = 288950171 ^ var204;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                != -1342216144
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            != (716035311 ^ var204)
                                                                                    );

                                                                                    int var288 = 1792157966 ^ var204;
                                                                                    throw new RuntimeException("double");
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            != -2002668231
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == (1967342366 ^ var204)) {
                                                                                        int var276 = 1718769942
                                                                                            ^ var204;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == -306406400
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == (1412288011 ^ var204)
                                                                                            )
                                                                                         {
                                                                                            var276 = 1128445507
                                                                                                ^ var204;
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
                                                                                            var204
                                                                                        )
                                                                                        != -247071143
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == (871070426 ^ var204)) {
                                                                                    int var291 = 176478854 ^ var204;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == 1756540954
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == (355820412 ^ var204)) {
                                                                                        var291 = 1646201302 ^ var204;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == 1059300968
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == (70705724 ^ var204)) {
                                                                                            var291 = 1888576593
                                                                                                ^ var204;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    == -1741315647
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    == (
                                                                                                        1750724224
                                                                                                            ^ var204
                                                                                                    )) {
                                                                                                var291 = 708594211
                                                                                                    ^ var204;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    != -904858934
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var204
                                                                                )
                                                                                == (1057890352 ^ var204)) {
                                                                                int var268 = 1158125819 ^ var204;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == -1033822270
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == (1155344415 ^ var204)) {
                                                                                    var268 = 2043508332 ^ var204;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == -1727528158
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == (2084806223 ^ var204)) {
                                                                                        var268 = 1504578787 ^ var204;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == -1997236494
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == (1880006689 ^ var204)
                                                                                            )
                                                                                         {
                                                                                            var268 = 1745496567
                                                                                                ^ var204;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    == -139519871
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var204
                                                                                                    )
                                                                                                    == (
                                                                                                        2100777549
                                                                                                            ^ var204
                                                                                                    )) {
                                                                                                var268 = 2102222329
                                                                                                    ^ var204;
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

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                != -794036568
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == (1340879207 ^ var204)) {
                                                                            int var255 = 67613780 ^ var204;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == -1507817358
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == (113493060 ^ var204)) {
                                                                                var255 = 222715762 ^ var204;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == -1416544510
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == (1548529832 ^ var204)) {
                                                                                    var255 = 1344596486 ^ var204;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            != 1342609923
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        == (2140647666 ^ var204)) {
                                                                        int var273 = 1059514745 ^ var204;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == 1246403114
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == (1795398071 ^ var204)) {
                                                                            var273 = 1799222111 ^ var204;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == -242761016
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == (2104318394 ^ var204)) {
                                                                                var273 = 1256606389 ^ var204;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        != 1386175392
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                    == (2041396320 ^ var204)) {
                                                                    int var284 = 527116234 ^ var204;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == -2116942862
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == (345463375 ^ var204)) {
                                                                        var284 = 1759436085 ^ var204;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == 1284117923
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == (659197914 ^ var204)) {
                                                                            var284 = 330351594 ^ var204;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == 161966377
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == (1810424838 ^ var204)) {
                                                                                var284 = 2006526936 ^ var204;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != 16078633
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                == (1875442180 ^ var204)) {
                                                                int var258 = 1026541926 ^ var204;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        == 1487716875
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        == (460025680 ^ var204)) {
                                                                    var258 = 1753147808 ^ var204;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == -36828719
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == (1209205532 ^ var204)) {
                                                                        var258 = 2018155252 ^ var204;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == 856968880
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                                == (843275987 ^ var204)) {
                                                                            var258 = 1710689988 ^ var204;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == -574819422
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var204
                                                                                    )
                                                                                    == (1662887208 ^ var204)) {
                                                                                var258 = 262235811 ^ var204;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == -258860983
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var204
                                                                                        )
                                                                                        == (1607377278 ^ var204)) {
                                                                                    var258 = 2131212079 ^ var204;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == 1219281057
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var204
                                                                                            )
                                                                                            == (1188103606 ^ var204)) {
                                                                                        var258 = 2076890073 ^ var204;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == 1547687305
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var204
                                                                                                )
                                                                                                == (300878281 ^ var204)
                                                                                            )
                                                                                         {
                                                                                            var258 = 1423208171
                                                                                                ^ var204;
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
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -1934276999) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                            != (1421058140 ^ var204)
                                                    );

                                                    int var289 = 1030809377 ^ var204;
                                                    throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -893942933) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                        == (1189848746 ^ var204)) {
                                                        int var279 = 602418730 ^ var204;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == -413005774
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                == (545351817 ^ var204)) {
                                                            var279 = 1020853009 ^ var204;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == 1130152523
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                    == (793113071 ^ var204)) {
                                                                var279 = 211868255 ^ var204;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        == -274752711
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                        == (1490796872 ^ var204)) {
                                                                    var279 = 235395650 ^ var204;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == -374962302
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                            == (1532174573 ^ var204)) {
                                                                        var279 = 1189604818 ^ var204;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -1582273287) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (1076093980 ^ var204));

                                            int var251 = 2098885133 ^ var204;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -144050455) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (939218165 ^ var204)) {
                                                int var246 = 2114622798 ^ var204;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == -1333779373
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                        == (1510279006 ^ var204)) {
                                                    var246 = 1549416483 ^ var204;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == 101784264
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                            == (1845887261 ^ var204)) {
                                                        var246 = 660526079 ^ var204;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == 1905229266
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204)
                                                                == (1672505067 ^ var204)) {
                                                            var246 = 1846328202 ^ var204;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != 598537465) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (1045499667 ^ var204));

                                    int var234 = 662893397 ^ var204;
                                    throw new RuntimeException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != 1609283576) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (697667728 ^ var204)) {
                                        int var232 = 532947064 ^ var204;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == 1501553954
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (19231620 ^ var204)) {
                                            var232 = 2056960737 ^ var204;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != 1590953826) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (2108634818 ^ var204)) {
                                    int var227 = 1364890294 ^ var204;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == -557790703
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (591137180 ^ var204)) {
                                        var227 = 1251831804 ^ var204;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != 2020131264) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (1397683898 ^ var204));

                        int var295 = 1795634684 ^ var204;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -844987046) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (866175508 ^ var204)) {
                            int var223 = 1758704010 ^ var204;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == 105847336
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) == (1096727259 ^ var204)) {
                                var223 = 1262036611 ^ var204;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -365126622) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (1024112652 ^ var204));

                int var229 = 1471556449 ^ var204;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -1980664224) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (1443964426 ^ var204));

            int var236 = 2067927187 ^ var204;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != -1668517333) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var204) != (970323865 ^ var204));

        int var267 = 1407480396 ^ var204;
        throw new IOException("double");
    }

    private void m1220(Location par0) {
        int var125;
        label685: {
            label739: {
                label740: {
                    label682: {
                        label681: {
                            label741: {
                                label747: {
                                    label677: {
                                        label742: {
                                            label675: {
                                                label674: {
                                                    label673: {
                                                        label672: {
                                                            label671: {
                                                                label670: {
                                                                    label669: {
                                                                        label668: {
                                                                            var125 = 1740244449 ^ 478964260 ^ 705372952;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var125
                                                                                )
                                                                                == -1981126934) {
                                                                                var125 = 245142850 ^ var125;
                                                                                Location var2 = par0;
                                                                                byte var7 = var2.isPre();
                                                                                if (var7 == (1604442527 ^ var125)) {
                                                                                    var125 = 1271321383 ^ var125;
                                                                                    LongJump var70 = this;
                                                                                    byte var71 = (byte)((var70.f1449) ? 1 : 0);
                                                                                    if (var71 == (342297272 ^ var125)) {
                                                                                        var125 = m1246(
                                                                                            var125, 1757202718
                                                                                        );
                                                                                        return;
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == -1556589120) {
                                                                                        var125 ^= 1442063458;
                                                                                        Minecraft var72 = mc;
                                                                                        EntityPlayerSP var73 = var72.thePlayer;
                                                                                        int var74 = var73.offGroundTicks;
                                                                                        byte var105 = (byte)(
                                                                                            1100164817 ^ var125
                                                                                        );
                                                                                        if (var74 < var105) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var125
                                                                                                )) {
                                                                                                    case 252537685:
                                                                                                        var125 = 1028189564
                                                                                                            ^ var125;
                                                                                                        return;
                                                                                                    case 897742085:
                                                                                                        break;
                                                                                                    case 1139026816:
                                                                                                    default:
                                                                                                        break label669;
                                                                                                    case 1759861331:
                                                                                                        return;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == 211384018) {
                                                                                            var125 ^= 796844459;
                                                                                            LongJump var75 = this;
                                                                                            var75.m1223();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                == 2003729291) {
                                                                                                var125 = 305532119
                                                                                                    ^ var125;
                                                                                                return;
                                                                                            }
                                                                                            break label670;
                                                                                        }
                                                                                    }
                                                                                    break label668;
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    != -49361670) {
                                                                                    break label671;
                                                                                }

                                                                                label662: {
                                                                                    var125 = 2061317819 ^ var125;
                                                                                    Minecraft var8 = mc;
                                                                                    EntityPlayerSP var9 = var8.thePlayer;
                                                                                    double var10 = var9.posY;
                                                                                    LongJump var4 = this;
                                                                                    int var106 = var4.f1454;
                                                                                    double var107 = var106;
                                                                                    double var184;
                                                                                    int var12 = (
                                                                                                var184 = var10 - var107
                                                                                            )
                                                                                            == 0.0
                                                                                        ? 0
                                                                                        : (var184 < 0.0 ? -1 : 1);
                                                                                    if (var12 < (628944676 ^ var125)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != 736590113) {
                                                                                            break label741;
                                                                                        }

                                                                                        var125 ^= 1821066328;
                                                                                        LongJump var13 = this;
                                                                                        byte var14 = (byte)((var13.f1451) ? 1 : 0);
                                                                                        if (var14
                                                                                            == (1240968060 ^ var125)) {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var125
                                                                                                )) {
                                                                                                    case 256873911:
                                                                                                        var125 ^= 1519529590;
                                                                                                    case 578423116:
                                                                                                        break label662;
                                                                                                    case 988631709:
                                                                                                        break;
                                                                                                    case 1501213603:
                                                                                                    default:
                                                                                                        break label682;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != 1337809890) {
                                                                                            break label677;
                                                                                        }

                                                                                        var125 = 1080785696 ^ var125;
                                                                                    } else {
                                                                                        var125 = 752893816 ^ var125;
                                                                                    }

                                                                                    LongJump var15 = this;
                                                                                    BooleanSetting var16 = var15.f1441;
                                                                                    byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                                                                                    if (var17 != (161271900 ^ var125)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != 1290175200) {
                                                                                            break label685;
                                                                                        }

                                                                                        var125 = 2013640104 ^ var125;
                                                                                        Minecraft var18 = mc;
                                                                                        EntityPlayerSP var19 = var18.thePlayer;
                                                                                        LongJump var3 = this;
                                                                                        int var76 = var3.f1454;
                                                                                        double var77 = var76;
                                                                                        var19.posY = var77;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != -1932841053) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != -1932841053
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    != (
                                                                                                        238842626
                                                                                                            ^ var125
                                                                                                    )
                                                                                            );

                                                                                            int var10000 = 912802079
                                                                                                ^ var125;
                                                                                            throw new IOException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var125 = 1660739838 ^ var125;
                                                                                    } else {
                                                                                        var125 = m1246(
                                                                                            var125, 452547926
                                                                                        );
                                                                                    }
                                                                                }

                                                                                LongJump var20 = this;
                                                                                int var79 = var20.f1452;
                                                                                byte var109 = (byte)(325420299 ^ var125);
                                                                                int var80 = var79 + var109;
                                                                                var20.f1452 = var80;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    != -1691604912) {
                                                                                    break label672;
                                                                                }

                                                                                var125 ^= 1296851732;
                                                                                LongJump var21 = this;
                                                                                LongJump var81 = this;
                                                                                float var82 = var81.m1222();
                                                                                LongJump var110 = this;
                                                                                int var111 = var110.f1452;
                                                                                byte var5 = (byte)(1579804187 ^ var125);
                                                                                short var117;
                                                                                if (var111 == var5) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        != -246468366) {
                                                                                        break label677;
                                                                                    }

                                                                                    var125 ^= 1518850272;
                                                                                    var117 = (short)(78526026 ^ var125);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        != 628209648) {
                                                                                        break label669;
                                                                                    }

                                                                                    var125 = 1438169249 ^ var125;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var125
                                                                                            )
                                                                                            != 219931342) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new RuntimeException();
                                                                                    } catch (RuntimeException var122) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var125
                                                                                        )) {
                                                                                            case -2001440006:
                                                                                                var125 = m1246(
                                                                                                    var125, 828880445
                                                                                                );
                                                                                                break;
                                                                                            case 1894721568:
                                                                                                var125 = m1246(
                                                                                                    var125, 1852628326
                                                                                                );
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalAccessException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        != 59360019) {
                                                                                        break label742;
                                                                                    }

                                                                                    var125 ^= 432864377;
                                                                                } else {
                                                                                    label596:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var125
                                                                                        )) {
                                                                                            case 108098547:
                                                                                                var125 ^= 1390436357;
                                                                                            case 2007068342:
                                                                                                var117 = (short)(
                                                                                                    214533788 ^ var125
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    != 1716269272) {
                                                                                                    break label669;
                                                                                                }

                                                                                                var125 ^= 1970553344;
                                                                                                break label596;
                                                                                            case 781754327:
                                                                                                break;
                                                                                            case 998001558:
                                                                                            default:
                                                                                                break label673;
                                                                                        }
                                                                                    }
                                                                                }

                                                                                float var112 = var117;
                                                                                float var83 = var82 + var112;
                                                                                var21.f1455 = var83;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    != -840032037) {
                                                                                    break label672;
                                                                                }

                                                                                var125 = 875677826 ^ var125;
                                                                                LongJump var22 = this;
                                                                                float var23 = var22.f1455;
                                                                                float var84 = 90.0F;
                                                                                RotationUtils.Request var24 = RotationUtils.request(
                                                                                    var23, var84
                                                                                );
                                                                                LongJump var85 = this;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    != 1818256586) {
                                                                                    break label674;
                                                                                }

                                                                                var125 = 734310609 ^ var125;
                                                                                RotationUtils.Request var25 = var24.owner(var85);
                                                                                byte var86 = (byte)(1716042828 ^ var125);
                                                                                RotationUtils.Request var26 = var25.priority(
                                                                                    var86
                                                                                );
                                                                                float var87 = 180.0F;
                                                                                RotationUtils.Request var27 = var26.speed(var87);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    != 843440707) {
                                                                                    break label675;
                                                                                }

                                                                                var125 = 2117976165 ^ var125;
                                                                                RotationUtils.Rotation var28 = RotationUtils.submit(var27);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == -1012145816) {
                                                                                    var125 = 771606921 ^ var125;
                                                                                    LongJump var29 = this;
                                                                                    int var30 = var29.m1221();
                                                                                    int var6 = var30;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        != -1404719839) {
                                                                                        break label668;
                                                                                    }

                                                                                    var125 ^= 429724097;
                                                                                    int var31 = var6;
                                                                                    byte var88 = (byte)(
                                                                                        -739615846 ^ var125
                                                                                    );
                                                                                    if (var31 != var88) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != 1621959465) {
                                                                                            break label741;
                                                                                        }

                                                                                        var125 = 1783304478 ^ var125;
                                                                                        Minecraft var32 = mc;
                                                                                        EntityPlayerSP var33 = var32.thePlayer;
                                                                                        byte var34 = (byte)((var33.onGround) ? 1 : 0);
                                                                                        if (var34
                                                                                            != (1180611963 ^ var125)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                != 854961114) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != 854961114
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != (
                                                                                                            955803478
                                                                                                                ^ var125
                                                                                                        )
                                                                                                );

                                                                                                int var150 = 1486680470
                                                                                                    ^ var125;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var125 = 2094326301
                                                                                                ^ var125;
                                                                                            LongJump var35 = this;
                                                                                            int var36 = var35.f1452;
                                                                                            byte var89 = (byte)(
                                                                                                982144867 ^ var125
                                                                                            );
                                                                                            if (var36 <= var89) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    != -732775631) {
                                                                                                    break label668;
                                                                                                }

                                                                                                var125 ^= 276576028;
                                                                                                LongJump var37 = this;
                                                                                                byte var38 = (byte)((var37.f1449) ? 1 : 0);
                                                                                                if (var38
                                                                                                    == (
                                                                                                        720789626
                                                                                                            ^ var125
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != 1471349713) {
                                                                                                        break label668;
                                                                                                    }

                                                                                                    var125 ^= 437464732;
                                                                                                    LongJump var39 = this;
                                                                                                    int var40 = var39.f1452;
                                                                                                    byte var90 = (byte)(
                                                                                                        820334311
                                                                                                            ^ var125
                                                                                                    );
                                                                                                    if (var40 == var90) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != -2027260111
                                                                                                            )
                                                                                                         {
                                                                                                            break label677;
                                                                                                        }

                                                                                                        var125 = 1678221769
                                                                                                            ^ var125;
                                                                                                        LongJump var41 = this;
                                                                                                        Minecraft var91 = mc;
                                                                                                        EntityPlayerSP var92 = var91.thePlayer;
                                                                                                        InventoryPlayer var93 = var92.inventory;
                                                                                                        int var94 = var93.currentItem;
                                                                                                        var41.f1453 = var94;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != -1491633798
                                                                                                            )
                                                                                                         {
                                                                                                            break label671;
                                                                                                        }

                                                                                                        var125 = 281513241
                                                                                                            ^ var125;
                                                                                                        LongJump var42 = this;
                                                                                                        int var95 = var6;
                                                                                                        byte var113 = (byte)(
                                                                                                            1143300618
                                                                                                                ^ var125
                                                                                                        );
                                                                                                        SlotSelector.Lease var43 = SlotSelector.selectVisible(
                                                                                                            var42,
                                                                                                            var95,
                                                                                                            var113
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != 556470706
                                                                                                            )
                                                                                                         {
                                                                                                            break label739;
                                                                                                        }

                                                                                                        var125 ^= 1079259165;
                                                                                                    } else {
                                                                                                        label561:
                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var125
                                                                                                            )) {
                                                                                                                case 247232568:
                                                                                                                    var125 ^= 882121933;
                                                                                                                    break label561;
                                                                                                                case 1236350044:
                                                                                                                default:
                                                                                                                    break label739;
                                                                                                                case 1334205016:
                                                                                                                    break;
                                                                                                                case 1521681715:
                                                                                                                    break label561;
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    LongJump var44 = this;
                                                                                                    int var45 = var44.f1452;
                                                                                                    byte var96 = (byte)(
                                                                                                        74535465
                                                                                                            ^ var125
                                                                                                    );
                                                                                                    if (var45 == var96) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != 596283736
                                                                                                            )
                                                                                                         {
                                                                                                            break label673;
                                                                                                        }

                                                                                                        var125 ^= 2064529374;
                                                                                                        LongJump var46 = this;
                                                                                                        ModeSetting var47 = var46.f1440;
                                                                                                        String var97 = osgasowlhn(
                                                                                                            m1237(),
                                                                                                            m1228(),
                                                                                                            var125
                                                                                                        );
                                                                                                        byte var48 = (byte)((var47.is(
                                                                                                            var97
                                                                                                        )) ? 1 : 0);


                                                                                                        if (var48
                                                                                                            == (
                                                                                                                2139055605
                                                                                                                    ^ var125
                                                                                                            )) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var125
                                                                                                                )
                                                                                                                != -67424341
                                                                                                                )
                                                                                                             {
                                                                                                                break label677;
                                                                                                            }

                                                                                                            var125 = 900048624
                                                                                                                ^ var125;
                                                                                                            LongJump var49 = this;
                                                                                                            byte var98 = (byte)(
                                                                                                                1255850756
                                                                                                                    ^ var125
                                                                                                            );
                                                                                                            var49.f1451 = (var98 != 0);
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var125
                                                                                                                )
                                                                                                                != 1456871466
                                                                                                                )
                                                                                                             {
                                                                                                                break label685;
                                                                                                            }

                                                                                                            var125 = 1684823969
                                                                                                                ^ var125;
                                                                                                        } else {
                                                                                                            var125 = 1372191057
                                                                                                                ^ var125;
                                                                                                        }

                                                                                                        C0APacketAnimation var50 = new C0APacketAnimation();
                                                                                                        PacketUtils.sendPacket(
                                                                                                            var50
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != 1974789409
                                                                                                            )
                                                                                                         {
                                                                                                            break label674;
                                                                                                        }

                                                                                                        var125 = 1912142673
                                                                                                            ^ var125;
                                                                                                        Minecraft var114 = mc;
                                                                                                        EntityPlayerSP var115 = var114.thePlayer;
                                                                                                        ItemStack var116 = var115.getHeldItem();
                                                                                                        C08PacketPlayerBlockPlacement var51 = new C08PacketPlayerBlockPlacement(
                                                                                                            var116
                                                                                                        );
                                                                                                        PacketUtils.sendPacket(
                                                                                                            var51
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != -93110358
                                                                                                            )
                                                                                                         {
                                                                                                            break label681;
                                                                                                        }

                                                                                                        var125 = 62493186
                                                                                                            ^ var125;
                                                                                                        LongJump var52 = this;
                                                                                                        byte var99 = (byte)(
                                                                                                            1559754230
                                                                                                                ^ var125
                                                                                                        );
                                                                                                        var52.f1450 = (var99 != 0);
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != -406868038
                                                                                                            )
                                                                                                         {
                                                                                                            break label673;
                                                                                                        }

                                                                                                        var125 = 1426768244
                                                                                                            ^ var125;
                                                                                                    } else {
                                                                                                        var125 = m1246(
                                                                                                            var125,
                                                                                                            227305128
                                                                                                        );
                                                                                                    }

                                                                                                    LongJump var53 = this;
                                                                                                    int var54 = var53.f1452;
                                                                                                    byte var100 = (byte)(
                                                                                                        167588998
                                                                                                            ^ var125
                                                                                                    );
                                                                                                    if (var54 == var100
                                                                                                        )
                                                                                                     {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != 1340711960
                                                                                                            )
                                                                                                         {
                                                                                                            do {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var125
                                                                                                                        )
                                                                                                                        != 1340711960
                                                                                                                ) {
                                                                                                                }
                                                                                                            } while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var125
                                                                                                                    )
                                                                                                                    != (
                                                                                                                        934857589
                                                                                                                            ^ var125
                                                                                                                    )
                                                                                                            );

                                                                                                            int var146 = 23869851
                                                                                                                ^ var125;
                                                                                                            throw new IOException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }

                                                                                                        var125 = 436409122
                                                                                                            ^ var125;
                                                                                                        LongJump var55 = this;
                                                                                                        int var56 = var55.f1453;
                                                                                                        byte var101 = (byte)(
                                                                                                            -335423394
                                                                                                                ^ var125
                                                                                                        );
                                                                                                        if (var56
                                                                                                            != var101) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var125
                                                                                                                )
                                                                                                                != -1611580152
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var125
                                                                                                                            )
                                                                                                                            != -1611580152
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var125
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            1860827394
                                                                                                                                ^ var125
                                                                                                                        )
                                                                                                                );

                                                                                                                int var145 = 1773439664
                                                                                                                    ^ var125;
                                                                                                                throw new RuntimeException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }

                                                                                                            var125 = 715241415
                                                                                                                ^ var125;
                                                                                                            LongJump var57 = this;
                                                                                                            SlotSelector.release(
                                                                                                                var57
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var125
                                                                                                                )
                                                                                                                != -889421007
                                                                                                                )
                                                                                                             {
                                                                                                                break label739;
                                                                                                            }

                                                                                                            var125 ^= 1943016952;
                                                                                                        } else {
                                                                                                            var125 = 1500619327
                                                                                                                ^ var125;
                                                                                                        }
                                                                                                    } else {
                                                                                                        var125 = m1246(
                                                                                                            var125,
                                                                                                            1131589917
                                                                                                        );
                                                                                                    }
                                                                                                } else {
                                                                                                    label627:
                                                                                                    while (true) {
                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var125
                                                                                                        )) {
                                                                                                            case 54358042:
                                                                                                                var125 ^= 1618601444;
                                                                                                            case 122062130:
                                                                                                                break label627;
                                                                                                            case 1675349757:
                                                                                                                break;
                                                                                                            case 2090129947:
                                                                                                            default:
                                                                                                                break label740;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                label637:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var125
                                                                                                    )) {
                                                                                                        case 23868383:
                                                                                                            var125 ^= 1879429880;
                                                                                                            break label637;
                                                                                                        case 1243256866:
                                                                                                            break;
                                                                                                        case 1266919743:
                                                                                                            break label637;
                                                                                                        case 1536487232:
                                                                                                        default:
                                                                                                            break label741;
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            LongJump var58 = this;
                                                                                            int var59 = var58.f1452;
                                                                                            byte var102 = (byte)(
                                                                                                1250919828 ^ var125
                                                                                            );
                                                                                            if (var59 == var102) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    != 1417424114) {
                                                                                                    break label747;
                                                                                                }

                                                                                                var125 = 2090956738
                                                                                                    ^ var125;
                                                                                                LongJump var60 = this;
                                                                                                byte var61 = (byte)((var60.f1449) ? 1 : 0);
                                                                                                if (var61
                                                                                                    == (
                                                                                                        909046364
                                                                                                            ^ var125
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != -1317563679) {
                                                                                                        break label681;
                                                                                                    }

                                                                                                    var125 = 1720408450
                                                                                                        ^ var125;
                                                                                                    byte var62 = (byte)(
                                                                                                        1353034719
                                                                                                            ^ var125
                                                                                                    );
                                                                                                    String var103 = osgasowlhn(
                                                                                                        m1238(),
                                                                                                        m1228(),
                                                                                                        var125
                                                                                                    );
                                                                                                    ChatUtil.print(
                                                                                                        (var62 != 0),
                                                                                                        var103
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != -2060624142) {
                                                                                                        break label682;
                                                                                                    }

                                                                                                    var125 ^= 107564466;
                                                                                                    LongJump var63 = this;
                                                                                                    var63.toggleSilent();
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != -1234750622) {
                                                                                                        break label677;
                                                                                                    }

                                                                                                    var125 ^= 453937850;
                                                                                                } else {
                                                                                                    var125 = 2079104650
                                                                                                        ^ var125;
                                                                                                }
                                                                                            } else {
                                                                                                label611:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var125
                                                                                                    )) {
                                                                                                        case 7755885:
                                                                                                            var125 ^= 122546504;
                                                                                                        case 872601369:
                                                                                                            break label611;
                                                                                                        case 1106589135:
                                                                                                        default:
                                                                                                            break label675;
                                                                                                        case 1626984685:
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            var125 = 194828717 ^ var125;
                                                                                        }
                                                                                    } else {
                                                                                        label605:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var125
                                                                                            )) {
                                                                                                case 90817174:
                                                                                                    var125 ^= 1641531571;
                                                                                                    break label605;
                                                                                                case 1215952532:
                                                                                                    break;
                                                                                                case 1722582441:
                                                                                                default:
                                                                                                    break label742;
                                                                                                case 2088105250:
                                                                                                    break label605;
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    LongJump var64 = this;
                                                                                    int var65 = var64.f1452;
                                                                                    byte var104 = (byte)(
                                                                                        1304587484 ^ var125
                                                                                    );
                                                                                    if (var65 > var104) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            != 1846765234) {
                                                                                            break label670;
                                                                                        }

                                                                                        var125 ^= 1044487831;
                                                                                        Minecraft var66 = mc;
                                                                                        EntityPlayerSP var67 = var66.thePlayer;
                                                                                        byte var68 = (byte)((var67.onGround) ? 1 : 0);
                                                                                        if (var68
                                                                                            != (1938027073 ^ var125)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                != -1675652597) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var125
                                                                                                            )
                                                                                                            != -1675652597
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var125
                                                                                                        )
                                                                                                        != (
                                                                                                            381767126
                                                                                                                ^ var125
                                                                                                        )
                                                                                                );

                                                                                                int var156 = 2127990983
                                                                                                    ^ var125;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var125 ^= 1253571728;
                                                                                            LongJump var69 = this;
                                                                                            var69.toggleSilent();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                != -912230775) {
                                                                                                break label677;
                                                                                            }

                                                                                            var125 ^= 1165413467;
                                                                                        } else {
                                                                                            label530:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var125
                                                                                                )) {
                                                                                                    case 265279198:
                                                                                                        var125 ^= 264319179;
                                                                                                        break label530;
                                                                                                    case 691438760:
                                                                                                    default:
                                                                                                        break label747;
                                                                                                    case 980517643:
                                                                                                        break label530;
                                                                                                    case 1867674345:
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        var125 ^= 830516828;
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == -501869485) {
                                                                                        label520:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var125
                                                                                            )) {
                                                                                                case 12657833:
                                                                                                    var125 ^= 1281021514;
                                                                                                    break label520;
                                                                                                case 292693785:
                                                                                                    break;
                                                                                                case 806030977:
                                                                                                    break label520;
                                                                                                case 1301228390:
                                                                                                default:
                                                                                                    break label677;
                                                                                            }
                                                                                        }

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var125
                                                                                                )
                                                                                                != 221157420) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var121) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var125
                                                                                            )) {
                                                                                                case -2134858239:
                                                                                                    var125 ^= 679700926;
                                                                                                    break;
                                                                                                case -1513071830:
                                                                                                    var125 ^= 1277261339;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new RuntimeException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == -992220176) {
                                                                                            var125 = 1681964760
                                                                                                ^ var125;
                                                                                            return;
                                                                                        }
                                                                                        break label740;
                                                                                    }
                                                                                    break label670;
                                                                                }
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        != -1012145816
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == (722116846 ^ var125)) {
                                                                                    int var137 = 151234632 ^ var125;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == -1981126934
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == (2036943506 ^ var125)) {
                                                                                        var137 = 2141831383 ^ var125;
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
                                                                                        var125
                                                                                    )
                                                                                    != -1404719839
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var125
                                                                                )
                                                                                == (593766618 ^ var125)) {
                                                                                int var173 = 19809620 ^ var125;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == 211384018
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == (207835509 ^ var125)) {
                                                                                    var173 = 58804075 ^ var125;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == -732775631
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var125
                                                                                            )
                                                                                            == (1313105839 ^ var125)) {
                                                                                        var173 = 131076770 ^ var125;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                == -1556589120
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var125
                                                                                                )
                                                                                                == (1482166292 ^ var125)
                                                                                            )
                                                                                         {
                                                                                            var173 = 717004314 ^ var125;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    == 1471349713
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var125
                                                                                                    )
                                                                                                    == (
                                                                                                        1401989357
                                                                                                            ^ var125
                                                                                                    )) {
                                                                                                var173 = 1156595984
                                                                                                    ^ var125;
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

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                                != 628209648
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                            == (1517812145 ^ var125)) {
                                                                            int var181 = 1358390878 ^ var125;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == 1716269272
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == (749480901 ^ var125)) {
                                                                                var181 = 142789163 ^ var125;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == -421651149
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var125
                                                                                        )
                                                                                        == (887377856 ^ var125)) {
                                                                                    var181 = 1758216304 ^ var125;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                            != 1846765234
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        == (329626922 ^ var125)) {
                                                                        int var178 = 704893711 ^ var125;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                                == 2003729291
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                                == (523434153 ^ var125)) {
                                                                            var178 = 1570491953 ^ var125;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == -501869485
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var125
                                                                                    )
                                                                                    == (238224573 ^ var125)) {
                                                                                var178 = 1731765954 ^ var125;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        != -1491633798
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                    == (1552284027 ^ var125)) {
                                                                    int var171 = 967725392 ^ var125;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                            == -49361670
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                            == (723713123 ^ var125)) {
                                                                        var171 = 1121557367 ^ var125;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                    != -1691604912
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                == (877403551 ^ var125)) {
                                                                int var169 = 984974187 ^ var125;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        == -840032037
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        == (1446653964 ^ var125)) {
                                                                    var169 = 1727547705 ^ var125;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 596283736) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                            == (1511589327 ^ var125)) {
                                                            int var141 = 1598256347 ^ var125;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -406868038
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                    == (763197220 ^ var125)) {
                                                                var141 = 1522481113 ^ var125;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 1818256586) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                        == (849423796 ^ var125)) {
                                                        int var167 = 206538856 ^ var125;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == 1974789409
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                == (427915794 ^ var125)) {
                                                            var167 = 1229138454 ^ var125;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 843440707) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != (610586761 ^ var125));

                                            int var166 = 609597190 ^ var125;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 59360019) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (140739159 ^ var125)) {
                                                int var154 = 1116418232 ^ var125;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == 1894721568
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                        == (1982250417 ^ var125)) {
                                                    var154 = 186057823 ^ var125;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != -246468366) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1628802517 ^ var125)) {
                                            int var158 = 1736547394 ^ var125;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -2027260111
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1848180833 ^ var125)) {
                                                var158 = 1176929920 ^ var125;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -2001440006
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                        == (1750741247 ^ var125)) {
                                                    var158 = 1114061805 ^ var125;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -1234750622
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                            == (1685494845 ^ var125)) {
                                                        var158 = 607827148 ^ var125;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -67424341
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                == (1529147325 ^ var125)) {
                                                            var158 = 675221396 ^ var125;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -912230775
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                    == (1060102200 ^ var125)) {
                                                                var158 = 530014142 ^ var125;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        == 1337809890
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125)
                                                                        == (1058293885 ^ var125)) {
                                                                    var158 = 932928750 ^ var125;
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

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 1417424114) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != (498369527 ^ var125));

                                int var157 = 59456069 ^ var125;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 1621959465) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1663924151 ^ var125)) {
                                    int var151 = 1583340839 ^ var125;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -1513071830
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (881866117 ^ var125)) {
                                        var151 = 1975084472 ^ var125;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == 736590113
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1090436676 ^ var125)) {
                                            var151 = 665528580 ^ var125;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != -93110358) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (510530784 ^ var125)) {
                                int var148 = 591779421 ^ var125;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == -1317563679
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (198246916 ^ var125)) {
                                    var148 = 1906043751 ^ var125;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != -2060624142) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != (902848075 ^ var125));

                    int var147 = 1776476587 ^ var125;
                    throw new IllegalAccessException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != -992220176) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != (1126576744 ^ var125));

                int var165 = 1829273236 ^ var125;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != -889421007) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (175906141 ^ var125)) {
                    int var143 = 221026935 ^ var125;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == 556470706
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1972570186 ^ var125)) {
                        var143 = 695212957 ^ var125;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) != 1290175200) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (1313293062 ^ var125)) {
                int var139 = 1728237650 ^ var125;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == 1456871466
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var125) == (441358258 ^ var125)) {
                    var139 = 2021016508 ^ var125;
                    throw new IOException("double");
                }
            }
        }
    }


    public void onMoveInputEvent(MoveInputEvent par0) {
        int var19;
        label92: {
            var19 = 139448521 ^ 1292970196 ^ 705372952;
            label84:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2058278955) {
                var19 = 417780045 ^ var19;
                LongJump var2 = this;
                ModeSetting var4 = var2.f1439;
                String var3 = osgasowlhn(m1239(), m1228(), var19);
                byte var5 = (byte)((var4.is(var3)) ? 1 : 0);
                if (var5 == (2008222280 ^ var19)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1114090941) {
                        var19 = 1404917731 ^ var19;
                        return;
                    }
                    break label92;
                }

                var19 = m1246(var19, 1481583306);
                byte var6 = PlayerBinding.isForwardPressed();
                if (var6 != (805052546 ^ var19)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2145453073) {
                        break label84;
                    }

                    var19 = 1824851931 ^ var19;
                    LongJump var7 = this;
                    float var8 = var7.f1455;
                    PlayerBinding.fixStrafe(var8);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 432618186) {
                        break label92;
                    }

                    var19 = 939043982 ^ var19;
                } else {
                    var19 = 1530768213 ^ var19;
                }

                LongJump var9 = this;
                int var10 = var9.f1452;
                byte var14 = (byte)(1958841298 ^ var19);
                if (var10 != var14) {
                    var19 = 1981706855 ^ var19;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1509138757) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1509138757) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (503719516 ^ var19));

                    int var26 = 1184492567 ^ var19;
                    throw new RuntimeException("double");
                }

                var19 = 882771027 ^ var19;
                Minecraft var11 = mc;
                EntityPlayerSP var12 = var11.thePlayer;
                MovementInput var13 = var12.movementInput;
                byte var15 = (byte)(1080004485 ^ var19);
                var13.jump = (var15 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 50101282) {
                    var19 = 1115715124 ^ var19;
                    return;
                }
                break label92;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2145453073) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (757544878 ^ var19)) {
                    int var10000 = 1348471270 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2058278955
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1854395802 ^ var19)) {
                        var10000 = 332186626 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 385863040
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (874567851 ^ var19)) {
                            var10000 = 1411409547 ^ var19;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 432618186) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1770862291 ^ var19)) {
                int var27 = 1029519527 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1114090941
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (943353096 ^ var19)) {
                    var27 = 1467109189 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 50101282
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (315740822 ^ var19)) {
                        var27 = 325123538 ^ var19;
                        throw new IOException("double");
                    }
                }
            }
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var35;
        label221: {
            label230: {
                var35 = 115762049 ^ 676583835 ^ 705372952;
                label199:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 636798992) {
                    var35 = 472227343 ^ var35;
                    LongJump var2 = this;
                    ModeSetting var5 = var2.f1439;
                    String var3 = osgasowlhn(m1241(), m1228(), var35);
                    byte var6 = (byte)((var5.is(var3)) ? 1 : 0);
                    if (var6 == (412813069 ^ var35)) {
                        var35 = 1680887668 ^ var35;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -992462744) {
                        break label230;
                    }

                    var35 = 924954493 ^ var35;
                    ReceivePacketEvent var7 = par0;
                    byte var8 = (byte)((var7.isCancelled()) ? 1 : 0);
                    if (var8 != (800761968 ^ var35)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2111128449) {
                            var35 = 1393680393 ^ var35;
                            return;
                        }
                        break label221;
                    }

                    var35 = m1246(var35, 1439339978);
                    ReceivePacketEvent var9 = par0;
                    Packet var10 = var9.getPacket();
                    Packet var4 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -746459693) {
                        break label221;
                    }

                    var35 = 31308022 ^ var35;
                    Packet var11 = var4;
                    byte var12 = (byte)((var11 instanceof S12PacketEntityVelocity) ? 1 : 0);
                    if (var12 != (2074969420 ^ var35)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -580113821) {
                            break label230;
                        }

                        var35 = 169916391 ^ var35;
                        LongJump var13 = this;
                        byte var14 = (byte)((var13.f1450) ? 1 : 0);
                        if (var14 != (1905078955 ^ var35)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1939237541) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1939237541) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (170403085 ^ var35));

                                int var49 = 838567257 ^ var35;
                                throw new IOException("double");
                            }

                            var35 = 1298916394 ^ var35;
                            LongJump var15 = this;
                            byte var26 = (byte)(1021761152 ^ var35);
                            var15.f1449 = (var26 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -415845367) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -415845367) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1189303845 ^ var35));

                                int var48 = 1344408092 ^ var35;
                                throw new RuntimeException("double");
                            }

                            var35 = 1262439157 ^ var35;
                            LongJump var16 = this;
                            byte var27 = (byte)(2010750068 ^ var35);
                            var16.f1450 = (var27 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1093868637) {
                                break label199;
                            }

                            var35 = 1605133951 ^ var35;
                            LongJump var17 = this;
                            ModeSetting var18 = var17.f1440;
                            String var28 = osgasowlhn(m1240(), m1228(), var35);
                            byte var19 = (byte)((var18.is(var28)) ? 1 : 0);
                            if (var19 == (678820363 ^ var35)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1135595609) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1135595609) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (32057809 ^ var35));

                                    int var44 = 1328009370 ^ var35;
                                    throw new IOException("double");
                                }

                                var35 = 94621984 ^ var35;
                                LongJump var20 = this;
                                byte var29 = (byte)(769010474 ^ var35);
                                var20.f1451 = (var29 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1857116505) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1857116505) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (819240368 ^ var35));

                                    int var10000 = 2132391695 ^ var35;
                                    throw new IllegalAccessException("double");
                                }

                                label207:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                        case 107100647:
                                            break;
                                        case 147775093:
                                            var35 ^= 412852993;
                                        case 236265793:
                                            break label207;
                                        case 842243527:
                                        default:
                                            break label199;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 122028700) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var33) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                        case -1435745967:
                                            var35 = 1444607114 ^ var35;
                                            break;
                                        case 48992712:
                                            var35 = 1661603481 ^ var35;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 448521475) {
                                    break label221;
                                }

                                var35 = 1133766380 ^ var35;
                            } else {
                                var35 = 1798710017 ^ var35;
                                double var24 = 1.8;
                                MovementUtils.strafe(var24);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 438224978) {
                                    break label199;
                                }

                                var35 = 1669808966 ^ var35;
                            }
                        } else {
                            var35 = 1363781863 ^ var35;
                        }
                    } else {
                        var35 = 1533615872 ^ var35;
                    }

                    LongJump var21 = this;
                    byte var22 = (byte)((var21.f1451) ? 1 : 0);
                    if (var22 == (549755468 ^ var35)) {
                        var35 = 1570511579 ^ var35;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 103076449) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1435745967) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1970992021 ^ var35)) {
                                int var50 = 519339045 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 103076449
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (571854843 ^ var35)) {
                                    var50 = 480754560 ^ var35;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var35 = 18044510 ^ var35;
                    LongJump var23 = this;
                    var23.m1224();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 247357585) {
                        var35 = 1552895109 ^ var35;
                        return;
                    }
                    break label221;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 438224978) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (499748857 ^ var35)) {
                        int var45 = 595647619 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1093868637
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1192275631 ^ var35)) {
                            var45 = 341393805 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 636798992
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1578472846 ^ var35)) {
                                var45 = 691627860 ^ var35;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -580113821) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1152333761 ^ var35)) {
                    int var58 = 828444110 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -992462744
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (615109166 ^ var35)) {
                        var58 = 636515061 ^ var35;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 448521475) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1326262255 ^ var35)) {
                int var52 = 724128016 ^ var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -746459693
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1319780413 ^ var35)) {
                    var52 = 182243396 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2111128449
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (508189098 ^ var35)) {
                        var52 = 2127401046 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -447069237
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1936615624 ^ var35)) {
                            var52 = 324172782 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 247357585
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1449446684 ^ var35)) {
                                var52 = 1592297174 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -356252485
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (196598727 ^ var35)) {
                                    var52 = 2061173159 ^ var35;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    public void onMoveEvent(SmoothVector3f par0) {
        int var15 = 376983552 ^ 880758683 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1080157208) {
            var15 ^= 1862672502;
            LongJump var2 = this;
            byte var4 = (byte)((var2.f1447) ? 1 : 0);
            if (var4 != (1728716021 ^ var15)) {
                var15 = m1246(var15, 1913186723);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 944826283) {
                var15 ^= 70687123;
                LongJump var5 = this;
                ModeSetting var6 = var5.f1439;
                String var3 = osgasowlhn(m1242(), m1228(), var15);
                byte var7 = (byte)((var6.is(var3)) ? 1 : 0);
                if (var7 == (1664910694 ^ var15)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                            case 4530505:
                                var15 = 1983803440 ^ var15;
                                return;
                            case 594773907:
                                return;
                            case 823492247:
                                break;
                            case 1606972847:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1474843984) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (962381902 ^ var15));

                                int var23 = 2135777202 ^ var15;
                                throw new IOException("double");
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 434383667) {
                    var15 ^= 501136222;
                    SmoothVector3f var8 = par0;
                    double var10 = 0.0;
                    var8.setX(var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -149818941) {
                        var15 ^= 2013323083;
                        SmoothVector3f var9 = par0;
                        double var12 = 0.0;
                        var9.setZ(var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 924257176) {
                            var15 = 333452325 ^ var15;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 924257176) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (573164456 ^ var15)) {
                int var10000 = 921675257 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 434383667
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1750647523 ^ var15)) {
                    var10000 = 565573490 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1080157208
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (303243016 ^ var15)) {
                        var10000 = 402174875 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -149818941
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (91200967 ^ var15)) {
                            var10000 = 252682561 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 944826283
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1674635390 ^ var15)) {
                                var10000 = 2004044531 ^ var15;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    public int getBowSlot() {
        int var19;
        label159: {
            label158: {
                label167: {
                    var19 = 696113037 ^ 1866035145 ^ 705372952;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1652349667) {
                        var19 ^= 745782324;
                        byte var1 = (byte)(1077684072 ^ var19);
                        int var3 = var1;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 31537986) {
                            break label167;
                        }

                        var19 ^= 1098852180;

                        label155:
                        while (true) {
                            int var5 = var3;
                            byte var2 = (byte)(21168181 ^ var19);
                            if (var5 >= var2) {
                                var19 = m1246(var19, 619540176);
                                return (byte)(-632188653 ^ var19);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 169345504) {
                                break;
                            }

                            var19 = 1149191129 ^ var19;
                            Minecraft var6 = mc;
                            EntityPlayerSP var7 = var6.thePlayer;
                            InventoryPlayer var8 = var7.inventory;
                            int var15 = var3;
                            ItemStack var9 = var8.getStackInSlot(var15);
                            ItemStack var4 = var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 702684970) {
                                break label158;
                            }

                            var19 = 162525404 ^ var19;
                            ItemStack var10 = var4;
                            if (var10 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1688050122) {
                                    break;
                                }

                                var19 = 941096710 ^ var19;
                                ItemStack var11 = var4;
                                Item var12 = var11.getItem();
                                ItemBow var16 = Items.bow;
                                if (var12 == var16) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1541250565) {
                                        var19 = 964678104 ^ var19;
                                        return var3;
                                    }
                                    break label158;
                                }

                                var19 = 160752519 ^ var19;
                            } else {
                                label127:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                        case 73295789:
                                            var19 ^= 830676097;
                                        case 358267110:
                                            break label127;
                                        case 389521850:
                                        default:
                                            break label159;
                                        case 1460539247:
                                    }
                                }
                            }

                            var3 += 2098245561 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -393904701) {
                                break label167;
                            }

                            var19 = m1246(var19, 1030218580);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19) != 216491390) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var20) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                    case -1999753047:
                                        var19 = m1246(var19, 1784268092);
                                        break;
                                    case 62547810:
                                        var19 = 456609733 ^ var19;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -637527734) {
                                    break label159;
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                        case 13393247:
                                            var19 ^= 1510146837;
                                        case 908178742:
                                            continue label155;
                                        case 1068255044:
                                        default:
                                            break label155;
                                        case 1316328894:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1652349667) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (728013735 ^ var19)) {
                            int var31 = 414659262 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 169345504
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1730164873 ^ var19)) {
                                var31 = 1210954585 ^ var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1688050122
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (355303000 ^ var19)) {
                                    var31 = 1298050946 ^ var19;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -393904701) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2119173305 ^ var19)) {
                        int var34 = 341440684 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 31537986
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1444371182 ^ var19)) {
                            var34 = 1036133389 ^ var19;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1541250565) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (881481968 ^ var19)) {
                    int var28 = 1465679923 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 702684970
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1428917062 ^ var19)) {
                        var28 = 1607995910 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1876750138
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (181004061 ^ var19)) {
                            var28 = 1325603547 ^ var19;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 62547810) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1119797538 ^ var19)) {
                int var10000 = 1390410219 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 762541921
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1468235801 ^ var19)) {
                    var10000 = 634309525 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -637527734
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (601815598 ^ var19)) {
                        var10000 = 47727347 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1999753047
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1247080050 ^ var19)) {
                            var10000 = 1120377192 ^ var19;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public int getItemCount(Item par0) {
        int var26 = 1427329729 ^ 1784801450 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1412641896) {
            var26 = 157364982 ^ var26;
            byte var2 = (byte)(471378821 ^ var26);
            int var4 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -523936728) {
                var26 ^= 1713358271;
                byte var7 = (byte)(2047307315 ^ var26);
                int var5 = var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -801410605) {
                    var26 = 2075015115 ^ var26;

                    while (true) {
                        int var8 = var5;
                        byte var3 = (byte)(27875804 ^ var26);
                        if (var8 >= var3) {
                            var26 = 1913304051 ^ var26;
                            return var4;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 223006600) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 223006600) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1999379447 ^ var26));

                            int var44 = 1427186446 ^ var26;
                            throw new IllegalAccessException("double");
                        }

                        var26 = 1795016383 ^ var26;
                        Minecraft var10 = mc;
                        EntityPlayerSP var11 = var10.thePlayer;
                        Container var12 = var11.inventoryContainer;
                        int var20 = var5;
                        Slot var13 = var12.getSlot(var20);
                        ItemStack var14 = var13.getStack();
                        ItemStack var6 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1520761459) {
                            break;
                        }

                        label146: {
                            var26 = 120946121 ^ var26;
                            ItemStack var15 = var6;
                            if (var15 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1661932603) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1661932603) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (678906453 ^ var26));

                                    int var38 = 431413541 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                var26 = 38494086 ^ var26;
                                ItemStack var16 = var6;
                                Item var17 = var16.getItem();
                                Item var21 = par0;
                                if (var17 == var21) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1901455371) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1901455371) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (2007186477 ^ var26));

                                        int var37 = 11270309 ^ var26;
                                        throw new RuntimeException("double");
                                    }

                                    var26 = 904620644 ^ var26;
                                    int var18 = var4;
                                    ItemStack var22 = var6;
                                    int var23 = var22.stackSize;
                                    int var19 = var18 + var23;
                                    var4 = var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -569459926) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -569459926) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1030912914 ^ var26));

                                        int var36 = 1432874742 ^ var26;
                                        throw new IllegalAccessException("double");
                                    }

                                    var26 = 2116931157 ^ var26;
                                } else {
                                    var26 = 1271309361 ^ var26;
                                }
                            } else {
                                label144:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                        case 33409668:
                                            var26 ^= 1234041783;
                                        case 60455473:
                                            break label144;
                                        case 242541667:
                                        default:
                                            break label146;
                                        case 1630076736:
                                    }
                                }
                            }

                            var5 += 636229937 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 794872193) {
                                var26 = m1246(var26, 730174407);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 200045399) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var27) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                        case 705642976:
                                            var26 = m1246(var26, 855502769);
                                            break;
                                        case 1934383032:
                                            var26 = 970296698 ^ var26;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1109377943) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1109377943) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1386147737 ^ var26));

                                        int var40 = 347064236 ^ var26;
                                        throw new IOException("double");
                                    }

                                    var26 = m1246(var26, 907370108);
                                    continue;
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 794872193) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (357201128 ^ var26));

                        int var39 = 335911315 ^ var26;
                        throw new IllegalAccessException("double");
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -801410605) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1851462868 ^ var26)) {
                    int var41 = 543661158 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -523936728
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1738443174 ^ var26)) {
                        var41 = 1259069957 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1520761459
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (403918399 ^ var26)) {
                            var41 = 1799150430 ^ var26;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1412641896) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1842205452 ^ var26));

            int var10000 = 920027533 ^ var26;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void onEnable() {
        int var67 = 440992914 ^ 362418298 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 784449409) {
            label332: {
                label373: {
                    label330: {
                        label329: {
                            label328: {
                                label327: {
                                    label326: {
                                        label347: {
                                            var67 = 1185062766 ^ var67;
                                            LongJump var1 = this;
                                            var1.m1224();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 466961651) {
                                                var67 = 1712876518 ^ var67;
                                                LongJump var4 = this;
                                                byte var2 = (byte)(90358648 ^ var67);
                                                var4.f1446 = var2;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 722869184) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1518650335) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                            == (1353663562 ^ var67)) {
                                                            int var108 = 2052193244 ^ var67;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 722869184
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == (1663196521 ^ var67)) {
                                                                var108 = 2058443091 ^ var67;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var67 = 2122486553 ^ var67;
                                                LongJump var5 = this;
                                                byte var36 = (byte)(2078298209 ^ var67);
                                                var5.f1442 = var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -553483509) {
                                                    break label347;
                                                }

                                                var67 = 374813475 ^ var67;
                                                LongJump var6 = this;
                                                byte var37 = (byte)(1840735042 ^ var67);
                                                var6.f1447 = (var37 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1840978451) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1840978451) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != (483283748 ^ var67)
                                                    );

                                                    int var105 = 1083789618 ^ var67;
                                                    throw new RuntimeException("double");
                                                }

                                                var67 = 48466162 ^ var67;
                                                LongJump var7 = this;
                                                TimerUtil var8 = var7.f1448;
                                                var8.reset();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 2057788803) {
                                                    var67 = 1080653964 ^ var67;
                                                    LongJump var9 = this;
                                                    double var38 = 1.4F;
                                                    var9.f1443 = var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 2045549025) {
                                                        break label326;
                                                    }

                                                    var67 = 428819248 ^ var67;
                                                    LongJump var10 = this;
                                                    byte var40 = (byte)(917688332 ^ var67);
                                                    var10.f1449 = (var40 != 0);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1248427935) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1248427935
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                != (1462485053 ^ var67)
                                                        );

                                                        int var102 = 331706161 ^ var67;
                                                        throw new IOException("double");
                                                    }

                                                    var67 = 1896098738 ^ var67;
                                                    LongJump var11 = this;
                                                    byte var41 = (byte)(1203174334 ^ var67);
                                                    var11.f1450 = (var41 != 0);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1035460082) {
                                                        break label327;
                                                    }

                                                    var67 ^= 260086423;
                                                    LongJump var12 = this;
                                                    byte var42 = (byte)(1211523369 ^ var67);
                                                    var12.f1451 = (var42 != 0);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1102252362) {
                                                        break label327;
                                                    }

                                                    var67 = 774943688 ^ var67;
                                                    LongJump var13 = this;
                                                    byte var43 = (byte)(1711723233 ^ var67);
                                                    var13.f1452 = var43;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 808883979) {
                                                        break label328;
                                                    }

                                                    var67 = 637174427 ^ var67;
                                                    LongJump var14 = this;
                                                    byte var44 = (byte)(-1140609147 ^ var67);
                                                    var14.f1453 = var44;
                                                    label308:
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 534938578) {
                                                        var67 ^= 1395842500;
                                                        LongJump var15 = this;
                                                        Minecraft var45 = mc;
                                                        EntityPlayerSP var46 = var45.thePlayer;
                                                        double var47 = var46.posY;
                                                        int var49 = (int)var47;
                                                        var15.f1454 = var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -2039190032) {
                                                            break label329;
                                                        }

                                                        var67 = 1532259226 ^ var67;
                                                        LongJump var16 = this;
                                                        Minecraft var50 = mc;
                                                        EntityPlayerSP var51 = var50.thePlayer;
                                                        float var52 = var51.rotationYaw;
                                                        var16.f1455 = var52;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1557606690) {
                                                            break label326;
                                                        }

                                                        var67 = 1976403538 ^ var67;
                                                        LongJump var17 = this;
                                                        ModeSetting var18 = var17.f1439;
                                                        String var53 = osgasowlhn(m1244(), m1228(), var67);
                                                        byte var19 = (byte)((var18.is(var53)) ? 1 : 0);
                                                        if (var19 != (1045913718 ^ var67)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -222624847) {
                                                                break label332;
                                                            }

                                                            var67 = 786904604 ^ var67;
                                                            LongJump var20 = this;
                                                            int var21 = var20.m1221();
                                                            byte var54 = (byte)(-279991915 ^ var67);
                                                            if (var21 == var54) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == -2055031984) {
                                                                    var67 = 1514626668 ^ var67;
                                                                    byte var22 = (byte)(1257703431 ^ var67);
                                                                    String var55 = osgasowlhn(m1245(), m1228(), var67);
                                                                    ChatUtil.print((var22 != 0), var55);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == 1471692850) {
                                                                        var67 = 675164353 ^ var67;
                                                                        LongJump var23 = this;
                                                                        var23.toggleSilent();
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            == 373933627) {
                                                                            var67 = 1449549635 ^ var67;
                                                                            return;
                                                                        }

                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                    != 373933627
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != (751815475 ^ var67)
                                                                        );

                                                                        int var85 = 1063561924 ^ var67;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != 1471692850
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != (1797716285 ^ var67)
                                                                    );

                                                                    int var84 = 1662865377 ^ var67;
                                                                    throw new IOException("double");
                                                                }
                                                                break label347;
                                                            }

                                                            var67 = 2002842175 ^ var67;
                                                        } else {
                                                            label321:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                    case 147420339:
                                                                        var67 ^= 1502069795;
                                                                        break label321;
                                                                    case 852773979:
                                                                        break;
                                                                    case 1864878753:
                                                                    default:
                                                                        break label308;
                                                                    case 1885223493:
                                                                        break label321;
                                                                }
                                                            }
                                                        }

                                                        LongJump var24 = this;
                                                        ModeSetting var25 = var24.f1439;
                                                        String var56 = osgasowlhn(m1243(), m1228(), var67);
                                                        byte var26 = (byte)((var25.is(var56)) ? 1 : 0);
                                                        if (var26 != (1741726805 ^ var67)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1048912555) {
                                                                break label373;
                                                            }

                                                            var67 ^= 1415249514;
                                                            LongJump var27 = this;
                                                            Minecraft var57 = mc;
                                                            EntityPlayerSP var58 = var57.thePlayer;
                                                            InventoryPlayer var59 = var58.inventory;
                                                            int var60 = var59.currentItem;
                                                            var27.f1445 = var60;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1672293895
                                                                )
                                                             {
                                                                break label332;
                                                            }

                                                            var67 = 1157924111 ^ var67;
                                                            LongJump var28 = this;
                                                            float var61 = -89.2F;
                                                            float var3 = -89.99F;
                                                            float var62 = MathUtils.getRandomFloat(var61, var3);
                                                            var28.f1444 = var62;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1267271293
                                                                )
                                                             {
                                                                break label328;
                                                            }

                                                            var67 = 1265351581 ^ var67;
                                                            LongJump var29 = this;
                                                            int var30 = var29.getBowSlot();
                                                            byte var63 = (byte)(-1038443694 ^ var67);
                                                            if (var30 == var63) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == -282385047) {
                                                                    var67 = 3437808 ^ var67;
                                                                    LongJump var35 = this;
                                                                    var35.toggleSilent();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == -293043479) {
                                                                        var67 = 540276453 ^ var67;
                                                                        return;
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != -293043479
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != (1470695276 ^ var67)
                                                                    );

                                                                    int var90 = 535213792 ^ var67;
                                                                    throw new IllegalAccessException("double");
                                                                }

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != -282385047
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != (425515210 ^ var67)
                                                                );

                                                                int var89 = 677889810 ^ var67;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var67 = 1266906237 ^ var67;
                                                            LongJump var31 = this;
                                                            Item var64 = Items.arrow;
                                                            int var32 = var31.getItemCount(var64);
                                                            if (var32 == (1986400464 ^ var67)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == -1288665469) {
                                                                    var67 ^= 2004711838;
                                                                    LongJump var33 = this;
                                                                    var33.toggleSilent();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == 148589168) {
                                                                        var67 = 667619119 ^ var67;
                                                                        return;
                                                                    }
                                                                    break label373;
                                                                }
                                                                break label330;
                                                            }

                                                            var67 = m1246(var67, 940751939);
                                                        } else {
                                                            label286:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                    case 153377204:
                                                                        var67 ^= 698616006;
                                                                        break label286;
                                                                    case 367470104:
                                                                    default:
                                                                        break label330;
                                                                    case 1073568699:
                                                                        break label286;
                                                                    case 1163759101:
                                                                }
                                                            }
                                                        }

                                                        LongJump var34 = this;
                                                        var34.onEnable();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1940219034) {
                                                            var67 = 2062329491 ^ var67;
                                                            return;
                                                        }
                                                        break label329;
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 466961651) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (598084809 ^ var67)) {
                                                    int var86 = 518349413 ^ var67;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 534938578
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                            == (1266192481 ^ var67)) {
                                                        var86 = 1576378039 ^ var67;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 2057788803
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                == (852273462 ^ var67)) {
                                                            var86 = 601180848 ^ var67;
                                                            throw new RuntimeException();
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -553483509) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1281988203 ^ var67)) {
                                                int var106 = 994782967 ^ var67;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -2055031984
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1755199947 ^ var67)
                                                    )
                                                 {
                                                    var106 = 980003066 ^ var67;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 2045549025) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (666069582 ^ var67)) {
                                            int var103 = 384765017 ^ var67;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1557606690
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1795747469 ^ var67)) {
                                                var103 = 1239210785 ^ var67;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1102252362) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (637242685 ^ var67)) {
                                        int var100 = 214261361 ^ var67;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1035460082
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1974077346 ^ var67)) {
                                            var100 = 1470067436 ^ var67;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 808883979) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (2019252240 ^ var67)) {
                                    int var98 = 1594490149 ^ var67;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1267271293
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1359856804 ^ var67)) {
                                        var98 = 1448562587 ^ var67;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1940219034) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (2045615912 ^ var67)) {
                                int var96 = 147430773 ^ var67;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -2039190032
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (991871424 ^ var67)) {
                                    var96 = 108861260 ^ var67;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1288665469) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != (1666886231 ^ var67));

                    int var95 = 1460880084 ^ var67;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 148589168) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (559478694 ^ var67)) {
                        int var93 = 1013202172 ^ var67;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1048912555
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1569684782 ^ var67)) {
                            var93 = 1914682517 ^ var67;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -222624847) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1261770453 ^ var67)) {
                    int var91 = 1398280664 ^ var67;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1672293895
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (881014012 ^ var67)) {
                        var91 = 1353036479 ^ var67;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 784449409) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != (799485423 ^ var67));

            int var10000 = 1454126485 ^ var67;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public void onDisable() {
        int var23 = 994562931 ^ 212272345 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -278944368) {
            var23 ^= 781809493;
            LongJump var1 = this;
            SwordTrail.release(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1684791495) {
                var23 = 1661987602 ^ var23;
                LongJump var3 = this;
                SlotSelector.release(var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -2081732694) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -2081732694) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (356163306 ^ var23));

                    int var44 = 1659514036 ^ var23;
                    throw new IllegalAccessException("double");
                }

                var23 = 134582045 ^ var23;
                LongJump var4 = this;
                var4.m1223();
                label138:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1010352318) {
                    var23 = 2104612850 ^ var23;
                    LongJump var5 = this;
                    PacketUtils.BlockHandle var6 = var5.f1456;
                    if (var6 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 675905745) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 675905745) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (731834123 ^ var23));

                            int var10000 = 2002072932 ^ var23;
                            throw new RuntimeException("double");
                        }

                        var23 = 830235121 ^ var23;
                        LongJump var7 = this;
                        PacketUtils.BlockHandle var8 = var7.f1456;
                        var8.release();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1549103272) {
                            break label138;
                        }

                        var23 = 1497574100 ^ var23;
                    } else {
                        var23 = 1748978469 ^ var23;
                    }

                    LongJump var9 = this;
                    Object var2 = null;
                    var9.f1456 = (PacketUtils.BlockHandle)var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1773394426) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1773394426) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1623177454 ^ var23));

                        int var43 = 245879268 ^ var23;
                        throw new IOException("double");
                    }

                    var23 = 1169919085 ^ var23;
                    LongJump var10 = this;
                    byte var16 = (byte)(143521618 ^ var23);
                    var10.f1449 = (var16 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1148172944) {
                        var23 = 1113053886 ^ var23;
                        LongJump var11 = this;
                        byte var17 = (byte)(1255812588 ^ var23);
                        var11.f1450 = (var17 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1456566114) {
                            var23 = 1588470362 ^ var23;
                            LongJump var12 = this;
                            byte var18 = (byte)(343150518 ^ var23);
                            var12.f1451 = (var18 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1549763152) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1549763152) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (587267965 ^ var23));

                                int var42 = 604282979 ^ var23;
                                throw new IOException("double");
                            }

                            var23 = 1561959228 ^ var23;
                            LongJump var13 = this;
                            byte var19 = (byte)(1231918218 ^ var23);
                            var13.f1452 = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1265411154) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1265411154) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (2046347771 ^ var23));

                                int var41 = 1594449024 ^ var23;
                                throw new RuntimeException("double");
                            }

                            var23 = 374862878 ^ var23;
                            LongJump var14 = this;
                            byte var20 = (byte)(-1597661333 ^ var23);
                            var14.f1453 = var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -103611230) {
                                var23 = 1991621339 ^ var23;
                                LongJump var15 = this;
                                var15.onDisable();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1283379833) {
                                    var23 = 646622981 ^ var23;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1283379833) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1921480268 ^ var23));

                                int var40 = 1045968103 ^ var23;
                                throw new IllegalAccessException("double");
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -103611230) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (649402846 ^ var23)) {
                                int var38 = 1529229354 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1456566114
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1909511082 ^ var23)) {
                                    var38 = 913317922 ^ var23;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1010352318) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1242851990 ^ var23)) {
                int var32 = 1210385268 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 2016127568
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1808101365 ^ var23)) {
                    var32 = 885475088 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1549103272
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (750002421 ^ var23)) {
                        var32 = 1576169352 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1684791495
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (536166579 ^ var23)) {
                            var32 = 1272680725 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1148172944
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (11667998 ^ var23)) {
                                var32 = 1475464370 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -278944368
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (634167125 ^ var23)) {
                                    var32 = 1986069272 ^ var23;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public LongJump() {
        super("LongJump", Category.MOVEMENT, "jump further");
        int var65 = 1639431468 ^ 891005581;
        
        String var2 = "LongJump";
        Category var3 = Category.MOVEMENT;
        String var4 = "jump further";
        
        var65 = 192542285 ^ var65;
        var65 = 662465744 ^ 1114187239 ^ Integer.parseInt("985704667");
        this.f1458 = 1920725612 ^ f1457;
        var65 = m1246(var65, 58714630);
        var65 = 570901755 ^ var65;
        LongJump var9 = this;
        String var36 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 4;
        String[] var50 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var50[var7] = var8;
        byte var53 = 1;
        String var58 = "Watchdog";
        var50[var53] = var58;
        byte var54 = 2;
        String var59 = "NCP";
        var50[var54] = var59;
        byte var55 = 3;
        String var60 = "AGC";
        var50[var55] = var60;
        ModeSetting var21 = new ModeSetting(var36, var5, var50);
        var9.f1439 = var21;
        var65 = 1838652423 ^ var65;
        LongJump var10 = this;
        String var37 = "Watchdog Mode";
        String var42 = "Standard";
        byte var51 = 2;
        String[] var52 = new String[var51];
        byte var56 = 0;
        String var61 = "Standard";
        var52[var56] = var61;
        byte var57 = 1;
        String var62 = "High";
        var52[var57] = var62;
        ModeSetting var22 = new ModeSetting(var37, var42, var52);
        var10.f1440 = var22;
        var65 = 1913200094 ^ var65;
        LongJump var11 = this;
        String var38 = "Spoof Y";
        boolean var43 = false;
        BooleanSetting var23 = new BooleanSetting(var38, var43);
        var11.f1441 = var23;
        var65 = 1062868406 ^ var65;
        LongJump var12 = this;
        byte var24 = 0;
        var12.f1442 = var24;
        var65 = 2131725656 ^ var65;
        LongJump var13 = this;
        byte var25 = 0;
        var13.f1446 = var25;
        var65 = 1313869255 ^ var65;
        LongJump var14 = this;
        TimerUtil var26 = new TimerUtil();
        var14.f1448 = var26;
        var65 = 1119836033 ^ var65;
        LongJump var15 = this;
        byte var27 = -1;
        var15.f1453 = var27;
        var65 = 523082561 ^ var65;
        LongJump var16 = this;
        ModeSetting var17 = var16.f1440;
        LongJump var28 = this;
        ModeSetting var29 = var28.f1439;
        Predicate var34 = par0 -> {
            int var6x = 211854288 ^ 177001532 ^ 1483788660;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -219859774) {
                var6x = 2036676411 ^ var6x;
                ModeSetting var1x = par0;
                String var2x = osgasowlhn(m1230(), m1228(), var6x);
                return var1x.is(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -219859774) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1294194389 ^ var6x)) {
                    int var10000 = 601221665 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 969706777
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (866232564 ^ var6x)) {
                        var10000 = 1274091489 ^ var6x;
                        throw new IOException();
                    }
                }
            }
        };
        var17.addParent(var29, var34);
        var65 = 1218342788 ^ var65;
        LongJump var18 = this;
        BooleanSetting var19 = var18.f1441;
        LongJump var30 = this;
        ModeSetting var31 = var30.f1439;
        Predicate var35 = par0 -> {
            int var6x = 463478542 ^ 448891561 ^ 1483788660;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -930470246) {
                var6x = 1354164728 ^ var6x;
                ModeSetting var1x = par0;
                String var2x = osgasowlhn(m1229(), m1228(), var6x);
                return var1x.is(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1295870296) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (2123189338 ^ var6x)) {
                    int var10000 = 1242796959 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -930470246
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (2017245478 ^ var6x)) {
                        var10000 = 1537191380 ^ var6x;
                        throw new RuntimeException();
                    }
                }
            }
        };
        var19.addParent(var31, var35);
        var65 = 1236917092 ^ var65;
        LongJump var20 = this;
        byte var32 = 3;
        Setting[] var33 = new Setting[var32];
        byte var39 = 0;
        LongJump var44 = this;
        ModeSetting var45 = var44.f1439;
        var33[var39] = var45;
        byte var40 = 1;
        LongJump var46 = this;
        ModeSetting var47 = var46.f1440;
        var33[var40] = var47;
        byte var41 = 2;
        LongJump var48 = this;
        BooleanSetting var49 = var48.f1441;
        var33[var41] = var49;
        var20.addSettings(var33);
        var65 = 885748155 ^ var65;
    }

    private int m1221() {
        int var22;
        label196: {
            label206: {
                var22 = 71683288 ^ 1938819846 ^ 705372952;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -285792718) {
                    var22 ^= 301062243;
                    byte var1 = (byte)(1278164133 ^ var22);
                    int var3 = var1;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1635378474) {
                        break label206;
                    }

                    var22 = 2136002531 ^ var22;

                    label193:
                    while (true) {
                        int var5 = var3;
                        byte var2 = (byte)(864023375 ^ var22);
                        if (var5 >= var2) {
                            var22 = m1246(var22, 683132437);
                            return (byte)(-466105684 ^ var22);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1677747663) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1677747663) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (638769873 ^ var22));

                            int var36 = 1952062353 ^ var22;
                            throw new IOException("double");
                        }

                        var22 = 1825949797 ^ var22;
                        Minecraft var7 = mc;
                        EntityPlayerSP var8 = var7.thePlayer;
                        InventoryPlayer var9 = var8.inventory;
                        int var18 = var3;
                        ItemStack var10 = var9.getStackInSlot(var18);
                        ItemStack var4 = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -44967654) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -44967654) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (696430097 ^ var22)) {
                                    int var34 = 1642371895 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -2127897191
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1939361688 ^ var22)) {
                                        var34 = 1353881207 ^ var22;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var22 = 640642267 ^ var22;
                        ItemStack var11 = var4;
                        if (var11 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -869613629) {
                                break label206;
                            }

                            var22 ^= 505156482;
                            ItemStack var12 = var4;
                            Item var13 = var12.getItem();
                            Item var19 = Items.fire_charge;
                            if (var13 == var19) {
                                var22 = m1246(var22, 508563615);
                                return var3;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1019880403) {
                                break label196;
                            }

                            var22 ^= 1922925951;
                            ItemStack var14 = var4;
                            Item var15 = var14.getItem();
                            byte var16 = (byte)((var15 instanceof ItemFireball) ? 1 : 0);
                            if (var16 != (352633093 ^ var22)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1473902552) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1473902552) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1109939197 ^ var22));

                                    int var32 = 106178235 ^ var22;
                                    throw new IOException("double");
                                }

                                var22 = 1825412576 ^ var22;
                                return var3;
                            }

                            label178:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 146350333:
                                        var22 ^= 1535160931;
                                        break label178;
                                    case 334591349:
                                    default:
                                        break label196;
                                    case 611437150:
                                        break label178;
                                    case 1788082373:
                                }
                            }
                        } else {
                            label189:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 110694496:
                                        break label189;
                                    case 153237222:
                                    default:
                                        break label193;
                                    case 192029685:
                                        var22 ^= 922821790;
                                        break label189;
                                    case 940062540:
                                }
                            }
                        }

                        var3 += 1317303143 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1948490546) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1948490546) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1669113185 ^ var22));

                            int var31 = 947584259 ^ var22;
                            throw new IllegalAccessException("double");
                        }

                        label149:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                case 136368401:
                                    var22 ^= 338518959;
                                case 1352898487:
                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 262654508) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var23) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                            case -2127897191:
                                                var22 ^= 416607284;
                                                break label149;
                                            case -716667318:
                                                var22 ^= 1918412622;
                                                break label149;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }
                                case 1310924084:
                                    break;
                                case 1317683383:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -716667318) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (771133456 ^ var22));

                                    int var10000 = 924911152 ^ var22;
                                    throw new IllegalAccessException("double");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1200471097) {
                            break;
                        }

                        var22 = m1246(var22, 462308545);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1200471097) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (277762457 ^ var22)) {
                        int var29 = 9276958 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -285792718
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (282789495 ^ var22)) {
                            var29 = 1456748622 ^ var22;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -869613629) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1269945984 ^ var22)) {
                    int var37 = 939128722 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -566121832
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1884166031 ^ var22)) {
                        var37 = 1761376992 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1635378474
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1571822972 ^ var22)) {
                            var37 = 215970711 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -833968341
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1194791456 ^ var22)) {
                                var37 = 789055967 ^ var22;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1019880403) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (2015407837 ^ var22));

        int var33 = 116093514 ^ var22;
        throw new IllegalAccessException("double");
    }

    private float m1222() {
        float var4;
        label378: {
            int var70;
            label349: {
                label348: {
                    label347: {
                        label379: {
                            label345: {
                                label363: {
                                    var70 = 1107630782 ^ 1032980105 ^ 705372952;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1394476678) {
                                        var70 = 1078848714 ^ var70;
                                        float var1 = 180.0F;
                                        var4 = var1;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1366384856) {
                                            break label363;
                                        }

                                        var70 ^= 715385145;
                                        Minecraft var5 = mc;
                                        GameSettings var6 = var5.gameSettings;
                                        KeyBinding var7 = var6.keyBindBack;
                                        byte var8 = (byte)((var7.isKeyDown()) ? 1 : 0);
                                        if (var8 != (1064450780 ^ var70)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -74328351) {
                                                break label363;
                                            }

                                            var70 = 378772497 ^ var70;
                                            float var9 = var4;
                                            float var2 = 180.0F;
                                            float var10 = var9 - var2;
                                            var4 = var10;
                                            label316:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1326265961) {
                                                var70 ^= 1367449754;
                                                Minecraft var11 = mc;
                                                GameSettings var12 = var11.gameSettings;
                                                KeyBinding var13 = var12.keyBindRight;
                                                byte var14 = (byte)((var13.isKeyDown()) ? 1 : 0);
                                                if (var14 != (2019558999 ^ var70)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1023397189) {
                                                        break label316;
                                                    }

                                                    var70 ^= 1546038016;
                                                    float var15 = var4;
                                                    float var58 = 45.0F;
                                                    float var16 = var15 - var58;
                                                    var4 = var16;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 573926073) {
                                                        break label349;
                                                    }

                                                    var70 ^= 221442911;
                                                } else {
                                                    var70 ^= 1360287839;
                                                }

                                                Minecraft var17 = mc;
                                                GameSettings var18 = var17.gameSettings;
                                                KeyBinding var19 = var18.keyBindLeft;
                                                byte var20 = (byte)((var19.isKeyDown()) ? 1 : 0);
                                                if (var20 == (695492104 ^ var70)) {
                                                    var70 = 240540903 ^ var70;
                                                    break label378;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1268969537) {
                                                    var70 ^= 1697712752;
                                                    float var21 = var4;
                                                    float var59 = 45.0F;
                                                    float var22 = var21 + var59;
                                                    var4 = var22;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1646961602) {
                                                        break label347;
                                                    }

                                                    label263:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                            case 63315949:
                                                                var70 ^= 1941314530;
                                                                break label263;
                                                            case 136801387:
                                                            default:
                                                                break label349;
                                                            case 921469538:
                                                                break label263;
                                                            case 1107544135:
                                                        }
                                                    }

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var70) != 199710153) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var72) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var70)) {
                                                            case -287045277:
                                                                var70 = m1246(var70, 1265609898);
                                                                break;
                                                            case -6652719:
                                                                var70 = m1246(var70, 155214364);
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1248236495) {
                                                        var70 = 294727529 ^ var70;
                                                        break label378;
                                                    }
                                                    break label345;
                                                }
                                            }
                                        } else {
                                            var70 = m1246(var70, 635686259);
                                            Minecraft var30 = mc;
                                            GameSettings var31 = var30.gameSettings;
                                            KeyBinding var32 = var31.keyBindForward;
                                            byte var33 = (byte)((var32.isKeyDown()) ? 1 : 0);
                                            label337:
                                            if (var33 != (445773743 ^ var70)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -728777352) {
                                                    break label348;
                                                }

                                                var70 ^= 1916891046;
                                                Minecraft var46 = mc;
                                                GameSettings var47 = var46.gameSettings;
                                                KeyBinding var48 = var47.keyBindRight;
                                                byte var49 = (byte)((var48.isKeyDown()) ? 1 : 0);
                                                if (var49 != (1758500873 ^ var70)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1183105099) {
                                                        break label337;
                                                    }

                                                    var70 ^= 1407849151;
                                                    float var50 = var4;
                                                    float var66 = 45.0F;
                                                    float var51 = var50 + var66;
                                                    var4 = var51;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -640395855) {
                                                        break label337;
                                                    }

                                                    var70 ^= 355095221;
                                                } else {
                                                    label287:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                            case 94854899:
                                                            default:
                                                                break label348;
                                                            case 185880129:
                                                                var70 ^= 1187004426;
                                                                break label287;
                                                            case 503001669:
                                                                break;
                                                            case 1405291603:
                                                                break label287;
                                                        }
                                                    }
                                                }

                                                Minecraft var52 = mc;
                                                GameSettings var53 = var52.gameSettings;
                                                KeyBinding var54 = var53.keyBindLeft;
                                                byte var55 = (byte)((var54.isKeyDown()) ? 1 : 0);
                                                if (var55 == (772855811 ^ var70)) {
                                                    var70 = m1246(var70, 154327788);
                                                    break label378;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1887879193) {
                                                    break label347;
                                                }

                                                var70 = 1785729007 ^ var70;
                                                float var56 = var4;
                                                float var67 = 45.0F;
                                                float var57 = var56 - var67;
                                                var4 = var57;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 587644770) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1642377351) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                            == (804935902 ^ var70)) {
                                                            int var83 = 59809931 ^ var70;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -777955934
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                    == (610270029 ^ var70)) {
                                                                var83 = 1613985947 ^ var70;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        == 587644770
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        == (1395716870 ^ var70)) {
                                                                    var83 = 160466114 ^ var70;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                label326:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                        case 75228729:
                                                            var70 ^= 508886360;
                                                            break label326;
                                                        case 1272168369:
                                                        default:
                                                            break label363;
                                                        case 1352902507:
                                                            break;
                                                        case 1780549727:
                                                            break label326;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var70) != 247810184) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var71) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var70)) {
                                                        case -1642377351:
                                                            var70 = 1134555418 ^ var70;
                                                            break;
                                                        case -777955934:
                                                            var70 = 711504449 ^ var70;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -2098935893) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                            case 162732038:
                                                                var70 = 1467914778 ^ var70;
                                                                break label378;
                                                            case 188556809:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                            != -6652719
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        != (1562045118 ^ var70)
                                                                );

                                                                int var82 = 1147698839 ^ var70;
                                                                throw new IOException("double");
                                                            case 1114656082:
                                                                break label378;
                                                            case 1953339330:
                                                        }
                                                    }
                                                }
                                                break label379;
                                            } else {
                                                label362: {
                                                    label309:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                            case 58381682:
                                                                var70 ^= 620086910;
                                                                break label309;
                                                            case 297327879:
                                                                break;
                                                            case 1856481164:
                                                                break label309;
                                                            case 2126003496:
                                                            default:
                                                                break label345;
                                                        }
                                                    }

                                                    Minecraft var34 = mc;
                                                    GameSettings var35 = var34.gameSettings;
                                                    KeyBinding var36 = var35.keyBindRight;
                                                    byte var37 = (byte)((var36.isKeyDown()) ? 1 : 0);
                                                    if (var37 != (1046753745 ^ var70)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -215904631) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        != -215904631
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                    != (1325794878 ^ var70)
                                                            );

                                                            int var10000 = 228921222 ^ var70;
                                                            throw new IOException("double");
                                                        }

                                                        var70 ^= 2120216011;
                                                        float var38 = var4;
                                                        float var64 = 90.0F;
                                                        float var39 = var38 + var64;
                                                        var4 = var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 31383762) {
                                                            break label362;
                                                        }

                                                        var70 ^= 1027306943;
                                                    } else {
                                                        label298:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                                case 149036768:
                                                                    var70 ^= 1130666100;
                                                                    break label298;
                                                                case 856958331:
                                                                default:
                                                                    break label379;
                                                                case 977035241:
                                                                    break;
                                                                case 989204116:
                                                                    break label298;
                                                            }
                                                        }
                                                    }

                                                    Minecraft var40 = mc;
                                                    GameSettings var41 = var40.gameSettings;
                                                    KeyBinding var42 = var41.keyBindLeft;
                                                    byte var43 = (byte)((var42.isKeyDown()) ? 1 : 0);
                                                    if (var43 != (2097195429 ^ var70)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -402305749) {
                                                            var70 ^= 1255798253;
                                                            float var44 = var4;
                                                            float var65 = 90.0F;
                                                            float var45 = var44 - var65;
                                                            var4 = var45;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1094000063
                                                                )
                                                             {
                                                                var70 = 284909223 ^ var70;
                                                                break label378;
                                                            }
                                                            break label347;
                                                        }
                                                    } else {
                                                        label271:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                                case 36779439:
                                                                    var70 = 1512221514 ^ var70;
                                                                    break label378;
                                                                case 597282060:
                                                                    break;
                                                                case 1080836365:
                                                                    break label378;
                                                                case 1280905265:
                                                                default:
                                                                    break label271;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -402305749) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (373582984 ^ var70)) {
                                            int var88 = 2111266269 ^ var70;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 31383762
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (973119265 ^ var70)) {
                                                var88 = 1551239075 ^ var70;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1023397189
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1774359951 ^ var70)
                                                    )
                                                 {
                                                    var88 = 1674629288 ^ var70;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1326265961
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                            == (1981809018 ^ var70)) {
                                                        var88 = 1758745070 ^ var70;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -640395855
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                == (967775559 ^ var70)) {
                                                            var88 = 635102300 ^ var70;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1394476678
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                    == (557937819 ^ var70)) {
                                                                var88 = 39378147 ^ var70;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        == 1183105099
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                        == (1714231501 ^ var70)) {
                                                                    var88 = 2053777381 ^ var70;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                            == 1268969537
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                            == (1071691611 ^ var70)) {
                                                                        var88 = 750143520 ^ var70;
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

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -74328351) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1592371901 ^ var70)) {
                                        int var101 = 1786293529 ^ var70;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1366384856
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (742215585 ^ var70)) {
                                            var101 = 640835409 ^ var70;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1248236495) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (732135951 ^ var70));

                            int var97 = 106059482 ^ var70;
                            throw new RuntimeException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -2098935893) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (239961104 ^ var70)) {
                                int var80 = 1223345344 ^ var70;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 957355897
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (448425202 ^ var70)) {
                                    var80 = 2041561153 ^ var70;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1094000063) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (10143396 ^ var70)) {
                            int var98 = 2121639218 ^ var70;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1646961602
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (686764602 ^ var70)) {
                                var98 = 748397776 ^ var70;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1887879193
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1260202242 ^ var70)) {
                                    var98 = 838593690 ^ var70;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -287045277) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (362518851 ^ var70)) {
                        int var86 = 219547419 ^ var70;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -728777352
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (254956819 ^ var70)) {
                            var86 = 1754456362 ^ var70;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 573926073) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1825314313 ^ var70));

            int var96 = 1998412539 ^ var70;
            throw new IllegalAccessException("double");
        }

        Minecraft var23 = mc;
        EntityPlayerSP var24 = var23.thePlayer;
        float var25 = var24.rotationYaw;
        float var26 = MathHelper.wrapAngleTo180_float(var25);
        float var60 = var4;
        float var3 = 360.0F;
        float var61 = var60 % var3;
        float var27 = var26 + var61;
        float var62 = 360.0F;
        float var28 = var27 + var62;
        float var63 = 360.0F;
        return var28 % var63;
    }

    private void m1223() {
        int var16 = 1020564914 ^ 1593841871 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1325232938) {
            var16 = 957556858 ^ var16;
            LongJump var1 = this;
            byte var2 = (byte)(1892451871 ^ var16);
            var1.f1451 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2040254213) {
                var16 ^= 1415168515;
                Minecraft var3 = mc;
                byte var4 = (byte)((var3.isCallingFromMinecraftThread()) ? 1 : 0);
                if (var4 == (613762076 ^ var16)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 615129313) {
                        var16 ^= 360531973;
                        Minecraft var5 = mc;
                        LongJump var12 = this;
                        Runnable var13 = var12::m1223;
                        ListenableFuture var6 = var5.addScheduledTask(var13);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1891606327) {
                            var16 = 1082733003 ^ var16;
                            return;
                        }
                    }
                } else {
                    var16 = 295817630 ^ var16;
                    LongJump var7 = this;
                    PacketUtils.BlockHandle var8 = var7.f1456;
                    if (var8 == null) {
                        var16 = 778160497 ^ var16;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1448825839) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1448825839) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (715762648 ^ var16));

                        int var28 = 323519709 ^ var16;
                        throw new RuntimeException("double");
                    }

                    var16 = 96367630 ^ var16;
                    LongJump var9 = this;
                    PacketUtils.BlockHandle var10 = var9.f1456;
                    List var11 = var10.flushAll();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2074669983) {
                        var16 = 736083327 ^ var16;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 615129313) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1665792850 ^ var16)) {
                    int var23 = 751978049 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2040254213
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1267208505 ^ var16)) {
                        var23 = 570366624 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -626333800
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1649968475 ^ var16)) {
                            var23 = 694214473 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1891606327
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1216085713 ^ var16)) {
                                var23 = 63367277 ^ var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2074669983
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1600301762 ^ var16)) {
                                    var23 = 2116139719 ^ var16;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1325232938) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (458981926 ^ var16)) {
                    int var10000 = 55841161 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1962283373
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (706225917 ^ var16)) {
                        var10000 = 329871067 ^ var16;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private void m1224() {
        int var14 = 85365194 ^ 1689395233 ^ 705372952;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1568446362) {
            label79: {
                var14 = 1096791440 ^ var14;
                LongJump var1 = this;
                PacketUtils.BlockHandle var5 = var1.f1456;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1468087064) {
                        break label79;
                    }

                    var14 ^= 547804993;
                    LongJump var6 = this;
                    PacketUtils.BlockHandle var7 = var6.f1456;
                    byte var8 = (byte)((var7.isActive()) ? 1 : 0);
                    if (var8 != (710340642 ^ var14)) {
                        var14 = m1246(var14, 1281403010);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1387757841) {
                        break label79;
                    }

                    var14 = 24891908 ^ var14;
                } else {
                    var14 = 568132933 ^ var14;
                }

                LongJump var9 = this;
                LongJump var2 = this;
                byte var3 = (byte)(724378168 ^ var14);
                LongJump var4 = this;
                Predicate var11 = par0 -> {
                    int var6x = 1679813860 ^ 924362482 ^ 705372952;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -933017485) {
                        var6x = 114803970 ^ var6x;
                        LongJump var2x = this;
                        return var2x.f1451;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -19046301) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (868357256 ^ var6x)) {
                            int var10000x = 1285877657 ^ var6x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -933017485
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (334248282 ^ var6x)) {
                                var10000x = 1130853351 ^ var6x;
                                throw new IOException();
                            }
                        }
                    }
                };
                PacketUtils.BlockHandle var10 = PacketUtils.blockInbound(var2, var3, var11);
                var9.f1456 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1500057905) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1500057905) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (49715400 ^ var14));

                    int var21 = 342777138 ^ var14;
                    throw new IllegalAccessException("double");
                }

                var14 = 1293646470 ^ var14;
                return;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1468087064) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1189371895 ^ var14)) {
                    int var19 = 1930366612 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1387757841
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1548827459 ^ var14)) {
                        var19 = 718587629 ^ var14;
                        throw new IOException();
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1568446362) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (796139401 ^ var14));

            int var10000 = 2016532474 ^ var14;
            throw new IOException("double");
        }
    }

    static {
        f1459[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1459[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1459[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1459[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1459[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1459[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1459[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1459[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1459[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1459[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1459[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1459[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1459[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1459[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1459[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(3856384529838378694L).nextInt();
        f1457 = 1992782364 ^ var3;
    }

    public static String osgasowlhn(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1228() {
        return new byte[]{
            88,
            71,
            118,
            79,
            76,
            70,
            93,
            84,
            7,
            21,
            61,
            112,
            76,
            124,
            17,
            35,
            100,
            118,
            75,
            23,
            100,
            76,
            11,
            32,
            21,
            8,
            78,
            101,
            33,
            14,
            74,
            126,
            32,
            18,
            38,
            86,
            104,
            4,
            29,
            55,
            63,
            127,
            127,
            57,
            75,
            37,
            111,
            36,
            91,
            69,
            105,
            86,
            7,
            118,
            102,
            86,
            29,
            79,
            27,
            82,
            82,
            50,
            54,
            111,
            100,
            100,
            15,
            48,
            126,
            41,
            39,
            76,
            55,
            116,
            44,
            26,
            111,
            31,
            44,
            28,
            57,
            67,
            75,
            17,
            26,
            34,
            80,
            95,
            110,
            23,
            92,
            91,
            89,
            17,
            29,
            71,
            43,
            120,
            75,
            103,
            104,
            49,
            22,
            127,
            98,
            102,
            85,
            15,
            46,
            127
        };
    }

    private static byte[] m1229() {
        return new byte[]{-105, -114, 71, 33, 116, 20, 106, 24, 48, 71, 11, 41, 117, 32, 34, 123, 92, 38};
    }

    private static byte[] m1230() {
        return new byte[]{-112, -115, 78, 40, 116, 19, 111, 21, 62, 64, 8, 32, 124, 32, 37, 126, 81, 40};
    }

    private static byte[] m1231() {
        return new byte[]{-112, -128, 79, 43, 116, 22, 109, 14, 51, 74, 5, 37, 126, 40, 32, 114};
    }

    private static byte[] m1232() {
        return new byte[]{-105, -117, 68, 43, 124, 30, 108, 23, 54, 69, 15, 43, 124, 33, 32, 123, 85, 34};
    }

    private static byte[] m1233() {
        return new byte[]{-105, -115, 70, 58, 117, 57, 100, 36};
    }

    private static byte[] m1234() {
        return new byte[]{-105, -120, 70, 45, 122, 21, 105, 18, 62, 64, 12, 40, 124, 45, 39, 126, 80, 35, 114, 1};
    }

    private static byte[] m1235() {
        return new byte[]{-105, -120, 67, 55, 127, 53, 108, 60};
    }

    private static byte[] m1236() {
        return new byte[]{-105, -120, 66, 42, 116, 18, 106, 25, 52, 71, 12, 40, 120, 42, 41, 121, 83, 40};
    }

    private static byte[] m1237() {
        return new byte[]{-108, -119, 69, 62, 124, 26, 104, 5, 55, 72};
    }

    private static byte[] m1238() {
        return new byte[]{
            -105,
            -117,
            67,
            58,
            124,
            28,
            105,
            17,
            54,
            72,
            12,
            33,
            121,
            46,
            33,
            124,
            80,
            45,
            122,
            15,
            85,
            11,
            62,
            122,
            37,
            86,
            122,
            55,
            16,
            82,
            123,
            109,
            21,
            78,
            22,
            16,
            92,
            71
        };
    }

    private static byte[] m1239() {
        return new byte[]{-108, -120, 70, 32, 126, 21, 111, 18, 63, 70, 15, 40, 124, 32, 35, 126, 86, 35};
    }

    private static byte[] m1240() {
        return new byte[]{-112, -113, 78, 63, 126, 31, 110, 5, 52, 75};
    }

    private static byte[] m1241() {
        return new byte[]{-110, -119, 68, 32, 125, 20, 109, 22, 62, 66, 12, 42, 116, 41, 34, 124, 82, 40};
    }

    private static byte[] m1242() {
        return new byte[]{-105, -114, 64, 58, 117, 48, 109, 33};
    }

    private static byte[] m1243() {
        return new byte[]{-105, -113, 66, 63, 123, 51, 107, 47};
    }

    private static byte[] m1244() {
        return new byte[]{-105, -120, 66, 45, 117, 22, 110, 23, 54, 78, 12, 40, 120, 45, 40, 125, 87, 38};
    }

    private static byte[] m1245() {
        return new byte[]{
            -105,
            -118,
            67,
            59,
            123,
            25,
            110,
            21,
            52,
            73,
            12,
            38,
            121,
            37,
            38,
            103,
            87,
            98,
            120,
            65,
            85,
            23,
            62,
            121,
            34,
            92,
            125,
            113,
            18,
            120,
            123,
            37,
            21,
            87,
            17,
            3,
            91,
            82,
            46,
            102,
            14,
            33,
            74,
            98
        };
    }

    private static int m1246(int par0, int par1) {
        return par1 ^ par0;
    }
}
