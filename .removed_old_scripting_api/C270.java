package dev.tenacity;

import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C270 {
    public final int DOWN;
    public final int UP;
    public final int NORTH;
    public final int SOUTH;
    public final int WEST;
    public final int EAST;
    private static int f1614;
    private transient int f1615;
    private static String[] f1616 = new String[15];

    public C270() {
        int var16 = 2082847752 ^ 471457708;
        C270 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                case 175464753:
                    var16 = 1907937973 ^ var16;
                case 1350785199:
                    var16 = 1764572205 ^ 962218917 ^ Integer.parseInt("1106495129");
                    this.f1615 = 2129608472 ^ f1614;
                    var16 = m1405(var16, 327671284);
                    var16 = 2062071063 ^ var16;
                    C270 var3 = this;
                    byte var2 = 0;
                    var3.DOWN = var2;
                    C270 var4 = this;
                    byte var9 = 1;
                    var4.UP = var9;
                    C270 var5 = this;
                    byte var10 = 2;
                    var5.NORTH = var10;
                    C270 var6 = this;
                    byte var11 = 3;
                    var6.SOUTH = var11;
                    C270 var7 = this;
                    byte var12 = 4;
                    var7.WEST = var12;
                    C270 var8 = this;
                    byte var13 = 5;
                    var8.EAST = var13;
                    return;
                case 1022342078:
                    break;
                case 2116505618:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    static {
        f1616[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1616[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1616[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1616[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1616[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1616[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1616[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1616[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1616[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1616[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1616[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1616[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1616[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1616[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1616[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-1646726307468957195L).nextInt();
        f1614 = -758311926 ^ var3;
    }

    private static int m1405(int par0, int par1) {
        return par1 ^ par0;
    }
}
