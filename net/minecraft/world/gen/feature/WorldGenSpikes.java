package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenSpikes extends WorldGenerator {
    private Block baseBlockRequired;

    public WorldGenSpikes(Block par0) {
        this.baseBlockRequired = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        if (par0.isAirBlock(par2) && par0.getBlockState(par2.down()).getBlock() == this.baseBlockRequired) {
            int var4 = par1.nextInt(32) + 6;
            int var5 = par1.nextInt(4) + 1;
            BlockPos.MutableBlockPos var6 = new BlockPos.MutableBlockPos();

            for (int var7 = par2.getX() - var5; var7 <= par2.getX() + var5; var7++) {
                for (int var8 = par2.getZ() - var5; var8 <= par2.getZ() + var5; var8++) {
                    int var9 = var7 - par2.getX();
                    int var10 = var8 - par2.getZ();
                    if (var9 * var9 + var10 * var10 <= var5 * var5 + 1
                        && par0.getBlockState(var6.set(var7, par2.getY() - 1, var8)).getBlock()
                            != this.baseBlockRequired) {
                        return false;
                    }
                }
            }

            for (int var12 = par2.getY(); var12 < par2.getY() + var4 && var12 < 256; var12++) {
                for (int var14 = par2.getX() - var5; var14 <= par2.getX() + var5; var14++) {
                    for (int var15 = par2.getZ() - var5; var15 <= par2.getZ() + var5; var15++) {
                        int var16 = var14 - par2.getX();
                        int var11 = var15 - par2.getZ();
                        if (var16 * var16 + var11 * var11 <= var5 * var5 + 1) {
                            par0.setBlockState(new BlockPos(var14, var12, var15), Blocks.obsidian.getDefaultState(), 2);
                        }
                    }
                }
            }

            EntityEnderCrystal var13 = new EntityEnderCrystal(par0);
            var13.setLocationAndAngles(
                par2.getX() + 0.5F, par2.getY() + var4, par2.getZ() + 0.5F, par1.nextFloat() * 360.0F, 0.0F
            );
            par0.spawnEntityInWorld(var13);
            par0.setBlockState(par2.up(var4), Blocks.bedrock.getDefaultState(), 2);
            return true;
        } else {
            return false;
        }
    }
}
