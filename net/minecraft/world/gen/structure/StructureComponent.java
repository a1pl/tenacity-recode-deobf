package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemDoor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public abstract class StructureComponent {
    protected StructureBoundingBox boundingBox;
    protected EnumFacing coordBaseMode;
    protected int componentType;

    public StructureComponent() {
    }

    protected StructureComponent(int par0) {
        this.componentType = par0;
    }

    public NBTTagCompound createStructureBaseNBT() {
        NBTTagCompound var1 = new NBTTagCompound();
        var1.setString("id", MapGenStructureIO.getStructureComponentName(this));
        var1.setTag("BB", this.boundingBox.toNBTTagIntArray());
        var1.setInteger("O", this.coordBaseMode == null ? -1 : this.coordBaseMode.getHorizontalIndex());
        var1.setInteger("GD", this.componentType);
        this.writeStructureToNBT(var1);
        return var1;
    }

    protected abstract void writeStructureToNBT(NBTTagCompound par0);

    public void readStructureBaseNBT(World par0, NBTTagCompound par1) {
        if (par1.hasKey("BB")) {
            this.boundingBox = new StructureBoundingBox(par1.getIntArray("BB"));
        }

        int var3 = par1.getInteger("O");
        this.coordBaseMode = var3 == -1 ? null : EnumFacing.getHorizontal(var3);
        this.componentType = par1.getInteger("GD");
        this.readStructureFromNBT(par1);
    }

    protected abstract void readStructureFromNBT(NBTTagCompound par0);

    public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
    }

    public abstract boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2);

    public StructureBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public int getComponentType() {
        return this.componentType;
    }

    public static StructureComponent findIntersecting(List<StructureComponent> par0, StructureBoundingBox par1) {
        for (StructureComponent var3 : par0) {
            if (var3.getBoundingBox() != null && var3.getBoundingBox().intersectsWith(par1)) {
                return var3;
            }
        }

        return null;
    }

    public BlockPos getBoundingBoxCenter() {
        return new BlockPos(this.boundingBox.getCenter());
    }

    protected boolean isLiquidInStructureBoundingBox(World par0, StructureBoundingBox par1) {
        int var3 = Math.max(this.boundingBox.minX - 1, par1.minX);
        int var4 = Math.max(this.boundingBox.minY - 1, par1.minY);
        int var5 = Math.max(this.boundingBox.minZ - 1, par1.minZ);
        int var6 = Math.min(this.boundingBox.maxX + 1, par1.maxX);
        int var7 = Math.min(this.boundingBox.maxY + 1, par1.maxY);
        int var8 = Math.min(this.boundingBox.maxZ + 1, par1.maxZ);
        BlockPos.MutableBlockPos var9 = new BlockPos.MutableBlockPos();

        for (int var10 = var3; var10 <= var6; var10++) {
            for (int var11 = var5; var11 <= var8; var11++) {
                if (par0.getBlockState(var9.set(var10, var4, var11)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }

                if (par0.getBlockState(var9.set(var10, var7, var11)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }
            }
        }

        for (int var12 = var3; var12 <= var6; var12++) {
            for (int var14 = var4; var14 <= var7; var14++) {
                if (par0.getBlockState(var9.set(var12, var14, var5)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }

                if (par0.getBlockState(var9.set(var12, var14, var8)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }
            }
        }

        for (int var13 = var5; var13 <= var8; var13++) {
            for (int var15 = var4; var15 <= var7; var15++) {
                if (par0.getBlockState(var9.set(var3, var15, var13)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }

                if (par0.getBlockState(var9.set(var6, var15, var13)).getBlock().getMaterial().isLiquid()) {
                    return true;
                }
            }
        }

        return false;
    }

    protected int getXWithOffset(int par0, int par1) {
        if (this.coordBaseMode == null) {
            return par0;
        }

        switch (this.coordBaseMode) {
            case NORTH:
            case SOUTH:
                return this.boundingBox.minX + par0;
            case WEST:
                return this.boundingBox.maxX - par1;
            case EAST:
                return this.boundingBox.minX + par1;
            default:
                return par0;
        }
    }

    protected int getYWithOffset(int par0) {
        return this.coordBaseMode == null ? par0 : par0 + this.boundingBox.minY;
    }

    protected int getZWithOffset(int par0, int par1) {
        if (this.coordBaseMode == null) {
            return par1;
        }

        switch (this.coordBaseMode) {
            case NORTH:
                return this.boundingBox.maxZ - par1;
            case SOUTH:
                return this.boundingBox.minZ + par1;
            case WEST:
            case EAST:
                return this.boundingBox.minZ + par0;
            default:
                return par1;
        }
    }

    protected int getMetadataWithOffset(Block par0, int par1) {
        if (par0 == Blocks.rail) {
            if (this.coordBaseMode == EnumFacing.WEST || this.coordBaseMode == EnumFacing.EAST) {
                if (par1 == 1) {
                    return 0;
                }

                return 1;
            }
        } else if (par0 instanceof BlockDoor) {
            if (this.coordBaseMode == EnumFacing.SOUTH) {
                if (par1 == 0) {
                    return 2;
                }

                if (par1 == 2) {
                    return 0;
                }
            } else {
                if (this.coordBaseMode == EnumFacing.WEST) {
                    return par1 + 1 & 3;
                }

                if (this.coordBaseMode == EnumFacing.EAST) {
                    return par1 + 3 & 3;
                }
            }
        } else if (par0 != Blocks.stone_stairs
            && par0 != Blocks.oak_stairs
            && par0 != Blocks.nether_brick_stairs
            && par0 != Blocks.stone_brick_stairs
            && par0 != Blocks.sandstone_stairs) {
            if (par0 == Blocks.ladder) {
                if (this.coordBaseMode == EnumFacing.SOUTH) {
                    if (par1 == EnumFacing.NORTH.getIndex()) {
                        return EnumFacing.SOUTH.getIndex();
                    }

                    if (par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.NORTH.getIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.WEST) {
                    if (par1 == EnumFacing.NORTH.getIndex()) {
                        return EnumFacing.WEST.getIndex();
                    }

                    if (par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.EAST.getIndex();
                    }

                    if (par1 == EnumFacing.WEST.getIndex()) {
                        return EnumFacing.NORTH.getIndex();
                    }

                    if (par1 == EnumFacing.EAST.getIndex()) {
                        return EnumFacing.SOUTH.getIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.EAST) {
                    if (par1 == EnumFacing.NORTH.getIndex()) {
                        return EnumFacing.EAST.getIndex();
                    }

                    if (par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.WEST.getIndex();
                    }

                    if (par1 == EnumFacing.WEST.getIndex()) {
                        return EnumFacing.NORTH.getIndex();
                    }

                    if (par1 == EnumFacing.EAST.getIndex()) {
                        return EnumFacing.SOUTH.getIndex();
                    }
                }
            } else if (par0 == Blocks.stone_button) {
                if (this.coordBaseMode == EnumFacing.SOUTH) {
                    if (par1 == 3) {
                        return 4;
                    }

                    if (par1 == 4) {
                        return 3;
                    }
                } else if (this.coordBaseMode == EnumFacing.WEST) {
                    if (par1 == 3) {
                        return 1;
                    }

                    if (par1 == 4) {
                        return 2;
                    }

                    if (par1 == 2) {
                        return 3;
                    }

                    if (par1 == 1) {
                        return 4;
                    }
                } else if (this.coordBaseMode == EnumFacing.EAST) {
                    if (par1 == 3) {
                        return 2;
                    }

                    if (par1 == 4) {
                        return 1;
                    }

                    if (par1 == 2) {
                        return 3;
                    }

                    if (par1 == 1) {
                        return 4;
                    }
                }
            } else if (par0 == Blocks.tripwire_hook || par0 instanceof BlockDirectional) {
                EnumFacing var3 = EnumFacing.getHorizontal(par1);
                if (this.coordBaseMode == EnumFacing.SOUTH) {
                    if (var3 == EnumFacing.SOUTH || var3 == EnumFacing.NORTH) {
                        return var3.getOpposite().getHorizontalIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.WEST) {
                    if (var3 == EnumFacing.NORTH) {
                        return EnumFacing.WEST.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.SOUTH) {
                        return EnumFacing.EAST.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.WEST) {
                        return EnumFacing.NORTH.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.EAST) {
                        return EnumFacing.SOUTH.getHorizontalIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.EAST) {
                    if (var3 == EnumFacing.NORTH) {
                        return EnumFacing.EAST.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.SOUTH) {
                        return EnumFacing.WEST.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.WEST) {
                        return EnumFacing.NORTH.getHorizontalIndex();
                    }

                    if (var3 == EnumFacing.EAST) {
                        return EnumFacing.SOUTH.getHorizontalIndex();
                    }
                }
            } else if (par0 == Blocks.piston
                || par0 == Blocks.sticky_piston
                || par0 == Blocks.lever
                || par0 == Blocks.dispenser) {
                if (this.coordBaseMode == EnumFacing.SOUTH) {
                    if (par1 == EnumFacing.NORTH.getIndex() || par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.getFront(par1).getOpposite().getIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.WEST) {
                    if (par1 == EnumFacing.NORTH.getIndex()) {
                        return EnumFacing.WEST.getIndex();
                    }

                    if (par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.EAST.getIndex();
                    }

                    if (par1 == EnumFacing.WEST.getIndex()) {
                        return EnumFacing.NORTH.getIndex();
                    }

                    if (par1 == EnumFacing.EAST.getIndex()) {
                        return EnumFacing.SOUTH.getIndex();
                    }
                } else if (this.coordBaseMode == EnumFacing.EAST) {
                    if (par1 == EnumFacing.NORTH.getIndex()) {
                        return EnumFacing.EAST.getIndex();
                    }

                    if (par1 == EnumFacing.SOUTH.getIndex()) {
                        return EnumFacing.WEST.getIndex();
                    }

                    if (par1 == EnumFacing.WEST.getIndex()) {
                        return EnumFacing.NORTH.getIndex();
                    }

                    if (par1 == EnumFacing.EAST.getIndex()) {
                        return EnumFacing.SOUTH.getIndex();
                    }
                }
            }
        } else if (this.coordBaseMode == EnumFacing.SOUTH) {
            if (par1 == 2) {
                return 3;
            }

            if (par1 == 3) {
                return 2;
            }
        } else if (this.coordBaseMode == EnumFacing.WEST) {
            if (par1 == 0) {
                return 2;
            }

            if (par1 == 1) {
                return 3;
            }

            if (par1 == 2) {
                return 0;
            }

            if (par1 == 3) {
                return 1;
            }
        } else if (this.coordBaseMode == EnumFacing.EAST) {
            if (par1 == 0) {
                return 2;
            }

            if (par1 == 1) {
                return 3;
            }

            if (par1 == 2) {
                return 1;
            }

            if (par1 == 3) {
                return 0;
            }
        }

        return par1;
    }

    protected void setBlockState(World par0, IBlockState par1, int par2, int par3, int par4, StructureBoundingBox par5) {
        BlockPos var7 = new BlockPos(
            this.getXWithOffset(par2, par4), this.getYWithOffset(par3), this.getZWithOffset(par2, par4)
        );
        if (par5.isVecInside(var7)) {
            par0.setBlockState(var7, par1, 2);
        }
    }

    protected IBlockState getBlockStateFromPos(World par0, int par1, int par2, int par3, StructureBoundingBox par4) {
        int var6 = this.getXWithOffset(par1, par3);
        int var7 = this.getYWithOffset(par2);
        int var8 = this.getZWithOffset(par1, par3);
        BlockPos var9 = new BlockPos(var6, var7, var8);
        return !par4.isVecInside(var9) ? Blocks.air.getDefaultState() : par0.getBlockState(var9);
    }

    protected void fillWithAir(
        World par0, StructureBoundingBox par1, int par2, int par3, int par4, int par5, int par6, int par7
    ) {
        for (int var9 = par3; var9 <= par6; var9++) {
            for (int var10 = par2; var10 <= par5; var10++) {
                for (int var11 = par4; var11 <= par7; var11++) {
                    this.setBlockState(par0, Blocks.air.getDefaultState(), var10, var9, var11, par1);
                }
            }
        }
    }

    protected void fillWithBlocks(
        World par0,
        StructureBoundingBox par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        int par7,
        IBlockState par8,
        IBlockState par9,
        boolean par10
    ) {
        for (int var12 = par3; var12 <= par6; var12++) {
            for (int var13 = par2; var13 <= par5; var13++) {
                for (int var14 = par4; var14 <= par7; var14++) {
                    if (!par10
                        || this.getBlockStateFromPos(par0, var13, var12, var14, par1).getBlock().getMaterial()
                            != Material.air) {
                        if (var12 != par3
                            && var12 != par6
                            && var13 != par2
                            && var13 != par5
                            && var14 != par4
                            && var14 != par7) {
                            this.setBlockState(par0, par9, var13, var12, var14, par1);
                        } else {
                            this.setBlockState(par0, par8, var13, var12, var14, par1);
                        }
                    }
                }
            }
        }
    }

    protected void fillWithRandomizedBlocks(
        World par0,
        StructureBoundingBox par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        int par7,
        boolean par8,
        Random par9,
        StructureComponent.BlockSelector par10
    ) {
        for (int var12 = par3; var12 <= par6; var12++) {
            for (int var13 = par2; var13 <= par5; var13++) {
                for (int var14 = par4; var14 <= par7; var14++) {
                    if (!par8
                        || this.getBlockStateFromPos(par0, var13, var12, var14, par1).getBlock().getMaterial()
                            != Material.air) {
                        par10.selectBlocks(
                            par9,
                            var13,
                            var12,
                            var14,
                            var12 == par3
                                || var12 == par6
                                || var13 == par2
                                || var13 == par5
                                || var14 == par4
                                || var14 == par7
                        );
                        this.setBlockState(par0, par10.getBlockState(), var13, var12, var14, par1);
                    }
                }
            }
        }
    }

    protected void func_175805_a(
        World par0,
        StructureBoundingBox par1,
        Random par2,
        float par3,
        int par4,
        int par5,
        int par6,
        int par7,
        int par8,
        int par9,
        IBlockState par10,
        IBlockState par11,
        boolean par12
    ) {
        for (int var14 = par5; var14 <= par8; var14++) {
            for (int var15 = par4; var15 <= par7; var15++) {
                for (int var16 = par6; var16 <= par9; var16++) {
                    if (par2.nextFloat() <= par3
                        && (
                            !par12
                                || this.getBlockStateFromPos(par0, var15, var14, var16, par1).getBlock().getMaterial()
                                    != Material.air
                        )) {
                        if (var14 != par5
                            && var14 != par8
                            && var15 != par4
                            && var15 != par7
                            && var16 != par6
                            && var16 != par9) {
                            this.setBlockState(par0, par11, var15, var14, var16, par1);
                        } else {
                            this.setBlockState(par0, par10, var15, var14, var16, par1);
                        }
                    }
                }
            }
        }
    }

    protected void randomlyPlaceBlock(
        World par0, StructureBoundingBox par1, Random par2, float par3, int par4, int par5, int par6, IBlockState par7
    ) {
        if (par2.nextFloat() < par3) {
            this.setBlockState(par0, par7, par4, par5, par6, par1);
        }
    }

    protected void randomlyRareFillWithBlocks(
        World par0,
        StructureBoundingBox par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        int par7,
        IBlockState par8,
        boolean par9
    ) {
        float var11 = par5 - par2 + 1;
        float var12 = par6 - par3 + 1;
        float var13 = par7 - par4 + 1;
        float var14 = par2 + var11 / 2.0F;
        float var15 = par4 + var13 / 2.0F;

        for (int var16 = par3; var16 <= par6; var16++) {
            float var17 = (var16 - par3) / var12;

            for (int var18 = par2; var18 <= par5; var18++) {
                float var19 = (var18 - var14) / (var11 * 0.5F);

                for (int var20 = par4; var20 <= par7; var20++) {
                    float var21 = (var20 - var15) / (var13 * 0.5F);
                    if (!par9
                        || this.getBlockStateFromPos(par0, var18, var16, var20, par1).getBlock().getMaterial()
                            != Material.air) {
                        float var22 = var19 * var19 + var17 * var17 + var21 * var21;
                        if (var22 <= 1.05F) {
                            this.setBlockState(par0, par8, var18, var16, var20, par1);
                        }
                    }
                }
            }
        }
    }

    protected void clearCurrentPositionBlocksUpwards(
        World par0, int par1, int par2, int par3, StructureBoundingBox par4
    ) {
        BlockPos var6 = new BlockPos(
            this.getXWithOffset(par1, par3), this.getYWithOffset(par2), this.getZWithOffset(par1, par3)
        );
        if (par4.isVecInside(var6)) {
            while (!par0.isAirBlock(var6) && var6.getY() < 255) {
                par0.setBlockState(var6, Blocks.air.getDefaultState(), 2);
                var6 = var6.up();
            }
        }
    }

    protected void replaceAirAndLiquidDownwards(
        World par0, IBlockState par1, int par2, int par3, int par4, StructureBoundingBox par5
    ) {
        int var7 = this.getXWithOffset(par2, par4);
        int var8 = this.getYWithOffset(par3);
        int var9 = this.getZWithOffset(par2, par4);
        if (par5.isVecInside(new BlockPos(var7, var8, var9))) {
            while (
                (
                        par0.isAirBlock(new BlockPos(var7, var8, var9))
                            || par0.getBlockState(new BlockPos(var7, var8, var9)).getBlock().getMaterial().isLiquid()
                    )
                    && var8 > 1
            ) {
                par0.setBlockState(new BlockPos(var7, var8, var9), par1, 2);
                var8--;
            }
        }
    }

    protected boolean generateChestContents(
        World par0,
        StructureBoundingBox par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        List<WeightedRandomChestContent> par6,
        int par7
    ) {
        BlockPos var9 = new BlockPos(
            this.getXWithOffset(par3, par5), this.getYWithOffset(par4), this.getZWithOffset(par3, par5)
        );
        if (par1.isVecInside(var9) && par0.getBlockState(var9).getBlock() != Blocks.chest) {
            IBlockState var10 = Blocks.chest.getDefaultState();
            par0.setBlockState(var9, Blocks.chest.correctFacing(par0, var9, var10), 2);
            TileEntity var11 = par0.getTileEntity(var9);
            if (var11 instanceof TileEntityChest) {
                WeightedRandomChestContent.generateChestContents(par2, par6, (TileEntityChest)var11, par7);
            }

            return true;
        } else {
            return false;
        }
    }

    protected boolean generateDispenserContents(
        World par0,
        StructureBoundingBox par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        int par6,
        List<WeightedRandomChestContent> par7,
        int par8
    ) {
        BlockPos var10 = new BlockPos(
            this.getXWithOffset(par3, par5), this.getYWithOffset(par4), this.getZWithOffset(par3, par5)
        );
        if (par1.isVecInside(var10) && par0.getBlockState(var10).getBlock() != Blocks.dispenser) {
            par0.setBlockState(
                var10, Blocks.dispenser.getStateFromMeta(this.getMetadataWithOffset(Blocks.dispenser, par6)), 2
            );
            TileEntity var11 = par0.getTileEntity(var10);
            if (var11 instanceof TileEntityDispenser) {
                WeightedRandomChestContent.generateDispenserContents(par2, par7, (TileEntityDispenser)var11, par8);
            }

            return true;
        } else {
            return false;
        }
    }

    protected void placeDoorCurrentPosition(
        World par0, StructureBoundingBox par1, Random par2, int par3, int par4, int par5, EnumFacing par6
    ) {
        BlockPos var8 = new BlockPos(
            this.getXWithOffset(par3, par5), this.getYWithOffset(par4), this.getZWithOffset(par3, par5)
        );
        if (par1.isVecInside(var8)) {
            ItemDoor.placeDoor(par0, var8, par6.rotateYCCW(), Blocks.oak_door);
        }
    }

    public void func_181138_a(int par0, int par1, int par2) {
        this.boundingBox.offset(par0, par1, par2);
    }

    public abstract static class BlockSelector {
        protected IBlockState blockstate = Blocks.air.getDefaultState();

        public abstract void selectBlocks(Random par0, int par1, int par2, int par3, boolean par4);

        public IBlockState getBlockState() {
            return this.blockstate;
        }
    }
}
