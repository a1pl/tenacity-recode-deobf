package net.optifine.shaders;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class ShadowUtils {
    public static Iterator<RenderChunk> makeShadowChunkIterator(
        WorldClient par0, double par1, Entity par2, int par3, ViewFrustum par4
    ) {
        float var6 = Shaders.getShadowRenderDistance();
        if (var6 > 0.0F && var6 < (par4 - 1) * 16) {
            int var18 = MathHelper.ceiling_float_int(var6 / 16.0F) + 1;
            float var8 = par0.getCelestialAngleRadians((float)par1);
            float var9 = Shaders.sunPathRotation * MathHelper.deg2Rad;
            float var10 = var8 > MathHelper.PId2 && var8 < 3.0F * MathHelper.PId2 ? var8 + MathHelper.PI : var8;
            float var11 = -MathHelper.sin(var10);
            float var12 = MathHelper.cos(var10) * MathHelper.cos(var9);
            float var13 = -MathHelper.cos(var10) * MathHelper.sin(var9);
            BlockPos var14 = new BlockPos(
                MathHelper.floor_double(par3.posX) >> 4,
                MathHelper.floor_double(par3.posY) >> 4,
                MathHelper.floor_double(par3.posZ) >> 4
            );
            BlockPos var15 = var14.add(-var11 * var18, -var12 * var18, -var13 * var18);
            BlockPos var16 = var14.add(var11 * par4, var12 * par4, var13 * par4);
            return new IteratorRenderChunks(par4, var15, var16, var18, var18);
        } else {
            List var7 = Arrays.asList(par4.renderChunks);
            return var7.iterator();
        }
    }
}
