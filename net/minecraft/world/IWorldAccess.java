package net.minecraft.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;

public interface IWorldAccess {
    void markBlockForUpdate(BlockPos par0);

    void notifyLightSet(BlockPos par0);

    void markBlockRangeForRenderUpdate(int par0, int par1, int par2, int par3, int par4, int par5);

    void playSound(String par0, double par1, double par2, double par3, float par4, float par5);

    void playSoundToNearExcept(
        EntityPlayer par0, String par1, double par2, double par3, double par4, float par5, float par6
    );

    void spawnParticle(
        int par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    );

    void onEntityAdded(Entity par0);

    void onEntityRemoved(Entity par0);

    void playRecord(String par0, BlockPos par1);

    void broadcastSound(int par0, BlockPos par1, int par2);

    void playAuxSFX(EntityPlayer par0, int par1, BlockPos par2, int par3);

    void sendBlockBreakProgress(int par0, BlockPos par1, int par2);
}
