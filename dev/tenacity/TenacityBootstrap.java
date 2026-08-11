package dev.tenacity;


import dev.tenacity.utils.misc.DiscordProfile;
import dev.tenacity.commands.impl.LoadCommand;
import dev.tenacity.utils.client.addons.legacy.ScriptFileManager;
import dev.tenacity.utils.objects.IntentAccount;
import dev.tenacity.utils.player.BedManager;
import dev.tenacity.utils.client.TenacityViaManager;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.commands.impl.HideCommand;
import dev.tenacity.module.impl.mods.MoBends;
import dev.tenacity.commands.Command;
import dev.tenacity.commands.CommandHandler;
import dev.tenacity.commands.impl.BindCommand;
import dev.tenacity.commands.impl.ClearBindsCommand;
import dev.tenacity.commands.impl.ClearConfigCommand;
import dev.tenacity.commands.impl.CopyNameCommand;
import dev.tenacity.commands.impl.FriendCommand;
import dev.tenacity.commands.impl.HelpCommand;
import dev.tenacity.commands.impl.ScriptCommand;
import dev.tenacity.commands.impl.SettingCommand;
import dev.tenacity.commands.impl.ToggleCommand;
import dev.tenacity.commands.impl.UnbindCommand;
import dev.tenacity.commands.impl.VClipCommand;
import dev.tenacity.config.ConfigManager;
import dev.tenacity.config.DragManager;
import dev.tenacity.event.EventManager;
import dev.tenacity.ui.altmanager.GuiAltManager;
import dev.tenacity.utils.misc.NetworkingUtils;
import dev.tenacity.utils.render.Theme;
import dev.tenacity.utils.server.PingerUtils;
import dev.tenacity.module.impl.combat.AntiBot;
import dev.tenacity.module.impl.combat.BackTrack;
import dev.tenacity.module.impl.combat.Clicker;
import dev.tenacity.module.impl.combat.Displace;
import dev.tenacity.module.impl.combat.HitSelect;
import dev.tenacity.module.impl.combat.KnockbackDelay;
import dev.tenacity.module.impl.combat.SprintReset;
import dev.tenacity.module.impl.combat.Stasis;
import dev.tenacity.module.impl.combat.Teams;
import dev.tenacity.module.impl.exploit.JoinClaim;
import dev.tenacity.module.impl.exploit.LagRange;
import dev.tenacity.module.impl.misc.DelayRemover;
import dev.tenacity.module.impl.player.BedAura;
import dev.tenacity.module.impl.player.BlockIn;
import dev.tenacity.module.impl.player.Clutch;
import dev.tenacity.module.impl.player.NoWeb;
import dev.tenacity.module.impl.display.ArrayListMod;
import dev.tenacity.module.impl.display.ClickGUIMod;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.impl.display.Keystrokes;
import dev.tenacity.module.impl.display.NotificationsMod;
import dev.tenacity.module.impl.display.PlayerList;
import dev.tenacity.module.impl.display.PostProcessing;
import dev.tenacity.module.impl.display.Radar;
import dev.tenacity.module.impl.display.ScoreboardMod;
import dev.tenacity.module.impl.display.Statistics;
import dev.tenacity.module.impl.display.TargetHUDMod;
import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.module.impl.mods.DragonWings;
import dev.tenacity.module.impl.mods.EntityCulling;
import dev.tenacity.module.impl.mods.ItemPhysics;
import dev.tenacity.module.impl.render.Ambience;
import dev.tenacity.module.impl.render.Animations;
import dev.tenacity.module.impl.render.Breadcrumbs;
import dev.tenacity.module.impl.render.BrightPlayers;
import dev.tenacity.module.impl.render.Brightness;
import dev.tenacity.module.impl.render.Chams;
import dev.tenacity.module.impl.render.ChinaHat;
import dev.tenacity.module.impl.render.ColorSaturation;
import dev.tenacity.module.impl.render.ESP2D;
import dev.tenacity.module.impl.render.EntityEffects;
import dev.tenacity.module.impl.render.Glint;
import dev.tenacity.module.impl.render.GlowESP;
import dev.tenacity.module.impl.render.Hitmarkers;
import dev.tenacity.module.impl.render.JumpCircle;
import dev.tenacity.module.impl.render.MotionBlur;
import dev.tenacity.module.impl.render.NoHurtCam;
import dev.tenacity.module.impl.render.Nothirium;
import dev.tenacity.module.impl.render.Spotify;
import dev.tenacity.module.impl.render.Streamer;
import dev.tenacity.module.impl.render.XRay;
import dev.tenacity.module.impl.render.killeffects.KillEffects;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.AutoPot;
import dev.tenacity.module.impl.combat.Criticals;
import dev.tenacity.module.impl.combat.FastBow;
import dev.tenacity.module.impl.combat.KeepSprint;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.impl.combat.TargetStrafe;
import dev.tenacity.module.impl.combat.Velocity;
import dev.tenacity.module.impl.exploit.AntiInvis;
import dev.tenacity.module.impl.exploit.Crasher;
import dev.tenacity.module.impl.exploit.Disabler;
import dev.tenacity.module.impl.exploit.Regen;
import dev.tenacity.module.impl.misc.AutoAuthenticate;
import dev.tenacity.module.impl.misc.AutoHypixel;
import dev.tenacity.module.impl.misc.AutoRespawn;
import dev.tenacity.module.impl.misc.HackerDetector;
import dev.tenacity.module.impl.misc.Killsults;
import dev.tenacity.module.impl.misc.MCF;
import dev.tenacity.module.impl.misc.NoRotate;
import dev.tenacity.module.impl.misc.Spammer;
import dev.tenacity.module.impl.movement.FastLadder;
import dev.tenacity.module.impl.movement.Flight;
import dev.tenacity.module.impl.movement.InventoryMove;
import dev.tenacity.module.impl.movement.Jesus;
import dev.tenacity.module.impl.movement.LongJump;
import dev.tenacity.module.impl.movement.Scaffold;
import dev.tenacity.module.impl.movement.Speed;
import dev.tenacity.module.impl.movement.Spider;
import dev.tenacity.module.impl.movement.Sprint;
import dev.tenacity.module.impl.movement.Step;
import dev.tenacity.module.impl.player.AntiVoid;
import dev.tenacity.module.impl.player.AutoTool;
import dev.tenacity.module.impl.player.Blink;
import dev.tenacity.module.impl.player.ChestStealer;
import dev.tenacity.module.impl.player.FastPlace;
import dev.tenacity.module.impl.player.Freecam;
import dev.tenacity.module.impl.player.InvManager;
import dev.tenacity.module.impl.player.NoFall;
import dev.tenacity.module.impl.player.NoSlow;
import dev.tenacity.module.impl.player.SafeWalk;
import dev.tenacity.module.impl.player.SpeedMine;
import dev.tenacity.module.impl.player.Timer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityBootstrap {
    private static final HashMap<Object, Module> f2200;
    private static int f2201;
    private transient int f2202;
    private static byte[] f2203 = m2224();
    private static String[] f2204 = new String[15];

    public TenacityBootstrap() {
        super();
        int var4 = 1562762072 ^ 238980109;
        
        
        var4 = m2243(var4, 128864464);
        var4 = 740068025 ^ 1578667937 ^ Integer.parseInt("649134749");
        this.f2202 = 395010564 ^ f2201;
        var4 = m2243(var4, 1582382586);
    }

    public static void start() {
        int var533;
        label1339: {
            label1474: {
                label1475: {
                    label1476: {
                        label1331: {
                            label1330: {
                                label1329: {
                                    label1328: {
                                        label1477: {
                                            label1478: {
                                                label1323: {
                                                    label1322: {
                                                        label1321: {
                                                            label1320: {
                                                                label1461: {
                                                                    label1318: {
                                                                        label1317: {
                                                                            label1316: {
                                                                                label1315: {
                                                                                    label1314: {
                                                                                        label1313: {
                                                                                            label1312: {
                                                                                                label1311: {
                                                                                                    label1310: {
                                                                                                        label1309: {
                                                                                                            label1479: {
                                                                                                                label1480: {
                                                                                                                    label1304: {
                                                                                                                        label1303: {
                                                                                                                            label1302: {
                                                                                                                                label1301: {
                                                                                                                                    label1300: {
                                                                                                                                        label1299: {
                                                                                                                                            label1298: {
                                                                                                                                                var533 = 258200531
                                                                                                                                                    ^ 1524395576
                                                                                                                                                    ^ 691454879;
                                                                                                                                                var533 = 225288157
                                                                                                                                                    ^ var533;
                                                                                                                                                Client var0 = Client.INSTANCE;
                                                                                                                                                IntentAccount var1 = new IntentAccount();
                                                                                                                                                var0.setIntentAccount(
                                                                                                                                                    var1
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var533
                                                                                                                                                    )
                                                                                                                                                    == -1893266101
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var533 = 1286143439
                                                                                                                                                        ^ var533;
                                                                                                                                                    Client var5 = Client.INSTANCE;
                                                                                                                                                    ModuleManager var223 = new ModuleManager();
                                                                                                                                                    var5.setModuleCollection(
                                                                                                                                                        var223
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -362749135
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1298;
                                                                                                                                                    }

                                                                                                                                                    var533 = 88143687
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var6 = f2200;
                                                                                                                                                    Class<AntiBot> var224 = AntiBot.class;
                                                                                                                                                    AntiBot var334 = new AntiBot();
                                                                                                                                                    Object var7 = var6.put(
                                                                                                                                                        var224,
                                                                                                                                                        var334
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1066968823
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1299;
                                                                                                                                                    }

                                                                                                                                                    var533 = 915693950
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var8 = f2200;
                                                                                                                                                    Class<Teams> var225 = Teams.class;
                                                                                                                                                    Teams var335 = new Teams();
                                                                                                                                                    Object var9 = var8.put(
                                                                                                                                                        var225,
                                                                                                                                                        var335
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1959023352
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1300;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1101809213
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var10 = f2200;
                                                                                                                                                    Class<HitSelect> var226 = HitSelect.class;
                                                                                                                                                    HitSelect var336 = new HitSelect();
                                                                                                                                                    Object var11 = var10.put(
                                                                                                                                                        var226,
                                                                                                                                                        var336
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 2040947474
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1301;
                                                                                                                                                    }

                                                                                                                                                    var533 = 39935123
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var12 = f2200;
                                                                                                                                                    Class<Clicker> var227 = Clicker.class;
                                                                                                                                                    Clicker var337 = new Clicker();
                                                                                                                                                    Object var13 = var12.put(
                                                                                                                                                        var227,
                                                                                                                                                        var337
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1789691786
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1302;
                                                                                                                                                    }

                                                                                                                                                    var533 = 544037625
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var14 = f2200;
                                                                                                                                                    Class<KillAura> var228 = KillAura.class;
                                                                                                                                                    KillAura var338 = new KillAura();
                                                                                                                                                    Object var15 = var14.put(
                                                                                                                                                        var228,
                                                                                                                                                        var338
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1774604355
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1298;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1722339131
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var16 = f2200;
                                                                                                                                                    Class<Velocity> var229 = Velocity.class;
                                                                                                                                                    Velocity var339 = new Velocity();
                                                                                                                                                    Object var17 = var16.put(
                                                                                                                                                        var229,
                                                                                                                                                        var339
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1551903128
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1303;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1162170042
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var18 = f2200;
                                                                                                                                                    Class<Criticals> var230 = Criticals.class;
                                                                                                                                                    Criticals var340 = new Criticals();
                                                                                                                                                    Object var19 = var18.put(
                                                                                                                                                        var230,
                                                                                                                                                        var340
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1990876234
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1299;
                                                                                                                                                    }

                                                                                                                                                    var533 = 391807333
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var20 = f2200;
                                                                                                                                                    Class<AutoPot> var231 = AutoPot.class;
                                                                                                                                                    AutoPot var341 = new AutoPot();
                                                                                                                                                    Object var21 = var20.put(
                                                                                                                                                        var231,
                                                                                                                                                        var341
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -864135326
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -864135326
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1787431939
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var640 = 646077949
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1700650376
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var22 = f2200;
                                                                                                                                                    Class<FastBow> var232 = FastBow.class;
                                                                                                                                                    FastBow var342 = new FastBow();
                                                                                                                                                    Object var23 = var22.put(
                                                                                                                                                        var232,
                                                                                                                                                        var342
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -426722527
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -426722527
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1345873881
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var639 = 2127934298
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1841547876
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var24 = f2200;
                                                                                                                                                    Class<KeepSprint> var233 = KeepSprint.class;
                                                                                                                                                    KeepSprint var343 = new KeepSprint();
                                                                                                                                                    Object var25 = var24.put(
                                                                                                                                                        var233,
                                                                                                                                                        var343
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -2003900414
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1304;
                                                                                                                                                    }

                                                                                                                                                    var533 = 323405797
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var26 = f2200;
                                                                                                                                                    Class<SprintReset> var234 = SprintReset.class;
                                                                                                                                                    SprintReset var344 = new SprintReset();
                                                                                                                                                    Object var27 = var26.put(
                                                                                                                                                        var234,
                                                                                                                                                        var344
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 314103594
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 314103594
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1463745702
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var635 = 12291125
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1208912055
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var28 = f2200;
                                                                                                                                                    Class<BackTrack> var235 = BackTrack.class;
                                                                                                                                                    BackTrack var345 = new BackTrack();
                                                                                                                                                    Object var29 = var28.put(
                                                                                                                                                        var235,
                                                                                                                                                        var345
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1389138576
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1389138576
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    8996415
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var634 = 806043073
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1977837777
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var30 = f2200;
                                                                                                                                                    Class<Displace> var236 = Displace.class;
                                                                                                                                                    Displace var346 = new Displace();
                                                                                                                                                    Object var31 = var30.put(
                                                                                                                                                        var236,
                                                                                                                                                        var346
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -36187109
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1480;
                                                                                                                                                    }

                                                                                                                                                    var533 = 57169475
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var32 = f2200;
                                                                                                                                                    Class<KnockbackDelay> var237 = KnockbackDelay.class;
                                                                                                                                                    KnockbackDelay var347 = new KnockbackDelay();
                                                                                                                                                    Object var33 = var32.put(
                                                                                                                                                        var237,
                                                                                                                                                        var347
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -426416637
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1479;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1184069931
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var34 = f2200;
                                                                                                                                                    Class<Stasis> var238 = Stasis.class;
                                                                                                                                                    Stasis var348 = new Stasis();
                                                                                                                                                    Object var35 = var34.put(
                                                                                                                                                        var238,
                                                                                                                                                        var348
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -770789543
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -770789543
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    115134945
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var628 = 994630768
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1612470277
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var36 = f2200;
                                                                                                                                                    Class<LagRange> var239 = LagRange.class;
                                                                                                                                                    LagRange var349 = new LagRange();
                                                                                                                                                    Object var37 = var36.put(
                                                                                                                                                        var239,
                                                                                                                                                        var349
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -756256910
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1300;
                                                                                                                                                    }

                                                                                                                                                    var533 = 827931913
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var38 = f2200;
                                                                                                                                                    Class<Disabler> var240 = Disabler.class;
                                                                                                                                                    Disabler var350 = new Disabler();
                                                                                                                                                    Object var39 = var38.put(
                                                                                                                                                        var240,
                                                                                                                                                        var350
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1478854459
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1309;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1260862532
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var40 = f2200;
                                                                                                                                                    Class<AntiInvis> var241 = AntiInvis.class;
                                                                                                                                                    AntiInvis var351 = new AntiInvis();
                                                                                                                                                    Object var41 = var40.put(
                                                                                                                                                        var241,
                                                                                                                                                        var351
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 18638105
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1310;
                                                                                                                                                    }

                                                                                                                                                    var533 = 729317685
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var42 = f2200;
                                                                                                                                                    Class<Regen> var242 = Regen.class;
                                                                                                                                                    Regen var352 = new Regen();
                                                                                                                                                    Object var43 = var42.put(
                                                                                                                                                        var242,
                                                                                                                                                        var352
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1524133040
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1524133040
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1238328036
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var623 = 453770604
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 858690129
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var44 = f2200;
                                                                                                                                                    Class<Crasher> var243 = Crasher.class;
                                                                                                                                                    Crasher var353 = new Crasher();
                                                                                                                                                    Object var45 = var44.put(
                                                                                                                                                        var243,
                                                                                                                                                        var353
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1012072903
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1311;
                                                                                                                                                    }

                                                                                                                                                    var533 = 539136269
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var46 = f2200;
                                                                                                                                                    Class<JoinClaim> var244 = JoinClaim.class;
                                                                                                                                                    JoinClaim var354 = new JoinClaim();
                                                                                                                                                    Object var47 = var46.put(
                                                                                                                                                        var244,
                                                                                                                                                        var354
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1028098480
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1304;
                                                                                                                                                    }

                                                                                                                                                    var533 = 566624401
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var48 = f2200;
                                                                                                                                                    Class<Crasher> var245 = Crasher.class;
                                                                                                                                                    Crasher var355 = new Crasher();
                                                                                                                                                    Object var49 = var48.put(
                                                                                                                                                        var245,
                                                                                                                                                        var355
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -863472935
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -863472935
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1105040931
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var620 = 188559637
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1902859818
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var50 = f2200;
                                                                                                                                                    Class<Spammer> var246 = Spammer.class;
                                                                                                                                                    Spammer var356 = new Spammer();
                                                                                                                                                    Object var51 = var50.put(
                                                                                                                                                        var246,
                                                                                                                                                        var356
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1204994954
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1312;
                                                                                                                                                    }

                                                                                                                                                    var533 = 942907934
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var52 = f2200;
                                                                                                                                                    Class<HackerDetector> var247 = HackerDetector.class;
                                                                                                                                                    HackerDetector var357 = new HackerDetector();
                                                                                                                                                    Object var53 = var52.put(
                                                                                                                                                        var247,
                                                                                                                                                        var357
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -2041588869
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -2041588869
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    585282773
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var616 = 1509755856
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 753221074
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var54 = f2200;
                                                                                                                                                    Class<AutoHypixel> var248 = AutoHypixel.class;
                                                                                                                                                    AutoHypixel var358 = new AutoHypixel();
                                                                                                                                                    Object var55 = var54.put(
                                                                                                                                                        var248,
                                                                                                                                                        var358
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -513393174
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1313;
                                                                                                                                                    }

                                                                                                                                                    var533 = 787743731
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var56 = f2200;
                                                                                                                                                    Class<NoRotate> var249 = NoRotate.class;
                                                                                                                                                    NoRotate var359 = new NoRotate();
                                                                                                                                                    Object var57 = var56.put(
                                                                                                                                                        var249,
                                                                                                                                                        var359
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1765399949
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1765399949
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1500284792
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var612 = 1440334810
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1344208864
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var58 = f2200;
                                                                                                                                                    Class<AutoRespawn> var250 = AutoRespawn.class;
                                                                                                                                                    AutoRespawn var360 = new AutoRespawn();
                                                                                                                                                    Object var59 = var58.put(
                                                                                                                                                        var250,
                                                                                                                                                        var360
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 372366705
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1314;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1553556337
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var60 = f2200;
                                                                                                                                                    Class<MCF> var251 = MCF.class;
                                                                                                                                                    MCF var361 = new MCF();
                                                                                                                                                    Object var61 = var60.put(
                                                                                                                                                        var251,
                                                                                                                                                        var361
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -218446085
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1311;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1662003742
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var62 = f2200;
                                                                                                                                                    Class<AutoAuthenticate> var252 = AutoAuthenticate.class;
                                                                                                                                                    AutoAuthenticate var362 = new AutoAuthenticate();
                                                                                                                                                    Object var63 = var62.put(
                                                                                                                                                        var252,
                                                                                                                                                        var362
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -360999416
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1315;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1437316460
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var64 = f2200;
                                                                                                                                                    Class<Killsults> var253 = Killsults.class;
                                                                                                                                                    Killsults var363 = new Killsults();
                                                                                                                                                    Object var65 = var64.put(
                                                                                                                                                        var253,
                                                                                                                                                        var363
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1193688426
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1193688426
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1186128133
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var606 = 1603376427
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 374326525
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var66 = f2200;
                                                                                                                                                    Class<DelayRemover> var254 = DelayRemover.class;
                                                                                                                                                    DelayRemover var364 = new DelayRemover();
                                                                                                                                                    Object var67 = var66.put(
                                                                                                                                                        var254,
                                                                                                                                                        var364
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -178775422
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1316;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1643178585
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var68 = f2200;
                                                                                                                                                    Class<Sprint> var255 = Sprint.class;
                                                                                                                                                    Sprint var365 = new Sprint();
                                                                                                                                                    Object var69 = var68.put(
                                                                                                                                                        var255,
                                                                                                                                                        var365
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -86030263
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1317;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1605682268
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var70 = f2200;
                                                                                                                                                    Class<Scaffold> var256 = Scaffold.class;
                                                                                                                                                    Scaffold var366 = new Scaffold();
                                                                                                                                                    Object var71 = var70.put(
                                                                                                                                                        var256,
                                                                                                                                                        var366
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 125397675
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1318;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1651371997
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var72 = f2200;
                                                                                                                                                    Class<Speed> var257 = Speed.class;
                                                                                                                                                    Speed var367 = new Speed();
                                                                                                                                                    Object var73 = var72.put(
                                                                                                                                                        var257,
                                                                                                                                                        var367
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 336991296
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1316;
                                                                                                                                                    }

                                                                                                                                                    var533 = 439292010
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var74 = f2200;
                                                                                                                                                    Class<Flight> var258 = Flight.class;
                                                                                                                                                    Flight var368 = new Flight();
                                                                                                                                                    Object var75 = var74.put(
                                                                                                                                                        var258,
                                                                                                                                                        var368
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -982608112
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1461;
                                                                                                                                                    }

                                                                                                                                                    var533 = 868111727
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var76 = f2200;
                                                                                                                                                    Class<LongJump> var259 = LongJump.class;
                                                                                                                                                    LongJump var369 = new LongJump();
                                                                                                                                                    Object var77 = var76.put(
                                                                                                                                                        var259,
                                                                                                                                                        var369
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1486634089
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1320;
                                                                                                                                                    }

                                                                                                                                                    var533 = 530357798
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var78 = f2200;
                                                                                                                                                    Class<Step> var260 = Step.class;
                                                                                                                                                    Step var370 = new Step();
                                                                                                                                                    Object var79 = var78.put(
                                                                                                                                                        var260,
                                                                                                                                                        var370
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1535586983
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1313;
                                                                                                                                                    }

                                                                                                                                                    var533 = 515661830
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var80 = f2200;
                                                                                                                                                    Class<TargetStrafe> var261 = TargetStrafe.class;
                                                                                                                                                    TargetStrafe var371 = new TargetStrafe();
                                                                                                                                                    Object var81 = var80.put(
                                                                                                                                                        var261,
                                                                                                                                                        var371
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1369165161
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1369165161
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1571750093
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var594 = 1587227984
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 800468655
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var82 = f2200;
                                                                                                                                                    Class<FastLadder> var262 = FastLadder.class;
                                                                                                                                                    FastLadder var372 = new FastLadder();
                                                                                                                                                    Object var83 = var82.put(
                                                                                                                                                        var262,
                                                                                                                                                        var372
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 740997136
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1321;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1540907600
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var84 = f2200;
                                                                                                                                                    Class<InventoryMove> var263 = InventoryMove.class;
                                                                                                                                                    InventoryMove var373 = new InventoryMove();
                                                                                                                                                    Object var85 = var84.put(
                                                                                                                                                        var263,
                                                                                                                                                        var373
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -219567470
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1316;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1391242137
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var86 = f2200;
                                                                                                                                                    Class<Jesus> var264 = Jesus.class;
                                                                                                                                                    Jesus var374 = new Jesus();
                                                                                                                                                    Object var87 = var86.put(
                                                                                                                                                        var264,
                                                                                                                                                        var374
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1703736920
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1322;
                                                                                                                                                    }

                                                                                                                                                    var533 = 30835048
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var88 = f2200;
                                                                                                                                                    Class<Spider> var265 = Spider.class;
                                                                                                                                                    Spider var375 = new Spider();
                                                                                                                                                    Object var89 = var88.put(
                                                                                                                                                        var265,
                                                                                                                                                        var375
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1798896920
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1798896920
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1578571894
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var584 = 351777305
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1563630316
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var90 = f2200;
                                                                                                                                                    Class<BedAura> var266 = BedAura.class;
                                                                                                                                                    BedAura var376 = new BedAura();
                                                                                                                                                    Object var91 = var90.put(
                                                                                                                                                        var266,
                                                                                                                                                        var376
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -2103432582
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -2103432582
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    183312323
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var583 = 954619854
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1269123047
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var92 = f2200;
                                                                                                                                                    Class<ChestStealer> var267 = ChestStealer.class;
                                                                                                                                                    ChestStealer var377 = new ChestStealer();
                                                                                                                                                    Object var93 = var92.put(
                                                                                                                                                        var267,
                                                                                                                                                        var377
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -544598720
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1323;
                                                                                                                                                    }

                                                                                                                                                    var533 = 455819498
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var94 = f2200;
                                                                                                                                                    Class<InvManager> var268 = InvManager.class;
                                                                                                                                                    InvManager var378 = new InvManager();
                                                                                                                                                    Object var95 = var94.put(
                                                                                                                                                        var268,
                                                                                                                                                        var378
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 114299408
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 114299408
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1596920301
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var580 = 2078399022
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1421685924
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var96 = f2200;
                                                                                                                                                    Class<SpeedMine> var269 = SpeedMine.class;
                                                                                                                                                    SpeedMine var379 = new SpeedMine();
                                                                                                                                                    Object var97 = var96.put(
                                                                                                                                                        var269,
                                                                                                                                                        var379
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1556498638
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1556498638
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    726455809
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var579 = 270705263
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1994965434
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var98 = f2200;
                                                                                                                                                    Class<Blink> var270 = Blink.class;
                                                                                                                                                    Blink var380 = new Blink();
                                                                                                                                                    Object var99 = var98.put(
                                                                                                                                                        var270,
                                                                                                                                                        var380
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 343915233
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 343915233
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1223360186
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var578 = 63664678
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1865932097
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var100 = f2200;
                                                                                                                                                    Class<NoFall> var271 = NoFall.class;
                                                                                                                                                    NoFall var381 = new NoFall();
                                                                                                                                                    Object var101 = var100.put(
                                                                                                                                                        var271,
                                                                                                                                                        var381
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1841385706
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1478;
                                                                                                                                                    }

                                                                                                                                                    var533 = 966281865
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var102 = f2200;
                                                                                                                                                    Class<NoWeb> var272 = NoWeb.class;
                                                                                                                                                    NoWeb var382 = new NoWeb();
                                                                                                                                                    Object var103 = var102.put(
                                                                                                                                                        var272,
                                                                                                                                                        var382
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1593637725
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1477;
                                                                                                                                                    }

                                                                                                                                                    var533 ^= 2022407426;
                                                                                                                                                    HashMap var104 = f2200;
                                                                                                                                                    Class<Timer> var273 = Timer.class;
                                                                                                                                                    Timer var383 = new Timer();
                                                                                                                                                    Object var105 = var104.put(
                                                                                                                                                        var273,
                                                                                                                                                        var383
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1700326576
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1477;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1013183970
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var106 = f2200;
                                                                                                                                                    Class<Freecam> var274 = Freecam.class;
                                                                                                                                                    Freecam var384 = new Freecam();
                                                                                                                                                    Object var107 = var106.put(
                                                                                                                                                        var274,
                                                                                                                                                        var384
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -2042149983
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1328;
                                                                                                                                                    }

                                                                                                                                                    var533 = 371077740
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var108 = f2200;
                                                                                                                                                    Class<FastPlace> var275 = FastPlace.class;
                                                                                                                                                    FastPlace var385 = new FastPlace();
                                                                                                                                                    Object var109 = var108.put(
                                                                                                                                                        var275,
                                                                                                                                                        var385
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 917950657
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 917950657
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    304343412
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var570 = 604714964
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 483989454
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var110 = f2200;
                                                                                                                                                    Class<SafeWalk> var276 = SafeWalk.class;
                                                                                                                                                    SafeWalk var386 = new SafeWalk();
                                                                                                                                                    Object var111 = var110.put(
                                                                                                                                                        var276,
                                                                                                                                                        var386
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -797020495
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1321;
                                                                                                                                                    }

                                                                                                                                                    var533 = 743280843
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var112 = f2200;
                                                                                                                                                    Class<NoSlow> var277 = NoSlow.class;
                                                                                                                                                    NoSlow var387 = new NoSlow();
                                                                                                                                                    Object var113 = var112.put(
                                                                                                                                                        var277,
                                                                                                                                                        var387
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1307383576
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1315;
                                                                                                                                                    }

                                                                                                                                                    var533 = 2145936923
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var114 = f2200;
                                                                                                                                                    Class<AutoTool> var278 = AutoTool.class;
                                                                                                                                                    AutoTool var388 = new AutoTool();
                                                                                                                                                    Object var115 = var114.put(
                                                                                                                                                        var278,
                                                                                                                                                        var388
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1297209395
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1297209395
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1400141471
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var569 = 167974926
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1843258344
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var116 = f2200;
                                                                                                                                                    Class<AntiVoid> var279 = AntiVoid.class;
                                                                                                                                                    AntiVoid var389 = new AntiVoid();
                                                                                                                                                    Object var117 = var116.put(
                                                                                                                                                        var279,
                                                                                                                                                        var389
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 599705456
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1300;
                                                                                                                                                    }

                                                                                                                                                    var533 = 814258114
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var118 = f2200;
                                                                                                                                                    Class<KillEffects> var280 = KillEffects.class;
                                                                                                                                                    KillEffects var390 = new KillEffects();
                                                                                                                                                    Object var119 = var118.put(
                                                                                                                                                        var280,
                                                                                                                                                        var390
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1476757151
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1329;
                                                                                                                                                    }

                                                                                                                                                    var533 = 736601848
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var120 = f2200;
                                                                                                                                                    Class<BlockIn> var281 = BlockIn.class;
                                                                                                                                                    BlockIn var391 = new BlockIn();
                                                                                                                                                    Object var121 = var120.put(
                                                                                                                                                        var281,
                                                                                                                                                        var391
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -121155936
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1299;
                                                                                                                                                    }

                                                                                                                                                    var533 = 665151784
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var122 = f2200;
                                                                                                                                                    Class<Clutch> var282 = Clutch.class;
                                                                                                                                                    Clutch var392 = new Clutch();
                                                                                                                                                    Object var123 = var122.put(
                                                                                                                                                        var282,
                                                                                                                                                        var392
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -974387231
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -974387231
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1673782495
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var566 = 1472448380
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1015695532
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var124 = f2200;
                                                                                                                                                    Class<ArrayListMod> var283 = ArrayListMod.class;
                                                                                                                                                    ArrayListMod var393 = new ArrayListMod();
                                                                                                                                                    Object var125 = var124.put(
                                                                                                                                                        var283,
                                                                                                                                                        var393
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 566116992
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1316;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1946852570
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var126 = f2200;
                                                                                                                                                    Class<NotificationsMod> var284 = NotificationsMod.class;
                                                                                                                                                    NotificationsMod var394 = new NotificationsMod();
                                                                                                                                                    Object var127 = var126.put(
                                                                                                                                                        var284,
                                                                                                                                                        var394
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -2115328941
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1312;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1233965586
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var128 = f2200;
                                                                                                                                                    Class<ScoreboardMod> var285 = ScoreboardMod.class;
                                                                                                                                                    ScoreboardMod var395 = new ScoreboardMod();
                                                                                                                                                    Object var129 = var128.put(
                                                                                                                                                        var285,
                                                                                                                                                        var395
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -846449471
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1330;
                                                                                                                                                    }

                                                                                                                                                    var533 ^= 1685232329;
                                                                                                                                                    HashMap var130 = f2200;
                                                                                                                                                    Class<HUDMod> var286 = HUDMod.class;
                                                                                                                                                    HUDMod var396 = new HUDMod();
                                                                                                                                                    Object var131 = var130.put(
                                                                                                                                                        var286,
                                                                                                                                                        var396
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -300359030
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1330;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1797271483
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var132 = f2200;
                                                                                                                                                    Class<ClickGUIMod> var287 = ClickGUIMod.class;
                                                                                                                                                    ClickGUIMod var397 = new ClickGUIMod();
                                                                                                                                                    Object var133 = var132.put(
                                                                                                                                                        var287,
                                                                                                                                                        var397
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1223057583
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1223057583
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    669465271
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var563 = 711266143
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 130679559
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var134 = f2200;
                                                                                                                                                    Class<Radar> var288 = Radar.class;
                                                                                                                                                    Radar var398 = new Radar();
                                                                                                                                                    Object var135 = var134.put(
                                                                                                                                                        var288,
                                                                                                                                                        var398
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1991669911
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1991669911
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    702871680
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var562 = 106301703
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1700134898
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var136 = f2200;
                                                                                                                                                    Class<Animations> var289 = Animations.class;
                                                                                                                                                    Animations var399 = new Animations();
                                                                                                                                                    Object var137 = var136.put(
                                                                                                                                                        var289,
                                                                                                                                                        var399
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1545176838
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1329;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1593087656
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var138 = f2200;
                                                                                                                                                    Class<Spotify> var290 = Spotify.class;
                                                                                                                                                    Spotify var400 = new Spotify();
                                                                                                                                                    Object var139 = var138.put(
                                                                                                                                                        var290,
                                                                                                                                                        var400
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1413664184
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        while (true) {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1413664184
                                                                                                                                                            ) {
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    427601703
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                int var560 = 998288108
                                                                                                                                                                    ^ var533;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        == 1165442040
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1550314156
                                                                                                                                                                                ^ var533
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var560 = 1109749969
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var533 = 498610431
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var140 = f2200;
                                                                                                                                                    Class<Ambience> var291 = Ambience.class;
                                                                                                                                                    Ambience var401 = new Ambience();
                                                                                                                                                    Object var141 = var140.put(
                                                                                                                                                        var291,
                                                                                                                                                        var401
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1182578112
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1480;
                                                                                                                                                    }

                                                                                                                                                    var533 = 774590851
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var142 = f2200;
                                                                                                                                                    Class<ChinaHat> var292 = ChinaHat.class;
                                                                                                                                                    ChinaHat var402 = new ChinaHat();
                                                                                                                                                    Object var143 = var142.put(
                                                                                                                                                        var292,
                                                                                                                                                        var402
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -925252007
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1313;
                                                                                                                                                    }

                                                                                                                                                    var533 = 368614288
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var144 = f2200;
                                                                                                                                                    Class<GlowESP> var293 = GlowESP.class;
                                                                                                                                                    GlowESP var403 = new GlowESP();
                                                                                                                                                    Object var145 = var144.put(
                                                                                                                                                        var293,
                                                                                                                                                        var403
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1729960665
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1328;
                                                                                                                                                    }

                                                                                                                                                    var533 = 542494454
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var146 = f2200;
                                                                                                                                                    Class<Brightness> var294 = Brightness.class;
                                                                                                                                                    Brightness var404 = new Brightness();
                                                                                                                                                    Object var147 = var146.put(
                                                                                                                                                        var294,
                                                                                                                                                        var404
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1706257768
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1317;
                                                                                                                                                    }

                                                                                                                                                    var533 = 556581112
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var148 = f2200;
                                                                                                                                                    Class<ESP2D> var295 = ESP2D.class;
                                                                                                                                                    ESP2D var405 = new ESP2D();
                                                                                                                                                    Object var149 = var148.put(
                                                                                                                                                        var295,
                                                                                                                                                        var405
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1825925801
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1303;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1243534359
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var150 = f2200;
                                                                                                                                                    Class<PostProcessing> var296 = PostProcessing.class;
                                                                                                                                                    PostProcessing var406 = new PostProcessing();
                                                                                                                                                    Object var151 = var150.put(
                                                                                                                                                        var296,
                                                                                                                                                        var406
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1008978451
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1478;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1315564934
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var152 = f2200;
                                                                                                                                                    Class<ColorSaturation> var297 = ColorSaturation.class;
                                                                                                                                                    ColorSaturation var407 = new ColorSaturation();
                                                                                                                                                    Object var153 = var152.put(
                                                                                                                                                        var297,
                                                                                                                                                        var407
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != 1332520481
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1332520481
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1508958007
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var559 = 1313644278
                                                                                                                                                            ^ var533;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var533 = 1053101572
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var154 = f2200;
                                                                                                                                                    Class<MotionBlur> var298 = MotionBlur.class;
                                                                                                                                                    MotionBlur var408 = new MotionBlur();
                                                                                                                                                    Object var155 = var154.put(
                                                                                                                                                        var298,
                                                                                                                                                        var408
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1186671104
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1298;
                                                                                                                                                    }

                                                                                                                                                    var533 = 1141701229
                                                                                                                                                        ^ var533;
                                                                                                                                                    HashMap var156 = f2200;
                                                                                                                                                    Class<Statistics> var299 = Statistics.class;
                                                                                                                                                    Statistics var409 = new Statistics();
                                                                                                                                                    Object var157 = var156.put(
                                                                                                                                                        var299,
                                                                                                                                                        var409
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == -1725758102
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var533 = 281295752
                                                                                                                                                            ^ var533;
                                                                                                                                                        HashMap var158 = f2200;
                                                                                                                                                        Class<TargetHUDMod> var300 = TargetHUDMod.class;
                                                                                                                                                        TargetHUDMod var410 = new TargetHUDMod();
                                                                                                                                                        Object var159 = var158.put(
                                                                                                                                                            var300,
                                                                                                                                                            var410
                                                                                                                                                        );
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            != 520280362
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        != 520280362
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        1399215756
                                                                                                                                                                            ^ var533
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var558 = 121062448
                                                                                                                                                                ^ var533;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var533 = 671201079
                                                                                                                                                            ^ var533;
                                                                                                                                                        HashMap var160 = f2200;
                                                                                                                                                        Class<Glint> var301 = Glint.class;
                                                                                                                                                        Glint var411 = new Glint();
                                                                                                                                                        Object var161 = var160.put(
                                                                                                                                                            var301,
                                                                                                                                                            var411
                                                                                                                                                        );
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == 1594843283
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var533 = 90597601
                                                                                                                                                                ^ var533;
                                                                                                                                                            HashMap var162 = f2200;
                                                                                                                                                            Class<Breadcrumbs> var302 = Breadcrumbs.class;
                                                                                                                                                            Breadcrumbs var412 = new Breadcrumbs();
                                                                                                                                                            Object var163 = var162.put(
                                                                                                                                                                var302,
                                                                                                                                                                var412
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                != 1950099355
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1321;
                                                                                                                                                            }

                                                                                                                                                            var533 = 824733576
                                                                                                                                                                ^ var533;
                                                                                                                                                            HashMap var164 = f2200;
                                                                                                                                                            Class<Streamer> var303 = Streamer.class;
                                                                                                                                                            Streamer var413 = new Streamer();
                                                                                                                                                            Object var165 = var164.put(
                                                                                                                                                                var303,
                                                                                                                                                                var413
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == -41985062
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var533 = 235522263
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var166 = f2200;
                                                                                                                                                                Class<Hitmarkers> var304 = Hitmarkers.class;
                                                                                                                                                                Hitmarkers var414 = new Hitmarkers();
                                                                                                                                                                Object var167 = var166.put(
                                                                                                                                                                    var304,
                                                                                                                                                                    var414
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1926161054
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1331;
                                                                                                                                                                }

                                                                                                                                                                var533 = 1391904136
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var168 = f2200;
                                                                                                                                                                Class<NoHurtCam> var305 = NoHurtCam.class;
                                                                                                                                                                NoHurtCam var415 = new NoHurtCam();
                                                                                                                                                                Object var169 = var168.put(
                                                                                                                                                                    var305,
                                                                                                                                                                    var415
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 445067552
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != 445067552
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                1095954112
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var555 = 965358167
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 1470977557
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var170 = f2200;
                                                                                                                                                                Class<Keystrokes> var306 = Keystrokes.class;
                                                                                                                                                                Keystrokes var416 = new Keystrokes();
                                                                                                                                                                Object var171 = var170.put(
                                                                                                                                                                    var306,
                                                                                                                                                                    var416
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1477607030
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -1477607030
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                45831543
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var554 = 185861414
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 1193835028
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var172 = f2200;
                                                                                                                                                                Class<ItemPhysics> var307 = ItemPhysics.class;
                                                                                                                                                                ItemPhysics var417 = new ItemPhysics();
                                                                                                                                                                Object var173 = var172.put(
                                                                                                                                                                    var307,
                                                                                                                                                                    var417
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1632743128
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1476;
                                                                                                                                                                }

                                                                                                                                                                var533 = 710126738
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var174 = f2200;
                                                                                                                                                                Class<XRay> var308 = XRay.class;
                                                                                                                                                                XRay var418 = new XRay();
                                                                                                                                                                Object var175 = var174.put(
                                                                                                                                                                    var308,
                                                                                                                                                                    var418
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -869059143
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -869059143
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                2142959979
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var550 = 434321609
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 726707806
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var176 = f2200;
                                                                                                                                                                Class<Nothirium> var309 = Nothirium.class;
                                                                                                                                                                Nothirium var419 = new Nothirium();
                                                                                                                                                                Object var177 = var176.put(
                                                                                                                                                                    var309,
                                                                                                                                                                    var419
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1766439096
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1304;
                                                                                                                                                                }

                                                                                                                                                                var533 = 326964694
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var178 = f2200;
                                                                                                                                                                Class<EntityCulling> var310 = EntityCulling.class;
                                                                                                                                                                EntityCulling var420 = new EntityCulling();
                                                                                                                                                                Object var179 = var178.put(
                                                                                                                                                                    var310,
                                                                                                                                                                    var420
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 224324088
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1461;
                                                                                                                                                                }

                                                                                                                                                                var533 = 1439842128
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var180 = f2200;
                                                                                                                                                                Class<DragonWings> var311 = DragonWings.class;
                                                                                                                                                                DragonWings var421 = new DragonWings();
                                                                                                                                                                Object var181 = var180.put(
                                                                                                                                                                    var311,
                                                                                                                                                                    var421
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1546710150
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1321;
                                                                                                                                                                }

                                                                                                                                                                var533 = 436687613
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var182 = f2200;
                                                                                                                                                                Class<PlayerList> var312 = PlayerList.class;
                                                                                                                                                                PlayerList var422 = new PlayerList();
                                                                                                                                                                Object var183 = var182.put(
                                                                                                                                                                    var312,
                                                                                                                                                                    var422
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1945470098
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1314;
                                                                                                                                                                }

                                                                                                                                                                var533 = 1015209903
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var184 = f2200;
                                                                                                                                                                Class<JumpCircle> var313 = JumpCircle.class;
                                                                                                                                                                JumpCircle var423 = new JumpCircle();
                                                                                                                                                                Object var185 = var184.put(
                                                                                                                                                                    var313,
                                                                                                                                                                    var423
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1746699797
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1309;
                                                                                                                                                                }

                                                                                                                                                                var533 = 417105580
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var186 = f2200;
                                                                                                                                                                Class<CustomModel> var314 = CustomModel.class;
                                                                                                                                                                CustomModel var424 = new CustomModel();
                                                                                                                                                                Object var187 = var186.put(
                                                                                                                                                                    var314,
                                                                                                                                                                    var424
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 1359432843
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1322;
                                                                                                                                                                }

                                                                                                                                                                var533 = 1520999188
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var188 = f2200;
                                                                                                                                                                Class<EntityEffects> var315 = EntityEffects.class;
                                                                                                                                                                EntityEffects var425 = new EntityEffects();
                                                                                                                                                                Object var189 = var188.put(
                                                                                                                                                                    var315,
                                                                                                                                                                    var425
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -2075945943
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -2075945943
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                1186157905
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var549 = 369920129
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 379385616
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var190 = f2200;
                                                                                                                                                                Class<Chams> var316 = Chams.class;
                                                                                                                                                                Chams var426 = new Chams();
                                                                                                                                                                Object var191 = var190.put(
                                                                                                                                                                    var316,
                                                                                                                                                                    var426
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 816065705
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != 816065705
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                88965810
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var548 = 1034689496
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 979416759
                                                                                                                                                                    ^ var533;
                                                                                                                                                                HashMap var192 = f2200;
                                                                                                                                                                Class<BrightPlayers> var317 = BrightPlayers.class;
                                                                                                                                                                BrightPlayers var427 = new BrightPlayers();
                                                                                                                                                                Object var193 = var192.put(
                                                                                                                                                                    var317,
                                                                                                                                                                    var427
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -475948784
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -475948784
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                1612064197
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var547 = 710594440
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 2097728919
                                                                                                                                                                    ^ var533;
                                                                                                                                                                Client var194 = Client.INSTANCE;
                                                                                                                                                                ModuleManager var195 = var194.getModuleCollection();
                                                                                                                                                                HashMap var318 = f2200;
                                                                                                                                                                var195.setModules(
                                                                                                                                                                    var318
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != 199751083
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != 199751083
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                157113172
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var546 = 478791883
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var533 = 1369317663
                                                                                                                                                                    ^ var533;
                                                                                                                                                                Theme.init();
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -2028536495
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1475;
                                                                                                                                                                }

                                                                                                                                                                var533 = 611839783
                                                                                                                                                                    ^ var533;
                                                                                                                                                                Client var196 = Client.INSTANCE;
                                                                                                                                                                PingerUtils var319 = new PingerUtils();
                                                                                                                                                                var196.setPingerUtils(
                                                                                                                                                                    var319
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    != -1532394392
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1478;
                                                                                                                                                                }

                                                                                                                                                                var533 = 34629553
                                                                                                                                                                    ^ var533;
                                                                                                                                                                Client var197 = Client.INSTANCE;
                                                                                                                                                                ScriptFileManager var320 = new ScriptFileManager();
                                                                                                                                                                var197.setScriptManager(
                                                                                                                                                                    var320
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    == -1272268320
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var533 = 1743082909
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    CommandHandler var198 = new CommandHandler();
                                                                                                                                                                    CommandHandler var3 = var198;
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        != -1962928885
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1301;
                                                                                                                                                                    }

                                                                                                                                                                    var533 = 264183952
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    CommandHandler var199 = var3;
                                                                                                                                                                    List var200 = var199.commands;
                                                                                                                                                                    byte var321 = (byte)(
                                                                                                                                                                        2128552508
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    Command[] var322 = new Command[var321];
                                                                                                                                                                    byte var436 = (byte)(
                                                                                                                                                                        2128552497
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    FriendCommand var2 = new FriendCommand();
                                                                                                                                                                    var322[var436] = var2;
                                                                                                                                                                    byte var437 = (byte)(
                                                                                                                                                                        2128552496
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    CopyNameCommand var453 = new CopyNameCommand();
                                                                                                                                                                    var322[var437] = var453;
                                                                                                                                                                    byte var438 = (byte)(
                                                                                                                                                                        2128552499
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    BindCommand var454 = new BindCommand();
                                                                                                                                                                    var322[var438] = var454;
                                                                                                                                                                    byte var439 = (byte)(
                                                                                                                                                                        2128552498
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    UnbindCommand var455 = new UnbindCommand();
                                                                                                                                                                    var322[var439] = var455;
                                                                                                                                                                    byte var440 = (byte)(
                                                                                                                                                                        2128552501
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    ScriptCommand var456 = new ScriptCommand();
                                                                                                                                                                    var322[var440] = var456;
                                                                                                                                                                    byte var441 = (byte)(
                                                                                                                                                                        2128552500
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    SettingCommand var457 = new SettingCommand();
                                                                                                                                                                    var322[var441] = var457;
                                                                                                                                                                    byte var442 = (byte)(
                                                                                                                                                                        2128552503
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    HelpCommand var458 = new HelpCommand();
                                                                                                                                                                    var322[var442] = var458;
                                                                                                                                                                    byte var443 = (byte)(
                                                                                                                                                                        2128552502
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    VClipCommand var459 = new VClipCommand();
                                                                                                                                                                    var322[var443] = var459;
                                                                                                                                                                    byte var444 = (byte)(
                                                                                                                                                                        2128552505
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    ClearBindsCommand var460 = new ClearBindsCommand();
                                                                                                                                                                    var322[var444] = var460;
                                                                                                                                                                    byte var445 = (byte)(
                                                                                                                                                                        2128552504
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    ClearConfigCommand var461 = new ClearConfigCommand();
                                                                                                                                                                    var322[var445] = var461;
                                                                                                                                                                    byte var446 = (byte)(
                                                                                                                                                                        2128552507
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    LoadCommand var462 = new LoadCommand();
                                                                                                                                                                    var322[var446] = var462;
                                                                                                                                                                    byte var447 = (byte)(
                                                                                                                                                                        2128552506
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    ToggleCommand var463 = new ToggleCommand();
                                                                                                                                                                    var322[var447] = var463;
                                                                                                                                                                    byte var448 = (byte)(
                                                                                                                                                                        2128552509
                                                                                                                                                                            ^ var533
                                                                                                                                                                    );
                                                                                                                                                                    HideCommand var464 = new HideCommand();
                                                                                                                                                                    var322[var448] = var464;
                                                                                                                                                                    List var323 = Arrays.asList(
                                                                                                                                                                        var322
                                                                                                                                                                    );
                                                                                                                                                                    boolean var201 = var200.addAll(
                                                                                                                                                                        var323
                                                                                                                                                                    );
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        != -151449205
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        do {
                                                                                                                                                                            while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var533
                                                                                                                                                                                    )
                                                                                                                                                                                    != -151449205
                                                                                                                                                                            ) {
                                                                                                                                                                            }
                                                                                                                                                                        } while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != (
                                                                                                                                                                                    1392030327
                                                                                                                                                                                        ^ var533
                                                                                                                                                                                )
                                                                                                                                                                        );

                                                                                                                                                                        int var543 = 227944787
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        throw new IOException(
                                                                                                                                                                            "double"
                                                                                                                                                                        );
                                                                                                                                                                    }

                                                                                                                                                                    var533 = 1996930138
                                                                                                                                                                        ^ var533;
                                                                                                                                                                    Client var202 = Client.INSTANCE;
                                                                                                                                                                    CommandHandler var324 = var3;
                                                                                                                                                                    var202.setCommandHandler(
                                                                                                                                                                        var324
                                                                                                                                                                    );
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        == 1322054488
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        var533 = 1010635926
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        Client var203 = Client.INSTANCE;
                                                                                                                                                                        EventManager var204 = var203.getEventProtocol();
                                                                                                                                                                        MoBends var325 = new MoBends();
                                                                                                                                                                        var204.register(
                                                                                                                                                                            var325
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != -1356572695
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1323;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 2022809850
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        Client var205 = Client.INSTANCE;
                                                                                                                                                                        EventManager var206 = var205.getEventProtocol();
                                                                                                                                                                        BedManager var326 = new BedManager();
                                                                                                                                                                        var206.register(
                                                                                                                                                                            var326
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != 1806258234
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1331;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 1575764803
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        Client var207 = Client.INSTANCE;
                                                                                                                                                                        ConfigManager var327 = new ConfigManager();
                                                                                                                                                                        var207.setConfigManager(
                                                                                                                                                                            var327
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != -2067052000
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1474;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 1911075016
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        StringBuilder var428 = new StringBuilder();
                                                                                                                                                                        Minecraft var449 = Minecraft.getMinecraft();
                                                                                                                                                                        File var450 = var449.mcDataDir;
                                                                                                                                                                        StringBuilder var429 = var428.append(
                                                                                                                                                                            var450
                                                                                                                                                                        );
                                                                                                                                                                        String var451 = xwtwoptnpu(
                                                                                                                                                                            m2225(),
                                                                                                                                                                            var533
                                                                                                                                                                        );
                                                                                                                                                                        StringBuilder var430 = var429.append(
                                                                                                                                                                            var451
                                                                                                                                                                        );
                                                                                                                                                                        String var431 = var430.toString();
                                                                                                                                                                        File var208 = new File(
                                                                                                                                                                            var431
                                                                                                                                                                        );
                                                                                                                                                                        ConfigManager.defaultConfig = var208;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != 193907811
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1322;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 194745907
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        Client var209 = Client.INSTANCE;
                                                                                                                                                                        ConfigManager var210 = var209.getConfigManager();
                                                                                                                                                                        var210.collectConfigs();
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != 1465023995
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1476;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 985176294
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        File var211 = ConfigManager.defaultConfig;
                                                                                                                                                                        byte var212 = var211.exists();
                                                                                                                                                                        if (var212
                                                                                                                                                                            != (
                                                                                                                                                                                1347606361
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            )
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -2104050998
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1322;
                                                                                                                                                                            }

                                                                                                                                                                            var533 = 1069355917
                                                                                                                                                                                ^ var533;
                                                                                                                                                                            Client var213 = Client.INSTANCE;
                                                                                                                                                                            ConfigManager var214 = var213.getConfigManager();
                                                                                                                                                                            Client var328 = Client.INSTANCE;
                                                                                                                                                                            ConfigManager var329 = var328.getConfigManager();
                                                                                                                                                                            File var432 = ConfigManager.defaultConfig;
                                                                                                                                                                            Path var433 = var432.toPath();
                                                                                                                                                                            String var330 = var329.readConfigData(
                                                                                                                                                                                var433
                                                                                                                                                                            );
                                                                                                                                                                            byte var434 = (byte)(
                                                                                                                                                                                1877984469
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            );
                                                                                                                                                                            boolean var215 = var214.loadConfig(
                                                                                                                                                                                var330,
                                                                                                                                                                                (boolean)var434
                                                                                                                                                                            );
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != 2138973859
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1474;
                                                                                                                                                                            }

                                                                                                                                                                            var533 = 543412028
                                                                                                                                                                                ^ var533;
                                                                                                                                                                        } else {
                                                                                                                                                                            label1196:
                                                                                                                                                                            while (true) {
                                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                    var533
                                                                                                                                                                                )) {
                                                                                                                                                                                    case 195088750:
                                                                                                                                                                                        var533 ^= 534699185;
                                                                                                                                                                                    case 1143677807:
                                                                                                                                                                                        break label1196;
                                                                                                                                                                                    case 1319729616:
                                                                                                                                                                                    default:
                                                                                                                                                                                        break label1318;
                                                                                                                                                                                    case 2023959926:
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }

                                                                                                                                                                        DragManager.loadDragData();
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != 2086690626
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1475;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 713135194
                                                                                                                                                                            ^ var533;
                                                                                                                                                                        Client var216 = Client.INSTANCE;
                                                                                                                                                                        GuiAltManager var331 = new GuiAltManager();
                                                                                                                                                                        var216.setAltManager(
                                                                                                                                                                            var331
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            != 678231443
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1312;
                                                                                                                                                                        }

                                                                                                                                                                        var533 = 1025322106
                                                                                                                                                                            ^ var533;

                                                                                                                                                                        try {
                                                                                                                                                                            Logger var217 = Client.LOGGER;
                                                                                                                                                                            String var332 = xwtwoptnpu(
                                                                                                                                                                                m2226(),
                                                                                                                                                                                var533
                                                                                                                                                                            );
                                                                                                                                                                            var217.info(
                                                                                                                                                                                var332
                                                                                                                                                                            );
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -1064985022
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1310;
                                                                                                                                                                            }

                                                                                                                                                                            var533 ^= 252412907;
                                                                                                                                                                            TenacityViaManager var218 = TenacityViaManager.getInstance();
                                                                                                                                                                            TenacityViaManager var4 = var218;
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -1193705190
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1476;
                                                                                                                                                                            }

                                                                                                                                                                            var533 ^= 1254753436;
                                                                                                                                                                            TenacityViaManager var219 = var4;
                                                                                                                                                                            var219.start();
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -292968968
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1302;
                                                                                                                                                                            }

                                                                                                                                                                            var533 ^= 244702301;
                                                                                                                                                                            TenacityViaManager var220 = var4;
                                                                                                                                                                            byte var333 = (byte)(
                                                                                                                                                                                323283078
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            );
                                                                                                                                                                            byte var435 = (byte)(
                                                                                                                                                                                323283078
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            );
                                                                                                                                                                            byte var452 = (byte)(
                                                                                                                                                                                323283084
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            );
                                                                                                                                                                            byte var465 = (byte)(
                                                                                                                                                                                323283190
                                                                                                                                                                                    ^ var533
                                                                                                                                                                            );
                                                                                                                                                                            var220.initAsyncSlider(
                                                                                                                                                                                var333,
                                                                                                                                                                                var435,
                                                                                                                                                                                var452,
                                                                                                                                                                                var465
                                                                                                                                                                            );
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != -1708701936
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                break label1321;
                                                                                                                                                                            }

                                                                                                                                                                            var533 ^= 2005733859;
                                                                                                                                                                        } catch (Exception var471) {
                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                var533
                                                                                                                                                                            )) {
                                                                                                                                                                                case -1708701936:
                                                                                                                                                                                    var533 = 1221662778
                                                                                                                                                                                        ^ var533;
                                                                                                                                                                                    break;
                                                                                                                                                                                case -1193705190:
                                                                                                                                                                                    var533 = 210682107
                                                                                                                                                                                        ^ var533;
                                                                                                                                                                                    break;
                                                                                                                                                                                case -1064985022:
                                                                                                                                                                                    var533 = 59065104
                                                                                                                                                                                        ^ var533;
                                                                                                                                                                                    break;
                                                                                                                                                                                case -292968968:
                                                                                                                                                                                    var533 = m2243(
                                                                                                                                                                                        var533,
                                                                                                                                                                                        1178911847
                                                                                                                                                                                    );
                                                                                                                                                                                    break;
                                                                                                                                                                                default:
                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                    );
                                                                                                                                                                            }

                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                == -592476478
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                var533 = 1337094463
                                                                                                                                                                                    ^ var533;
                                                                                                                                                                                var471.printStackTrace();
                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var533
                                                                                                                                                                                    )
                                                                                                                                                                                    != -1589899464
                                                                                                                                                                                    )
                                                                                                                                                                                 {
                                                                                                                                                                                    do {
                                                                                                                                                                                        while (
                                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                    var533
                                                                                                                                                                                                )
                                                                                                                                                                                                != -1589899464
                                                                                                                                                                                        ) {
                                                                                                                                                                                        }
                                                                                                                                                                                    } while (
                                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                var533
                                                                                                                                                                                            )
                                                                                                                                                                                            != (
                                                                                                                                                                                                1662055507
                                                                                                                                                                                                    ^ var533
                                                                                                                                                                                            )
                                                                                                                                                                                    );

                                                                                                                                                                                    int var538 = 629133993
                                                                                                                                                                                        ^ var533;
                                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                                        "double"
                                                                                                                                                                                    );
                                                                                                                                                                                }

                                                                                                                                                                                var533 = 823061986
                                                                                                                                                                                    ^ var533;
                                                                                                                                                                                break label1339;
                                                                                                                                                                            }
                                                                                                                                                                            break label1320;
                                                                                                                                                                        }

                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var533
                                                                                                                                                                            )
                                                                                                                                                                            == 642762763
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            var533 = m2243(
                                                                                                                                                                                var533,
                                                                                                                                                                                1559517824
                                                                                                                                                                            );

                                                                                                                                                                            try {
                                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                        var533
                                                                                                                                                                                    )
                                                                                                                                                                                    != 217535732
                                                                                                                                                                                    )
                                                                                                                                                                                 {
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }

                                                                                                                                                                                throw new IOException();
                                                                                                                                                                            } catch (IOException var470) {
                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                    var533
                                                                                                                                                                                )) {
                                                                                                                                                                                    case -1196440093:
                                                                                                                                                                                        var533 = 1372368352
                                                                                                                                                                                            ^ var533;
                                                                                                                                                                                        break;
                                                                                                                                                                                    case -1041425399:
                                                                                                                                                                                        var533 = 518321885
                                                                                                                                                                                            ^ var533;
                                                                                                                                                                                        break;
                                                                                                                                                                                    default:
                                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                        );
                                                                                                                                                                                }
                                                                                                                                                                            }

                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var533
                                                                                                                                                                                )
                                                                                                                                                                                != 919251681
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                do {
                                                                                                                                                                                    while (
                                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                var533
                                                                                                                                                                                            )
                                                                                                                                                                                            != 919251681
                                                                                                                                                                                    ) {
                                                                                                                                                                                    }
                                                                                                                                                                                } while (
                                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var533
                                                                                                                                                                                        )
                                                                                                                                                                                        != (
                                                                                                                                                                                            362766446
                                                                                                                                                                                                ^ var533
                                                                                                                                                                                        )
                                                                                                                                                                                );

                                                                                                                                                                                int var540 = 1784469158
                                                                                                                                                                                    ^ var533;
                                                                                                                                                                                throw new IOException(
                                                                                                                                                                                    "double"
                                                                                                                                                                                );
                                                                                                                                                                            }

                                                                                                                                                                            var533 = m2243(
                                                                                                                                                                                var533,
                                                                                                                                                                                66074969
                                                                                                                                                                            );
                                                                                                                                                                            break label1339;
                                                                                                                                                                        }
                                                                                                                                                                        break label1479;
                                                                                                                                                                    }
                                                                                                                                                                    break label1300;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        break label1299;
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            != -1893266101
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1968788246
                                                                                                                                                                ^ var533
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var10000 = 1365253861
                                                                                                                                                            ^ var533;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == -1725758102
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    380611894
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var10000 = 826478691
                                                                                                                                                                ^ var533;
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
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        != -1186671104
                                                                                                                                                ) {
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var533
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        467267157
                                                                                                                                                            ^ var533
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    int var657 = 1180375268
                                                                                                                                                        ^ var533;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == -362749135
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                806783588
                                                                                                                                                                    ^ var533
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var657 = 850911879
                                                                                                                                                            ^ var533;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == 1774604355
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    43383000
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var657 = 520405071
                                                                                                                                                                ^ var533;
                                                                                                                                                            throw new IOException(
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
                                                                                                                                                        var533
                                                                                                                                                    )
                                                                                                                                                    != -121155936
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var533
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    417885191
                                                                                                                                                        ^ var533
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var651 = 245747762
                                                                                                                                                    ^ var533;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == -1066968823
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1194507389
                                                                                                                                                                ^ var533
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var651 = 382163480
                                                                                                                                                        ^ var533;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == -41985062
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                395539371
                                                                                                                                                                    ^ var533
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var651 = 1431179396
                                                                                                                                                            ^ var533;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == -1272268320
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var533
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    1539900267
                                                                                                                                                                        ^ var533
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var651 = 1036694486
                                                                                                                                                                ^ var533;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    == 1990876234
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var533
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        558037928
                                                                                                                                                                            ^ var533
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var651 = 560365005
                                                                                                                                                                    ^ var533;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        == 1594843283
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var533
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            28857075
                                                                                                                                                                                ^ var533
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var651 = 2145522035
                                                                                                                                                                        ^ var533;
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

                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var533
                                                                                                                                                )
                                                                                                                                                != 599705456
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var533
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                605736987
                                                                                                                                                    ^ var533
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var647 = 441118768
                                                                                                                                                ^ var533;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var533
                                                                                                                                                    )
                                                                                                                                                    == 1322054488
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var533
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        721831734
                                                                                                                                                            ^ var533
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var647 = 1582592953
                                                                                                                                                    ^ var533;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == 1959023352
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var533
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1253959583
                                                                                                                                                                ^ var533
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var647 = 1322564363
                                                                                                                                                        ^ var533;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == -756256910
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var533
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1298992983
                                                                                                                                                                    ^ var533
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var647 = 86397840
                                                                                                                                                            ^ var533;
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
                                                                                                                                                var533
                                                                                                                                            )
                                                                                                                                            != -1962928885
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            502170941
                                                                                                                                                ^ var533
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var645 = 781570643
                                                                                                                                            ^ var533;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var533
                                                                                                                                                )
                                                                                                                                                == 2040947474
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var533
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1306385567
                                                                                                                                                        ^ var533
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var645 = 16238941
                                                                                                                                                ^ var533;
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
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        != 1789691786
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1094884101
                                                                                                                                            ^ var533
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var643 = 388609799
                                                                                                                                        ^ var533;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var533
                                                                                                                                            )
                                                                                                                                            == -292968968
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var533
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1676010214
                                                                                                                                                    ^ var533
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var643 = 1923309546
                                                                                                                                            ^ var533;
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
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    != 1551903128
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var533
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    729504681
                                                                                                                                        ^ var533
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var641 = 1904976761
                                                                                                                                    ^ var533;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        == 1825925801
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1222950329
                                                                                                                                                ^ var533
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var641 = 744993274
                                                                                                                                        ^ var533;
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
                                                                                                                                    var533
                                                                                                                                )
                                                                                                                                != -2003900414
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var533
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                691788673
                                                                                                                                    ^ var533
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            int var636 = 83356956
                                                                                                                                ^ var533;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    == -1766439096
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        145814238
                                                                                                                                            ^ var533
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var636 = 2035552217
                                                                                                                                    ^ var533;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        == -1028098480
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var533
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            384481735
                                                                                                                                                ^ var533
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var636 = 1123666811
                                                                                                                                        ^ var533;
                                                                                                                                    throw new IOException(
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
                                                                                                                                var533
                                                                                                                            )
                                                                                                                            != -1182578112
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var533
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            348419912
                                                                                                                                ^ var533
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var631 = 17093498
                                                                                                                            ^ var533;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var533
                                                                                                                                )
                                                                                                                                == -1041425399
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var533
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    2064990023
                                                                                                                                        ^ var533
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var631 = 1935600928
                                                                                                                                ^ var533;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    == -36187109
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var533
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        133275001
                                                                                                                                            ^ var533
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var631 = 216818310
                                                                                                                                    ^ var533;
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
                                                                                                                            var533
                                                                                                                        )
                                                                                                                        != -426416637
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var533
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1177215256
                                                                                                                            ^ var533
                                                                                                                    )) {
                                                                                                                    int var629 = 924179088
                                                                                                                        ^ var533;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var533
                                                                                                                            )
                                                                                                                            == 642762763
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var533
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1636972051
                                                                                                                                    ^ var533
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var629 = 941374022
                                                                                                                            ^ var533;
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
                                                                                                                        var533
                                                                                                                    )
                                                                                                                    != 1478854459
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var533
                                                                                                                )
                                                                                                                == (
                                                                                                                    1836085035
                                                                                                                        ^ var533
                                                                                                                )) {
                                                                                                                int var626 = 1604151903
                                                                                                                    ^ var533;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var533
                                                                                                                        )
                                                                                                                        == -1746699797
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var533
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1025777242
                                                                                                                                ^ var533
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var626 = 957189395
                                                                                                                        ^ var533;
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
                                                                                                                    var533
                                                                                                                )
                                                                                                                != -1064985022
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var533
                                                                                                            )
                                                                                                            == (
                                                                                                                28204499
                                                                                                                    ^ var533
                                                                                                            )) {
                                                                                                            int var624 = 1504775856
                                                                                                                ^ var533;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var533
                                                                                                                    )
                                                                                                                    == 18638105
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var533
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1837002491
                                                                                                                            ^ var533
                                                                                                                    )) {
                                                                                                                var624 = 1306675882
                                                                                                                    ^ var533;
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
                                                                                                                var533
                                                                                                            )
                                                                                                            != -1012072903
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var533
                                                                                                        )
                                                                                                        == (
                                                                                                            2023547215
                                                                                                                ^ var533
                                                                                                        )) {
                                                                                                        int var621 = 1842060771
                                                                                                            ^ var533;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var533
                                                                                                                )
                                                                                                                == -218446085
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var533
                                                                                                                )
                                                                                                                == (
                                                                                                                    1181314411
                                                                                                                        ^ var533
                                                                                                                )) {
                                                                                                            var621 = 943417551
                                                                                                                ^ var533;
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
                                                                                                            var533
                                                                                                        )
                                                                                                        != 1204994954
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var533
                                                                                                    )
                                                                                                    == (
                                                                                                        1252328714
                                                                                                            ^ var533
                                                                                                    )) {
                                                                                                    int var617 = 1241460670
                                                                                                        ^ var533;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var533
                                                                                                            )
                                                                                                            == -2115328941
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var533
                                                                                                            )
                                                                                                            == (
                                                                                                                104310617
                                                                                                                    ^ var533
                                                                                                            )) {
                                                                                                        var617 = 179769623
                                                                                                            ^ var533;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var533
                                                                                                                )
                                                                                                                == 678231443
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var533
                                                                                                                )
                                                                                                                == (
                                                                                                                    1241058542
                                                                                                                        ^ var533
                                                                                                                )) {
                                                                                                            var617 = 1334542950
                                                                                                                ^ var533;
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
                                                                                                        var533
                                                                                                    )
                                                                                                    != -925252007
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var533
                                                                                                )
                                                                                                == (464476460 ^ var533)
                                                                                                )
                                                                                             {
                                                                                                int var613 = 1073227577
                                                                                                    ^ var533;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var533
                                                                                                        )
                                                                                                        == -1535586983
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var533
                                                                                                        )
                                                                                                        == (
                                                                                                            2072190066
                                                                                                                ^ var533
                                                                                                        )) {
                                                                                                    var613 = 481791881
                                                                                                        ^ var533;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var533
                                                                                                            )
                                                                                                            == -513393174
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var533
                                                                                                            )
                                                                                                            == (
                                                                                                                2133665047
                                                                                                                    ^ var533
                                                                                                            )) {
                                                                                                        var613 = 1270669516
                                                                                                            ^ var533;
                                                                                                        throw new RuntimeException(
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
                                                                                                    var533
                                                                                                )
                                                                                                != -1196440093
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var533
                                                                                            )
                                                                                            == (1252033911 ^ var533)) {
                                                                                            int var609 = 1879948637
                                                                                                ^ var533;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var533
                                                                                                    )
                                                                                                    == 1945470098
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var533
                                                                                                    )
                                                                                                    == (
                                                                                                        2001854808
                                                                                                            ^ var533
                                                                                                    )) {
                                                                                                var609 = 1036801113
                                                                                                    ^ var533;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var533
                                                                                                        )
                                                                                                        == 372366705
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var533
                                                                                                        )
                                                                                                        == (
                                                                                                            506488355
                                                                                                                ^ var533
                                                                                                        )) {
                                                                                                    var609 = 1681431569
                                                                                                        ^ var533;
                                                                                                    throw new IOException(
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
                                                                                                var533
                                                                                            )
                                                                                            != -1307383576
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var533
                                                                                        )
                                                                                        == (1703942779 ^ var533)) {
                                                                                        int var607 = 805076681 ^ var533;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var533
                                                                                                )
                                                                                                == -360999416
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var533
                                                                                                )
                                                                                                == (115531751 ^ var533)
                                                                                            )
                                                                                         {
                                                                                            var607 = 858271430 ^ var533;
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
                                                                                            var533
                                                                                        )
                                                                                        != 566116992
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var533
                                                                                    )
                                                                                    == (1309085052 ^ var533)) {
                                                                                    int var602 = 1207878223 ^ var533;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var533
                                                                                            )
                                                                                            == -219567470
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var533
                                                                                            )
                                                                                            == (708164537 ^ var533)) {
                                                                                        var602 = 1077273041 ^ var533;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var533
                                                                                                )
                                                                                                == 336991296
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var533
                                                                                                )
                                                                                                == (1248692446 ^ var533)
                                                                                            )
                                                                                         {
                                                                                            var602 = 441712658 ^ var533;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var533
                                                                                                    )
                                                                                                    == -178775422
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var533
                                                                                                    )
                                                                                                    == (
                                                                                                        1339695885
                                                                                                            ^ var533
                                                                                                    )) {
                                                                                                var602 = 534760604
                                                                                                    ^ var533;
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
                                                                                        var533
                                                                                    )
                                                                                    != -86030263
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var533
                                                                                )
                                                                                == (2104103977 ^ var533)) {
                                                                                int var600 = 711603208 ^ var533;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var533
                                                                                        )
                                                                                        == 1706257768
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var533
                                                                                        )
                                                                                        == (1941096583 ^ var533)) {
                                                                                    var600 = 888026872 ^ var533;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                                != 125397675
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            != (1820262525 ^ var533)
                                                                    );

                                                                    int var599 = 1867507646 ^ var533;
                                                                    throw new IOException("double");
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            != -982608112
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        == (322519358 ^ var533)) {
                                                                        int var597 = 427555485 ^ var533;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                                == 224324088
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                                == (524434471 ^ var533)) {
                                                                            var597 = 1634640709 ^ var533;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        != -592476478
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                    == (1077655694 ^ var533)) {
                                                                    int var595 = 2052881426 ^ var533;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == 1486634089
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == (513854198 ^ var533)) {
                                                                        var595 = 2081258323 ^ var533;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                    != -1708701936
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                == (204608054 ^ var533)) {
                                                                int var589 = 1510871576 ^ var533;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        == -797020495
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        == (481426953 ^ var533)) {
                                                                    var589 = 1154216153 ^ var533;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == 740997136
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == (1292012559 ^ var533)) {
                                                                        var589 = 672670428 ^ var533;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                                == -1546710150
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                                == (1772461116 ^ var533)) {
                                                                            var589 = 94713852 ^ var533;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var533
                                                                                    )
                                                                                    == 1950099355
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var533
                                                                                    )
                                                                                    == (1329026081 ^ var533)) {
                                                                                var589 = 603055107 ^ var533;
                                                                                throw new IllegalAccessException();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 1359432843) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                            == (277630972 ^ var533)) {
                                                            int var585 = 1549023873 ^ var533;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == 193907811
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                    == (172739817 ^ var533)) {
                                                                var585 = 823225079 ^ var533;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        == 1703736920
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                        == (159353232 ^ var533)) {
                                                                    var585 = 537614780 ^ var533;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == -2104050998
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                            == (1332133777 ^ var533)) {
                                                                        var585 = 1519335435 ^ var533;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != -1356572695) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                        == (1713252010 ^ var533)) {
                                                        int var581 = 1099457946 ^ var533;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -544598720
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                == (1035439409 ^ var533)) {
                                                            var581 = 1767356545 ^ var533;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 1841385706) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (373391868 ^ var533)) {
                                                    int var575 = 558030076 ^ var533;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -1532394392
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                            == (886526291 ^ var533)) {
                                                        var575 = 1130966587 ^ var533;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == 1008978451
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                                == (1407580358 ^ var533)) {
                                                            var575 = 1205383219 ^ var533;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 1700326576) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (1203495556 ^ var533)) {
                                                int var573 = 564875531 ^ var533;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -1593637725
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533)
                                                        == (917324124 ^ var533)) {
                                                    var573 = 994144962 ^ var533;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 1729960665) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (954554793 ^ var533)) {
                                            int var571 = 879641160 ^ var533;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -2042149983
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (988033337 ^ var533)) {
                                                var571 = 406164052 ^ var533;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != -1545176838) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (916508674 ^ var533)) {
                                        int var567 = 441344552 ^ var533;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -1476757151
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (468854853 ^ var533)) {
                                            var567 = 1581910778 ^ var533;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != -300359030) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (341027810 ^ var533)) {
                                    int var564 = 502865760 ^ var533;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -846449471
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (1985586861 ^ var533)) {
                                        var564 = 86925371 ^ var533;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != -1926161054) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (223627318 ^ var533)) {
                                int var556 = 1020831351 ^ var533;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == 1806258234
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (74422599 ^ var533)) {
                                    var556 = 935603784 ^ var533;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != -1632743128) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (1749608142 ^ var533)) {
                            int var551 = 829123901 ^ var533;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == 1465023995
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (765963194 ^ var533)) {
                                var551 = 1185885334 ^ var533;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -1193705190
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (430124641 ^ var533)) {
                                    var551 = 2072567194 ^ var533;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 2086690626) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (83455634 ^ var533)) {
                        int var544 = 1856597146 ^ var533;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -2028536495
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (214512468 ^ var533)) {
                            var544 = 359791528 ^ var533;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 2138973859) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (1931324059 ^ var533)) {
                    int var541 = 1237030054 ^ var533;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == -2067052000
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == (134288108 ^ var533)) {
                        var541 = 135463630 ^ var533;
                        throw new IOException("double");
                    }
                }
            }
        }

        m2222();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) == 692805673) {
            var533 = 763857786 ^ var533;
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != 692805673) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var533) != (1247643188 ^ var533));

            int var539 = 1043746164 ^ var533;
            throw new IllegalAccessException("double");
        }
    }

    private static void m2222() {
        int var105 = 1465272155 ^ 1491760315 ^ 691454879;
        var105 = 132346187 ^ var105;
        Client var0 = Client.INSTANCE;
        IntentAccount var8 = var0.getIntentAccount();
        String var9 = var8.discord_id;
        if (var9 == null) {
            var105 = 1940200195 ^ var105;
        } else {
            label488: {
                label487: {
                    label486: {
                        label485: {
                            label484: {
                                label483: {
                                    label482: {
                                        label507: {
                                            label456:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 189532577) {
                                                var105 = 673007131 ^ var105;
                                                Client var10 = Client.INSTANCE;
                                                IntentAccount var11 = var10.getIntentAccount();
                                                String var12 = var11.discord_id;
                                                byte var13 = var12.isEmpty();
                                                if (var13 != (158648111 ^ var105)) {
                                                    var105 = m2243(var105, 1538809112);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1269184888) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1269184888) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                            == (2142412321 ^ var105)) {
                                                            int var161 = 161971219 ^ var105;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1879791042
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == (288015682 ^ var105)) {
                                                                var161 = 418719054 ^ var105;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var105 = 1735967643 ^ var105;
                                                Client var14 = Client.INSTANCE;
                                                IntentAccount var15 = var14.getIntentAccount();
                                                IntentAccount var2 = var15;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1885349283) {
                                                    break label507;
                                                }

                                                var105 = 1361703994 ^ var105;
                                                StringBuilder var16 = new StringBuilder();
                                                String var65 = xwtwoptnpu(m2229(), var105);
                                                StringBuilder var17 = var16.append(var65);
                                                IntentAccount var66 = var2;
                                                String var67 = var66.discord_id;
                                                StringBuilder var18 = var17.append(var67);
                                                String var19 = var18.toString();
                                                NetworkingUtils.HttpResponse var20 = NetworkingUtils.httpsConnection(var19);
                                                NetworkingUtils.HttpResponse var3 = var20;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -114326415) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -114326415) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                            != (1283774890 ^ var105)
                                                    );

                                                    int var158 = 945872060 ^ var105;
                                                    throw new RuntimeException("double");
                                                }

                                                var105 = 1441537285 ^ var105;
                                                NetworkingUtils.HttpResponse var21 = var3;
                                                if (var21 == null) {
                                                    var105 = 939882428 ^ var105;
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1448045659) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1448045659) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                            != (485641236 ^ var105)
                                                    );

                                                    int var157 = 494368927 ^ var105;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var105 = 1055273480 ^ var105;
                                                NetworkingUtils.HttpResponse var22 = var3;
                                                int var23 = var22.getResponse();
                                                short var68 = (short)(1412423499 ^ var105);
                                                if (var23 == var68) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -1585513446) {
                                                        break label483;
                                                    }

                                                    var105 ^= 1804458060;
                                                    DiscordProfile var24 = new DiscordProfile();
                                                    DiscordProfile var4 = var24;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -49267079) {
                                                        break label456;
                                                    }

                                                    var105 ^= 1241433301;
                                                    NetworkingUtils.HttpResponse var25 = var3;
                                                    String var26 = var25.getContent();
                                                    JsonElement var27 = JsonParser.parseString(var26);
                                                    JsonObject var28 = var27.getAsJsonObject();
                                                    JsonObject var5 = var28;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -1293543213) {
                                                        break label484;
                                                    }

                                                    var105 ^= 6151201;
                                                    JsonObject var29 = var5;
                                                    String var69 = xwtwoptnpu(m2228(), var105);
                                                    byte var30 = var29.has(var69);
                                                    if (var30 != (1979785019 ^ var105)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -1341589029) {
                                                            break label456;
                                                        }

                                                        var105 = 938619172 ^ var105;
                                                        JsonObject var31 = var5;
                                                        String var70 = xwtwoptnpu(m2227(), var105);
                                                        JsonElement var32 = var31.get(var70);
                                                        byte var33 = var32.isJsonNull();
                                                        String var64;
                                                        if (var33 != (1106456095 ^ var105)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 261714170) {
                                                                break label485;
                                                            }

                                                            var105 = 1958921594 ^ var105;
                                                            var64 = null;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1450222807) {
                                                                break label482;
                                                            }

                                                            var105 = m2243(var105, 1592583409);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 16524787) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var108) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case -524842695:
                                                                        var105 = m2243(var105, 1727639166);
                                                                        break;
                                                                    case 1592294563:
                                                                        var105 = 825381069 ^ var105;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -679806262
                                                                )
                                                             {
                                                                break label486;
                                                            }

                                                            var105 = m2243(var105, 2079465961);
                                                        } else {
                                                            var105 ^= 276631294;
                                                            JsonObject var62 = var5;
                                                            String var98 = xwtwoptnpu(m2235(), var105);
                                                            JsonElement var63 = var62.get(var98);
                                                            var64 = var63.getAsString();
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                != -1938749686) {
                                                                break label485;
                                                            }

                                                            var105 = 1888706129 ^ var105;
                                                        }

                                                        String var6 = var64;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 149681537) {
                                                            break label483;
                                                        }

                                                        var105 = 520222125 ^ var105;
                                                        String var34 = var6;
                                                        if (var34 == null) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -253470487
                                                                )
                                                             {
                                                                var105 = 1339129151 ^ var105;
                                                                return;
                                                            }
                                                            break label485;
                                                        }

                                                        var105 = 397964646 ^ var105;
                                                        StringBuilder var35 = new StringBuilder();
                                                        String var71 = xwtwoptnpu(m2231(), var105);
                                                        StringBuilder var36 = var35.append(var71);
                                                        IntentAccount var72 = var2;
                                                        String var73 = var72.discord_id;
                                                        StringBuilder var37 = var36.append(var73);
                                                        String var74 = xwtwoptnpu(m2232(), var105);
                                                        StringBuilder var38 = var37.append(var74);
                                                        String var75 = var6;
                                                        StringBuilder var39 = var38.append(var75);
                                                        String var76 = xwtwoptnpu(m2233(), var105);
                                                        StringBuilder var40 = var39.append(var76);
                                                        String var41 = var40.toString();
                                                        String var7 = var41;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1294463961) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        != 1294463961
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == (286442882 ^ var105)) {
                                                                    int var129 = 314620823 ^ var105;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            == 1592294563
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            == (775644200 ^ var105)) {
                                                                        var129 = 985661049 ^ var105;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var105 = 1770469284 ^ var105;
                                                        DiscordProfile var42 = var4;
                                                        String var77 = var7;
                                                        ResourceLocation var78 = NetworkingUtils.downloadImage(var77);
                                                        var42.setDiscordAvatar(var78);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 18763514) {
                                                            break label488;
                                                        }

                                                        var105 = 1004719303 ^ var105;
                                                    } else {
                                                        label474:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                case 77748867:
                                                                    var105 ^= 230693411;
                                                                case 737287501:
                                                                    break label474;
                                                                case 771588902:
                                                                    break;
                                                                case 885385761:
                                                                default:
                                                                    break label484;
                                                            }
                                                        }
                                                    }

                                                    JsonObject var43 = var5;
                                                    String var79 = xwtwoptnpu(m2241(), var105);
                                                    byte var44 = var43.has(var79);
                                                    if (var44 != (2076247320 ^ var105)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -569890621) {
                                                            break label483;
                                                        }

                                                        var105 = 1421046281 ^ var105;
                                                        JsonObject var45 = var5;
                                                        String var80 = xwtwoptnpu(m2242(), var105);
                                                        JsonElement var46 = var45.get(var80);
                                                        byte var47 = var46.isJsonNull();
                                                        if (var47 != (796030737 ^ var105)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 2073278601
                                                                )
                                                             {
                                                                break label507;
                                                            }

                                                            var105 = 1332818771 ^ var105;
                                                            DiscordProfile var61 = var4;
                                                            JsonObject var91 = var5;
                                                            String var1 = xwtwoptnpu(m2230(), var105);
                                                            JsonElement var92 = var91.get(var1);
                                                            byte var93 = var92.isJsonNull();
                                                            String var97;
                                                            if (var93 != (1610826818 ^ var105)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != 1712659) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                != 1712659
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            != (1998805072 ^ var105)
                                                                    );

                                                                    int var132 = 796487707 ^ var105;
                                                                    throw new IOException("double");
                                                                }

                                                                var105 = 492956384 ^ var105;
                                                                var97 = xwtwoptnpu(m2240(), var105);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != -350915309) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                                != -350915309
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                            != (483152648 ^ var105)
                                                                    );

                                                                    int var131 = 384214587 ^ var105;
                                                                    throw new IOException("double");
                                                                }

                                                                var105 = m2243(var105, 1768303879);

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                        != 113814283) {
                                                                        throw null;
                                                                    }

                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var107) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                        case -1944880733:
                                                                            var105 = 1884939178 ^ var105;
                                                                            break;
                                                                        case -1608245976:
                                                                            var105 = m2243(var105, 366939963);
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != 249324784) {
                                                                    break label456;
                                                                }

                                                                var105 = m2243(var105, 1313406025);
                                                            } else {
                                                                var105 = m2243(var105, 71074278);
                                                                JsonObject var94 = var5;
                                                                String var99 = xwtwoptnpu(m2234(), var105);
                                                                JsonElement var95 = var94.get(var99);
                                                                String var96 = var95.getAsString();
                                                                byte var100 = (byte)(1681900965 ^ var105);
                                                                var97 = var96.substring(var100);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    != 570305827) {
                                                                    break label486;
                                                                }

                                                                var105 = 732738931 ^ var105;
                                                            }

                                                            var61.setBannerColor(var97);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 2090567354
                                                                )
                                                             {
                                                                break label483;
                                                            }

                                                            var105 = 1868332025 ^ var105;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)
                                                                    != 261162342) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var106) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var105)) {
                                                                    case 108550513:
                                                                        var105 = 1711309384 ^ var105;
                                                                        break;
                                                                    case 1238603041:
                                                                        var105 = 1878391746 ^ var105;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 914115378) {
                                                                break label488;
                                                            }

                                                            label434:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 154295546:
                                                                        var105 ^= 1283230118;
                                                                        break label434;
                                                                    case 641698583:
                                                                        break;
                                                                    case 692606638:
                                                                        break label434;
                                                                    case 1144630232:
                                                                    default:
                                                                        break label485;
                                                                }
                                                            }
                                                        } else {
                                                            label463:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                                    case 200141250:
                                                                        var105 ^= 1662862847;
                                                                        break label463;
                                                                    case 1516497292:
                                                                    default:
                                                                        break label486;
                                                                    case 1713628869:
                                                                        break;
                                                                    case 1882793052:
                                                                        break label463;
                                                                }
                                                            }

                                                            JsonObject var48 = var5;
                                                            String var81 = xwtwoptnpu(m2239(), var105);
                                                            JsonElement var49 = var48.get(var81);
                                                            String var50 = var49.getAsString();
                                                            String var101 = var50;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1668913010
                                                                )
                                                             {
                                                                break label487;
                                                            }

                                                            var105 ^= 2139275990;
                                                            String var51 = var101;
                                                            if (var51 == null) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == -1620082239) {
                                                                    var105 = 2112658048 ^ var105;
                                                                    return;
                                                                }
                                                                break label487;
                                                            }

                                                            var105 = m2243(var105, 759865258);
                                                            StringBuilder var52 = new StringBuilder();
                                                            String var82 = xwtwoptnpu(m2236(), var105);
                                                            StringBuilder var53 = var52.append(var82);
                                                            IntentAccount var83 = var2;
                                                            String var84 = var83.discord_id;
                                                            StringBuilder var54 = var53.append(var84);
                                                            String var85 = xwtwoptnpu(m2237(), var105);
                                                            StringBuilder var55 = var54.append(var85);
                                                            String var86 = var101;
                                                            StringBuilder var56 = var55.append(var86);
                                                            String var87 = xwtwoptnpu(m2238(), var105);
                                                            StringBuilder var57 = var56.append(var87);
                                                            String var58 = var57.toString();
                                                            String var102 = var58;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -180650864
                                                                )
                                                             {
                                                                break label486;
                                                            }

                                                            var105 = 1130385836 ^ var105;
                                                            DiscordProfile var59 = var4;
                                                            String var88 = var102;
                                                            ResourceLocation var89 = NetworkingUtils.downloadImage(var88);
                                                            var59.setDiscordBanner(var89);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -298192398
                                                                )
                                                             {
                                                                break label456;
                                                            }

                                                            var105 = 1467236094 ^ var105;
                                                        }
                                                    } else {
                                                        var105 = 1903298008 ^ var105;
                                                    }

                                                    Client var60 = Client.INSTANCE;
                                                    DiscordProfile var90 = var4;
                                                    var60.setDiscordAccount(var90);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1436026368) {
                                                        var105 = 1484757751 ^ var105;
                                                        return;
                                                    }
                                                    break label485;
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var105)) {
                                                        case 52204834:
                                                            var105 = 115557812 ^ var105;
                                                            return;
                                                        case 1253120733:
                                                            return;
                                                        case 1613664030:
                                                        default:
                                                            break label482;
                                                        case 2131068678:
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -49267079) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (553423866 ^ var105)) {
                                                    int var148 = 1566079946 ^ var105;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 189532577
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                            == (1103760572 ^ var105)) {
                                                        var148 = 489821391 ^ var105;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 249324784
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                == (85829035 ^ var105)) {
                                                            var148 = 1941872815 ^ var105;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == -1341589029
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                    == (659520172 ^ var105)) {
                                                                var148 = 1955120625 ^ var105;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        == -298192398
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                                        == (1716371315 ^ var105)) {
                                                                    var148 = 1746503539 ^ var105;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 2073278601) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (962126283 ^ var105)) {
                                                int var159 = 1464575166 ^ var105;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 1885349283
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                        == (703153369 ^ var105)) {
                                                    var159 = 422000710 ^ var105;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1238603041) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (2016277480 ^ var105)) {
                                            int var10000 = 1511289503 ^ var105;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1450222807
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (649735392 ^ var105)) {
                                                var10000 = 737214410 ^ var105;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -569890621) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1574780345 ^ var105)) {
                                        int var153 = 1961876687 ^ var105;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 2090567354
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1224033128 ^ var105)) {
                                            var153 = 1996221746 ^ var105;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1585513446
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1922603852 ^ var105)) {
                                                var153 = 244741159 ^ var105;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 149681537
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105)
                                                        == (209389648 ^ var105)) {
                                                    var153 = 1932005328 ^ var105;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -1293543213) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1167306302 ^ var105)) {
                                    int var146 = 295007804 ^ var105;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1771777606
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1211536359 ^ var105)) {
                                        var146 = 1826417585 ^ var105;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1436026368) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1573295382 ^ var105)) {
                                int var141 = 624163700 ^ var105;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1938749686
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (595114541 ^ var105)) {
                                    var141 = 124422228 ^ var105;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -253470487
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1915325864 ^ var105)) {
                                        var141 = 1011631447 ^ var105;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 108550513
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1794420162 ^ var105)) {
                                            var141 = 228441410 ^ var105;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 261714170
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1778392879 ^ var105)) {
                                                var141 = 429281752 ^ var105;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != -180650864) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (599866002 ^ var105)) {
                            int var135 = 1884867194 ^ var105;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -679806262
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1711979524 ^ var105)) {
                                var135 = 965198829 ^ var105;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 570305827
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1032541547 ^ var105)) {
                                    var135 = 494788741 ^ var105;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 1668913010) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (465064615 ^ var105)) {
                        int var138 = 650399241 ^ var105;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1944880733
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (858946350 ^ var105)) {
                            var138 = 417189470 ^ var105;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == -1620082239
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (796932561 ^ var105)) {
                                var138 = 138681861 ^ var105;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) != 18763514) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1068557253 ^ var105)) {
                    int var133 = 290041582 ^ var105;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == 914115378
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var105) == (1322048858 ^ var105)) {
                        var133 = 417200085 ^ var105;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    @SafeVarargs
    private static void m2223(Class<? extends Module>... par0) {
        int var25;
        label262: {
            label231: {
                label243: {
                    var25 = 2060551577 ^ 1317600265 ^ 691454879;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -344076168) {
                        var25 ^= 1321561215;
                        Class[] var1 = par0;
                        Class[] var4 = var1;
                        Class[] var9 = var4;
                        int var10 = var9.length;
                        int var5 = var10;
                        byte var11 = (byte)(1403704944 ^ var25);
                        int var6 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1655262334) {
                            break label243;
                        }

                        var25 ^= 455394470;

                        label228:
                        while (true) {
                            int var12 = var6;
                            int var2 = var5;
                            if (var12 >= var2) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                        case 210963696:
                                            var25 = 1248102271 ^ var25;
                                            return;
                                        case 1229245714:
                                            break;
                                        case 1880731882:
                                            return;
                                        case 2045477033:
                                        default:
                                            break label243;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1148229298) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1148229298) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (22998559 ^ var25));

                                int var41 = 592298295 ^ var25;
                                throw new IllegalAccessException("double");
                            }

                            var25 = 361707248 ^ var25;
                            Class[] var13 = var4;
                            int var19 = var6;
                            Class var14 = var13[var19];
                            Class var7 = var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -402054862) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -402054862) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1861782006 ^ var25));

                                int var40 = 179833056 ^ var25;
                                throw new RuntimeException("double");
                            }

                            var25 = 48863673 ^ var25;

                            try {
                                HashMap var15 = f2200;
                                Class var20 = var7;
                                Class var3 = var7;
                                Object var21 = var3.newInstance();
                                Object var16 = var15.put(var20, var21);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -12194566) {
                                    break label231;
                                }

                                var25 ^= 1832822706;
                            } catch (Exception var27) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                    case -12194566:
                                        var25 ^= 1399779249;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1681035632) {
                                            var25 = 1647405050 ^ var25;
                                            RuntimeException var18 = new RuntimeException(var27);
                                            throw var18;
                                        }
                                        break label262;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1766796951) {
                                break;
                            }

                            label171:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                    case 41869409:
                                        var25 ^= 282668040;
                                    case 576064725:
                                        break label171;
                                    case 718906897:
                                        break;
                                    case 1935064658:
                                    default:
                                        break label262;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 33381096) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var28) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                    case -1162731390:
                                        var25 ^= 812980926;
                                        break;
                                    case 276410665:
                                        var25 ^= 1160538251;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 958068083) {
                                    break;
                                }

                                label217:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                        case 131391570:
                                            var25 ^= 966847723;
                                            break label217;
                                        case 1032769802:
                                        default:
                                            break label231;
                                        case 1285905685:
                                            break label217;
                                        case 1884230685:
                                    }
                                }

                                var6 += 1585689156 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -199388630) {
                                    break label243;
                                }

                                label209:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                        case 119502822:
                                            var25 ^= 1774193782;
                                            break label209;
                                        case 1027833936:
                                            break;
                                        case 1618333654:
                                        default:
                                            break label228;
                                        case 1931695349:
                                            break label209;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 185825217) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var26) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                        case -1172442727:
                                            var25 = m2243(var25, 1739300477);
                                            break;
                                        case 46524288:
                                            var25 ^= 1353751742;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -2025782670) {
                                    break;
                                }

                                var25 ^= 409350808;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -344076168) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1988552195 ^ var25)) {
                            int var32 = 1918769397 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 958068083
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1954334192 ^ var25)) {
                                var32 = 1859891414 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -2025782670
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (209032852 ^ var25)) {
                                    var32 = 1786428626 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 391425352
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1663987334 ^ var25)) {
                                        var32 = 1823782549 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1766796951
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1181445720 ^ var25)) {
                                            var32 = 365713809 ^ var25;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -199388630) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1658781405 ^ var25)) {
                        int var42 = 2116394739 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1655262334
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (504347714 ^ var25)) {
                            var42 = 296007999 ^ var25;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1162731390) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1931646859 ^ var25)) {
                    int var37 = 598581604 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -12194566
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1979808178 ^ var25)) {
                        var37 = 1991285149 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1172442727
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1735080520 ^ var25)) {
                            var37 = 1486061141 ^ var25;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1681035632) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1866855903 ^ var25));

        int var10000 = 2107408880 ^ var25;
        throw new IOException("double");
    }

    static {
        f2204[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f2204[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f2204[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f2204[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f2204[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f2204[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f2204[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f2204[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f2204[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f2204[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f2204[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f2204[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f2204[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f2204[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f2204[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var6 = 1512458629 ^ 780406450 ^ Integer.parseInt("649134749");
        int var3 = new Random(2813982320418794583L).nextInt();
        f2201 = -1154997782 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1868944046) {
            var6 = 677565318 ^ var6;
            HashMap var0 = new HashMap();
            f2200 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1868944046) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (360214166 ^ var6)) {
                    int var10000 = 1891593461 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -745754269
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (723232131 ^ var6)) {
                        var10000 = 1188772783 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String xwtwoptnpu(byte[] par0, int par1) {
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
            byte[] var27 = f2203;
            int var31 = var7;
            byte[] var34 = f2203;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2224() {
        return new byte[]{76, 73, 18, 4, 66, 100, 13, 95};
    }

    private static byte[] m2225() {
        return new byte[]{
            -125,
            -128,
            33,
            31,
            122,
            5,
            60,
            8,
            125,
            21,
            35,
            83,
            113,
            51,
            53,
            3,
            125,
            15,
            35,
            79,
            115,
            125,
            62,
            40,
            116,
            19,
            35,
            88,
            115,
            48,
            60,
            0,
            127,
            26,
            42,
            31,
            115,
            60,
            60,
            30,
            125,
            16,
            33,
            94
        };
    }

    private static byte[] m2226() {
        return new byte[]{
            -125,
            -126,
            37,
            96,
            118,
            40,
            52,
            8,
            124,
            3,
            35,
            68,
            117,
            58,
            57,
            9,
            117,
            24,
            34,
            28,
            115,
            6,
            58,
            1,
            120,
            16,
            43,
            127,
            114,
            31,
            60,
            59,
            123,
            80,
            38,
            18,
            123,
            124
        };
    }

    private static byte[] m2227() {
        return new byte[]{-125, -121, 34, 83, 118, 39, 59, 14, 117, 8, 35, 84, 114, 32};
    }

    private static byte[] m2228() {
        return new byte[]{-125, -113, 37, 92, 117, 42, 56, 14, 125, 4, 35, 92, 117, 47};
    }

    private static byte[] m2229() {
        return new byte[]{
            -125,
            -122,
            39,
            85,
            118,
            37,
            60,
            27,
            126,
            11,
            35,
            71,
            119,
            103,
            57,
            69,
            125,
            86,
            32,
            87,
            115,
            36,
            56,
            15,
            120,
            82,
            35,
            71,
            112,
            51,
            60,
            1,
            121,
            31,
            38,
            84,
            115,
            122,
            63,
            26,
            125,
            16,
            39,
            83,
            118,
            126,
            60,
            11,
            126,
            18,
            35,
            71,
            119,
            62,
            57,
            5,
            125,
            11,
            32,
            82,
            115,
            123,
            56,
            19,
            120,
            15,
            35,
            81,
            112,
            36,
            60,
            64
        };
    }

    private static byte[] m2230() {
        return new byte[]{
            -125,
            -128,
            35,
            86,
            122,
            55,
            59,
            9,
            125,
            31,
            35,
            87,
            115,
            38,
            53,
            50,
            122,
            18,
            35,
            83,
            115,
            62,
            60,
            0,
            116,
            9
        };
    }

    private static byte[] m2231() {
        return new byte[]{
            -124,
            -113,
            42,
            90,
            117,
            40,
            52,
            27,
            123,
            15,
            43,
            79,
            116,
            105,
            53,
            73,
            124,
            81,
            36,
            94,
            122,
            54,
            58,
            9,
            117,
            87,
            37,
            86,
            123,
            53,
            59,
            27,
            116,
            19,
            34,
            92,
            116,
            47,
            53,
            13,
            123,
            16,
            43,
            68,
            117,
            34,
            52,
            73,
            122,
            29,
            42,
            82,
            114,
            62,
            59,
            73,
            116,
            30,
            37,
            74,
            123,
            53,
            58,
            29,
            117,
            16,
            36,
            65,
            122,
            46,
            61,
            71
        };
    }

    private static byte[] m2232() {
        return new byte[]{-124, -113, 42, 29};
    }

    private static byte[] m2233() {
        return new byte[]{
            -124,
            -113,
            42,
            28,
            117,
            44,
            52,
            1,
            123,
            24,
            43,
            3,
            116,
            32,
            53,
            15,
            124,
            4,
            36,
            88,
            122,
            111,
            58,
            81,
            117,
            77
        };
    }

    private static byte[] m2234() {
        return new byte[]{
            -125,
            -128,
            42,
            87,
            123,
            53,
            61,
            8,
            122,
            19,
            35,
            87,
            122,
            39,
            52,
            48,
            124,
            19,
            36,
            95,
            115,
            62,
            53,
            1,
            117,
            11
        };
    }

    private static byte[] m2235() {
        return new byte[]{-125, -123, 36, 93, 112, 36, 52, 14, 126, 8, 35, 86, 116, 46};
    }

    private static byte[] m2236() {
        return new byte[]{
            -121,
            -121,
            38,
            94,
            122,
            41,
            56,
            30,
            120,
            12,
            35,
            67,
            112,
            102,
            52,
            69,
            121,
            82,
            39,
            86,
            118,
            50,
            53,
            8,
            121,
            82,
            38,
            85,
            115,
            57,
            63,
            20,
            117,
            31,
            39,
            95,
            119,
            39,
            57,
            9,
            116,
            17,
            39,
            65,
            118,
            33,
            60,
            69,
            126,
            18,
            43,
            94,
            119,
            61,
            56,
            65,
            120,
            25,
            42,
            92,
            119,
            63,
            57,
            4,
            125,
            24,
            32,
            78,
            123,
            34,
            56,
            68
        };
    }

    private static byte[] m2237() {
        return new byte[]{-121, -121, 38, 25};
    }

    private static byte[] m2238() {
        return new byte[]{
            -121,
            -121,
            38,
            24,
            122,
            45,
            56,
            4,
            120,
            27,
            35,
            15,
            112,
            47,
            52,
            3,
            121,
            7,
            39,
            80,
            118,
            107,
            53,
            84,
            121,
            73,
            38,
            7
        };
    }

    private static byte[] m2239() {
        return new byte[]{-125, -124, 42, 84, 113, 48, 56, 8, 121, 23, 35, 83, 122, 36};
    }

    private static byte[] m2240() {
        return new byte[]{-128, -121, 34, 7, 116, 101, 52, 93, 127, 77, 32, 5, 114, 103};
    }

    private static byte[] m2241() {
        return new byte[]{-128, -122, 37, 80, 112, 49, 58, 2, 126, 23, 32, 81, 117, 32};
    }

    private static byte[] m2242() {
        return new byte[]{-123, -113, 36, 86, 113, 53, 58, 2, 123, 16, 43, 87, 114, 37};
    }

    private static int m2243(int par0, int par1) {
        return par0 ^ par1;
    }
}
