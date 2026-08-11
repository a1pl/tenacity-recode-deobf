package net.minecraft.client.particle;

import net.minecraft.world.World;

public interface IParticleFactory {
    EntityFX getEntityFX(
        int par0, World par1, double par2, double par3, double par4, double par5, double par6, double par7, int... par8
    );
}
