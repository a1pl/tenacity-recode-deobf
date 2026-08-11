package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C72 extends C259 {
    private static int f396;
    private transient int f397;
    private static byte[] f398 = m274();
    private static String[] f399 = new String[15];

    public C72() {
        super("help", "Displays information about the commands", ".help", new String[var5]);
        int var9 = 1246896031 ^ 831595762;
        
        String var2 = "help";
        String var3 = "Displays information about the commands";
        String var4 = ".help";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = m282(var9, 1444237490);
        var9 = 1434445539 ^ 1815644517 ^ Integer.parseInt("345048153");
        this.f397 = 488574585 ^ f396;
        var9 = 1622745303 ^ var9;
        var9 = 2136581006 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        int var98;
        label259: {
            label258: {
                label257: {
                    label268: {
                        var98 = 426743167 ^ 488443551 ^ 1924650300;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1238731037) {
                            var98 = 543881030 ^ var98;
                            StringBuilder var3 = new StringBuilder();
                            String var64 = fxteuigozc(m275(), var98);
                            StringBuilder var57 = var3.append(var64);
                            C472 var65 = C361.RELEASE;
                            String var66 = var65.getName();
                            StringBuilder var58 = var57.append(var66);
                            String var67 = fxteuigozc(m276(), var98);
                            StringBuilder var59 = var58.append(var67);
                            String var60 = var59.toString();
                            ChatComponentText var2 = new ChatComponentText(var60);
                            ChatComponentText var11 = var2;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1250046766) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1250046766) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (872800333 ^ var98));

                                int var121 = 1815859362 ^ var98;
                                throw new RuntimeException("double");
                            }

                            var98 = 809190633 ^ var98;
                            String var61 = fxteuigozc(m277(), var98);
                            ChatComponentText var17 = new ChatComponentText(var61);
                            ChatComponentText var12 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 883420059) {
                                break label268;
                            }

                            var98 = 1858039827 ^ var98;
                            float var18 = 0.0F;
                            float var13 = var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1096575744) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1096575744) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (918396461 ^ var98));

                                int var116 = 1259380253 ^ var98;
                                throw new RuntimeException("double");
                            }

                            var98 = 908132979 ^ var98;
                            C361 var19 = C361.INSTANCE;
                            C473 var20 = var19.getCommandHandler();
                            List var21 = var20.getCommands();
                            Iterator var22 = var21.iterator();
                            Iterator var14 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -262899559) {
                                break label268;
                            }

                            var98 = 1827471212 ^ var98;

                            label254:
                            while (true) {
                                Iterator var23 = var14;
                                byte var24 = var23.hasNext();
                                if (var24 == (1390833791 ^ var98)) {
                                    label221:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                            case 10365712:
                                                var98 ^= 201850489;
                                                break label221;
                                            case 525450021:
                                            default:
                                                break label257;
                                            case 1735356953:
                                                break;
                                            case 1747403626:
                                                break label221;
                                        }
                                    }

                                    ChatComponentText var25 = var11;
                                    String var68 = fxteuigozc(m280(), var98);
                                    byte var4 = (byte)(1591840263 ^ var98);
                                    Object[] var74 = new Object[var4];
                                    byte var5 = (byte)(1591840262 ^ var98);
                                    String var6 = fxteuigozc(m281(), var98);
                                    float var7 = var13;
                                    float var8 = 4.0F;
                                    float var83 = var7 / var8;
                                    int var84 = (int)var83;
                                    String var82 = StringUtils.repeat(var6, var84);
                                    var74[var5] = var82;
                                    String var69 = String.format(var68, var74);
                                    ChatComponentText var47 = new ChatComponentText(var69);
                                    IChatComponent var26 = var25.appendSibling(var47);
                                    ChatComponentText var48 = var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -150179790) {
                                        break label257;
                                    }

                                    var98 ^= 888761702;
                                    IChatComponent var27 = var26.appendSibling(var48);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1355225859) {
                                        break label257;
                                    }

                                    var98 = 273912730 ^ var98;
                                    C72 var28 = this;
                                    Minecraft var29 = var28.mc;
                                    EntityPlayerSP var30 = var29.thePlayer;
                                    ChatComponentText var49 = var11;
                                    var30.addChatMessage(var49);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -765753389) {
                                        var98 = 1460725946 ^ var98;
                                        return;
                                    }
                                    break label268;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1758231558) {
                                    break label258;
                                }

                                var98 = 1679515762 ^ var98;
                                Iterator var31 = var14;
                                Object var32 = var31.next();
                                C259 var33 = (C259)var32;
                                C259 var15 = var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1209499543) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1209499543) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (1318820833 ^ var98));

                                    int var108 = 1939415999 ^ var98;
                                    throw new IllegalAccessException("double");
                                }

                                var98 = 730012663 ^ var98;
                                String var34 = fxteuigozc(m278(), var98);
                                byte var50 = (byte)(494799864 ^ var98);
                                Object[] var51 = new Object[var50];
                                byte var70 = (byte)(494799866 ^ var98);
                                C259 var75 = var15;
                                String var76 = var75.getName();
                                String var77 = var76.toLowerCase();
                                var51[var70] = var77;
                                byte var71 = (byte)(494799867 ^ var98);
                                C259 var78 = var15;
                                String var79 = var78.getDescription();
                                var51[var71] = var79;
                                String var35 = String.format(var34, var51);
                                String var16 = var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -336568368) {
                                    break;
                                }

                                var98 = 1841509803 ^ var98;
                                ChatComponentText var36 = var12;
                                String var72 = var16;
                                ChatComponentText var52 = new ChatComponentText(var72);
                                ChatStyle var62 = new ChatStyle();
                                HoverEvent var73 = new HoverEvent(var80, var81);
                                HoverEvent.Action var80 = HoverEvent.Action.SHOW_TEXT;
                                ChatComponentText var81 = new ChatComponentText(var86);
                                String var85 = fxteuigozc(m279(), var98);
                                byte var87 = (byte)(1891450448 ^ var98);
                                Object[] var88 = new Object[var87];
                                byte var9 = (byte)(1891450449 ^ var98);
                                C259 var10 = var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -2048265589) {
                                    break label259;
                                }

                                var98 ^= 481834886;
                                String var89 = var10.getUsage();
                                var88[var9] = var89;
                                String var86 = String.format(var85, var88);
                                
                                
                                ChatStyle var63 = var62.setChatHoverEvent(var73);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1613254331) {
                                    break label259;
                                }

                                var98 = 1534582412 ^ var98;
                                IChatComponent var53 = var52.setChatStyle(var63);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1147749671) {
                                    break label257;
                                }

                                var98 = 368562570 ^ var98;
                                IChatComponent var37 = var36.appendSibling(var53);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 338179721) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 338179721) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (853890108 ^ var98));

                                    int var103 = 1638879369 ^ var98;
                                    throw new IllegalAccessException("double");
                                }

                                var98 = 749303509 ^ var98;
                                C72 var38 = this;
                                Minecraft var39 = var38.mc;
                                IFontRenderer var40 = var39.fontRendererObj;
                                String var54 = var16;
                                float var41 = var40.getStringWidth(var54);
                                float var55 = var13;
                                float var122;
                                int var42 = (var122 = var41 - var55) == 0.0F ? 0 : (var122 < 0.0F ? -1 : 1);
                                if (var42 > (237793284 ^ var98)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1902346272) {
                                        break label258;
                                    }

                                    var98 ^= 1856097432;
                                    C72 var43 = this;
                                    Minecraft var44 = var43.mc;
                                    IFontRenderer var45 = var44.fontRendererObj;
                                    String var56 = var16;
                                    float var46 = var45.getStringWidth(var56);
                                    var13 = var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 74310883) {
                                        break label257;
                                    }

                                    var98 = 1387223005 ^ var98;
                                } else {
                                    var98 = m282(var98, 1007590213);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1860740599) {
                                    break label268;
                                }

                                label245:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                        case 19109359:
                                            var98 ^= 1319056667;
                                        case 316101722:
                                            break label245;
                                        case 906341987:
                                            break;
                                        case 1350389973:
                                        default:
                                            break label254;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98) != 28287603) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var93) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                        case -437325101:
                                            var98 = m282(var98, 1538055908);
                                            break;
                                        case 204355123:
                                            var98 = m282(var98, 1184155256);
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 948438513) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1792852481) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (2043529729 ^ var98)) {
                                                int var10000 = 147772391 ^ var98;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 948438513
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (764780015 ^ var98)) {
                                                    var10000 = 1904105200 ^ var98;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var98 = 1979150529 ^ var98;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1238731037) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (114337100 ^ var98)) {
                                int var106 = 2105915703 ^ var98;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -336568368
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1252823561 ^ var98)) {
                                    var106 = 1522831744 ^ var98;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -262899559) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1357609984 ^ var98)) {
                            int var117 = 739252541 ^ var98;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -765753389
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1448065378 ^ var98)) {
                                var117 = 418639559 ^ var98;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1860740599
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (863610636 ^ var98)) {
                                    var117 = 1083412859 ^ var98;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 883420059
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (2107061519 ^ var98)) {
                                        var117 = 2138627776 ^ var98;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -150179790) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1751597752 ^ var98)) {
                        int var111 = 1882380398 ^ var98;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 74310883
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1700510808 ^ var98)) {
                            var111 = 952795782 ^ var98;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 204355123
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (968969684 ^ var98)) {
                                var111 = 249382702 ^ var98;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1147749671
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (847235377 ^ var98)) {
                                    var111 = 1279978184 ^ var98;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 1355225859
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1742339360 ^ var98)) {
                                        var111 = 511416809 ^ var98;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1902346272) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (660292088 ^ var98)) {
                    int var109 = 290002309 ^ var98;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1758231558
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (50784690 ^ var98)) {
                        var109 = 1085912990 ^ var98;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1613254331) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (866433447 ^ var98)) {
                int var104 = 1174313758 ^ var98;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -2048265589
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1947276252 ^ var98)) {
                    var104 = 2118739314 ^ var98;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    static {
        f399[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f399[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f399[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f399[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f399[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f399[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f399[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f399[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f399[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f399[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f399[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f399[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f399[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f399[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f399[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-2987865233845810592L).nextInt();
        f396 = -141147005 ^ var3;
    }

    public static String fxteuigozc(byte[] par0, int par1) {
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
            byte[] var28 = f398;
            int var31 = var9;
            byte[] var34 = f398;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m274() {
        return new byte[]{64, 18, 42, 44, 119, 70, 102, 125, 15, 66, 102, 61, 116, 14, 39, 28, 122, 57, 15, 7, 77};
    }

    private static byte[] m275() {
        return new byte[]{
            -113,
            -39,
            31,
            18,
            68,
            -44,
            80,
            41,
            54,
            -43,
            87,
            109,
            65,
            110,
            20,
            76,
            76,
            111,
            54,
            86,
            124,
            23,
            39,
            119,
            31,
            54,
            112,
            39,
            68,
            31,
            115,
            -11,
            8,
            50,
            61,
            -75,
            42,
            38,
            0,
            10,
            54,
            87,
            117,
            23,
            25,
            43,
            65,
            80,
            95,
            123,
            62,
            -47,
            83,
            101,
            71,
            27
        };
    }

    private static byte[] m276() {
        return new byte[]{
            -113,
            -39,
            31,
            56,
            68,
            -44,
            80,
            114,
            54,
            95,
            87,
            41,
            65,
            -99,
            20,
            91,
            76,
            -90,
            54,
            1,
            124,
            60,
            39,
            113,
            31,
            52,
            112,
            59,
            68,
            77,
            115,
            114,
            8,
            52,
            61,
            125,
            42,
            98,
            0,
            76,
            54,
            28,
            117,
            67,
            25,
            57,
            65,
            29,
            95,
            34,
            62,
            27,
            83,
            100,
            71,
            90,
            17,
            74,
            67,
            109,
            62,
            19,
            120,
            1,
            33,
            108,
            26,
            46,
            127,
            49,
            76,
            94,
            119,
            33,
            14,
            111
        };
    }

    private static byte[] m277() {
        return new byte[0];
    }

    private static byte[] m278() {
        return new byte[]{
            -118,
            -44,
            30,
            17,
            78,
            -40,
            94,
            57,
            57,
            -47,
            95,
            107,
            67,
            25,
            30,
            1,
            76,
            124,
            59,
            30,
            89,
            85,
            43,
            51,
            20,
            -26,
            112,
            101,
            68,
            30,
            117,
            44
        };
    }

    private static byte[] m279() {
        return new byte[]{
            -113,
            -43,
            19,
            -70,
            67,
            68,
            86,
            28,
            59,
            8,
            87,
            100,
            77,
            88,
            19,
            76,
            74,
            55,
            59,
            30,
            124,
            -33,
            43,
            126,
            24,
            103,
            118,
            33
        };
    }

    private static byte[] m280() {
        return new byte[]{-113, -40, 19, 23, 79, -43, 86, 120, 57, -41, 87, 101, 77, 26, 31, 91, 74, -84, 57, 71};
    }

    private static byte[] m281() {
        return new byte[]{-113, -40, 19, 61};
    }

    private static int m282(int par0, int par1) {
        return par1 ^ par0;
    }
}
