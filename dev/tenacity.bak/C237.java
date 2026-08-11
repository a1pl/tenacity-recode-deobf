package dev.tenacity;

import java.util.Random;

public class C237 {
    public final int START_SNEAKING;
    public final int STOP_SNEAKING;
    public final int STOP_SLEEPING;
    public final int START_SPRINTING;
    public final int STOP_SPRINTING;
    public final int RIDING_JUMP;
    public final int OPEN_INVENTORY;
    public final int INTERACT;
    public final int ATTACK;
    public final int INTERACT_AT;
    public final int START_DESTROY_BLOCK;
    public final int ABORT_DESTROY_BLOCK;
    public final int STOP_DESTROY_BLOCK;
    public final int DROP_ALL_ITEMS;
    public final int DROP_ITEM;
    public final int RELEASE_USE_ITEM;
    public final int PERFORM_RESPAWN;
    public final int REQUEST_STATS;
    public final int OPEN_INVENTORY_ACHIEVEMENT;
    private static int f1387;
    private transient int f1388;
    private static String[] f1389 = new String[18];

    public C237() {
        super();
        int var42 = 1637504607 ^ 107459776;
        
        
        var42 = 1441841630 ^ var42;
        var42 = 1252306557 ^ 291035607 ^ Integer.parseInt("1777423595");
        this.f1388 = 1797229805 ^ f1387;
        var42 = 541516998 ^ var42;
        var42 = 654186382 ^ var42;
        C237 var3 = this;
        byte var2 = 0;
        var3.START_SNEAKING = var2;
        C237 var4 = this;
        byte var22 = 1;
        var4.STOP_SNEAKING = var22;
        C237 var5 = this;
        byte var23 = 2;
        var5.STOP_SLEEPING = var23;
        C237 var6 = this;
        byte var24 = 3;
        var6.START_SPRINTING = var24;
        C237 var7 = this;
        byte var25 = 4;
        var7.STOP_SPRINTING = var25;
        C237 var8 = this;
        byte var26 = 5;
        var8.RIDING_JUMP = var26;
        C237 var9 = this;
        byte var27 = 6;
        var9.OPEN_INVENTORY = var27;
        var42 = 1779671225 ^ var42;
        C237 var10 = this;
        byte var28 = 0;
        var10.INTERACT = var28;
        C237 var11 = this;
        byte var29 = 1;
        var11.ATTACK = var29;
        C237 var12 = this;
        byte var30 = 2;
        var12.INTERACT_AT = var30;
        var42 = 2073809668 ^ var42;
        C237 var13 = this;
        byte var31 = 0;
        var13.START_DESTROY_BLOCK = var31;
        C237 var14 = this;
        byte var32 = 1;
        var14.ABORT_DESTROY_BLOCK = var32;
        C237 var15 = this;
        byte var33 = 2;
        var15.STOP_DESTROY_BLOCK = var33;
        C237 var16 = this;
        byte var34 = 3;
        var16.DROP_ALL_ITEMS = var34;
        C237 var17 = this;
        byte var35 = 4;
        var17.DROP_ITEM = var35;
        C237 var18 = this;
        byte var36 = 5;
        var18.RELEASE_USE_ITEM = var36;
        var42 = 953639273 ^ var42;
        C237 var19 = this;
        byte var37 = 0;
        var19.PERFORM_RESPAWN = var37;
        C237 var20 = this;
        byte var38 = 1;
        var20.REQUEST_STATS = var38;
        C237 var21 = this;
        byte var39 = 2;
        var21.OPEN_INVENTORY_ACHIEVEMENT = var39;
    }

    static {
        f1389[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1389[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(8463221012991063957L).nextInt();
        f1387 = 318515846 ^ var3;
    }
}
