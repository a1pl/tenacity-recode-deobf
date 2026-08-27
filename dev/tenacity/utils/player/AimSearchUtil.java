package dev.tenacity.utils.player;

import dev.tenacity.utils.client.addons.rise.RotationUtils;
import dev.tenacity.utils.player.BlockUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AimSearchUtil {
    private static final Minecraft f708;
    private static int f709;
    private transient int f710;
    private static String[] f711 = new String[15];

    private AimSearchUtil() {
        super();
        int var4 = 1760009619 ^ 210486459;
        
        
        var4 = m507(var4, 2058002136);
        var4 = 1718569676 ^ 365291631 ^ Integer.parseInt("1835820371");
        this.f710 = 452135225 ^ f709;
        var4 = 1147081123 ^ var4;
        var4 = 948609588 ^ var4;
    }

    public static AimSearchUtil.AimResult searchRotation(
        ItemStack par0,
        BlockPos par1,
        Vec3 par2,
        double par3,
        float par4,
        float par5,
        boolean par6,
        boolean par7,
        int par8
    ) {
        int var437;
        label1720: {
            label1583: {
                label1582: {
                    label1581: {
                        label1580: {
                            label1579: {
                                label1578: {
                                    label1577: {
                                        label1707: {
                                            label1575: {
                                                label1574: {
                                                    label1573: {
                                                        label1572: {
                                                            label1571: {
                                                                label1570: {
                                                                    label1569: {
                                                                        label1568: {
                                                                            label1567: {
                                                                                label1566: {
                                                                                    label1565: {
                                                                                        label1564: {
                                                                                            label1563: {
                                                                                                label1562: {
                                                                                                    label1561: {
                                                                                                        label1560: {
                                                                                                            label1559: {
                                                                                                                label1558: {
                                                                                                                    label1633: {
                                                                                                                        var437 = 1531327790
                                                                                                                            ^ 2136925730
                                                                                                                            ^ 1553083516;
                                                                                                                        label1539:
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == -1000866941
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var437 = 1547665885
                                                                                                                                ^ var437;
                                                                                                                            double var10 = 0.05;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 632026473
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1633;
                                                                                                                            }

                                                                                                                            var437 = 891500414
                                                                                                                                ^ var437;
                                                                                                                            double var45 = 0.2;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -1934471528
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1558;
                                                                                                                            }

                                                                                                                            var437 = 1382329786
                                                                                                                                ^ var437;
                                                                                                                            double var47 = 0.020000000000000004;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 529998666
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1559;
                                                                                                                            }

                                                                                                                            var437 = 1886896142
                                                                                                                                ^ var437;
                                                                                                                            double var49 = 5.0;
                                                                                                                            long var51 = Math.round(
                                                                                                                                var49
                                                                                                                            );
                                                                                                                            int var53 = (int)var51;
                                                                                                                            int var27 = var53;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -1675025607
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1675025607
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            954495464
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var569 = 1146292267
                                                                                                                                    ^ var437;
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var437 = 289490210
                                                                                                                                ^ var437;
                                                                                                                            Vec3 var54 = par2;
                                                                                                                            double var55 = var54.yCoord;
                                                                                                                            BlockPos var12 = par1;
                                                                                                                            int var179 = var12.getY();
                                                                                                                            byte var13 = (byte)(
                                                                                                                                583295300
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var180 = var179
                                                                                                                                + var13;
                                                                                                                            double var181 = var180;
                                                                                                                            double var57 = var55
                                                                                                                                - var181;
                                                                                                                            double var59 = Math.abs(
                                                                                                                                var57
                                                                                                                            );
                                                                                                                            Vec3 var183 = par2;
                                                                                                                            double var184 = var183.yCoord;
                                                                                                                            BlockPos var14 = par1;
                                                                                                                            int var286 = var14.getY();
                                                                                                                            double var287 = var286;
                                                                                                                            double var186 = var184
                                                                                                                                - var287;
                                                                                                                            double var188 = Math.abs(
                                                                                                                                var186
                                                                                                                            );
                                                                                                                            double var580;
                                                                                                                            int var61 = (
                                                                                                                                        var580 = var59
                                                                                                                                            - var188
                                                                                                                                    )
                                                                                                                                    == 0.0
                                                                                                                                ? 0
                                                                                                                                : (
                                                                                                                                    var580
                                                                                                                                            < 0.0
                                                                                                                                        ? -1
                                                                                                                                        : 1
                                                                                                                                );
                                                                                                                            byte var160;
                                                                                                                            if (var61
                                                                                                                                < (
                                                                                                                                    583295301
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 371395113
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1579;
                                                                                                                                }

                                                                                                                                var437 = 770443628
                                                                                                                                    ^ var437;
                                                                                                                                var160 = (byte)(
                                                                                                                                    254306344
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 2034450760
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1563;
                                                                                                                                }

                                                                                                                                var437 = 245612936
                                                                                                                                    ^ var437;

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != 24309389
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var411) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var437
                                                                                                                                    )) {
                                                                                                                                        case 207441160:
                                                                                                                                            var437 = 1263176579
                                                                                                                                                ^ var437;
                                                                                                                                            break;
                                                                                                                                        case 1481430921:
                                                                                                                                            var437 = 1640544467
                                                                                                                                                ^ var437;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new RuntimeException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 1443434770
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1561;
                                                                                                                                }

                                                                                                                                var437 = m507(
                                                                                                                                    var437,
                                                                                                                                    327184231
                                                                                                                                );
                                                                                                                            } else {
                                                                                                                                var437 = m507(
                                                                                                                                    var437,
                                                                                                                                    1686887380
                                                                                                                                );
                                                                                                                                var160 = (byte)(
                                                                                                                                    1179630225
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 847107210
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 847107210
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                1386155300
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var568 = 803840392
                                                                                                                                        ^ var437;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var437 = 521074644
                                                                                                                                    ^ var437;
                                                                                                                            }

                                                                                                                            byte var28 = var160;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -905287126
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1560;
                                                                                                                            }

                                                                                                                            var437 = 82844689
                                                                                                                                ^ var437;
                                                                                                                            Vec3 var62 = par2;
                                                                                                                            double var63 = var62.zCoord;
                                                                                                                            BlockPos var190 = par1;
                                                                                                                            int var191 = var190.getZ();
                                                                                                                            byte var235 = (byte)(
                                                                                                                                1571901781
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var192 = var191
                                                                                                                                + var235;
                                                                                                                            double var193 = var192;
                                                                                                                            double var65 = var63
                                                                                                                                - var193;
                                                                                                                            double var67 = Math.abs(
                                                                                                                                var65
                                                                                                                            );
                                                                                                                            Vec3 var195 = par2;
                                                                                                                            double var196 = var195.zCoord;
                                                                                                                            BlockPos var289 = par1;
                                                                                                                            int var290 = var289.getZ();
                                                                                                                            double var291 = var290;
                                                                                                                            double var198 = var196
                                                                                                                                - var291;
                                                                                                                            double var200 = Math.abs(
                                                                                                                                var198
                                                                                                                            );
                                                                                                                            double var581;
                                                                                                                            int var69 = (
                                                                                                                                        var581 = var67
                                                                                                                                            - var200
                                                                                                                                    )
                                                                                                                                    == 0.0
                                                                                                                                ? 0
                                                                                                                                : (
                                                                                                                                    var581
                                                                                                                                            < 0.0
                                                                                                                                        ? -1
                                                                                                                                        : 1
                                                                                                                                );
                                                                                                                            byte var70;
                                                                                                                            if (var69
                                                                                                                                < (
                                                                                                                                    1571901780
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -309687646
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 701635633
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                101425825
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var10000 = 852544824
                                                                                                                                                ^ var437;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == -309687646
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1561296750
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var10000 = 547711086
                                                                                                                                                    ^ var437;
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                var437 = 1746181461
                                                                                                                                    ^ var437;
                                                                                                                                var70 = (byte)(
                                                                                                                                    900058112
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -1389469687
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1707;
                                                                                                                                }

                                                                                                                                label1545:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var437
                                                                                                                                    )) {
                                                                                                                                        case 96033369:
                                                                                                                                            break;
                                                                                                                                        case 133238500:
                                                                                                                                            var437 ^= 278892423;
                                                                                                                                        case 1816091521:
                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 136366057
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                            } catch (IllegalAccessException var410) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case 376486578:
                                                                                                                                                        var437 = 651775582
                                                                                                                                                            ^ var437;
                                                                                                                                                        break;
                                                                                                                                                    case 701635633:
                                                                                                                                                        var437 = 1093474958
                                                                                                                                                            ^ var437;
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 549111875
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1560;
                                                                                                                                            }

                                                                                                                                            var437 = 759478552
                                                                                                                                                ^ var437;
                                                                                                                                            break label1545;
                                                                                                                                        case 580587307:
                                                                                                                                        default:
                                                                                                                                            break label1575;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                label1552:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var437
                                                                                                                                    )) {
                                                                                                                                        case 92786723:
                                                                                                                                            var437 ^= 1944183277;
                                                                                                                                            break label1552;
                                                                                                                                        case 740744872:
                                                                                                                                        default:
                                                                                                                                            break label1558;
                                                                                                                                        case 1587525594:
                                                                                                                                            break label1552;
                                                                                                                                        case 1868996870:
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                var70 = (byte)(
                                                                                                                                    777040057
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 1921353161
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1561;
                                                                                                                                }

                                                                                                                                var437 = 1728270505
                                                                                                                                    ^ var437;
                                                                                                                            }

                                                                                                                            byte var29 = var70;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 1251934338
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 1251934338
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            2053030891
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var559 = 348808924
                                                                                                                                    ^ var437;
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var437 = 847353149
                                                                                                                                ^ var437;
                                                                                                                            Vec3 var71 = par2;
                                                                                                                            double var72 = var71.xCoord;
                                                                                                                            BlockPos var202 = par1;
                                                                                                                            int var203 = var202.getX();
                                                                                                                            byte var236 = (byte)(
                                                                                                                                2077390124
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var204 = var203
                                                                                                                                + var236;
                                                                                                                            double var205 = var204;
                                                                                                                            double var74 = var72
                                                                                                                                - var205;
                                                                                                                            double var76 = Math.abs(
                                                                                                                                var74
                                                                                                                            );
                                                                                                                            Vec3 var207 = par2;
                                                                                                                            double var208 = var207.xCoord;
                                                                                                                            BlockPos var293 = par1;
                                                                                                                            int var294 = var293.getX();
                                                                                                                            double var295 = var294;
                                                                                                                            double var210 = var208
                                                                                                                                - var295;
                                                                                                                            double var212 = Math.abs(
                                                                                                                                var210
                                                                                                                            );
                                                                                                                            double var582;
                                                                                                                            int var78 = (
                                                                                                                                        var582 = var76
                                                                                                                                            - var212
                                                                                                                                    )
                                                                                                                                    == 0.0
                                                                                                                                ? 0
                                                                                                                                : (
                                                                                                                                    var582
                                                                                                                                            < 0.0
                                                                                                                                        ? -1
                                                                                                                                        : 1
                                                                                                                                );
                                                                                                                            byte var159;
                                                                                                                            if (var78
                                                                                                                                < (
                                                                                                                                    2077390125
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -560748181
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != -560748181
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1364695710
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var467 = 836065605
                                                                                                                                                ^ var437;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == 184632288
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1461007888
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var467 = 1951485438
                                                                                                                                                    ^ var437;
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                var437 = 1862203620
                                                                                                                                    ^ var437;
                                                                                                                                var159 = (byte)(
                                                                                                                                    355241416
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -1453035960
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1539;
                                                                                                                                }

                                                                                                                                label1397:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var437
                                                                                                                                    )) {
                                                                                                                                        case 151406489:
                                                                                                                                            var437 ^= 1484161474;
                                                                                                                                        case 536379904:
                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 98449935
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new IOException();
                                                                                                                                            } catch (IOException var409) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case 1434889154:
                                                                                                                                                        var437 = 1671827897
                                                                                                                                                            ^ var437;
                                                                                                                                                        break;
                                                                                                                                                    case 1792041050:
                                                                                                                                                        var437 = m507(
                                                                                                                                                            var437,
                                                                                                                                                            1682753738
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 1219896841
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1571;
                                                                                                                                            }

                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case 261895203:
                                                                                                                                                        var437 ^= 1601704482;
                                                                                                                                                        break label1397;
                                                                                                                                                    case 644464837:
                                                                                                                                                        break;
                                                                                                                                                    case 1411141018:
                                                                                                                                                        break label1397;
                                                                                                                                                    case 1551464848:
                                                                                                                                                    default:
                                                                                                                                                        break label1565;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        case 248670520:
                                                                                                                                            break;
                                                                                                                                        case 1722306322:
                                                                                                                                        default:
                                                                                                                                            break label1577;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var437 = m507(
                                                                                                                                    var437,
                                                                                                                                    1404362460
                                                                                                                                );
                                                                                                                                var159 = (byte)(
                                                                                                                                    677817329
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 1127571337
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1562;
                                                                                                                                }

                                                                                                                                var437 = 1577614610
                                                                                                                                    ^ var437;
                                                                                                                            }

                                                                                                                            byte var30 = var159;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -1284065509
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1563;
                                                                                                                            }

                                                                                                                            var437 = 1635594059
                                                                                                                                ^ var437;
                                                                                                                            BlockPos var79 = par1;
                                                                                                                            int var80 = var79.getX();
                                                                                                                            double var81 = var80;
                                                                                                                            double var31 = var81;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -1197486784
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1197486784
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            287110029
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var551 = 1232378623
                                                                                                                                    ^ var437;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var437 = 1740375547
                                                                                                                                ^ var437;
                                                                                                                            BlockPos var83 = par1;
                                                                                                                            int var84 = var83.getY();
                                                                                                                            double var85 = var84;
                                                                                                                            double var33 = var85;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -2055216485
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1563;
                                                                                                                            }

                                                                                                                            var437 = 433279551
                                                                                                                                ^ var437;
                                                                                                                            BlockPos var87 = par1;
                                                                                                                            int var88 = var87.getZ();
                                                                                                                            double var89 = var88;
                                                                                                                            double var35 = var89;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 1273328483
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 1273328483
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            262772358
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var550 = 2134972107
                                                                                                                                    ^ var437;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var437 = 250911070
                                                                                                                                ^ var437;
                                                                                                                            int var214 = var27;
                                                                                                                            byte var237 = (byte)(
                                                                                                                                1736980275
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var215 = var214
                                                                                                                                + var237;
                                                                                                                            int var238 = var27;
                                                                                                                            byte var297 = (byte)(
                                                                                                                                1736980275
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var239 = var238
                                                                                                                                + var297;
                                                                                                                            int var216 = var215
                                                                                                                                * var239;
                                                                                                                            byte var240 = (byte)(
                                                                                                                                1736980273
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var217 = var216
                                                                                                                                * var240;
                                                                                                                            byte var241 = (byte)(
                                                                                                                                1736980275
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var218 = var217
                                                                                                                                + var241;
                                                                                                                            ArrayList var91 = new ArrayList(
                                                                                                                                var218
                                                                                                                            );
                                                                                                                            ArrayList var37 = var91;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 1010940307
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1564;
                                                                                                                            }

                                                                                                                            var437 = 807105019
                                                                                                                                ^ var437;
                                                                                                                            ArrayList var92 = var37;
                                                                                                                            double var242 = 0.0;
                                                                                                                            float var15 = par5;
                                                                                                                            float var16 = (float)par6;
                                                                                                                            AimSearchUtil.Candidate var161 = new AimSearchUtil.Candidate(
                                                                                                                                var242,
                                                                                                                                var15,
                                                                                                                                var16
                                                                                                                            );
                                                                                                                            boolean var93 = var92.add(
                                                                                                                                var161
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -1130744246
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1565;
                                                                                                                            }

                                                                                                                            var437 = 486355552
                                                                                                                                ^ var437;
                                                                                                                            byte var94 = (byte)(
                                                                                                                                1265530025
                                                                                                                                    ^ var437
                                                                                                                            );
                                                                                                                            int var38 = var94;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != 1534305610
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1558;
                                                                                                                            }

                                                                                                                            var437 = 1136141593
                                                                                                                                ^ var437;

                                                                                                                            while (true) {
                                                                                                                                int var95 = var38;
                                                                                                                                int var162 = var27;
                                                                                                                                if (var95
                                                                                                                                    > var162
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    label1491:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var437
                                                                                                                                        )) {
                                                                                                                                            case 18822803:
                                                                                                                                                var437 ^= 489237221;
                                                                                                                                                break label1491;
                                                                                                                                            case 1167494458:
                                                                                                                                            default:
                                                                                                                                                break label1566;
                                                                                                                                            case 1353693847:
                                                                                                                                                break label1491;
                                                                                                                                            case 1939815227:
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    ArrayList var96 = var37;
                                                                                                                                    Comparator var163 = (par0x, par1x) -> {
                                                                                                                                        int var10x = 916501405
                                                                                                                                            ^ 1257686314
                                                                                                                                            ^ 1553083516;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var10x
                                                                                                                                            )
                                                                                                                                            == 102946393
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var10x = 1810636093
                                                                                                                                                ^ var10x;
                                                                                                                                            AimSearchUtil.Candidate var2 = par0x;
                                                                                                                                            double var4 = var2.cost;
                                                                                                                                            AimSearchUtil.Candidate var3 = par1x;
                                                                                                                                            double var7 = var3.cost;
                                                                                                                                            return Double.compare(
                                                                                                                                                var4,
                                                                                                                                                var7
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var10x
                                                                                                                                                    )
                                                                                                                                                    != 102946393
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var10x
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1822617042
                                                                                                                                                        ^ var10x
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var10000x = 1699737767
                                                                                                                                                    ^ var10x;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var10x
                                                                                                                                                        )
                                                                                                                                                        == 1497513906
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var10x
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            990217962
                                                                                                                                                                ^ var10x
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var10000x = 63056152
                                                                                                                                                        ^ var10x;
                                                                                                                                                    throw new IOException();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    };
                                                                                                                                    Collections.sort(
                                                                                                                                        var96,
                                                                                                                                        var163
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1342448984
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1567;
                                                                                                                                    }

                                                                                                                                    var437 = 658789820
                                                                                                                                        ^ var437;
                                                                                                                                    ArrayList var97 = var37;
                                                                                                                                    Iterator var98 = var97.iterator();
                                                                                                                                    Iterator var396 = var98;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1780910263
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1568;
                                                                                                                                    }

                                                                                                                                    var437 = 1744010849
                                                                                                                                        ^ var437;

                                                                                                                                    while (true) {
                                                                                                                                        Iterator var99 = var396;
                                                                                                                                        byte var100 = (byte)((var99.hasNext()) ? 1 : 0);
                                                                                                                                        if (var100
                                                                                                                                            == (
                                                                                                                                                1430802568
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var437 = 836077360
                                                                                                                                                ^ var437;
                                                                                                                                            return null;
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1438481342
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1569;
                                                                                                                                        }

                                                                                                                                        var437 = 666973882
                                                                                                                                            ^ var437;
                                                                                                                                        Iterator var102 = var396;
                                                                                                                                        Object var103 = var102.next();
                                                                                                                                        AimSearchUtil.Candidate var104 = (AimSearchUtil.Candidate)var103;
                                                                                                                                        AimSearchUtil.Candidate var39 = var104;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1807011437
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1570;
                                                                                                                                        }

                                                                                                                                        var437 = 1710005515
                                                                                                                                            ^ var437;
                                                                                                                                        AimSearchUtil.Candidate var105 = var39;
                                                                                                                                        float var106 = var105.yaw;
                                                                                                                                        AimSearchUtil.Candidate var164 = var39;
                                                                                                                                        float var165 = var164.pitch;
                                                                                                                                        double var219 = par3;
                                                                                                                                        MovingObjectPosition var107 = BlockUtils.rayTraceBlock(
                                                                                                                                            var106,
                                                                                                                                            var165,
                                                                                                                                            var219
                                                                                                                                        );
                                                                                                                                        MovingObjectPosition var40 = var107;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1154491960
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1571;
                                                                                                                                        }

                                                                                                                                        var437 = 1015069093
                                                                                                                                            ^ var437;
                                                                                                                                        MovingObjectPosition var108 = var40;
                                                                                                                                        if (var108
                                                                                                                                            == null
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 1596593377
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != -338807957
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1629336215
                                                                                                                                                                ^ var437
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var521 = 1917659645
                                                                                                                                                            ^ var437;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                == 1596593377
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    700120069
                                                                                                                                                                        ^ var437
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var521 = 1473677126
                                                                                                                                                                ^ var437;
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var437 = 1486876771
                                                                                                                                                ^ var437;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != -1680500741
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1580;
                                                                                                                                            }

                                                                                                                                            label1382:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case 264096180:
                                                                                                                                                        var437 ^= 1302976630;
                                                                                                                                                        break label1382;
                                                                                                                                                    case 331061706:
                                                                                                                                                    default:
                                                                                                                                                        break label1559;
                                                                                                                                                    case 1228387348:
                                                                                                                                                        break label1382;
                                                                                                                                                    case 1615111789:
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 163160250
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new RuntimeException();
                                                                                                                                            } catch (RuntimeException var412) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case -1985307495:
                                                                                                                                                        var437 = m507(
                                                                                                                                                            var437,
                                                                                                                                                            1616410897
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    case -157592503:
                                                                                                                                                        var437 = m507(
                                                                                                                                                            var437,
                                                                                                                                                            1874739211
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -1956031470
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1582;
                                                                                                                                                }

                                                                                                                                                var437 = m507(
                                                                                                                                                    var437,
                                                                                                                                                    69564938
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            var437 = m507(
                                                                                                                                                var437,
                                                                                                                                                521042466
                                                                                                                                            );
                                                                                                                                            MovingObjectPosition var109 = var40;
                                                                                                                                            EnumFacing var110 = var109.sideHit;
                                                                                                                                            EnumFacing var41 = var110;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != -1487288847
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1572;
                                                                                                                                            }

                                                                                                                                            var437 = 356084370
                                                                                                                                                ^ var437;
                                                                                                                                            MovingObjectPosition var111 = var40;
                                                                                                                                            BlockPos var112 = var111.getBlockPos();
                                                                                                                                            BlockPos var42 = var112;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 244486497
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1573;
                                                                                                                                            }

                                                                                                                                            var437 = 2138594895
                                                                                                                                                ^ var437;
                                                                                                                                            BlockPos var113 = var42;
                                                                                                                                            BlockPos var166 = par1;
                                                                                                                                            byte var114 = (byte)((var113.equals(
                                                                                                                                                var166
                                                                                                                                            )) ? 1 : 0);


                                                                                                                                            if (var114
                                                                                                                                                == (
                                                                                                                                                    1588202595
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -179281126
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1579;
                                                                                                                                                }

                                                                                                                                                var437 = 1063093178
                                                                                                                                                    ^ var437;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 264011467
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1567;
                                                                                                                                                }

                                                                                                                                                var437 = m507(
                                                                                                                                                    var437,
                                                                                                                                                    27449155
                                                                                                                                                );

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 178600959
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new IOException();
                                                                                                                                                } catch (IOException var417) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var437
                                                                                                                                                    )) {
                                                                                                                                                        case 44745939:
                                                                                                                                                            var437 = 773347851
                                                                                                                                                                ^ var437;
                                                                                                                                                            break;
                                                                                                                                                        case 1705836929:
                                                                                                                                                            var437 = m507(
                                                                                                                                                                var437,
                                                                                                                                                                1660461729
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 1919423626
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1578;
                                                                                                                                                    }

                                                                                                                                                    var437 = 453333529
                                                                                                                                                        ^ var437;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                var437 = 210636213
                                                                                                                                                    ^ var437;
                                                                                                                                                byte var115 = (byte)((par7) ? 1 : 0);
                                                                                                                                                if (var115
                                                                                                                                                    == (
                                                                                                                                                        1378091478
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != -1860170062
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1574;
                                                                                                                                                    }

                                                                                                                                                    var437 = 1001628842
                                                                                                                                                        ^ var437;
                                                                                                                                                    EnumFacing var116 = var41;
                                                                                                                                                    EnumFacing var167 = EnumFacing.DOWN;
                                                                                                                                                    if (var116
                                                                                                                                                        == var167
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != 1287465955
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1633;
                                                                                                                                                        }

                                                                                                                                                        var437 = 881814117
                                                                                                                                                            ^ var437;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != -389646134
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1564;
                                                                                                                                                        }

                                                                                                                                                        var437 = 116487968
                                                                                                                                                            ^ var437;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != 34901767
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        } catch (RuntimeException var416) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var437
                                                                                                                                                            )) {
                                                                                                                                                                case -548552246:
                                                                                                                                                                    var437 = 2050925694
                                                                                                                                                                        ^ var437;
                                                                                                                                                                    break;
                                                                                                                                                                case 1384512218:
                                                                                                                                                                    var437 = 1804051228
                                                                                                                                                                        ^ var437;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != 246997561
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var437
                                                                                                                                                                            )
                                                                                                                                                                            != 246997561
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var437
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            1451172464
                                                                                                                                                                                ^ var437
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var492 = 688250008
                                                                                                                                                                    ^ var437;
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var437 = 1956596943
                                                                                                                                                                ^ var437;
                                                                                                                                                            continue;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var437 = 2015991979
                                                                                                                                                        ^ var437;
                                                                                                                                                } else {
                                                                                                                                                    var437 ^= 1134181377;
                                                                                                                                                }

                                                                                                                                                byte var117 = (byte)par8;
                                                                                                                                                if (var117
                                                                                                                                                    == (
                                                                                                                                                        297680343
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != -1913524552
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1569;
                                                                                                                                                    }

                                                                                                                                                    var437 ^= 1144229606;
                                                                                                                                                    EnumFacing var118 = var41;
                                                                                                                                                    EnumFacing var168 = EnumFacing.UP;
                                                                                                                                                    if (var118
                                                                                                                                                        == var168
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != -1402103414
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1577;
                                                                                                                                                        }

                                                                                                                                                        var437 = 1667199497
                                                                                                                                                            ^ var437;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != -1231681087
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1578;
                                                                                                                                                        }

                                                                                                                                                        var437 = 1841309194
                                                                                                                                                            ^ var437;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != 7652578
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        } catch (RuntimeException var415) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var437
                                                                                                                                                            )) {
                                                                                                                                                                case -661177966:
                                                                                                                                                                    var437 = m507(
                                                                                                                                                                        var437,
                                                                                                                                                                        863704881
                                                                                                                                                                    );
                                                                                                                                                                    break;
                                                                                                                                                                case 1603012056:
                                                                                                                                                                    var437 = 1670934712
                                                                                                                                                                        ^ var437;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != 1129283611
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var437
                                                                                                                                                                            )
                                                                                                                                                                            != 1129283611
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var437
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            1235406949
                                                                                                                                                                                ^ var437
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var495 = 775646726
                                                                                                                                                                    ^ var437;
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var437 = m507(
                                                                                                                                                                var437,
                                                                                                                                                                1025613963
                                                                                                                                                            );
                                                                                                                                                            continue;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    label1473:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var437
                                                                                                                                                        )) {
                                                                                                                                                            case 96657059:
                                                                                                                                                                var437 ^= 1513224948;
                                                                                                                                                                break label1473;
                                                                                                                                                            case 271802601:
                                                                                                                                                                break;
                                                                                                                                                            case 316987773:
                                                                                                                                                                break label1473;
                                                                                                                                                            case 578988853:
                                                                                                                                                            default:
                                                                                                                                                                break label1707;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    label1467:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var437
                                                                                                                                                        )) {
                                                                                                                                                            case 39880302:
                                                                                                                                                                var437 ^= 503477266;
                                                                                                                                                                break label1467;
                                                                                                                                                            case 242126333:
                                                                                                                                                            default:
                                                                                                                                                                break label1562;
                                                                                                                                                            case 259921959:
                                                                                                                                                                break label1467;
                                                                                                                                                            case 293451650:
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                int var119 = par8;
                                                                                                                                                if (var119
                                                                                                                                                    >= (
                                                                                                                                                        263997893
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 2111983144
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1575;
                                                                                                                                                    }

                                                                                                                                                    var437 = 840956242
                                                                                                                                                        ^ var437;
                                                                                                                                                    EnumFacing var120 = var41;
                                                                                                                                                    EnumFacing var169 = EnumFacing.DOWN;
                                                                                                                                                    if (var120
                                                                                                                                                        == var169
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != -316832583
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var437
                                                                                                                                                                        )
                                                                                                                                                                        != -316832583
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var437
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        1554519847
                                                                                                                                                                            ^ var437
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var498 = 774585043
                                                                                                                                                                ^ var437;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var437 = 611858032
                                                                                                                                                            ^ var437;
                                                                                                                                                        BlockPos var121 = var42;
                                                                                                                                                        int var122 = var121.getY();
                                                                                                                                                        int var170 = par8;
                                                                                                                                                        if (var122
                                                                                                                                                            == var170
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != -824428744
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1573;
                                                                                                                                                            }

                                                                                                                                                            var437 = 728238896
                                                                                                                                                                ^ var437;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var437
                                                                                                                                                                )
                                                                                                                                                                != -1784910151
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1571;
                                                                                                                                                            }

                                                                                                                                                            var437 = 1242125525
                                                                                                                                                                ^ var437;

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var437
                                                                                                                                                                    )
                                                                                                                                                                    != 166362313
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                                            } catch (IllegalAccessException var413) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var437
                                                                                                                                                                )) {
                                                                                                                                                                    case -975779821:
                                                                                                                                                                        var437 = 1347594254
                                                                                                                                                                            ^ var437;
                                                                                                                                                                        break;
                                                                                                                                                                    case 775035323:
                                                                                                                                                                        var437 = 1294873147
                                                                                                                                                                            ^ var437;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IOException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var437
                                                                                                                                                                    )
                                                                                                                                                                    != 1195608161
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1560;
                                                                                                                                                                }

                                                                                                                                                                var437 = 2107646340
                                                                                                                                                                    ^ var437;
                                                                                                                                                                continue;
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        var437 = m507(
                                                                                                                                                            var437,
                                                                                                                                                            1255395057
                                                                                                                                                        );
                                                                                                                                                    } else {
                                                                                                                                                        var437 = 1856764033
                                                                                                                                                            ^ var437;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    label1319:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var437
                                                                                                                                                        )) {
                                                                                                                                                            case 243056977:
                                                                                                                                                                var437 ^= 1555300819;
                                                                                                                                                                break label1319;
                                                                                                                                                            case 600925122:
                                                                                                                                                            default:
                                                                                                                                                                break label1574;
                                                                                                                                                            case 1586164580:
                                                                                                                                                                break label1319;
                                                                                                                                                            case 1854349394:
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                ItemStack var123 = par0;
                                                                                                                                                BlockPos var171 = var42;
                                                                                                                                                EnumFacing var221 = var41;
                                                                                                                                                byte var124 = BlockUtils.canPlaceBlockOnSide(
                                                                                                                                                    var123,
                                                                                                                                                    var171,
                                                                                                                                                    var221
                                                                                                                                                );
                                                                                                                                                if (var124
                                                                                                                                                    != (
                                                                                                                                                        1393051670
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var437 = 1968696371
                                                                                                                                                        ^ var437;
                                                                                                                                                    BlockPos var222 = var42;
                                                                                                                                                    EnumFacing var244 = var41;
                                                                                                                                                    AimSearchUtil.Candidate var298 = var39;
                                                                                                                                                    float var299 = var298.yaw;
                                                                                                                                                    AimSearchUtil.Candidate var319 = var39;
                                                                                                                                                    float var320 = var319.pitch;
                                                                                                                                                    return new AimSearchUtil.AimResult(
                                                                                                                                                        var222,
                                                                                                                                                        var244,
                                                                                                                                                        var299,
                                                                                                                                                        var320
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -1740488526
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1564;
                                                                                                                                                }

                                                                                                                                                var437 = 1874921724
                                                                                                                                                    ^ var437;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -431356079
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1567;
                                                                                                                                                }

                                                                                                                                                label1414:
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var437
                                                                                                                                                    )) {
                                                                                                                                                        case 96850188:
                                                                                                                                                            var437 ^= 41398174;
                                                                                                                                                            break label1414;
                                                                                                                                                        case 229971037:
                                                                                                                                                            break;
                                                                                                                                                        case 412355734:
                                                                                                                                                        default:
                                                                                                                                                            break label1633;
                                                                                                                                                        case 1533678609:
                                                                                                                                                            break label1414;
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 160551246
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                } catch (RuntimeException var414) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var437
                                                                                                                                                    )) {
                                                                                                                                                        case -168330335:
                                                                                                                                                            var437 = m507(
                                                                                                                                                                var437,
                                                                                                                                                                1188162937
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        case 184632288:
                                                                                                                                                            var437 = m507(
                                                                                                                                                                var437,
                                                                                                                                                                2031037041
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != -1015541653
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1564;
                                                                                                                                                    }

                                                                                                                                                    var437 = m507(
                                                                                                                                                        var437,
                                                                                                                                                        757551749
                                                                                                                                                    );
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 1186106752
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1571;
                                                                                                                                }

                                                                                                                                var437 = 1084844511
                                                                                                                                    ^ var437;
                                                                                                                                int var126 = var38;
                                                                                                                                double var127 = var126;
                                                                                                                                double var223 = 0.2;
                                                                                                                                double var129 = var127
                                                                                                                                    * var223;
                                                                                                                                double var225 = -0.020000000000000004;
                                                                                                                                double var300 = 0.020000000000000004;
                                                                                                                                double var227 = m504(
                                                                                                                                    var225,
                                                                                                                                    var300
                                                                                                                                );
                                                                                                                                double var131 = var129
                                                                                                                                    + var227;
                                                                                                                                double var133 = m503(
                                                                                                                                    var131
                                                                                                                                );
                                                                                                                                double var397 = var133;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != 1140441978
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1581;
                                                                                                                                }

                                                                                                                                var437 = 1407524674
                                                                                                                                    ^ var437;
                                                                                                                                byte var135 = (byte)(
                                                                                                                                    463087405
                                                                                                                                        ^ var437
                                                                                                                                );
                                                                                                                                int var399 = var135;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -590268056
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1573;
                                                                                                                                }

                                                                                                                                var437 = 709743675
                                                                                                                                    ^ var437;

                                                                                                                                while (true) {
                                                                                                                                    int var136 = var399;
                                                                                                                                    int var172 = var27;
                                                                                                                                    if (var136
                                                                                                                                        > var172
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            857743107
                                                                                                                                        );
                                                                                                                                        var38 += 49802260
                                                                                                                                            ^ var437;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 398418088
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1582;
                                                                                                                                        }

                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            1539803304
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 214800926
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var418) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var437
                                                                                                                                            )) {
                                                                                                                                                case -914151958:
                                                                                                                                                    var437 = 435692174
                                                                                                                                                        ^ var437;
                                                                                                                                                    break;
                                                                                                                                                case 1581800011:
                                                                                                                                                    var437 = 721505658
                                                                                                                                                        ^ var437;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 105001370
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != 105001370
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            825817683
                                                                                                                                                                ^ var437
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var486 = 1417205557
                                                                                                                                                    ^ var437;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            var437 = m507(
                                                                                                                                                var437,
                                                                                                                                                1209931651
                                                                                                                                            );
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1900046159
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -1900046159
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1856820649
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var485 = 356676829
                                                                                                                                            ^ var437;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var437 = 1293308698
                                                                                                                                        ^ var437;
                                                                                                                                    int var137 = var399;
                                                                                                                                    double var138 = var137;
                                                                                                                                    double var229 = 0.2;
                                                                                                                                    double var140 = var138
                                                                                                                                        * var229;
                                                                                                                                    double var231 = -0.020000000000000004;
                                                                                                                                    double var302 = 0.020000000000000004;
                                                                                                                                    double var233 = m504(
                                                                                                                                        var231,
                                                                                                                                        var302
                                                                                                                                    );
                                                                                                                                    double var142 = var140
                                                                                                                                        + var233;
                                                                                                                                    double var144 = m503(
                                                                                                                                        var142
                                                                                                                                    );
                                                                                                                                    double var400 = var144;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -435355549
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1578;
                                                                                                                                    }

                                                                                                                                    var437 = 1184697076
                                                                                                                                        ^ var437;
                                                                                                                                    byte var146 = (byte)par8;
                                                                                                                                    if (var146
                                                                                                                                        != (
                                                                                                                                            979151608
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -756721727
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            while (true) {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 677005056
                                                                                                                                                ) {
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        903992586
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    int var471 = 280110086
                                                                                                                                                        ^ var437;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            == -756721727
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                883441327
                                                                                                                                                                    ^ var437
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var471 = 2119470335
                                                                                                                                                            ^ var437;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        var437 = 303095670
                                                                                                                                            ^ var437;
                                                                                                                                        Vec3 var147 = par2;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 1113828465
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 1113828465
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        1889966468
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var470 = 1027586819
                                                                                                                                                ^ var437;
                                                                                                                                            throw new IOException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var437 = 1132555215
                                                                                                                                            ^ var437;
                                                                                                                                        Vec3 var173 = new Vec3(
                                                                                                                                            var247,
                                                                                                                                            var355,
                                                                                                                                            var367
                                                                                                                                        );
                                                                                                                                        double var245 = var31;
                                                                                                                                        double var321 = var400;
                                                                                                                                        double var247 = var245
                                                                                                                                            + var321;
                                                                                                                                        byte var323 = var28;
                                                                                                                                        double var355;
                                                                                                                                        if (var323
                                                                                                                                            == (
                                                                                                                                                1808604737
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var437 = 641782002
                                                                                                                                                ^ var437;
                                                                                                                                            double var353 = var33;
                                                                                                                                            double var386 = 0.05;
                                                                                                                                            var355 = var353
                                                                                                                                                + var386;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 1819178394
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            != 1819178394
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            324638286
                                                                                                                                                                ^ var437
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var469 = 1472824157
                                                                                                                                                    ^ var437;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            var437 = 1860877419
                                                                                                                                                ^ var437;
                                                                                                                                        } else {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 1583936011
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1720;
                                                                                                                                            }

                                                                                                                                            var437 = 440414116
                                                                                                                                                ^ var437;
                                                                                                                                            double var324 = var33;
                                                                                                                                            double var17 = 1.0;
                                                                                                                                            double var326 = var324
                                                                                                                                                + var17;
                                                                                                                                            double var363 = 0.05;
                                                                                                                                            var355 = var326
                                                                                                                                                - var363;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != -1939239125
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1633;
                                                                                                                                            }

                                                                                                                                            var437 = m507(
                                                                                                                                                var437,
                                                                                                                                                217380744
                                                                                                                                            );

                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 52137226
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                            } catch (IllegalAccessException var408) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case -391975008:
                                                                                                                                                        var437 = m507(
                                                                                                                                                            var437,
                                                                                                                                                            1522652085
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    case -338807957:
                                                                                                                                                        var437 = 984369196
                                                                                                                                                            ^ var437;
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 1051488778
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1562;
                                                                                                                                            }

                                                                                                                                            label1518:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )) {
                                                                                                                                                    case 187532360:
                                                                                                                                                        var437 ^= 1689451673;
                                                                                                                                                        break label1518;
                                                                                                                                                    case 256883553:
                                                                                                                                                        break;
                                                                                                                                                    case 817968955:
                                                                                                                                                        break label1518;
                                                                                                                                                    case 2032298458:
                                                                                                                                                    default:
                                                                                                                                                        break label1583;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        double var365 = var35;
                                                                                                                                        double var19 = var397;
                                                                                                                                        double var367 = var365
                                                                                                                                            + var19;
                                                                                                                                        
                                                                                                                                        RotationUtils.Rotation var148 = RotationUtils.lookAt(
                                                                                                                                            var147,
                                                                                                                                            var173
                                                                                                                                        );
                                                                                                                                        RotationUtils.Rotation var43 = var148;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 456890049
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1577;
                                                                                                                                        }

                                                                                                                                        var437 = 1996955809
                                                                                                                                            ^ var437;
                                                                                                                                        ArrayList var149 = var37;
                                                                                                                                        AimSearchUtil.Candidate var174 = new AimSearchUtil.Candidate(
                                                                                                                                            var255,
                                                                                                                                            var330,
                                                                                                                                            var358
                                                                                                                                        );
                                                                                                                                        RotationUtils.Rotation var249 = var43;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1560112182
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1570;
                                                                                                                                        }

                                                                                                                                        var437 = 173687014
                                                                                                                                            ^ var437;
                                                                                                                                        float var250 = var249.getYaw();
                                                                                                                                        float var304 = par5;
                                                                                                                                        float var251 = var250
                                                                                                                                            - var304;
                                                                                                                                        float var252 = MathHelper.wrapAngleTo180_float(
                                                                                                                                            var251
                                                                                                                                        );
                                                                                                                                        float var253 = Math.abs(
                                                                                                                                            var252
                                                                                                                                        );
                                                                                                                                        RotationUtils.Rotation var305 = var43;
                                                                                                                                        float var306 = var305.getPitch();
                                                                                                                                        float var328 = (float)par6;
                                                                                                                                        float var307 = var306
                                                                                                                                            - var328;
                                                                                                                                        float var308 = Math.abs(
                                                                                                                                            var307
                                                                                                                                        );
                                                                                                                                        float var254 = var253
                                                                                                                                            + var308;
                                                                                                                                        double var255 = var254;
                                                                                                                                        RotationUtils.Rotation var329 = var43;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -237988614
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1633;
                                                                                                                                        }

                                                                                                                                        var437 = 1792776040
                                                                                                                                            ^ var437;
                                                                                                                                        float var330 = var329.getYaw();
                                                                                                                                        RotationUtils.Rotation var357 = var43;
                                                                                                                                        float var358 = var357.getPitch();
                                                                                                                                        
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1492373575
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1572;
                                                                                                                                        }

                                                                                                                                        var437 = 676676250
                                                                                                                                            ^ var437;
                                                                                                                                        boolean var150 = var149.add(
                                                                                                                                            var174
                                                                                                                                        );
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -442090648
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1581;
                                                                                                                                        }

                                                                                                                                        var437 = 1422564701
                                                                                                                                            ^ var437;
                                                                                                                                    } else {
                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            1914892488
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    Vec3 var151 = par2;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != 1139986818
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1580;
                                                                                                                                    }

                                                                                                                                    var437 = 1321735012
                                                                                                                                        ^ var437;
                                                                                                                                    Vec3 var175 = new Vec3(
                                                                                                                                        var259,
                                                                                                                                        var335,
                                                                                                                                        var374
                                                                                                                                    );
                                                                                                                                    double var257 = var31;
                                                                                                                                    double var331 = var400;
                                                                                                                                    double var259 = var257
                                                                                                                                        + var331;
                                                                                                                                    double var333 = var33;
                                                                                                                                    double var369 = var397;
                                                                                                                                    double var335 = var333
                                                                                                                                        + var369;
                                                                                                                                    byte var371 = var29;
                                                                                                                                    double var374;
                                                                                                                                    if (var371
                                                                                                                                        != (
                                                                                                                                            112609620
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 900876960
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 900876960
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        2144908320
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var473 = 1281451258
                                                                                                                                                ^ var437;
                                                                                                                                            throw new IOException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var437 = 957121172
                                                                                                                                            ^ var437;
                                                                                                                                        double var382 = var35;
                                                                                                                                        double var392 = 1.0;
                                                                                                                                        double var384 = var382
                                                                                                                                            + var392;
                                                                                                                                        double var394 = 0.05;
                                                                                                                                        var374 = var384
                                                                                                                                            - var394;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -36282879
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1571;
                                                                                                                                        }

                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            1954237684
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 46579253
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IOException();
                                                                                                                                        } catch (IOException var407) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var437
                                                                                                                                            )) {
                                                                                                                                                case 1299512938:
                                                                                                                                                    var437 = m507(
                                                                                                                                                        var437,
                                                                                                                                                        2020055100
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case 1577859490:
                                                                                                                                                    var437 = 2047377605
                                                                                                                                                        ^ var437;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -1907867767
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1566;
                                                                                                                                        }

                                                                                                                                        var437 ^= 1196149034;
                                                                                                                                    } else {
                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            1248683266
                                                                                                                                        );
                                                                                                                                        double var372 = var35;
                                                                                                                                        double var388 = 0.05;
                                                                                                                                        var374 = var372
                                                                                                                                            + var388;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 1725522610
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            while (true) {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != -661177966
                                                                                                                                                ) {
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        673638628
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    int var483 = 718726882
                                                                                                                                                        ^ var437;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            == 1725522610
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var437
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                475220575
                                                                                                                                                                    ^ var437
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var483 = 1500187678
                                                                                                                                                            ^ var437;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        var437 = 978969229
                                                                                                                                            ^ var437;
                                                                                                                                    }

                                                                                                                                    
                                                                                                                                    RotationUtils.Rotation var152 = RotationUtils.lookAt(
                                                                                                                                        var151,
                                                                                                                                        var175
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var402 = var152;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1273596197
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1566;
                                                                                                                                    }

                                                                                                                                    var437 = 248327546
                                                                                                                                        ^ var437;
                                                                                                                                    ArrayList var153 = var37;
                                                                                                                                    AimSearchUtil.Candidate var176 = new AimSearchUtil.Candidate(
                                                                                                                                        var267,
                                                                                                                                        var339,
                                                                                                                                        var360
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var261 = var402;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1031856885
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -1031856885
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    572775293
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var482 = 477676890
                                                                                                                                            ^ var437;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var437 = 1206815291
                                                                                                                                        ^ var437;
                                                                                                                                    float var262 = var261.getYaw();
                                                                                                                                    float var309 = par5;
                                                                                                                                    float var263 = var262
                                                                                                                                        - var309;
                                                                                                                                    float var264 = MathHelper.wrapAngleTo180_float(
                                                                                                                                        var263
                                                                                                                                    );
                                                                                                                                    float var265 = Math.abs(
                                                                                                                                        var264
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var310 = var402;
                                                                                                                                    float var311 = var310.getPitch();
                                                                                                                                    float var337 = (float)par6;
                                                                                                                                    float var312 = var311
                                                                                                                                        - var337;
                                                                                                                                    float var313 = Math.abs(
                                                                                                                                        var312
                                                                                                                                    );
                                                                                                                                    float var266 = var265
                                                                                                                                        + var313;
                                                                                                                                    double var267 = var266;
                                                                                                                                    RotationUtils.Rotation var338 = var402;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -49591087
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != -49591087
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    313893534
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var481 = 1916625580
                                                                                                                                            ^ var437;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var437 = 1937547162
                                                                                                                                        ^ var437;
                                                                                                                                    float var339 = var338.getYaw();
                                                                                                                                    RotationUtils.Rotation var359 = var402;
                                                                                                                                    float var360 = var359.getPitch();
                                                                                                                                    
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != 1726984194
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1565;
                                                                                                                                    }

                                                                                                                                    var437 = 1504709961
                                                                                                                                        ^ var437;
                                                                                                                                    boolean var154 = var153.add(
                                                                                                                                        var176
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1418732984
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1559;
                                                                                                                                    }

                                                                                                                                    var437 = 1822569457
                                                                                                                                        ^ var437;
                                                                                                                                    Vec3 var155 = par2;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -830585405
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1561;
                                                                                                                                    }

                                                                                                                                    var437 = 1515198319
                                                                                                                                        ^ var437;
                                                                                                                                    Vec3 var177 = new Vec3(
                                                                                                                                        var284,
                                                                                                                                        var346,
                                                                                                                                        var380
                                                                                                                                    );
                                                                                                                                    byte var269 = var30;
                                                                                                                                    double var284;
                                                                                                                                    if (var269
                                                                                                                                        != (
                                                                                                                                            597680087
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 486473401
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1707;
                                                                                                                                        }

                                                                                                                                        var437 = 499961349
                                                                                                                                            ^ var437;
                                                                                                                                        double var270 = var31;
                                                                                                                                        double var340 = 1.0;
                                                                                                                                        double var272 = var270
                                                                                                                                            + var340;
                                                                                                                                        double var342 = 0.05;
                                                                                                                                        var284 = var272
                                                                                                                                            - var342;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -224883055
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1720;
                                                                                                                                        }

                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            690347477
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                != 225852475
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                        } catch (IllegalAccessException var406) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var437
                                                                                                                                            )) {
                                                                                                                                                case -1145675720:
                                                                                                                                                    var437 = m507(
                                                                                                                                                        var437,
                                                                                                                                                        1306333637
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case 1333553624:
                                                                                                                                                    var437 = m507(
                                                                                                                                                        var437,
                                                                                                                                                        1396986105
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -715198958
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1579;
                                                                                                                                        }

                                                                                                                                        label1358:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var437
                                                                                                                                            )) {
                                                                                                                                                case 116570022:
                                                                                                                                                    break;
                                                                                                                                                case 220537408:
                                                                                                                                                    break label1358;
                                                                                                                                                case 262973196:
                                                                                                                                                    var437 ^= 29022476;
                                                                                                                                                    break label1358;
                                                                                                                                                case 1222016139:
                                                                                                                                                default:
                                                                                                                                                    break label1561;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        var437 = m507(
                                                                                                                                            var437,
                                                                                                                                            2100577133
                                                                                                                                        );
                                                                                                                                        double var282 = var31;
                                                                                                                                        double var351 = 0.05;
                                                                                                                                        var284 = var282
                                                                                                                                            + var351;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != -178461230
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1583;
                                                                                                                                        }

                                                                                                                                        var437 = 96114804
                                                                                                                                            ^ var437;
                                                                                                                                    }

                                                                                                                                    double var344 = var33;
                                                                                                                                    double var376 = var397;
                                                                                                                                    double var346 = var344
                                                                                                                                        + var376;
                                                                                                                                    double var378 = var35;
                                                                                                                                    double var390 = var400;
                                                                                                                                    double var380 = var378
                                                                                                                                        + var390;
                                                                                                                                    
                                                                                                                                    RotationUtils.Rotation var156 = RotationUtils.lookAt(
                                                                                                                                        var155,
                                                                                                                                        var177
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var44 = var156;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -662165902
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != 1299512938
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    549708652
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var478 = 2055487767
                                                                                                                                                    ^ var437;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        == -662165902
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1175720395
                                                                                                                                                                ^ var437
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var478 = 1383336918
                                                                                                                                                        ^ var437;
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var437 = 312858031
                                                                                                                                        ^ var437;
                                                                                                                                    ArrayList var157 = var37;
                                                                                                                                    AimSearchUtil.Candidate var178 = new AimSearchUtil.Candidate(
                                                                                                                                        var280,
                                                                                                                                        var350,
                                                                                                                                        var362
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var274 = var44;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != 1302760202
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1578;
                                                                                                                                    }

                                                                                                                                    var437 = 1384312756
                                                                                                                                        ^ var437;
                                                                                                                                    float var275 = var274.getYaw();
                                                                                                                                    float var314 = par5;
                                                                                                                                    float var276 = var275
                                                                                                                                        - var314;
                                                                                                                                    float var277 = MathHelper.wrapAngleTo180_float(
                                                                                                                                        var276
                                                                                                                                    );
                                                                                                                                    float var278 = Math.abs(
                                                                                                                                        var277
                                                                                                                                    );
                                                                                                                                    RotationUtils.Rotation var315 = var44;
                                                                                                                                    float var316 = var315.getPitch();
                                                                                                                                    float var348 = (float)par6;
                                                                                                                                    float var317 = var316
                                                                                                                                        - var348;
                                                                                                                                    float var318 = Math.abs(
                                                                                                                                        var317
                                                                                                                                    );
                                                                                                                                    float var279 = var278
                                                                                                                                        + var318;
                                                                                                                                    double var280 = var279;
                                                                                                                                    RotationUtils.Rotation var349 = var44;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -642648408
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1568;
                                                                                                                                    }

                                                                                                                                    var437 = 173799058
                                                                                                                                        ^ var437;
                                                                                                                                    float var350 = var349.getYaw();
                                                                                                                                    RotationUtils.Rotation var361 = var44;
                                                                                                                                    float var362 = var361.getPitch();
                                                                                                                                    
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1955708360
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1561;
                                                                                                                                    }

                                                                                                                                    var437 ^= 1689940279;
                                                                                                                                    boolean var158 = var157.add(
                                                                                                                                        var178
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -1363293309
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1579;
                                                                                                                                    }

                                                                                                                                    var437 ^= 1784695738;
                                                                                                                                    var399 += 532148939
                                                                                                                                        ^ var437;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        != -37775792
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1558;
                                                                                                                                    }

                                                                                                                                    var437 = 448576042
                                                                                                                                        ^ var437;

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 79335769
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var419) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var437
                                                                                                                                        )) {
                                                                                                                                            case 617571626:
                                                                                                                                                var437 = 790785367
                                                                                                                                                    ^ var437;
                                                                                                                                                break;
                                                                                                                                            case 677005056:
                                                                                                                                                var437 = 1857079570
                                                                                                                                                    ^ var437;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            != 1574702995
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var437
                                                                                                                                                        )
                                                                                                                                                        != 1574702995
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var437
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        56316296
                                                                                                                                                            ^ var437
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var477 = 2123929484
                                                                                                                                                ^ var437;
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var437 = 1517056740
                                                                                                                                            ^ var437;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    != -1453035960
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1693627392
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var465 = 1221896185
                                                                                                                                    ^ var437;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        == -1000866941
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1350026127
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var465 = 1317436311
                                                                                                                                        ^ var437;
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
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                != -237988614
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                613200877
                                                                                                                                    ^ var437
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            int var575 = 278644680
                                                                                                                                ^ var437;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    == -1939239125
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        341195815
                                                                                                                                            ^ var437
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var575 = 707802155
                                                                                                                                    ^ var437;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        == 632026473
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var437
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1940597529
                                                                                                                                                ^ var437
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var575 = 1613308322
                                                                                                                                        ^ var437;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            == 1434889154
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var437
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1785430083
                                                                                                                                                    ^ var437
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var575 = 2002499252
                                                                                                                                            ^ var437;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                == 1287465955
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var437
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    181997829
                                                                                                                                                        ^ var437
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var575 = 225686915
                                                                                                                                                ^ var437;
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            != -1934471528
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            538946426
                                                                                                                                ^ var437
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var572 = 1819115586
                                                                                                                            ^ var437;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                == 1534305610
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    257136320
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var572 = 1772742445
                                                                                                                                ^ var437;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    == -37775792
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var437
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        76163961
                                                                                                                                            ^ var437
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var572 = 642833109
                                                                                                                                    ^ var437;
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
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        != -1418732984
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        923142829
                                                                                                                            ^ var437
                                                                                                                    )) {
                                                                                                                    int var570 = 992740426
                                                                                                                        ^ var437;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == 529998666
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                389756097
                                                                                                                                    ^ var437
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var570 = 491787635
                                                                                                                            ^ var437;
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
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    != -905287126
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == (
                                                                                                                    289621648
                                                                                                                        ^ var437
                                                                                                                )) {
                                                                                                                int var564 = 1247716843
                                                                                                                    ^ var437;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == 549111875
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1890721468
                                                                                                                                ^ var437
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var564 = 240000036
                                                                                                                        ^ var437;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == 1195608161
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                374618277
                                                                                                                                    ^ var437
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var564 = 1628377518
                                                                                                                            ^ var437;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                == 775035323
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var437
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1901446047
                                                                                                                                        ^ var437
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var564 = 1094987166
                                                                                                                                ^ var437;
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
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                != -830585405
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            == (
                                                                                                                705552284
                                                                                                                    ^ var437
                                                                                                            )) {
                                                                                                            int var560 = 337478479
                                                                                                                ^ var437;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == -1955708360
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        209678652
                                                                                                                            ^ var437
                                                                                                                    )) {
                                                                                                                var560 = 2004347940
                                                                                                                    ^ var437;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == 1921353161
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1731090880
                                                                                                                                ^ var437
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var560 = 1096533136
                                                                                                                        ^ var437;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == 1443434770
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                307468935
                                                                                                                                    ^ var437
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var560 = 1457180632
                                                                                                                            ^ var437;
                                                                                                                        throw new IOException(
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
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            != 1051488778
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var437
                                                                                                        )
                                                                                                        == (
                                                                                                            355479314
                                                                                                                ^ var437
                                                                                                        )) {
                                                                                                        int var556 = 1776468329
                                                                                                            ^ var437;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == 1127571337
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == (
                                                                                                                    168707254
                                                                                                                        ^ var437
                                                                                                                )) {
                                                                                                            var556 = 1464423309
                                                                                                                ^ var437;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == 855449897
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        103192826
                                                                                                                            ^ var437
                                                                                                                    )) {
                                                                                                                var556 = 310485878
                                                                                                                    ^ var437;
                                                                                                                throw new RuntimeException(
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
                                                                                                            var437
                                                                                                        )
                                                                                                        != -1284065509
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var437
                                                                                                    )
                                                                                                    == (
                                                                                                        957071705
                                                                                                            ^ var437
                                                                                                    )) {
                                                                                                    int var552 = 372772991
                                                                                                        ^ var437;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            == 2034450760
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            == (
                                                                                                                1861405455
                                                                                                                    ^ var437
                                                                                                            )) {
                                                                                                        var552 = 792355090
                                                                                                            ^ var437;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == -1985307495
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == (
                                                                                                                    262980747
                                                                                                                        ^ var437
                                                                                                                )) {
                                                                                                            var552 = 868064147
                                                                                                                ^ var437;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == -2055216485
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1622507093
                                                                                                                            ^ var437
                                                                                                                    )) {
                                                                                                                var552 = 186860947
                                                                                                                    ^ var437;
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
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var437
                                                                                                    )
                                                                                                    != -1015541653
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == (1819311359 ^ var437)
                                                                                                )
                                                                                             {
                                                                                                int var543 = 1610684073
                                                                                                    ^ var437;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var437
                                                                                                        )
                                                                                                        == 1010940307
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var437
                                                                                                        )
                                                                                                        == (
                                                                                                            1580137269
                                                                                                                ^ var437
                                                                                                        )) {
                                                                                                    var543 = 122929129
                                                                                                        ^ var437;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            == 1481430921
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var437
                                                                                                            )
                                                                                                            == (
                                                                                                                1926099953
                                                                                                                    ^ var437
                                                                                                            )) {
                                                                                                        var543 = 844649761
                                                                                                            ^ var437;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == 1384512218
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var437
                                                                                                                )
                                                                                                                == (
                                                                                                                    1594334652
                                                                                                                        ^ var437
                                                                                                                )) {
                                                                                                            var543 = 720576495
                                                                                                                ^ var437;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == -391975008
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var437
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1615844900
                                                                                                                            ^ var437
                                                                                                                    )) {
                                                                                                                var543 = 1900622034
                                                                                                                    ^ var437;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == -1740488526
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var437
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            410002800
                                                                                                                                ^ var437
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var543 = 524114992
                                                                                                                        ^ var437;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == -389646134
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var437
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                549754529
                                                                                                                                    ^ var437
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var543 = 997735730
                                                                                                                            ^ var437;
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

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                != -1130744246
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == (1009111064 ^ var437)) {
                                                                                            int var540 = 1512003280
                                                                                                ^ var437;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var437
                                                                                                    )
                                                                                                    == 1726984194
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var437
                                                                                                    )
                                                                                                    == (
                                                                                                        357727086
                                                                                                            ^ var437
                                                                                                    )) {
                                                                                                var540 = 1585862932
                                                                                                    ^ var437;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var437
                                                                                                        )
                                                                                                        == 619625923
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var437
                                                                                                        )
                                                                                                        == (
                                                                                                            1896531102
                                                                                                                ^ var437
                                                                                                        )) {
                                                                                                    var540 = 1694333906
                                                                                                        ^ var437;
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
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            != -1273596197
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var437
                                                                                        )
                                                                                        == (25391049 ^ var437)) {
                                                                                        int var490 = 1825509961
                                                                                            ^ var437;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == -1907867767
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == (1102008889 ^ var437)
                                                                                            )
                                                                                         {
                                                                                            var490 = 1519823685
                                                                                                ^ var437;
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
                                                                                            var437
                                                                                        )
                                                                                        != -431356079
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    == (1223616941 ^ var437)) {
                                                                                    int var537 = 1180012048 ^ var437;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == 264011467
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == (2046712416 ^ var437)) {
                                                                                        var537 = 970086305 ^ var437;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == -1342448984
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == (1464401798 ^ var437)
                                                                                            )
                                                                                         {
                                                                                            var537 = 115796989 ^ var437;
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
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    != -1780910263
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var437
                                                                                )
                                                                                == (1962786508 ^ var437)) {
                                                                                int var534 = 264714541 ^ var437;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var437
                                                                                        )
                                                                                        == -914151958
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var437
                                                                                        )
                                                                                        == (1398745466 ^ var437)) {
                                                                                    var534 = 419018956 ^ var437;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == -642648408
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == (1980841190 ^ var437)) {
                                                                                        var534 = 644400079 ^ var437;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                != -1438481342
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            == (606795474 ^ var437)) {
                                                                            int var532 = 1719181564 ^ var437;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    == -1913524552
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    == (1395126182 ^ var437)) {
                                                                                var532 = 1173772777 ^ var437;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            != -1807011437
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        == (1555171261 ^ var437)) {
                                                                        int var530 = 104582805 ^ var437;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == -1560112182
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == (861031305 ^ var437)) {
                                                                            var530 = 1501958986 ^ var437;
                                                                            throw new RuntimeException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        != 1186106752
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                    == (1699007280 ^ var437)) {
                                                                    int var523 = 1046232459 ^ var437;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            == -1784910151
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            == (988266761 ^ var437)) {
                                                                        var523 = 1018059398 ^ var437;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == -36282879
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == (206014422 ^ var437)) {
                                                                            var523 = 1490410345 ^ var437;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    == 1603012056
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var437
                                                                                    )
                                                                                    == (252770097 ^ var437)) {
                                                                                var523 = 948160967 ^ var437;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var437
                                                                                        )
                                                                                        == 617571626
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var437
                                                                                        )
                                                                                        == (776201537 ^ var437)) {
                                                                                    var523 = 451009170 ^ var437;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == -1154491960
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var437
                                                                                            )
                                                                                            == (1356863160 ^ var437)) {
                                                                                        var523 = 380900745 ^ var437;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == 1219896841
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var437
                                                                                                )
                                                                                                == (1833042222 ^ var437)
                                                                                            )
                                                                                         {
                                                                                            var523 = 1746961172
                                                                                                ^ var437;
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

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                    != -1492373575
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                == (263859938 ^ var437)) {
                                                                int var515 = 1002180473 ^ var437;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        == -1487288847
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        == (1934727438 ^ var437)) {
                                                                    var515 = 1664975120 ^ var437;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -1145675720) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                            == (1124940804 ^ var437)) {
                                                            int var510 = 1270232062 ^ var437;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -975779821
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                    == (1691664415 ^ var437)) {
                                                                var510 = 1521315386 ^ var437;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        == -590268056
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                        == (1139075529 ^ var437)) {
                                                                    var510 = 42178230 ^ var437;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            == 244486497
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                            == (356581597 ^ var437)) {
                                                                        var510 = 1466529763 ^ var437;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == -824428744
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                                == (1227929592 ^ var437)) {
                                                                            var510 = 1105387249 ^ var437;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 1333553624) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                        == (879404339 ^ var437)) {
                                                        int var500 = 2079329617 ^ var437;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -1860170062
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                                == (1763177525 ^ var437)) {
                                                            var500 = 1687122845 ^ var437;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 2111983144) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != (881695806 ^ var437));

                                            int var499 = 1828449717 ^ var437;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -1389469687) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1656113384 ^ var437)) {
                                                int var493 = 615545574 ^ var437;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 486473401
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                        == (615918968 ^ var437)) {
                                                    var493 = 895956838 ^ var437;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 456890049) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (679241471 ^ var437)) {
                                            int var496 = 687158139 ^ var437;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -1402103414
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1319582401 ^ var437)) {
                                                var496 = 981837100 ^ var437;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 1919423626) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1937721735 ^ var437)) {
                                        int var502 = 1145024104 ^ var437;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -1231681087
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (708517921 ^ var437)) {
                                            var502 = 926846427 ^ var437;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 1302760202
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1322775598 ^ var437)) {
                                                var502 = 1816478293 ^ var437;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -435355549
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437)
                                                        == (197742182 ^ var437)) {
                                                    var502 = 965858911 ^ var437;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -1363293309) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (353053852 ^ var437)) {
                                    int var506 = 1561004040 ^ var437;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -179281126
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (290505179 ^ var437)) {
                                        var506 = 365412228 ^ var437;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 371395113
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (2099527100 ^ var437)) {
                                            var506 = 1215668779 ^ var437;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -715198958
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (180749917 ^ var437)) {
                                                var506 = 379797070 ^ var437;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -1680500741) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (692605504 ^ var437)) {
                                int var519 = 1959871323 ^ var437;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 1139986818
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1248823923 ^ var437)) {
                                    var519 = 1138835360 ^ var437;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 1140441978) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1432611162 ^ var437)) {
                            int var487 = 560504060 ^ var437;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -442090648
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1401470145 ^ var437)) {
                                var487 = 1329648591 ^ var437;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 44745939
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1925115831 ^ var437)) {
                                    var487 = 1913272902 ^ var437;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -1956031470) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (2105492002 ^ var437)) {
                        int var517 = 1329152621 ^ var437;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == 398418088
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1176519482 ^ var437)) {
                            var517 = 1374093745 ^ var437;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != -178461230) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != (689385631 ^ var437));

            int var480 = 896439010 ^ var437;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) != 1583936011) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (357724662 ^ var437)) {
                int var474 = 473652418 ^ var437;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -224883055
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (1040249512 ^ var437)) {
                    var474 = 2039820140 ^ var437;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == -548552246
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var437) == (597314358 ^ var437)) {
                        var474 = 562741142 ^ var437;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private static double m503(double par0) {
        int var15 = 1975394213 ^ 547071621 ^ 1553083516;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1304210144) {
            var15 = 820419889 ^ var15;
            double var2 = par0;
            double var4 = 0.0;
            double var38;
            int var6 = (var38 = var2 - var4) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
            if (var6 < (961611885 ^ var15)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -897039511) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -897039511) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (537469033 ^ var15));

                    int var37 = 126298844 ^ var15;
                    throw new IOException("double");
                } else {
                    var15 = 1410319438 ^ var15;
                    double var41 = 0.0;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1794531611) {
                        var15 = 70025734 ^ var15;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 206380565) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var16) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                case 1026543753:
                                    var15 = m507(var15, 2027507951);
                                    break;
                                case 1267888427:
                                    var15 = 906945755 ^ var15;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -68855822) {
                            var15 = 295156448 ^ var15;
                            return var41;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1794531611) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (431145449 ^ var15)) {
                            int var35 = 21105241 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -68855822
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1852898769 ^ var15)) {
                                var35 = 811270829 ^ var15;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            } else {
                label205: {
                    var15 = m507(var15, 571113045);
                    double var7 = par0;
                    double var12 = 1.0;
                    double var39;
                    int var9 = (var39 = var7 - var12) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                    if (var9 > (458978872 ^ var15)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -623136320) {
                            var15 ^= 1457723493;
                            double var40 = 1.0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1841525482) {
                                var15 = 1792562810 ^ var15;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 206195627) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var17) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                        case 246554112:
                                            var15 = m507(var15, 1039609010);
                                            break;
                                        case 989970745:
                                            var15 = 457267029 ^ var15;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -519341167) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -519341167) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1916431789 ^ var15));

                                        int var34 = 658239422 ^ var15;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                            case 75561933:
                                                var15 = 1925873516 ^ var15;
                                                return var40;
                                            case 1046352889:
                                                return var40;
                                            case 1920715709:
                                                break;
                                            case 2097722273:
                                            default:
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1267888427) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15)
                                                        == (1718074629 ^ var15)) {
                                                        int var32 = 426707536 ^ var15;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 2002288882
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15)
                                                                == (1033604534 ^ var15)) {
                                                            var32 = 1548173829 ^ var15;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                        }
                                    }
                                }
                            }
                            break label205;
                        }
                    } else {
                        label192: {
                            label172:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                    case 83963479:
                                        var15 ^= 1668808412;
                                        break label172;
                                    case 1228097934:
                                        break;
                                    case 1254146503:
                                        break label172;
                                    case 1702030546:
                                    default:
                                        break label192;
                                }
                            }

                            double var10 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1050392797) {
                                var15 = 919050490 ^ var15;
                                return var10;
                            }
                            break label205;
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -623136320) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (785729080 ^ var15));

                    int var29 = 388165906 ^ var15;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1841525482) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (387079273 ^ var15)) {
                        int var30 = 52358013 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1050392797
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (979314062 ^ var15)) {
                            var30 = 1417661075 ^ var15;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1304210144) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (142679475 ^ var15)) {
                    int var10000 = 786195941 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 246554112
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (673933976 ^ var15)) {
                        var10000 = 919823390 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 989970745
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1108212750 ^ var15)) {
                            var10000 = 2044341467 ^ var15;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    private static double m504(double par0, double par1) {
        int var19 = 373713328 ^ 456880963 ^ 1553083516;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1887849350) {
            var19 = 1127406854 ^ var19;
            double var4 = par0;
            double var6 = Math.random();
            double var8 = par1;
            double var10 = par0;
            double var16 = var8 - var10;
            double var14 = var6 * var16;
            return var4 + var14;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1887849350) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (256951721 ^ var19)) {
                int var10000 = 1569840906 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1762698168
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1217408108 ^ var19)) {
                    var10000 = 1604837803 ^ var19;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f711[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f711[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f711[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f711[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f711[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f711[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f711[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f711[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f711[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f711[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f711[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f711[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f711[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f711[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f711[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var6 = 1611110157 ^ 1773142606 ^ Integer.parseInt("1835820371");
        int var3 = new Random(7843563443455666796L).nextInt();
        f709 = 735013349 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 652181635) {
            var6 = 2094850125 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f708 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 652181635) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (678220774 ^ var6)) {
                    int var10000 = 1953246848 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1070038296
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1858638234 ^ var6)) {
                        var10000 = 893697277 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String serfugjubl(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m506() {
        return new byte[]{
            104,
            121,
            113,
            79,
            112,
            79,
            18,
            94,
            108,
            42,
            57,
            105,
            46,
            36,
            31,
            27,
            90,
            82,
            14,
            38,
            34,
            3,
            107,
            34,
            60,
            83,
            56,
            39,
            29,
            98,
            75,
            16,
            52,
            7,
            22,
            115,
            21,
            112,
            48,
            62,
            35,
            8,
            114,
            43,
            117,
            72,
            4,
            77,
            2,
            71,
            17,
            33,
            35,
            126,
            75,
            75,
            95,
            34,
            61,
            111,
            125,
            85,
            4,
            52,
            125,
            101,
            1,
            12,
            101,
            119,
            115,
            73,
            70,
            80,
            47,
            26,
            59,
            68,
            68,
            27,
            7,
            122,
            110,
            113,
            74,
            30,
            79,
            67,
            8,
            84,
            104,
            57,
            13,
            75,
            15,
            39,
            48,
            59,
            16,
            106,
            53,
            55,
            56,
            110,
            48,
            120,
            57,
            20,
            80,
            95,
            15,
            3,
            63,
            8,
            35,
            87,
            68,
            91,
            20,
            59,
            29,
            84,
            23,
            97,
            10,
            101
        };
    }

    private static int m507(int par0, int par1) {
        return par1 ^ par0;
    }

    public static final class AimResult {
        public BlockPos blockPos;
        public EnumFacing face;
        public float yaw;
        public float pitch;
        private static int f1969;
        private transient int f1970;
        private static String[] f1971 = new String[13];

        public AimResult(BlockPos par0, EnumFacing par1, float par2, float par3) {
        super();
            int var16 = 252644825 ^ 1107469884;
            
            
            var16 = 45518731 ^ var16;
            var16 = 580254395 ^ 1595213180 ^ Integer.parseInt("842783657");
            this.f1970 = 1112361699 ^ f1969;
            var16 = m2020(var16, 1314723377);
            var16 = 1338994317 ^ var16;
            AimSearchUtil.AimResult var7 = this;
            BlockPos var6 = par0;
            var7.blockPos = var6;
            var16 = 140466735 ^ var16;
            AimSearchUtil.AimResult var8 = this;
            EnumFacing var11 = par1;
            var8.face = var11;
            var16 = 1888890373 ^ var16;
            AimSearchUtil.AimResult var9 = this;
            float var12 = par2;
            var9.yaw = var12;
            var16 = 488901827 ^ var16;
            AimSearchUtil.AimResult var10 = this;
            float var13 = par3;
            var10.pitch = var13;
            var16 = 1485216153 ^ var16;
        }

        static {
            f1971[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1971[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
            f1971[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
            f1971[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
            f1971[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
            f1971[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
            f1971[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
            f1971[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
            f1971[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1971[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
            f1971[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
            f1971[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
            f1971[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
            int var3 = new Random(-951749805750299925L).nextInt();
            f1969 = 459657820 ^ var3;
        }

        private static int m2020(int par0, int par1) {
            return par0 ^ par1;
        }
    }

    private static final class Candidate {
        double cost;
        float yaw;
        float pitch;
        private static int f2528;
        private transient int f2529;
        private static String[] f2530 = new String[17];

        Candidate(double par0, float par1, float par2) {
        super();
            int var15 = 1958746184 ^ 1749483648;
            
            
            var15 = 66433818 ^ var15;
            var15 = 248607172 ^ 1243803534 ^ Integer.parseInt("1535194520");
            this.f2529 = 1873228664 ^ f2528;
            var15 = m2623(var15, 660476237);
            var15 = 331088427 ^ var15;
            AimSearchUtil.Candidate var8 = this;
            double var6 = par0;
            var8.cost = var6;
            var15 = 376811566 ^ var15;
            AimSearchUtil.Candidate var9 = this;
            float var11 = par2;
            var9.yaw = var11;
            var15 = 736609261 ^ var15;
            AimSearchUtil.Candidate var10 = this;
            float var12 = par21;
            var10.pitch = var12;
            var15 = 397447058 ^ var15;
        }

        static {
            f2530[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
            f2530[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
            f2530[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
            f2530[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
            f2530[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
            f2530[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
            f2530[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
            f2530[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
            f2530[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
            f2530[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
            f2530[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
            f2530[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
            f2530[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
            f2530[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
            f2530[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
            f2530[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
            f2530[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
            int var3 = new Random(-1647588736945204395L).nextInt();
            f2528 = 1331762296 ^ var3;
        }

        private static int m2623(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
