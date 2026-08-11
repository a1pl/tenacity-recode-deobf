package net.optifine.render;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class ChunkVisibility {
    public static final int MASK_FACINGS = 63;
    public static final EnumFacing[][] enumFacingArrays = makeEnumFacingArrays(false);
    public static final EnumFacing[][] enumFacingOppositeArrays = makeEnumFacingArrays(true);
    private static int counter = 0;
    private static int iMaxStatic = -1;
    private static int iMaxStaticFinal = 16;
    private static World worldLast = null;
    private static int pcxLast = Integer.MIN_VALUE;
    private static int pczLast = Integer.MIN_VALUE;

    public static int getMaxChunkY(World par0, Entity par1, int par2) {
        int var3 = MathHelper.floor_double(par1.posX) >> 4;
        int var4 = MathHelper.floor_double(par1.posY) >> 4;
        int var5 = MathHelper.floor_double(par1.posZ) >> 4;
        Chunk var6 = par0.getChunkFromChunkCoords(var3, var5);
        int var7 = var3 - par2;
        int var8 = var3 + par2;
        int var9 = var5 - par2;
        int var10 = var5 + par2;
        if (par0 != worldLast || var3 != pcxLast || var5 != pczLast) {
            counter = 0;
            iMaxStaticFinal = 16;
            worldLast = par0;
            pcxLast = var3;
            pczLast = var5;
        }

        if (counter == 0) {
            iMaxStatic = -1;
        }

        int var11 = iMaxStatic;
        switch (counter) {
            case 0:
                var8 = var3;
                var10 = var5;
                break;
            case 1:
                var7 = var3;
                var10 = var5;
                break;
            case 2:
                var8 = var3;
                var9 = var5;
                break;
            case 3:
                var7 = var3;
                var9 = var5;
        }

        for (int var12 = var7; var12 < var8; var12++) {
            for (int var13 = var9; var13 < var10; var13++) {
                Chunk var14 = par0.getChunkFromChunkCoords(var12, var13);
                if (!var14.isEmpty()) {
                    ExtendedBlockStorage[] var15 = var14.getBlockStorageArray();

                    for (int var16 = var15.length - 1; var16 > var11; var16--) {
                        ExtendedBlockStorage var17 = var15[var16];
                        if (var17 != null && !var17.isEmpty()) {
                            if (var16 > var11) {
                                var11 = var16;
                            }
                            break;
                        }
                    }

                    try {
                        Map var21 = var14.getTileEntityMap();
                        if (!var21.isEmpty()) {
                            for (BlockPos var18 : var21.keySet()) {
                                int var19 = var18.getY() >> 4;
                                if (var19 > var11) {
                                    var11 = var19;
                                }
                            }
                        }
                    } catch (ConcurrentModificationException var20) {
                    }

                    ClassInheritanceMultiMap[] var22 = var14.getEntityLists();

                    for (int var24 = var22.length - 1; var24 > var11; var24--) {
                        ClassInheritanceMultiMap var25 = var22[var24];
                        if (!var25.isEmpty() && (var14 != var6 || var24 != var4 || var25.size() != 1)) {
                            if (var24 > var11) {
                                var11 = var24;
                            }
                            break;
                        }
                    }
                }
            }
        }

        if (counter < 3) {
            iMaxStatic = var11;
            var11 = iMaxStaticFinal;
        } else {
            iMaxStaticFinal = var11;
            iMaxStatic = -1;
        }

        counter = (counter + 1) % 4;
        return var11 << 4;
    }

    public static boolean isFinished() {
        return counter == 0;
    }

    private static EnumFacing[][] makeEnumFacingArrays(boolean par0) {
        byte var1 = 64;
        EnumFacing[][] var2 = new EnumFacing[var1][];

        for (int var3 = 0; var3 < var1; var3++) {
            ArrayList var4 = new ArrayList();

            for (int var5 = 0; var5 < EnumFacing.VALUES.length; var5++) {
                EnumFacing var6 = EnumFacing.VALUES[var5];
                EnumFacing var7 = par0 ? var6.getOpposite() : var6;
                int var8 = 1 << var7.ordinal();
                if ((var3 & var8) != 0) {
                    var4.add(var6);
                }
            }

            EnumFacing[] var9 = var4.toArray(new EnumFacing[var4.size()]);
            var2[var3] = var9;
        }

        return var2;
    }

    public static EnumFacing[] getFacingsNotOpposite(int par0) {
        int var1 = ~par0 & 63;
        return enumFacingOppositeArrays[var1];
    }

    public static void reset() {
        worldLast = null;
    }
}
