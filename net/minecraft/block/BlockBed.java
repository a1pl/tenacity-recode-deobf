package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BlockBed extends BlockDirectional {
    public static final PropertyEnum<BlockBed.EnumPartType> PART = PropertyEnum.create(
        "part", BlockBed.EnumPartType.class
    );
    public static final PropertyBool OCCUPIED = PropertyBool.create("occupied");

    public BlockBed() {
        super(Material.cloth);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(PART, BlockBed.EnumPartType.FOOT).withProperty(OCCUPIED, false)
        );
        this.setBedBounds();
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (par0.isRemote) {
            return true;
        }

        if (par2.getValue(PART) != BlockBed.EnumPartType.HEAD) {
            par1 = par1.offset(par2.getValue(FACING));
            par2 = par0.getBlockState(par1);
            if (par2.getBlock() != this) {
                return true;
            }
        }

        if (par0.provider.canRespawnHere() && par0.getBiomeGenForCoords(par1) != BiomeGenBase.hell) {
            if (par2.getValue(OCCUPIED)) {
                EntityPlayer var11 = this.getPlayerInBed(par0, par1);
                if (var11 != null) {
                    par3.addChatComponentMessage(new ChatComponentTranslation("tile.bed.occupied"));
                    return true;
                }

                par2 = par2.withProperty(OCCUPIED, false);
                par0.setBlockState(par1, par2, 4);
            }

            EntityPlayer.EnumStatus var12 = par3.trySleep(par1);
            if (var12 == EntityPlayer.EnumStatus.OK) {
                par2 = par2.withProperty(OCCUPIED, true);
                par0.setBlockState(par1, par2, 4);
                return true;
            }

            if (var12 == EntityPlayer.EnumStatus.NOT_POSSIBLE_NOW) {
                par3.addChatComponentMessage(new ChatComponentTranslation("tile.bed.noSleep"));
            } else if (var12 == EntityPlayer.EnumStatus.NOT_SAFE) {
                par3.addChatComponentMessage(new ChatComponentTranslation("tile.bed.notSafe"));
            }

            return true;
        } else {
            par0.setBlockToAir(par1);
            BlockPos var9 = par1.offset(par2.getValue(FACING).getOpposite());
            if (par0.getBlockState(var9).getBlock() == this) {
                par0.setBlockToAir(var9);
            }

            par0.newExplosion((Entity)null, par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, 5.0F, true, true);
            return true;
        }
    }

    private EntityPlayer getPlayerInBed(World par0, BlockPos par1) {
        for (EntityPlayer var4 : par0.playerEntities) {
            if (var4.isPlayerSleeping() && var4.playerLocation.equals(par1)) {
                return var4;
            }
        }

        return null;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBedBounds();
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        EnumFacing var5 = par2.getValue(FACING);
        if (par2.getValue(PART) == BlockBed.EnumPartType.HEAD) {
            if (par0.getBlockState(par1.offset(var5.getOpposite())).getBlock() != this) {
                par0.setBlockToAir(par1);
            }
        } else if (par0.getBlockState(par1.offset(var5)).getBlock() != this) {
            par0.setBlockToAir(par1);
            if (!par0.isRemote) {
                this.dropBlockAsItem(par0, par1, par2, 0);
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return par0.getValue(PART) == BlockBed.EnumPartType.HEAD ? null : Items.bed;
    }

    private void setBedBounds() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5625F, 1.0F);
    }

    public static BlockPos getSafeExitLocation(World par0, BlockPos par1, int par2) {
        EnumFacing var3 = par0.getBlockState(par1).getValue(FACING);
        int var4 = par1.getX();
        int var5 = par1.getY();
        int var6 = par1.getZ();

        for (int var7 = 0; var7 <= 1; var7++) {
            int var8 = var4 - var3.getFrontOffsetX() * var7 - 1;
            int var9 = var6 - var3.getFrontOffsetZ() * var7 - 1;
            int var10 = var8 + 2;
            int var11 = var9 + 2;

            for (int var12 = var8; var12 <= var10; var12++) {
                for (int var13 = var9; var13 <= var11; var13++) {
                    BlockPos var14 = new BlockPos(var12, var5, var13);
                    if (hasRoomForPlayer(par0, var14)) {
                        if (par2 <= 0) {
                            return var14;
                        }

                        par2--;
                    }
                }
            }
        }

        return null;
    }

    protected static boolean hasRoomForPlayer(World par0, BlockPos par1) {
        return World.doesBlockHaveSolidTopSurface(par0, par1.down())
            && !par0.getBlockState(par1).getBlock().getMaterial().isSolid()
            && !par0.getBlockState(par1.up()).getBlock().getMaterial().isSolid();
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (par2.getValue(PART) == BlockBed.EnumPartType.FOOT) {
            super.dropBlockAsItemWithChance(par0, par1, par2, par3, 0);
        }
    }

    @Override
    public int getMobilityFlag() {
        return 1;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.bed;
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        if (par3.capabilities.isCreativeMode && par2.getValue(PART) == BlockBed.EnumPartType.HEAD) {
            BlockPos var5 = par1.offset(par2.getValue(FACING).getOpposite());
            if (par0.getBlockState(var5).getBlock() == this) {
                par0.setBlockToAir(var5);
            }
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        EnumFacing var2 = EnumFacing.getHorizontal(par0);
        return (par0 & 8) > 0
            ? this.getDefaultState()
                .withProperty(PART, BlockBed.EnumPartType.HEAD)
                .withProperty(FACING, var2)
                .withProperty(OCCUPIED, (par0 & 4) > 0)
            : this.getDefaultState().withProperty(PART, BlockBed.EnumPartType.FOOT).withProperty(FACING, var2);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        if (par0.getValue(PART) == BlockBed.EnumPartType.FOOT) {
            IBlockState var4 = par1.getBlockState(par2.offset(par0.getValue(FACING)));
            if (var4.getBlock() == this) {
                par0 = par0.withProperty(OCCUPIED, var4.getValue(OCCUPIED));
            }
        }

        return par0;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        if (par0.getValue(PART) == BlockBed.EnumPartType.HEAD) {
            var2 |= 8;
            if (par0.getValue(OCCUPIED)) {
                var2 |= 4;
            }
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, PART, OCCUPIED);
    }

    public enum EnumPartType implements IStringSerializable {
        HEAD("head"),
        FOOT("foot");

        private final String name;

        EnumPartType(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
