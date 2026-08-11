package dev.tenacity.utils.text;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class CompositeFormat extends Format {
    private static final long serialVersionUID = -4329119827877627683L;
    private final Format f1095;
    private final Format f1096;
    private static int f1097;
    private transient int f1098;
    private static String[] f1099 = new String[17];

    public CompositeFormat(Format par0, Format par1) {
        super();
        int var10 = 937833054 ^ 61962410;
        
        
        var10 = m960(var10, 634150225);
        var10 = 1521759778 ^ 627696636 ^ Integer.parseInt("1850131067");
        this.f1098 = 1641461426 ^ f1097;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 35417172:
                    var10 ^= 230522974;
                case 630395672:
                    var10 = 447362844 ^ var10;
                    CompositeFormat var5 = this;
                    Format var4 = par0;
                    var5.f1095 = var4;
                    var10 = 2043396791 ^ var10;
                    CompositeFormat var6 = this;
                    Format var7 = par1;
                    var6.f1096 = var7;
                    var10 = 1601490227 ^ var10;
                    return;
                case 1169614667:
                default:
                    throw new IllegalAccessException();
                case 1823982095:
            }
        }
    }

    @Override
    public StringBuffer format(Object par0, StringBuffer par1, FieldPosition par2) {
        int var12 = 210748210 ^ 25732282 ^ 839227932;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -132649823) {
            var12 = 1703985342 ^ var12;
            CompositeFormat var4 = this;
            Format var8 = var4.f1096;
            Object var5 = par0;
            StringBuffer var6 = par1;
            FieldPosition var7 = par2;
            return var8.format(var5, var6, var7);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -728635054) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (217881622 ^ var12)) {
                int var10000 = 1132666576 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -132649823
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (661839337 ^ var12)) {
                    var10000 = 217465389 ^ var12;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public Object parseObject(String par0, ParsePosition par1) {
        int var10 = 1057137426 ^ 2074145026 ^ 839227932;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1254211485) {
            var10 = 165338368 ^ var10;
            CompositeFormat var3 = this;
            Format var6 = var3.f1095;
            String var4 = par0;
            ParsePosition var5 = par1;
            return var6.parseObject(var4, var5);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1254211485) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1284194754 ^ var10)) {
                int var10000 = 243973828 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -68638621
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (106659287 ^ var10)) {
                    var10000 = 1218879805 ^ var10;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Format getParser() {
        int var5 = 1372237994 ^ 1458046517 ^ 839227932;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1455856615) {
            var5 = 112487949 ^ var5;
            CompositeFormat var1 = this;
            return var1.f1095;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1667623823) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (333335866 ^ var5)) {
                int var10000 = 813121130 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1455856615
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1972290057 ^ var5)) {
                    var10000 = 562203209 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public Format getFormatter() {
        int var5 = 905383363 ^ 1255877148 ^ 839227932;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1766714906) {
            var5 = 1082445529 ^ var5;
            CompositeFormat var1 = this;
            return var1.f1096;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1835768016) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (855868283 ^ var5)) {
                int var10000 = 1132494824 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1766714906
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (580492217 ^ var5)) {
                    var10000 = 1687741554 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public String reformat(String par0) throws ParseException {
        int var9 = 220362280 ^ 1046184759 ^ 839227932;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 199456792) {
            var9 = 1621429813 ^ var9;
            CompositeFormat var2 = this;
            CompositeFormat var3 = this;
            String var4 = par0;
            Object var6 = var3.parseObject(var4);
            return var2.format(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 248187315) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (799997212 ^ var9)) {
                int var10000 = 1994042206 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 199456792
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1589235506 ^ var9)) {
                    var10000 = 724930174 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f1099[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1099[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1099[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1099[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1099[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1099[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1099[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1099[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1099[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1099[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1099[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1099[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1099[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1099[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1099[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1099[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1099[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(4562586162374355252L).nextInt();
        f1097 = 1613946000 ^ var3;
    }

    public static String mvlivhosti(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m959() {
        return new byte[]{
            100,
            91,
            69,
            37,
            29,
            74,
            66,
            6,
            29,
            69,
            79,
            81,
            125,
            25,
            39,
            46,
            80,
            110,
            10,
            96,
            108,
            9,
            73,
            90,
            47,
            35,
            96,
            117,
            30,
            53,
            109,
            47,
            75,
            97,
            71,
            121,
            105,
            91,
            52,
            84,
            123,
            5,
            106,
            15,
            56,
            3,
            90,
            18,
            86,
            94,
            47,
            114,
            64,
            124,
            60,
            104,
            86,
            52,
            83,
            100
        };
    }

    private static int m960(int par0, int par1) {
        return par0 ^ par1;
    }
}
