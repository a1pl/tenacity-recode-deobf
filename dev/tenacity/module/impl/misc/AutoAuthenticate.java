package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.animations.impl.SmoothStepAnimation;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoAuthenticate extends Module {
    private NumberSetting f1427;
    private StringSetting f1428;
    private Animation f1429;
    private String[] f1430;
    private long f1431;
    private long f1432;
    private String f1433;
    private HUDMod f1434;
    private static int f1435;
    private transient int f1436;
    private static String[] f1437 = new String[18];

    public AutoAuthenticate() {
        super("AutoAuthenticate", Category.MISC, "Auto login/register on cracked servers");
        int var47 = 562735072 ^ 525562543;
        
        String var2 = "AutoAuthenticate";
        Category var3 = Category.MISC;
        String var4 = "Auto login/register on cracked servers";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                case 126118333:
                    break;
                case 163984272:
                    var47 = 249192187 ^ var47;
                case 1390193660:
                    var47 = 1219102344 ^ 2034658091 ^ Integer.parseInt("32499223");
                    this.f1436 = 1292109617 ^ f1435;
                    var47 = 505436299 ^ var47;
                    var47 = 1335080652 ^ var47;
                    AutoAuthenticate var13 = this;
                    String var25 = "Delay";
                    double var5 = 2000.0;
                    double var7 = 5000.0;
                    double var9 = 0.0;
                    double var11 = 100.0;
                    NumberSetting var18 = new NumberSetting(var25, var5, var7, var9, var11);
                    var13.f1427 = var18;
                    var47 = 1707394187 ^ var47;
                    AutoAuthenticate var14 = this;
                    String var26 = "Password";
                    String var34 = "dog123";
                    StringSetting var19 = new StringSetting(var26, var34);
                    var14.f1428 = var19;
                    var47 = 913179247 ^ var47;
                    AutoAuthenticate var15 = this;
                    short var27 = 500;
                    double var35 = 1.0;
                    SmoothStepAnimation var20 = new SmoothStepAnimation(var27, var35);
                    var15.f1429 = var20;
                    var47 = 1371969847 ^ var47;
                    AutoAuthenticate var16 = this;
                    byte var21 = 4;
                    String[] var22 = new String[var21];
                    byte var28 = 0;
                    String var37 = "password";
                    var22[var28] = var37;
                    byte var29 = 1;
                    String var38 = "pass";
                    var22[var29] = var38;
                    byte var30 = 2;
                    String var39 = "contrasena";
                    var22[var30] = var39;
                    byte var31 = 3;
                    String var40 = "contraseña";
                    var22[var31] = var40;
                    var16.f1430 = var22;
                    var47 = 814773731 ^ var47;
                    AutoAuthenticate var17 = this;
                    byte var23 = 2;
                    Setting[] var24 = new Setting[var23];
                    byte var32 = 0;
                    AutoAuthenticate var41 = this;
                    NumberSetting var42 = var41.f1427;
                    var24[var32] = var42;
                    byte var33 = 1;
                    AutoAuthenticate var43 = this;
                    StringSetting var44 = var43.f1428;
                    var24[var33] = var44;
                    var17.addSettings(var24);
                    var47 = 387831634 ^ var47;
                    return;
                case 469337727:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var19 = 1546854275 ^ 1262902219 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 177947594) {
            var19 = 799987900 ^ var19;
            AutoAuthenticate var2 = this;
            long var6 = var2.f1431;
            long var4 = System.currentTimeMillis();
            long var32;
            int var8 = (var32 = var6 - var4) == 0L ? 0 : (var32 < 0L ? -1 : 1);
            if (var8 >= (1862119621 ^ var19)) {
                var19 = m1219(var19, 289826061);
            } else {
                label74: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2012055083) {
                        var19 = 180295936 ^ var19;
                        AutoAuthenticate var9 = this;
                        String var10 = var9.f1433;
                        if (var10 == null) {
                            var19 = 469335053 ^ var19;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 571821611) {
                            break label74;
                        }

                        var19 = 65129699 ^ var19;
                        AutoAuthenticate var11 = this;
                        Animation var12 = var11.f1429;
                        Direction var3 = Direction.BACKWARDS;
                        Animation var13 = var12.setDirection(var3);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1025190195) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -35738045) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (900623605 ^ var19)) {
                                    int var28 = 1025118836 ^ var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1025190195
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1293650383 ^ var19)) {
                                        var28 = 1750638284 ^ var19;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var19 = 981699153 ^ var19;
                        AutoAuthenticate var14 = this;
                        String var15 = var14.f1433;
                        ChatUtil.send(var15);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -385385542) {
                            var19 = 1099622390 ^ var19;
                            AutoAuthenticate var16 = this;
                            var16.m1211();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -447724536) {
                                var19 = 1662115145 ^ var19;
                                return;
                            }
                            break label74;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2012055083) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (995311132 ^ var19)) {
                            int var26 = 841931646 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -385385542
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1292193175 ^ var19)) {
                                var26 = 612636061 ^ var19;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 571821611) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1321776778 ^ var19)) {
                        int var30 = 115022082 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -447724536
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1422386475 ^ var19)) {
                            var30 = 1011242557 ^ var19;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 177947594) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (6482196 ^ var19));

            int var10000 = 690856593 ^ var19;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void onChatReceivedEvent(ChatReceivedEvent par0) {
        int var56;
        label188: {
            label170: {
                label169: {
                    label168: {
                        var56 = 560302094 ^ 774385759 ^ 1445342257;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -883121406) {
                            var56 = 2124515115 ^ var56;
                            ChatReceivedEvent var2 = par0;
                            IChatComponent var7 = var2.message;
                            String var8 = var7.getUnformattedText();
                            String var4 = var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1045469785) {
                                break label168;
                            }

                            var56 = 2002533266 ^ var56;
                            AutoAuthenticate var9 = this;
                            StringSetting var10 = var9.f1428;
                            String var11 = var10.getString();
                            String var5 = var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -2068756790) {
                                break label169;
                            }

                            var56 = 2057150205 ^ var56;
                            AutoAuthenticate var12 = this;
                            String var3 = var4;
                            int var13 = var12.m1209(var3);
                            int var6 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1348317473) {
                                break label170;
                            }

                            var56 = 376312490 ^ var56;
                            int var14 = var6;
                            if (var14 <= (1013294222 ^ var56)) {
                                var56 = m1219(var56, 1594214516);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -483580815) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -483580815) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != (614213621 ^ var56));

                                int var65 = 478786563 ^ var56;
                                throw new RuntimeException("double");
                            }

                            var56 = 511332288 ^ var56;
                            String var15 = var4;
                            String var21 = jclluyjkjx(m1213(), m1212(), var56);
                            byte var16 = (byte)((var15.contains(var21)) ? 1 : 0);
                            if (var16 != (572517198 ^ var56)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 285170289) {
                                    var56 = 420975006 ^ var56;
                                    AutoAuthenticate var17 = this;
                                    StringBuilder var22 = new StringBuilder();
                                    String var31 = jclluyjkjx(m1215(), m1212(), var56);
                                    StringBuilder var23 = var22.append(var31);
                                    StringBuilder var32 = new StringBuilder();
                                    String var43 = var5;
                                    StringBuilder var33 = var32.append(var43);
                                    String var44 = jclluyjkjx(m1216(), m1212(), var56);
                                    StringBuilder var34 = var33.append(var44);
                                    String var35 = var34.toString();
                                    int var45 = var6;
                                    String var36 = StringUtils.repeat(var35, var45);
                                    StringBuilder var24 = var23.append(var36);
                                    String var25 = var24.toString();
                                    var17.m1210(var25);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -666642815) {
                                        break label188;
                                    }

                                    label140:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var56)) {
                                            case 39868155:
                                                var56 ^= 719805848;
                                            case 1329154397:
                                                break label140;
                                            case 1437891610:
                                                break;
                                            case 2123852350:
                                            default:
                                                break label188;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var56) != 46091764) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var52) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var56)) {
                                            case -1887880640:
                                                var56 = m1219(var56, 111839462);
                                                break;
                                            case 2010462216:
                                                var56 = 431949999 ^ var56;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -1171423888) {
                                        var56 = m1219(var56, 1948631892);
                                        return;
                                    }
                                    break label168;
                                }
                            } else {
                                label159:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var56)) {
                                        case 35517944:
                                            var56 ^= 1966679482;
                                            break label159;
                                        case 468137393:
                                        default:
                                            break label170;
                                        case 805854585:
                                            break;
                                        case 1350303225:
                                            break label159;
                                    }
                                }

                                String var18 = var4;
                                String var26 = jclluyjkjx(m1214(), m1212(), var56);
                                byte var19 = (byte)((var18.contains(var26)) ? 1 : 0);
                                if (var19 == (1462161140 ^ var56)) {
                                    var56 = 877044238 ^ var56;
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -1187612766) {
                                    var56 = 808473652 ^ var56;
                                    AutoAuthenticate var20 = this;
                                    StringBuilder var27 = new StringBuilder();
                                    String var37 = jclluyjkjx(m1217(), m1212(), var56);
                                    StringBuilder var28 = var27.append(var37);
                                    StringBuilder var38 = new StringBuilder();
                                    String var46 = var5;
                                    StringBuilder var39 = var38.append(var46);
                                    String var47 = jclluyjkjx(m1218(), m1212(), var56);
                                    StringBuilder var40 = var39.append(var47);
                                    String var41 = var40.toString();
                                    int var48 = var6;
                                    String var42 = StringUtils.repeat(var41, var48);
                                    StringBuilder var29 = var28.append(var42);
                                    String var30 = var29.toString();
                                    var20.m1210(var30);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 951375363) {
                                        var56 = 74905146 ^ var56;
                                        return;
                                    }
                                    break label169;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -883121406) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (927277027 ^ var56)) {
                                int var61 = 1088468685 ^ var56;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -1187612766
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1996643763 ^ var56)) {
                                    var61 = 3980686 ^ var56;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 285170289
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1788279146 ^ var56)) {
                                        var61 = 1201885022 ^ var56;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 2010462216
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (798284688 ^ var56)) {
                                            var61 = 351878834 ^ var56;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -1171423888) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (699552242 ^ var56)) {
                            int var70 = 1972343980 ^ var56;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 1045469785
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1340768707 ^ var56)) {
                                var70 = 1995607349 ^ var56;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 951375363) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (617380081 ^ var56)) {
                        int var67 = 296752256 ^ var56;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 453208019
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1020799288 ^ var56)) {
                            var67 = 943316316 ^ var56;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -2068756790
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1491621490 ^ var56)) {
                                var67 = 1871107811 ^ var56;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1348317473) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != (739147049 ^ var56));

            int var66 = 1119484354 ^ var56;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -666642815) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != (419731452 ^ var56));

        int var10000 = 1760005367 ^ var56;
        throw new IllegalAccessException("double");
    }


    public void onRender2DEvent(LockedResolution par0) {
        int var155;
        label409: {
            label408: {
                label464: {
                    label406: {
                        label405: {
                            label465: {
                                label424: {
                                    var155 = 561257477 ^ 562329704 ^ 1445342257;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1229831454) {
                                        label415: {
                                            var155 = 940950920 ^ var155;
                                            AutoAuthenticate var2 = this;
                                            long var22 = var2.f1431;
                                            long var4 = System.currentTimeMillis();
                                            long var202;
                                            int var24 = (var202 = var22 - var4) == 0L ? 0 : (var202 < 0L ? -1 : 1);
                                            if (var24 > (1858309588 ^ var155)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1981574819) {
                                                    break label409;
                                                }

                                                var155 ^= 214678171;
                                                AutoAuthenticate var25 = this;
                                                String var26 = var25.f1433;
                                                if (var26 != null) {
                                                    var155 = m1219(var155, 959614875);
                                                    break label415;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 272743035) {
                                                    break label424;
                                                }

                                                var155 ^= 799708978;
                                            } else {
                                                label398:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var155)) {
                                                        case 110791689:
                                                            var155 ^= 593571241;
                                                            break label398;
                                                        case 121082194:
                                                            break;
                                                        case 1171141872:
                                                        default:
                                                            break label424;
                                                        case 2024511771:
                                                            break label398;
                                                    }
                                                }
                                            }

                                            AutoAuthenticate var27 = this;
                                            Animation var28 = var27.f1429;
                                            byte var29 = (byte)((var28.isDone()) ? 1 : 0);
                                            if (var29 != (1302503549 ^ var155)) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var155)) {
                                                        case 107699024:
                                                            var155 = 1482095803 ^ var155;
                                                            return;
                                                        case 166488537:
                                                        default:
                                                            break label465;
                                                        case 1655836072:
                                                            break;
                                                        case 2028693457:
                                                            return;
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1830093802) {
                                                break label405;
                                            }

                                            var155 ^= 379066537;
                                        }

                                        AutoAuthenticate var30 = this;
                                        HUDMod var31 = var30.f1434;
                                        if (var31 == null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -640301406) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -640301406) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (316284239 ^ var155)
                                                );

                                                int var196 = 1040723164 ^ var155;
                                                throw new RuntimeException("double");
                                            }

                                            var155 = 1259140832 ^ var155;
                                            AutoAuthenticate var32 = this;
                                            Client var3 = Client.INSTANCE;
                                            ModuleManager var88 = var3.getModuleCollection();
                                            Class<HUDMod> var111 = HUDMod.class;
                                            Module var89 = var88.getModule(var111);
                                            HUDMod var90 = (HUDMod)var89;
                                            var32.f1434 = var90;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -2119011936) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -2119011936) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (1934438227 ^ var155)
                                                );

                                                int var195 = 1585498722 ^ var155;
                                                throw new RuntimeException("double");
                                            }

                                            var155 = 1710414668 ^ var155;
                                        } else {
                                            label379:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var155)) {
                                                    case 12688672:
                                                        var155 ^= 788409772;
                                                    case 217171416:
                                                        break label379;
                                                    case 654836833:
                                                    default:
                                                        break label406;
                                                    case 1152482919:
                                                }
                                            }
                                        }

                                        Minecraft var112 = mc;
                                        ScaledResolution var33 = new ScaledResolution(var112);
                                        ScaledResolution var11 = var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1373328445) {
                                            break label465;
                                        }

                                        var155 = 1816281375 ^ var155;
                                        float var34 = 120.0F;
                                        float var12 = var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -868834504) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -868834504) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (1420393390 ^ var155));

                                            int var194 = 1132179143 ^ var155;
                                            throw new IllegalAccessException("double");
                                        }

                                        var155 = 1757596391 ^ var155;
                                        float var35 = 5.0F;
                                        float var13 = var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1977551869) {
                                            break label464;
                                        }

                                        var155 ^= 45510178;
                                        float var36 = var12;
                                        float var91 = 2.0F;
                                        float var37 = var36 / var91;
                                        float var14 = var37;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1617722093) {
                                            break label464;
                                        }

                                        var155 = 744239298 ^ var155;
                                        AutoAuthenticate var38 = this;
                                        long var39 = var38.f1431;
                                        long var113 = 0L;
                                        long var203;
                                        int var41 = (var203 = var39 - var113) == 0L ? 0 : (var203 < 0L ? -1 : 1);
                                        float var87;
                                        if (var41 == (1605255264 ^ var155)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -42859774) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -42859774) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (1645975098 ^ var155)
                                                );

                                                int var174 = 1020384194 ^ var155;
                                                throw new IllegalAccessException("double");
                                            }

                                            var155 = 821190025 ^ var155;
                                            var87 = 1.0F;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 2061561675) {
                                                break label465;
                                            }

                                            var155 = m1219(var155, 2026091001);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var155) != 231033536) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var154) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var155)) {
                                                    case -1124245376:
                                                        var155 = 697144950 ^ var155;
                                                        break;
                                                    case 1744213768:
                                                        var155 = m1219(var155, 854386823);
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -258878671) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -258878671) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var155)
                                                            != (819816731 ^ var155)
                                                    );

                                                    int var173 = 973144715 ^ var155;
                                                    throw new RuntimeException("double");
                                                }

                                                var155 = 1584833530 ^ var155;
                                            }
                                        } else {
                                            var155 = m1219(var155, 1356856521);
                                            long var82 = System.currentTimeMillis();
                                            AutoAuthenticate var122 = this;
                                            long var123 = var122.f1432;
                                            long var84 = var82 - var123;
                                            float var86 = (float)var84;
                                            AutoAuthenticate var105 = this;
                                            long var106 = var105.f1431;
                                            AutoAuthenticate var6 = this;
                                            long var125 = var6.f1432;
                                            long var108 = var106 - var125;
                                            float var110 = (float)var108;
                                            var87 = var86 / var110;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 2072896840) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 2072896840) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (571123649 ^ var155)
                                                );

                                                int var190 = 481335304 ^ var155;
                                                throw new IOException("double");
                                            }

                                            var155 = 1863656757 ^ var155;
                                        }

                                        float var15 = var87;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 52743395) {
                                            break label406;
                                        }

                                        var155 = 2019059943 ^ var155;
                                        AutoAuthenticate var42 = this;
                                        Animation var43 = var42.f1429;
                                        Double var44 = var43.getOutput();
                                        float var45 = var44.floatValue();
                                        float var16 = var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1041789992) {
                                            break label408;
                                        }

                                        var155 = 2070995613 ^ var155;
                                        ScaledResolution var46 = var11;
                                        int var47 = var46.getScaledWidth();
                                        float var48 = var47;
                                        float var92 = 2.0F;
                                        float var49 = var48 / var92;
                                        float var93 = var16;
                                        float var50 = var49 / var93;
                                        float var94 = var14;
                                        float var51 = var50 - var94;
                                        float var17 = var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 442539827) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 442539827) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (977063297 ^ var155));

                                            int var185 = 1401924410 ^ var155;
                                            throw new RuntimeException("double");
                                        }

                                        var155 = 1214353358 ^ var155;
                                        ScaledResolution var52 = var11;
                                        int var53 = var52.getScaledHeight();
                                        float var54 = var53;
                                        float var95 = 2.0F;
                                        float var55 = var54 / var95;
                                        float var96 = 30.0F;
                                        float var56 = var55 + var96;
                                        float var18 = var56;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1500307777) {
                                            break label409;
                                        }

                                        var155 = 759663375 ^ var155;
                                        ScaledResolution var57 = var11;
                                        int var58 = var57.getScaledHeight();
                                        float var59 = var58;
                                        float var97 = 2.0F;
                                        float var60 = var59 / var97;
                                        float var98 = 30.0F;
                                        float var61 = var60 + var98;
                                        float var99 = var16;
                                        float var62 = var61 / var99;
                                        float var100 = var13;
                                        float var63 = var62 + var100;
                                        float var19 = var63;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 860928312) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 860928312) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (1521817120 ^ var155));

                                            int var182 = 1841806051 ^ var155;
                                            throw new IOException("double");
                                        }

                                        var155 = 951176608 ^ var155;
                                        ScaledResolution var64 = var11;
                                        int var65 = var64.getScaledWidth();
                                        float var66 = var65;
                                        float var101 = 2.0F;
                                        float var67 = var66 / var101;
                                        float var20 = var67;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -153168839) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -153168839) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (2090499287 ^ var155));

                                            int var181 = 1164477947 ^ var155;
                                            throw new IOException("double");
                                        }

                                        var155 = 674365470 ^ var155;
                                        float var68 = var18;
                                        float var102 = var16;
                                        float var69 = var68 / var102;
                                        float var149 = var69;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1219570488) {
                                            break label405;
                                        }

                                        var155 = 1225398819 ^ var155;
                                        float var70 = var20;
                                        float var103 = var16;
                                        float var71 = var70 / var103;
                                        float var150 = var71;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -14809646) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -14809646) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (103511513 ^ var155));

                                            int var180 = 442424933 ^ var155;
                                            throw new IOException("double");
                                        }

                                        var155 = 1571599263 ^ var155;
                                        GlStateManager.pushMatrix();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 310090024) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 310090024) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (384269884 ^ var155));

                                            int var179 = 1884897817 ^ var155;
                                            throw new IOException("double");
                                        }

                                        var155 = 361276709 ^ var155;
                                        float var72 = var16;
                                        float var104 = var16;
                                        float var115 = var16;
                                        GlStateManager.scale(var72, var104, var115);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1103187968) {
                                            var155 = 1939701158 ^ var155;
                                            Pair var73 = HUDMod.getClientColors();
                                            Object var74 = var73.getFirst();
                                            Color var75 = (Color)var74;
                                            Color var21 = var75;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 584408371) {
                                                break label408;
                                            }

                                            var155 = 528859421 ^ var155;
                                            float var76 = var17;
                                            double var77 = var76;
                                            float var116 = var149;
                                            double var117 = var116;
                                            float var7 = var150;
                                            float var8 = var14;
                                            float var127 = var7 + var8;
                                            double var128 = var127;
                                            float var9 = var19;
                                            double var138 = var9;
                                            Color var10 = var21;
                                            Color var144 = var10.darker();
                                            Color var145 = var144.darker();
                                            int var146 = var145.getRGB();
                                            Gui.drawRect(var77, var117, var128, var138, var146);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -553953829) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -553953829) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (1566174176 ^ var155)
                                                );

                                                int var178 = 1493971419 ^ var155;
                                                throw new IllegalAccessException("double");
                                            }

                                            var155 = 2089862649 ^ var155;
                                            float var79 = var17;
                                            double var80 = var79;
                                            float var119 = var149;
                                            double var120 = var119;
                                            float var130 = var150;
                                            float var135 = var14;
                                            float var131 = var130 - var135;
                                            float var136 = var12;
                                            float var140 = var15;
                                            float var137 = var136 * var140;
                                            float var132 = var131 + var137;
                                            double var133 = var132;
                                            float var141 = var19;
                                            double var142 = var141;
                                            Color var147 = var21;
                                            int var148 = var147.getRGB();
                                            Gui.drawRect(var80, var120, var133, var142, var148);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == 981301776) {
                                                var155 = 1308781048 ^ var155;
                                                GlStateManager.popMatrix();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1248736722) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1248736722) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var155)
                                                            != (1465311216 ^ var155)
                                                    );

                                                    int var177 = 2044585623 ^ var155;
                                                    throw new IOException("double");
                                                }

                                                var155 = 1555667580 ^ var155;
                                                return;
                                            }
                                            break label464;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1103187968) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1987675354 ^ var155)) {
                                            int var175 = 1185871893 ^ var155;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1229831454
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (762866884 ^ var155)) {
                                                var175 = 2031568284 ^ var155;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 272743035) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (117925975 ^ var155));

                                int var10000 = 1507457395 ^ var155;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1124245376) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (604919138 ^ var155)) {
                                    int var199 = 1801939971 ^ var155;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == 2061561675
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (2047944073 ^ var155)) {
                                        var199 = 1281040443 ^ var155;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1373328445
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1879687920 ^ var155)) {
                                            var199 = 1580594313 ^ var155;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1830093802) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (593627337 ^ var155)) {
                                int var197 = 160126419 ^ var155;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1219570488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (31001996 ^ var155)) {
                                    var197 = 1869995060 ^ var155;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 52743395) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != (646729810 ^ var155));

                    int var189 = 633122539 ^ var155;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1617722093) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (244271936 ^ var155)) {
                        int var191 = 463231399 ^ var155;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1977551869
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (170530560 ^ var155)) {
                            var191 = 1926884249 ^ var155;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == 981301776
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1196216825 ^ var155)) {
                                var191 = 631077541 ^ var155;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != -1041789992) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1518486909 ^ var155)) {
                    int var186 = 1508601200 ^ var155;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == -1348278736
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1017594433 ^ var155)) {
                        var186 = 285360569 ^ var155;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == 584408371
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1518486800 ^ var155)) {
                            var186 = 631516778 ^ var155;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) != 1500307777) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (1395649633 ^ var155)) {
                int var183 = 934628403 ^ var155;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == 1981574819
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var155) == (2111966848 ^ var155)) {
                    var183 = 1157430747 ^ var155;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var5 = 2123284787 ^ 1918542470 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -678265822) {
            var5 ^= 364400982;
            AutoAuthenticate var2 = this;
            var2.m1211();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2052126354) {
                var5 = 967698707 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1220559349) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (436192809 ^ var5)) {
                int var10000 = 1060774952 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2052126354
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1526796340 ^ var5)) {
                    var10000 = 1528857576 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -678265822
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (919168618 ^ var5)) {
                        var10000 = 173925501 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var5 = 1044394459 ^ 1773608787 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 243799496) {
            var5 = 930355239 ^ var5;
            AutoAuthenticate var1 = this;
            var1.m1211();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1255615247) {
                var5 = 488986632 ^ var5;
                AutoAuthenticate var2 = this;
                var2.onEnable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1543640241) {
                    var5 = 487942682 ^ var5;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1543640241) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1814527504 ^ var5)) {
                            int var10 = 449514219 ^ var5;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1263975327
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1998437395 ^ var5)) {
                                var10 = 566715062 ^ var5;
                                throw new IOException();
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1255615247) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (184476271 ^ var5));

                int var9 = 1093258180 ^ var5;
                throw new RuntimeException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 243799496) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (149126724 ^ var5));

            int var10000 = 118330245 ^ var5;
            throw new IllegalAccessException("double");
        }
    }

    private int m1209(String par0) {
        int var29 = 1936586156 ^ 656092578 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 310878712) {
            var29 = 696977950 ^ var29;
            byte var2 = (byte)(735837729 ^ var29);
            int var5 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1591734537) {
                label178: {
                    var29 = 795715213 ^ var29;
                    String var10 = par0;
                    String var11 = var10.toLowerCase();
                    String var26 = var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 632472928) {
                        var29 ^= 54515661;
                        AutoAuthenticate var12 = this;
                        String[] var13 = var12.f1430;
                        String[] var6 = var13;
                        String[] var14 = var6;
                        int var15 = var14.length;
                        int var7 = var15;
                        byte var16 = (byte)(126455649 ^ var29);
                        int var8 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1011645192) {
                            break label178;
                        }

                        var29 ^= 301238315;

                        label155:
                        while (true) {
                            int var17 = var8;
                            int var3 = var7;
                            if (var17 >= var3) {
                                var29 = m1219(var29, 1493360122);
                                return var5;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1276626352) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1276626352) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (747071590 ^ var29));

                                int var45 = 1164755136 ^ var29;
                                throw new RuntimeException("double");
                            }

                            var29 = 671320392 ^ var29;
                            String[] var18 = var6;
                            int var23 = var8;
                            String var19 = var18[var23];
                            String var9 = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -202084335) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -202084335) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1252141034 ^ var29));

                                int var44 = 430586815 ^ var29;
                                throw new IOException("double");
                            }

                            var29 = 1653390761 ^ var29;
                            int var20 = var5;
                            String var24 = var26;
                            String var4 = var9;
                            int var25 = StringUtils.countMatches(var24, var4);
                            int var21 = var20 + var25;
                            var5 = var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -409887398) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -409887398) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (122825925 ^ var29));

                                int var43 = 1316040358 ^ var29;
                                throw new IllegalAccessException("double");
                            }

                            var29 = 98403458 ^ var29;
                            var8 += 1496299304 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -914507446) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -914507446) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1781656993 ^ var29));

                                int var42 = 1964687448 ^ var29;
                                throw new RuntimeException("double");
                            }

                            label137:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                    case 214707184:
                                        var29 ^= 1245706614;
                                        break label137;
                                    case 1500371806:
                                    default:
                                        break label155;
                                    case 1815532820:
                                        break;
                                    case 2086508951:
                                        break label137;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 82805960) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var30) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                    case -1736281352:
                                        var29 ^= 1977154101;
                                        break;
                                    case 978022433:
                                        var29 ^= 1099029102;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 910533459) {
                                    break;
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                        case 119847749:
                                            var29 ^= 1890956064;
                                        case 175507248:
                                            continue label155;
                                        case 312882303:
                                            break;
                                        case 1658569174:
                                        default:
                                            break label178;
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 910533459) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1945744667 ^ var29)) {
                            int var39 = 574959739 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 632472928
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (42753837 ^ var29)) {
                                var39 = 910732069 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 2080298370
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1164406245 ^ var29)) {
                                    var39 = 1035774582 ^ var29;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1011645192) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (532329338 ^ var29));

                int var46 = 1360716439 ^ var29;
                throw new IOException("double");
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1591734537) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1262677132 ^ var29)) {
                        int var36 = 318380527 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 978022433
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1512417611 ^ var29)) {
                            var36 = 641957982 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1736281352
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (764960151 ^ var29)) {
                                var36 = 1616355391 ^ var29;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 310878712) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (589719854 ^ var29));

            int var10000 = 952240225 ^ var29;
            throw new RuntimeException("double");
        }
    }

    private void m1210(String par0) {
        int var27 = 1949404090 ^ 1538402108 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -852752965) {
            var27 = 307655569 ^ var27;
            long var2 = System.currentTimeMillis();
            long var6 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1604294963) {
                var27 ^= 1598663193;
                AutoAuthenticate var8 = this;
                Animation var9 = var8.f1429;
                Direction var4 = Direction.FORWARDS;
                Animation var10 = var9.setDirection(var4);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1512912391) {
                    var27 ^= 763437361;
                    AutoAuthenticate var11 = this;
                    long var14 = var6;
                    var11.f1432 = var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -908345232) {
                        var27 ^= 5433774;
                        AutoAuthenticate var12 = this;
                        long var16 = var6;
                        AutoAuthenticate var5 = this;
                        NumberSetting var22 = var5.f1427;
                        Double var23 = var22.getValue();
                        long var24 = var23.longValue();
                        long var18 = var16 + var24;
                        var12.f1431 = var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -884175616) {
                            var27 ^= 733833310;
                            AutoAuthenticate var13 = this;
                            String var20 = par0;
                            String var21 = var20.trim();
                            var13.f1433 = var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1767387151) {
                                var27 = 1305153273 ^ var27;
                                return;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1604294963) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1049477678 ^ var27)) {
                    int var30 = 540619265 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -884175616
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1543468078 ^ var27)) {
                        var30 = 656067397 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -908345232
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (859088682 ^ var27)) {
                            var30 = 1939770353 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1512912391
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (663354559 ^ var27)) {
                                var30 = 1710522394 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1767387151
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1703551149 ^ var27)) {
                                    var30 = 1711041377 ^ var27;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -852752965) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1004787559 ^ var27));

            int var10000 = 948642781 ^ var27;
            throw new RuntimeException("double");
        }
    }

    private void m1211() {
        int var13 = 1649786300 ^ 468587679 ^ 1445342257;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 2095851665) {
            var13 ^= 1020310776;
            AutoAuthenticate var1 = this;
            Animation var5 = var1.f1429;
            Direction var2 = Direction.BACKWARDS;
            Animation var6 = var5.setDirection(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1704358064) {
                var13 ^= 1855726038;
                AutoAuthenticate var7 = this;
                AutoAuthenticate var9 = this;
                long var3 = 0L;
                var9.f1431 = var3;
                var7.f1432 = var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -293043741) {
                    var13 ^= 1136668468;
                    AutoAuthenticate var8 = this;
                    Object var10 = null;
                    var8.f1433 = (String)var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -259393471) {
                        var13 = 1520966433 ^ var13;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 633938251) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (958140018 ^ var13)) {
                int var10000 = 860968356 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1704358064
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1169423143 ^ var13)) {
                    var10000 = 1167150999 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -293043741
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1170599379 ^ var13)) {
                        var10000 = 125761040 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -259393471
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (422107564 ^ var13)) {
                            var10000 = 696913166 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 2095851665
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1546361962 ^ var13)) {
                                var10000 = 620021448 ^ var13;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1437[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1437[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(7491609113123932191L).nextInt();
        f1435 = -1499246402 ^ var3;
    }

    public static String jclluyjkjx(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1212() {
        return new byte[]{
            25,
            76,
            37,
            126,
            92,
            47,
            4,
            9,
            69,
            85,
            89,
            121,
            46,
            92,
            54,
            52,
            110,
            75,
            55,
            121,
            38,
            62,
            14,
            110,
            29,
            122,
            42,
            8,
            78,
            114,
            95,
            10,
            106,
            97,
            109,
            118,
            89,
            115,
            14,
            44,
            93,
            53,
            105,
            43,
            75,
            56,
            30,
            102,
            93,
            19,
            50,
            72,
            118,
            109,
            7,
            11,
            90,
            104,
            60,
            3,
            67,
            24,
            75,
            4,
            86,
            64,
            59,
            95,
            4,
            75,
            79,
            5,
            105,
            15,
            48,
            96,
            98,
            22,
            118,
            24,
            27,
            29,
            52,
            25,
            14,
            101,
            78,
            126,
            30,
            78
        };
    }

    private static byte[] m1213() {
        return new byte[]{-46, -124, 23, 100, 109, 106, 53, 85, 125, 7, 110, 34, 27, 30, 1, 113, 87, 22, 2, 60, 20, 43};
    }

    private static byte[] m1214() {
        return new byte[]{-42, -121, 19, 99, 109, 117, 53, 87, 113, 2, 104, 36, 24, 0, 7, 34};
    }

    private static byte[] m1215() {
        return new byte[]{
            -34, -118, 21, 101, 109, 108, 48, 91, 119, 11, 96, 32, 26, 30, 7, 116, 89, 28, 14, 50, 22, 42
        };
    }

    private static byte[] m1216() {
        return new byte[]{-34, -118, 21, 106};
    }

    private static byte[] m1217() {
        return new byte[]{-42, -124, 23, 104, 105, 112, 48, 80, 112, 4, 104, 39, 28, 11, 3, 39};
    }

    private static byte[] m1218() {
        return new byte[]{-42, -124, 23, 103};
    }

    private static int m1219(int par0, int par1) {
        return par0 ^ par1;
    }
}
