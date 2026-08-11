package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.BlockWorldState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.block.state.pattern.FactoryBlockPattern;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockPumpkin extends BlockDirectional {
    private BlockPattern snowmanBasePattern;
    private BlockPattern snowmanPattern;
    private BlockPattern golemBasePattern;
    private BlockPattern golemPattern;
    private static final Predicate<IBlockState> field_181085_Q = new Predicate<IBlockState>() {
        public boolean apply(IBlockState par0) {
            return par0 != null && (par0.getBlock() == Blocks.pumpkin || par0.getBlock() == Blocks.lit_pumpkin);
        }
    };

    protected BlockPumpkin() {
        super(Material.gourd, MapColor.adobeColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        super.onBlockAdded(par0, par1, par2);
        this.trySpawnGolem(par0, par1);
    }

    public boolean canDispenserPlace(World par0, BlockPos par1) {
        return this.getSnowmanBasePattern().match(par0, par1) != null
            || this.getGolemBasePattern().match(par0, par1) != null;
    }

    private void trySpawnGolem(World par0, BlockPos par1) {
        BlockPattern.PatternHelper var3;
        if ((var3 = this.getSnowmanPattern().match(par0, par1)) != null) {
            for (int var4 = 0; var4 < this.getSnowmanPattern().getThumbLength(); var4++) {
                BlockWorldState var5 = var3.translateOffset(0, var4, 0);
                par0.setBlockState(var5.getPos(), Blocks.air.getDefaultState(), 2);
            }

            EntitySnowman var10 = new EntitySnowman(par0);
            BlockPos var13 = var3.translateOffset(0, 2, 0).getPos();
            var10.setLocationAndAngles(var13.getX() + 0.5, var13.getY() + 0.05, var13.getZ() + 0.5, 0.0F, 0.0F);
            par0.spawnEntityInWorld(var10);

            for (int var6 = 0; var6 < 120; var6++) {
                par0.spawnParticle(
                    EnumParticleTypes.SNOW_SHOVEL,
                    var13.getX() + par0.rand.nextDouble(),
                    var13.getY() + par0.rand.nextDouble() * 2.5,
                    var13.getZ() + par0.rand.nextDouble(),
                    0.0,
                    0.0,
                    0.0
                );
            }

            for (int var16 = 0; var16 < this.getSnowmanPattern().getThumbLength(); var16++) {
                BlockWorldState var7 = var3.translateOffset(0, var16, 0);
                par0.notifyNeighborsRespectDebug(var7.getPos(), Blocks.air);
            }
        } else if ((var3 = this.getGolemPattern().match(par0, par1)) != null) {
            for (int var11 = 0; var11 < this.getGolemPattern().getPalmLength(); var11++) {
                for (int var14 = 0; var14 < this.getGolemPattern().getThumbLength(); var14++) {
                    par0.setBlockState(var3.translateOffset(var11, var14, 0).getPos(), Blocks.air.getDefaultState(), 2);
                }
            }

            BlockPos var12 = var3.translateOffset(1, 2, 0).getPos();
            EntityIronGolem var15 = new EntityIronGolem(par0);
            var15.setPlayerCreated(true);
            var15.setLocationAndAngles(var12.getX() + 0.5, var12.getY() + 0.05, var12.getZ() + 0.5, 0.0F, 0.0F);
            par0.spawnEntityInWorld(var15);

            for (int var17 = 0; var17 < 120; var17++) {
                par0.spawnParticle(
                    EnumParticleTypes.SNOWBALL,
                    var12.getX() + par0.rand.nextDouble(),
                    var12.getY() + par0.rand.nextDouble() * 3.9,
                    var12.getZ() + par0.rand.nextDouble(),
                    0.0,
                    0.0,
                    0.0
                );
            }

            for (int var18 = 0; var18 < this.getGolemPattern().getPalmLength(); var18++) {
                for (int var19 = 0; var19 < this.getGolemPattern().getThumbLength(); var19++) {
                    BlockWorldState var8 = var3.translateOffset(var18, var19, 0);
                    par0.notifyNeighborsRespectDebug(var8.getPos(), Blocks.air);
                }
            }
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getBlock().blockMaterial.isReplaceable()
            && World.doesBlockHaveSolidTopSurface(par0, par1.down());
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(FACING, par7.getHorizontalFacing().getOpposite());
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(FACING, EnumFacing.getHorizontal(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(FACING).getHorizontalIndex();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING);
    }

    protected BlockPattern getSnowmanBasePattern() {
        if (this.snowmanBasePattern == null) {
            this.snowmanBasePattern = FactoryBlockPattern.start()
                .aisle(" ", "#", "#")
                .where('#', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.snow)))
                .build();
        }

        return this.snowmanBasePattern;
    }

    protected BlockPattern getSnowmanPattern() {
        if (this.snowmanPattern == null) {
            this.snowmanPattern = FactoryBlockPattern.start()
                .aisle("^", "#", "#")
                .where('^', BlockWorldState.hasState(field_181085_Q))
                .where('#', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.snow)))
                .build();
        }

        return this.snowmanPattern;
    }

    protected BlockPattern getGolemBasePattern() {
        if (this.golemBasePattern == null) {
            this.golemBasePattern = FactoryBlockPattern.start()
                .aisle("~ ~", "###", "~#~")
                .where('#', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.iron_block)))
                .where('~', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.air)))
                .build();
        }

        return this.golemBasePattern;
    }

    protected BlockPattern getGolemPattern() {
        if (this.golemPattern == null) {
            this.golemPattern = FactoryBlockPattern.start()
                .aisle("~^~", "###", "~#~")
                .where('^', BlockWorldState.hasState(field_181085_Q))
                .where('#', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.iron_block)))
                .where('~', BlockWorldState.hasState(BlockStateHelper.forBlock(Blocks.air)))
                .build();
        }

        return this.golemPattern;
    }
}
