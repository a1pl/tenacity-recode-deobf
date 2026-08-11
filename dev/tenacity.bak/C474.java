package dev.tenacity;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C474 {
    private final String f3100;
    private final File f3101;
    private static int f3102;
    private transient int f3103;
    private static byte[] f3104 = m3263();
    private static String[] f3105 = new String[15];

    public C474(String par0) {
        super();
        int var20 = 691457541 ^ 1242328045;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                case 4309579:
                    var20 = 1336587785 ^ var20;
                case 200870101:
                    var20 = 1338890049 ^ 150338672 ^ Integer.parseInt("1806186704");
                    this.f3103 = 1259486197 ^ f3102;
                    var20 = m3264(var20, 997788957);
                    var20 = 538396673 ^ var20;
                    C474 var5 = this;
                    String var3 = par0;
                    var5.f3100 = var3;
                    var20 = 527479813 ^ var20;
                    C474 var6 = this;
                    StringBuilder var4 = new StringBuilder();
                    Minecraft var13 = Minecraft.getMinecraft();
                    File var14 = var13.mcDataDir;
                    StringBuilder var8 = var4.append(var14);
                    String var15 = "/Tenacity/Configs/";
                    StringBuilder var9 = var8.append(var15);
                    String var16 = par0;
                    StringBuilder var10 = var9.append(var16);
                    String var17 = ".json";
                    StringBuilder var11 = var10.append(var17);
                    String var12 = var11.toString();
                    File var7 = new File(var12);
                    var6.f3101 = var7;
                    var20 = 884362479 ^ var20;
                    return;
                case 1232791137:
                    break;
                case 1584521479:
                default:
                    throw new IOException();
            }
        }
    }

    public String getName() {
        int var5 = 1950755431 ^ 110483073 ^ 1630418737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1611768136) {
            var5 = 1945664671 ^ var5;
            C474 var1 = this;
            return var1.f3100;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1611768136) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1274187704 ^ var5)) {
                int var10000 = 1726956901 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2996803
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (629576130 ^ var5)) {
                    var10000 = 1187831813 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public File getFile() {
        int var5 = 974340173 ^ 1704937645 ^ 1630418737;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -183370103) {
            var5 = 1954846026 ^ var5;
            C474 var1 = this;
            return var1.f3101;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1362449626) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1669854147 ^ var5)) {
                int var10000 = 129468694 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -183370103
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1117464924 ^ var5)) {
                    var10000 = 537197393 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f3105[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f3105[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f3105[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f3105[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f3105[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f3105[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f3105[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f3105[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f3105[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f3105[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f3105[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f3105[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f3105[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f3105[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f3105[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-1225111232134127875L).nextInt();
        f3102 = 1807800050 ^ var3;
    }

    public static String oegxmqpuki(byte[] par0, int par1) {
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
            byte[] var28 = f3104;
            int var31 = var9;
            byte[] var34 = f3104;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m3263() {
        return new byte[]{38, 57, 37, 48, 33, 116};
    }

    private static int m3264(int par0, int par1) {
        return par1 ^ par0;
    }
}
