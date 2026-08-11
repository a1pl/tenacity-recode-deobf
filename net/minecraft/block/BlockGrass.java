package net.minecraft.block;

import dev.tenacity.module.impl.render.XRay;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeColorHelper;

public class BlockGrass extends Block implements IGrowable {
    public static final PropertyBool SNOWY = PropertyBool.create("snowy");

    protected BlockGrass() {
        super(Material.grass);
        this.setDefaultState(this.blockState.getBaseState().withProperty(SNOWY, false));
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        Block var4 = par1.getBlockState(par2.up()).getBlock();
        return par0.withProperty(SNOWY, var4 == Blocks.snow || var4 == Blocks.snow_layer);
    }

    @Override
    public int getBlockColor() {
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        return this.getBlockColor();
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return BiomeColorHelper.getGrassColorAtPos(par0, par1);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            if (par0.getLightFromNeighbors(par1.up()) < 4
                && par0.getBlockState(par1.up()).getBlock().getLightOpacity() > 2) {
                par0.setBlockState(par1, Blocks.dirt.getDefaultState());
            } else if (par0.getLightFromNeighbors(par1.up()) >= 9) {
                for (int var5 = 0; var5 < 4; var5++) {
                    BlockPos var6 = par1.add(par3.nextInt(3) - 1, par3.nextInt(5) - 3, par3.nextInt(3) - 1);
                    Block var7 = par0.getBlockState(var6.up()).getBlock();
                    IBlockState var8 = par0.getBlockState(var6);
                    if (var8.getBlock() == Blocks.dirt
                        && var8.getValue(BlockDirt.VARIANT) == BlockDirt.DirtType.DIRT
                        && par0.getLightFromNeighbors(var6.up()) >= 4
                        && var7.getLightOpacity() <= 2) {
                        par0.setBlockState(var6, Blocks.grass.getDefaultState());
                    }
                }
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Blocks.dirt
            .getItemDropped(
                Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT), par1, par2
            );
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return true;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        BlockPos var5 = par2.up();

        label38:
        for (int var6 = 0; var6 < 128; var6++) {
            BlockPos var7 = var5;

            for (int var8 = 0; var8 < var6 / 16; var8++) {
                var7 = var7.add(par1.nextInt(3) - 1, (par1.nextInt(3) - 1) * par1.nextInt(3) / 2, par1.nextInt(3) - 1);
                if (par0.getBlockState(var7.down()).getBlock() != Blocks.grass
                    || par0.getBlockState(var7).getBlock().isNormalCube()) {
                    continue label38;
                }
            }

            if (par0.getBlockState(var7).getBlock().blockMaterial == Material.air) {
                if (par1.nextInt(8) == 0) {
                    BlockFlower.EnumFlowerType var9 = par0.getBiomeGenForCoords(var7).pickRandomFlower(par1, var7);
                    BlockFlower var10 = var9.getBlockType().getBlock();
                    IBlockState var11 = var10.getDefaultState().withProperty(var10.getTypeProperty(), var9);
                    if (var10.canBlockStay(par0, var7, var11)) {
                        par0.setBlockState(var7, var11, 3);
                    }
                } else {
                    IBlockState var12 = Blocks.tallgrass
                        .getDefaultState()
                        .withProperty(BlockTallGrass.TYPE, BlockTallGrass.EnumType.GRASS);
                    if (Blocks.tallgrass.canBlockStay(par0, var7, var12)) {
                        par0.setBlockState(var7, var12, 3);
                    }
                }
            }
        }
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return XRay.enabled ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.CUTOUT_MIPPED;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, SNOWY);
    }
}
