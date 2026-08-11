package dev.tenacity.utils.client;

import dev.tenacity.utils.client.TenacityViaAPI;
import dev.tenacity.utils.misc.AsyncTask;
import de.florianmichael.vialoadingbase.util.JLoggerToLog4j;
import dev.tenacity.utils.client.TenacityViaManager;
import com.viaversion.viaversion.api.ViaAPI;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.configuration.ConfigurationProvider;
import com.viaversion.viaversion.api.configuration.ViaVersionConfig;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.kyori.adventure.text.TextComponent;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import io.netty.channel.EventLoop;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ScheduledFuture;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityViaPlatform implements ViaPlatform<UUID> {
    private final Logger f367;
    private final TenacityViaConfig f368;
    private final File f369;
    private final ViaAPI<UUID> f370;
    private static int f371;
    private transient int f372;
    private static byte[] f373 = m261();
    private static String[] f374 = new String[15];

    public TenacityViaPlatform(File par0) {
        super();
        int var25 = 227692516 ^ 373343242;
        
        
        var25 = m265(var25, 350957567);
        var25 = 1019377156 ^ 1552526612 ^ Integer.parseInt("1869774593");
        this.f372 = 582452312 ^ f371;
        var25 = m265(var25, 1816704480);
        var25 = 1445395089 ^ var25;
        TenacityViaPlatform var7 = this;
        String var4 = "ViaVersion";
        org.apache.logging.log4j.Logger var19 = LogManager.getLogger(var4);
        JLoggerToLog4j var3 = new JLoggerToLog4j(var19);
        var7.f367 = var3;
        var25 = 1163488618 ^ var25;
        File var8 = par0;
        Path var9 = var8.toPath();
        String var14 = "ViaVersion";
        Path var10 = var9.resolve(var14);
        Path var6 = var10;
        var25 = 308823711 ^ var25;
        TenacityViaPlatform var11 = this;
        Path var20 = var6;
        String var5 = "viaversion.yml";
        Path var21 = var20.resolve(var5);
        File var22 = var21.toFile();
        TenacityViaConfig var15 = new TenacityViaConfig(var22);
        var11.f368 = var15;
        var25 = 1727499656 ^ var25;
        TenacityViaPlatform var12 = this;
        Path var16 = var6;
        File var17 = var16.toFile();
        var12.f369 = var17;
        var25 = 2006472294 ^ var25;
        TenacityViaPlatform var13 = this;
        TenacityViaAPI var18 = new TenacityViaAPI();
        var13.f370 = var18;
        var25 = 268931700 ^ var25;
    }

    public static String legacyToJson(String par0) {
        int var9 = 2122030947 ^ 368288835 ^ 1809792925;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 45622760) {
            var9 = 1521240298 ^ var9;
            GsonComponentSerializer var1 = GsonComponentSerializer.gson();
            LegacyComponentSerializer var2 = LegacyComponentSerializer.legacySection();
            String var3 = par0;
            TextComponent var6 = var2.deserialize(var3);
            Object var4 = var1.serialize(var6);
            return (String)var4;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -673553734) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1889227018 ^ var9)) {
                int var10000 = 389918225 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 45622760
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1546771221 ^ var9)) {
                    var10000 = 213046689 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public Logger getLogger() {
        int var5 = 1967038802 ^ 1385383266 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1982529451) {
            var5 = 1591074073 ^ var5;
            TenacityViaPlatform var1 = this;
            return var1.f367;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1982529451) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1864936004 ^ var5)) {
                int var10000 = 566157444 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2138826911
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1612186804 ^ var5)) {
                    var10000 = 1966376472 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getPlatformName() {
        int var4 = 1453208662 ^ 97169532 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -773718152) {
            var4 = 1444947758 ^ var4;
            return lrgcdjhggv(m262(), var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1625343498) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1101939758 ^ var4)) {
                int var10000 = 1981498904 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -773718152
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (683028229 ^ var4)) {
                    var10000 = 353463105 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public String getPlatformVersion() {
        int var5 = 951224043 ^ 1062089260 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1956673554) {
            var5 = 1761663820 ^ var5;
            byte var1 = (byte)(664065121 ^ var5);
            return String.valueOf(var1);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1956673554) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1767945402 ^ var5)) {
                int var10000 = 1577633967 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1017553521
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1585117332 ^ var5)) {
                    var10000 = 1819781734 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public String getPluginVersion() {
        int var4 = 168858061 ^ 485120911 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -57439174) {
            var4 = 1725754609 ^ var4;
            return lrgcdjhggv(m263(), var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -898307151) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1742176128 ^ var4)) {
                int var10000 = 1517518060 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -57439174
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1567925028 ^ var4)) {
                    var10000 = 969404968 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public AsyncTask runAsync(Runnable par0) {
        int var11 = 769535341 ^ 1994758760 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1835506176) {
            var11 = 1526974945 ^ var11;
            Runnable var3 = par0;
            TenacityViaManager var4 = TenacityViaManager.getInstance();
            ExecutorService var7 = var4.getAsyncExecutor();
            CompletableFuture var5 = CompletableFuture.runAsync(var3, var7);
            Function var8 = par0x -> {
                int var7x = 1079009470 ^ 487602523 ^ 1809792925;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1258605631) {
                    var7x = 1159552391 ^ var7x;
                    Throwable var1 = par0x;
                    byte var2 = var1 instanceof CancellationException;
                    if (var2 == (1937914879 ^ var7x)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1676550149) {
                            var7x ^= 1744589579;
                            Throwable var3x = par0x;
                            var3x.printStackTrace();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1544337504) {
                                var7x = 417920441 ^ var7x;
                                return null;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1544337504) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1341215092 ^ var7x)) {
                                int var11x = 1900189797 ^ var7x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1676550149
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (509594938 ^ var7x)) {
                                    var11x = 1303762512 ^ var7x;
                                    throw new IOException();
                                }
                            }
                        }
                    } else {
                        var7x = m265(var7x, 2132059826);
                        return null;
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1258605631) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != (1244195723 ^ var7x));

                    int var10000x = 1082103377 ^ var7x;
                    throw new IOException("double");
                }
            };
            CompletableFuture var6 = var5.exceptionally(var8);
            return new AsyncTask(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1835506176) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1773525220 ^ var11)) {
                int var10000 = 1605587857 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1250306314
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1439638362 ^ var11)) {
                    var10000 = 770644374 ^ var11;
                    throw new RuntimeException();
                }
            }
        }
    }

    public AsyncTask runSync(Runnable par0) {
        int var12 = 478345412 ^ 1063831150 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1410607995) {
            var12 = 413384267 ^ var12;
            TenacityViaManager var3 = TenacityViaManager.getInstance();
            EventLoop var5 = var3.getEventLoop();
            Runnable var4 = par0;
            Future var6 = var5.submit(var4);
            TenacityViaPlatform var8 = this;
            GenericFutureListener var9 = var8.m255();
            Future var7 = var6.addListener(var9);
            return new AsyncTask(var7);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1861625565) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (576907707 ^ var12)) {
                int var10000 = 1272410976 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1410607995
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1333646552 ^ var12)) {
                    var10000 = 1694698300 ^ var12;
                    throw new RuntimeException();
                }
            }
        }
    }

    public PlatformTask runSync(Runnable par0, long par1) {
        int var23 = 1455509118 ^ 187893538 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1529375544) {
            var23 = 568608763 ^ var23;
            TenacityViaManager var5 = TenacityViaManager.getInstance();
            EventLoop var10 = var5.getEventLoop();
            TenacityViaPlatform var6 = this;
            Runnable var7 = par0;
            Callable var13 = () -> {
                int var7x = 1769415062 ^ 348908347 ^ 1231600581;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1499231423) {
                    var7x = 968399316 ^ var7x;
                    TenacityViaPlatform var2 = this;
                    Runnable var3 = var7;
                    return var2.runSync(var3);
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1499231423) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1033357455 ^ var7x)) {
                        int var10000x = 1497196543 ^ var7x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1801930208
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (622706920 ^ var7x)) {
                            var10000x = 1320245059 ^ var7x;
                            throw new RuntimeException();
                        }
                    }
                }
            };
            long var16 = par1;
            long var8 = 50L;
            long var18 = var16 * var8;
            TimeUnit var20 = TimeUnit.MILLISECONDS;
            ScheduledFuture var11 = var10.schedule(var13, var18, var20);
            TenacityViaPlatform var14 = this;
            GenericFutureListener var15 = var14.m255();
            Future var12 = var11.addListener(var15);
            return new AsyncTask(var12);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1529375544) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1484909983 ^ var23)) {
                int var10000 = 1791873295 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1409963247
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2041687333 ^ var23)) {
                    var10000 = 1399376086 ^ var23;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public PlatformTask runRepeatingSync(Runnable par0, long par1) {
        int var25 = 984942020 ^ 820718061 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 431275874) {
            var25 = 444567329 ^ var25;
            TenacityViaManager var5 = TenacityViaManager.getInstance();
            EventLoop var12 = var5.getEventLoop();
            TenacityViaPlatform var6 = this;
            Runnable var7 = par0;
            Runnable var15 = () -> {
                int var7x = 251332889 ^ 385937676 ^ 1231600581;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -2070274430) {
                    var7x = 529776300 ^ var7x;
                    TenacityViaPlatform var2 = this;
                    Runnable var3 = var7;
                    AsyncTask var4 = var2.runSync(var3);
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -2070274430) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (652194394 ^ var7x)) {
                            int var10000x = 192011811 ^ var7x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 2013785058
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1640275631 ^ var7x)) {
                                var10000x = 1773352890 ^ var7x;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            };
            long var18 = 0L;
            long var8 = par1;
            long var10 = 50L;
            long var20 = var8 * var10;
            TimeUnit var22 = TimeUnit.MILLISECONDS;
            ScheduledFuture var13 = var12.scheduleAtFixedRate(var15, var18, var20, var22);
            TenacityViaPlatform var16 = this;
            GenericFutureListener var17 = var16.m255();
            Future var14 = var13.addListener(var17);
            return new AsyncTask(var14);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -901200278) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1658535991 ^ var25)) {
                int var10000 = 1796477769 ^ var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 431275874
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1873843659 ^ var25)) {
                    var10000 = 914349961 ^ var25;
                    throw new RuntimeException();
                }
            }
        }
    }

    private <T extends Future<?>> GenericFutureListener<T> m255() {
        int var4 = 1191594574 ^ 1501972305 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1085950254) {
            var4 = 1762656810 ^ var4;
            return par0 -> {
                int var9 = 1818056757 ^ 757059476 ^ 1809792925;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1424835041) {
                    var9 ^= 1690095646;
                    Future var1 = par0;
                    byte var2 = var1.isCancelled();
                    if (var2 == (1310816290 ^ var9)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1896595730) {
                            var9 ^= 374835055;
                            Future var3 = par0;
                            Throwable var4x = var3.cause();
                            if (var4x != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1011352982) {
                                    var9 ^= 471523587;
                                    Future var5x = par0;
                                    Throwable var6x = var5x.cause();
                                    var6x.printStackTrace();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 593556082) {
                                        var9 = 2044472051 ^ var9;
                                        return;
                                    }
                                }
                            } else {
                                label55:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                        case 191289043:
                                            var9 = 1707527152 ^ var9;
                                            return;
                                        case 719474575:
                                        default:
                                            break label55;
                                        case 1143532241:
                                            break;
                                        case 1264253522:
                                            return;
                                    }
                                }
                            }
                        }
                    } else {
                        label65:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                case 123770592:
                                    var9 = 1938902175 ^ var9;
                                    return;
                                case 1218034905:
                                default:
                                    break label65;
                                case 1268473465:
                                    return;
                                case 1896163571:
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -310270487) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (711930854 ^ var9)) {
                        int var10000x = 772019410 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 593556082
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (137515779 ^ var9)) {
                            var10000x = 1987444776 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1896595730
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (723582806 ^ var9)) {
                                var10000x = 786488184 ^ var9;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1011352982
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (657483914 ^ var9)) {
                                    var10000x = 888028807 ^ var9;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1424835041
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (357033279 ^ var9)) {
                                        var10000x = 689110130 ^ var9;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }
            };
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -138041471) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1770744497 ^ var4)) {
                int var10000 = 1107080413 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1085950254
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1116329336 ^ var4)) {
                    var10000 = 1772100740 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ViaCommandSender[] getOnlinePlayers() {
        int var5 = 972998243 ^ 47184543 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1832109621) {
            var5 = 232825958 ^ var5;
            short var1 = (short)(2142840422 ^ var5);
            return new ViaCommandSender[var1];
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -37152005) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (931260907 ^ var5)) {
                int var10000 = 827497559 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1832109621
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2114563328 ^ var5)) {
                    var10000 = 338875245 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    private ViaCommandSender[] m256() {
        int var5 = 305121554 ^ 1509937872 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 365232184) {
            var5 = 93368399 ^ var5;
            short var1 = (short)(120067441 ^ var5);
            return new ViaCommandSender[var1];
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 365232184) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1388861069 ^ var5)) {
                int var10000 = 319047801 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 960528960
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1417376292 ^ var5)) {
                    var10000 = 685155273 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void sendMessage(UUID par0, String par1) {
        int var5 = 372680971 ^ 2120769480 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 162687025) {
            var5 = 1941548626 ^ var5;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1803609438) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1988763074 ^ var5)) {
                    int var10000 = 375261928 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 162687025
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1543463761 ^ var5)) {
                        var10000 = 267858378 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public boolean kickPlayer(UUID par0, String par1) {
        int var6 = 1943261327 ^ 1437558528 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2023776851) {
            var6 = 235985949 ^ var6;
            return (boolean)((byte)(1627705431 ^ var6));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 136741563) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1876940634 ^ var6)) {
                int var10000 = 2050214843 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2023776851
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1173447541 ^ var6)) {
                    var10000 = 241957426 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isPluginEnabled() {
        int var4 = 515239903 ^ 541423047 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1128198421) {
            var4 = 1408453776 ^ var4;
            return (boolean)((byte)(611020108 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 593193577) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (800151409 ^ var4)) {
                int var10000 = 465815375 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1128198421
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1043931467 ^ var4)) {
                    var10000 = 1155115903 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ViaAPI<UUID> getApi() {
        int var5 = 310201538 ^ 461925605 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 82632466) {
            var5 = 1484794360 ^ var5;
            TenacityViaPlatform var1 = this;
            return var1.f370;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 82632466) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (646993007 ^ var5)) {
                int var10000 = 1039145305 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1058172720
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (220247923 ^ var5)) {
                    var10000 = 516077714 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ViaVersionConfig getConf() {
        int var5 = 1244841514 ^ 461429835 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -959116000) {
            var5 = 1272183745 ^ var5;
            TenacityViaPlatform var1 = this;
            return var1.f368;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -959116000) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (449046952 ^ var5)) {
                int var10000 = 192248311 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1739926742
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2110651374 ^ var5)) {
                    var10000 = 379707653 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ConfigurationProvider getConfigurationProvider() {
        int var5 = 504010552 ^ 536667144 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1156990890) {
            var5 = 1897109875 ^ var5;
            TenacityViaPlatform var1 = this;
            return var1.f368;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1156990890) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (798892186 ^ var5)) {
                int var10000 = 828576836 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -865432527
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (308654818 ^ var5)) {
                    var10000 = 1035506934 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public File getDataFolder() {
        int var5 = 877604381 ^ 370848937 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1508445067) {
            var5 = 631375827 ^ var5;
            TenacityViaPlatform var1 = this;
            return var1.f369;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1962489106) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (850809647 ^ var5)) {
                int var10000 = 494816848 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1508445067
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (33059965 ^ var5)) {
                    var10000 = 754362161 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public void onReload() {
        int var6 = 1019655684 ^ 1770918424 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -520028472) {
            var6 ^= 337668249;
            TenacityViaPlatform var1 = this;
            Logger var3 = var1.f367;
            String var2 = lrgcdjhggv(m264(), var6);
            var3.info(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1073986048) {
                var6 = 870279467 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -520028472) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1561932908 ^ var6)) {
                int var10000 = 1719817629 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -554110119
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (811618231 ^ var6)) {
                    var10000 = 425478468 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1073986048
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1652527178 ^ var6)) {
                        var10000 = 1058004386 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public JsonObject getDump() {
        int var4 = 2109809202 ^ 1509935493 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1790083987) {
            var4 = 516703564 ^ var4;
            return new JsonObject();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1664046605) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1602459203 ^ var4)) {
                int var10000 = 1976928164 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1790083987
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (803029960 ^ var4)) {
                    var10000 = 606129668 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isOldClientsAllowed() {
        int var4 = 975911264 ^ 619647966 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1117484070) {
            var4 = 1380319300 ^ var4;
            return (boolean)((byte)(99258686 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1117484070) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1278158055 ^ var4)) {
                int var10000 = 1028431586 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 794069496
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (930132434 ^ var4)) {
                    var10000 = 979602710 ^ var4;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean hasPlugin(String par0) {
        int var5 = 1483035658 ^ 303954236 ^ 1231600581;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 411088792) {
            var5 = 796972392 ^ var5;
            return (boolean)((byte)(747684763 ^ var5));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1686510809) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (241847484 ^ var5)) {
                int var10000 = 238511900 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 411088792
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (323547241 ^ var5)) {
                    var10000 = 926069081 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f374[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f374[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f374[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f374[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f374[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f374[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f374[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f374[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f374[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f374[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f374[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f374[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f374[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f374[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f374[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(5320445696371280042L).nextInt();
        f371 = 1213429721 ^ var3;
    }

    public static String lrgcdjhggv(byte[] par0, int par1) {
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
            byte[] var28 = f373;
            int var31 = var9;
            byte[] var34 = f373;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m261() {
        return new byte[]{
            116,
            97,
            53,
            44,
            52,
            44,
            4,
            101,
            102,
            57,
            78,
            78,
            59,
            49,
            81,
            20,
            50,
            126,
            58,
            54,
            59,
            56,
            103,
            56,
            51,
            100,
            86,
            104,
            127,
            87,
            14,
            83,
            50,
            31,
            90,
            71,
            22,
            15,
            19,
            47,
            48,
            103,
            73,
            21,
            113,
            27,
            52,
            14,
            15,
            81,
            7,
            2,
            30,
            75,
            111,
            4
        };
    }

    private static byte[] m262() {
        return new byte[]{-69, -84, 2, 76, 13, 117, 61, 51, 80, 69, 127, 63, 12, 87};
    }

    private static byte[] m263() {
        return new byte[]{-77, -88, 4, 44, 1, 49, 48, 98, 86, 46, 120, 77};
    }

    private static byte[] m264() {
        return new byte[]{
            -69,
            -83,
            1,
            72,
            0,
            125,
            54,
            49,
            80,
            94,
            125,
            31,
            9,
            119,
            105,
            85,
            7,
            33,
            11,
            106,
            15,
            100,
            83,
            32,
            1,
            38,
            96,
            56,
            76,
            16,
            60,
            71,
            10,
            95,
            111,
            20,
            39,
            80,
            39,
            114,
            4,
            62,
            123,
            68,
            71,
            79,
            7,
            94,
            61,
            90,
            63,
            16,
            43,
            85,
            94,
            127,
            64,
            60,
            1,
            99,
            6,
            57,
            50,
            48,
            85,
            100,
            124,
            30,
            3,
            35,
            100,
            86,
            3,
            37,
            14,
            101,
            15,
            116,
            85,
            45,
            5,
            61,
            101,
            61,
            77,
            19,
            54,
            17,
            7,
            76,
            107,
            26,
            34,
            20
        };
    }

    private static int m265(int par0, int par1) {
        return par0 ^ par1;
    }
}
