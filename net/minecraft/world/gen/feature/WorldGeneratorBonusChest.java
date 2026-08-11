package net.minecraft.world.gen.feature;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class WorldGeneratorBonusChest extends WorldGenerator {
    private final List<WeightedRandomChestContent> chestItems;
    private final int itemsToGenerateInBonusChest;

    public WorldGeneratorBonusChest(List<WeightedRandomChestContent> par0, int par1) {
        this.chestItems = par0;
        this.itemsToGenerateInBonusChest = par1;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        Block var4;
        while (
            (
                    (var4 = par0.getBlockState(par2).getBlock()).getMaterial() == Material.air
                        || var4.getMaterial() == Material.leaves
                )
                && par2.getY() > 1
        ) {
            par2 = par2.down();
        }

        if (par2.getY() < 1) {
            return false;
        }

        par2 = par2.up();

        for (int var5 = 0; var5 < 4; var5++) {
            BlockPos var6 = par2.add(
                par1.nextInt(4) - par1.nextInt(4), par1.nextInt(3) - par1.nextInt(3), par1.nextInt(4) - par1.nextInt(4)
            );
            if (par0.isAirBlock(var6) && World.doesBlockHaveSolidTopSurface(par0, var6.down())) {
                par0.setBlockState(var6, Blocks.chest.getDefaultState(), 2);
                TileEntity var7 = par0.getTileEntity(var6);
                if (var7 instanceof TileEntityChest) {
                    WeightedRandomChestContent.generateChestContents(
                        par1, this.chestItems, (TileEntityChest)var7, this.itemsToGenerateInBonusChest
                    );
                }

                BlockPos var8 = var6.east();
                BlockPos var9 = var6.west();
                BlockPos var10 = var6.north();
                BlockPos var11 = var6.south();
                if (par0.isAirBlock(var9) && World.doesBlockHaveSolidTopSurface(par0, var9.down())) {
                    par0.setBlockState(var9, Blocks.torch.getDefaultState(), 2);
                }

                if (par0.isAirBlock(var8) && World.doesBlockHaveSolidTopSurface(par0, var8.down())) {
                    par0.setBlockState(var8, Blocks.torch.getDefaultState(), 2);
                }

                if (par0.isAirBlock(var10) && World.doesBlockHaveSolidTopSurface(par0, var10.down())) {
                    par0.setBlockState(var10, Blocks.torch.getDefaultState(), 2);
                }

                if (par0.isAirBlock(var11) && World.doesBlockHaveSolidTopSurface(par0, var11.down())) {
                    par0.setBlockState(var11, Blocks.torch.getDefaultState(), 2);
                }

                return true;
            }
        }

        return false;
    }
}
