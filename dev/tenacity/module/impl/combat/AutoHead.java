package dev.tenacity.module.impl.combat;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.InventoryUtils;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.potion.Potion;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoHead extends Module {
    private NumberSetting f10;
    private NumberSetting f11;
    private TimerUtil f12;
    private static int f13;
    private transient int f14;
    private static String[] f15 = new String[18];

    public AutoHead() {
        super("AutoHead", Category.COMBAT, "auto consume heads");
        int var39 = 1371813914 ^ 262892452;
        
        String var2 = "AutoHead";
        Category var3 = Category.COMBAT;
        String var4 = "auto consume heads";
        
        var39 = m3(var39, 1692966374);
        var39 = 1110328164 ^ 1448231916 ^ Integer.parseInt("788254416");
        this.f14 = 1245591681 ^ f13;
        var39 = m3(var39, 20680964);
        var39 = 2060968265 ^ var39;
        AutoHead var13 = this;
        String var22 = "Delay";
        double var5 = 750.0;
        double var7 = 3000.0;
        double var9 = 0.0;
        double var11 = 50.0;
        NumberSetting var17 = new NumberSetting(var22, var5, var7, var9, var11);
        var13.f10 = var17;
        var39 = 61658174 ^ var39;
        AutoHead var14 = this;
        String var23 = "Health %";
        double var26 = 50.0;
        double var32 = 99.0;
        double var34 = 1.0;
        double var36 = 1.0;
        NumberSetting var18 = new NumberSetting(var23, var26, var32, var34, var36);
        var14.f11 = var18;
        var39 = 1353968240 ^ var39;
        AutoHead var15 = this;
        TimerUtil var19 = new TimerUtil();
        var15.f12 = var19;
        var39 = 1189561386 ^ var39;
        AutoHead var16 = this;
        byte var20 = 2;
        Setting[] var21 = new Setting[var20];
        byte var24 = 0;
        AutoHead var28 = this;
        NumberSetting var29 = var28.f10;
        var21[var24] = var29;
        byte var25 = 1;
        AutoHead var30 = this;
        NumberSetting var31 = var30.f11;
        var21[var25] = var31;
        var16.addSettings(var21);
        var39 = 1662415022 ^ var39;
    }


    public void onMotionEvent(Location par0) {
        int var88 = 1331259214 ^ 828311147 ^ 742355345;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -1849129566) {
            var88 = 980320932 ^ var88;
            Minecraft var2 = mc;
            EntityPlayerSP var9 = var2.thePlayer;
            if (var9 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 1119654019) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 1119654019) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != (1363677034 ^ var88));

                    int var142 = 384107926 ^ var88;
                    throw new IOException("double");
                }

                var88 = 1021695349 ^ var88;
                Minecraft var10 = mc;
                WorldClient var11 = var10.theWorld;
                if (var11 == null) {
                    var88 = 198576519 ^ var88;
                } else {
                    label461: {
                        label460: {
                            label459: {
                                label520: {
                                    label457: {
                                        label456: {
                                            label455: {
                                                label454: {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -1517143254) {
                                                        var88 = 1996471452 ^ var88;
                                                        Location var12 = par0;
                                                        byte var13 = var12.isPre();
                                                        if (var13 == (575536121 ^ var88)) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var88)) {
                                                                    case 41368191:
                                                                        var88 = 2099885339 ^ var88;
                                                                        return;
                                                                    case 390343996:
                                                                        return;
                                                                    case 1311285585:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                                    != -81627374
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                                != (808680513 ^ var88)
                                                                        );

                                                                        int var141 = 657086775 ^ var88;
                                                                        throw new IOException("double");
                                                                    case 2124646129:
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 309321673) {
                                                            break label454;
                                                        }

                                                        var88 = 1203598609 ^ var88;
                                                        Minecraft var14 = mc;
                                                        EntityPlayerSP var15 = var14.thePlayer;
                                                        Potion var3 = Potion.moveSpeed;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 797210435) {
                                                            break label455;
                                                        }

                                                        var88 ^= 707827467;
                                                        byte var16 = (byte)((var15.isPotionActive(var3)) ? 1 : 0);
                                                        if (var16 != (1337989603 ^ var88)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 2113982234) {
                                                                break label455;
                                                            }

                                                            var88 = 1507107835 ^ var88;
                                                            Minecraft var17 = mc;
                                                            EntityPlayerSP var18 = var17.thePlayer;
                                                            Potion var61 = Potion.regeneration;
                                                            byte var19 = (byte)((var18.isPotionActive(var61)) ? 1 : 0);
                                                            if (var19 != (370457112 ^ var88)) {
                                                                var88 = m3(var88, 1232139514);
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -1331310400
                                                                )
                                                             {
                                                                break label456;
                                                            }

                                                            var88 = 178788762 ^ var88;
                                                        } else {
                                                            var88 = m3(var88, 1400683105);
                                                        }

                                                        Minecraft var20 = mc;
                                                        EntityPlayerSP var21 = var20.thePlayer;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -437969904) {
                                                            var88 = 1911313898 ^ var88;
                                                            float var22 = var21.getHealth();
                                                            Minecraft var62 = mc;
                                                            EntityPlayerSP var63 = var62.thePlayer;
                                                            float var64 = var63.getMaxHealth();
                                                            float var23 = var22 / var64;
                                                            float var65 = 100.0F;
                                                            float var24 = var23 * var65;
                                                            double var25 = var24;
                                                            AutoHead var4 = this;
                                                            NumberSetting var77 = var4.f11;
                                                            Double var78 = var77.getValue();
                                                            double var79 = var78;
                                                            double var143;
                                                            int var27 = (var143 = var25 - var79) == 0.0
                                                                ? 0
                                                                : (var143 < 0.0 ? -1 : 1);
                                                            if (var27 > (1834022504 ^ var88)) {
                                                                var88 = m3(var88, 842315914);
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 1787278147) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                            != 1787278147
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        != (2146886329 ^ var88)
                                                                );

                                                                int var132 = 113997797 ^ var88;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var88 = 789220714 ^ var88;
                                                            AutoHead var28 = this;
                                                            TimerUtil var29 = var28.f12;
                                                            AutoHead var66 = this;
                                                            NumberSetting var67 = var66.f10;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 315873298) {
                                                                break label456;
                                                            }

                                                            var88 = 1436264592 ^ var88;
                                                            Double var68 = var67.getValue();
                                                            long var69 = var68.longValue();
                                                            byte var30 = (byte)((var29.hasTimeElapsed(var69)) ? 1 : 0);
                                                            if (var30 == (398578578 ^ var88)) {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var88)) {
                                                                        case 235380267:
                                                                            var88 = 1218813296 ^ var88;
                                                                            return;
                                                                        case 1057496056:
                                                                            break;
                                                                        case 1482651264:
                                                                            return;
                                                                        case 1861801429:
                                                                        default:
                                                                            break label457;
                                                                    }
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -1106338672
                                                                )
                                                             {
                                                                var88 = 1049761808 ^ var88;
                                                                byte var31 = (byte)(693357442 ^ var88);
                                                                int var6 = var31;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                    != 1251892241) {
                                                                    break label520;
                                                                }

                                                                var88 ^= 704749713;

                                                                while (true) {
                                                                    int var32 = var6;
                                                                    byte var71 = (byte)(55733054 ^ var88);
                                                                    if (var32 >= var71) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var88
                                                                            )) {
                                                                                case 26014457:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var88
                                                                                                )
                                                                                                != -1605334088
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var88
                                                                                            )
                                                                                            != (44755580 ^ var88)
                                                                                    );

                                                                                    int var125 = 278487385 ^ var88;
                                                                                    throw new RuntimeException("double");
                                                                                case 52250419:
                                                                                    var88 = 1547052529 ^ var88;
                                                                                    return;
                                                                                case 414518111:
                                                                                    break;
                                                                                case 979668843:
                                                                                    return;
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        != 445864088) {
                                                                        break label520;
                                                                    }

                                                                    var88 = 63222970 ^ var88;
                                                                    Minecraft var33 = mc;
                                                                    EntityPlayerSP var34 = var33.thePlayer;
                                                                    Container var35 = var34.inventoryContainer;
                                                                    int var72 = var6;
                                                                    Slot var36 = var35.getSlot(var72);
                                                                    ItemStack var37 = var36.getStack();
                                                                    ItemStack var7 = var37;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        != 79101256) {
                                                                        break label455;
                                                                    }

                                                                    var88 = 1335929606 ^ var88;
                                                                    ItemStack var38 = var7;
                                                                    if (var38 != null) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                            != 2041816442) {
                                                                            break label460;
                                                                        }

                                                                        var88 = 2096751870 ^ var88;
                                                                        ItemStack var39 = var7;
                                                                        Item var40 = var39.getItem();
                                                                        byte var41 = (byte)((var40 instanceof ItemSkull) ? 1 : 0);
                                                                        if (var41 != (869240913 ^ var88)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                                != -1636007287) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var88
                                                                                            )
                                                                                            != -1636007287
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != (174675936 ^ var88)
                                                                                );

                                                                                int var118 = 1555127478 ^ var88;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var88 = 642121413 ^ var88;
                                                                            ItemStack var42 = var7;
                                                                            String var43 = var42.getDisplayName();
                                                                            String var73 = xmjjbrhhdy(m2(), m1(), var88);
                                                                            byte var44 = (byte)((var43.contains(var73)) ? 1 : 0);
                                                                            if (var44 != (361393812 ^ var88)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != -1403816800) {
                                                                                    break label461;
                                                                                }

                                                                                var88 ^= 1891885008;
                                                                                Minecraft var45 = mc;
                                                                                EntityPlayerSP var46 = var45.thePlayer;
                                                                                InventoryPlayer var47 = var46.inventory;
                                                                                int var48 = var47.currentItem;
                                                                                int var8 = var48;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != 709724707) {
                                                                                    break label459;
                                                                                }

                                                                                var88 ^= 1646492699;
                                                                                int var49 = var6;
                                                                                byte var74 = (byte)(124439931 ^ var88);
                                                                                int var50 = var49 - var74;
                                                                                if (var50 < (124439903 ^ var88)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != 995519224) {
                                                                                        break label460;
                                                                                    }

                                                                                    var88 = 884376616 ^ var88;
                                                                                    int var51 = var6;
                                                                                    byte var75 = (byte)(
                                                                                        870074751 ^ var88
                                                                                    );
                                                                                    InventoryUtils.swap(var51, var75);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != -1629336647) {
                                                                                        break label455;
                                                                                    }

                                                                                    var88 = 2065905208 ^ var88;
                                                                                    byte var81 = (byte)(
                                                                                        1224703815 ^ var88
                                                                                    );
                                                                                    C09PacketHeldItemChange var52 = new C09PacketHeldItemChange(
                                                                                        var81
                                                                                    );
                                                                                    PacketUtils.sendPacketNoEvent(var52);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != 1207695994) {
                                                                                        break label520;
                                                                                    }

                                                                                    var88 = 1277731219 ^ var88;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var88
                                                                                            )
                                                                                            != 76178489) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IllegalAccessException();
                                                                                    } catch (IllegalAccessException var89) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var88
                                                                                        )) {
                                                                                            case 650049248:
                                                                                                var88 = m3(
                                                                                                    var88, 1900529239
                                                                                                );
                                                                                                break;
                                                                                            case 1448778593:
                                                                                                var88 = 1599818727
                                                                                                    ^ var88;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != -1400847269) {
                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var88
                                                                                                    )
                                                                                                    != 650049248
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var88
                                                                                                )
                                                                                                == (280557315 ^ var88)) {
                                                                                                int var114 = 1196770920
                                                                                                    ^ var88;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var88
                                                                                                        )
                                                                                                        == -1400847269
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var88
                                                                                                        )
                                                                                                        == (
                                                                                                            1652134998
                                                                                                                ^ var88
                                                                                                        )) {
                                                                                                    var114 = 100236209
                                                                                                        ^ var88;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    var88 = m3(var88, 722524033);
                                                                                } else {
                                                                                    label423:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var88
                                                                                        )) {
                                                                                            case 9482165:
                                                                                                break;
                                                                                            case 116664291:
                                                                                                var88 ^= 1344848383;
                                                                                            case 3169938:
                                                                                                int var84 = var6;
                                                                                                byte var5 = (byte)(
                                                                                                    1463946372 ^ var88
                                                                                                );
                                                                                                int var85 = var84
                                                                                                    - var5;
                                                                                                C09PacketHeldItemChange var60 = new C09PacketHeldItemChange(
                                                                                                    var85
                                                                                                );
                                                                                                PacketUtils.sendPacketNoEvent(
                                                                                                    var60
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var88
                                                                                                    )
                                                                                                    != -1173330686) {
                                                                                                    break label460;
                                                                                                }

                                                                                                var88 = 163759018
                                                                                                    ^ var88;
                                                                                                break label423;
                                                                                            case 740653319:
                                                                                            default:
                                                                                                break label461;
                                                                                        }
                                                                                    }
                                                                                }

                                                                                ItemStack var82 = var7;
                                                                                C08PacketPlayerBlockPlacement var53 = new C08PacketPlayerBlockPlacement(
                                                                                    var82
                                                                                );
                                                                                PacketUtils.sendPacketNoEvent(var53);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != -200902574) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var88
                                                                                                )
                                                                                                != -200902574
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var88
                                                                                            )
                                                                                            != (815640079 ^ var88)
                                                                                    );

                                                                                    int var116 = 586744087 ^ var88;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                var88 = 1512888905 ^ var88;
                                                                                Minecraft var54 = mc;
                                                                                EntityPlayerSP var55 = var54.thePlayer;
                                                                                InventoryPlayer var56 = var55.inventory;
                                                                                int var76 = var8;
                                                                                var56.currentItem = var76;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != 627091992) {
                                                                                    break label454;
                                                                                }

                                                                                var88 = 757666583 ^ var88;
                                                                                int var83 = var8;
                                                                                C09PacketHeldItemChange var57 = new C09PacketHeldItemChange(
                                                                                    var83
                                                                                );
                                                                                PacketUtils.sendPacketNoEvent(var57);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != 1277702817) {
                                                                                    break label455;
                                                                                }

                                                                                var88 = 1454032155 ^ var88;
                                                                                AutoHead var58 = this;
                                                                                TimerUtil var59 = var58.f12;
                                                                                var59.reset();
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var88
                                                                                    )
                                                                                    != -109176197) {
                                                                                    break label457;
                                                                                }

                                                                                var88 = 1450775591 ^ var88;
                                                                            } else {
                                                                                var88 = m3(var88, 1021098492);
                                                                            }
                                                                        } else {
                                                                            var88 = m3(var88, 446252857);
                                                                        }
                                                                    } else {
                                                                        label439:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var88
                                                                            )) {
                                                                                case 158977317:
                                                                                    var88 ^= 1717609415;
                                                                                    break label439;
                                                                                case 455218959:
                                                                                    break;
                                                                                case 1239486579:
                                                                                    break label439;
                                                                                case 2072985525:
                                                                                default:
                                                                                    break label520;
                                                                            }
                                                                        }
                                                                    }

                                                                    var6 += 693557097 ^ var88;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        != 1253489473) {
                                                                        break label459;
                                                                    }

                                                                    var88 = 1813698011 ^ var88;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var88)
                                                                            != 105054326) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var90) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var88)) {
                                                                            case -1605334088:
                                                                                var88 = 286318307 ^ var88;
                                                                                break;
                                                                            case 710940058:
                                                                                var88 = m3(var88, 1079430439);
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                            != 685145248) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var88
                                                                                        )
                                                                                        != 685145248
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                                    != (1347375695 ^ var88)
                                                                            );

                                                                            int var119 = 1433166102 ^ var88;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var88 = m3(var88, 105424007);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -437969904) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                            == (1476351812 ^ var88)) {
                                                            int var111 = 382183519 ^ var88;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -1106338672
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                    == (1419463214 ^ var88)) {
                                                                var111 = 30832231 ^ var88;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        == -1517143254
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        == (1628721338 ^ var88)) {
                                                                    var111 = 1714411078 ^ var88;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 627091992) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (881676732 ^ var88)
                                                        )
                                                     {
                                                        int var139 = 1054490284 ^ var88;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 309321673
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                == (548273836 ^ var88)) {
                                                            var139 = 491258420 ^ var88;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 797210435) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (1583897737 ^ var88)) {
                                                    int var133 = 695320569 ^ var88;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 1448778593
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                            == (1540559361 ^ var88)) {
                                                        var133 = 1843331286 ^ var88;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 79101256
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                == (1331055200 ^ var88)) {
                                                            var133 = 940934818 ^ var88;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 1277702817
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                    == (1266447424 ^ var88)) {
                                                                var133 = 227822202 ^ var88;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        == 2113982234
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                        == (941556230 ^ var88)) {
                                                                    var133 = 146900004 ^ var88;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                            == -1629336647
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88)
                                                                            == (1366438972 ^ var88)) {
                                                                        var133 = 1277389444 ^ var88;
                                                                        throw new IOException();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 315873298) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (754508348 ^ var88)) {
                                                int var130 = 724365384 ^ var88;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == -1331310400
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (257977556 ^ var88)) {
                                                    var130 = 1690023491 ^ var88;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -109176197) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != (1341340969 ^ var88));

                                    int var129 = 1183838982 ^ var88;
                                    throw new IOException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 445864088) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (1175166427 ^ var88)) {
                                        int var126 = 1880964360 ^ var88;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 1251892241
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (386937387 ^ var88)) {
                                            var126 = 812097803 ^ var88;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 1207695994
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (1938946537 ^ var88)) {
                                                var126 = 287095473 ^ var88;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != 1253489473) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (601750150 ^ var88)) {
                                    int var120 = 2121713909 ^ var88;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 709724707
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (1150391122 ^ var88)) {
                                        var120 = 707950925 ^ var88;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -1173330686) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (1199620611 ^ var88)) {
                                int var122 = 2111774055 ^ var88;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 995519224
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (369265143 ^ var88)) {
                                    var122 = 448541856 ^ var88;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == 2041816442
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) == (730172267 ^ var88)) {
                                        var122 = 1687585057 ^ var88;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -1403816800) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != (599360393 ^ var88));

                    int var117 = 1095075565 ^ var88;
                    throw new IOException("double");
                }
            } else {
                var88 = m3(var88, 926145778);
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != -1849129566) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var88) != (205145238 ^ var88));

            int var10000 = 1440742198 ^ var88;
            throw new IllegalAccessException("double");
        }
    }

    static {
        f15[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f15[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-7553357107235271457L).nextInt();
        f13 = -1581206097 ^ var3;
    }

    public static String xmjjbrhhdy(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1() {
        return new byte[]{90, 39, 109, 92, 75, 72, 32, 63, 40};
    }

    private static byte[] m2() {
        return new byte[]{-105, -18, 92, 39, 114, 30, 24, 111, 26, 13};
    }

    private static int m3(int par0, int par1) {
        return par0 ^ par1;
    }
}
