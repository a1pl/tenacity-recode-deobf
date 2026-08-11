package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C175 {
    public final int C00Handshake;
    public final int C00PacketLoginStart;
    public final int C00PacketServerQuery;
    public final int C01PacketPing;
    public final int C0APacketAnimation;
    public final int C0BPacketEntityAction;
    public final int C0CPacketInput;
    public final int C0DPacketCloseWindow;
    public final int C0EPacketClickWindow;
    public final int C0FPacketConfirmTransaction;
    public final int C00PacketKeepAlive;
    public final int C01PacketChatMessage;
    public final int C02PacketUseEntity;
    public final int C03PacketPlayer;
    public final int C04PacketPlayerPosition;
    public final int C05PacketPlayerLook;
    public final int C06PacketPlayerPosLook;
    public final int C07PacketPlayerDigging;
    public final int C08PacketPlayerBlockPlacement;
    public final int C09PacketHeldItemChange;
    public final int C13PacketPlayerAbilities;
    public final int C14PacketTabComplete;
    public final int C15PacketClientSettings;
    public final int C16PacketClientStatus;
    public final int C17PacketCustomPayload;
    public final int C18PacketSpectate;
    public final int C19PacketResourcePackStatus;
    public final int S00PacketKeepAlive;
    public final int S2DPacketOpenWindow;
    public final int S2EPacketCloseWindow;
    public final int S2FPacketSetSlot;
    public final int S3FPacketCustomPayload;
    public final int S08PacketPlayerPosLook;
    public final int S09PacketHeldItemChange;
    public final int S12PacketEntityVelocity;
    public final int S27PacketExplosion;
    public final int S32PacketConfirmTransaction;
    private static int f1042;
    private transient int f1043;
    private static byte[] f1044 = m920();
    private static String[] f1045 = new String[17];

    public C175() {
        int var78 = 858093194 ^ 1664270033;
        C175 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var78)) {
                case 187581479:
                    var78 = 1738841967 ^ var78;
                case 1199643506:
                    var78 = 1327159816 ^ 2077427906 ^ Integer.parseInt("58361342");
                    this.f1043 = 1981555783 ^ f1042;
                    var78 = m921(var78, 580383733);
                    var78 = 768334315 ^ var78;
                    C175 var3 = this;
                    byte var2 = 0;
                    var3.C00Handshake = var2;
                    var78 = 43440586 ^ var78;
                    C175 var4 = this;
                    byte var40 = 1;
                    var4.C00PacketLoginStart = var40;
                    var78 = 2012924222 ^ var78;
                    C175 var5 = this;
                    byte var41 = 2;
                    var5.C00PacketServerQuery = var41;
                    var78 = 1719340327 ^ var78;
                    C175 var6 = this;
                    byte var42 = 3;
                    var6.C01PacketPing = var42;
                    var78 = 152860654 ^ var78;
                    C175 var7 = this;
                    byte var43 = 36;
                    var7.C0APacketAnimation = var43;
                    var78 = 1617839889 ^ var78;
                    C175 var8 = this;
                    byte var44 = 37;
                    var8.C0BPacketEntityAction = var44;
                    var78 = 1258819481 ^ var78;
                    C175 var9 = this;
                    byte var45 = 38;
                    var9.C0CPacketInput = var45;
                    var78 = 307661749 ^ var78;
                    C175 var10 = this;
                    byte var46 = 39;
                    var10.C0DPacketCloseWindow = var46;
                    var78 = 1021031131 ^ var78;
                    C175 var11 = this;
                    byte var47 = 4;
                    var11.C0EPacketClickWindow = var47;
                    var78 = 1114684137 ^ var78;
                    C175 var12 = this;
                    byte var48 = 5;
                    var12.C0FPacketConfirmTransaction = var48;
                    var78 = 579320944 ^ var78;
                    C175 var13 = this;
                    byte var49 = 6;
                    var13.C00PacketKeepAlive = var49;
                    var78 = 1119368956 ^ var78;
                    C175 var14 = this;
                    byte var50 = 7;
                    var14.C01PacketChatMessage = var50;
                    var78 = 1515665881 ^ var78;
                    C175 var15 = this;
                    byte var51 = 8;
                    var15.C02PacketUseEntity = var51;
                    var78 = 870381403 ^ var78;
                    C175 var16 = this;
                    byte var52 = 9;
                    var16.C03PacketPlayer = var52;
                    var78 = 238626049 ^ var78;
                    C175 var17 = this;
                    byte var53 = 10;
                    var17.C04PacketPlayerPosition = var53;
                    var78 = 530717359 ^ var78;
                    C175 var18 = this;
                    byte var54 = 11;
                    var18.C05PacketPlayerLook = var54;
                    var78 = 1889297866 ^ var78;
                    C175 var19 = this;
                    byte var55 = 12;
                    var19.C06PacketPlayerPosLook = var55;
                    var78 = 1099328915 ^ var78;
                    C175 var20 = this;
                    byte var56 = 13;
                    var20.C07PacketPlayerDigging = var56;
                    var78 = 2090549061 ^ var78;
                    C175 var21 = this;
                    byte var57 = 14;
                    var21.C08PacketPlayerBlockPlacement = var57;
                    var78 = 398321412 ^ var78;
                    C175 var22 = this;
                    byte var58 = 15;
                    var22.C09PacketHeldItemChange = var58;
                    var78 = 1734730828 ^ var78;
                    C175 var23 = this;
                    byte var59 = 19;
                    var23.C13PacketPlayerAbilities = var59;
                    var78 = 1460161678 ^ var78;
                    C175 var24 = this;
                    byte var60 = 20;
                    var24.C14PacketTabComplete = var60;
                    var78 = 604981979 ^ var78;
                    C175 var25 = this;
                    byte var61 = 21;
                    var25.C15PacketClientSettings = var61;
                    var78 = 1954071157 ^ var78;
                    C175 var26 = this;
                    byte var62 = 22;
                    var26.C16PacketClientStatus = var62;
                    var78 = 1184973768 ^ var78;
                    C175 var27 = this;
                    byte var63 = 23;
                    var27.C17PacketCustomPayload = var63;
                    var78 = 975538547 ^ var78;
                    C175 var28 = this;
                    byte var64 = 24;
                    var28.C18PacketSpectate = var64;
                    var78 = 1647728038 ^ var78;
                    C175 var29 = this;
                    byte var65 = 25;
                    var29.C19PacketResourcePackStatus = var65;
                    var78 = 485672683 ^ var78;
                    C175 var30 = this;
                    byte var66 = 26;
                    var30.S00PacketKeepAlive = var66;
                    var78 = 340701587 ^ var78;
                    C175 var31 = this;
                    byte var67 = 27;
                    var31.S2DPacketOpenWindow = var67;
                    var78 = 2001972181 ^ var78;
                    C175 var32 = this;
                    byte var68 = 28;
                    var32.S2EPacketCloseWindow = var68;
                    var78 = 1946966944 ^ var78;
                    C175 var33 = this;
                    byte var69 = 29;
                    var33.S2FPacketSetSlot = var69;
                    var78 = 1224096050 ^ var78;
                    C175 var34 = this;
                    byte var70 = 30;
                    var34.S3FPacketCustomPayload = var70;
                    var78 = 87236920 ^ var78;
                    C175 var35 = this;
                    byte var71 = 31;
                    var35.S08PacketPlayerPosLook = var71;
                    var78 = 104181789 ^ var78;
                    C175 var36 = this;
                    byte var72 = 32;
                    var36.S09PacketHeldItemChange = var72;
                    var78 = 1517634568 ^ var78;
                    C175 var37 = this;
                    byte var73 = 33;
                    var37.S12PacketEntityVelocity = var73;
                    var78 = 916372435 ^ var78;
                    C175 var38 = this;
                    byte var74 = 34;
                    var38.S27PacketExplosion = var74;
                    var78 = 2022585981 ^ var78;
                    C175 var39 = this;
                    byte var75 = 35;
                    var39.S32PacketConfirmTransaction = var75;
                    return;
                case 755074138:
                default:
                    throw new IOException();
                case 774217754:
            }
        }
    }

    public C95 newPlayerCapabilities() {
        int var4 = 1888076879 ^ 1875865658 ^ 736698168;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1518511511) {
            var4 = 1850561100 ^ var4;
            return new C95();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -686307318) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1000883206 ^ var4)) {
                int var10000 = 1432496393 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1518511511
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1072646349 ^ var4)) {
                    var10000 = 305556270 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f1045[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1045[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1045[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1045[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1045[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1045[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1045[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1045[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1045[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1045[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1045[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1045[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1045[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1045[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1045[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1045[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1045[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(7874721903478885206L).nextInt();
        f1042 = -105571007 ^ var3;
    }

    public static String aochoviyoc(byte[] par0, int par1) {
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
            byte[] var27 = f1044;
            int var31 = var7;
            byte[] var34 = f1044;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m920() {
        return new byte[]{
            28,
            100,
            66,
            61,
            74,
            104,
            95,
            3,
            22,
            17,
            109,
            56,
            72,
            32,
            120,
            19,
            29,
            79,
            27,
            92,
            20,
            105,
            1,
            27,
            71,
            5,
            67,
            14,
            52,
            96,
            52,
            34,
            99,
            50,
            29,
            62,
            1,
            10,
            73
        };
    }

    private static int m921(int par0, int par1) {
        return par0 ^ par1;
    }
}
