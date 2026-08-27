package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.CancelUseEvent;
import dev.tenacity.utils.player.AuraTargetUtils;
import dev.tenacity.utils.player.BlockingManager;
import dev.tenacity.event.impl.player.BlockEvent;
import dev.tenacity.utils.player.ActionScheduler;
import dev.tenacity.utils.player.PlayerStateManager;
import dev.tenacity.event.impl.player.ClickEventRight;
import dev.tenacity.utils.misc.RandomUtil;
import dev.tenacity.utils.player.PlayerUtils;
import dev.tenacity.event.impl.player.ClickEvent;
import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.utils.client.addons.rise.component.ItemComponent;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.client.addons.api.bindings.PlayerBinding;
import dev.tenacity.utils.client.addons.rise.RotationUtil;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.objects.GradientColorWheel;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.movement.Scaffold;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.WorldSettings;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class KillAura extends Module {
    public static EntityLivingBase target;
    public static boolean blocking;
    public static boolean attacking;
    private static final int f495 = 1;
    private List<EntityLivingBase> f496;
    private TimerUtil f497;
    private int f498;
    private long f499;
    private float f500;
    private float f501;
    private float[] f502;
    private BlockingManager f503;
    private TimerUtil f504;
    private float f505;
    private float f506;
    private float f507;
    private float f508;
    private float f509;
    private float f510;
    public ModeSetting auraMode;
    public BooleanSetting raycast;
    public NumberSetting switchDelay;
    public NumberSetting attackRange;
    public BooleanSetting watchdogKeepSprint;
    public BooleanSetting disableKeepSprintOnKB;
    public ModeSetting autoBlockMode;
    public NumberSetting autoBlockCPS;
    public ModeSetting rotation;
    public NumberSetting rotationSpeed;
    public BooleanSetting gcdFix;
    public ModeSetting bodyPart;
    public ModeSetting noiseMode;
    private static final float f511 = 0.08F;
    private static final float f512 = 0.02F;
    private static final float f513 = 1.2F;
    private static final float f514 = 0.75F;
    public NumberSetting minCPS;
    public NumberSetting maxCPS;
    public ModeSetting critMode;
    public BooleanSetting criticalSprint;
    public BooleanSetting advanced;
    public BooleanSetting throughWalls;
    public BooleanSetting monsters;
    public BooleanSetting animals;
    public BooleanSetting invisible;
    public MultipleBoolSetting targets;
    public BooleanSetting esp;
    private GradientColorWheel f515;
    private ModeSetting f516;
    private Animation f517;
    private EntityLivingBase f518;
    private static int f519;
    private transient int f520;
    private static String f521 = ByteBuffer.wrap(m361()).asCharBuffer().toString();
    private static String[] f522 = new String[15];

    public KillAura() {
        super("KillAura", Category.COMBAT, "illAura, ported faithfully to 1.8.9");
        int var345 = 1941038355 ^ 1148567799;
        
        String var2 = "KillAura";
        Category var3 = Category.COMBAT;
        String var4 = "illAura, ported faithfully to 1.8.9";
        
        var345 = m362(var345, 236153961);
        var345 = 1098826929 ^ 561846929 ^ Integer.parseInt("1507104685");
        this.f520 = 913617852 ^ f519;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var345)) {
                case 1124182:
                    var345 ^= 628601377;
                case 75251796:
                    var345 = 858998564 ^ var345;
                    KillAura var11 = this;
                    ArrayList var64 = new ArrayList();
                    var11.f496 = var64;
                    var345 = 109206929 ^ var345;
                    KillAura var12 = this;
                    TimerUtil var65 = new TimerUtil();
                    var12.f497 = var65;
                    var345 = 716557812 ^ var345;
                    KillAura var13 = this;
                    byte var66 = 2;
                    float[] var67 = new float[var66];
                    var13.f502 = var67;
                    var345 = 1204083005 ^ var345;
                    KillAura var14 = this;
                    BlockingManager var68 = new BlockingManager();
                    var14.f503 = var68;
                    var345 = 1503904773 ^ var345;
                    KillAura var15 = this;
                    TimerUtil var69 = new TimerUtil();
                    var15.f504 = var69;
                    var345 = 350990713 ^ var345;
                    KillAura var16 = this;
                    String var133 = "Attack Mode";
                    String var5 = "Single";
                    byte var6 = 2;
                    String[] var262 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Single";
                    var262[var7] = var8;
                    byte var288 = 1;
                    String var308 = "Switch";
                    var262[var288] = var308;
                    ModeSetting var70 = new ModeSetting(var133, var5, var262);
                    var16.auraMode = var70;
                    var345 = 678824479 ^ var345;
                    KillAura var17 = this;
                    String var134 = "RayCast";
                    boolean var183 = false;
                    BooleanSetting var71 = new BooleanSetting(var134, var183);
                    var17.raycast = var71;
                    var345 = 243451802 ^ var345;
                    KillAura var18 = this;
                    String var135 = "Switch Delay";
                    double var184 = 200.0;
                    double var273 = 5000.0;
                    double var309 = 0.0;
                    double var9 = 1.0;
                    NumberSetting var72 = new NumberSetting(var135, var184, var273, var309, var9);
                    var18.switchDelay = var72;
                    var345 = 1011869321 ^ var345;
                    KillAura var19 = this;
                    String var136 = "Range";
                    double var186 = 3.0;
                    double var275 = 6.0;
                    double var311 = 0.0;
                    double var334 = 0.1;
                    NumberSetting var73 = new NumberSetting(var136, var186, var275, var311, var334);
                    var19.attackRange = var73;
                    var345 = 704874190 ^ var345;
                    KillAura var20 = this;
                    String var137 = "Keep Sprint";
                    boolean var188 = false;
                    BooleanSetting var74 = new BooleanSetting(var137, var188);
                    var20.watchdogKeepSprint = var74;
                    var345 = 774034442 ^ var345;
                    KillAura var21 = this;
                    String var138 = "Disable Keep Sprint on KB";
                    boolean var189 = true;
                    BooleanSetting var75 = new BooleanSetting(var138, var189);
                    var21.disableKeepSprintOnKB = var75;
                    var345 = 1466362226 ^ var345;
                    KillAura var22 = this;
                    String var139 = "Auto Block";
                    String var190 = "Fake";
                    byte var263 = 3;
                    String[] var264 = new String[var263];
                    byte var289 = 0;
                    String var313 = "None";
                    var264[var289] = var313;
                    byte var290 = 1;
                    String var314 = "Vanilla";
                    var264[var290] = var314;
                    byte var291 = 2;
                    String var315 = "Fake";
                    var264[var291] = var315;
                    ModeSetting var76 = new ModeSetting(var139, var190, var264);
                    var22.autoBlockMode = var76;
                    var345 = 656823202 ^ var345;
                    KillAura var23 = this;
                    String var140 = "AutoBlock CPS";
                    double var191 = 8.0;
                    double var277 = 10.0;
                    double var316 = 1.0;
                    double var336 = 0.5;
                    NumberSetting var77 = new NumberSetting(var140, var191, var277, var316, var336);
                    var23.autoBlockCPS = var77;
                    var345 = 530658942 ^ var345;
                    KillAura var24 = this;
                    String var141 = "Rotations";
                    String var193 = "Silent";
                    byte var265 = 2;
                    String[] var266 = new String[var265];
                    byte var292 = 0;
                    String var318 = "None";
                    var266[var292] = var318;
                    byte var293 = 1;
                    String var319 = "Silent";
                    var266[var293] = var319;
                    ModeSetting var78 = new ModeSetting(var141, var193, var266);
                    var24.rotation = var78;
                    var345 = 1709366537 ^ var345;
                    KillAura var25 = this;
                    String var142 = "Rotation Speed";
                    double var194 = 120.0;
                    double var279 = 180.0;
                    double var320 = 1.0;
                    double var338 = 1.0;
                    NumberSetting var79 = new NumberSetting(var142, var194, var279, var320, var338);
                    var25.rotationSpeed = var79;
                    var345 = 1159906304 ^ var345;
                    KillAura var26 = this;
                    String var143 = "GCD Fix";
                    boolean var196 = true;
                    BooleanSetting var80 = new BooleanSetting(var143, var196);
                    var26.gcdFix = var80;
                    var345 = 1967049600 ^ var345;
                    KillAura var27 = this;
                    String var144 = "Rotation Target";
                    String var197 = "Head";
                    byte var267 = 2;
                    String[] var268 = new String[var267];
                    byte var294 = 0;
                    String var322 = "Head";
                    var268[var294] = var322;
                    byte var295 = 1;
                    String var323 = "Body";
                    var268[var295] = var323;
                    ModeSetting var81 = new ModeSetting(var144, var197, var268);
                    var27.bodyPart = var81;
                    var345 = 39840920 ^ var345;
                    KillAura var28 = this;
                    String var145 = "Noise Mode";
                    String var198 = "MouseSim";
                    byte var269 = 3;
                    String[] var270 = new String[var269];
                    byte var296 = 0;
                    String var324 = "Off";
                    var270[var296] = var324;
                    byte var297 = 1;
                    String var325 = "Snap";
                    var270[var297] = var325;
                    byte var298 = 2;
                    String var326 = "MouseSim";
                    var270[var298] = var326;
                    ModeSetting var82 = new ModeSetting(var145, var198, var270);
                    var28.noiseMode = var82;
                    var345 = 1969725688 ^ var345;
                    KillAura var29 = this;
                    String var146 = "Min CPS";
                    double var199 = 10.0;
                    double var281 = 20.0;
                    double var327 = 0.0;
                    double var340 = 1.0;
                    NumberSetting var83 = new NumberSetting(var146, var199, var281, var327, var340);
                    var29.minCPS = var83;
                    var345 = 138180536 ^ var345;
                    KillAura var30 = this;
                    String var147 = "Max CPS";
                    double var201 = 20.0;
                    double var283 = 20.0;
                    double var329 = 0.0;
                    double var342 = 1.0;
                    NumberSetting var84 = new NumberSetting(var147, var201, var283, var329, var342);
                    var30.maxCPS = var84;
                    var345 = 2023051071 ^ var345;
                    KillAura var31 = this;
                    String var148 = "Wait for Crit";
                    String var203 = "Off";
                    byte var271 = 3;
                    String[] var272 = new String[var271];
                    byte var299 = 0;
                    String var331 = "Off";
                    var272[var299] = var331;
                    byte var300 = 1;
                    String var332 = "Normal";
                    var272[var300] = var332;
                    byte var301 = 2;
                    String var333 = "Force";
                    var272[var301] = var333;
                    ModeSetting var85 = new ModeSetting(var148, var203, var272);
                    var31.critMode = var85;
                    var345 = 2137433611 ^ var345;
                    KillAura var32 = this;
                    String var149 = "Critical Sprint";
                    boolean var204 = false;
                    BooleanSetting var86 = new BooleanSetting(var149, var204);
                    var32.criticalSprint = var86;
                    var345 = 580493841 ^ var345;
                    KillAura var33 = this;
                    String var150 = "Advanced";
                    boolean var205 = false;
                    BooleanSetting var87 = new BooleanSetting(var150, var205);
                    var33.advanced = var87;
                    var345 = 1144373159 ^ var345;
                    KillAura var34 = this;
                    String var151 = "Through walls";
                    boolean var206 = true;
                    BooleanSetting var88 = new BooleanSetting(var151, var206);
                    var34.throughWalls = var88;
                    var345 = 1725068953 ^ var345;
                    KillAura var35 = this;
                    String var152 = "Mobs";
                    boolean var207 = true;
                    BooleanSetting var89 = new BooleanSetting(var152, var207);
                    var35.monsters = var89;
                    var345 = 1002811783 ^ var345;
                    KillAura var36 = this;
                    String var153 = "Animals";
                    boolean var208 = false;
                    BooleanSetting var90 = new BooleanSetting(var153, var208);
                    var36.animals = var90;
                    var345 = 803296649 ^ var345;
                    KillAura var37 = this;
                    String var154 = "Invisibles";
                    boolean var209 = false;
                    BooleanSetting var91 = new BooleanSetting(var154, var209);
                    var37.invisible = var91;
                    var345 = 1377884631 ^ var345;
                    KillAura var38 = this;
                    String var155 = "Targets";
                    byte var210 = 3;
                    BooleanSetting[] var211 = new BooleanSetting[var210];
                    byte var285 = 0;
                    KillAura var302 = this;
                    BooleanSetting var303 = var302.monsters;
                    var211[var285] = var303;
                    byte var286 = 1;
                    KillAura var304 = this;
                    BooleanSetting var305 = var304.animals;
                    var211[var286] = var305;
                    byte var287 = 2;
                    KillAura var306 = this;
                    BooleanSetting var307 = var306.invisible;
                    var211[var287] = var307;
                    MultipleBoolSetting var92 = new MultipleBoolSetting(var155, var211);
                    var38.targets = var92;
                    var345 = 1500287819 ^ var345;
                    KillAura var39 = this;
                    String var156 = "ESP";
                    boolean var212 = true;
                    BooleanSetting var93 = new BooleanSetting(var156, var212);
                    var39.esp = var93;
                    var345 = 1128790758 ^ var345;
                    KillAura var40 = this;
                    GradientColorWheel var94 = new GradientColorWheel();
                    var40.f515 = var94;
                    var345 = 1141696490 ^ var345;
                    KillAura var41 = this;
                    KillAura var95 = this;
                    GradientColorWheel var96 = var95.f515;
                    String var121 = "ESP Color Mode";
                    byte var157 = 0;
                    String[] var158 = new String[var157];
                    ModeSetting var97 = var96.createModeSetting(var121, var158);
                    var41.f516 = var97;
                    var345 = 224328066 ^ var345;
                    KillAura var42 = this;
                    short var159 = 300;
                    double var213 = 1.0;
                    EaseOutExpo var98 = new EaseOutExpo(var159, var213);
                    var42.f517 = var98;
                    var345 = 500507887 ^ var345;
                    KillAura var43 = this;
                    NumberSetting var44 = var43.switchDelay;
                    KillAura var99 = this;
                    ModeSetting var100 = var99.auraMode;
                    Predicate var122 = par0 -> {
                        int var6x = 61187456 ^ 43896822 ^ 1024339924;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -508416751) {
                            var6x = 996444315 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = vitxpxksan(m350(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 982936008) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1061704950 ^ var6x)) {
                                int var10000 = 1493773528 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -508416751
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1373832834 ^ var6x)) {
                                    var10000 = 936607165 ^ var6x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    var44.addParent(var100, var122);
                    var345 = 1330268081 ^ var345;
                    KillAura var45 = this;
                    BooleanSetting var46 = var45.disableKeepSprintOnKB;
                    KillAura var101 = this;
                    BooleanSetting var102 = var101.watchdogKeepSprint;
                    Predicate var123 = ParentAttribute.BOOLEAN_CONDITION;
                    var46.addParent(var102, var123);
                    var345 = 526502851 ^ var345;
                    KillAura var47 = this;
                    NumberSetting var48 = var47.autoBlockCPS;
                    KillAura var103 = this;
                    ModeSetting var104 = var103.autoBlockMode;
                    Predicate var124 = par0 -> {
                        int var7x;
                        label124: {
                            var7x = 1437481218 ^ 1537126720 ^ 1024339924;
                            label100:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1711981391) {
                                var7x ^= 826012483;
                                ModeSetting var1x = par0;
                                String var2x = vitxpxksan(m349(), var7x);
                                byte var3x = (byte)((var1x.is(var2x)) ? 1 : 0);
                                if (var3x == (33903829 ^ var7x)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 271230632) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 271230632) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1169759727 ^ var7x));

                                        int var18x = 579434331 ^ var7x;
                                        throw new IllegalAccessException("double");
                                    }

                                    var7x ^= 5616810;
                                    byte var19x = (byte)(38854782 ^ var7x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 310838264) {
                                        var7x = 249019117 ^ var7x;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7x) != 138818557) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var8x) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7x)) {
                                                case -1279994807:
                                                    var7x = 740617132 ^ var7x;
                                                    break;
                                                case 1681577104:
                                                    var7x = 383069111 ^ var7x;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -762083032) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -762083032) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1585750593 ^ var7x)
                                                );

                                                int var17x = 290784356 ^ var7x;
                                                throw new IllegalAccessException("double");
                                            }

                                            var7x = 1551189800 ^ var7x;
                                            return (var19x != 0);
                                        }
                                    }
                                    break label124;
                                }

                                label107:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7x)) {
                                        case 31784322:
                                            var7x ^= 1278278428;
                                            break label107;
                                        case 192655594:
                                            break;
                                        case 798773091:
                                            break label107;
                                        case 1019302990:
                                        default:
                                            break label100;
                                    }
                                }

                                byte var4x = (byte)(1312141257 ^ var7x);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1907195466) {
                                    var7x = 135436740 ^ var7x;
                                    return (var4x != 0);
                                }
                                break label124;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1711981391) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1039113957 ^ var7x));

                            int var10000 = 806016464 ^ var7x;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 825864298) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (2048584056 ^ var7x)) {
                                int var13x = 1580394655 ^ var7x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1681577104
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1447951149 ^ var7x)) {
                                    var13x = 219496678 ^ var7x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1907195466
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1429878616 ^ var7x)) {
                                        var13x = 65530887 ^ var7x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 310838264
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (261501582 ^ var7x)) {
                                            var13x = 1787270043 ^ var7x;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    };
                    var48.addParent(var104, var124);
                    var345 = 1048436245 ^ var345;
                    KillAura var49 = this;
                    ModeSetting var50 = var49.bodyPart;
                    KillAura var105 = this;
                    ModeSetting var106 = var105.rotation;
                    Predicate var125 = par0 -> {
                        int var7x = 1216043148 ^ 282053176 ^ 1024339924;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 768994051) {
                            label122: {
                                var7x = 1980887116 ^ var7x;
                                ModeSetting var1x = par0;
                                String var2x = vitxpxksan(m348(), var7x);
                                byte var3x = (byte)((var1x.is(var2x)) ? 1 : 0);
                                label105:
                                if (var3x == (329993516 ^ var7x)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1655019168) {
                                        break label122;
                                    }

                                    var7x ^= 1238583940;
                                    byte var18x = (byte)(1517815721 ^ var7x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -742376126) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -742376126) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1513295040 ^ var7x));

                                        int var15x = 1576915251 ^ var7x;
                                        throw new IllegalAccessException("double");
                                    }

                                    label102:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7x)) {
                                            case 256431277:
                                                var7x ^= 436529013;
                                            case 357933320:
                                                break label102;
                                            case 493475501:
                                            default:
                                                break label105;
                                            case 1233102739:
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7x) != 217166800) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var8x) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7x)) {
                                            case 65472234:
                                                var7x ^= 1109141991;
                                                break;
                                            case 2015072872:
                                                var7x = m362(var7x, 224639863);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 319179216) {
                                        var7x = m362(var7x, 2026210956);
                                        return (var18x != 0);
                                    }
                                    break label122;
                                } else {
                                    label109:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7x)) {
                                            case 102495790:
                                                var7x ^= 1945308505;
                                            case 1187676639:
                                                byte var4x = (byte)(1616396405 ^ var7x);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 46269355) {
                                                    var7x = 452792259 ^ var7x;
                                                    return (var4x != 0);
                                                }
                                                break label109;
                                            case 368653350:
                                                break;
                                            case 2070907924:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -718635597) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (934552641 ^ var7x)
                                                );

                                                int var12x = 1901815828 ^ var7x;
                                                throw new IOException("double");
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 65472234) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (241952644 ^ var7x)) {
                                        int var13x = 227157835 ^ var7x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 46269355
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1619402559 ^ var7x)) {
                                            var13x = 450575081 ^ var7x;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1655019168) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (492707841 ^ var7x)) {
                                    int var16x = 774439420 ^ var7x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 319179216
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (910756983 ^ var7x)) {
                                        var16x = 1756678978 ^ var7x;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        } else {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 768994051) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1588049304 ^ var7x));

                            int var10000 = 1955020542 ^ var7x;
                            throw new RuntimeException("double");
                        }
                    };
                    var50.addParent(var106, var125);
                    var345 = 504570806 ^ var345;
                    KillAura var51 = this;
                    NumberSetting var52 = var51.rotationSpeed;
                    KillAura var107 = this;
                    ModeSetting var108 = var107.rotation;
                    Predicate var126 = par0 -> {
                        int var9x;
                        label108: {
                            var9x = 492007589 ^ 153325577 ^ 1024339924;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1274444737) {
                                var9x = 1553429521 ^ var9x;
                                ModeSetting var1x = par0;
                                String var2x = vitxpxksan(m347(), var9x);
                                byte var3x = (byte)((var1x.is(var2x)) ? 1 : 0);
                                if (var3x != (1978252137 ^ var9x)) {
                                    var9x = m362(var9x, 353523209);
                                    byte var19x = (byte)(1627123040 ^ var9x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 132082435) {
                                        var9x = 844059318 ^ var9x;
                                        return (var19x != 0);
                                    }
                                } else {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1353852085) {
                                        break label108;
                                    }

                                    var9x ^= 982430749;
                                    byte var4x = (byte)(1332154229 ^ var9x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 2067299234) {
                                        break label108;
                                    }

                                    var9x = 1406798532 ^ var9x;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x) != 128853944) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var8x) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9x)) {
                                            case -437768832:
                                                var9x = 1811328970 ^ var9x;
                                                break;
                                            case -412975117:
                                                var9x = 195552644 ^ var9x;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1168288813) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -437768832) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (454374682 ^ var9x)) {
                                                    int var10000 = 866724003 ^ var9x;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1168288813
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x)
                                                            == (737738492 ^ var9x)) {
                                                        var10000 = 182448731 ^ var9x;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    label100:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x)) {
                                            case 119729415:
                                                var9x = 637474220 ^ var9x;
                                                return (var4x != 0);
                                            case 244971259:
                                                return (var4x != 0);
                                            case 667223289:
                                            default:
                                                break label100;
                                            case 1354189911:
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -412975117) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (798330631 ^ var9x)) {
                                    int var16x = 795819147 ^ var9x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1274444737
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (40332031 ^ var9x)) {
                                        var16x = 1618625568 ^ var9x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 132082435
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (621693236 ^ var9x)) {
                                            var16x = 996189341 ^ var9x;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 2067299234) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (914511961 ^ var9x)) {
                                int var14x = 1558083767 ^ var9x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1353852085
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (673977723 ^ var9x)) {
                                    var14x = 2131899616 ^ var9x;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    };
                    var52.addParent(var108, var126);
                    var345 = 706626828 ^ var345;
                    KillAura var53 = this;
                    ModeSetting var54 = var53.noiseMode;
                    KillAura var109 = this;
                    ModeSetting var110 = var109.rotation;
                    Predicate var127 = par0 -> {
                        int var9x;
                        label88: {
                            var9x = 1481362782 ^ 278426599 ^ 1024339924;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1360229525) {
                                var9x = 919487591 ^ var9x;
                                ModeSetting var1x = par0;
                                String var2x = vitxpxksan(m346(), var9x);
                                byte var3x = (byte)((var1x.is(var2x)) ? 1 : 0);
                                if (var3x != (1125373194 ^ var9x)) {
                                    var9x ^= 1243937823;
                                    byte var20x = (byte)(154609941 ^ var9x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1236879528) {
                                        var9x = 790472937 ^ var9x;
                                        return (var20x != 0);
                                    }
                                    break label88;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 413050962) {
                                    break label88;
                                }

                                var9x ^= 873446778;
                                byte var4x = (byte)(1998350449 ^ var9x);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1193065597) {
                                    break label88;
                                }

                                var9x = m362(var9x, 186877462);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x) != 12296666) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var8x) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9x)) {
                                        case -1005379517:
                                            var9x = 1803769341 ^ var9x;
                                            break;
                                        case -503352525:
                                            var9x = 1866391443 ^ var9x;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1744203864) {
                                    var9x = 892055561 ^ var9x;
                                    return (var4x != 0);
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 827592673) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1894209582 ^ var9x)) {
                                    int var10000 = 414962278 ^ var9x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1360229525
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (139317766 ^ var9x)) {
                                        var10000 = 1608254744 ^ var9x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1744203864
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1530340113 ^ var9x)) {
                                            var10000 = 1640974600 ^ var9x;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -503352525) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (14116594 ^ var9x)) {
                                int var15x = 1798885121 ^ var9x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 413050962
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1055790069 ^ var9x)) {
                                    var15x = 1847071075 ^ var9x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1236879528
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1291813936 ^ var9x)) {
                                        var15x = 1237173154 ^ var9x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1005379517
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (732649828 ^ var9x)) {
                                            var15x = 2082767422 ^ var9x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1193065597
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (845759948 ^ var9x)) {
                                                var15x = 504786759 ^ var9x;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    };
                    var54.addParent(var110, var127);
                    var345 = 2120676209 ^ var345;
                    KillAura var55 = this;
                    BooleanSetting var56 = var55.gcdFix;
                    KillAura var111 = this;
                    BooleanSetting var112 = var111.advanced;
                    KillAura var128 = this;
                    Predicate var129 = par0 -> {
                        int var9x = 1977467645 ^ 1968714178 ^ 192584808;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1610316472) {
                            label123: {
                                var9x = 2099751586 ^ var9x;
                                BooleanSetting var2x = par0;
                                byte var3x = (byte)((var2x.isEnabled()) ? 1 : 0);
                                if (var3x != (1993917941 ^ var9x)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1228525653) {
                                        break label123;
                                    }

                                    var9x ^= 645368721;
                                    KillAura var4x = this;
                                    byte var5x = (byte)((var4x.m334()) ? 1 : 0);
                                    if (var5x != (1353666148 ^ var9x)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -2055572702) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -2055572702) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (1703159882 ^ var9x));

                                            int var17x = 952894862 ^ var9x;
                                            throw new IOException("double");
                                        }

                                        var9x ^= 1634209721;
                                        byte var6x = (byte)(835142108 ^ var9x);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1908797719) {
                                            break label123;
                                        }

                                        var9x = m362(var9x, 2017451106);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x) != 257030234) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var10) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9x)) {
                                                case 1093434161:
                                                    var9x = 2082692622 ^ var9x;
                                                    break;
                                                case 1338306042:
                                                    var9x = 503205079 ^ var9x;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1607038142) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1607038142) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (1412046132 ^ var9x)
                                                );

                                                int var16x = 142391544 ^ var9x;
                                                throw new RuntimeException("double");
                                            }
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x)) {
                                                case 47014335:
                                                    var9x = 1911277438 ^ var9x;
                                                    return (var6x != 0);
                                                case 92306251:
                                                    return (var6x != 0);
                                                case 920243718:
                                                    break;
                                                case 1413226177:
                                                default:
                                                    break label123;
                                            }
                                        }
                                    }

                                    label104:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9x)) {
                                            case 196657529:
                                                break label104;
                                            case 206829390:
                                                var9x ^= 2060691596;
                                                break label104;
                                            case 864014000:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 1338306042) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (1882762352 ^ var9x)
                                                );

                                                int var15x = 878241739 ^ var9x;
                                                throw new IllegalAccessException("double");
                                            case 1921732578:
                                        }
                                    }
                                } else {
                                    var9x = m362(var9x, 1554260765);
                                }

                                byte var21x = (byte)(712828648 ^ var9x);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1407661889) {
                                    var9x = 261222654 ^ var9x;
                                    return (var21x != 0);
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != -1908797719) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (382280341 ^ var9x)) {
                                    int var18x = 1230365616 ^ var9x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == -1228525653
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1323438897 ^ var9x)) {
                                        var18x = 526341491 ^ var9x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == 1407661889
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) == (1862597568 ^ var9x)) {
                                            var18x = 1605544904 ^ var9x;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        } else {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != 1610316472) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9x) != (556546351 ^ var9x));

                            int var10000 = 94552991 ^ var9x;
                            throw new IOException("double");
                        }
                    };
                    var56.addParent(var112, var129);
                    var345 = 1643429372 ^ var345;
                    KillAura var57 = this;
                    ModeSetting var58 = var57.critMode;
                    KillAura var113 = this;
                    BooleanSetting var114 = var113.advanced;
                    Predicate var130 = ParentAttribute.BOOLEAN_CONDITION;
                    var58.addParent(var114, var130);
                    var345 = 842200850 ^ var345;
                    KillAura var59 = this;
                    BooleanSetting var60 = var59.criticalSprint;
                    KillAura var115 = this;
                    BooleanSetting var116 = var115.advanced;
                    Predicate var131 = ParentAttribute.BOOLEAN_CONDITION;
                    var60.addParent(var116, var131);
                    var345 = 106479791 ^ var345;
                    KillAura var61 = this;
                    ModeSetting var62 = var61.f516;
                    KillAura var117 = this;
                    BooleanSetting var118 = var117.esp;
                    Predicate var132 = ParentAttribute.BOOLEAN_CONDITION;
                    var62.addParent(var118, var132);
                    var345 = 2107994372 ^ var345;
                    KillAura var63 = this;
                    byte var119 = 23;
                    Setting[] var120 = new Setting[var119];
                    byte var160 = 0;
                    KillAura var215 = this;
                    ModeSetting var216 = var215.auraMode;
                    var120[var160] = var216;
                    byte var161 = 1;
                    KillAura var217 = this;
                    NumberSetting var218 = var217.switchDelay;
                    var120[var161] = var218;
                    byte var162 = 2;
                    KillAura var219 = this;
                    ModeSetting var220 = var219.autoBlockMode;
                    var120[var162] = var220;
                    byte var163 = 3;
                    KillAura var221 = this;
                    ModeSetting var222 = var221.bodyPart;
                    var120[var163] = var222;
                    byte var164 = 4;
                    KillAura var223 = this;
                    NumberSetting var224 = var223.minCPS;
                    var120[var164] = var224;
                    byte var165 = 5;
                    KillAura var225 = this;
                    NumberSetting var226 = var225.maxCPS;
                    var120[var165] = var226;
                    byte var166 = 6;
                    KillAura var227 = this;
                    NumberSetting var228 = var227.autoBlockCPS;
                    var120[var166] = var228;
                    byte var167 = 7;
                    KillAura var229 = this;
                    ModeSetting var230 = var229.rotation;
                    var120[var167] = var230;
                    byte var168 = 8;
                    KillAura var231 = this;
                    NumberSetting var232 = var231.rotationSpeed;
                    var120[var168] = var232;
                    byte var169 = 9;
                    KillAura var233 = this;
                    NumberSetting var234 = var233.attackRange;
                    var120[var169] = var234;
                    byte var170 = 10;
                    KillAura var235 = this;
                    ModeSetting var236 = var235.noiseMode;
                    var120[var170] = var236;
                    byte var171 = 11;
                    KillAura var237 = this;
                    BooleanSetting var238 = var237.watchdogKeepSprint;
                    var120[var171] = var238;
                    byte var172 = 12;
                    KillAura var239 = this;
                    BooleanSetting var240 = var239.disableKeepSprintOnKB;
                    var120[var172] = var240;
                    byte var173 = 13;
                    KillAura var241 = this;
                    BooleanSetting var242 = var241.esp;
                    var120[var173] = var242;
                    byte var174 = 14;
                    KillAura var243 = this;
                    ModeSetting var244 = var243.f516;
                    var120[var174] = var244;
                    byte var175 = 15;
                    KillAura var245 = this;
                    GradientColorWheel var246 = var245.f515;
                    var345 = 62517795 ^ var345;
                    ColorSetting var247 = var246.getColorSetting();
                    var120[var175] = var247;
                    byte var176 = 16;
                    KillAura var248 = this;
                    BooleanSetting var249 = var248.raycast;
                    var120[var176] = var249;
                    byte var177 = 17;
                    KillAura var250 = this;
                    BooleanSetting var251 = var250.throughWalls;
                    var120[var177] = var251;
                    byte var178 = 18;
                    KillAura var252 = this;
                    MultipleBoolSetting var253 = var252.targets;
                    var120[var178] = var253;
                    byte var179 = 19;
                    KillAura var254 = this;
                    BooleanSetting var255 = var254.advanced;
                    var120[var179] = var255;
                    byte var180 = 20;
                    KillAura var256 = this;
                    BooleanSetting var257 = var256.gcdFix;
                    var120[var180] = var257;
                    byte var181 = 21;
                    KillAura var258 = this;
                    ModeSetting var259 = var258.critMode;
                    var120[var181] = var259;
                    byte var182 = 22;
                    KillAura var260 = this;
                    BooleanSetting var261 = var260.criticalSprint;
                    var120[var182] = var261;
                    var345 = 2020780903 ^ var345;
                    var63.addSettings(var120);
                    var345 = 1071132857 ^ var345;
                    return;
                case 1637162729:
                    break;
                case 1842696471:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public void onEnable() {
        int var22 = 915915204 ^ 887861002 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1211602224) {
            var22 = 390691645 ^ var22;
            KillAura var1 = this;
            var1.onEnable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -226734888) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -226734888) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (2004440089 ^ var22));

                int var39 = 2119102699 ^ var22;
                throw new IOException("double");
            }

            var22 = 842675112 ^ var22;
            Object var4 = null;
            target = (EntityLivingBase)var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1672335769) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1672335769) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1386589524 ^ var22));

                int var38 = 878331964 ^ var22;
                throw new IllegalAccessException("double");
            }

            var22 = 306018461 ^ var22;
            byte var5 = (byte)(1044955822 ^ var22);
            blocking = (var5 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -230288015) {
                var22 = 120755778 ^ var22;
                byte var6 = (byte)(964318444 ^ var22);
                attacking = (var6 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -875387039) {
                    var22 = 531778426 ^ var22;
                    KillAura var7 = this;
                    long var2 = 0L;
                    var7.f499 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 910228657) {
                        var22 ^= 348717028;
                        KillAura var8 = this;
                        BlockingManager var9 = var8.f503;
                        var9.reset();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1878588527) {
                            var22 ^= 1550372466;
                            Minecraft var10 = mc;
                            EntityPlayerSP var11 = var10.thePlayer;
                            if (var11 == null) {
                                var22 = m362(var22, 606288869);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1933668355) {
                                var22 = 1707550154 ^ var22;
                                KillAura var12 = this;
                                Minecraft var14 = mc;
                                EntityPlayerSP var15 = var14.thePlayer;
                                float var16 = var15.rotationYaw;
                                var12.f500 = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1568169552) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1568169552) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1739357649 ^ var22));

                                    int var37 = 932352040 ^ var22;
                                    throw new IOException("double");
                                }

                                var22 = 1408266536 ^ var22;
                                KillAura var13 = this;
                                Minecraft var17 = mc;
                                EntityPlayerSP var18 = var17.thePlayer;
                                float var19 = var18.rotationPitch;
                                var13.f501 = var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1023682798) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1023682798) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (485294312 ^ var22));

                                    int var36 = 922732787 ^ var22;
                                    throw new IOException("double");
                                }

                                var22 = 303329031 ^ var22;
                                return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1878588527) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1738004682 ^ var22)) {
                            int var33 = 857355938 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1933668355
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (705700859 ^ var22)) {
                                var33 = 572123059 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 910228657
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1470105817 ^ var22)) {
                                    var33 = 1953248 ^ var22;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -875387039) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (68319020 ^ var22));

                int var32 = 1506234052 ^ var22;
                throw new IOException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -230288015) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (248190476 ^ var22)) {
                int var10000 = 1726710880 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1211602224
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (700330319 ^ var22)) {
                    var10000 = 1778160037 ^ var22;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var14;
        label88: {
            var14 = 1710714751 ^ 769047465 ^ 192584808;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 450512370) {
                var14 = 2059315900 ^ var14;
                KillAura var1 = this;
                var1.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -818999279) {
                    break label88;
                }

                var14 = 2107481688 ^ var14;
                KillAura var3 = this;
                BlockingManager var4 = var3.f503;
                var4.reset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 600040146) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 600040146) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (753613137 ^ var14));

                    int var24 = 1977714613 ^ var14;
                    throw new RuntimeException("double");
                }

                var14 = 1965313283 ^ var14;
                Object var5 = null;
                target = (EntityLivingBase)var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1964930359) {
                    var14 ^= 1158154030;
                    KillAura var6 = this;
                    Object var2 = null;
                    var6.f518 = (EntityLivingBase)var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1566460997) {
                        var14 = 927254781 ^ var14;
                        byte var7 = (byte)(1125187210 ^ var14);
                        blocking = (var7 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 411563090) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 411563090) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (37424433 ^ var14));

                            int var23 = 1320861061 ^ var14;
                            throw new IOException("double");
                        }

                        var14 = 1688797576 ^ var14;
                        byte var8 = (byte)(666500866 ^ var14);
                        attacking = (var8 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1037039633) {
                            var14 = 1475101842 ^ var14;
                            KillAura var9 = this;
                            Object var10 = null;
                            var9.setSuffix((String)var10);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -2102535037) {
                                var14 = 1745876041 ^ var14;
                                return;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2102535037) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1255444629 ^ var14));

                            int var22 = 1120952946 ^ var14;
                            throw new IllegalAccessException("double");
                        }
                        break label88;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1964930359) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2130250911 ^ var14)) {
                    int var10000 = 1375038582 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 450512370
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (236255117 ^ var14)) {
                        var10000 = 292122796 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1026392376
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1408912621 ^ var14)) {
                            var10000 = 1673458438 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1566460997
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1477040331 ^ var14)) {
                                var10000 = 1600039617 ^ var14;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1037039633) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (634681103 ^ var14)) {
                int var25 = 1668202622 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -818999279
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2122209146 ^ var14)) {
                    var25 = 991913381 ^ var14;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var12 = 2036689985 ^ 1126960414 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1986008647) {
            var12 ^= 2036983884;
            KillAura var2 = this;
            byte var3 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var3 == (1213863291 ^ var12)) {
                var12 = 919668790 ^ var12;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1120971738) {
                var12 ^= 1489816980;
                Minecraft var4 = mc;
                EntityPlayerSP var5 = var4.thePlayer;
                if (var5 != null) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 2381017:
                                var12 ^= 1031746289;
                            case 1265585123:
                                TickEvent var6 = par0;
                                byte var7 = (byte)((var6.isPost()) ? 1 : 0);
                                if (var7 == (770304542 ^ var12)) {
                                    var12 = m362(var12, 1676724556);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1867469041) {
                                    var12 = 1557493729 ^ var12;
                                    KillAura var8 = this;
                                    BlockingManager var9 = var8.f503;
                                    var9.tickPostHeal();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1981485061) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1981485061) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (2041975844 ^ var12));

                                        int var21 = 1631026713 ^ var12;
                                        throw new IllegalAccessException("double");
                                    }

                                    var12 = 1059438253 ^ var12;
                                    return;
                                }
                            case 1392586105:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1867469041) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (200131642 ^ var12));

                                int var20 = 547505844 ^ var12;
                                throw new RuntimeException("double");
                            case 1527802711:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -2068396168) {
                    var12 = 1847444898 ^ var12;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2068396168) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (16163150 ^ var12)) {
                int var10000 = 1440551155 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1986008647
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (447187672 ^ var12)) {
                    var10000 = 1579306756 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1120971738
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (824003576 ^ var12)) {
                        var10000 = 824851457 ^ var12;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var45;
        label319: {
            label318: {
                label317: {
                    label316: {
                        label315: {
                            label328: {
                                var45 = 268909673 ^ 370862994 ^ 192584808;
                                label284:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1798986904) {
                                    var45 = 988857668 ^ var45;
                                    Minecraft var2 = mc;
                                    EntityPlayerSP var4 = var2.thePlayer;
                                    if (var4 == null) {
                                        var45 = 1907953026 ^ var45;
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1128499527) {
                                        break label328;
                                    }

                                    var45 ^= 1709596969;
                                    Minecraft var5 = mc;
                                    WorldClient var6 = var5.theWorld;
                                    if (var6 == null) {
                                        var45 = m362(var45, 341798059);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1819312142) {
                                        break label315;
                                    }

                                    var45 ^= 502441439;
                                    KillAura var7 = this;
                                    byte var8 = (byte)((var7.isEnabled()) ? 1 : 0);
                                    if (var8 == (1334004257 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 2082099466) {
                                            var45 = 162384244 ^ var45;
                                            return;
                                        }
                                        break label328;
                                    }

                                    label311:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                            case 168693788:
                                                var45 ^= 787936962;
                                            case 1120583777:
                                                break label311;
                                            case 1531208805:
                                            default:
                                                break label316;
                                            case 1835568647:
                                        }
                                    }

                                    Location var9 = par0;
                                    byte var10 = var9.isPost();
                                    if (var10 != (1635106019 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 195946267) {
                                            var45 = 965745572 ^ var45;
                                            return;
                                        }
                                        break label328;
                                    }

                                    label303:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                            case 104078258:
                                            default:
                                                break label317;
                                            case 215252098:
                                                var45 ^= 652902886;
                                            case 438065640:
                                                break label303;
                                            case 1152527300:
                                        }
                                    }

                                    Client var11 = Client.INSTANCE;
                                    Class<Scaffold> var3 = Scaffold.class;
                                    byte var12 = (byte)((var11.isEnabled(var3)) ? 1 : 0);
                                    if (var12 != (1201618181 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1023010858) {
                                            var45 = 38853185 ^ var45;
                                            return;
                                        }
                                        break label315;
                                    }

                                    var45 = m362(var45, 2063265227);
                                    KillAura var13 = this;
                                    KillAura var33 = this;
                                    ModeSetting var34 = var33.auraMode;
                                    String var35 = var34.getMode();
                                    var13.setSuffix(var35);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -349272463) {
                                        break label318;
                                    }

                                    var45 = 2074548406 ^ var45;
                                    byte var14 = (byte)(1187170424 ^ var45);
                                    attacking = (var14 != 0);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 907428802) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -953337286) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (776079416 ^ var45)) {
                                                int var69 = 363345681 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 907428802
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (150469272 ^ var45)) {
                                                    var69 = 2102710522 ^ var45;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var45 = 772293955 ^ var45;
                                    KillAura var15 = this;
                                    var15.m323();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1179937243) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1179937243) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1036014214 ^ var45));

                                        int var68 = 574582970 ^ var45;
                                        throw new RuntimeException("double");
                                    }

                                    var45 = 1125063851 ^ var45;
                                    EntityLivingBase var16 = target;
                                    if (var16 != null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1579977857) {
                                            break label316;
                                        }

                                        var45 ^= 173266442;
                                        Minecraft var17 = mc;
                                        GuiScreen var18 = var17.currentScreen;
                                        byte var19 = (byte)((var18 instanceof GuiContainer) ? 1 : 0);
                                        if (var19 == (563496858 ^ var45)) {
                                            var45 ^= 1418543711;
                                            KillAura var20 = this;
                                            Location var36 = par0;
                                            var20.m324(var36);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1462227413) {
                                                var45 = 143477566 ^ var45;
                                                return;
                                            }
                                            break label317;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 213007569) {
                                            break label316;
                                        }

                                        var45 ^= 615633587;
                                    } else {
                                        label292:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                case 80667074:
                                                    var45 ^= 786564281;
                                                case 842039756:
                                                    break label292;
                                                case 1075626449:
                                                default:
                                                    break label319;
                                                case 1258408701:
                                            }
                                        }
                                    }

                                    KillAura var21 = this;
                                    Location var37 = par0;
                                    float var38 = var37.getYaw();
                                    var21.f500 = var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 691841352) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 691841352) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1773156093 ^ var45));

                                        int var67 = 218085952 ^ var45;
                                        throw new RuntimeException("double");
                                    }

                                    var45 = 42323289 ^ var45;
                                    KillAura var22 = this;
                                    Location var39 = par0;
                                    float var40 = var39.getPitch();
                                    var22.f501 = var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1024639872) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1024639872) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (640917805 ^ var45));

                                        int var66 = 1809563502 ^ var45;
                                        throw new RuntimeException("double");
                                    }

                                    var45 = 556386566 ^ var45;
                                    Minecraft var23 = mc;
                                    GuiScreen var24 = var23.currentScreen;
                                    byte var25 = (byte)((var24 instanceof GuiContainer) ? 1 : 0);
                                    if (var25 != (646680950 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 878480305) {
                                            break label284;
                                        }

                                        var45 = 1226771360 ^ var45;
                                        KillAura var26 = this;
                                        BlockingManager var27 = var26.f503;
                                        var27.clearBlockAndRelease();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 2091177651) {
                                            break label319;
                                        }

                                        var45 = 265393753 ^ var45;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 176531472) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var44) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                                case -116546544:
                                                    var45 = 1242430323 ^ var45;
                                                    break;
                                                case 36201595:
                                                    var45 = 896091006 ^ var45;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1453162614) {
                                            break label316;
                                        }

                                        var45 = m362(var45, 1340624740);
                                    } else {
                                        var45 = m362(var45, 223319323);
                                        KillAura var31 = this;
                                        BlockingManager var32 = var31.f503;
                                        var32.disengage();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1579164521) {
                                            break label318;
                                        }

                                        var45 = 822084856 ^ var45;
                                    }

                                    KillAura var28 = this;
                                    BlockingManager var29 = var28.f503;
                                    boolean var30 = var29.isBlockingVisual();
                                    blocking = var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -702544728) {
                                        var45 = 601706058 ^ var45;
                                        return;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -926255367) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (357703610 ^ var45)) {
                                        int var61 = 1296221945 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -323848229
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (144747472 ^ var45)) {
                                            var61 = 1371241114 ^ var45;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 878480305
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (797631400 ^ var45)) {
                                                var61 = 532080455 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1798986904
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1175321506 ^ var45)
                                                    )
                                                 {
                                                    var61 = 1757922407 ^ var45;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -702544728
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                            == (1551792695 ^ var45)) {
                                                        var61 = 1719876682 ^ var45;
                                                        throw new IllegalAccessException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1128499527) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (264539373 ^ var45)) {
                                    int var79 = 1680589841 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 195946267
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (219717565 ^ var45)) {
                                        var79 = 185811754 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 2082099466
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (495258607 ^ var45)) {
                                            var79 = 2145740471 ^ var45;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1819312142) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1362433029 ^ var45)) {
                                int var76 = 1430455546 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1023010858
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2037143343 ^ var45)) {
                                    var76 = 1447192313 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 780089890
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1923830409 ^ var45)) {
                                        var76 = 627741701 ^ var45;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1579977857) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (15761181 ^ var45)) {
                            int var10000 = 338551125 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1453162614
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (23064053 ^ var45)) {
                                var10000 = 671406179 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 213007569
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (974593494 ^ var45)) {
                                    var10000 = 2036616272 ^ var45;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 829692586) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1945323792 ^ var45)) {
                        int var73 = 564100855 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1462227413
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1686338924 ^ var45)) {
                            var73 = 1401932902 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -116546544
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1127991439 ^ var45)) {
                                var73 = 315948908 ^ var45;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1579164521) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2024088305 ^ var45)) {
                    int var71 = 740274768 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -349272463
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (777199855 ^ var45)) {
                        var71 = 1593184292 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 2091177651) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1716871805 ^ var45));

        int var60 = 251929229 ^ var45;
        throw new IllegalAccessException("double");
    }

    private void m323() {
        int var110;
        label499: {
            label448: {
                label447: {
                    label500: {
                        label445: {
                            label444: {
                                label470: {
                                    var110 = 730558133 ^ 1324659692 ^ 192584808;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1881803147) {
                                        var110 = 1554364991 ^ var110;
                                        KillAura var1 = this;
                                        KillAura var2 = this;
                                        BooleanSetting var56 = var2.animals;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1794647951) {
                                            break label470;
                                        }

                                        var110 = 1353506484 ^ var110;
                                        boolean var57 = var56.isEnabled();
                                        KillAura var3 = this;
                                        BooleanSetting var90 = var3.monsters;
                                        boolean var91 = var90.isEnabled();
                                        KillAura var4 = this;
                                        BooleanSetting var96 = var4.invisible;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 274804179) {
                                            break label444;
                                        }

                                        var110 = 177342506 ^ var110;
                                        boolean var97 = var96.isEnabled();
                                        KillAura var5 = this;
                                        BooleanSetting var98 = var5.throughWalls;
                                        boolean var99 = var98.isEnabled();
                                        KillAura var6 = this;
                                        float var100 = var6.m335();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1156672643) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 135467307) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (2140915333 ^ var110)) {
                                                    int var145 = 1418346198 ^ var110;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1156672643
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                            == (1694317897 ^ var110)) {
                                                        var145 = 1845419253 ^ var110;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var110 = 2016182194 ^ var110;
                                        List var58 = AuraTargetUtils.getTargets(var57, var91, var97, var99, var100);
                                        var1.f496 = var58;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -2053992176) {
                                            var110 = 1967315046 ^ var110;
                                            KillAura var10 = this;
                                            ModeSetting var11 = var10.auraMode;
                                            String var59 = vitxpxksan(m351(), var110);
                                            byte var12 = (byte)((var11.is(var59)) ? 1 : 0);
                                            if (var12 == (1710262852 ^ var110)) {
                                                var110 = m362(var110, 617717302);
                                            } else {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 797200931) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -161140790) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                            == (784698461 ^ var110)) {
                                                            int var120 = 664884804 ^ var110;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 797200931
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    == (1392052609 ^ var110)) {
                                                                var120 = 424198981 ^ var110;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var110 = 2145627398 ^ var110;
                                                KillAura var13 = this;
                                                List var14 = var13.f496;
                                                int var15 = var14.size();
                                                byte var60 = (byte)(437462851 ^ var110);
                                                if (var15 <= var60) {
                                                    label417:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                            case 42272284:
                                                                var110 ^= 1530016560;
                                                            case 1420404245:
                                                                break label417;
                                                            case 1716317795:
                                                                break;
                                                            case 1858619289:
                                                            default:
                                                                break label448;
                                                        }
                                                    }
                                                } else {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -795264496) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -795264496
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                != (1275762235 ^ var110)
                                                        );

                                                        int var119 = 1686534688 ^ var110;
                                                        throw new IOException("double");
                                                    }

                                                    var110 = 702840971 ^ var110;
                                                    ArrayList var16 = new ArrayList();
                                                    ArrayList var7 = var16;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1614987703) {
                                                        break label500;
                                                    }

                                                    var110 ^= 1500089527;
                                                    KillAura var17 = this;
                                                    List var18 = var17.f496;
                                                    Iterator var19 = var18.iterator();
                                                    Iterator var8 = var19;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1425103859) {
                                                        break label500;
                                                    }

                                                    var110 = 900955026 ^ var110;

                                                    while (true) {
                                                        Iterator var20 = var8;
                                                        byte var21 = (byte)((var20.hasNext()) ? 1 : 0);
                                                        if (var21 == (1596805356 ^ var110)) {
                                                            var110 = m362(var110, 2055702789);
                                                            KillAura var29 = this;
                                                            ArrayList var68 = var7;
                                                            var29.f496 = var68;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 760663881) {
                                                                break label500;
                                                            }

                                                            var110 = 1686883739 ^ var110;
                                                            break;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -110459038) {
                                                            break label470;
                                                        }

                                                        var110 = 874835339 ^ var110;
                                                        Iterator var22 = var8;
                                                        Object var23 = var22.next();
                                                        EntityLivingBase var24 = (EntityLivingBase)var23;
                                                        EntityLivingBase var9 = var24;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1481501499) {
                                                            break label500;
                                                        }

                                                        var110 = 1213150435 ^ var110;
                                                        EntityLivingBase var25 = var9;
                                                        KillAura var61 = this;
                                                        NumberSetting var62 = var61.attackRange;
                                                        Double var63 = var62.getValue();
                                                        double var64 = var63;
                                                        float var66 = (float)var64;
                                                        byte var26 = (byte)((AuraTargetUtils.isEntityWithinRange(var25, var66)) ? 1 : 0);
                                                        if (var26 != (591825284 ^ var110)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 439634977) {
                                                                break label499;
                                                            }

                                                            var110 = 826850562 ^ var110;
                                                            ArrayList var27 = var7;
                                                            EntityLivingBase var67 = var9;
                                                            boolean var28 = var27.add(var67);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                != -1871600592) {
                                                                break label500;
                                                            }

                                                            var110 = 1305073108 ^ var110;
                                                        } else {
                                                            label394:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                                    case 26527261:
                                                                        break label394;
                                                                    case 72911145:
                                                                        var110 ^= 2088855766;
                                                                        break label394;
                                                                    case 106650593:
                                                                        break;
                                                                    case 496784218:
                                                                    default:
                                                                        break label445;
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -29422958) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != -29422958
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    != (455861152 ^ var110)
                                                            );

                                                            int var10000 = 1897380902 ^ var110;
                                                            throw new IOException("double");
                                                        }

                                                        var110 = 726907481 ^ var110;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var110) != 31393009) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var105) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var110)) {
                                                                case -1746732877:
                                                                    var110 = 768252785 ^ var110;
                                                                    break;
                                                                case -1532831653:
                                                                    var110 = 732077932 ^ var110;
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -105503942
                                                                )
                                                             {
                                                                break label444;
                                                            }

                                                            var110 = m362(var110, 1807499);
                                                        }
                                                    }
                                                }
                                            }

                                            KillAura var30 = this;
                                            List var31 = var30.f496;
                                            byte var32 = (byte)((var31.isEmpty()) ? 1 : 0);
                                            if (var32 != (1092686962 ^ var110)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 151561106) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 151561106) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                            != (1782697932 ^ var110)
                                                    );

                                                    int var144 = 1915748875 ^ var110;
                                                    throw new RuntimeException("double");
                                                }

                                                var110 = 2003731607 ^ var110;
                                                Object var33 = null;
                                                target = (EntityLivingBase)var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1300461783) {
                                                    break label447;
                                                }

                                                var110 = 264767719 ^ var110;
                                                KillAura var34 = this;
                                                byte var69 = (byte)(965187586 ^ var110);
                                                var34.f498 = var69;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -868433903) {
                                                    var110 = 804143863 ^ var110;
                                                    return;
                                                }
                                                break label500;
                                            }

                                            var110 = m362(var110, 236194128);
                                            KillAura var35 = this;
                                            ModeSetting var36 = var35.auraMode;
                                            String var70 = vitxpxksan(m352(), var110);
                                            byte var37 = (byte)((var36.is(var70)) ? 1 : 0);
                                            if (var37 == (1328880930 ^ var110)) {
                                                var110 = 1895127655 ^ var110;
                                                KillAura var43 = this;
                                                int var44 = var43.f498;
                                                KillAura var73 = this;
                                                List var74 = var73.f496;
                                                int var75 = var74.size();
                                                if (var44 >= var75) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -33408471) {
                                                        break label447;
                                                    }

                                                    var110 = 987295490 ^ var110;
                                                    KillAura var45 = this;
                                                    byte var76 = (byte)(85502023 ^ var110);
                                                    var45.f498 = var76;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 684016184) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 684016184
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                != (578669193 ^ var110)
                                                        );

                                                        int var128 = 1978751725 ^ var110;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var110 = 19321816 ^ var110;
                                                } else {
                                                    var110 = m362(var110, 1006517466);
                                                }

                                                KillAura var46 = this;
                                                TimerUtil var47 = var46.f497;
                                                KillAura var77 = this;
                                                NumberSetting var78 = var77.switchDelay;
                                                Double var79 = var78.getValue();
                                                double var80 = var79;
                                                long var82 = (long)var80;
                                                byte var48 = (byte)((var47.hasTimeElapsed(var82)) ? 1 : 0);
                                                if (var48 != (71203743 ^ var110)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 569629944) {
                                                        break label445;
                                                    }

                                                    var110 = 1829113346 ^ var110;
                                                    KillAura var49 = this;
                                                    KillAura var84 = this;
                                                    int var85 = var84.f498;
                                                    byte var92 = (byte)(1765307804 ^ var110);
                                                    int var86 = var85 + var92;
                                                    KillAura var93 = this;
                                                    List var94 = var93.f496;
                                                    int var95 = var94.size();
                                                    int var87 = var86 % var95;
                                                    var49.f498 = var87;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1237560555) {
                                                        break label500;
                                                    }

                                                    var110 = 1214708824 ^ var110;
                                                    KillAura var50 = this;
                                                    TimerUtil var51 = var50.f497;
                                                    var51.reset();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 183782953) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 183782953
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                != (141208968 ^ var110)
                                                        );

                                                        int var129 = 1708768724 ^ var110;
                                                        throw new IOException("double");
                                                    }

                                                    var110 = 1646693888 ^ var110;
                                                } else {
                                                    var110 = 1195801690 ^ var110;
                                                }

                                                KillAura var52 = this;
                                                List var53 = var52.f496;
                                                KillAura var88 = this;
                                                int var89 = var88.f498;
                                                Object var54 = var53.get(var89);
                                                EntityLivingBase var55 = (EntityLivingBase)var54;
                                                target = var55;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 465583658) {
                                                    var110 = 498377276 ^ var110;
                                                    return;
                                                }
                                                break label470;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 2041112850) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 2041112850) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (1948511379 ^ var110)
                                                );

                                                int var127 = 2070363483 ^ var110;
                                                throw new IOException("double");
                                            }

                                            var110 = 1429958206 ^ var110;
                                            KillAura var38 = this;
                                            List var39 = var38.f496;
                                            byte var71 = (byte)(437154588 ^ var110);
                                            Object var40 = var39.get(var71);
                                            EntityLivingBase var41 = (EntityLivingBase)var40;
                                            target = var41;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -797730592) {
                                                break label500;
                                            }

                                            var110 = 1755186600 ^ var110;
                                            KillAura var42 = this;
                                            byte var72 = (byte)(1922070196 ^ var110);
                                            var42.f498 = var72;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1803307613) {
                                                break label448;
                                            }

                                            label359:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                    case 234329964:
                                                        var110 ^= 1080656211;
                                                    case 430682506:
                                                        break label359;
                                                    case 685853163:
                                                        break;
                                                    case 741527762:
                                                    default:
                                                        break label499;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var110) != 46424758) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var104) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var110)) {
                                                    case -1747992775:
                                                        var110 = 1317505149 ^ var110;
                                                        break;
                                                    case 135467307:
                                                        var110 = m362(var110, 494673343);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -470549293) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                        case 20278084:
                                                            var110 = 582146659 ^ var110;
                                                            return;
                                                        case 968071199:
                                                        default:
                                                            break label447;
                                                        case 1248636623:
                                                            return;
                                                        case 1529112918:
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1881803147) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1299377049 ^ var110)) {
                                            int var123 = 1497806583 ^ var110;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -2053992176
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (410261392 ^ var110)) {
                                                var123 = 283106470 ^ var110;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -470549293
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                        == (1166761797 ^ var110)) {
                                                    var123 = 1528384936 ^ var110;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1794647951) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (713557293 ^ var110)) {
                                        int var150 = 370995352 ^ var110;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 465583658
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (988507063 ^ var110)) {
                                            var150 = 695743155 ^ var110;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -110459038
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (881907249 ^ var110)) {
                                                var150 = 1249441606 ^ var110;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1746732877) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (194555192 ^ var110)) {
                                    int var147 = 1480836101 ^ var110;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 274804179
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (480922372 ^ var110)) {
                                        var147 = 499023165 ^ var110;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -105503942
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (757974878 ^ var110)) {
                                            var147 = 470133652 ^ var110;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 569629944) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (1720604373 ^ var110));

                        int var130 = 1520450602 ^ var110;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1871600592) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (835111086 ^ var110)) {
                            int var131 = 344721318 ^ var110;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1425103859
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (752539270 ^ var110)) {
                                var131 = 1146215190 ^ var110;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1481501499
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1999182581 ^ var110)) {
                                    var131 = 607597527 ^ var110;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1237560555
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1014345415 ^ var110)) {
                                        var131 = 817825046 ^ var110;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 760663881
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1753566032 ^ var110)) {
                                            var131 = 1563238114 ^ var110;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -868433903
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1469133556 ^ var110)) {
                                                var131 = 349159377 ^ var110;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -1286678616
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                        == (1118091488 ^ var110)) {
                                                    var131 = 1831445646 ^ var110;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -1747992775
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                            == (148285064 ^ var110)) {
                                                        var131 = 257271038 ^ var110;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -1532831653
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                == (849321353 ^ var110)) {
                                                            var131 = 1630086245 ^ var110;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -797730592
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    == (1457968691 ^ var110)) {
                                                                var131 = 969383878 ^ var110;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        == -1614987703
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        == (586056028 ^ var110)) {
                                                                    var131 = 603088983 ^ var110;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -33408471) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1630923302 ^ var110)) {
                        int var142 = 716376290 ^ var110;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -1300461783
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1197474719 ^ var110)) {
                            var142 = 1541087923 ^ var110;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1803307613) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (2042178584 ^ var110));

            int var126 = 1926597796 ^ var110;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 439634977) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (183695545 ^ var110));

        int var122 = 1768754085 ^ var110;
        throw new RuntimeException("double");
    }

    private void m324(Location par0) {
        int var130;
        label1124: {
            label1017: {
                label1016: {
                    label1110: {
                        label1111: {
                            label1013: {
                                label1012: {
                                    label1011: {
                                        label1010: {
                                            label1009: {
                                                label1008: {
                                                    label1007: {
                                                        label1125: {
                                                            label1004: {
                                                                label1113: {
                                                                    label1002: {
                                                                        label1114: {
                                                                            label1000: {
                                                                                var130 = 613774519
                                                                                    ^ 1294946038
                                                                                    ^ 192584808;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == 369439051) {
                                                                                    var130 = 401132774 ^ var130;
                                                                                    KillAura var2 = this;
                                                                                    long var17 = var2.f499;
                                                                                    long var3 = 0L;
                                                                                    long var216;
                                                                                    int var19 = (var216 = var17 - var3)
                                                                                            == 0L
                                                                                        ? 0
                                                                                        : (var216 < 0L ? -1 : 1);
                                                                                    if (var19 > (1965583055 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1455204741) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -1455204741
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        2127405413
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var215 = 431870948
                                                                                                ^ var130;
                                                                                            throw new IOException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 710698947 ^ var130;
                                                                                        KillAura var20 = this;
                                                                                        long var89 = var20.f499;
                                                                                        long var5 = 50L;
                                                                                        long var91 = var89 - var5;
                                                                                        var20.f499 = var91;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -73373598) {
                                                                                            break label1010;
                                                                                        }

                                                                                        var130 = 2068396302 ^ var130;
                                                                                    } else {
                                                                                        label995:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 50215897:
                                                                                                    var130 ^= 1360355021;
                                                                                                    break label995;
                                                                                                case 475398438:
                                                                                                default:
                                                                                                    break label1000;
                                                                                                case 1550490357:
                                                                                                    break label995;
                                                                                                case 1813842474:
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    EntityLivingBase var21 = target;
                                                                                    double var22 = RotationUtils.distanceToEntity(
                                                                                        var21
                                                                                    );
                                                                                    float var24 = (float)var22;
                                                                                    float var9 = var24;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 568958993) {
                                                                                        break label1114;
                                                                                    }

                                                                                    label1027: {
                                                                                        var130 = 341762061 ^ var130;
                                                                                        KillAura var25 = this;
                                                                                        byte var26 = (byte)((var25.m334()) ? 1 : 0);
                                                                                        if (var26
                                                                                            != (811848719 ^ var130)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -2095144839) {
                                                                                                break label1012;
                                                                                            }

                                                                                            var130 ^= 124543739;
                                                                                            float var27 = var9;
                                                                                            double var28 = var27;
                                                                                            KillAura var108 = this;
                                                                                            double var109 = var108.m336();
                                                                                            double var217;
                                                                                            int var30 = (
                                                                                                        var217 = var28
                                                                                                            - var109
                                                                                                    )
                                                                                                    == 0.0
                                                                                                ? 0
                                                                                                : (
                                                                                                    var217 < 0.0
                                                                                                        ? -1
                                                                                                        : 1
                                                                                                );
                                                                                            if (var30
                                                                                                <= (923776756 ^ var130)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -1199720543) {
                                                                                                    break label1010;
                                                                                                }

                                                                                                var130 = 612254425
                                                                                                    ^ var130;
                                                                                                KillAura var87 = this;
                                                                                                Location var107 = par0;
                                                                                                var87.m337(var107);
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -1685085848) {
                                                                                                    break label1008;
                                                                                                }

                                                                                                label965:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case 95214182:
                                                                                                            var130 ^= 1182796399;
                                                                                                            break label965;
                                                                                                        case 1287910472:
                                                                                                            break;
                                                                                                        case 1307945284:
                                                                                                        default:
                                                                                                            break label1013;
                                                                                                        case 2102747745:
                                                                                                            break label965;
                                                                                                    }
                                                                                                }

                                                                                                try {
                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 109349230) {
                                                                                                        throw null;
                                                                                                    }

                                                                                                    throw new RuntimeException();
                                                                                                } catch (RuntimeException var128) {
                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case -1349520878:
                                                                                                            var130 = 854674307
                                                                                                                ^ var130;
                                                                                                            break;
                                                                                                        case -290787701:
                                                                                                            var130 = 450226192
                                                                                                                ^ var130;
                                                                                                            break;
                                                                                                        default:
                                                                                                            throw new IOException(
                                                                                                                "Error in hash"
                                                                                                            );
                                                                                                    }
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 939896331) {
                                                                                                    break label1017;
                                                                                                }

                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case 126945061:
                                                                                                            var130 ^= 622231802;
                                                                                                            break label1027;
                                                                                                        case 907685395:
                                                                                                        default:
                                                                                                            do {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var130
                                                                                                                        )
                                                                                                                        != -700779054
                                                                                                                ) {
                                                                                                                }
                                                                                                            } while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var130
                                                                                                                    )
                                                                                                                    != (
                                                                                                                        1640187872
                                                                                                                            ^ var130
                                                                                                                    )
                                                                                                            );

                                                                                                            int var148 = 190486396
                                                                                                                ^ var130;
                                                                                                            throw new IllegalAccessException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        case 1145099864:
                                                                                                            break label1027;
                                                                                                        case 1551797187:
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            label981:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 179193207:
                                                                                                        var130 ^= 1825206081;
                                                                                                        break label981;
                                                                                                    case 1387490244:
                                                                                                        break;
                                                                                                    case 1664521011:
                                                                                                    default:
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var130
                                                                                                                    )
                                                                                                                    != -1179342152
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != (
                                                                                                                    1379843872
                                                                                                                        ^ var130
                                                                                                                )
                                                                                                        );

                                                                                                        int var10000 = 442956361
                                                                                                            ^ var130;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    case 1800295930:
                                                                                                        break label981;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            label975:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 115292307:
                                                                                                        break label975;
                                                                                                    case 230775486:
                                                                                                        var130 ^= 1806044602;
                                                                                                        break label975;
                                                                                                    case 825974318:
                                                                                                        break;
                                                                                                    case 1179102470:
                                                                                                    default:
                                                                                                        break label1002;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        KillAura var31 = this;
                                                                                        Location var93 = par0;
                                                                                        float var94 = var93.getYaw();
                                                                                        var31.f500 = var94;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -567358038) {
                                                                                            break label1113;
                                                                                        }

                                                                                        var130 = 1175014819 ^ var130;
                                                                                        KillAura var32 = this;
                                                                                        Location var95 = par0;
                                                                                        float var96 = var95.getPitch();
                                                                                        var32.f501 = var96;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -295395152) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -295395152
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        598443828
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var204 = 1070801256
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 1608163629 ^ var130;
                                                                                    }

                                                                                    KillAura var33 = this;
                                                                                    byte var34 = (byte)((var33.m334()) ? 1 : 0);
                                                                                    float var86;
                                                                                    if (var34 == (1108751675 ^ var130)) {
                                                                                        var130 = 1095358589 ^ var130;
                                                                                        Minecraft var84 = mc;
                                                                                        EntityPlayerSP var85 = var84.thePlayer;
                                                                                        var86 = var85.rotationYaw;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 452946480) {
                                                                                            break label1000;
                                                                                        }

                                                                                        var130 = 530928312 ^ var130;
                                                                                    } else {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 280078810) {
                                                                                            break label1004;
                                                                                        }

                                                                                        var130 = 109399727 ^ var130;
                                                                                        KillAura var35 = this;
                                                                                        var86 = var35.f500;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 614194338) {
                                                                                            break label1016;
                                                                                        }

                                                                                        var130 = m362(var130, 300683118);

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )
                                                                                                != 94808027) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var127) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var130
                                                                                            )) {
                                                                                                case -1409570862:
                                                                                                    var130 = 2010098586
                                                                                                        ^ var130;
                                                                                                    break;
                                                                                                case 1025814170:
                                                                                                    var130 = 1695828659
                                                                                                        ^ var130;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new RuntimeException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 361167617) {
                                                                                            break label1017;
                                                                                        }

                                                                                        label946:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 53908090:
                                                                                                    var130 ^= 1045061790;
                                                                                                    break label946;
                                                                                                case 102737964:
                                                                                                    break;
                                                                                                case 778761913:
                                                                                                    break label946;
                                                                                                case 1739327747:
                                                                                                default:
                                                                                                    break label1124;
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    float var10 = var86;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != -405405712) {
                                                                                        break label1113;
                                                                                    }

                                                                                    var130 ^= 2101863553;
                                                                                    KillAura var36 = this;
                                                                                    byte var37 = (byte)((var36.m334()) ? 1 : 0);
                                                                                    float var40;
                                                                                    if (var37 != (1639799679 ^ var130)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 233495547) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 233495547
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        309161886
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var152 = 715630009
                                                                                                ^ var130;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 586543749 ^ var130;
                                                                                        KillAura var83 = this;
                                                                                        var40 = var83.f501;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 440750034) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 440750034
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        305608264
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var151 = 810879385
                                                                                                ^ var130;
                                                                                            throw new IOException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = m362(var130, 175037688);

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )
                                                                                                != 230345621) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new RuntimeException();
                                                                                        } catch (RuntimeException var126) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var130
                                                                                            )) {
                                                                                                case -28524598:
                                                                                                    var130 = 1738061733
                                                                                                        ^ var130;
                                                                                                    break;
                                                                                                case 1228122130:
                                                                                                    var130 = 1903646046
                                                                                                        ^ var130;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new RuntimeException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -1031208223) {
                                                                                            break label1125;
                                                                                        }

                                                                                        var130 = m362(var130, 811497372);
                                                                                    } else {
                                                                                        label930:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var130
                                                                                            )) {
                                                                                                case 199973937:
                                                                                                    break;
                                                                                                case 224297211:
                                                                                                    var130 ^= 1848569044;
                                                                                                case 875466374:
                                                                                                    Minecraft var38 = mc;
                                                                                                    EntityPlayerSP var39 = var38.thePlayer;
                                                                                                    var40 = var39.rotationPitch;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 2090712408) {
                                                                                                        break label1004;
                                                                                                    }

                                                                                                    var130 ^= 127721579;
                                                                                                    break label930;
                                                                                                case 1573674747:
                                                                                                default:
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -608246150
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != (
                                                                                                                1158947664
                                                                                                                    ^ var130
                                                                                                            )
                                                                                                    );

                                                                                                    int var153 = 1993821288
                                                                                                        ^ var130;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    float var11 = var40;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 1081785856) {
                                                                                        break label1002;
                                                                                    }

                                                                                    var130 = 1154321658 ^ var130;
                                                                                    KillAura var41 = this;
                                                                                    byte var42 = (byte)((var41.m326()) ? 1 : 0);
                                                                                    if (var42 == (1287838522 ^ var130)) {
                                                                                        var130 = 2085992036 ^ var130;
                                                                                        KillAura var48 = this;
                                                                                        byte var49 = (byte)((var48.m325()) ? 1 : 0);
                                                                                        byte var12 = var49;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -2068092175) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -2068092175
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != (
                                                                                                        205533811
                                                                                                            ^ var130
                                                                                                    )
                                                                                            );

                                                                                            int var199 = 1751263413
                                                                                                ^ var130;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var130 = 1223536474 ^ var130;
                                                                                        float var50 = var9;
                                                                                        double var51 = var50;
                                                                                        KillAura var111 = this;
                                                                                        double var112 = var111.m336();
                                                                                        double var218;
                                                                                        int var53 = (
                                                                                                    var218 = var51
                                                                                                        - var112
                                                                                                )
                                                                                                == 0.0
                                                                                            ? 0
                                                                                            : (var218 < 0.0 ? -1 : 1);
                                                                                        byte var88;
                                                                                        if (var53
                                                                                            <= (2021310980 ^ var130)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -1009381341) {
                                                                                                break label1012;
                                                                                            }

                                                                                            var130 = 673577855 ^ var130;
                                                                                            var88 = (byte)(
                                                                                                1348417914 ^ var130
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -2097558566) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != -2097558566
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != (
                                                                                                            1689551242
                                                                                                                ^ var130
                                                                                                        )
                                                                                                );

                                                                                                int var160 = 912422218
                                                                                                    ^ var130;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var130 = 1198107692
                                                                                                ^ var130;

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 217699950) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IOException();
                                                                                            } catch (IOException var125) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case -1179342152:
                                                                                                        var130 = 1157049158
                                                                                                            ^ var130;
                                                                                                        break;
                                                                                                    case -282192045:
                                                                                                        var130 = 774143227
                                                                                                            ^ var130;
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new RuntimeException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -1643253622) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -1643253622
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != (
                                                                                                                395210565
                                                                                                                    ^ var130
                                                                                                            )
                                                                                                    );

                                                                                                    int var159 = 317539036
                                                                                                        ^ var130;
                                                                                                    throw new RuntimeException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }
                                                                                            }

                                                                                            label906:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var130
                                                                                                )) {
                                                                                                    case 38220673:
                                                                                                        var130 ^= 176063462;
                                                                                                    case 369169966:
                                                                                                        break label906;
                                                                                                    case 563757811:
                                                                                                        break;
                                                                                                    case 995695052:
                                                                                                    default:
                                                                                                        break label1114;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            var130 = m362(
                                                                                                var130, 1879146546
                                                                                            );
                                                                                            var88 = (byte)(
                                                                                                142295606 ^ var130
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 1138364848) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != 1138364848
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != (
                                                                                                            297351764
                                                                                                                ^ var130
                                                                                                        )
                                                                                                );

                                                                                                int var198 = 2108114741
                                                                                                    ^ var130;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var130 = 1371832257
                                                                                                ^ var130;
                                                                                        }

                                                                                        byte var13 = var88;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -839258182) {
                                                                                            break label1125;
                                                                                        }

                                                                                        byte var82;
                                                                                        label1034: {
                                                                                            var130 ^= 1814876752;
                                                                                            byte var54 = var12;
                                                                                            if (var54
                                                                                                != (898887591 ^ var130)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -1398833863) {
                                                                                                    break label1016;
                                                                                                }

                                                                                                var130 = 1104054392
                                                                                                    ^ var130;
                                                                                                KillAura var55 = this;
                                                                                                ModeSetting var56 = var55.autoBlockMode;
                                                                                                String var101 = vitxpxksan(
                                                                                                    m353(), var130
                                                                                                );
                                                                                                byte var57 = (byte)((var56.is(
                                                                                                    var101
                                                                                                )) ? 1 : 0);


                                                                                                if (var57
                                                                                                    == (
                                                                                                        1952278495
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -1561641221) {
                                                                                                        break label1012;
                                                                                                    }

                                                                                                    var130 = 307846360
                                                                                                        ^ var130;
                                                                                                    KillAura var58 = this;
                                                                                                    BlockingManager var59 = var58.f503;
                                                                                                    byte var60 = (byte)((var59.canAutoBlock()) ? 1 : 0);
                                                                                                    if (var60
                                                                                                        != (
                                                                                                            1711553287
                                                                                                                ^ var130
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != 807524411
                                                                                                            )
                                                                                                         {
                                                                                                            do {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var130
                                                                                                                        )
                                                                                                                        != 807524411
                                                                                                                ) {
                                                                                                                }
                                                                                                            } while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var130
                                                                                                                    )
                                                                                                                    != (
                                                                                                                        1462943008
                                                                                                                            ^ var130
                                                                                                                    )
                                                                                                            );

                                                                                                            int var162 = 1422837287
                                                                                                                ^ var130;
                                                                                                            throw new IllegalAccessException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }

                                                                                                        var130 = 1722305946
                                                                                                            ^ var130;
                                                                                                        var82 = (byte)(
                                                                                                            11302556
                                                                                                                ^ var130
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != 90420456
                                                                                                            )
                                                                                                         {
                                                                                                            break label1008;
                                                                                                        }

                                                                                                        label876:
                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var130
                                                                                                            )) {
                                                                                                                case 10596255:
                                                                                                                    var130 ^= 747275274;
                                                                                                                    break label876;
                                                                                                                case 864854840:
                                                                                                                default:
                                                                                                                    break label1125;
                                                                                                                case 1695027482:
                                                                                                                    break label876;
                                                                                                                case 2038132406:
                                                                                                            }
                                                                                                        }

                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != 93018658
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new RuntimeException();
                                                                                                        } catch (RuntimeException var124) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var130
                                                                                                            )) {
                                                                                                                case -1265808104:
                                                                                                                    var130 = m362(
                                                                                                                        var130,
                                                                                                                        192343639
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 1631032505:
                                                                                                                    var130 = 834778467
                                                                                                                        ^ var130;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new IOException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -281395296
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var130
                                                                                                                            )
                                                                                                                            != -281395296
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var130
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            1467508598
                                                                                                                                ^ var130
                                                                                                                        )
                                                                                                                );

                                                                                                                int var161 = 998294996
                                                                                                                    ^ var130;
                                                                                                                throw new IOException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }

                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var130
                                                                                                            )) {
                                                                                                                case 52053011:
                                                                                                                    break label1034;
                                                                                                                case 166725263:
                                                                                                                    var130 ^= 1139136316;
                                                                                                                    break label1034;
                                                                                                                case 345078082:
                                                                                                                    break;
                                                                                                                case 1029733182:
                                                                                                                default:
                                                                                                                    break label1004;
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    var130 = 1515894778
                                                                                                        ^ var130;
                                                                                                } else {
                                                                                                    var130 = m362(
                                                                                                        var130,
                                                                                                        1208216354
                                                                                                    );
                                                                                                }
                                                                                            } else {
                                                                                                label890:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case 130979264:
                                                                                                            var130 ^= 164455258;
                                                                                                        case 643159563:
                                                                                                            break label890;
                                                                                                        case 1446078735:
                                                                                                            break;
                                                                                                        case 1894763687:
                                                                                                        default:
                                                                                                            break label1007;
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            var82 = (byte)(
                                                                                                1012829437 ^ var130
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -487299095) {
                                                                                                break label1008;
                                                                                            }

                                                                                            var130 = 1650203701
                                                                                                ^ var130;
                                                                                        }

                                                                                        byte var14 = var82;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -267090366) {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -267090366
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == (
                                                                                                        239512762
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    int var187 = 148956379
                                                                                                        ^ var130;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == -1349520878
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            == (
                                                                                                                1780049033
                                                                                                                    ^ var130
                                                                                                            )) {
                                                                                                        var187 = 613267562
                                                                                                            ^ var130;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var130 = 1902236787 ^ var130;
                                                                                        byte var61 = var14;
                                                                                        byte var15 = var61;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != 2065311193) {
                                                                                            break label1009;
                                                                                        }

                                                                                        var130 = 1086311365 ^ var130;
                                                                                        byte var62 = var15;
                                                                                        if (var62
                                                                                            == (1876725630 ^ var130)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 2128903155) {
                                                                                                break label1010;
                                                                                            }

                                                                                            var130 = 1328670820
                                                                                                ^ var130;
                                                                                            KillAura var63 = this;
                                                                                            BlockingManager var64 = var63.f503;
                                                                                            var64.disengage();
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 124467409) {
                                                                                                break label1016;
                                                                                            }

                                                                                            var130 = 511682512 ^ var130;
                                                                                        } else {
                                                                                            var130 = m362(
                                                                                                var130, 1364086708
                                                                                            );
                                                                                        }

                                                                                        byte var65 = var12;
                                                                                        if (var65
                                                                                            != (1049805002 ^ var130)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != -191494575) {
                                                                                                break label1011;
                                                                                            }

                                                                                            var130 ^= 275768665;
                                                                                            byte var66 = var15;
                                                                                            BlockingManager.PreResult var118;
                                                                                            if (var66
                                                                                                == (788342163 ^ var130)
                                                                                                )
                                                                                             {
                                                                                                var130 = m362(
                                                                                                    var130, 154283023
                                                                                                );
                                                                                                BlockingManager.PreResult var81 = new BlockingManager.PreResult();
                                                                                                var118 = var81;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 1048071393) {
                                                                                                    break label1009;
                                                                                                }

                                                                                                var130 = 1374272553
                                                                                                    ^ var130;
                                                                                            } else {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 2011770009) {
                                                                                                    break label1011;
                                                                                                }

                                                                                                var130 = 2032733753
                                                                                                    ^ var130;
                                                                                                KillAura var67 = this;
                                                                                                BlockingManager var68 = var67.f503;
                                                                                                KillAura var102 = this;
                                                                                                ModeSetting var103 = var102.autoBlockMode;
                                                                                                String var104 = var103.getMode();
                                                                                                byte var114 = var13;
                                                                                                BlockingManager.PreResult var69 = var68.runPre(
                                                                                                    var104,
                                                                                                    (var114 != 0)
                                                                                                );
                                                                                                var118 = var69;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -1096721070) {
                                                                                                    break label1125;
                                                                                                }

                                                                                                var130 = 1226878963
                                                                                                    ^ var130;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != -140238136) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -140238136
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != (
                                                                                                                1763970904
                                                                                                                    ^ var130
                                                                                                            )
                                                                                                    );

                                                                                                    int var168 = 1072428095
                                                                                                        ^ var130;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                label850:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case 200924824:
                                                                                                            var130 ^= 51856743;
                                                                                                            break label850;
                                                                                                        case 1350992745:
                                                                                                            break;
                                                                                                        case 1626530865:
                                                                                                        default:
                                                                                                            break label1110;
                                                                                                        case 1734734631:
                                                                                                            break label850;
                                                                                                    }
                                                                                                }

                                                                                                try {
                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var130
                                                                                                        )
                                                                                                        != 166288267) {
                                                                                                        throw null;
                                                                                                    }

                                                                                                    throw new IOException();
                                                                                                } catch (IOException var123) {
                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                        var130
                                                                                                    )) {
                                                                                                        case -700779054:
                                                                                                            var130 = 504520325
                                                                                                                ^ var130;
                                                                                                            break;
                                                                                                        case -283244048:
                                                                                                            var130 = 1496760577
                                                                                                                ^ var130;
                                                                                                            break;
                                                                                                        default:
                                                                                                            throw new IOException(
                                                                                                                "Error in hash"
                                                                                                            );
                                                                                                    }
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 648544762) {
                                                                                                    break label1007;
                                                                                                }

                                                                                                var130 ^= 854832522;
                                                                                            }

                                                                                            byte var75;
                                                                                            label1040: {
                                                                                                byte var70 = var12;
                                                                                                if (var70
                                                                                                    != (
                                                                                                        1982248373
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var130
                                                                                                        )
                                                                                                        != -1321882197) {
                                                                                                        break label1013;
                                                                                                    }

                                                                                                    var130 = 380963341
                                                                                                        ^ var130;
                                                                                                    KillAura var71 = this;
                                                                                                    float var105 = var10;
                                                                                                    float var115 = var11;
                                                                                                    byte var72 = (byte)((var71.m327(
                                                                                                        var105, var115
                                                                                                    )) ? 1 : 0);


                                                                                                    if (var72
                                                                                                        != (
                                                                                                            1620295608
                                                                                                                ^ var130
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var130
                                                                                                            )
                                                                                                            != 77462979
                                                                                                            )
                                                                                                         {
                                                                                                            break label1110;
                                                                                                        }

                                                                                                        var130 = 1494898403
                                                                                                            ^ var130;
                                                                                                        KillAura var73 = this;
                                                                                                        byte var74 = (byte)((var73.m329()) ? 1 : 0);
                                                                                                        if (var74
                                                                                                            != (
                                                                                                                965339483
                                                                                                                    ^ var130
                                                                                                            )) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -867218727
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var130
                                                                                                                            )
                                                                                                                            != -867218727
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var130
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            1915171131
                                                                                                                                ^ var130
                                                                                                                        )
                                                                                                                );

                                                                                                                int var171 = 84280359
                                                                                                                    ^ var130;
                                                                                                                throw new IOException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }

                                                                                                            var130 = 718098948
                                                                                                                ^ var130;
                                                                                                            var75 = (byte)(
                                                                                                                323271518
                                                                                                                    ^ var130
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -1708795144
                                                                                                                )
                                                                                                             {
                                                                                                                break label1111;
                                                                                                            }

                                                                                                            var130 = m362(
                                                                                                                var130,
                                                                                                                885536571
                                                                                                            );

                                                                                                            try {
                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var130
                                                                                                                    )
                                                                                                                    != 211842957
                                                                                                                    )
                                                                                                                 {
                                                                                                                    throw null;
                                                                                                                }

                                                                                                                throw new IOException();
                                                                                                            } catch (IOException var122) {
                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                    var130
                                                                                                                )) {
                                                                                                                    case -608246150:
                                                                                                                        var130 = m362(
                                                                                                                            var130,
                                                                                                                            1162145261
                                                                                                                        );
                                                                                                                        break;
                                                                                                                    case 1013211937:
                                                                                                                        var130 = 968867142
                                                                                                                            ^ var130;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        throw new IOException(
                                                                                                                            "Error in hash"
                                                                                                                        );
                                                                                                                }
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var130
                                                                                                                )
                                                                                                                != -241596144
                                                                                                                )
                                                                                                             {
                                                                                                                break label1124;
                                                                                                            }

                                                                                                            var130 ^= 518897481;
                                                                                                            break label1040;
                                                                                                        }

                                                                                                        var130 = 825686531
                                                                                                            ^ var130;
                                                                                                    } else {
                                                                                                        label796:
                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var130
                                                                                                            )) {
                                                                                                                case 186524647:
                                                                                                                    var130 ^= 1747758304;
                                                                                                                    break label796;
                                                                                                                case 828690762:
                                                                                                                    break;
                                                                                                                case 1124272556:
                                                                                                                default:
                                                                                                                    break label1111;
                                                                                                                case 1517288804:
                                                                                                                    break label796;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    var130 = 2123998957
                                                                                                        ^ var130;
                                                                                                }

                                                                                                var75 = (byte)(
                                                                                                    146740056 ^ var130
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 1173920448) {
                                                                                                    break label1012;
                                                                                                }

                                                                                                var130 ^= 140614963;
                                                                                            }

                                                                                            byte var16 = var75;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 116683608) {
                                                                                                break label1010;
                                                                                            }

                                                                                            var130 = 90955029 ^ var130;
                                                                                            KillAura var76 = this;
                                                                                            BlockingManager var77 = var76.f503;
                                                                                            BlockingManager.PreResult var106 = var118;
                                                                                            byte var116 = var16;
                                                                                            EntityLivingBase var117 = target;
                                                                                            float var7 = var10;
                                                                                            float var8 = var11;
                                                                                            var77.runPost(
                                                                                                var106,
                                                                                                (var116 != 0),
                                                                                                var117,
                                                                                                var7,
                                                                                                var8
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != 766155760) {
                                                                                                break label1008;
                                                                                            }

                                                                                            var130 = 449372175 ^ var130;
                                                                                        } else {
                                                                                            var130 = m362(
                                                                                                var130, 569340859
                                                                                            );
                                                                                        }

                                                                                        KillAura var78 = this;
                                                                                        BlockingManager var79 = var78.f503;
                                                                                        boolean var80 = var79.isBlockingVisual();
                                                                                        blocking = var80;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == -68314232) {
                                                                                            var130 = 1509541072
                                                                                                ^ var130;
                                                                                            return;
                                                                                        }
                                                                                        break label1010;
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 1712773586) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 1712773586
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != (1590446630 ^ var130)
                                                                                        );

                                                                                        int var158 = 545819653 ^ var130;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var130 = 237872411 ^ var130;
                                                                                    KillAura var43 = this;
                                                                                    Location var97 = par0;
                                                                                    float var98 = var97.getYaw();
                                                                                    var43.f500 = var98;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 393998602) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    != 393998602
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                != (1569812630 ^ var130)
                                                                                        );

                                                                                        int var157 = 1118331893
                                                                                            ^ var130;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var130 = 805526070 ^ var130;
                                                                                    KillAura var44 = this;
                                                                                    Location var99 = par0;
                                                                                    float var100 = var99.getPitch();
                                                                                    var44.f501 = var100;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != -1755242309) {
                                                                                        break label1113;
                                                                                    }

                                                                                    var130 = 261571069 ^ var130;
                                                                                    KillAura var45 = this;
                                                                                    BlockingManager var46 = var45.f503;
                                                                                    var46.clearBlock();
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == -337957037) {
                                                                                        var130 = 2039038170 ^ var130;
                                                                                        byte var47 = (byte)(
                                                                                            82978096 ^ var130
                                                                                        );
                                                                                        blocking = (var47 != 0);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            == 663824768) {
                                                                                            var130 = 656081107 ^ var130;
                                                                                            return;
                                                                                        }
                                                                                        break label1012;
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var130
                                                                                            )
                                                                                            != -337957037
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == (947590963 ^ var130)) {
                                                                                        int var154 = 1163475344
                                                                                            ^ var130;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == -1409570862
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var130
                                                                                                )
                                                                                                == (803263487 ^ var130)
                                                                                            )
                                                                                         {
                                                                                            var154 = 1557680464
                                                                                                ^ var130;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == 369439051
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var130
                                                                                                    )
                                                                                                    == (
                                                                                                        866220060
                                                                                                            ^ var130
                                                                                                    )) {
                                                                                                var154 = 1981700826
                                                                                                    ^ var130;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        != 452946480
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    != (656638897 ^ var130)
                                                                            );

                                                                            int var203 = 276451149 ^ var130;
                                                                            throw new IOException("double");
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    != 568958993
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var130
                                                                                )
                                                                                == (1861239628 ^ var130)) {
                                                                                int var208 = 1638642488 ^ var130;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == -28524598
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var130
                                                                                        )
                                                                                        == (2142476825 ^ var130)) {
                                                                                    var208 = 1242780094 ^ var130;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                != 1081785856
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            != (966274700 ^ var130)
                                                                    );

                                                                    int var200 = 1233450684 ^ var130;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            != -1755242309
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == (1321806353 ^ var130)) {
                                                                        int var205 = 649977317 ^ var130;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == -567358038
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == (226217051 ^ var130)) {
                                                                            var205 = 358062659 ^ var130;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == -405405712
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var130
                                                                                    )
                                                                                    == (1310604412 ^ var130)) {
                                                                                var205 = 14009999 ^ var130;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        != 2090712408
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (264403271 ^ var130)) {
                                                                    int var201 = 1042723304 ^ var130;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == 280078810
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == (528925868 ^ var130)) {
                                                                        var201 = 1402917121 ^ var130;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -839258182
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                == (698608959 ^ var130)) {
                                                                int var194 = 1052342141 ^ var130;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == 1228122130
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == (1742624127 ^ var130)) {
                                                                    var194 = 354390741 ^ var130;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == -1031208223
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == (1019148251 ^ var130)) {
                                                                        var194 = 1185111866 ^ var130;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == -1096721070
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                                == (1802138363 ^ var130)) {
                                                                            var194 = 340118632 ^ var130;
                                                                            throw new RuntimeException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -283244048) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (763058621 ^ var130)) {
                                                            int var166 = 617327744 ^ var130;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 648544762
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (102415762 ^ var130)) {
                                                                var166 = 204491155 ^ var130;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1685085848) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (19839055 ^ var130)) {
                                                        int var189 = 153746636 ^ var130;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 90420456
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                == (1888571519 ^ var130)) {
                                                            var189 = 2136202366 ^ var130;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 766155760
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (477046168 ^ var130)) {
                                                                var189 = 786961541 ^ var130;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == 1013211937
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                        == (1288339026 ^ var130)) {
                                                                    var189 = 937577722 ^ var130;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == -487299095
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                            == (762965519 ^ var130)) {
                                                                        var189 = 1513637960 ^ var130;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1048071393) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1419215070 ^ var130)) {
                                                    int var183 = 1226047723 ^ var130;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 874757386
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (251304961 ^ var130)) {
                                                        var183 = 2076532890 ^ var130;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 2065311193
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                == (1905808657 ^ var130)) {
                                                            var183 = 98079273 ^ var130;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -290787701
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (150192696 ^ var130)) {
                                                                var183 = 1444865763 ^ var130;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -73373598) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (958387661 ^ var130)) {
                                                int var210 = 786625243 ^ var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -68314232
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (696579456 ^ var130)) {
                                                    var210 = 1382048052 ^ var130;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 116683608
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (314313740 ^ var130)) {
                                                        var210 = 985241529 ^ var130;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1199720543
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                == (1024976060 ^ var130)) {
                                                            var210 = 510345959 ^ var130;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 2128903155
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                                    == (202252381 ^ var130)) {
                                                                var210 = 1302768228 ^ var130;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 2011770009) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (576521128 ^ var130)) {
                                            int var181 = 826243573 ^ var130;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -191494575
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (2043855000 ^ var130)) {
                                                var181 = 843715461 ^ var130;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 663824768) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (382096831 ^ var130)) {
                                        int var176 = 844081054 ^ var130;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1173920448
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1385363789 ^ var130)) {
                                            var176 = 1179610986 ^ var130;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -2095144839
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1167732210 ^ var130)) {
                                                var176 = 1889764098 ^ var130;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1561641221
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                        == (1548867696 ^ var130)) {
                                                    var176 = 1466618055 ^ var130;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == -1009381341
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130)
                                                            == (1478010429 ^ var130)) {
                                                        var176 = 2141192473 ^ var130;
                                                        throw new IllegalAccessException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1321882197) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (224621103 ^ var130));

                            int var175 = 578660221 ^ var130;
                            throw new IOException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1708795144) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != (1892316420 ^ var130));

                        int var174 = 1511322566 ^ var130;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 1631032505) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1011426305 ^ var130)) {
                            int var172 = 1906336491 ^ var130;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 77462979
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1660808846 ^ var130)) {
                                var172 = 335218392 ^ var130;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -1398833863) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (314579578 ^ var130)) {
                        int var163 = 899571950 ^ var130;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 614194338
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1101019960 ^ var130)) {
                            var163 = 1555915680 ^ var130;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 124467409
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (198706651 ^ var130)) {
                                var163 = 2048008465 ^ var130;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != 361167617) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (397710264 ^ var130)) {
                    int var149 = 1300356979 ^ var130;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 939896331
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (956601666 ^ var130)) {
                        var149 = 1016284015 ^ var130;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) != -241596144) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1936341476 ^ var130)) {
                int var169 = 1717950094 ^ var130;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == 1025814170
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var130) == (1273964110 ^ var130)) {
                    var169 = 2132315874 ^ var130;
                    throw new IOException("double");
                }
            }
        }
    }

    private boolean m325() {
        int var7;
        label162: {
            var7 = 1171484041 ^ 2007066074 ^ 192584808;
            label132:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -935026215) {
                label159: {
                    var7 ^= 867680334;
                    byte var1 = (byte)((ItemComponent.isEating()) ? 1 : 0);
                    if (var1 == (180311157 ^ var7)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1442489256) {
                            break label162;
                        }

                        var7 ^= 591606154;
                        byte var2 = (byte)((ItemComponent.isUsingBow()) ? 1 : 0);
                        if (var2 == (704407039 ^ var7)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                                    case 22621282:
                                        var7 ^= 1601334195;
                                        break label159;
                                    case 424212421:
                                        break;
                                    case 1368632089:
                                        break label159;
                                    case 1783471930:
                                    default:
                                        break label132;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1340289017) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1340289017) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1690744196 ^ var7));

                            int var10000 = 327145931 ^ var7;
                            throw new RuntimeException("double");
                        }

                        var7 ^= 1638828695;
                    } else {
                        label149:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                                case 19489015:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 418089849) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (652592469 ^ var7));

                                    int var19 = 1557957773 ^ var7;
                                    throw new RuntimeException("double");
                                case 80918813:
                                    var7 ^= 1122876189;
                                    break label149;
                                case 403859876:
                                    break;
                                case 2102684876:
                                    break label149;
                            }
                        }
                    }

                    byte var3 = (byte)((PlayerUtils.isUsingItem()) ? 1 : 0);
                    if (var3 != (1213394792 ^ var7)) {
                        var7 ^= 967479563;
                        byte var20 = (byte)(1912110691 ^ var7);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1882983653) {
                            var7 = 1390743308 ^ var7;
                            return (var20 != 0);
                        }
                        break label132;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1117223746) {
                        break label132;
                    }

                    var7 ^= 1054662948;
                }

                byte var4 = (byte)(1989021261 ^ var7);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1267699101) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1267699101) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (984977665 ^ var7));

                    int var12 = 724777453 ^ var7;
                    throw new IllegalAccessException("double");
                }

                label123:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                        case 95636797:
                            var7 ^= 1359225753;
                            break label123;
                        case 724427729:
                        default:
                            break label162;
                        case 1278016511:
                            break label123;
                        case 1537386987:
                    }
                }

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7) != 211525446) {
                        throw null;
                    }

                    throw new IOException();
                } catch (IOException var8) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7)) {
                        case -361007798:
                            var7 = m362(var7, 1606975118);
                            break;
                        case 1011969705:
                            var7 ^= 621624818;
                            break;
                        default:
                            throw new RuntimeException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 339247416) {
                    var7 = 563765576 ^ var7;
                    return (var4 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -935026215) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1211354136 ^ var7)) {
                    int var13 = 1979274335 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1882983653
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (425637301 ^ var7)) {
                        var13 = 38127111 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 339247416
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1926877622 ^ var7)) {
                            var13 = 1061257552 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1011969705
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1117127344 ^ var7)) {
                                var13 = 1723344539 ^ var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -361007798
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1279620661 ^ var7)) {
                                    var13 = 1859865254 ^ var7;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1117223746
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (719805449 ^ var7)) {
                                        var13 = 1877393127 ^ var7;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1442489256) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (694376375 ^ var7));

        int var11 = 967534192 ^ var7;
        throw new RuntimeException("double");
    }

    private boolean m326() {
        int var13;
        label147: {
            label154: {
                var13 = 1146426789 ^ 1878586701 ^ 192584808;
                label144:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 112976897) {
                    var13 ^= 1263155467;
                    Minecraft var1 = mc;
                    GuiScreen var2 = var1.currentScreen;
                    if (var2 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1558850651) {
                            break label144;
                        }

                        var13 = 1619934538 ^ var13;
                        Minecraft var3 = mc;
                        EntityPlayerSP var4 = var3.thePlayer;
                        if (var4 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1486603784) {
                                break label154;
                            }

                            var13 ^= 1917388140;
                            byte var5 = (byte)((ItemComponent.isHoldingSword()) ? 1 : 0);
                            if (var5 != (2035973549 ^ var13)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -892080789) {
                                    break label154;
                                }

                                var13 = 611817520 ^ var13;
                                Minecraft var6 = mc;
                                GameSettings var7 = var6.gameSettings;
                                KeyBinding var8 = var7.keyBindUseItem;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -378589974) {
                                    break label144;
                                }

                                var13 ^= 779550846;
                                byte var9 = (byte)((var8.isKeyDown()) ? 1 : 0);
                                if (var9 != (1935336931 ^ var13)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1697173733) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1697173733) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1209385065 ^ var13)) {
                                                int var19 = 108856393 ^ var13;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1308478416
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1175214326 ^ var13)
                                                    )
                                                 {
                                                    var19 = 85432628 ^ var13;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    var13 ^= 711365451;
                                    byte var10 = (byte)(1497134761 ^ var13);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -907823806) {
                                        var13 = 1482096094 ^ var13;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 22275028) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var14) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                                case 163749577:
                                                    var13 = 483457748 ^ var13;
                                                    break;
                                                case 190077872:
                                                    var13 = 1015161467 ^ var13;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -280672151) {
                                            var13 = 878121079 ^ var13;
                                            return (var10 != 0);
                                        }
                                        break label147;
                                    }
                                    break label144;
                                }

                                label127:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                        case 260075069:
                                            var13 ^= 2099830198;
                                            break label127;
                                        case 280583087:
                                            break;
                                        case 856277003:
                                            break label127;
                                        case 1895033778:
                                        default:
                                            break label147;
                                    }
                                }
                            } else {
                                var13 = m362(var13, 1999128056);
                            }
                        } else {
                            var13 = m362(var13, 90259604);
                        }
                    } else {
                        var13 ^= 1710194142;
                    }

                    byte var29 = (byte)(242366549 ^ var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1938932392) {
                        var13 = 130908463 ^ var13;
                        return (var29 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 190077872) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1113543964 ^ var13)) {
                        int var23 = 360933203 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -907823806
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1401699056 ^ var13)) {
                            var23 = 1907217444 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1938932392
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1158312676 ^ var13)) {
                                var23 = 1516476257 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 112976897
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1459661971 ^ var13)) {
                                    var23 = 424772791 ^ var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1558850651
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (680303652 ^ var13)) {
                                        var23 = 1642176858 ^ var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -378589974
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (508462234 ^ var13)) {
                                            var23 = 1695888955 ^ var13;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1486603784) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2066940923 ^ var13)) {
                    int var21 = 243268023 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -892080789
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (76678743 ^ var13)) {
                        var21 = 1477781646 ^ var13;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -280672151) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1042340870 ^ var13));

        int var10000 = 283600175 ^ var13;
        throw new RuntimeException("double");
    }

    private boolean m327(float par0, float par1) {
        int var53;
        label230: {
            var53 = 1260843515 ^ 2104248212 ^ 192584808;
            label229:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -377401287) {
                var53 = 1342893858 ^ var53;
                EntityLivingBase var3 = target;
                KillAura var4 = this;
                NumberSetting var32 = var4.attackRange;
                Double var33 = var32.getValue();
                double var34 = var33;
                float var36 = (float)var34;
                byte var7 = (byte)((AuraTargetUtils.isEntityWithinRange(var3, var36)) ? 1 : 0);
                if (var7 == (1832568101 ^ var53)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1775642923) {
                        var53 = 1239632052 ^ var53;
                        return (((byte)(618237329 ^ var53)) != 0);
                    }
                    break label230;
                }

                var53 = 1145613551 ^ var53;
                KillAura var9 = this;
                BooleanSetting var10 = var9.raycast;
                byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                if (var11 != (695364042 ^ var53)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1267945041) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1267945041) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (2050815696 ^ var53));

                        int var10000 = 264460046 ^ var53;
                        throw new IOException("double");
                    }

                    var53 = 7834495 ^ var53;
                    KillAura var12 = this;
                    EntityLivingBase var37 = target;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1211045289) {
                        break label230;
                    }

                    var53 = 1018032899 ^ var53;
                    AxisAlignedBB var13 = var12.m333(var37);
                    float var38 = par0;
                    float var5 = par1;
                    KillAura var6 = this;
                    NumberSetting var46 = var6.attackRange;
                    Double var47 = var46.getValue();
                    double var48 = var47;
                    MovingObjectPosition var14 = RotationUtils.rayTrace(var13, var38, var5, var48);
                    if (var14 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1388278352) {
                            var53 = 1992347565 ^ var53;
                            return (((byte)(1667816987 ^ var53)) != 0);
                        }
                        break label229;
                    }

                    var53 = 1066685882 ^ var53;
                } else {
                    var53 = m362(var53, 55455174);
                }

                KillAura var15 = this;
                ModeSetting var16 = var15.critMode;
                String var39 = vitxpxksan(m354(), var53);
                byte var17 = (byte)((var16.is(var39)) ? 1 : 0);
                if (var17 != (708592652 ^ var53)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1373773921) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1533073241) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (166094870 ^ var53)) {
                                int var66 = 2145781207 ^ var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 457634011
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (741164428 ^ var53)) {
                                    var66 = 404183714 ^ var53;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1373773921
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1594608126 ^ var53)) {
                                        var66 = 221308971 ^ var53;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    var53 = 609653759 ^ var53;
                    Minecraft var18 = mc;
                    EntityPlayerSP var19 = var18.thePlayer;
                    byte var20 = (byte)((var19.onGround) ? 1 : 0);
                    if (var20 != (241883123 ^ var53)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1935064984) {
                            var53 = 621202712 ^ var53;
                            return (((byte)(728505067 ^ var53)) != 0);
                        }
                        break label230;
                    }

                    var53 = 501276479 ^ var53;
                } else {
                    var53 = m362(var53, 968248512);
                }

                label236: {
                    label237: {
                        KillAura var22 = this;
                        ModeSetting var23 = var22.critMode;
                        String var40 = vitxpxksan(m356(), var53);
                        byte var24 = (byte)((var23.is(var40)) ? 1 : 0);
                        if (var24 == (327813324 ^ var53)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -1672460704) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -1672460704) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (1872283313 ^ var53));

                                int var72 = 1642506272 ^ var53;
                                throw new IOException("double");
                            }

                            var53 = 2142030878 ^ var53;
                            KillAura var25 = this;
                            ModeSetting var26 = var25.critMode;
                            String var41 = vitxpxksan(m355(), var53);
                            byte var27 = (byte)((var26.is(var41)) ? 1 : 0);
                            if (var27 == (1814480082 ^ var53)) {
                                var53 = 1164586629 ^ var53;
                                break label237;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1630938771) {
                                break label229;
                            }

                            var53 = 574341803 ^ var53;
                        } else {
                            var53 = 1570180789 ^ var53;
                        }

                        KillAura var28 = this;
                        KillAura var42 = this;
                        BooleanSetting var43 = var42.criticalSprint;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1894265802) {
                            break label236;
                        }

                        var53 = 1884307204 ^ var53;
                        boolean var44 = var43.isEnabled();
                        byte var45 = (byte)(1045248380 ^ var53);
                        byte var29 = (byte)((var28.m331(var44, (var45 != 0))) ? 1 : 0);
                        if (var29 != (1045248381 ^ var53)) {
                            var53 = 1471400435 ^ var53;
                            byte var83 = (byte)(1778315406 ^ var53);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1341621363) {
                                var53 = 1427035630 ^ var53;
                                return (var83 != 0);
                            }
                            break label230;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -227947543) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -227947543) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (1883288246 ^ var53));

                            int var74 = 116973571 ^ var53;
                            throw new RuntimeException("double");
                        }

                        var53 = 385995562 ^ var53;
                    }

                    byte var30 = (byte)(692906582 ^ var53);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1248285369) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1248285369) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (400188086 ^ var53));

                        int var73 = 1046065663 ^ var53;
                        throw new IllegalAccessException("double");
                    }

                    var53 = m362(var53, 2042219545);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var53) != 215657154) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var52) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var53)) {
                            case -2018954638:
                                var53 = m362(var53, 369194022);
                                break;
                            case -1556875983:
                                var53 = m362(var53, 1922182350);
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 933401410) {
                        var53 = 2047112968 ^ var53;
                        return (var30 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 933401410) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1621892143 ^ var53)) {
                        int var75 = 900042098 ^ var53;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1894265802
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (323331207 ^ var53)) {
                            var75 = 378997490 ^ var53;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -377401287) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (414413165 ^ var53)) {
                    int var69 = 701035465 ^ var53;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1630938771
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (168624649 ^ var53)) {
                        var69 = 2009805643 ^ var53;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1388278352
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (296935013 ^ var53)) {
                            var69 = 1220749380 ^ var53;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1341621363) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1062894494 ^ var53)) {
                int var77 = 1508034604 ^ var53;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1775642923
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1385521509 ^ var53)) {
                    var77 = 2061416206 ^ var53;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1211045289
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (856430127 ^ var53)) {
                        var77 = 543855890 ^ var53;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -410965247
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1130293243 ^ var53)) {
                            var77 = 1942281681 ^ var53;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1556875983
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (401524256 ^ var53)) {
                                var77 = 542393998 ^ var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1935064984
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (590411896 ^ var53)) {
                                    var77 = 1852194972 ^ var53;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private long m328() {
        int var19 = 461144262 ^ 559086305 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1968754055) {
            var19 = 1839589364 ^ var19;
            KillAura var1 = this;
            BlockingManager var3 = var1.f503;
            byte var4 = (byte)((var3.isBlockingIntent()) ? 1 : 0);
            if (var4 != (1559298491 ^ var19)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -410513958) {
                    var19 = 900228081 ^ var19;
                    double var5 = 1000.0;
                    KillAura var2 = this;
                    NumberSetting var14 = var2.autoBlockCPS;
                    Double var15 = var14.getValue();
                    double var16 = var15;
                    double var7 = var5 / var16;
                    return (long)var7;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -410513958) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (120097794 ^ var19));

                int var25 = 101911525 ^ var19;
                throw new RuntimeException("double");
            } else {
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                        case 68333483:
                            var19 = 1095863715 ^ var19;
                        case 1256278644:
                            KillAura var11 = this;
                            return var11.m332();
                        case 1205133209:
                            break;
                        case 1961168823:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1254822483) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (907701828 ^ var19));

                            int var24 = 823773027 ^ var19;
                            throw new RuntimeException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -318480192) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (586796005 ^ var19)) {
                    int var10000 = 149868084 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1968754055
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1354556607 ^ var19)) {
                        var10000 = 507171576 ^ var19;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public boolean isBlocking() {
        int var6 = 2057240609 ^ 1184817397 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1143216671) {
            var6 = 1250376205 ^ var6;
            KillAura var1 = this;
            BlockingManager var2 = var1.f503;
            return var2.isBlockingVisual();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -270387829) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1498712063 ^ var6)) {
                int var10000 = 1980039083 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1143216671
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (351852511 ^ var6)) {
                    var10000 = 1687193270 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public EntityLivingBase getTarget() {
        int var4 = 185101371 ^ 262588772 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 2124532152) {
            var4 = 2129898820 ^ var4;
            return target;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1992514661) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (305815686 ^ var4)) {
                int var10000 = 968576811 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 2124532152
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1068121057 ^ var4)) {
                    var10000 = 569789981 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isValid(EntityLivingBase par0) {
        int var12;
        label136: {
            var12 = 1091043870 ^ 353714362 ^ 192584808;
            label110:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -79759774) {
                var12 ^= 2134552165;
                EntityLivingBase var2 = par0;
                if (var2 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 48989513) {
                        break label136;
                    }

                    var12 ^= 1517105842;
                    EntityLivingBase var4 = par0;
                    EntityLivingBase var3 = target;
                    if (var4 == var3) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -780005157) {
                            break label136;
                        }

                        var12 ^= 1256083503;
                        KillAura var5 = this;
                        List var6 = var5.f496;
                        EntityLivingBase var9 = par0;
                        byte var7 = (byte)((var6.contains(var9)) ? 1 : 0);
                        if (var7 != (820908596 ^ var12)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -2022665823) {
                                var12 = 1899641884 ^ var12;
                                byte var8 = (byte)(1104424489 ^ var12);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 245461314) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 245461314) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (35949839 ^ var12));

                                    int var18 = 1633844129 ^ var12;
                                    throw new IOException("double");
                                }

                                var12 = 1239526809 ^ var12;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 129114944) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var13) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                        case -808594447:
                                            var12 = 1967943621 ^ var12;
                                            break;
                                        case 1101798792:
                                            var12 = 1149261322 ^ var12;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1705946586) {
                                    var12 = m362(var12, 1951672400);
                                    return (var8 != 0);
                                }
                            }
                            break label136;
                        }

                        label116:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                case 248345514:
                                    var12 ^= 1230932739;
                                    break label116;
                                case 1111195709:
                                default:
                                    break label110;
                                case 1301346669:
                                    break;
                                case 1819112905:
                                    break label116;
                            }
                        }
                    } else {
                        var12 ^= 58776364;
                    }
                } else {
                    var12 = m362(var12, 1508764062);
                }

                byte var26 = (byte)(2041616695 ^ var12);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -846935621) {
                    var12 = 1095853276 ^ var12;
                    return (var26 != 0);
                }
                break label136;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -79759774) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1177918836 ^ var12));

            int var10000 = 1875947987 ^ var12;
            throw new IOException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2022665823) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1165709198 ^ var12)) {
                int var19 = 696905741 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -846935621
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2146844812 ^ var12)) {
                    var19 = 1307389315 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 48989513
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (414326253 ^ var12)) {
                        var19 = 51812552 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -780005157
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1524480679 ^ var12)) {
                            var19 = 159064184 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1101798792
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2058338725 ^ var12)) {
                                var19 = 271423775 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -955256999
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (637999168 ^ var12)) {
                                    var19 = 1902665915 ^ var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1705946586
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (755106094 ^ var12)) {
                                        var19 = 1131827451 ^ var12;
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

    private boolean m329() {
        int var33;
        label145: {
            var33 = 1189583132 ^ 2074590058 ^ 192584808;
            label144:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1311379215) {
                var33 = 1154293994 ^ var33;
                Client var1 = Client.INSTANCE;
                PlayerStateManager var6 = var1.getPlayerStateManager();
                byte var7 = (byte)((var6.digging) ? 1 : 0);
                if (var7 != (1928830708 ^ var33)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                            case 13868440:
                                return (((byte)(234092860 ^ var33)) != 0);
                            case 247443727:
                                var33 ^= 2130995144;
                                return (((byte)(234092860 ^ var33)) != 0);
                            case 803601544:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1030182654) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (520632354 ^ var33));

                                int var48 = 415722320 ^ var33;
                                throw new IllegalAccessException("double");
                            case 1133075952:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1749223517) {
                    break label145;
                }

                var33 = 738470229 ^ var33;
                Client var8 = Client.INSTANCE;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -140657398) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -140657398) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1062139862 ^ var33));

                    int var43 = 401280168 ^ var33;
                    throw new IOException("double");
                }

                var33 = 1513766534 ^ var33;
                PlayerStateManager var9 = var8.getPlayerStateManager();
                byte var10 = (byte)((var9.placing) ? 1 : 0);
                if (var10 != (80316711 ^ var33)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 642533688) {
                        var33 ^= 154824731;
                        return (((byte)(234092860 ^ var33)) != 0);
                    }
                    break label145;
                }

                var33 = m362(var33, 1646102391);
                KillAura var11 = this;
                BlockingManager var12 = var11.f503;
                byte var13 = (byte)((var12.isPlayerBlocking()) ? 1 : 0);
                if (var13 != (1725173328 ^ var33)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 916484739) {
                        break label144;
                    }

                    var33 = 1250213148 ^ var33;
                    KillAura var14 = this;
                    ModeSetting var15 = var14.autoBlockMode;
                    String var2 = vitxpxksan(m357(), var33);
                    byte var16 = (byte)((var15.is(var2)) ? 1 : 0);
                    if (var16 == (743486284 ^ var33)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1652922977) {
                            var33 = 1190326426 ^ var33;
                            return (((byte)(1789019094 ^ var33)) != 0);
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1652922977) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1357700253 ^ var33));

                        int var10000 = 1971974123 ^ var33;
                        throw new IOException("double");
                    }

                    var33 = 177441609 ^ var33;
                } else {
                    var33 = 1075263061 ^ var33;
                }

                KillAura var18 = this;
                long var19 = var18.f499;
                long var3 = 0L;
                long var49;
                int var21 = (var49 = var19 - var3) == 0L ? 0 : (var49 < 0L ? -1 : 1);
                if (var21 > (650328069 ^ var33)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 907657257) {
                        var33 = 2123377957 ^ var33;
                        return (((byte)(1481839904 ^ var33)) != 0);
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -783271254) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1531580871 ^ var33)) {
                            int var41 = 1106337196 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 907657257
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1715185114 ^ var33)) {
                                var41 = 639921108 ^ var33;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                        case 186260042:
                            var33 ^= 274310654;
                        case 472184881:
                            EntityLivingBase var23 = target;
                            EntityLivingBase var5 = var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1261113383) {
                                var33 = 1823513262 ^ var33;
                                EntityLivingBase var24 = var5;
                                KillAura var27 = this;
                                EntityLivingBase var29 = var5;
                                Runnable var28 = () -> {
                                    int var51 = 1394194708 ^ 1801575679 ^ 192584808;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1743270887) {
                                        var51 = 262312760 ^ var51;
                                        KillAura var2x = this;
                                        KillAura var3x = this;
                                        long var41x = var3x.m328();
                                        var2x.f499 = var41x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -452766247) {
                                            label178: {
                                                label216: {
                                                    label200: {
                                                        var51 = 921550028 ^ var51;
                                                        Minecraft var11x = mc;
                                                        EntityPlayerSP var12x = var11x.thePlayer;
                                                        var12x.swingItem();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1382986680) {
                                                            var51 ^= 160561579;
                                                            Minecraft var13x = mc;
                                                            PlayerControllerMP var14x = var13x.playerController;
                                                            var14x.callSyncCurrentPlayItem();
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 518094560) {
                                                                break label200;
                                                            }

                                                            var51 ^= 793924063;
                                                            EntityLivingBase var4 = var29;
                                                            C02PacketUseEntity.Action var5x = C02PacketUseEntity.Action.ATTACK;
                                                            C02PacketUseEntity var15x = new C02PacketUseEntity(
                                                                var4, var5x
                                                            );
                                                            PacketUtils.sendPacket(var15x);
                                                            label162:
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1685319705) {
                                                                var51 ^= 811771130;
                                                                Minecraft var16x = mc;
                                                                PlayerControllerMP var17 = var16x.playerController;
                                                                WorldSettings.GameType var18x = var17.getCurrentGameType();
                                                                WorldSettings.GameType var43x = WorldSettings.GameType.SPECTATOR;
                                                                if (var18x != var43x) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -412690488) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                    != -412690488
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != (127450471 ^ var51)
                                                                        );

                                                                        int var66 = 1793908639 ^ var51;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var51 ^= 204154898;
                                                                    Minecraft var19x = mc;
                                                                    EntityPlayerSP var20 = var19x.thePlayer;
                                                                    byte var21x = (byte)((var20.isSprinting()) ? 1 : 0);
                                                                    byte var6x = var21x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -2042652840) {
                                                                        break label162;
                                                                    }

                                                                    var51 = 1163413446 ^ var51;
                                                                    Minecraft var22 = mc;
                                                                    EntityPlayerSP var23x = var22.thePlayer;
                                                                    double var24x = var23x.motionX;
                                                                    double var7x = var24x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -1392662166) {
                                                                        break label216;
                                                                    }

                                                                    var51 = 1529635784 ^ var51;
                                                                    Minecraft var26 = mc;
                                                                    EntityPlayerSP var27x = var26.thePlayer;
                                                                    double var28x = var27x.motionZ;
                                                                    double var9x = var28x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != 1973335848) {
                                                                        break label162;
                                                                    }

                                                                    var51 = 1347018825 ^ var51;
                                                                    EntityLivingBase var30 = var29;
                                                                    PlayerUtils.attackEntity(var30);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -137251486) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                    != -137251486
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != (1203170676 ^ var51)
                                                                        );

                                                                        int var63 = 1988005792 ^ var51;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var51 = 2141725604 ^ var51;
                                                                    KillAura var31 = this;
                                                                    byte var32x = (byte)((var31.m330()) ? 1 : 0);
                                                                    if (var32x != (559027464 ^ var51)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != 177252417) {
                                                                            break label216;
                                                                        }

                                                                        var51 = 2037929989 ^ var51;
                                                                        Minecraft var33x = mc;
                                                                        EntityPlayerSP var34x = var33x.thePlayer;
                                                                        double var44x = var7x;
                                                                        var34x.motionX = var44x;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != -1051563926) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        != -1051563926
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                    != (1926409882 ^ var51)
                                                                            );

                                                                            int var62 = 1503061705 ^ var51;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var51 = 1526910113 ^ var51;
                                                                        Minecraft var35x = mc;
                                                                        EntityPlayerSP var36x = var35x.thePlayer;
                                                                        double var46x = var9x;
                                                                        var36x.motionZ = var46x;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != 423890272) {
                                                                            break label178;
                                                                        }

                                                                        var51 = 1555564016 ^ var51;
                                                                        byte var37x = var6x;
                                                                        if (var37x != (1603306588 ^ var51)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != -58449182) {
                                                                                break label162;
                                                                            }

                                                                            var51 = 1497452456 ^ var51;
                                                                            Minecraft var38x = mc;
                                                                            EntityPlayerSP var39x = var38x.thePlayer;
                                                                            byte var48x = (byte)(114412533 ^ var51);
                                                                            var39x.setSprinting((var48x != 0));
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != 915300256) {
                                                                                break label178;
                                                                            }

                                                                            var51 = 306009752 ^ var51;
                                                                        } else {
                                                                            var51 ^= 1266424112;
                                                                        }
                                                                    } else {
                                                                        var51 = 901679204 ^ var51;
                                                                    }
                                                                } else {
                                                                    label172:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                                            case 134935726:
                                                                                var51 ^= 134236053;
                                                                                break label172;
                                                                            case 1550383068:
                                                                                break;
                                                                            case 1644904689:
                                                                            default:
                                                                                break label200;
                                                                            case 1987804211:
                                                                                break label172;
                                                                        }
                                                                    }
                                                                }

                                                                byte var40x = (byte)(351051117 ^ var51);
                                                                attacking = (var40x != 0);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                    == -1486558368) {
                                                                    var51 = 1111155625 ^ var51;
                                                                    return;
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1229720022
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                == (737387761 ^ var51)) {
                                                                int var67 = 1269795438 ^ var51;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        == 1685319705
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        == (1147337553 ^ var51)) {
                                                                    var67 = 244804506 ^ var51;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            == 1382986680
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            == (1142940958 ^ var51)) {
                                                                        var67 = 1050327235 ^ var51;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                == -58449182
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                == (1549975806 ^ var51)) {
                                                                            var67 = 1282648455 ^ var51;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                    == 1973335848
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var51
                                                                                    )
                                                                                    == (860664960 ^ var51)) {
                                                                                var67 = 961971487 ^ var51;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        == -1486558368
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        == (174436349 ^ var51)) {
                                                                                    var67 = 2000224515 ^ var51;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var51
                                                                                            )
                                                                                            == -2042652840
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var51
                                                                                            )
                                                                                            == (2106579543 ^ var51)) {
                                                                                        var67 = 1379478115 ^ var51;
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
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 518094560) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                            != (1675022880 ^ var51)
                                                    );

                                                    int var74 = 1543427649 ^ var51;
                                                    throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 177252417) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (255578653 ^ var51)
                                                        )
                                                     {
                                                        int var64 = 1281210626 ^ var51;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1392662166
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                == (279070234 ^ var51)) {
                                                            var64 = 1462611588 ^ var51;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 423890272) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1515093900 ^ var51)) {
                                                    int var60 = 1455822959 ^ var51;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 915300256
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                            == (1101051095 ^ var51)) {
                                                        var60 = 250889853 ^ var51;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        } else {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -452766247) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1687595951 ^ var51));

                                            int var59 = 116992023 ^ var51;
                                            throw new RuntimeException("double");
                                        }
                                    } else {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1743270887) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (41015612 ^ var51));

                                        int var10000x = 281337163 ^ var51;
                                        throw new IOException("double");
                                    }
                                };
                                return ActionScheduler.runAttack(var24, var28);
                            }
                        case 405790526:
                        default:
                            break label145;
                        case 446545686:
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 916484739) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (502429911 ^ var33)) {
                    int var39 = 1362052742 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1311379215
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1227432407 ^ var33)) {
                        var39 = 943345807 ^ var33;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 642533688) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (320710281 ^ var33)) {
                int var44 = 414961148 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1749223517
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1346167955 ^ var33)) {
                    var44 = 207220420 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1872742880
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (51296425 ^ var33)) {
                        var44 = 2100584876 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1261113383
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (105557329 ^ var33)) {
                            var44 = 1360699637 ^ var33;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    private boolean m330() {
        int var13 = 582934334 ^ 877289522 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -328131808) {
            label132: {
                var13 = 1591722396 ^ var13;
                KillAura var1 = this;
                BooleanSetting var2 = var1.watchdogKeepSprint;
                byte var3 = (byte)((var2.isEnabled()) ? 1 : 0);
                label117:
                if (var3 != (1129439992 ^ var13)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 445585346) {
                        break label132;
                    }

                    var13 = 791485589 ^ var13;
                    KillAura var4 = this;
                    BooleanSetting var5 = var4.disableKeepSprintOnKB;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1676145515) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1676145515) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1571809334 ^ var13));

                        int var20 = 1968722535 ^ var13;
                        throw new IOException("double");
                    }

                    var13 = 1896112086 ^ var13;
                    byte var6 = (byte)((var5.isEnabled()) ? 1 : 0);
                    if (var6 != (494444987 ^ var13)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -339407400) {
                            break label132;
                        }

                        var13 ^= 678160000;
                        Minecraft var7 = mc;
                        EntityPlayerSP var8 = var7.thePlayer;
                        int var9 = var8.hurtTime;
                        if (var9 != (890455867 ^ var13)) {
                            var13 = m362(var13, 1781743955);
                            break label117;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1466287655) {
                            break label132;
                        }

                        var13 ^= 2073463293;
                    } else {
                        var13 = m362(var13, 1409118077);
                    }

                    byte var30 = (byte)(1317392071 ^ var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1949201970) {
                        var13 = 1289272905 ^ var13;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 37198811) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var14) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                case -379935861:
                                    var13 = m362(var13, 352964371);
                                    break;
                                case 317424760:
                                    var13 = 1786768365 ^ var13;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1091885843) {
                            var13 = 1312981577 ^ var13;
                            return (var30 != 0);
                        }
                    }
                    break label132;
                } else {
                    var13 = m362(var13, 477226128);
                }

                byte var10 = (byte)(1595934312 ^ var13);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -117427390) {
                    var13 = 2034245443 ^ var13;
                    return (var10 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1466287655) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1553811993 ^ var13)) {
                    int var21 = 1328916742 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -339407400
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1517055077 ^ var13)) {
                        var21 = 924981121 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -117427390
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1082054453 ^ var13)) {
                            var21 = 339587801 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 855689561
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1330083109 ^ var13)) {
                                var21 = 324124704 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1949201970
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (312046386 ^ var13)) {
                                    var21 = 1286252908 ^ var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1091885843
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1933376102 ^ var13)) {
                                        var21 = 1854079839 ^ var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 317424760
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (120742966 ^ var13)) {
                                            var21 = 1926237277 ^ var13;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 445585346
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1752480987 ^ var13)) {
                                                var21 = 884314289 ^ var13;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -379935861
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (514645599 ^ var13)) {
                                                    var21 = 1103673093 ^ var13;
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
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -328131808) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1747904319 ^ var13));

            int var10000 = 920299447 ^ var13;
            throw new IOException("double");
        }
    }

    private boolean m331(boolean par0, boolean par1) {
        int var41;
        label358: {
            label329: {
                label328: {
                    label327: {
                        label359: {
                            label325: {
                                label324: {
                                    var41 = 466807407 ^ 499208661 ^ 192584808;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1799962256) {
                                        var41 = 151512843 ^ var41;
                                        Minecraft var3 = mc;
                                        EntityPlayerSP var5 = var3.thePlayer;
                                        byte var6 = (byte)((var5.onGround) ? 1 : 0);
                                        if (var6 != (74367193 ^ var41)) {
                                            var41 = 647017548 ^ var41;
                                            return (((byte)(587101333 ^ var41)) != 0);
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 594937544) {
                                            break label324;
                                        }

                                        var41 = 2090629841 ^ var41;
                                        Minecraft var7 = mc;
                                        EntityPlayerSP var8 = var7.thePlayer;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -946483133) {
                                            break label325;
                                        }

                                        var41 ^= 143729511;
                                        byte var9 = (byte)((var8.isOnLadder()) ? 1 : 0);
                                        if (var9 != (1885575535 ^ var41)) {
                                            var41 = m362(var41, 1386081786);
                                            return (((byte)(587101333 ^ var41)) != 0);
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -2095264901) {
                                            break label359;
                                        }

                                        var41 ^= 298136515;
                                        Minecraft var10 = mc;
                                        EntityPlayerSP var11 = var10.thePlayer;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 221599075) {
                                            break label359;
                                        }

                                        var41 ^= 2040582215;
                                        byte var12 = (byte)((var11.isInWater()) ? 1 : 0);
                                        if (var12 != (403077867 ^ var41)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                    case 244094497:
                                                        var41 ^= 989335166;
                                                        return (((byte)(587101333 ^ var41)) != 0);
                                                    case 966563607:
                                                        break;
                                                    case 1085593571:
                                                        return (((byte)(587101333 ^ var41)) != 0);
                                                    case 1358537174:
                                                    default:
                                                        break label327;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1070344360) {
                                            break label327;
                                        }

                                        var41 = 852198986 ^ var41;
                                        Minecraft var13 = mc;
                                        EntityPlayerSP var14 = var13.thePlayer;
                                        Material var4 = Material.water;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1450173705) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1450173705) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (214445361 ^ var41));

                                            int var56 = 453610444 ^ var41;
                                            throw new IllegalAccessException("double");
                                        }

                                        var41 = 290264740 ^ var41;
                                        byte var15 = (byte)((var14.isInsideOfMaterial(var4)) ? 1 : 0);
                                        if (var15 != (998304261 ^ var41)) {
                                            var41 = m362(var41, 427728528);
                                            return (((byte)(587101333 ^ var41)) != 0);
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -603500503) {
                                            break label328;
                                        }

                                        var41 = 1824710294 ^ var41;
                                        Minecraft var16 = mc;
                                        EntityPlayerSP var17 = var16.thePlayer;
                                        Potion var33 = Potion.blindness;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1173248870) {
                                            break label324;
                                        }

                                        var41 = 413428953 ^ var41;
                                        byte var18 = (byte)((var17.isPotionActive(var33)) ? 1 : 0);
                                        if (var18 != (1340495946 ^ var41)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                    case 181273833:
                                                        var41 ^= 1830300895;
                                                        return (((byte)(587101333 ^ var41)) != 0);
                                                    case 189349502:
                                                        break;
                                                    case 277910757:
                                                        return (((byte)(587101333 ^ var41)) != 0);
                                                    case 1623286315:
                                                    default:
                                                        break label359;
                                                }
                                            }
                                        }

                                        label311:
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 2134032978) {
                                            var41 ^= 458476155;
                                            Minecraft var19 = mc;
                                            EntityPlayerSP var20 = var19.thePlayer;
                                            Entity var21 = var20.ridingEntity;
                                            if (var21 != null) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                        case 69181323:
                                                            var41 ^= 1984685732;
                                                            return (((byte)(587101333 ^ var41)) != 0);
                                                        case 465419648:
                                                        default:
                                                            break label329;
                                                        case 1191783434:
                                                            break;
                                                        case 1987747565:
                                                            return (((byte)(587101333 ^ var41)) != 0);
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1515417206) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1515417206) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (590450581 ^ var41)
                                                );

                                                int var52 = 795766776 ^ var41;
                                                throw new RuntimeException("double");
                                            }

                                            var41 ^= 1213232246;
                                            byte var22 = (byte)((par1) ? 1 : 0);
                                            if (var22 != (484828743 ^ var41)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -416337352) {
                                                    break label329;
                                                }

                                                var41 ^= 574554710;
                                                Minecraft var23 = mc;
                                                EntityPlayerSP var24 = var23.thePlayer;
                                                float var25 = var24.fallDistance;
                                                float var34 = 0.0F;
                                                float var65;
                                                int var26 = (var65 = var25 - var34) == 0.0F
                                                    ? 0
                                                    : (var65 < 0.0F ? -1 : 1);
                                                if (var26 <= (1054532625 ^ var41)) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                            case 43992324:
                                                            default:
                                                                break label311;
                                                            case 164112186:
                                                                var41 ^= 472158340;
                                                                return (((byte)(587101333 ^ var41)) != 0);
                                                            case 650408204:
                                                                break;
                                                            case 675006257:
                                                                return (((byte)(587101333 ^ var41)) != 0);
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -153673591) {
                                                    break label311;
                                                }

                                                var41 ^= 194845962;
                                            } else {
                                                var41 = m362(var41, 698490716);
                                            }

                                            byte var27 = (byte)((par0) ? 1 : 0);
                                            if (var27 != (893909275 ^ var41)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1438660391) {
                                                    break label328;
                                                }

                                                var41 = 522751258 ^ var41;
                                                Minecraft var28 = mc;
                                                EntityPlayerSP var29 = var28.thePlayer;
                                                byte var30 = (byte)((var29.isSprinting()) ? 1 : 0);
                                                if (var30 != (711947265 ^ var41)) {
                                                    var41 = 816222252 ^ var41;
                                                    byte var32 = (byte)(449438765 ^ var41);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -699457176) {
                                                        var41 = 1825864367 ^ var41;
                                                        return (var32 != 0);
                                                    }
                                                    break label311;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1400610825) {
                                                    break label358;
                                                }

                                                var41 = 770464182 ^ var41;
                                            } else {
                                                label297:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                        case 121325539:
                                                            var41 ^= 851760300;
                                                        case 557901457:
                                                            break label297;
                                                        case 1142985898:
                                                        default:
                                                            break label325;
                                                        case 1541893685:
                                                    }
                                                }
                                            }

                                            byte var66 = (byte)(126037430 ^ var41);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1008299448) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                                                        case 118160728:
                                                            var41 ^= 1744563765;
                                                        case 536117093:
                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)
                                                                    != 183081651) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var38) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var41)) {
                                                                    case -242454486:
                                                                        var41 = 1831593752 ^ var41;
                                                                        break;
                                                                    case 63314963:
                                                                        var41 = m362(var41, 1398975135);
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1730983703
                                                                )
                                                             {
                                                                var41 = 1158150047 ^ var41;
                                                                return (var66 != 0);
                                                            }
                                                            break label358;
                                                        case 1419397168:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                                        != 63314963
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                                    != (956831676 ^ var41)
                                                            );

                                                            int var49 = 1865844705 ^ var41;
                                                            throw new RuntimeException("double");
                                                        case 1928059252:
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1799962256) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (718864897 ^ var41)) {
                                            int var10000 = 1156201065 ^ var41;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -699457176
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (38544510 ^ var41)) {
                                                var10000 = 1523872428 ^ var41;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -153673591
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (402196195 ^ var41)) {
                                                    var10000 = 1272472817 ^ var41;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1326648301
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                            == (1552117678 ^ var41)) {
                                                        var10000 = 15931167 ^ var41;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1008299448
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                                == (275585755 ^ var41)) {
                                                            var10000 = 2042873833 ^ var41;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 2134032978
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41)
                                                                    == (978048109 ^ var41)) {
                                                                var10000 = 2135388856 ^ var41;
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
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1173248870) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (943806527 ^ var41)) {
                                        int var63 = 991301074 ^ var41;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 594937544
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (838203617 ^ var41)) {
                                            var63 = 2945138 ^ var41;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -946483133) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (1448861623 ^ var41));

                            int var62 = 2036157494 ^ var41;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 221599075) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (988087917 ^ var41)) {
                                int var59 = 587339078 ^ var41;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -2095264901
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1410139593 ^ var41)) {
                                    var59 = 293090441 ^ var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -242454486
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (878423275 ^ var41)) {
                                        var59 = 1190269567 ^ var41;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 401843369) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1749830030 ^ var41)) {
                            int var57 = 1877599912 ^ var41;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -1070344360
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1078470331 ^ var41)) {
                                var57 = 1259820913 ^ var41;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1438660391) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (158705415 ^ var41)) {
                        int var54 = 1625710241 ^ var41;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -603500503
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1309214957 ^ var41)) {
                            var54 = 23940312 ^ var41;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -416337352) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (555658203 ^ var41));

            int var53 = 1377053134 ^ var41;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != -1730983703) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (118279653 ^ var41)) {
                int var50 = 1328130087 ^ var41;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1400610825
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (748527595 ^ var41)) {
                    var50 = 1274241738 ^ var41;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private long m332() {
        int var53 = 954119788 ^ 964914230 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1362768272) {
            double var7;
            label66: {
                label65: {
                    var53 = 2058047989 ^ var53;
                    KillAura var1 = this;
                    NumberSetting var9 = var1.minCPS;
                    Double var10 = var9.getValue();
                    double var11 = var10;
                    KillAura var2 = this;
                    NumberSetting var37 = var2.maxCPS;
                    Double var38 = var37.getValue();
                    double var39 = var38;
                    double var13 = Math.min(var11, var39);
                    double var3 = var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -2074034629) {
                        var53 = 370154754 ^ var53;
                        KillAura var15 = this;
                        NumberSetting var16 = var15.minCPS;
                        Double var17 = var16.getValue();
                        double var18 = var17;
                        KillAura var41 = this;
                        NumberSetting var42 = var41.maxCPS;
                        Double var43 = var42.getValue();
                        double var44 = var43;
                        double var20 = Math.max(var18, var44);
                        double var5 = var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 887117355) {
                            break label65;
                        }

                        var53 ^= 1039918682;
                        double var22 = var3;
                        double var46 = var5;
                        double var24 = RandomUtil.nextDouble(var22, var46);
                        var7 = var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -616602374) {
                            break label65;
                        }

                        var53 = 699561995 ^ var53;
                        double var26 = var7;
                        double var48 = 0.1;
                        double var64;
                        int var28 = (var64 = var26 - var48) == 0.0 ? 0 : (var64 < 0.0 ? -1 : 1);
                        if (var28 >= (1926599828 ^ var53)) {
                            var53 = 1708386934 ^ var53;
                            break label66;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1767070557) {
                            var53 = 197936315 ^ var53;
                            double var29 = 0.1;
                            var7 = var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -925990533) {
                                var53 = 1847570125 ^ var53;
                                break label66;
                            }
                            break label65;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -2074034629) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (414352826 ^ var53)) {
                            int var58 = 1202864920 ^ var53;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1767070557
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1256618025 ^ var53)) {
                                var58 = 1875146146 ^ var53;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 887117355) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1572940502 ^ var53)) {
                        int var60 = 334050098 ^ var53;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -925990533
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (2056568743 ^ var53)) {
                            var60 = 1267797766 ^ var53;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1204553968
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (235748292 ^ var53)) {
                                var60 = 165079743 ^ var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -616602374
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1105246155 ^ var53)) {
                                    var60 = 561906516 ^ var53;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }

            double var31 = 1000.0;
            double var50 = var7;
            double var33 = var31 / var50;
            return (long)var33;
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1362768272) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (524815481 ^ var53));

            int var10000 = 1242437849 ^ var53;
            throw new IOException("double");
        }
    }

    private AxisAlignedBB m333(EntityLivingBase par0) {
        int var18 = 1556512340 ^ 1156316951 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1699157672) {
            var18 ^= 1327917677;
            EntityLivingBase var2 = par0;
            float var7 = var2.getCollisionBorderSize();
            float var6 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -477382094) {
                var18 = 927889294 ^ var18;
                EntityLivingBase var8 = par0;
                AxisAlignedBB var9 = var8.getEntityBoundingBox();
                float var3 = var6;
                double var11 = var3;
                float var4 = var6;
                double var13 = var4;
                float var5 = var6;
                double var15 = var5;
                return var9.expand(var11, var13, var15);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1509426755) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (2022447584 ^ var18)) {
                int var10000 = 1826802414 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -477382094
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (999388465 ^ var18)) {
                    var10000 = 1045471764 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1699157672
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1123526301 ^ var18)) {
                        var10000 = 19782904 ^ var18;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private boolean m334() {
        int var7 = 247392849 ^ 1753930312 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1786078091) {
            var7 = 1541220581 ^ var7;
            KillAura var1 = this;
            ModeSetting var3 = var1.rotation;
            String var2 = vitxpxksan(m358(), var7);
            return var3.is(var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1264835423) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (76922829 ^ var7)) {
                int var10000 = 2112192992 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1786078091
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1676394106 ^ var7)) {
                    var10000 = 833669472 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    private float m335() {
        int var13 = 1204536463 ^ 121481414 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1550287114) {
            var13 = 42986672 ^ var13;
            KillAura var1 = this;
            NumberSetting var4 = var1.attackRange;
            Double var5 = var4.getValue();
            double var6 = var5;
            double var2 = 0.5;
            double var8 = var6 + var2;
            return (float)var8;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1550287114) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1621814972 ^ var13)) {
                int var10000 = 1603887799 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1209590922
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1723986909 ^ var13)) {
                    var10000 = 2001044314 ^ var13;
                    throw new IOException();
                }
            }
        }
    }

    private double m336() {
        int var11 = 1094550939 ^ 558237699 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1476956035) {
            var11 = 784010516 ^ var11;
            KillAura var1 = this;
            NumberSetting var4 = var1.attackRange;
            Double var5 = var4.getValue();
            double var6 = var5;
            double var2 = 0.5;
            return var6 + var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1476956035) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (895208103 ^ var11)) {
                int var10000 = 907072786 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 768665378
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2068514366 ^ var11)) {
                    var10000 = 1311227312 ^ var11;
                    throw new IOException();
                }
            }
        }
    }

    private void m337(Location par0) {
        int var194;
        label491: {
            label490: {
                label489: {
                    label488: {
                        label487: {
                            label486: {
                                label485: {
                                    label484: {
                                        label483: {
                                            label530: {
                                                label503: {
                                                    var194 = 1111105863 ^ 354272095 ^ 192584808;
                                                    label453:
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -487853182) {
                                                        var194 = 80717146 ^ var194;
                                                        KillAura var2 = this;
                                                        NumberSetting var16 = var2.rotationSpeed;
                                                        Double var17 = var16.getValue();
                                                        double var18 = var17;
                                                        double var4 = 2.0;
                                                        double var20 = var18 / var4;
                                                        float var22 = (float)var20;
                                                        float var10 = var22;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -996746926) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != -996746926
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != (1342098281 ^ var194)
                                                            );

                                                            int var245 = 2039098390 ^ var194;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var194 = 1258659316 ^ var194;
                                                        float var23 = 0.08F;
                                                        float var11 = var23;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1665517840) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != -1665517840
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != (1026010119 ^ var194)
                                                            );

                                                            int var244 = 226140142 ^ var194;
                                                            throw new IOException("double");
                                                        }

                                                        var194 = 907894223 ^ var194;
                                                        float var24 = 0.02F;
                                                        float var12 = var24;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 743495817) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != 743495817
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != (1226089865 ^ var194)
                                                            );

                                                            int var243 = 1136917700 ^ var194;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var194 = 1415117576 ^ var194;
                                                        float var25 = 1.2F;
                                                        float var13 = var25;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1902706485) {
                                                            break label503;
                                                        }

                                                        var194 = 1090167611 ^ var194;
                                                        float var26 = 0.75F;
                                                        float var14 = var26;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1992156911) {
                                                            break label530;
                                                        }

                                                        var194 = 970120762 ^ var194;
                                                        KillAura var27 = this;
                                                        ModeSetting var28 = var27.noiseMode;
                                                        String var3 = vitxpxksan(m359(), var194);
                                                        byte var29 = (byte)((var28.is(var3)) ? 1 : 0);
                                                        float[] var180;
                                                        if (var29 != (150641944 ^ var194)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 1205135552
                                                                )
                                                             {
                                                                break label483;
                                                            }

                                                            var194 = 377861982 ^ var194;
                                                            KillAura var67 = this;
                                                            TimerUtil var68 = var67.f504;
                                                            byte var109 = (byte)(511650338 ^ var194);
                                                            short var136 = (short)(511650446 ^ var194);
                                                            int var110 = MathUtils.getRandomInRange(var109, var136);
                                                            long var111 = var110;
                                                            byte var69 = (byte)((var68.hasTimeElapsed(var111)) ? 1 : 0);
                                                            if (var69 != (511650374 ^ var194)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -201764304) {
                                                                    break label491;
                                                                }

                                                                var194 ^= 2104704130;
                                                                KillAura var70 = this;
                                                                float var113 = var13;
                                                                float var114 = RotationUtil.generateYawNoise(var113);
                                                                var70.f505 = var114;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != 408991267) {
                                                                    break label491;
                                                                }

                                                                var194 = 664511239 ^ var194;
                                                                KillAura var71 = this;
                                                                float var115 = var14;
                                                                float var116 = RotationUtil.generatePitchNoise(var115);
                                                                var71.f506 = var116;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != 616410650) {
                                                                    break label486;
                                                                }

                                                                var194 = 1391029037 ^ var194;
                                                                KillAura var72 = this;
                                                                TimerUtil var73 = var72.f504;
                                                                var73.reset();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -1275660432) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                                != -1275660432
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                            != (614669858 ^ var194)
                                                                    );

                                                                    int var10000 = 552327189 ^ var194;
                                                                    throw new IOException("double");
                                                                }

                                                                var194 = 1808167703 ^ var194;
                                                            } else {
                                                                var194 = 1674020799 ^ var194;
                                                            }

                                                            EntityLivingBase var74 = target;
                                                            Vec3 var75 = RotationUtil.getHitVec3(var74);
                                                            KillAura var117 = this;
                                                            float var118 = var117.f505;
                                                            float var137 = var11;
                                                            float var119 = var118 * var137;
                                                            double var120 = var119;
                                                            KillAura var159 = this;
                                                            float var160 = var159.f506;
                                                            float var165 = var12;
                                                            float var161 = var160 * var165;
                                                            double var162 = var161;
                                                            KillAura var174 = this;
                                                            float var175 = var174.f505;
                                                            float var179 = var11;
                                                            float var176 = var175 * var179;
                                                            double var177 = var176;
                                                            Vec3 var76 = var75.addVector(var120, var162, var177);
                                                            Vec3 var182 = var76;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -305827893
                                                                )
                                                             {
                                                                break label489;
                                                            }

                                                            var194 = 1190517201 ^ var194;
                                                            Vec3 var77 = var182;
                                                            float[] var78 = RotationUtil.getRotationsToVector(var77);
                                                            var180 = var78;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -630480575
                                                                )
                                                             {
                                                                break label486;
                                                            }

                                                            var194 = 1631321458 ^ var194;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -743159086
                                                                )
                                                             {
                                                                break label488;
                                                            }

                                                            var194 = 634605621 ^ var194;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var194)
                                                                    != 122759906) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var186) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var194)) {
                                                                    case -2055048645:
                                                                        var194 = 1311558714 ^ var194;
                                                                        break;
                                                                    case -47264901:
                                                                        var194 = 1094277906 ^ var194;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -186379287
                                                                )
                                                             {
                                                                break label485;
                                                            }

                                                            var194 = m362(var194, 1560639343);
                                                        } else {
                                                            var194 = 2114711005 ^ var194;
                                                            KillAura var30 = this;
                                                            ModeSetting var31 = var30.noiseMode;
                                                            String var79 = vitxpxksan(m360(), var194);
                                                            byte var32 = (byte)((var31.is(var79)) ? 1 : 0);
                                                            if (var32 != (1995534533 ^ var194)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -1215592917) {
                                                                    break label490;
                                                                }

                                                                var194 = 1995577450 ^ var194;
                                                                KillAura var33 = this;
                                                                TimerUtil var34 = var33.f504;
                                                                long var80 = 350L;
                                                                byte var35 = (byte)((var34.hasTimeElapsed(var80)) ? 1 : 0);
                                                                if (var35 != (223407 ^ var194)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != 1787256) {
                                                                        break label484;
                                                                    }

                                                                    var194 = 446310341 ^ var194;
                                                                    KillAura var36 = this;
                                                                    float var82 = var13;
                                                                    float var83 = RotationUtil.generateYawNoise(var82);
                                                                    var36.f509 = var83;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != -724927664) {
                                                                        break label453;
                                                                    }

                                                                    var194 = 1756964947 ^ var194;
                                                                    KillAura var37 = this;
                                                                    float var84 = var14;
                                                                    float var85 = RotationUtil.generatePitchNoise(var84);
                                                                    var37.f510 = var85;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != -1862059573) {
                                                                        break label530;
                                                                    }

                                                                    var194 = 1442814764 ^ var194;
                                                                    KillAura var38 = this;
                                                                    TimerUtil var39 = var38.f504;
                                                                    var39.reset();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != 1056956585) {
                                                                        break label490;
                                                                    }

                                                                    var194 = 1599688102 ^ var194;
                                                                } else {
                                                                    label471:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var194
                                                                        )) {
                                                                            case 209447:
                                                                                var194 ^= 2022037788;
                                                                                break label471;
                                                                            case 84828931:
                                                                                break;
                                                                            case 1110197057:
                                                                                break label471;
                                                                            case 1597129970:
                                                                            default:
                                                                                break label487;
                                                                        }
                                                                    }
                                                                }

                                                                KillAura var40 = this;
                                                                float var86 = var40.f507;
                                                                KillAura var122 = this;
                                                                float var123 = var122.f509;
                                                                KillAura var6 = this;
                                                                float var138 = var6.f507;
                                                                float var124 = var123 - var138;
                                                                float var139 = 0.1F;
                                                                float var125 = var124 * var139;
                                                                float var87 = var86 + var125;
                                                                var40.f507 = var87;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -1003123301) {
                                                                    break label503;
                                                                }

                                                                var194 = 1155551141 ^ var194;
                                                                KillAura var41 = this;
                                                                float var88 = var41.f508;
                                                                KillAura var126 = this;
                                                                float var127 = var126.f510;
                                                                KillAura var140 = this;
                                                                float var141 = var140.f508;
                                                                float var128 = var127 - var141;
                                                                float var142 = 0.1F;
                                                                float var129 = var128 * var142;
                                                                float var89 = var88 + var129;
                                                                var41.f508 = var89;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -482873167) {
                                                                    break label530;
                                                                }

                                                                var194 ^= 1283064624;
                                                                EntityLivingBase var42 = target;
                                                                Vec3 var43 = RotationUtil.getHitVec3(var42);
                                                                KillAura var90 = this;
                                                                float var91 = var90.f507;
                                                                float var130 = var11;
                                                                float var92 = var91 * var130;
                                                                double var93 = var92;
                                                                KillAura var143 = this;
                                                                float var144 = var143.f508;
                                                                float var7 = var12;
                                                                float var145 = var144 * var7;
                                                                double var146 = var145;
                                                                KillAura var8 = this;
                                                                float var166 = var8.f507;
                                                                float var9 = var11;
                                                                float var167 = var166 * var9;
                                                                double var168 = var167;
                                                                Vec3 var44 = var43.addVector(var93, var146, var168);
                                                                Vec3 var15 = var44;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -2132285133) {
                                                                    break label530;
                                                                }

                                                                var194 = 621612492 ^ var194;
                                                                Vec3 var45 = var15;
                                                                float[] var46 = RotationUtil.getRotationsToVector(var45);
                                                                var180 = var46;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -1466988718) {
                                                                    break label483;
                                                                }

                                                                var194 = 1819126939 ^ var194;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -874323063) {
                                                                    break label490;
                                                                }

                                                                var194 = m362(var194, 516857795);

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var194)
                                                                        != 216693914) {
                                                                        throw null;
                                                                    }

                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var187) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var194)) {
                                                                        case -1173046838:
                                                                            var194 = 203029585 ^ var194;
                                                                            break;
                                                                        case 1033248145:
                                                                            var194 = 2095687898 ^ var194;
                                                                            break;
                                                                        default:
                                                                            throw new IOException("Error in hash");
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -623158462) {
                                                                    break label487;
                                                                }

                                                                label461:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var194)) {
                                                                        case 16874306:
                                                                            var194 ^= 952278650;
                                                                        case 186802871:
                                                                            break label461;
                                                                        case 322878991:
                                                                            break;
                                                                        case 670108528:
                                                                        default:
                                                                            break label486;
                                                                    }
                                                                }
                                                            } else {
                                                                var194 = m362(var194, 620733137);
                                                                EntityLivingBase var65 = target;
                                                                float[] var66 = RotationUtil.getRotations(var65);
                                                                var180 = var66;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    != -1871277918) {
                                                                    break label483;
                                                                }

                                                                var194 = 831989510 ^ var194;
                                                            }
                                                        }

                                                        KillAura var47 = this;
                                                        float[] var95 = var180;
                                                        var47.f502 = var95;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 483371155) {
                                                            break label484;
                                                        }

                                                        var194 = 1279354951 ^ var194;
                                                        KillAura var48 = this;
                                                        BooleanSetting var49 = var48.gcdFix;
                                                        byte var50 = (byte)((var49.isEnabled()) ? 1 : 0);
                                                        if (var50 != (802725205 ^ var194)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 2126834345
                                                                )
                                                             {
                                                                break label489;
                                                            }

                                                            var194 = 749021675 ^ var194;
                                                            KillAura var51 = this;
                                                            float[] var52 = var51.f502;
                                                            byte var96 = (byte)(58569918 ^ var194);
                                                            float var131 = var52[var96];
                                                            double var148 = Math.random();
                                                            double var170 = 0.5;
                                                            double var150 = var148 - var170;
                                                            float var152 = (float)var150;
                                                            float var132 = var131 + var152;
                                                            var52[var96] = var132;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 468559344) {
                                                                break label484;
                                                            }

                                                            var194 ^= 62140153;
                                                            KillAura var53 = this;
                                                            float[] var54 = var53.f502;
                                                            byte var97 = (byte)(13212230 ^ var194);
                                                            float var133 = var54[var97];
                                                            double var153 = Math.random();
                                                            double var172 = 0.5;
                                                            double var155 = var153 - var172;
                                                            float var157 = (float)var155;
                                                            float var164 = 2.0F;
                                                            float var158 = var157 * var164;
                                                            float var134 = var133 + var158;
                                                            var54[var97] = var134;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 105697848) {
                                                                break label503;
                                                            }

                                                            var194 = 589329094 ^ var194;
                                                        } else {
                                                            var194 = 204568020 ^ var194;
                                                        }

                                                        KillAura var55 = this;
                                                        float[] var56 = var55.f502;
                                                        byte var98 = (byte)(602531969 ^ var194);
                                                        float var57 = var56[var98];
                                                        KillAura var99 = this;
                                                        float[] var100 = var99.f502;
                                                        byte var135 = (byte)(602531968 ^ var194);
                                                        float var101 = var100[var135];
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 525288457) {
                                                            break label483;
                                                        }

                                                        var194 = 475900197 ^ var194;
                                                        dev.tenacity.utils.client.addons.rise.RotationUtils.Request var58 = dev.tenacity.utils.client.addons.rise.RotationUtils.request(var57, var101);
                                                        KillAura var102 = this;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -39711455) {
                                                            break label485;
                                                        }

                                                        var194 = 1528552340 ^ var194;
                                                        dev.tenacity.utils.client.addons.rise.RotationUtils.Request var59 = var58.owner(var102);
                                                        byte var103 = (byte)(1689229873 ^ var194);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 628937091) {
                                                            break label486;
                                                        }

                                                        var194 ^= 190025967;
                                                        dev.tenacity.utils.client.addons.rise.RotationUtils.Request var60 = var59.priority(var103);
                                                        float var104 = var10;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 2145408763) {
                                                            var194 ^= 268060695;
                                                            dev.tenacity.utils.client.addons.rise.RotationUtils.Request var61 = var60.speed(var104);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 3282499) {
                                                                break label487;
                                                            }

                                                            var194 = 443300066 ^ var194;
                                                            dev.tenacity.utils.client.addons.rise.RotationUtils.Rotation var62 = dev.tenacity.utils.client.addons.rise.RotationUtils.submit(var61);
                                                            dev.tenacity.utils.client.addons.rise.RotationUtils.Rotation var181 = var62;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -749481645
                                                                )
                                                             {
                                                                break label488;
                                                            }

                                                            var194 = 2056539409 ^ var194;
                                                            KillAura var63 = this;
                                                            dev.tenacity.utils.client.addons.rise.RotationUtils.Rotation var105 = var181;
                                                            float var106 = var105.getYaw();
                                                            var63.f500 = var106;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 133282264) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                            != 133282264
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        != (383290996 ^ var194)
                                                                );

                                                                int var213 = 911220462 ^ var194;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var194 = 1391173138 ^ var194;
                                                            KillAura var64 = this;
                                                            dev.tenacity.utils.client.addons.rise.RotationUtils.Rotation var107 = var181;
                                                            float var108 = var107.getPitch();
                                                            var64.f501 = var108;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                == -1867691702) {
                                                                var194 = 650817048 ^ var194;
                                                                return;
                                                            }
                                                            break label484;
                                                        }
                                                        break label503;
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -487853182) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                            == (22210846 ^ var194)) {
                                                            int var206 = 1512164149 ^ var194;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -724927664
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    == (160398394 ^ var194)) {
                                                                var206 = 1405019655 ^ var194;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1493681781) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                        == (369521543 ^ var194)) {
                                                        int var238 = 1179600483 ^ var194;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 105697848
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                == (1743177407 ^ var194)) {
                                                            var238 = 1721071321 ^ var194;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 2145408763
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    == (829219944 ^ var194)) {
                                                                var238 = 849190434 ^ var194;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        == -1902706485
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                        == (460081567 ^ var194)) {
                                                                    var238 = 1119571993 ^ var194;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                            == -1003123301
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                            == (1119004810 ^ var194)) {
                                                                        var238 = 1988811804 ^ var194;
                                                                        throw new IOException();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -482873167) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1163879305 ^ var194)) {
                                                    int var234 = 1587433261 ^ var194;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -1992156911
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                            == (1016682331 ^ var194)) {
                                                        var234 = 1123653682 ^ var194;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -1862059573
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                == (1827578879 ^ var194)) {
                                                            var234 = 15802670 ^ var194;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    == -2132285133
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                    == (799630028 ^ var194)) {
                                                                var234 = 1152703190 ^ var194;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1871277918) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1869681333 ^ var194)) {
                                                int var230 = 1788111853 ^ var194;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 525288457
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                        == (1113056489 ^ var194)) {
                                                    var230 = 180307908 ^ var194;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -1466988718
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                            == (1021449617 ^ var194)) {
                                                        var230 = 556644003 ^ var194;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 1205135552
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                                == (1955496185 ^ var194)) {
                                                            var230 = 1199299008 ^ var194;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1867691702) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1552628515 ^ var194)) {
                                            int var226 = 1072205182 ^ var194;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 468559344
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1790250319 ^ var194)) {
                                                var226 = 1928504351 ^ var194;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 483371155
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                        == (1200998375 ^ var194)) {
                                                    var226 = 1912492284 ^ var194;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 1787256
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194)
                                                            == (224981923 ^ var194)) {
                                                        var226 = 1689555964 ^ var194;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -39711455) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (254635150 ^ var194)) {
                                        int var223 = 673417453 ^ var194;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -186379287
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (61981268 ^ var194)) {
                                            var223 = 1244379043 ^ var194;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 1033248145
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (159523130 ^ var194)) {
                                                var223 = 1554795492 ^ var194;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -630480575) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (36667624 ^ var194)) {
                                    int var220 = 774374264 ^ var194;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 616410650
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (48896856 ^ var194)) {
                                        var220 = 2011839819 ^ var194;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 628937091
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (787729208 ^ var194)) {
                                            var220 = 1542050881 ^ var194;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 3282499) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (414298551 ^ var194)) {
                                int var216 = 1589423771 ^ var194;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -623158462
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (147721228 ^ var194)) {
                                    var216 = 1579182134 ^ var194;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -2055048645
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1202032588 ^ var194)) {
                                        var216 = 2048514607 ^ var194;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -47264901
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1215466830 ^ var194)) {
                                            var216 = 1863099651 ^ var194;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -743159086) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (31036614 ^ var194)) {
                            int var214 = 1754072954 ^ var194;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -749481645
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1915174534 ^ var194)) {
                                var214 = 177800441 ^ var194;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != 2126834345) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1770907961 ^ var194)) {
                        int var211 = 55313947 ^ var194;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -305827893
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1826475947 ^ var194)) {
                            var211 = 1717552068 ^ var194;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -1215592917) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (1765047818 ^ var194)) {
                    int var208 = 1826483356 ^ var194;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 1056956585
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (71615295 ^ var194)) {
                        var208 = 1514784653 ^ var194;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == -874323063
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (582519173 ^ var194)) {
                            var208 = 205893498 ^ var194;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) != -201764304) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (224139164 ^ var194)) {
                int var204 = 1373376576 ^ var194;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == 408991267
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var194) == (100687605 ^ var194)) {
                    var204 = 287961948 ^ var194;
                    throw new RuntimeException("double");
                }
            }
        }
    }


    public void onMoveInputEvent(MoveInputEvent par0) {
        int var17;
        label144: {
            var17 = 9833161 ^ 1818269604 ^ 192584808;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1012926507) {
                var17 ^= 1249997729;
                KillAura var2 = this;
                byte var4 = (byte)((var2.isEnabled()) ? 1 : 0);
                if (var4 == (755856036 ^ var17)) {
                    var17 = 2045957526 ^ var17;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1751880993) {
                    break label144;
                }

                var17 ^= 1200086493;
                Minecraft var5 = mc;
                EntityPlayerSP var6 = var5.thePlayer;
                if (var6 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1414888395) {
                        var17 = 1047857227 ^ var17;
                        return;
                    }
                    break label144;
                }

                var17 = m362(var17, 2023890132);
                KillAura var7 = this;
                byte var8 = (byte)((var7.m334()) ? 1 : 0);
                if (var8 != (304657325 ^ var17)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1857708696) {
                        break label144;
                    }

                    var17 = 1666528936 ^ var17;
                    byte var9 = (byte)((FakeRotationUtil.isActived()) ? 1 : 0);
                    if (var9 == (1904051461 ^ var17)) {
                        var17 = 1615825306 ^ var17;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1947457493) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1987025672) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (305041500 ^ var17)) {
                                int var31 = 1461688999 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1947457493
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (240826639 ^ var17)) {
                                    var31 = 1289101049 ^ var17;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var17 = 2037465104 ^ var17;
                    byte var10 = (byte)((FakeRotationUtil.isMovementBypassed()) ? 1 : 0);
                    if (var10 != (135054613 ^ var17)) {
                        var17 = m362(var17, 423545226);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1080436904) {
                        break label144;
                    }

                    var17 ^= 1071838441;
                    float var11 = FakeRotationUtil.getPriority();
                    float var3 = 1.0F;
                    float var38;
                    int var12 = (var38 = var11 - var3) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                    if (var12 != (938357244 ^ var17)) {
                        var17 = m362(var17, 651967843);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1083076639) {
                        var17 = 1868802676 ^ var17;
                        byte var13 = PlayerBinding.isForwardPressed();
                        if (var13 == (1485675400 ^ var17)) {
                            var17 = m362(var17, 1237292823);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -999498686) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1476576878) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (534907139 ^ var17)) {
                                    int var29 = 2095358064 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -999498686
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (875439825 ^ var17)) {
                                        var29 = 244917802 ^ var17;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var17 = 20423182 ^ var17;
                        float var14 = FakeRotationUtil.getSmoothedYaw();
                        PlayerBinding.fixStrafe(var14);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -841888718) {
                            var17 = 1216886041 ^ var17;
                            return;
                        }
                        break label144;
                    }
                } else {
                    label134:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 53399095:
                                var17 = 52084530 ^ var17;
                                return;
                            case 444546881:
                                return;
                            case 607772858:
                            default:
                                break label134;
                            case 1815321568:
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1012926507) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1375041798 ^ var17)) {
                    int var10000 = 1374365642 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1083076639
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1589933724 ^ var17)) {
                        var10000 = 2097841445 ^ var17;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1414888395) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (649747687 ^ var17)) {
                int var33 = 494700300 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1857708696
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (839139252 ^ var17)) {
                    var33 = 1315512093 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1751880993
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (254580779 ^ var17)) {
                        var33 = 2121130934 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -841888718
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1403639809 ^ var17)) {
                            var33 = 100690099 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1080436904
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (6799641 ^ var17)) {
                                var33 = 376528915 ^ var17;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var12 = 1127628089 ^ 605898891 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1653558995) {
            var12 = 904469765 ^ var12;
            KillAura var2 = this;
            byte var4 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var4 != (1505293535 ^ var12)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -842553606) {
                    var12 ^= 242509;
                    Minecraft var5 = mc;
                    EntityPlayerSP var6 = var5.thePlayer;
                    if (var6 == null) {
                        var12 = m362(var12, 645772277);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -841335662) {
                        var12 ^= 1120870692;
                        KillAura var7 = this;
                        BlockingManager var8 = var7.f503;
                        SendPacketEvent var3 = par0;
                        Packet var9 = var3.getPacket();
                        var8.onPacketSend(var9);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -610060880) {
                            var12 = 1689424593 ^ var12;
                            return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -841335662) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (697082707 ^ var12)) {
                        int var17 = 1140479683 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -842553606
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1052727826 ^ var12)) {
                            var17 = 993852380 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -610060880
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1762648729 ^ var12)) {
                                var17 = 1217695602 ^ var12;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            } else {
                var12 = m362(var12, 645791928);
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1653558995) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1486620544 ^ var12));

            int var10000 = 991156681 ^ var12;
            throw new IllegalAccessException("double");
        }
    }


    public void onCancelUseEvent(CancelUseEvent par0) {
        int var10 = 1930383326 ^ 1530593795 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 443977129) {
            var10 ^= 54682044;
            KillAura var2 = this;
            byte var3 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var3 == (537702409 ^ var10)) {
                var10 = m362(var10, 1678497024);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 6651977) {
                var10 ^= 507502537;
                KillAura var4 = this;
                BlockingManager var5 = var4.f503;
                byte var6 = (byte)((var5.isBlockingIntent()) ? 1 : 0);
                if (var6 == (1043558336 ^ var10)) {
                    var10 = m362(var10, 2050230985);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -241467903) {
                    var10 ^= 250416194;
                    CancelUseEvent var7 = par0;
                    var7.cancel();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2030887919) {
                        var10 = 1960380043 ^ var10;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 443977129) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (327596866 ^ var10)) {
                int var10000 = 1977161714 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2030887919
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1769088486 ^ var10)) {
                    var10000 = 1313203228 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -241467903
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1970824344 ^ var10)) {
                        var10000 = 1089202534 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 6651977
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (23468547 ^ var10)) {
                            var10000 = 837372200 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 540747850
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1188785390 ^ var10)) {
                                var10000 = 1908122896 ^ var10;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }


    public void onClickEvent(ClickEvent par0) {
        int var7 = 1131544822 ^ 1904397732 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -867005999) {
            var7 ^= 499248529;
            KillAura var2 = this;
            byte var3 = (byte)((var2.m338()) ? 1 : 0);
            if (var3 != (608943275 ^ var7)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 576578905) {
                    var7 ^= 1172278531;
                    ClickEvent var4 = par0;
                    var4.cancel();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 211914051) {
                        var7 = 1001529108 ^ var7;
                        return;
                    }
                }
            } else {
                label46:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                        case 106076608:
                            var7 = 2121110039 ^ var7;
                            return;
                        case 133881943:
                            return;
                        case 406647397:
                            break;
                        case 444742480:
                        default:
                            break label46;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -867005999) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1018745499 ^ var7)) {
                int var10000 = 1597222342 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 211914051
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1332600971 ^ var7)) {
                    var10000 = 705457766 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -785287710
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1887524741 ^ var7)) {
                        var10000 = 919736480 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 576578905
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (551522629 ^ var7)) {
                            var10000 = 1659590824 ^ var7;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }


    public void onClickEventRight(ClickEventRight par0) {
        int var9 = 1774537398 ^ 1233577448 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1506384305) {
            var9 = 410451895 ^ var9;
            KillAura var2 = this;
            byte var3 = (byte)((var2.m326()) ? 1 : 0);
            if (var3 != (860867713 ^ var9)) {
                var9 = m362(var9, 1270762505);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1702992887) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1702992887) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1312603360 ^ var9));

                int var17 = 1227915660 ^ var9;
                throw new IOException("double");
            }

            var9 = 951037755 ^ var9;
            KillAura var4 = this;
            byte var5 = (byte)((var4.m338()) ? 1 : 0);
            if (var5 == (199254970 ^ var9)) {
                var9 = 1930552114 ^ var9;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1594039760) {
                var9 = 655981324 ^ var9;
                ClickEventRight var6 = par0;
                var6.cancel();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1741211057) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1741211057) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (83002047 ^ var9));

                    int var16 = 1465332675 ^ var9;
                    throw new IOException("double");
                }

                var9 = 1409849406 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1594039760) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1312658312 ^ var9)) {
                int var10000 = 1898767437 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1506384305
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1047945880 ^ var9)) {
                    var10000 = 1677123545 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }


    public void onBlockEvent(BlockEvent par0) {
        int var10 = 494943914 ^ 1061274836 ^ 192584808;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1306210481) {
            var10 ^= 2131836070;
            KillAura var2 = this;
            byte var3 = (byte)((var2.isEnabled()) ? 1 : 0);
            if (var3 == (1454004912 ^ var10)) {
                var10 = m362(var10, 523210987);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1252862590) {
                var10 = 414858219 ^ var10;
                KillAura var4 = this;
                BlockingManager var5 = var4.f503;
                byte var6 = (byte)((var5.isBlockingIntent()) ? 1 : 0);
                if (var6 != (1309696347 ^ var10)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1887636186) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1278104282) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1355738782 ^ var10)) {
                                int var18 = 1463352688 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1887636186
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2132263419 ^ var10)) {
                                    var18 = 2119477002 ^ var10;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var10 = 1360442890 ^ var10;
                    BlockEvent var7 = par0;
                    var7.cancel();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -130631032) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -130631032) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2009038108 ^ var10));

                        int var17 = 552027840 ^ var10;
                        throw new RuntimeException("double");
                    }

                    var10 = 1451433226 ^ var10;
                } else {
                    var10 = 127249152 ^ var10;
                }

                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1306210481) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (665275237 ^ var10)) {
                int var10000 = 741944825 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1252862590
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (567799740 ^ var10)) {
                    var10000 = 891294498 ^ var10;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    private boolean m338() {
        int var13;
        label183: {
            label191: {
                var13 = 58316811 ^ 62973806 ^ 192584808;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1578965096) {
                    var13 = 1646180609 ^ var13;
                    KillAura var1 = this;
                    BlockingManager var2 = var1.f503;
                    byte var3 = (byte)((var2.isBlockingIntent()) ? 1 : 0);
                    if (var3 != (1776097804 ^ var13)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1323880547) {
                            var13 = 1868918299 ^ var13;
                            return (((byte)(112751638 ^ var13)) != 0);
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1323880547) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (852919662 ^ var13));

                        int var32 = 231126795 ^ var13;
                        throw new IllegalAccessException("double");
                    }

                    label179:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                            case 38944006:
                            default:
                                break label191;
                            case 219941802:
                                var13 ^= 113341657;
                                break label179;
                            case 1003617041:
                                break;
                            case 1483980725:
                                break label179;
                        }
                    }

                    KillAura var4 = this;
                    byte var5 = (byte)((var4.isEnabled()) ? 1 : 0);
                    if (var5 == (1864134357 ^ var13)) {
                        var13 = 750374211 ^ var13;
                        break label183;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 2028172971) {
                        break label191;
                    }

                    var13 = 1427352153 ^ var13;
                    EntityLivingBase var6 = target;
                    if (var6 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -797039519) {
                            var13 = 1033416945 ^ var13;
                            KillAura var7 = this;
                            byte var8 = (byte)((var7.m325()) ? 1 : 0);
                            if (var8 != (127366269 ^ var13)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1018930152) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1018930152) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (942941432 ^ var13));

                                    int var27 = 219986251 ^ var13;
                                    throw new RuntimeException("double");
                                }

                                var13 = 972602872 ^ var13;
                                byte var9 = (byte)(1047513476 ^ var13);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -209826775) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -209826775) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1128815589 ^ var13));

                                    int var26 = 1851649534 ^ var13;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                        case 148216793:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 902013112) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1529107274 ^ var13));

                                            int var25 = 66070100 ^ var13;
                                            throw new IOException("double");
                                        case 150513694:
                                            var13 ^= 983045632;
                                        case 1599605422:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 78144891) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var14) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                                    case -1458035589:
                                                        var13 = 1576071515 ^ var13;
                                                        break;
                                                    case 666827816:
                                                        var13 = m362(var13, 740567633);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1184870049) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1184870049) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (775477748 ^ var13)
                                                    );

                                                    int var24 = 1302890393 ^ var13;
                                                    throw new IOException("double");
                                                }

                                                var13 = m362(var13, 2061153455);
                                                return (var9 != 0);
                                            }
                                        case 1309970174:
                                    }
                                }
                            }

                            var13 = 1144182763 ^ var13;
                            break label183;
                        }
                    } else {
                        label172:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                case 8304320:
                                    var13 ^= 2041210650;
                                case 881268859:
                                    break label183;
                                case 1716396090:
                                default:
                                    break label172;
                                case 1849212124:
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1458035589) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (844844352 ^ var13)) {
                        int var10000 = 1333805909 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -797039519
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1831589512 ^ var13)) {
                            var10000 = 1510857014 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1578965096
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (632103439 ^ var13)) {
                                var10000 = 772748625 ^ var13;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 2028172971) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (802178454 ^ var13)) {
                    int var29 = 1419275953 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1874195494
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1420062861 ^ var13)) {
                        var29 = 780213619 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 666827816
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2117924317 ^ var13)) {
                            var29 = 1760394281 ^ var13;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        byte var33 = (byte)(1134928790 ^ var13);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 489495730) {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 489495730) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1759974781 ^ var13));

            int var28 = 1573661303 ^ var13;
            throw new IOException("double");
        } else {
            var13 = 296542957 ^ var13;
            return (var33 != 0);
        }
    }


    public void onRender3DEvent(Render3DEvent par0) {
        int var45;
        label292: {
            label267: {
                label296: {
                    label293: {
                        var45 = 174131611 ^ 1135268907 ^ 192584808;
                        label253:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 361369282) {
                            var45 ^= 1784723377;
                            KillAura var2 = this;
                            byte var9 = (byte)((var2.isEnabled()) ? 1 : 0);
                            if (var9 == (684848745 ^ var45)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1183822665) {
                                    var45 = 581179107 ^ var45;
                                    return;
                                }
                                break label293;
                            }

                            var45 = m362(var45, 1242097540);
                            KillAura var10 = this;
                            BooleanSetting var11 = var10.esp;
                            byte var12 = (byte)((var11.isEnabled()) ? 1 : 0);
                            if (var12 == (1658393069 ^ var45)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 382242667) {
                                    var45 ^= 1716670797;
                                    KillAura var31 = this;
                                    Object var37 = null;
                                    var31.f518 = (EntityLivingBase)var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 609879296) {
                                        var45 = 481461066 ^ var45;
                                        return;
                                    }
                                }
                                break label293;
                            }

                            var45 = m362(var45, 1038188570);
                            KillAura var13 = this;
                            Animation var14 = var13.f517;
                            EntityLivingBase var3 = target;
                            Direction var38;
                            if (var3 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -104558662) {
                                    break label292;
                                }

                                var45 ^= 586135303;
                                var38 = Direction.FORWARDS;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -289851517) {
                                    break label292;
                                }

                                var45 = 274616849 ^ var45;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 70926330) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var46) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                        case 1816897291:
                                            var45 = m362(var45, 1968740226);
                                            break;
                                        case 2046919059:
                                            var45 = 2006045521 ^ var45;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -963699944) {
                                    break label296;
                                }

                                var45 = 1768478057 ^ var45;
                            } else {
                                var45 ^= 1274618617;
                                var38 = Direction.BACKWARDS;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1509058448) {
                                    break label293;
                                }

                                var45 = 1702397188 ^ var45;
                            }

                            Animation var15 = var14.setDirection(var38);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1916161965) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1916161965) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (896319099 ^ var45));

                                int var67 = 180297927 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 1640434014 ^ var45;
                            EntityLivingBase var16 = target;
                            if (var16 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -2081293664) {
                                    break label267;
                                }

                                var45 = 96565817 ^ var45;
                                KillAura var17 = this;
                                EntityLivingBase var32 = target;
                                var17.f518 = var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1376113816) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1376113816) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1177944742 ^ var45));

                                    int var65 = 1462249801 ^ var45;
                                    throw new RuntimeException("double");
                                }

                                var45 = 1868516842 ^ var45;
                            } else {
                                label245:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                        case 70947025:
                                            break label245;
                                        case 267684556:
                                            var45 ^= 1788753875;
                                            break label245;
                                        case 1405610615:
                                            break;
                                        case 1914686036:
                                        default:
                                            break label296;
                                    }
                                }
                            }

                            KillAura var18 = this;
                            Animation var19 = var18.f517;
                            Direction var33 = Direction.BACKWARDS;
                            byte var20 = (byte)((var19.finished(var33)) ? 1 : 0);
                            if (var20 != (2061502599 ^ var45)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -687848389) {
                                    break label292;
                                }

                                var45 ^= 103350519;
                                KillAura var21 = this;
                                Object var34 = null;
                                var21.f518 = (EntityLivingBase)var34;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -431471741) {
                                    break label296;
                                }

                                var45 ^= 1213476278;
                            } else {
                                label260:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                        case 171943622:
                                        default:
                                            break label253;
                                        case 236087909:
                                            var45 ^= 1316826433;
                                            break label260;
                                        case 467506673:
                                            break;
                                        case 1382383049:
                                            break label260;
                                    }
                                }
                            }

                            KillAura var22 = this;
                            EntityLivingBase var23 = var22.f518;
                            if (var23 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1528222159) {
                                    var45 = 1887198634 ^ var45;
                                    return;
                                }
                            } else {
                                label227:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                        case 99634610:
                                            var45 ^= 1819713964;
                                        case 1215881316:
                                            break label227;
                                        case 1291524372:
                                            break;
                                        case 1987570035:
                                        default:
                                            break label267;
                                    }
                                }

                                KillAura var24 = this;
                                GradientColorWheel var25 = var24.f515;
                                var25.setColors();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -950262958) {
                                    break label296;
                                }

                                var45 ^= 1875011119;
                                KillAura var26 = this;
                                GradientColorWheel var27 = var26.f515;
                                Color var28 = var27.getColor1();
                                Color var8 = var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1186000343) {
                                    var45 = 342726087 ^ var45;
                                    KillAura var29 = this;
                                    EntityLivingBase var30 = var29.f518;
                                    Render3DEvent var35 = par0;
                                    float var36 = var35.getTicks();
                                    double var4 = 0.75;
                                    Color var6 = var8;
                                    int var39 = var6.getRGB();
                                    KillAura var7 = this;
                                    Animation var40 = var7.f517;
                                    Double var41 = var40.getOutput();
                                    float var42 = var41.floatValue();
                                    RenderUtil.drawCircle(var30, var36, var4, var39, var42);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 438549521) {
                                        var45 = 872786218 ^ var45;
                                        return;
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 438549521) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1490328541 ^ var45)) {
                                            int var57 = 1733202057 ^ var45;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 2046919059
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (426444325 ^ var45)) {
                                                var57 = 82354357 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1043456176
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1313740713 ^ var45)
                                                    )
                                                 {
                                                    var57 = 1265341277 ^ var45;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break label293;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 361369282) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1142280587 ^ var45));

                        int var64 = 1388467860 ^ var45;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1509058448) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1661333865 ^ var45)) {
                            int var68 = 1215944318 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 382242667
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1567140593 ^ var45)) {
                                var68 = 240417784 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 609879296
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1317735094 ^ var45)) {
                                    var68 = 904563177 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1528222159
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1721528240 ^ var45)) {
                                        var68 = 1262519051 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1183822665
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1218754961 ^ var45)) {
                                            var68 = 764050542 ^ var45;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1186000343
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1115828278 ^ var45)) {
                                                var68 = 1972482378 ^ var45;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -963699944) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1217560711 ^ var45)) {
                        int var60 = 926798892 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -950262958
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (555339218 ^ var45)) {
                            var60 = 2022823842 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -431471741
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (209351280 ^ var45)) {
                                var60 = 1443151129 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1173424832
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1588626315 ^ var45)) {
                                    var60 = 1431962714 ^ var45;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -2081293664) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (199341815 ^ var45));

            int var66 = 1908379365 ^ var45;
            throw new IOException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -104558662) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1941285382 ^ var45)) {
                int var10000 = 186612721 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -687848389
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (753689078 ^ var45)) {
                    var10000 = 98767214 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -289851517
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1701189689 ^ var45)) {
                        var10000 = 1917996650 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static {
        f522[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f522[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f522[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f522[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f522[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f522[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f522[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f522[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f522[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f522[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f522[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f522[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f522[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f522[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f522[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(979455391925796831L).nextInt();
        f519 = 856094495 ^ var3;
    }

    public static String vitxpxksan(byte[] par0, int par1) {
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
        String var29 = f521;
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

    private static byte[] m346() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
    }

    private static byte[] m347() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 4};
    }

    private static byte[] m348() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 8};
    }

    private static byte[] m349() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 12};
    }

    private static byte[] m350() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 16};
    }

    private static byte[] m351() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 22};
    }

    private static byte[] m352() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 28};
    }

    private static byte[] m353() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 34};
    }

    private static byte[] m354() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 38};
    }

    private static byte[] m355() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 44};
    }

    private static byte[] m356() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 49};
    }

    private static byte[] m357() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 55};
    }

    private static byte[] m358() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 62};
    }

    private static byte[] m359() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 68};
    }

    private static byte[] m360() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 72};
    }

    private static byte[] m361() {
        return new byte[]{
            49,
            127,
            50,
            90,
            51,
            89,
            51,
            84,
            49,
            119,
            55,
            87,
            50,
            91,
            50,
            84,
            51,
            124,
            57,
            86,
            57,
            93,
            53,
            84,
            51,
            125,
            57,
            95,
            51,
            86,
            50,
            92,
            49,
            97,
            50,
            79,
            54,
            94,
            48,
            68,
            49,
            82,
            50,
            90,
            49,
            100,
            49,
            71,
            50,
            95,
            50,
            76,
            53,
            81,
            49,
            95,
            49,
            96,
            50,
            81,
            56,
            86,
            48,
            94,
            51,
            92,
            49,
            86,
            49,
            119,
            53,
            93,
            50,
            89,
            56,
            81,
            55,
            126,
            56,
            90,
            57,
            64,
            54,
            88,
            50,
            86,
            48,
            84,
            49,
            126,
            49,
            91,
            52,
            74,
            48,
            83,
            56,
            87,
            51,
            124,
            55,
            87,
            49,
            65,
            51,
            95,
            52,
            82,
            50,
            91,
            55,
            98,
            51,
            85,
            56,
            88,
            50,
            81,
            52,
            91,
            52,
            95,
            52,
            89,
            57,
            98,
            53,
            95,
            51,
            91,
            51,
            92,
            54,
            87,
            49,
            65,
            49,
            102,
            48,
            88,
            52,
            80,
            57,
            68,
            49,
            116,
            57,
            90,
            53,
            70,
            52,
            70,
            51,
            86,
            49,
            106,
            57,
            92,
            53,
            94
        };
    }

    private static int m362(int par0, int par1) {
        return par0 ^ par1;
    }
}
