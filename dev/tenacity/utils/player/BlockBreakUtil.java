package dev.tenacity.utils.player;


import dev.tenacity.utils.client.TenacityViaManager;
import dev.tenacity.module.impl.movement.Flight;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class BlockBreakUtil {
    private static final Minecraft f2018;
    private static int f2019;
    private transient int f2020;
    private static byte[] f2021 = m2075();
    private static String[] f2022 = new String[15];

    public BlockBreakUtil() {
        super();
        int var4 = 1051221174 ^ 1479373174;
        
        
        var4 = 1118678420 ^ var4;
        var4 = 1551961448 ^ 966178038 ^ Integer.parseInt("1094662602");
        this.f2020 = 1800415224 ^ f2019;
        var4 = 2003675318 ^ var4;
    }

    public static boolean destroyBlock(World par0, BlockPos par1, boolean par2) {
        int var33 = 1252501765 ^ 1772562765 ^ 1579436823;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -383362309) {
            var33 ^= 1602244184;
            World var3 = par0;
            BlockPos var4 = par1;
            IBlockState var10 = var3.getBlockState(var4);
            IBlockState var8 = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 354691129) {
                var33 = 910343001 ^ var33;
                IBlockState var11 = var8;
                Block var12 = var11.getBlock();
                Block var9 = var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1489898768) {
                    label110: {
                        var33 = 646418986 ^ var33;
                        World var13 = par0;
                        short var21 = (short)(845261733 ^ var33);
                        BlockPos var5 = par1;
                        IBlockState var6 = var8;
                        int var28 = Block.getStateId(var6);
                        var13.playAuxSFX(var21, var5, var28);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1827839071) {
                            var33 = 1916085612 ^ var33;
                            Block var14 = var9;
                            Material var15 = var14.getMaterial();
                            Material var22 = Material.air;
                            if (var15 == var22) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 44320962) {
                                    var33 = 347411805 ^ var33;
                                    return (((byte)(1424071749 ^ var33)) != 0);
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 44320962) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1956056883 ^ var33));

                                int var45 = 1260325603 ^ var33;
                                throw new IllegalAccessException("double");
                            }

                            var33 = m2076(var33, 2013864518);
                            byte var17 = (byte)((par2) ? 1 : 0);
                            if (var17 != (945662814 ^ var33)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1024632079) {
                                    var33 ^= 663031765;
                                    Block var18 = var9;
                                    World var23 = par0;
                                    BlockPos var25 = par1;
                                    IBlockState var29 = var8;
                                    byte var7 = (byte)(534291595 ^ var33);
                                    var18.dropBlockAsItem(var23, var25, var29, var7);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -20634536) {
                                        var33 ^= 314889245;
                                        break label110;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1024632079) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1148305839 ^ var33)) {
                                        int var43 = 676280996 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -20634536
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1483895423 ^ var33)) {
                                            var43 = 1313593587 ^ var33;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            label89:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                    case 221594715:
                                        var33 ^= 893508552;
                                        break label110;
                                    case 396936729:
                                        break;
                                    case 1019258388:
                                    default:
                                        break label89;
                                    case 1192575086:
                                        break label110;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1827839071) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (61559954 ^ var33)) {
                                int var41 = 656975348 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1759741104
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (733251539 ^ var33)) {
                                    var41 = 1656499695 ^ var33;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    World var19 = par0;
                    BlockPos var24 = par1;
                    Block var26 = Blocks.air;
                    IBlockState var27 = var26.getDefaultState();
                    byte var30 = (byte)(219967637 ^ var33);
                    return var19.setBlockState(var24, var27, var30);
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1489898768) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (740995155 ^ var33));

                int var40 = 766816979 ^ var33;
                throw new IllegalAccessException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 354691129) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (250369347 ^ var33)) {
                int var10000 = 175491705 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1492327894
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1944712990 ^ var33)) {
                    var10000 = 475559629 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -383362309
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1456118635 ^ var33)) {
                        var10000 = 812493762 ^ var33;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static boolean onItemUse(
        ItemBlock par0,
        ItemStack par1,
        EntityPlayer par2,
        World par3,
        BlockPos par4,
        EnumFacing par5,
        float par6,
        float par7,
        float par8
    ) {
        int var176;
        label336: {
            label307: {
                label306: {
                    label318: {
                        var176 = 2033314109 ^ 1644278484 ^ 1579436823;
                        label303:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 681609202) {
                            var176 = 856879818 ^ var176;
                            World var9 = par3;
                            BlockPos var10 = par4;
                            IBlockState var24 = var9.getBlockState(var10);
                            IBlockState var20 = var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1338568285) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2054814345) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (622910420 ^ var176)) {
                                        int var206 = 483769239 ^ var176;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == -1338568285
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1792122777 ^ var176)) {
                                            var206 = 820561457 ^ var176;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            var176 = 1886870936 ^ var176;
                            IBlockState var25 = var20;
                            Block var26 = var25.getBlock();
                            Block var21 = var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 864943456) {
                                break label318;
                            }

                            var176 ^= 388112425;
                            Block var27 = var21;
                            World var64 = par3;
                            BlockPos var11 = par4;
                            byte var28 = (byte)((var27.isReplaceable(var64, var11)) ? 1 : 0);
                            if (var28 == (290692997 ^ var176)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1969423320) {
                                    break label318;
                                }

                                var176 = 2079023002 ^ var176;
                                BlockPos var29 = par4;
                                EnumFacing var65 = par5;
                                BlockPos var30 = var29.offset(var65);
                                par4 = var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 1439039739) {
                                    break label303;
                                }

                                var176 = 1338566327 ^ var176;
                            } else {
                                var176 = 874756397 ^ var176;
                            }

                            ItemStack var31 = par1;
                            int var32 = var31.stackSize;
                            if (var32 == (628106920 ^ var176)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 729888065) {
                                    var176 = 2030314690 ^ var176;
                                    return (((byte)(1551106666 ^ var176)) != 0);
                                }
                                break label306;
                            }

                            var176 = 1179218686 ^ var176;
                            EntityPlayer var33 = par2;
                            BlockPos var66 = par4;
                            EnumFacing var90 = par5;
                            ItemStack var12 = par1;
                            byte var34 = (byte)((var33.canPlayerEdit(var66, var90, var12)) ? 1 : 0);
                            if (var34 == (1664701526 ^ var176)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 432710323) {
                                    var176 = 1282829063 ^ var176;
                                    return (((byte)(793722705 ^ var176)) != 0);
                                }
                                break label318;
                            }

                            var176 = 1117321325 ^ var176;
                            World var35 = par3;
                            ItemBlock var67 = par0;
                            Block var68 = var67.getBlock();
                            BlockPos var91 = par4;
                            byte var104 = (byte)(564243515 ^ var176);
                            EnumFacing var13 = par5;
                            Object var14 = null;
                            ItemStack var15 = par1;
                            byte var36 = (byte)((var35.canBlockBePlaced(
                                var68, var91, (var104 != 0), var13, (Entity)var14, var15
                            )) ? 1 : 0);


                            if (var36 == (564243515 ^ var176)) {
                                var176 = m2076(var176, 1053833069);
                                return (((byte)(527539030 ^ var176)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 218980825) {
                                break label306;
                            }

                            var176 ^= 1312609839;
                            ItemBlock var38 = par0;
                            ItemStack var69 = par1;
                            int var70 = var69.getMetadata();
                            int var39 = var38.getMetadata(var70);
                            int var22 = var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2095829155) {
                                break label306;
                            }

                            var176 = 541813227 ^ var176;
                            ItemBlock var40 = par0;
                            Block var41 = var40.getBlock();
                            World var71 = par3;
                            BlockPos var92 = par4;
                            EnumFacing var105 = par5;
                            float var121 = par6;
                            float var133 = par7;
                            float var143 = par8;
                            int var16 = var22;
                            EntityPlayer var17 = par2;
                            IBlockState var42 = var41.onBlockPlaced(
                                var71, var92, var105, var121, var133, var143, var16, var17
                            );
                            IBlockState var23 = var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2125504506) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2125504506) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != (1381957901 ^ var176));

                                int var198 = 337423764 ^ var176;
                                throw new IllegalAccessException("double");
                            }

                            var176 = 1249277352 ^ var176;
                            World var43 = par3;
                            BlockPos var72 = par4;
                            IBlockState var93 = var23;
                            byte var106 = (byte)(94398036 ^ var176);
                            byte var44 = (byte)((var43.setBlockState(var72, var93, var106)) ? 1 : 0);
                            if (var44 == (94398039 ^ var176)) {
                                var176 = 217100370 ^ var176;
                                return (((byte)(156292612 ^ var176)) != 0);
                            }

                            label280:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 755184312) {
                                var176 = 348373935 ^ var176;
                                World var45 = par3;
                                BlockPos var73 = par4;
                                IBlockState var46 = var45.getBlockState(var73);
                                IBlockState var163 = var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1961021504) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1961021504) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1451315612 ^ var176)) {
                                            int var196 = 1826063746 ^ var176;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == -1774253917
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (985928500 ^ var176)) {
                                                var196 = 1019190130 ^ var176;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var176 = 1130716895 ^ var176;
                                IBlockState var47 = var163;
                                Block var48 = var47.getBlock();
                                ItemBlock var74 = par0;
                                Block var75 = var74.getBlock();
                                if (var48 == var75) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1875388102) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1875388102) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != (1637820015 ^ var176));

                                        int var185 = 772612692 ^ var176;
                                        throw new IllegalAccessException("double");
                                    }

                                    var176 = 1332717476 ^ var176;
                                    World var49 = par3;
                                    EntityPlayer var76 = par2;
                                    BlockPos var94 = par4;
                                    ItemStack var107 = par1;
                                    boolean var50 = ItemBlock.setTileEntityNBT(var49, var76, var94, var107);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -347413480) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -476048558) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (901368255 ^ var176)) {
                                                int var182 = 1458565642 ^ var176;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == -347413480
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176)
                                                        == (2077383042 ^ var176)) {
                                                    var182 = 350879354 ^ var176;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == -74655056
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176)
                                                            == (1136633511 ^ var176)) {
                                                        var182 = 825966781 ^ var176;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var176 = 204424337 ^ var176;
                                    ItemBlock var51 = par0;
                                    Block var52 = var51.getBlock();
                                    World var77 = par3;
                                    BlockPos var95 = par4;
                                    IBlockState var108 = var163;
                                    EntityPlayer var122 = par2;
                                    ItemStack var134 = par1;
                                    var52.onBlockPlacedBy(var77, var95, var108, var122, var134);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1976516464) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1976516464) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != (736806904 ^ var176));

                                        int var10000 = 1828808604 ^ var176;
                                        throw new RuntimeException("double");
                                    }

                                    var176 = 1577105963 ^ var176;
                                } else {
                                    var176 = 490756382 ^ var176;
                                }

                                Set var53 = Flight.hiddenBlocks;
                                BlockPos var78 = par4;
                                byte var54 = (byte)((var53.contains(var78)) ? 1 : 0);
                                if (var54 == (1330029113 ^ var176)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2050298314) {
                                        break label307;
                                    }

                                    var176 = 75304974 ^ var176;
                                    TenacityViaManager var55 = TenacityViaManager.getInstance();
                                    int var56 = var55.getVersion();
                                    byte var79 = (byte)(1262203416 ^ var176);
                                    if (var56 != var79) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 1507692986) {
                                            break label280;
                                        }

                                        var176 = 1275691473 ^ var176;
                                        Minecraft var57 = f2018;
                                        WorldClient var58 = var57.theWorld;
                                        BlockPos var80 = par4;
                                        double var96 = 0.5;
                                        double var123 = 0.5;
                                        double var144 = 0.5;
                                        BlockPos var81 = var80.add(var96, var123, var144);
                                        ItemBlock var98 = par0;
                                        Block var99 = var98.getBlock();
                                        Block.SoundType var100 = var99.stepSound;
                                        String var101 = var100.getPlaceSound();
                                        ItemBlock var109 = par0;
                                        Block var110 = var109.getBlock();
                                        Block.SoundType var111 = var110.stepSound;
                                        float var112 = var111.getVolume();
                                        float var125 = 1.0F;
                                        float var113 = var112 + var125;
                                        float var126 = 2.0F;
                                        float var114 = var113 / var126;
                                        ItemBlock var127 = par0;
                                        Block var128 = var127.getBlock();
                                        Block.SoundType var129 = var128.stepSound;
                                        float var130 = var129.getFrequency();
                                        float var135 = 0.8F;
                                        float var131 = var130 * var135;
                                        byte var136 = (byte)(120730598 ^ var176);
                                        var58.playSoundAtPos(var81, var101, var114, var131, (var136 != 0));
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 965844784) {
                                            break label336;
                                        }

                                        label268:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var176)) {
                                                case 113186709:
                                                    var176 ^= 1979044594;
                                                case 1782578794:
                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var176) != 241383121) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var167) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var176)) {
                                                            case -1774253917:
                                                                var176 ^= 473025045;
                                                                break;
                                                            case 1571319522:
                                                                var176 = m2076(var176, 625157853);
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2008111115) {
                                                        break label336;
                                                    }

                                                    var176 = 194224556 ^ var176;
                                                    break label268;
                                                case 1575437954:
                                                default:
                                                    break label307;
                                                case 1663497049:
                                            }
                                        }
                                    } else {
                                        var176 = m2076(var176, 1786701839);
                                        World var61 = par3;
                                        BlockPos var84 = par4;
                                        int var85 = var84.getX();
                                        float var86 = var85;
                                        float var103 = 0.5F;
                                        float var87 = var86 + var103;
                                        double var88 = var87;
                                        BlockPos var115 = par4;
                                        int var116 = var115.getY();
                                        float var117 = var116;
                                        float var132 = 0.5F;
                                        float var118 = var117 + var132;
                                        double var119 = var118;
                                        BlockPos var137 = par4;
                                        int var138 = var137.getZ();
                                        float var139 = var138;
                                        float var146 = 0.5F;
                                        float var140 = var139 + var146;
                                        double var141 = var140;
                                        ItemBlock var147 = par0;
                                        Block var148 = var147.getBlock();
                                        Block.SoundType var149 = var148.stepSound;
                                        String var150 = var149.getPlaceSound();
                                        ItemBlock var151 = par0;
                                        Block var152 = var151.getBlock();
                                        Block.SoundType var153 = var152.stepSound;
                                        float var154 = var153.getVolume();
                                        float var18 = 1.0F;
                                        float var155 = var154 + var18;
                                        float var157 = 2.0F;
                                        float var156 = var155 / var157;
                                        ItemBlock var158 = par0;
                                        Block var159 = var158.getBlock();
                                        Block.SoundType var160 = var159.stepSound;
                                        float var161 = var160.getFrequency();
                                        float var19 = 0.8F;
                                        float var162 = var161 * var19;
                                        var61.playSoundEffect(var88, var119, var141, var150, var156, var162);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 170578369) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 170578369) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != (298905808 ^ var176));

                                            int var188 = 1853221969 ^ var176;
                                            throw new RuntimeException("double");
                                        }

                                        var176 = 1143001237 ^ var176;
                                    }
                                } else {
                                    var176 = 706947220 ^ var176;
                                }

                                ItemStack var59 = par1;
                                int var82 = var59.stackSize;
                                byte var102 = (byte)(1701153452 ^ var176);
                                int var83 = var82 - var102;
                                var59.stackSize = var83;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 724325739) {
                                    var176 = 1815436456 ^ var176;
                                    return (((byte)(156292612 ^ var176)) != 0);
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 1571319522) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1744692949 ^ var176)) {
                                int var190 = 2104145269 ^ var176;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 724325739
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (2032164192 ^ var176)) {
                                    var190 = 1282278315 ^ var176;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 1507692986
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1870475557 ^ var176)) {
                                        var190 = 1072461284 ^ var176;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 755184312
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1095534883 ^ var176)) {
                                            var190 = 1771952446 ^ var176;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 681609202
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (28732581 ^ var176)) {
                                                var190 = 1028700274 ^ var176;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 1439039739
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176)
                                                        == (849496338 ^ var176)) {
                                                    var190 = 1378579918 ^ var176;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != -1969423320) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (268285691 ^ var176)) {
                            int var202 = 1720364954 ^ var176;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 864943456
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (574357278 ^ var176)) {
                                var202 = 1955433098 ^ var176;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 1250340904
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1616283581 ^ var176)) {
                                    var202 = 672343915 ^ var176;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 432710323
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1913943228 ^ var176)) {
                                        var202 = 1782204856 ^ var176;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2095829155) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (692137555 ^ var176)) {
                        int var199 = 1570804621 ^ var176;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 218980825
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1240428464 ^ var176)) {
                            var199 = 1061940208 ^ var176;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 729888065
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (207497475 ^ var176)) {
                                var199 = 289481362 ^ var176;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 2050298314) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != (56206825 ^ var176));

            int var189 = 67136815 ^ var176;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) != 965844784) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1922826239 ^ var176)) {
                int var186 = 1136258423 ^ var176;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == 2008111115
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var176) == (1780961883 ^ var176)) {
                    var186 = 1044198931 ^ var176;
                    throw new IOException("double");
                }
            }
        }
    }

    static {
        f2022[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2022[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2022[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2022[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2022[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2022[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2022[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2022[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2022[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2022[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2022[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2022[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2022[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2022[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2022[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var6 = 1580386898 ^ 346245316 ^ Integer.parseInt("1094662602");
        int var3 = new Random(8088256229402023416L).nextInt();
        f2019 = -1996537541 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1568004832) {
            var6 = 1639847660 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2018 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1568004832) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1258101983 ^ var6)) {
                    int var10000 = 672455913 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1350921603
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1809533651 ^ var6)) {
                        var10000 = 1937673528 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String ippbnxeyyl(byte[] par0, int par1) {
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
            byte[] var28 = f2021;
            int var31 = var9;
            byte[] var34 = f2021;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2075() {
        return new byte[]{
            35,
            113,
            69,
            29,
            111,
            56,
            76,
            51,
            9,
            42,
            45,
            116,
            100,
            88,
            65,
            90,
            98,
            15,
            113,
            43,
            3,
            68,
            64,
            84,
            49,
            29,
            64,
            53,
            75,
            81,
            78,
            120,
            17,
            68,
            112,
            73,
            127,
            42,
            1,
            12,
            121,
            124,
            37,
            27,
            53,
            8,
            118,
            9,
            93,
            37,
            107,
            111,
            8,
            98,
            111,
            103
        };
    }

    private static int m2076(int par0, int par1) {
        return par0 ^ par1;
    }
}
