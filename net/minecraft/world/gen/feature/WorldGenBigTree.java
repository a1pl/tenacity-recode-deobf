package net.minecraft.world.gen.feature;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLog;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenBigTree extends WorldGenAbstractTree {
    private Random rand;
    private World world;
    private BlockPos basePos = BlockPos.ORIGIN;
    int heightLimit;
    int height;
    double heightAttenuation = 0.618;
    double branchSlope = 0.381;
    double scaleWidth = 1.0;
    double leafDensity = 1.0;
    int trunkSize = 1;
    int heightLimitLimit = 12;
    int leafDistanceLimit = 4;
    List<WorldGenBigTree.FoliageCoordinates> field_175948_j;

    public WorldGenBigTree(boolean par0) {
        super(par0);
    }

    void generateLeafNodeList() {
        this.height = (int)(this.heightLimit * this.heightAttenuation);
        if (this.height >= this.heightLimit) {
            this.height = this.heightLimit - 1;
        }

        int var1 = (int)(1.382 + Math.pow(this.leafDensity * this.heightLimit / 13.0, 2.0));
        if (var1 < 1) {
            var1 = 1;
        }

        int var2 = this.basePos.getY() + this.height;
        int var3 = this.heightLimit - this.leafDistanceLimit;
        this.field_175948_j = Lists.newArrayList();
        this.field_175948_j.add(new WorldGenBigTree.FoliageCoordinates(this.basePos.up(var3), var2));

        for (; var3 >= 0; var3--) {
            float var4 = this.layerSize(var3);
            if (var4 >= 0.0F) {
                for (int var5 = 0; var5 < var1; var5++) {
                    double var6 = this.scaleWidth * var4 * (this.rand.nextFloat() + 0.328);
                    double var8 = this.rand.nextFloat() * 2.0F * Math.PI;
                    double var10 = var6 * Math.sin(var8) + 0.5;
                    double var12 = var6 * Math.cos(var8) + 0.5;
                    BlockPos var14 = this.basePos.add(var10, var3 - 1, var12);
                    BlockPos var15 = var14.up(this.leafDistanceLimit);
                    if (this.checkBlockLine(var14, var15) == -1) {
                        int var16 = this.basePos.getX() - var14.getX();
                        int var17 = this.basePos.getZ() - var14.getZ();
                        double var18 = var14.getY() - Math.sqrt(var16 * var16 + var17 * var17) * this.branchSlope;
                        int var20 = var18 > var2 ? var2 : (int)var18;
                        BlockPos var21 = new BlockPos(this.basePos.getX(), var20, this.basePos.getZ());
                        if (this.checkBlockLine(var21, var14) == -1) {
                            this.field_175948_j.add(new WorldGenBigTree.FoliageCoordinates(var14, var21.getY()));
                        }
                    }
                }
            }
        }
    }

    void func_181631_a(BlockPos par0, float par1, IBlockState par2) {
        int var4 = (int)(par1 + 0.618);

        for (int var5 = -var4; var5 <= var4; var5++) {
            for (int var6 = -var4; var6 <= var4; var6++) {
                if (Math.pow(Math.abs(var5) + 0.5, 2.0) + Math.pow(Math.abs(var6) + 0.5, 2.0) <= par1 * par1) {
                    BlockPos var7 = par0.add(var5, 0, var6);
                    Material var8 = this.world.getBlockState(var7).getBlock().getMaterial();
                    if (var8 == Material.air || var8 == Material.leaves) {
                        this.setBlockAndNotifyAdequately(this.world, var7, par2);
                    }
                }
            }
        }
    }

    float layerSize(int par0) {
        if (par0 < this.heightLimit * 0.3F) {
            return -1.0F;
        }

        float var2 = this.heightLimit / 2.0F;
        float var3 = var2 - par0;
        float var4 = MathHelper.sqrt_float(var2 * var2 - var3 * var3);
        if (var3 == 0.0F) {
            var4 = var2;
        } else if (Math.abs(var3) >= var2) {
            return 0.0F;
        }

        return var4 * 0.5F;
    }

    float leafSize(int par0) {
        return par0 >= 0 && par0 < this.leafDistanceLimit
            ? (par0 != 0 && par0 != this.leafDistanceLimit - 1 ? 3.0F : 2.0F)
            : -1.0F;
    }

    void generateLeafNode(BlockPos par0) {
        for (int var2 = 0; var2 < this.leafDistanceLimit; var2++) {
            this.func_181631_a(
                par0.up(var2),
                this.leafSize(var2),
                Blocks.leaves.getDefaultState().withProperty(BlockLeaves.CHECK_DECAY, false)
            );
        }
    }

    void func_175937_a(BlockPos par0, BlockPos par1, Block par2) {
        BlockPos var4 = par1.add(-par0.getX(), -par0.getY(), -par0.getZ());
        int var5 = this.getGreatestDistance(var4);
        float var6 = (float)var4.getX() / var5;
        float var7 = (float)var4.getY() / var5;
        float var8 = (float)var4.getZ() / var5;

        for (int var9 = 0; var9 <= var5; var9++) {
            BlockPos var10 = par0.add(0.5F + var9 * var6, 0.5F + var9 * var7, 0.5F + var9 * var8);
            BlockLog.EnumAxis var11 = this.func_175938_b(par0, var10);
            this.setBlockAndNotifyAdequately(
                this.world, var10, par2.getDefaultState().withProperty(BlockLog.LOG_AXIS, var11)
            );
        }
    }

    private int getGreatestDistance(BlockPos par0) {
        int var2 = MathHelper.abs_int(par0.getX());
        int var3 = MathHelper.abs_int(par0.getY());
        int var4 = MathHelper.abs_int(par0.getZ());
        return var4 > var2 && var4 > var3 ? var4 : (var3 > var2 ? var3 : var2);
    }

    private BlockLog.EnumAxis func_175938_b(BlockPos par0, BlockPos par1) {
        BlockLog.EnumAxis var3 = BlockLog.EnumAxis.Y;
        int var4 = Math.abs(par1.getX() - par0.getX());
        int var5 = Math.abs(par1.getZ() - par0.getZ());
        int var6 = Math.max(var4, var5);
        if (var6 > 0) {
            if (var4 == var6) {
                var3 = BlockLog.EnumAxis.X;
            } else if (var5 == var6) {
                var3 = BlockLog.EnumAxis.Z;
            }
        }

        return var3;
    }

    void generateLeaves() {
        for (WorldGenBigTree.FoliageCoordinates var2 : this.field_175948_j) {
            this.generateLeafNode(var2);
        }
    }

    boolean leafNodeNeedsBase(int par0) {
        return par0 >= this.heightLimit * 0.2;
    }

    void generateTrunk() {
        BlockPos var1 = this.basePos;
        BlockPos var2 = this.basePos.up(this.height);
        Block var3 = Blocks.log;
        this.func_175937_a(var1, var2, var3);
        if (this.trunkSize == 2) {
            this.func_175937_a(var1.east(), var2.east(), var3);
            this.func_175937_a(var1.east().south(), var2.east().south(), var3);
            this.func_175937_a(var1.south(), var2.south(), var3);
        }
    }

    void generateLeafNodeBases() {
        for (WorldGenBigTree.FoliageCoordinates var2 : this.field_175948_j) {
            int var3 = var2.func_177999_q();
            BlockPos var4 = new BlockPos(this.basePos.getX(), var3, this.basePos.getZ());
            if (!var4.equals(var2) && this.leafNodeNeedsBase(var3 - this.basePos.getY())) {
                this.func_175937_a(var4, var2, Blocks.log);
            }
        }
    }

    int checkBlockLine(BlockPos par0, BlockPos par1) {
        BlockPos var3 = par1.add(-par0.getX(), -par0.getY(), -par0.getZ());
        int var4 = this.getGreatestDistance(var3);
        float var5 = (float)var3.getX() / var4;
        float var6 = (float)var3.getY() / var4;
        float var7 = (float)var3.getZ() / var4;
        if (var4 == 0) {
            return -1;
        }

        for (int var8 = 0; var8 <= var4; var8++) {
            BlockPos var9 = par0.add(0.5F + var8 * var5, 0.5F + var8 * var6, 0.5F + var8 * var7);
            if (!this.func_150523_a(this.world.getBlockState(var9).getBlock())) {
                return var8;
            }
        }

        return -1;
    }

    @Override
    public void func_175904_e() {
        this.leafDistanceLimit = 5;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        this.world = par0;
        this.basePos = par2;
        this.rand = new Random(par1.nextLong());
        if (this.heightLimit == 0) {
            this.heightLimit = 5 + this.rand.nextInt(this.heightLimitLimit);
        }

        if (!this.validTreeLocation()) {
            return false;
        }

        this.generateLeafNodeList();
        this.generateLeaves();
        this.generateTrunk();
        this.generateLeafNodeBases();
        return true;
    }

    private boolean validTreeLocation() {
        Block var1 = this.world.getBlockState(this.basePos.down()).getBlock();
        if (var1 != Blocks.dirt && var1 != Blocks.grass && var1 != Blocks.farmland) {
            return false;
        }

        int var2 = this.checkBlockLine(this.basePos, this.basePos.up(this.heightLimit - 1));
        if (var2 == -1) {
            return true;
        }

        if (var2 < 6) {
            return false;
        }

        this.heightLimit = var2;
        return true;
    }

    static class FoliageCoordinates extends BlockPos {
        private final int field_178000_b;

        public FoliageCoordinates(BlockPos par0, int par1) {
            super(par0.getX(), par0.getY(), par0.getZ());
            this.field_178000_b = par1;
        }

        public int func_177999_q() {
            return this.field_178000_b;
        }
    }
}
