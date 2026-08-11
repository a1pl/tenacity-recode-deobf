package net.minecraft.block.state;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockPistonStructureHelper {
    private final World world;
    private final BlockPos pistonPos;
    private final BlockPos blockToMove;
    private final EnumFacing moveDirection;
    private final List<BlockPos> toMove = Lists.newArrayList();
    private final List<BlockPos> toDestroy = Lists.newArrayList();

    public BlockPistonStructureHelper(World par0, BlockPos par1, EnumFacing par2, boolean par3) {
        this.world = par0;
        this.pistonPos = par1;
        if (par3) {
            this.moveDirection = par2;
            this.blockToMove = par1.offset(par2);
        } else {
            this.moveDirection = par2.getOpposite();
            this.blockToMove = par1.offset(par2, 2);
        }
    }

    public boolean canMove() {
        this.toMove.clear();
        this.toDestroy.clear();
        Block var1 = this.world.getBlockState(this.blockToMove).getBlock();
        if (!BlockPistonBase.canPush(var1, this.world, this.blockToMove, this.moveDirection, false)) {
            if (var1.getMobilityFlag() != 1) {
                return false;
            }

            this.toDestroy.add(this.blockToMove);
            return true;
        } else {
            if (!this.func_177251_a(this.blockToMove)) {
                return false;
            }

            for (int var2 = 0; var2 < this.toMove.size(); var2++) {
                BlockPos var3 = this.toMove.get(var2);
                if (this.world.getBlockState(var3).getBlock() == Blocks.slime_block && !this.func_177250_b(var3)) {
                    return false;
                }
            }

            return true;
        }
    }

    private boolean func_177251_a(BlockPos par0) {
        Block var2 = this.world.getBlockState(par0).getBlock();
        if (var2.getMaterial() == Material.air) {
            return true;
        }

        if (!BlockPistonBase.canPush(var2, this.world, par0, this.moveDirection, false)) {
            return true;
        }

        if (par0.equals(this.pistonPos)) {
            return true;
        }

        if (this.toMove.contains(par0)) {
            return true;
        }

        int var3 = 1;
        if (var3 + this.toMove.size() > 12) {
            return false;
        }

        while (var2 == Blocks.slime_block) {
            BlockPos var4 = par0.offset(this.moveDirection.getOpposite(), var3);
            var2 = this.world.getBlockState(var4).getBlock();
            if (var2.getMaterial() == Material.air
                || !BlockPistonBase.canPush(var2, this.world, var4, this.moveDirection, false)
                || var4.equals(this.pistonPos)) {
                break;
            }

            if (++var3 + this.toMove.size() > 12) {
                return false;
            }
        }

        int var11 = 0;

        for (int var5 = var3 - 1; var5 >= 0; var5--) {
            this.toMove.add(par0.offset(this.moveDirection.getOpposite(), var5));
            var11++;
        }

        int var12 = 1;

        while (true) {
            BlockPos var6 = par0.offset(this.moveDirection, var12);
            int var7 = this.toMove.indexOf(var6);
            if (var7 > -1) {
                this.func_177255_a(var11, var7);

                for (int var8 = 0; var8 <= var7 + var11; var8++) {
                    BlockPos var9 = this.toMove.get(var8);
                    if (this.world.getBlockState(var9).getBlock() == Blocks.slime_block && !this.func_177250_b(var9)) {
                        return false;
                    }
                }

                return true;
            }

            var2 = this.world.getBlockState(var6).getBlock();
            if (var2.getMaterial() == Material.air) {
                return true;
            }

            if (!BlockPistonBase.canPush(var2, this.world, var6, this.moveDirection, true)
                || var6.equals(this.pistonPos)) {
                return false;
            }

            if (var2.getMobilityFlag() == 1) {
                this.toDestroy.add(var6);
                return true;
            }

            if (this.toMove.size() >= 12) {
                return false;
            }

            this.toMove.add(var6);
            var11++;
            var12++;
        }
    }

    private void func_177255_a(int par0, int par1) {
        ArrayList var3 = Lists.newArrayList();
        ArrayList var4 = Lists.newArrayList();
        ArrayList var5 = Lists.newArrayList();
        var3.addAll(this.toMove.subList(0, par1));
        var4.addAll(this.toMove.subList(this.toMove.size() - par0, this.toMove.size()));
        var5.addAll(this.toMove.subList(par1, this.toMove.size() - par0));
        this.toMove.clear();
        this.toMove.addAll(var3);
        this.toMove.addAll(var4);
        this.toMove.addAll(var5);
    }

    private boolean func_177250_b(BlockPos par0) {
        for (EnumFacing var5 : EnumFacing.values()) {
            if (var5.getAxis() != this.moveDirection.getAxis() && !this.func_177251_a(par0.offset(var5))) {
                return false;
            }
        }

        return true;
    }

    public List<BlockPos> getBlocksToMove() {
        return this.toMove;
    }

    public List<BlockPos> getBlocksToDestroy() {
        return this.toDestroy;
    }
}
