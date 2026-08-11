package dev.tenacity.utils.client;

import de.florianmichael.vialoadingbase.util.JLoggerToLog4j;
import dev.tenacity.utils.client.addons.skinlayers.config.GuiSliderButton;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.ViaManagerImpl;
import com.viaversion.viaversion.ViaManagerImpl.ViaManagerBuilder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.TenacityViaManager;
import com.viaversion.viaversion.api.datdev.tenacity.MappingDataLoader;
import io.netty.channel.EventLoop;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.util.concurrent.Future;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Logger;
import org.apache.logging.log4j.LogManager;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityViaManager {
    public static final int PROTOCOL_VERSION = 47;
    private static final TenacityViaManager f116;
    private final Logger f117;
    private final CompletableFuture<Void> f118;
    private ExecutorService f119;
    private EventLoop f120;
    private File f121;
    private int f122;
    private String f123;
    public GuiSliderButton asyncSlider;
    private static int f124;
    private transient int f125;
    private static String f126 = ByteBuffer.wrap(m126()).asCharBuffer().toString();
    private static String[] f127 = new String[15];

    public TenacityViaManager() {
        super();
        int var10 = 1746836843 ^ 1059851806;
        
        
        var10 = m127(var10, 1399958487);
        var10 = 2095756702 ^ 496965037 ^ Integer.parseInt("1698076817");
        this.f125 = 1974697955 ^ f124;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 67043668:
                    var10 ^= 1950201366;
                case 2055804595:
                    var10 = 1525139928 ^ var10;
                    TenacityViaManager var4 = this;
                    String var3 = "ViaMCP";
                    org.apache.logging.log4j.Logger var7 = LogManager.getLogger(var3);
                    JLoggerToLog4j var2 = new JLoggerToLog4j(var7);
                    var4.f117 = var2;
                    var10 = 1995348662 ^ var10;
                    TenacityViaManager var5 = this;
                    CompletableFuture var6 = new CompletableFuture();
                    var5.f118 = var6;
                    return;
                case 797978042:
                default:
                    throw new RuntimeException();
                case 1022894255:
            }
        }
    }

    public static TenacityViaManager getInstance() {
        int var3 = 1590099287 ^ 1194704164 ^ 1478908962;
        var3 = 828665606 ^ var3;
        return f116;
    }

    public void start() {
        int var65;
        label160: {
            label159: {
                label158: {
                    label157: {
                        label156: {
                            var65 = 544234144 ^ 1291369308 ^ 764748737;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == 149819882) {
                                var65 ^= 573203993;
                                ThreadFactoryBuilder var1 = new ThreadFactoryBuilder();
                                byte var33 = (byte)(1664590885 ^ var65);
                                ThreadFactoryBuilder var6 = var1.setDaemon((boolean)var33);
                                String var34 = mfqteckijl(m125(), var65);
                                ThreadFactoryBuilder var7 = var6.setNameFormat(var34);
                                ThreadFactory var8 = var7.build();
                                ThreadFactory var5 = var8;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == 431825187) {
                                    var65 = 1044253110 ^ var65;
                                    TenacityViaManager var9 = this;
                                    byte var35 = (byte)(1560915354 ^ var65);
                                    ThreadFactory var2 = var5;
                                    ExecutorService var36 = Executors.newFixedThreadPool(var35, var2);
                                    var9.f119 = var36;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -397579118) {
                                        break label156;
                                    }

                                    var65 = 319574377 ^ var65;
                                    TenacityViaManager var10 = this;
                                    byte var3 = (byte)(1309015290 ^ var65);
                                    ThreadFactory var4 = var5;
                                    LocalEventLoopGroup var37 = new LocalEventLoopGroup(var3, var4);
                                    EventLoop var38 = var37.next();
                                    var10.f120 = var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 1882187738) {
                                        break label157;
                                    }

                                    var65 = 1064233862 ^ var65;
                                    TenacityViaManager var11 = this;
                                    EventLoop var12 = var11.f120;
                                    TenacityViaManager var39 = this;
                                    CompletableFuture var40 = var39.f118;
                                    Class var49 = var40.getClass();
                                    Callable var41 = var40::join;
                                    Future var13 = var12.submit(var41);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1957118997) {
                                        break label158;
                                    }

                                    var65 = 291980730 ^ var65;
                                    TenacityViaManager var14 = this;
                                    byte var42 = (byte)(1611420392 ^ var65);
                                    var14.setVersion(var42);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 6460987) {
                                        break label159;
                                    }

                                    var65 = 1044164706 ^ var65;
                                    TenacityViaManager var15 = this;
                                    String var54 = mfqteckijl(m123(), var65);
                                    File var43 = new File(var54);
                                    var15.f121 = var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -242805462) {
                                        break label156;
                                    }

                                    var65 = 1244112503 ^ var65;
                                    TenacityViaManager var16 = this;
                                    File var17 = var16.f121;
                                    byte var18 = var17.mkdir();
                                    if (var18 != (337069266 ^ var65)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1598413168) {
                                            break label158;
                                        }

                                        var65 = 118845570 ^ var65;
                                        TenacityViaManager var19 = this;
                                        Logger var20 = var19.getjLogger();
                                        String var44 = mfqteckijl(m124(), var65);
                                        var20.info(var44);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1743674752) {
                                            break label159;
                                        }

                                        var65 = 1367290071 ^ var65;
                                    } else {
                                        var65 = 1449803861 ^ var65;
                                    }

                                    ViaManagerBuilder var21 = ViaManagerImpl.builder();
                                    TenacityViaInjector var45 = new TenacityViaInjector();
                                    ViaManagerBuilder var22 = var21.injector(var45);
                                    TenacityViaPlatformLoader var46 = new TenacityViaPlatformLoader();
                                    ViaManagerBuilder var23 = var22.loader(var46);
                                    TenacityViaManager var55 = this;
                                    File var56 = var55.f121;
                                    TenacityViaPlatform var47 = new TenacityViaPlatform(var56);
                                    ViaManagerBuilder var24 = var23.platform(var47);
                                    ViaManagerImpl var25 = var24.build();
                                    Videv.tenacity.init(var25);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 333980730) {
                                        break label156;
                                    }

                                    var65 = 1382394636 ^ var65;
                                    MappingDataLoader.enableMappingsCache();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -2134541224) {
                                        break label157;
                                    }

                                    var65 = 2070330516 ^ var65;
                                    TenacityViaManager var26 = Videv.tenacity.getManager();
                                    ViaManagerImpl var27 = (ViaManagerImpl)var26;
                                    var27.init();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 1542494459) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 1542494459) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != (21743536 ^ var65));

                                        int var71 = 1943651592 ^ var65;
                                        throw new IllegalAccessException("double");
                                    }

                                    var65 = 666952099 ^ var65;
                                    TenacityViaManager var50 = this;
                                    File var51 = var50.f121;
                                    TenacityViaBackwardsPlatform var28 = new TenacityViaBackwardsPlatform(var51);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 1710724578) {
                                        break label160;
                                    }

                                    var65 ^= 1535852461;
                                    TenacityViaManager var52 = this;
                                    File var53 = var52.f121;
                                    TenacityViaRewindPlatform var29 = new TenacityViaRewindPlatform(var53);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1179752312) {
                                        break label160;
                                    }

                                    var65 = 615614426 ^ var65;
                                    TenacityViaManager var30 = this;
                                    CompletableFuture var31 = var30.f118;
                                    Object var48 = null;
                                    boolean var32 = var31.complete(var48);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -1675471271) {
                                        var65 = 1608641138 ^ var65;
                                        return;
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 431825187) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (2136941804 ^ var65)) {
                                    int var10000 = 304718175 ^ var65;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -1675471271
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (593514928 ^ var65)) {
                                        var10000 = 952145257 ^ var65;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == 149819882
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (66827197 ^ var65)) {
                                            var10000 = 658150798 ^ var65;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 333980730) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (33199658 ^ var65)) {
                                int var78 = 1602308308 ^ var65;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -397579118
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1001573343 ^ var65)) {
                                    var78 = 1757776110 ^ var65;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -242805462
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (932114490 ^ var65)) {
                                        var78 = 97522594 ^ var65;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -2134541224) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1887431593 ^ var65)) {
                            int var76 = 1042544671 ^ var65;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == 1882187738
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1154734942 ^ var65)) {
                                var76 = 1922596578 ^ var65;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1598413168) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (282033302 ^ var65)) {
                        int var74 = 1223666008 ^ var65;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -1957118997
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (450080275 ^ var65)) {
                            var74 = 1081174564 ^ var65;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != 6460987) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (792652618 ^ var65)) {
                    int var72 = 292224778 ^ var65;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == -1743674752
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1271268733 ^ var65)) {
                        var72 = 1811727718 ^ var65;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) != -1179752312) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1770932596 ^ var65)) {
                int var69 = 1582273522 ^ var65;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == 1710724578
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var65) == (1829210019 ^ var65)) {
                    var69 = 145325911 ^ var65;
                    throw new IOException("double");
                }
            }
        }
    }

    public void initAsyncSlider() {
        int var10 = 777072885 ^ 1060845063 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -403101287) {
            var10 ^= 108417356;
            TenacityViaManager var1 = this;
            byte var3 = (byte)(-982086784 ^ var10);
            byte var4 = (byte)(982086778 ^ var10);
            byte var5 = (byte)(982086778 ^ var10);
            byte var6 = (byte)(982086673 ^ var10);
            byte var7 = (byte)(982086763 ^ var10);
            GuiSliderButton var2 = new GuiSliderButton(var3, var4, var5, var6, var7);
            var1.asyncSlider = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -733240327) {
                var10 = 971198334 ^ var10;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -733240327) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1520116931 ^ var10)) {
                int var10000 = 1489332179 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -403101287
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (723822311 ^ var10)) {
                    var10000 = 570257386 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 458348552
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1668884807 ^ var10)) {
                        var10000 = 1242974976 ^ var10;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void initAsyncSlider(int par0, int par1, int par2, int par3) {
        int var16 = 1711626636 ^ 834223485 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -783664765) {
            var16 ^= 1491723806;
            TenacityViaManager var5 = this;
            byte var7 = (byte)(-583049519 ^ var16);
            int var8 = par0;
            int var9 = par1;
            int var10 = par2;
            byte var11 = (byte)(583049536 ^ var16);
            int var12 = Math.max(var10, var11);
            int var13 = par3;
            GuiSliderButton var6 = new GuiSliderButton(var7, var8, var9, var12, var13);
            var5.asyncSlider = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 369428849) {
                var16 = 2012214899 ^ var16;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -783664765) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (64328490 ^ var16)) {
                int var10000 = 592644411 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1451574550
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (608150085 ^ var16)) {
                    var10000 = 1238318140 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 369428849
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1460262982 ^ var16)) {
                        var10000 = 1875047982 ^ var16;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public Logger getjLogger() {
        int var5 = 1888396553 ^ 1576792734 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 117678768) {
            var5 = 1437802655 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f117;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1432705462) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1672266773 ^ var5)) {
                int var10000 = 1793142381 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 117678768
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (352546971 ^ var5)) {
                    var10000 = 63645695 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public CompletableFuture<Void> getInitFuture() {
        int var5 = 1495927509 ^ 939307532 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 438098114) {
            var5 = 1212451573 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f118;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 438098114) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (14018449 ^ var5)) {
                int var10000 = 1447078245 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1480101736
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (30567376 ^ var5)) {
                    var10000 = 795326581 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public ExecutorService getAsyncExecutor() {
        int var5 = 1889000926 ^ 1018872105 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 230816179) {
            var5 = 28913175 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f119;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 230816179) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1498875024 ^ var5)) {
                int var10000 = 2966829 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 559371
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1650191639 ^ var5)) {
                    var10000 = 973620181 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public EventLoop getEventLoop() {
        int var5 = 1499510750 ^ 1107120802 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1471793687) {
            var5 = 483843266 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f120;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1471793687) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (401613300 ^ var5)) {
                int var10000 = 819287000 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1324405753
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1675565839 ^ var5)) {
                    var10000 = 942677314 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public File getFile() {
        int var5 = 1602528847 ^ 538756959 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1872095606) {
            var5 = 2122741838 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f121;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1872095606) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (614238354 ^ var5)) {
                int var10000 = 489602825 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1683608825
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1676311100 ^ var5)) {
                    var10000 = 236796416 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public String getLastServer() {
        int var5 = 1162831593 ^ 1236851825 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 185912009) {
            var5 = 181658607 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f123;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1569445297) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (653353006 ^ var5)) {
                int var10000 = 594202355 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 185912009
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (477491677 ^ var5)) {
                    var10000 = 404822472 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public int getVersion() {
        int var5 = 507486366 ^ 1321721380 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -345314341) {
            var5 = 874041418 ^ var5;
            TenacityViaManager var1 = this;
            return var1.f122;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1269590410) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1499835382 ^ var5)) {
                int var10000 = 1808607652 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -345314341
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (197655348 ^ var5)) {
                    var10000 = 959657470 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public void setVersion(int par0) {
        int var6 = 1214259502 ^ 156086579 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1707450083) {
            var6 = 1768734569 ^ var6;
            TenacityViaManager var2 = this;
            int var3 = par0;
            var2.f122 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 782263720) {
                var6 = 1263061811 ^ var6;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1961245746) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1976870023 ^ var6)) {
                        int var9 = 655027707 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 782263720
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1335058549 ^ var6)) {
                            var9 = 810516919 ^ var6;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1707450083) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1530402353 ^ var6));

            int var10000 = 1964979989 ^ var6;
            throw new RuntimeException("double");
        }
    }

    public void setFile(File par0) {
        int var6 = 1997071310 ^ 1513729639 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 86209344) {
            var6 ^= 340527702;
            TenacityViaManager var2 = this;
            File var3 = par0;
            var2.f121 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1488772624) {
                var6 = 586360344 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1488772624) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1139233572 ^ var6)) {
                int var10000 = 1076438208 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1327886031
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1492816005 ^ var6)) {
                    var10000 = 80396655 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 86209344
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (571763545 ^ var6)) {
                        var10000 = 500362145 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setLastServer(String par0) {
        int var6 = 1806998733 ^ 606277503 ^ 764748737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 269845403) {
            var6 = 727549223 ^ var6;
            TenacityViaManager var2 = this;
            String var3 = par0;
            var2.f123 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1257876130) {
                var6 = 831902066 ^ var6;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1257876130) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1323977167 ^ var6));

                int var10 = 805688924 ^ var6;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -967368397) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1557978927 ^ var6)) {
                    int var10000 = 8506210 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 269845403
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1540139669 ^ var6)) {
                        var10000 = 361173581 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f127[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f127[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f127[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f127[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f127[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f127[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f127[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f127[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f127[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f127[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f127[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f127[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f127[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f127[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f127[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var6 = 1598390568 ^ 300127825 ^ Integer.parseInt("1698076817");
        int var3 = new Random(-5153296482972961975L).nextInt();
        f124 = -732948885 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1552187201) {
            var6 = 1119778267 ^ var6;
            TenacityViaManager var0 = new TenacityViaManager();
            f116 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1552187201) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (523053753 ^ var6)) {
                    int var10000 = 1240741642 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1232589211
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1286352315 ^ var6)) {
                        var10000 = 673647391 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String mfqteckijl(byte[] par0, int par1) {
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
        String var29 = f126;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m123() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 0};
    }

    private static byte[] m124() {
        return new byte[]{0, 0, 0, 22, 0, 0, 0, 6};
    }

    private static byte[] m125() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 28};
    }

    private static byte[] m126() {
        return new byte[]{
            49,
            99,
            56,
            89,
            50,
            87,
            50,
            125,
            53,
            112,
            49,
            101,
            51,
            114,
            56,
            75,
            49,
            84,
            53,
            87,
            56,
            71,
            49,
            81,
            57,
            95,
            49,
            82,
            54,
            24,
            51,
            103,
            56,
            80,
            49,
            80,
            53,
            123,
            56,
            112,
            49,
            104,
            57,
            17,
            49,
            115,
            54,
            87,
            51,
            93,
            56,
            93,
            49,
            84,
            53,
            68,
            49,
            96,
            54,
            93,
            53,
            88,
            48,
            117,
            56,
            119,
            49,
            102,
            54,
            25,
            53,
            28,
            48,
            92
        };
    }

    private static int m127(int par0, int par1) {
        return par0 ^ par1;
    }
}
