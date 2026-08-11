package dev.tenacity.utils.misc;

import dev.tenacity.utils.misc.DoxUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class FakeIDCard {
    private final EntityLivingBase f310;
    private final String f311;
    private final String f312;
    private final String f313;
    private final String f314;
    private final String f315;
    private final String f316;
    private final boolean f317;
    private static int f318;
    private transient int f319;
    private static String[] f320 = new String[18];

    public FakeIDCard(EntityLivingBase par0) {
        super();
        int var32 = 1224520099 ^ 1221841848;
        
        
        var32 = m208(var32, 431931384);
        var32 = 1885644675 ^ 846497289 ^ Integer.parseInt("1535245417");
        this.f319 = 609369596 ^ f318;
        var32 = m208(var32, 468829672);
        var32 = 1034242517 ^ var32;
        FakeIDCard var6 = this;
        EntityLivingBase var3 = par0;
        var6.f310 = var3;
        var32 = 1413817505 ^ var32;
        FakeIDCard var7 = this;
        String var14 = DoxUtil.getRandomState();
        var7.f311 = var14;
        var32 = 1969001671 ^ var32;
        FakeIDCard var8 = this;
        byte var15 = 9;
        String var16 = DoxUtil.randomAlphaNumeric(var15);
        String var17 = var16.toUpperCase();
        var8.f312 = var17;
        var32 = 866873825 ^ var32;
        FakeIDCard var9 = this;
        String var18 = DoxUtil.randomDOB();
        var9.f313 = var18;
        var32 = 469430490 ^ var32;
        FakeIDCard var10 = this;
        FakeIDCard var19 = this;
        String var20 = var19.f313;
        String var21 = DoxUtil.randomExpirationDate(var20);
        var10.f314 = var21;
        var32 = 1517940363 ^ var32;
        FakeIDCard var11 = this;
        String var22 = DoxUtil.getTopAddress();
        var11.f315 = var22;
        var32 = 176372409 ^ var32;
        FakeIDCard var12 = this;
        FakeIDCard var23 = this;
        String var24 = var23.f311;
        String var25 = DoxUtil.getBottomAddress(var24);
        var12.f316 = var25;
        var32 = 1571205142 ^ var32;
        FakeIDCard var13 = this;
        double var26 = Math.random();
        double var4 = 0.2;
        double var48;
        int var28 = (var48 = var26 - var4) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
        boolean var29;
        if (var28 > 0) {
            var32 = 1667181255 ^ var32;
            var29 = true;
            var32 = m208(var32, 1023151600);
        } else {
            var32 = m208(var32, 796740274);
            var29 = false;
            var32 = 1893625221 ^ var32;
        }

        var13.f317 = var29;
        var32 = 2106383648 ^ var32;
    }

    public EntityLivingBase getPlayer() {
        int var5 = 1388639930 ^ 946723964 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2141775872) {
            var5 = 1106110994 ^ var5;
            FakeIDCard var1 = this;
            return var1.f310;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2141775872) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1090603808 ^ var5)) {
                int var10000 = 256097052 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1892136814
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (798012403 ^ var5)) {
                    var10000 = 34540632 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public String getState() {
        int var5 = 36846698 ^ 1074848193 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1006066839) {
            var5 = 335755784 ^ var5;
            FakeIDCard var1 = this;
            return var1.f311;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1678865193) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2146546255 ^ var5)) {
                int var10000 = 1451006798 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1006066839
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1801049628 ^ var5)) {
                    var10000 = 1567938752 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getLiscenseNumber() {
        int var5 = 2053599780 ^ 693266238 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1287055073) {
            var5 = 977482778 ^ var5;
            FakeIDCard var1 = this;
            return var1.f312;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1632680400) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1321872172 ^ var5)) {
                int var10000 = 1636488957 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1287055073
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1823395930 ^ var5)) {
                    var10000 = 596931843 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getDOB() {
        int var5 = 1917199978 ^ 1441529915 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -397443910) {
            var5 = 1429026453 ^ var5;
            FakeIDCard var1 = this;
            return var1.f313;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1093060624) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1385986327 ^ var5)) {
                int var10000 = 797541517 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -397443910
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (262819749 ^ var5)) {
                    var10000 = 1973006083 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public String getExpirationDate() {
        int var5 = 1997438974 ^ 990488073 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1256160887) {
            var5 = 43540332 ^ var5;
            FakeIDCard var1 = this;
            return var1.f314;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1256160887) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1346987050 ^ var5)) {
                int var10000 = 331211208 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1578992919
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1801433337 ^ var5)) {
                    var10000 = 875715884 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getTopAddress() {
        int var5 = 1831164111 ^ 1327187171 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -990990510) {
            var5 = 82395346 ^ var5;
            FakeIDCard var1 = this;
            return var1.f315;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -475747902) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (248770156 ^ var5)) {
                int var10000 = 1352440958 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -990990510
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (735813028 ^ var5)) {
                    var10000 = 1681144490 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getBottomAddress() {
        int var5 = 1411348685 ^ 2109758256 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1679339046) {
            var5 = 1285107491 ^ var5;
            FakeIDCard var1 = this;
            return var1.f316;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -13752128) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1713923646 ^ var5)) {
                int var10000 = 143260780 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1679339046
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (633556379 ^ var5)) {
                    var10000 = 2098747983 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isMale() {
        int var5 = 61331917 ^ 2035655227 ^ 2057554374;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 42832256) {
            var5 = 1509390633 ^ var5;
            FakeIDCard var1 = this;
            return var1.f317;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -852076342) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (738131157 ^ var5)) {
                int var10000 = 1199053580 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 42832256
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (850899429 ^ var5)) {
                    var10000 = 1128778515 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f320[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f320[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(464140407853459895L).nextInt();
        f318 = -1735533545 ^ var3;
    }

    public static String latvwrqlov(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m207() {
        return new byte[]{19, 102, 79, 82, 104};
    }

    private static int m208(int par0, int par1) {
        return par0 ^ par1;
    }
}
