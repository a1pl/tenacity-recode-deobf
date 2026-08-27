package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.AttackEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class SuperKnockback extends Module {
    private static int f1887;
    private transient int f1888;
    private static String[] f1889 = new String[13];

    public SuperKnockback() {
        super("SuperKnockback", Category.COMBAT, "Makes the player your attacking take extra knockback");
        int var7 = 1321478967 ^ 600596993;
        
        String var2 = "SuperKnockback";
        Category var3 = Category.COMBAT;
        String var4 = "Makes the player your attacking take extra knockback";
        
        var7 = 923968860 ^ var7;
        var7 = 582181206 ^ 1441782285 ^ Integer.parseInt("759584561");
        this.f1888 = 1605100243 ^ f1887;
        var7 = m1789(var7, 1437001797);
        var7 = 1167434550 ^ var7;
    }


    public void onAttackEvent(AttackEvent par0) {
        int var26;
        label84: {
            var26 = 1034691425 ^ 1781456994 ^ 1768348643;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -148846847) {
                var26 = 1017324818 ^ var26;
                AttackEvent var2 = par0;
                EntityLivingBase var5 = var2.getTargetEntity();
                if (var5 == null) {
                    var26 = 773995952 ^ var26;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 305786768) {
                    break label84;
                }

                var26 = 1429821087 ^ var26;
                Minecraft var6 = mc;
                EntityPlayerSP var7 = var6.thePlayer;
                byte var8 = (byte)((var7.isSprinting()) ? 1 : 0);
                if (var8 != (1467902829 ^ var26)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1141679254) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1141679254) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (666698462 ^ var26));

                        int var10000 = 154345789 ^ var26;
                        throw new RuntimeException("double");
                    }

                    var26 = 2127217558 ^ var26;
                    Minecraft var3 = mc;
                    EntityPlayerSP var13 = var3.thePlayer;
                    C0BPacketEntityAction.Action var4 = C0BPacketEntityAction.Action.STOP_SPRINTING;
                    C0BPacketEntityAction var9 = new C0BPacketEntityAction(var13, var4);
                    PacketUtils.sendPacketNoEvent(var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1302677465) {
                        break label84;
                    }

                    var26 ^= 344169924;
                } else {
                    var26 = m1789(var26, 1783193170);
                }

                Minecraft var14 = mc;
                EntityPlayerSP var15 = var14.thePlayer;
                C0BPacketEntityAction.Action var20 = C0BPacketEntityAction.Action.START_SPRINTING;
                C0BPacketEntityAction var10 = new C0BPacketEntityAction(var15, var20);
                PacketUtils.sendPacketNoEvent(var10);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -373708295) {
                    break label84;
                }

                var26 ^= 2122717948;
                Minecraft var16 = mc;
                EntityPlayerSP var17 = var16.thePlayer;
                C0BPacketEntityAction.Action var21 = C0BPacketEntityAction.Action.STOP_SPRINTING;
                C0BPacketEntityAction var11 = new C0BPacketEntityAction(var17, var21);
                PacketUtils.sendPacketNoEvent(var11);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 495549978) {
                    break label84;
                }

                var26 = 1048313545 ^ var26;
                Minecraft var18 = mc;
                EntityPlayerSP var19 = var18.thePlayer;
                C0BPacketEntityAction.Action var22 = C0BPacketEntityAction.Action.START_SPRINTING;
                C0BPacketEntityAction var12 = new C0BPacketEntityAction(var19, var22);
                PacketUtils.sendPacketNoEvent(var12);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -296318893) {
                    var26 = 1370476872 ^ var26;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -296318893) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1582813263 ^ var26)) {
                    int var30 = 1530131110 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1663566353
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (169782336 ^ var26)) {
                        var30 = 176831500 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -148846847
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (887730230 ^ var26)) {
                            var30 = 2134418047 ^ var26;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -373708295) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (585742129 ^ var26)) {
                int var33 = 1151195386 ^ var26;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 305786768
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1548948835 ^ var26)) {
                    var33 = 883923614 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 495549978
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (209836965 ^ var26)) {
                        var33 = 108224725 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1302677465
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (369310013 ^ var26)) {
                            var33 = 1901999053 ^ var26;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    static {
        f1889[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1889[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1889[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1889[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1889[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1889[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1889[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1889[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1889[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1889[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1889[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1889[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1889[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-67901910689342983L).nextInt();
        f1887 = -1404900541 ^ var3;
    }

    public static String fwcnkrzkfe(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1788() {
        return new byte[]{
            54,
            80,
            81,
            40,
            28,
            97,
            79,
            14,
            37,
            61,
            74,
            24,
            49,
            92,
            97,
            97,
            33,
            47,
            31,
            13,
            92,
            20,
            75,
            12,
            32,
            120,
            19,
            33,
            7,
            113,
            22,
            23,
            94,
            48,
            16,
            49,
            43,
            20,
            38,
            3,
            120,
            24,
            92,
            80,
            97,
            46,
            88,
            116,
            99,
            92,
            67,
            21,
            84,
            115,
            80,
            75,
            17,
            44,
            104,
            2,
            102,
            1,
            112,
            22,
            91,
            75,
            21,
            109,
            20,
            61,
            70,
            45
        };
    }

    private static int m1789(int par0, int par1) {
        return par1 ^ par0;
    }
}
