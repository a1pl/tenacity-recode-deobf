package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;

public class EntityBlockDustFX extends EntityDiggingFX {
    protected EntityBlockDustFX(
        World par0, double par1, double par2, double par3, double par4, double par5, double par6, IBlockState par7
    ) {
        super(par0, par1, par3, par5, (double)par7, par5, par6, par7);
        this.motionX = (double)par7;
        this.motionY = par5;
        this.motionZ = par6;
    }

    public static class Factory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(
            int par0,
            World par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            double par7,
            int... par8
        ) {
            IBlockState var16 = Block.getStateById(par8[0]);
            return var16.getBlock().getRenderType() == -1
                ? null
                : new EntityBlockDustFX(par1, par2, par4, par6, (double)par8, par6, par7, var16).func_174845_l();
        }
    }
}
