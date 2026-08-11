package net.minecraft.client.renderer.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.tileentity.TileEntityMobSpawnerRenderer;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.init.Blocks;

public class RenderMinecartMobSpawner extends RenderMinecart<EntityMinecartMobSpawner> {
    public RenderMinecartMobSpawner(RenderManager par0) {
        super(par0);
    }

    protected void func_180560_a(EntityMinecartMobSpawner par0, float par1, IBlockState par2) {
        super.func_180560_a(par0, par1, par2);
        if (par2.getBlock() == Blocks.mob_spawner) {
            TileEntityMobSpawnerRenderer.renderMob(par0.func_98039_d(), par0.posX, par0.posY, par0.posZ, par1);
        }
    }
}
