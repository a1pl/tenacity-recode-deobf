package net.minecraft.client.renderer.block.statemap;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class DefaultStateMapper extends StateMapperBase {
    @Override
    protected ModelResourceLocation getModelResourceLocation(IBlockState par0) {
        return new ModelResourceLocation(
            Block.blockRegistry.getNameForObject(par0.getBlock()), this.getPropertyString(par0.getProperties())
        );
    }
}
