package net.minecraft.world.chunk;

import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

public class EmptyChunk extends Chunk {
    public EmptyChunk(World par0, int par1, int par2) {
        super(par0, par1, par2);
    }

    @Override
    public boolean isAtLocation(int par0, int par1) {
        return par0 == this.xPosition && par1 == this.zPosition;
    }

    @Override
    public int getHeightValue(int par0, int par1) {
        return 0;
    }

    @Override
    public void generateHeightMap() {
    }

    @Override
    public void generateSkylightMap() {
    }

    @Override
    public Block getBlock(BlockPos par0) {
        return Blocks.air;
    }

    @Override
    public int getBlockLightOpacity(BlockPos par0) {
        return 255;
    }

    @Override
    public int getBlockMetadata(BlockPos par0) {
        return 0;
    }

    @Override
    public int getLightFor(EnumSkyBlock par0, BlockPos par1) {
        return par0.defaultLightValue;
    }

    @Override
    public void setLightFor(EnumSkyBlock par0, BlockPos par1, int par2) {
    }

    @Override
    public int getLightSubtracted(BlockPos par0, int par1) {
        return 0;
    }

    @Override
    public void addEntity(Entity par0) {
    }

    @Override
    public void removeEntity(Entity par0) {
    }

    @Override
    public void removeEntityAtIndex(Entity par0, int par1) {
    }

    @Override
    public boolean canSeeSky(BlockPos par0) {
        return false;
    }

    @Override
    public TileEntity getTileEntity(BlockPos par0, Chunk.EnumCreateEntityType par1) {
        return null;
    }

    @Override
    public void addTileEntity(TileEntity par0) {
    }

    @Override
    public void addTileEntity(BlockPos par0, TileEntity par1) {
    }

    @Override
    public void removeTileEntity(BlockPos par0) {
    }

    @Override
    public void onChunkLoad() {
    }

    @Override
    public void onChunkUnload() {
    }

    @Override
    public void setChunkModified() {
    }

    @Override
    public void getEntitiesWithinAABBForEntity(
        Entity par0, AxisAlignedBB par1, List<Entity> par2, Predicate<? super Entity> par3
    ) {
    }

    @Override
    public <T extends Entity> void getEntitiesOfTypeWithinAAAB(
        Class<? extends T> par0, AxisAlignedBB par1, List<T> par2, Predicate<? super T> par3
    ) {
    }

    @Override
    public boolean needsSaving(boolean par0) {
        return false;
    }

    @Override
    public Random getRandomWithSeed(long par0) {
        return new Random(
            this.getWorld().getSeed()
                    + this.xPosition * this.xPosition * 4987142
                    + this.xPosition * 5947611
                    + this.zPosition * this.zPosition * 4392871L
                    + this.zPosition * 389711
                ^ par0
        );
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public boolean getAreLevelsEmpty(int par0, int par1) {
        return true;
    }
}
