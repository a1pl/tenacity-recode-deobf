package dev.tenacity.utils.player;

import dev.tenacity.utils.player.TeamUtils;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.module.impl.combat.AntiBot;
import dev.tenacity.module.impl.combat.Teams;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AuraTargetUtils {
    private static final Minecraft f1196;
    private static int f1197;
    private transient int f1198;
    private static byte[] f1199 = m1034();
    private static String[] f1200 = new String[17];

    private AuraTargetUtils() {
        super();
        int var4 = 1072123318 ^ 1610117743;
        
        
        var4 = 132494214 ^ var4;
        var4 = 525533539 ^ 5677709 ^ Integer.parseInt("2029989809");
        this.f1198 = 477305862 ^ f1197;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 158664706:
                    var4 = 2132692367 ^ var4;
                case 1877749824:
                    return;
                case 231991502:
                    break;
                case 1311872362:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public static List<EntityLivingBase> getTargets(boolean par0, boolean par1, boolean par2, boolean par3, float par4) {
        int var91;
        var91 = 1045151038 ^ 1484020195 ^ 844036843;
        label1385:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -1551306318) {
            label1369: {
                label1368: {
                    label1530: {
                        label1503: {
                            label1364: {
                                label1504: {
                                    label1362: {
                                        label1361: {
                                            label1505: {
                                                label1359: {
                                                    label1506: {
                                                        label1357: {
                                                            label1356: {
                                                                label1355: {
                                                                    label1507: {
                                                                        label1353: {
                                                                            label1352: {
                                                                                label1351: {
                                                                                    label1350: {
                                                                                        label1431: {
                                                                                            var91 ^= 848777751;
                                                                                            ArrayList var5 = new ArrayList();
                                                                                            ArrayList var7 = var5;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == 926048523) {
                                                                                                var91 = 1408271787
                                                                                                    ^ var91;
                                                                                                Minecraft var12 = f1196;
                                                                                                WorldClient var13 = var12.theWorld;
                                                                                                if (var13 == null) {
                                                                                                    var91 = m1035(
                                                                                                        var91,
                                                                                                        931765182
                                                                                                    );
                                                                                                    return var7;
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    != -1464447919) {
                                                                                                    break label1431;
                                                                                                }

                                                                                                var91 = 531587751
                                                                                                    ^ var91;
                                                                                                Minecraft var14 = f1196;
                                                                                                EntityPlayerSP var15 = var14.thePlayer;
                                                                                                if (var15 == null) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        == 1439521129) {
                                                                                                        var91 = 673642777
                                                                                                            ^ var91;
                                                                                                        return var7;
                                                                                                    }
                                                                                                    break label1364;
                                                                                                }

                                                                                                var91 = m1035(
                                                                                                    var91, 552368347
                                                                                                );
                                                                                                Minecraft var16 = f1196;
                                                                                                WorldClient var17 = var16.theWorld;
                                                                                                List var18 = var17.loadedEntityList;
                                                                                                Iterator var19 = var18.iterator();
                                                                                                Iterator var8 = var19;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    != 1387175856) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                != 1387175856
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            != (
                                                                                                                1885334343
                                                                                                                    ^ var91
                                                                                                            )
                                                                                                    );

                                                                                                    int var212 = 2084776630
                                                                                                        ^ var91;
                                                                                                    throw new RuntimeException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                var91 = 398802279
                                                                                                    ^ var91;

                                                                                                label1347:
                                                                                                while (true) {
                                                                                                    Iterator var20 = var8;
                                                                                                    byte var21 = (byte)((var20.hasNext()) ? 1 : 0);
                                                                                                    if (var21
                                                                                                        == (
                                                                                                            496037521
                                                                                                                ^ var91
                                                                                                        )) {
                                                                                                        var91 = m1035(
                                                                                                            var91,
                                                                                                            1940286345
                                                                                                        );
                                                                                                        ArrayList var78 = var7;
                                                                                                        ToDoubleFunction var86 = RotationUtils::distanceToEntity;
                                                                                                        Comparator var87 = Comparator.comparingDouble(
                                                                                                            var86
                                                                                                        );
                                                                                                        var78.sort(
                                                                                                            var87
                                                                                                        );
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == 1907632323
                                                                                                            )
                                                                                                         {
                                                                                                            var91 = 1444041393
                                                                                                                ^ var91;
                                                                                                            return var7;
                                                                                                        }
                                                                                                        break label1350;
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        != -326667128) {
                                                                                                        break label1351;
                                                                                                    }

                                                                                                    var91 ^= 482023127;
                                                                                                    Iterator var22 = var8;
                                                                                                    Object var23 = var22.next();
                                                                                                    Entity var24 = (Entity)var23;
                                                                                                    Entity var9 = var24;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        != 157270576) {
                                                                                                        break label1352;
                                                                                                    }

                                                                                                    var91 ^= 1586157743;
                                                                                                    Entity var25 = var9;
                                                                                                    byte var26 = (byte)((var25 instanceof EntityLivingBase) ? 1 : 0);
                                                                                                    if (var26
                                                                                                        == (
                                                                                                            1604395241
                                                                                                                ^ var91
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            != -49739958
                                                                                                            )
                                                                                                         {
                                                                                                            break label1506;
                                                                                                        }

                                                                                                        var91 ^= 991802462;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            != 635741627
                                                                                                            )
                                                                                                         {
                                                                                                            break label1369;
                                                                                                        }

                                                                                                        var91 = m1035(
                                                                                                            var91,
                                                                                                            45825424
                                                                                                        );

                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var91
                                                                                                                )
                                                                                                                != 95334844
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new IllegalAccessException();
                                                                                                        } catch (IllegalAccessException var105) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var91
                                                                                                            )) {
                                                                                                                case -536807175:
                                                                                                                    var91 = m1035(
                                                                                                                        var91,
                                                                                                                        1444112125
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 809322811:
                                                                                                                    var91 = m1035(
                                                                                                                        var91,
                                                                                                                        202690757
                                                                                                                    );
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new IllegalAccessException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                != 1352388371
                                                                                                                )
                                                                                                             {
                                                                                                                break label1506;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var91
                                                                                                                )) {
                                                                                                                    case 226874934:
                                                                                                                        var91 ^= 2005112691;
                                                                                                                        continue label1347;
                                                                                                                    case 557880109:
                                                                                                                    default:
                                                                                                                        break label1530;
                                                                                                                    case 1038223580:
                                                                                                                        continue label1347;
                                                                                                                    case 1740817138:
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        label1344:
                                                                                                        while (true) {
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var91
                                                                                                            )) {
                                                                                                                case 155742306:
                                                                                                                    var91 ^= 1935793537;
                                                                                                                case 401787447:
                                                                                                                    break label1344;
                                                                                                                case 676093146:
                                                                                                                default:
                                                                                                                    break label1353;
                                                                                                                case 1610483542:
                                                                                                            }
                                                                                                        }

                                                                                                        Entity var27 = var9;
                                                                                                        EntityLivingBase var28 = (EntityLivingBase)var27;
                                                                                                        EntityLivingBase var10 = var28;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            != 1711795009
                                                                                                            )
                                                                                                         {
                                                                                                            break;
                                                                                                        }

                                                                                                        var91 ^= 1674300150;
                                                                                                        EntityLivingBase var29 = var10;
                                                                                                        Minecraft var81 = f1196;
                                                                                                        EntityPlayerSP var82 = var81.thePlayer;
                                                                                                        if (var29
                                                                                                            == var82) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                != 2019146994
                                                                                                                )
                                                                                                             {
                                                                                                                break label1368;
                                                                                                            }

                                                                                                            var91 = 702433548
                                                                                                                ^ var91;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                != 917238931
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var91
                                                                                                                            )
                                                                                                                            != 917238931
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var91
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            734763443
                                                                                                                                ^ var91
                                                                                                                        )
                                                                                                                );

                                                                                                                int var180 = 1329780081
                                                                                                                    ^ var91;
                                                                                                                throw new IOException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }

                                                                                                            label1033:
                                                                                                            while (true) {
                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var91
                                                                                                                )) {
                                                                                                                    case 57729785:
                                                                                                                    default:
                                                                                                                        break label1505;
                                                                                                                    case 121488367:
                                                                                                                        var91 ^= 1052737483;
                                                                                                                        break label1033;
                                                                                                                    case 1616152018:
                                                                                                                        break;
                                                                                                                    case 2063725103:
                                                                                                                        break label1033;
                                                                                                                }
                                                                                                            }

                                                                                                            try {
                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var91
                                                                                                                    )
                                                                                                                    != 189610742
                                                                                                                    )
                                                                                                                 {
                                                                                                                    throw null;
                                                                                                                }

                                                                                                                throw new RuntimeException();
                                                                                                            } catch (RuntimeException var104) {
                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                    var91
                                                                                                                )) {
                                                                                                                    case -1018164534:
                                                                                                                        var91 = 903752831
                                                                                                                            ^ var91;
                                                                                                                        break;
                                                                                                                    case -241513976:
                                                                                                                        var91 = m1035(
                                                                                                                            var91,
                                                                                                                            1938256999
                                                                                                                        );
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "Error in hash"
                                                                                                                        );
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var91
                                                                                                                    )
                                                                                                                    != 1839294771
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1353;
                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var91
                                                                                                                    )) {
                                                                                                                        case 76380877:
                                                                                                                            var91 ^= 1881457591;
                                                                                                                            continue label1347;
                                                                                                                        case 298790413:
                                                                                                                        default:
                                                                                                                            break label1369;
                                                                                                                        case 569088345:
                                                                                                                            continue label1347;
                                                                                                                        case 1640945901:
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            var91 = m1035(
                                                                                                                var91,
                                                                                                                1176657557
                                                                                                            );
                                                                                                            EntityLivingBase var30 = var10;
                                                                                                            byte var31 = (byte)((var30.isDead) ? 1 : 0);
                                                                                                            if (var31
                                                                                                                == (
                                                                                                                    153708811
                                                                                                                        ^ var91
                                                                                                                )) {
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var91
                                                                                                                    )
                                                                                                                    != 1229670488
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1507;
                                                                                                                }

                                                                                                                var91 = 212582580
                                                                                                                    ^ var91;
                                                                                                                EntityLivingBase var32 = var10;
                                                                                                                int var33 = var32.deathTime;
                                                                                                                if (var33
                                                                                                                    <= (
                                                                                                                        92449215
                                                                                                                            ^ var91
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var91
                                                                                                                        )
                                                                                                                        != 739593720
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1355;
                                                                                                                    }

                                                                                                                    var91 = 862060634
                                                                                                                        ^ var91;
                                                                                                                    EntityLivingBase var34 = var10;
                                                                                                                    float var35 = var34.getHealth();
                                                                                                                    float var83 = 0.0F;
                                                                                                                    float var217;
                                                                                                                    int var36 = (
                                                                                                                                var217 = var35
                                                                                                                                    - var83
                                                                                                                            )
                                                                                                                            == 0.0F
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var217
                                                                                                                                    < 0.0F
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var36
                                                                                                                        <= (
                                                                                                                            920693221
                                                                                                                                ^ var91
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var91
                                                                                                                            )
                                                                                                                            != -1224388823
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1530;
                                                                                                                        }

                                                                                                                        var91 = 1833154732
                                                                                                                            ^ var91;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var91
                                                                                                                            )
                                                                                                                            != -585594294
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -585594294
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var91
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        1948473258
                                                                                                                                            ^ var91
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var169 = 1981218519
                                                                                                                                ^ var91;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var91 = 16297545
                                                                                                                            ^ var91;

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var91
                                                                                                                                )
                                                                                                                                != 16881995
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new RuntimeException();
                                                                                                                        } catch (RuntimeException var103) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var91
                                                                                                                            )) {
                                                                                                                                case -2020799735:
                                                                                                                                    var91 = 190035658
                                                                                                                                        ^ var91;
                                                                                                                                    break;
                                                                                                                                case -622987262:
                                                                                                                                    var91 = m1035(
                                                                                                                                        var91,
                                                                                                                                        1626974379
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IOException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var91
                                                                                                                                )
                                                                                                                                != -586105511
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1506;
                                                                                                                            }

                                                                                                                            var91 = m1035(
                                                                                                                                var91,
                                                                                                                                640874810
                                                                                                                            );
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var91 = m1035(
                                                                                                                            var91,
                                                                                                                            1622630470
                                                                                                                        );
                                                                                                                        EntityLivingBase var37 = var10;
                                                                                                                        byte var38 = (byte)((var37 instanceof EntityArmorStand) ? 1 : 0);
                                                                                                                        if (var38
                                                                                                                            == (
                                                                                                                                1448593827
                                                                                                                                    ^ var91
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var91
                                                                                                                                )
                                                                                                                                != -1296151270
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -1296151270
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1081472610
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var168 = 1478337204
                                                                                                                                    ^ var91;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var91 = 582094058
                                                                                                                                ^ var91;
                                                                                                                            EntityLivingBase var39 = var10;
                                                                                                                            byte var40 = (byte)((var39 instanceof EntityBat) ? 1 : 0);
                                                                                                                            if (var40
                                                                                                                                != (
                                                                                                                                    1961215305
                                                                                                                                        ^ var91
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var91
                                                                                                                                    )
                                                                                                                                    != -1490146741
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1505;
                                                                                                                                }

                                                                                                                                var91 = 1153410240
                                                                                                                                    ^ var91;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var91
                                                                                                                                    )
                                                                                                                                    != -2100097975
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1355;
                                                                                                                                }

                                                                                                                                label1018:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var91
                                                                                                                                    )) {
                                                                                                                                        case 142772910:
                                                                                                                                            break;
                                                                                                                                        case 229584035:
                                                                                                                                            var91 ^= 723567758;
                                                                                                                                        case 1441672250:
                                                                                                                                            break label1018;
                                                                                                                                        case 1925248586:
                                                                                                                                        default:
                                                                                                                                            break label1504;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != 87917767
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                } catch (IOException var102) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var91
                                                                                                                                    )) {
                                                                                                                                        case -606787528:
                                                                                                                                            var91 = 2093138902
                                                                                                                                                ^ var91;
                                                                                                                                            break;
                                                                                                                                        case 1029673611:
                                                                                                                                            var91 = 1283200
                                                                                                                                                ^ var91;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != 1036203659
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 1036203659
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    593070272
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var167 = 1473091980
                                                                                                                                            ^ var91;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case 150282380:
                                                                                                                                                var91 ^= 2049476672;
                                                                                                                                            case 211560205:
                                                                                                                                                continue label1347;
                                                                                                                                            case 1362566736:
                                                                                                                                            default:
                                                                                                                                                break label1503;
                                                                                                                                            case 2032491490:
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var91 = 340092845
                                                                                                                                    ^ var91;
                                                                                                                                EntityLivingBase var41 = var10;
                                                                                                                                byte var42 = (byte)((var41 instanceof EntityPlayer) ? 1 : 0);
                                                                                                                                if (var42
                                                                                                                                    != (
                                                                                                                                        1621140196
                                                                                                                                            ^ var91
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != 84219683
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 84219683
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    211074047
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var145 = 2023656710
                                                                                                                                            ^ var91;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var91 = 541400276
                                                                                                                                        ^ var91;
                                                                                                                                    EntityLivingBase var67 = var10;
                                                                                                                                    EntityPlayer var68 = (EntityPlayer)var67;
                                                                                                                                    EntityPlayer var11 = var68;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != 120451458
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 120451458
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1703804949
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var144 = 880172162
                                                                                                                                            ^ var91;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var91 = 1299481567
                                                                                                                                        ^ var91;
                                                                                                                                    EntityPlayer var69 = var11;
                                                                                                                                    byte var70 = (byte)((var69.isInvisible()) ? 1 : 0);
                                                                                                                                    if (var70
                                                                                                                                        != (
                                                                                                                                            227622383
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 1820979064
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        != 1820979064
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        612225066
                                                                                                                                                            ^ var91
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var136 = 2039669899
                                                                                                                                                ^ var91;
                                                                                                                                            throw new RuntimeException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var91 = 1401611531
                                                                                                                                            ^ var91;
                                                                                                                                        byte var71 = (byte)((par2) ? 1 : 0);
                                                                                                                                        if (var71
                                                                                                                                            == (
                                                                                                                                                1578883300
                                                                                                                                                    ^ var91
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != -253835486
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != 1306210281
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            2025730004
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var134 = 811169551
                                                                                                                                                            ^ var91;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                == -253835486
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    227620714
                                                                                                                                                                        ^ var91
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var134 = 694410742
                                                                                                                                                                ^ var91;
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var91 = 291286158
                                                                                                                                                ^ var91;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 2050728786
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1507;
                                                                                                                                            }

                                                                                                                                            var91 = m1035(
                                                                                                                                                var91,
                                                                                                                                                888564724
                                                                                                                                            );

                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 262625011
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                            } catch (IllegalAccessException var100) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var91
                                                                                                                                                )) {
                                                                                                                                                    case -578224909:
                                                                                                                                                        var91 = 884278874
                                                                                                                                                            ^ var91;
                                                                                                                                                        break;
                                                                                                                                                    case 1023254304:
                                                                                                                                                        var91 = 1218161184
                                                                                                                                                            ^ var91;
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 2015415842
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != 2015415842
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                779398661
                                                                                                                                                                    ^ var91
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var10000 = 1343907390
                                                                                                                                                        ^ var91;
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    1385494357
                                                                                                                                                );
                                                                                                                                                continue;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        var91 = m1035(
                                                                                                                                            var91,
                                                                                                                                            1824340291
                                                                                                                                        );
                                                                                                                                    } else {
                                                                                                                                        var91 = m1035(
                                                                                                                                            var91,
                                                                                                                                            1060625480
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    EntityPlayer var72 = var11;
                                                                                                                                    byte var73 = (byte)((Teams.isSameTeam(
                                                                                                                                        var72
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var73
                                                                                                                                        != (
                                                                                                                                            849797543
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -1791554247
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1503;
                                                                                                                                        }

                                                                                                                                        var91 ^= 1539543572;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 1261149595
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1357;
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case 204798287:
                                                                                                                                                    var91 ^= 901622203;
                                                                                                                                                case 2144095168:
                                                                                                                                                    try {
                                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != 65305271
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            throw null;
                                                                                                                                                        }

                                                                                                                                                        throw new RuntimeException();
                                                                                                                                                    } catch (RuntimeException var93) {
                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                            var91
                                                                                                                                                        )) {
                                                                                                                                                            case -423178174:
                                                                                                                                                                var91 ^= 2009124331;
                                                                                                                                                                break;
                                                                                                                                                            case 1306210281:
                                                                                                                                                                var91 ^= 44266014;
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "Error in hash"
                                                                                                                                                                );
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            == 1489026841
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var91 = m1035(
                                                                                                                                                                var91,
                                                                                                                                                                914946418
                                                                                                                                                            );
                                                                                                                                                            continue label1347;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                case 1623084117:
                                                                                                                                                default:
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != 1489026841
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                361550288
                                                                                                                                                                    ^ var91
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var143 = 1298061975
                                                                                                                                                        ^ var91;
                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                case 2138570055:
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var91 = m1035(
                                                                                                                                        var91,
                                                                                                                                        635053330
                                                                                                                                    );
                                                                                                                                    EntityPlayer var74 = var11;
                                                                                                                                    byte var75 = (byte)((TeamUtils.isFriend(
                                                                                                                                        var74
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var75
                                                                                                                                        != (
                                                                                                                                            394052789
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -1142544984
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1506;
                                                                                                                                        }

                                                                                                                                        var91 ^= 1157639525;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -1813557630
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1351;
                                                                                                                                        }

                                                                                                                                        var91 = 1901206212
                                                                                                                                            ^ var91;

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 69916120
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                        } catch (IllegalAccessException var99) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case -1582391078:
                                                                                                                                                    var91 = m1035(
                                                                                                                                                        var91,
                                                                                                                                                        494065989
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case 427268257:
                                                                                                                                                    var91 = 1785331274
                                                                                                                                                        ^ var91;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 1245211378
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != 1397375651
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1627992857
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var141 = 1149428848
                                                                                                                                                            ^ var91;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                == 1245211378
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    1622781723
                                                                                                                                                                        ^ var91
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var141 = 1820515294
                                                                                                                                                                ^ var91;
                                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )) {
                                                                                                                                                    case 234479777:
                                                                                                                                                        var91 ^= 1423434703;
                                                                                                                                                    case 554896551:
                                                                                                                                                        continue label1347;
                                                                                                                                                    case 1169301261:
                                                                                                                                                    default:
                                                                                                                                                        break label1368;
                                                                                                                                                    case 2070797953:
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var91 = m1035(
                                                                                                                                        var91,
                                                                                                                                        965964841
                                                                                                                                    );
                                                                                                                                    EntityPlayer var76 = var11;
                                                                                                                                    byte var77 = (byte)((AntiBot.isBot(
                                                                                                                                        var76
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var77
                                                                                                                                        != (
                                                                                                                                            787460252
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 2004714721
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1359;
                                                                                                                                        }

                                                                                                                                        var91 ^= 1049324377;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -2094604760
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        != -2094604760
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        1919913329
                                                                                                                                                            ^ var91
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var140 = 121940997
                                                                                                                                                ^ var91;
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        label1060:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case 264468905:
                                                                                                                                                    var91 ^= 290197082;
                                                                                                                                                    break label1060;
                                                                                                                                                case 982871746:
                                                                                                                                                default:
                                                                                                                                                    break label1506;
                                                                                                                                                case 1728649653:
                                                                                                                                                    break label1060;
                                                                                                                                                case 1937156940:
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 18237805
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var98) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case -979555455:
                                                                                                                                                    var91 ^= 127210336;
                                                                                                                                                    break;
                                                                                                                                                case 155626744:
                                                                                                                                                    var91 ^= 1041130383;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != -113921919
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != -113921919
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            217680411
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var139 = 691239117
                                                                                                                                                    ^ var91;
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )) {
                                                                                                                                                    case 173752217:
                                                                                                                                                        var91 ^= 582375553;
                                                                                                                                                        continue label1347;
                                                                                                                                                    case 1603981100:
                                                                                                                                                    default:
                                                                                                                                                        break label1385;
                                                                                                                                                    case 1666343449:
                                                                                                                                                        continue label1347;
                                                                                                                                                    case 2017429499:
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var91 = 408371949
                                                                                                                                        ^ var91;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -1245211767
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1504;
                                                                                                                                    }

                                                                                                                                    var91 = m1035(
                                                                                                                                        var91,
                                                                                                                                        1855487072
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 180308832
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                    } catch (IllegalAccessException var92) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case -1056673654:
                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    12459135
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 1565291153:
                                                                                                                                                var91 = 1932991548
                                                                                                                                                    ^ var91;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -990604430
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1356;
                                                                                                                                    }

                                                                                                                                    label1325:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case 102568058:
                                                                                                                                                break label1325;
                                                                                                                                            case 196305707:
                                                                                                                                                var91 ^= 228616146;
                                                                                                                                                break label1325;
                                                                                                                                            case 769615637:
                                                                                                                                                break;
                                                                                                                                            case 815113099:
                                                                                                                                            default:
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != -1056673654
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            1048325189
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var137 = 719100068
                                                                                                                                                    ^ var91;
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    label1409: {
                                                                                                                                        label1318:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case 188177209:
                                                                                                                                                    var91 ^= 604447109;
                                                                                                                                                case 1044049980:
                                                                                                                                                    break label1318;
                                                                                                                                                case 1325435234:
                                                                                                                                                default:
                                                                                                                                                    break label1352;
                                                                                                                                                case 1821229958:
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        EntityLivingBase var43 = var10;
                                                                                                                                        byte var44 = (byte)((var43 instanceof EntityAnimal) ? 1 : 0);
                                                                                                                                        if (var44
                                                                                                                                            == (
                                                                                                                                                1151828833
                                                                                                                                                    ^ var91
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 624696074
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1361;
                                                                                                                                            }

                                                                                                                                            var91 = 1331041248
                                                                                                                                                ^ var91;
                                                                                                                                            EntityLivingBase var45 = var10;
                                                                                                                                            byte var46 = (byte)((var45 instanceof EntityVillager) ? 1 : 0);
                                                                                                                                            if (var46
                                                                                                                                                == (
                                                                                                                                                    200380545
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 1603044360
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != 1603044360
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                1353287936
                                                                                                                                                                    ^ var91
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var150 = 1900837858
                                                                                                                                                        ^ var91;
                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var91 = 314690514
                                                                                                                                                    ^ var91;
                                                                                                                                                EntityLivingBase var47 = var10;
                                                                                                                                                byte var48 = (byte)((var47 instanceof EntitySquid) ? 1 : 0);
                                                                                                                                                if (var48
                                                                                                                                                    == (
                                                                                                                                                        422599507
                                                                                                                                                            ^ var91
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var91 = 1368239780
                                                                                                                                                        ^ var91;
                                                                                                                                                    EntityLivingBase var49 = var10;
                                                                                                                                                    byte var50 = (byte)((var49 instanceof EntityMob) ? 1 : 0);
                                                                                                                                                    if (var50
                                                                                                                                                        == (
                                                                                                                                                            1220408823
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != 1173335994
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1350;
                                                                                                                                                        }

                                                                                                                                                        var91 = 1942932690
                                                                                                                                                            ^ var91;
                                                                                                                                                        EntityLivingBase var51 = var10;
                                                                                                                                                        byte var52 = (byte)((var51 instanceof EntitySlime) ? 1 : 0);
                                                                                                                                                        if (var52
                                                                                                                                                            == (
                                                                                                                                                                997407013
                                                                                                                                                                    ^ var91
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != -610678487
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var91
                                                                                                                                                                            )
                                                                                                                                                                            != -610678487
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var91
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            1542511118
                                                                                                                                                                                ^ var91
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var148 = 1248904502
                                                                                                                                                                    ^ var91;
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var91 = 1212802995
                                                                                                                                                                ^ var91;
                                                                                                                                                            EntityLivingBase var53 = var10;
                                                                                                                                                            byte var54 = (byte)((var53 instanceof EntityIronGolem) ? 1 : 0);
                                                                                                                                                            if (var54
                                                                                                                                                                == (
                                                                                                                                                                    1933237910
                                                                                                                                                                        ^ var91
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var91
                                                                                                                                                                    )) {
                                                                                                                                                                        case 256015480:
                                                                                                                                                                            var91 ^= 1856647175;
                                                                                                                                                                            continue label1347;
                                                                                                                                                                        case 867667047:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1364;
                                                                                                                                                                        case 1718128091:
                                                                                                                                                                            continue label1347;
                                                                                                                                                                        case 1853605352:
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != -1713965901
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1352;
                                                                                                                                                            }

                                                                                                                                                            var91 = 1696909775
                                                                                                                                                                ^ var91;
                                                                                                                                                        } else {
                                                                                                                                                            var91 = m1035(
                                                                                                                                                                var91,
                                                                                                                                                                762130044
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        label1288:
                                                                                                                                                        while (true) {
                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                var91
                                                                                                                                                            )) {
                                                                                                                                                                case 217072691:
                                                                                                                                                                    var91 ^= 1587798702;
                                                                                                                                                                case 271458986:
                                                                                                                                                                    break label1288;
                                                                                                                                                                case 1966795138:
                                                                                                                                                                    break;
                                                                                                                                                                case 2142230541:
                                                                                                                                                                default:
                                                                                                                                                                    break label1362;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    byte var55 = (byte)((par1) ? 1 : 0);
                                                                                                                                                    if (var55
                                                                                                                                                        == (
                                                                                                                                                            371070809
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != -1326400824
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1504;
                                                                                                                                                        }

                                                                                                                                                        var91 ^= 1197492358;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            != -1947009286
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1355;
                                                                                                                                                        }

                                                                                                                                                        var91 = 605094575
                                                                                                                                                            ^ var91;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != 59224166
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                                        } catch (IllegalAccessException var94) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var91
                                                                                                                                                            )) {
                                                                                                                                                                case -1464341095:
                                                                                                                                                                    var91 = 599948327
                                                                                                                                                                        ^ var91;
                                                                                                                                                                    break;
                                                                                                                                                                case -1418007677:
                                                                                                                                                                    var91 = 1673256164
                                                                                                                                                                        ^ var91;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != -1230762848
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var91
                                                                                                                                                                            )
                                                                                                                                                                            != -1230762848
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var91
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            1776669375
                                                                                                                                                                                ^ var91
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var149 = 1176527225
                                                                                                                                                                    ^ var91;
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var91 = 189034245
                                                                                                                                                                ^ var91;
                                                                                                                                                            continue;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var91 = 1126228709
                                                                                                                                                        ^ var91;
                                                                                                                                                    break label1409;
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != -914171240
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    while (true) {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var91
                                                                                                                                                                )
                                                                                                                                                                != 1029673611
                                                                                                                                                        ) {
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var91
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                666965133
                                                                                                                                                                    ^ var91
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            int var146 = 1648661740
                                                                                                                                                                ^ var91;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var91
                                                                                                                                                                    )
                                                                                                                                                                    == -914171240
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var91
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        775645803
                                                                                                                                                                            ^ var91
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var146 = 1358549559
                                                                                                                                                                    ^ var91;
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                var91 = 57421814
                                                                                                                                                    ^ var91;
                                                                                                                                            } else {
                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    296608804
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            label1310:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )) {
                                                                                                                                                    case 84199980:
                                                                                                                                                        var91 ^= 1593571268;
                                                                                                                                                        break label1310;
                                                                                                                                                    case 154978613:
                                                                                                                                                    default:
                                                                                                                                                        break label1356;
                                                                                                                                                    case 288317862:
                                                                                                                                                        break label1310;
                                                                                                                                                    case 1037912541:
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        byte var66 = (byte)((par0) ? 1 : 0);
                                                                                                                                        if (var66
                                                                                                                                            == (
                                                                                                                                                442266789
                                                                                                                                                    ^ var91
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != -756832984
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1361;
                                                                                                                                            }

                                                                                                                                            var91 ^= 358419900;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 2014038216
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1352;
                                                                                                                                            }

                                                                                                                                            var91 = 1769712035
                                                                                                                                                ^ var91;

                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 109941266
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new RuntimeException();
                                                                                                                                            } catch (RuntimeException var101) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var91
                                                                                                                                                )) {
                                                                                                                                                    case -1368104621:
                                                                                                                                                        var91 = m1035(
                                                                                                                                                            var91,
                                                                                                                                                            222300553
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    case 869696979:
                                                                                                                                                        var91 = m1035(
                                                                                                                                                            var91,
                                                                                                                                                            519329049
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != -999019237
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1352;
                                                                                                                                                }

                                                                                                                                                var91 ^= 1696492338;
                                                                                                                                                continue;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        label1297:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case 41610303:
                                                                                                                                                default:
                                                                                                                                                    break label1357;
                                                                                                                                                case 51592099:
                                                                                                                                                    var91 ^= 1331855641;
                                                                                                                                                    break label1297;
                                                                                                                                                case 417505381:
                                                                                                                                                    break;
                                                                                                                                                case 1723435074:
                                                                                                                                                    break label1297;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                byte var56 = (byte)((par3) ? 1 : 0);
                                                                                                                                if (var56
                                                                                                                                    == (
                                                                                                                                        1430189500
                                                                                                                                            ^ var91
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -1443385886
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != -423178174
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    223095450
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var154 = 25958239
                                                                                                                                                    ^ var91;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        == -1443385886
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var91
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1072225842
                                                                                                                                                                ^ var91
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var154 = 537263324
                                                                                                                                                        ^ var91;
                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var91 = 567108502
                                                                                                                                        ^ var91;
                                                                                                                                    Minecraft var57 = f1196;
                                                                                                                                    EntityPlayerSP var58 = var57.thePlayer;
                                                                                                                                    EntityLivingBase var84 = var10;
                                                                                                                                    byte var59 = (byte)((var58.canEntityBeSeen(
                                                                                                                                        var84
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var59
                                                                                                                                        == (
                                                                                                                                            1962120746
                                                                                                                                                ^ var91
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -1482903213
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1505;
                                                                                                                                        }

                                                                                                                                        var91 = 1052834134
                                                                                                                                            ^ var91;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 1369144290
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1352;
                                                                                                                                        }

                                                                                                                                        var91 = m1035(
                                                                                                                                            var91,
                                                                                                                                            1141928519
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != 191104641
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                        } catch (IllegalAccessException var95) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var91
                                                                                                                                            )) {
                                                                                                                                                case -498931367:
                                                                                                                                                    var91 = 1263276327
                                                                                                                                                        ^ var91;
                                                                                                                                                    break;
                                                                                                                                                case 1897458136:
                                                                                                                                                    var91 = 2032619831
                                                                                                                                                        ^ var91;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != -1205706653
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1352;
                                                                                                                                            }

                                                                                                                                            var91 ^= 1788125853;
                                                                                                                                            continue;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var91 = m1035(
                                                                                                                                        var91,
                                                                                                                                        1034954344
                                                                                                                                    );
                                                                                                                                } else {
                                                                                                                                    var91 = 477971966
                                                                                                                                        ^ var91;
                                                                                                                                }

                                                                                                                                EntityLivingBase var60 = var10;
                                                                                                                                double var61 = RotationUtils.distanceToEntity(
                                                                                                                                    var60
                                                                                                                                );
                                                                                                                                float var6 = par4;
                                                                                                                                double var88 = var6;
                                                                                                                                double var218;
                                                                                                                                int var63 = (
                                                                                                                                            var218 = var61
                                                                                                                                                - var88
                                                                                                                                        )
                                                                                                                                        == 0.0
                                                                                                                                    ? 0
                                                                                                                                    : (
                                                                                                                                        var218
                                                                                                                                                < 0.0
                                                                                                                                            ? -1
                                                                                                                                            : 1
                                                                                                                                    );
                                                                                                                                if (var63
                                                                                                                                    > (
                                                                                                                                        1229172802
                                                                                                                                            ^ var91
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != 1243447826
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var91
                                                                                                                                                    )
                                                                                                                                                    != 1243447826
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var91
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    626527121
                                                                                                                                                        ^ var91
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var158 = 1300143331
                                                                                                                                            ^ var91;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var91 = 1950319896
                                                                                                                                        ^ var91;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -337532207
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1431;
                                                                                                                                    }

                                                                                                                                    var91 = 1819698085
                                                                                                                                        ^ var91;

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 218388868
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                    } catch (IllegalAccessException var96) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case -2106138301:
                                                                                                                                                var91 = 1770272179
                                                                                                                                                    ^ var91;
                                                                                                                                                break;
                                                                                                                                            case -2007844870:
                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    1220591460
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != -833139496
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1530;
                                                                                                                                        }

                                                                                                                                        var91 ^= 73008906;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    var91 = 1480937735
                                                                                                                                        ^ var91;
                                                                                                                                    ArrayList var64 = var7;
                                                                                                                                    EntityLivingBase var85 = var10;
                                                                                                                                    boolean var65 = var64.add(
                                                                                                                                        var85
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -2009658840
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1506;
                                                                                                                                    }

                                                                                                                                    var91 ^= 97687464;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var91
                                                                                                                                        )
                                                                                                                                        != -1499220120
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1506;
                                                                                                                                    }

                                                                                                                                    label1043:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case 140227263:
                                                                                                                                                var91 ^= 1916026870;
                                                                                                                                                break label1043;
                                                                                                                                            case 160657589:
                                                                                                                                            default:
                                                                                                                                                break label1359;
                                                                                                                                            case 1497019824:
                                                                                                                                                break;
                                                                                                                                            case 1596125464:
                                                                                                                                                break label1043;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 122874692
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IOException();
                                                                                                                                    } catch (IOException var97) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var91
                                                                                                                                        )) {
                                                                                                                                            case 922896603:
                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    1157512855
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 1397375651:
                                                                                                                                                var91 = m1035(
                                                                                                                                                    var91,
                                                                                                                                                    1215774680
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var91
                                                                                                                                            )
                                                                                                                                            != 284408929
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1362;
                                                                                                                                        }

                                                                                                                                        var91 = m1035(
                                                                                                                                            var91,
                                                                                                                                            1066309917
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var91 = 1271342898
                                                                                                                                ^ var91;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    var91 = 403851054
                                                                                                                        ^ var91;
                                                                                                                }
                                                                                                            } else {
                                                                                                                var91 = m1035(
                                                                                                                    var91,
                                                                                                                    347703194
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        != 926048523
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    == (
                                                                                                        1010656004
                                                                                                            ^ var91
                                                                                                    )) {
                                                                                                    int var184 = 1719035520
                                                                                                        ^ var91;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == 1711795009
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == (
                                                                                                                1638005303
                                                                                                                    ^ var91
                                                                                                            )) {
                                                                                                        var184 = 1154055138
                                                                                                            ^ var91;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                == -498931367
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                == (
                                                                                                                    575557315
                                                                                                                        ^ var91
                                                                                                                )) {
                                                                                                            var184 = 956435269
                                                                                                                ^ var91;
                                                                                                            throw new IOException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    != 351965600
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == (258264672 ^ var91)) {
                                                                                                int var214 = 18593243
                                                                                                    ^ var91;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        == -337532207
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        == (
                                                                                                            1858588845
                                                                                                                ^ var91
                                                                                                        )) {
                                                                                                    var214 = 1234525235
                                                                                                        ^ var91;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == -1464447919
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == (
                                                                                                                99317715
                                                                                                                    ^ var91
                                                                                                            )) {
                                                                                                        var214 = 1730990999
                                                                                                            ^ var91;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                != 1173335994
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            == (1579454360 ^ var91)) {
                                                                                            int var210 = 2078596063
                                                                                                ^ var91;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    == 1907632323
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    == (
                                                                                                        383364955
                                                                                                            ^ var91
                                                                                                    )) {
                                                                                                var210 = 1529233782
                                                                                                    ^ var91;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            != -1813557630
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == (1071468399 ^ var91)) {
                                                                                        int var208 = 2100894695 ^ var91;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == -326667128
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == (1245885694 ^ var91)
                                                                                            )
                                                                                         {
                                                                                            var208 = 1896919453 ^ var91;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        != 2014038216
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var91
                                                                                    )
                                                                                    == (234073648 ^ var91)) {
                                                                                    int var201 = 453607405 ^ var91;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            == -1205706653
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            == (1186481595 ^ var91)) {
                                                                                        var201 = 1732346528 ^ var91;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == -999019237
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == (877197001 ^ var91)) {
                                                                                            var201 = 618638572 ^ var91;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    == 1369144290
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var91
                                                                                                    )
                                                                                                    == (
                                                                                                        1335294282
                                                                                                            ^ var91
                                                                                                    )) {
                                                                                                var201 = 1043772188
                                                                                                    ^ var91;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        == 157270576
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var91
                                                                                                        )
                                                                                                        == (
                                                                                                            1787549791
                                                                                                                ^ var91
                                                                                                        )) {
                                                                                                    var201 = 445138653
                                                                                                        ^ var91;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == -2106138301
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var91
                                                                                                            )
                                                                                                            == (
                                                                                                                207276378
                                                                                                                    ^ var91
                                                                                                            )) {
                                                                                                        var201 = 68499387
                                                                                                            ^ var91;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                == -1713965901
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var91
                                                                                                                )
                                                                                                                == (
                                                                                                                    2008706166
                                                                                                                        ^ var91
                                                                                                                )) {
                                                                                                            var201 = 484449753
                                                                                                                ^ var91;
                                                                                                            throw new IllegalAccessException();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                    != 1839294771
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                != (1469528440 ^ var91)
                                                                        );

                                                                        int var177 = 505135223 ^ var91;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                != -622987262
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            == (1991445775 ^ var91)) {
                                                                            int var174 = 2110466801 ^ var91;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                    == 1229670488
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var91
                                                                                    )
                                                                                    == (1377703862 ^ var91)) {
                                                                                var174 = 1743046482 ^ var91;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == 2050728786
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == (437439648 ^ var91)) {
                                                                                    var174 = 1646755897 ^ var91;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            != 739593720
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                        == (1752776964 ^ var91)) {
                                                                        int var170 = 1436031619 ^ var91;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == -1947009286
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == (855283381 ^ var91)) {
                                                                            var170 = 786676863 ^ var91;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                    == -241513976
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var91
                                                                                    )
                                                                                    == (1935814716 ^ var91)) {
                                                                                var170 = 355873219 ^ var91;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == -2100097975
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == (1949253601 ^ var91)) {
                                                                                    var170 = 721436179 ^ var91;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                        != -979555455
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                    == (2103268196 ^ var91)) {
                                                                    int var151 = 1979397878 ^ var91;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            == -1464341095
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            == (1091790265 ^ var91)) {
                                                                        var151 = 302558502 ^ var91;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == -990604430
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == (1506830128 ^ var91)) {
                                                                            var151 = 472050722 ^ var91;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != 1261149595
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                != (62050945 ^ var91)
                                                        );

                                                        int var159 = 674250481 ^ var91;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -2009658840) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                            == (256871149 ^ var91)) {
                                                            int var192 = 1541378071 ^ var91;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -2007844870
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                    == (1606945760 ^ var91)) {
                                                                var192 = 102797209 ^ var91;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                        == -49739958
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                        == (1133053018 ^ var91)) {
                                                                    var192 = 1370022078 ^ var91;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            == -1142544984
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                            == (1383244188 ^ var91)) {
                                                                        var192 = 298222506 ^ var91;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == -1018164534
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                == (1973498404 ^ var91)) {
                                                                            var192 = 1179903802 ^ var91;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                                                    == -1499220120
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var91
                                                                                    )
                                                                                    == (345729440 ^ var91)) {
                                                                                var192 = 386167314 ^ var91;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == 1565291153
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var91
                                                                                        )
                                                                                        == (1282687267 ^ var91)) {
                                                                                    var192 = 893740807 ^ var91;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            == 1352388371
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var91
                                                                                            )
                                                                                            == (1206787007 ^ var91)) {
                                                                                        var192 = 66172740 ^ var91;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == -586105511
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var91
                                                                                                )
                                                                                                == (1601272781 ^ var91)
                                                                                            )
                                                                                         {
                                                                                            var192 = 1104319912 ^ var91;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != 2004714721) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != (631584166 ^ var91)
                                                );

                                                int var156 = 832062966 ^ var91;
                                                throw new IllegalAccessException("double");
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -1482903213) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1589740686 ^ var91)) {
                                                    int var178 = 1617545982 ^ var91;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -1490146741
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                            == (1908481352 ^ var91)) {
                                                        var178 = 1655686364 ^ var91;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -756832984) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1149765235 ^ var91)) {
                                                int var160 = 1494104999 ^ var91;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == 624696074
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (2003031496 ^ var91)
                                                    )
                                                 {
                                                    var160 = 374888175 ^ var91;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == 809322811
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91)
                                                            == (41057274 ^ var91)) {
                                                        var160 = 1829280887 ^ var91;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != 284408929) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != (2108292704 ^ var91));

                                    int var157 = 696234355 ^ var91;
                                    throw new RuntimeException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -1326400824) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1468214347 ^ var91)) {
                                        int var163 = 1825974910 ^ var91;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -1245211767
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1666257650 ^ var91)) {
                                            var163 = 25201936 ^ var91;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != 1439521129) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != (262064321 ^ var91));

                            int var213 = 611535485 ^ var91;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != 1897458136) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (939282253 ^ var91)) {
                                int var165 = 954569619 ^ var91;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -1791554247
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (761185591 ^ var91)) {
                                    var165 = 747396477 ^ var91;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -833139496) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (825218650 ^ var91)) {
                            int var187 = 781770536 ^ var91;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -578224909
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (942813414 ^ var91)) {
                                var187 = 1672063172 ^ var91;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == -1224388823
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1375409435 ^ var91)) {
                                    var187 = 43029538 ^ var91;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -1582391078) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (858488947 ^ var91)) {
                        int var181 = 374276772 ^ var91;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == 2019146994
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1632982800 ^ var91)) {
                            var181 = 576155829 ^ var91;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == 155626744
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (75940745 ^ var91)) {
                                var181 = 511111825 ^ var91;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -1054425783) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1899097720 ^ var91)) {
                    int var190 = 1768732720 ^ var91;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == 635741627
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) == (1658490044 ^ var91)) {
                        var190 = 306597375 ^ var91;
                        throw new IOException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != -1551306318) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var91) != (1962083856 ^ var91));

        int var138 = 1782241357 ^ var91;
        throw new IllegalAccessException("double");
    }

    public static boolean isEntityWithinRange(EntityLivingBase par0, float par1) {
        int var11 = 183651686 ^ 948254834 ^ 844036843;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 30179320) {
            var11 = 1066878642 ^ var11;
            EntityLivingBase var2 = par0;
            double var4 = RotationUtils.distanceToEntity(var2);
            float var3 = par1;
            double var8 = var3;
            double var25;
            int var6 = (var25 = var4 - var8) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
            if (var6 > (1068419405 ^ var11)) {
                var11 = m1035(var11, 1029016024);
                byte var26 = (byte)(50020501 ^ var11);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 400164008) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 400164008) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1639863472 ^ var11));

                    int var24 = 868246294 ^ var11;
                    throw new IOException("double");
                } else {
                    var11 = 87373108 ^ var11;
                    return (var26 != 0);
                }
            } else {
                label100:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -42579351) {
                    var11 ^= 565264522;
                    byte var7 = (byte)(505383366 ^ var11);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -251900360) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -251900360) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (468323375 ^ var11));

                        int var23 = 1087834561 ^ var11;
                        throw new RuntimeException("double");
                    }

                    label107:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                            case 77927896:
                            default:
                                break label100;
                            case 173868270:
                                var11 ^= 186309994;
                            case 1242989676:
                                break label107;
                            case 1301353244:
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 146424074) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var12) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                            case -1473600152:
                                var11 = 599153747 ^ var11;
                                break;
                            case 1740901201:
                                var11 = 441158036 ^ var11;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1248311311) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1248311311) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (88579238 ^ var11));

                            int var21 = 1843820444 ^ var11;
                            throw new IllegalAccessException("double");
                        }

                        var11 = 830307679 ^ var11;
                        return (var7 != 0);
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -42579351) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1009585939 ^ var11));

                int var22 = 1058834180 ^ var11;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1473600152) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1536749487 ^ var11)) {
                    int var10000 = 58623218 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 30179320
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1635137587 ^ var11)) {
                        var10000 = 1257084485 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1740901201
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1522255381 ^ var11)) {
                            var10000 = 1267082587 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1047768328
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1489654704 ^ var11)) {
                                var10000 = 130071859 ^ var11;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1200[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1200[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1200[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1200[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1200[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1200[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1200[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1200[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1200[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1200[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1200[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1200[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1200[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1200[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1200[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1200[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1200[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var6 = 232618302 ^ 1808349103 ^ Integer.parseInt("2029989809");
        int var3 = new Random(4551526988135691721L).nextInt();
        f1197 = 934311045 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -145028864) {
            var6 = 1172971993 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f1196 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -670431286) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1226780060 ^ var6)) {
                    int var10000 = 1652985747 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -145028864
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1986245331 ^ var6)) {
                        var10000 = 2130110469 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String hpilbinqfg(byte[] par0, int par1) {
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
            byte[] var27 = f1199;
            int var31 = var7;
            byte[] var34 = f1199;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1034() {
        return new byte[]{
            91,
            112,
            37,
            105,
            108,
            12,
            68,
            121,
            35,
            15,
            91,
            16,
            84,
            100,
            116,
            90,
            85,
            109,
            76,
            114,
            15,
            69,
            58,
            73,
            36,
            17,
            81,
            28,
            1,
            76,
            90,
            55,
            4,
            42,
            119,
            118,
            90,
            58,
            39,
            33,
            91,
            45,
            99,
            121,
            9,
            40,
            46,
            67,
            50,
            90,
            117,
            80,
            43,
            26,
            16,
            28,
            18,
            76,
            79,
            23,
            106,
            76,
            16,
            13,
            114,
            103,
            39,
            92,
            23,
            65,
            51,
            82,
            24,
            59,
            95,
            69,
            121,
            109,
            74,
            36,
            63,
            115,
            34,
            73,
            29,
            78,
            111,
            19,
            115,
            49,
            23,
            5,
            47,
            56,
            4,
            82,
            119,
            83,
            15,
            122,
            3,
            94,
            64,
            101,
            86
        };
    }

    private static int m1035(int par0, int par1) {
        return par1 ^ par0;
    }
}
