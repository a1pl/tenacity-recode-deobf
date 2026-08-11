package net.minecraft.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class WorldManager implements IWorldAccess {
    private MinecraftServer mcServer;
    private WorldServer theWorldServer;

    public WorldManager(MinecraftServer par0, WorldServer par1) {
        this.mcServer = par0;
        this.theWorldServer = par1;
    }

    @Override
    public void spawnParticle(
        int par0,
        boolean par1,
        double par2,
        double par3,
        double par4,
        double par5,
        double par6,
        double par7,
        int... par8
    ) {
    }

    @Override
    public void onEntityAdded(Entity par0) {
        this.theWorldServer.getEntityTracker().trackEntity(par0);
    }

    @Override
    public void onEntityRemoved(Entity par0) {
        this.theWorldServer.getEntityTracker().untrackEntity(par0);
        this.theWorldServer.getScoreboard().func_181140_a(par0);
    }

    @Override
    public void playSound(String par0, double par1, double par2, double par3, float par4, float par5) {
        this.mcServer
            .getConfigurationManager()
            .sendToAllNear(
                par1,
                par3,
                (double)par5,
                par4 > 1.0F ? 16.0F * par4 : 16.0,
                this.theWorldServer.provider.getDimensionId(),
                new S29PacketSoundEffect(par0, par1, par3, (double)par5, par4, par5)
            );
    }

    @Override
    public void playSoundToNearExcept(
        EntityPlayer par0, String par1, double par2, double par3, double par4, float par5, float par6
    ) {
        this.mcServer
            .getConfigurationManager()
            .sendToAllNearExcept(
                par0,
                par2,
                par4,
                (double)par6,
                par5 > 1.0F ? 16.0F * par5 : 16.0,
                this.theWorldServer.provider.getDimensionId(),
                new S29PacketSoundEffect(par1, par2, par4, (double)par6, par5, par6)
            );
    }

    @Override
    public void markBlockRangeForRenderUpdate(int par0, int par1, int par2, int par3, int par4, int par5) {
    }

    @Override
    public void markBlockForUpdate(BlockPos par0) {
        this.theWorldServer.getPlayerManager().markBlockForUpdate(par0);
    }

    @Override
    public void notifyLightSet(BlockPos par0) {
    }

    @Override
    public void playRecord(String par0, BlockPos par1) {
    }

    @Override
    public void playAuxSFX(EntityPlayer par0, int par1, BlockPos par2, int par3) {
        this.mcServer
            .getConfigurationManager()
            .sendToAllNearExcept(
                par0,
                par2.getX(),
                par2.getY(),
                par2.getZ(),
                64.0,
                this.theWorldServer.provider.getDimensionId(),
                new S28PacketEffect(par1, par2, par3, false)
            );
    }

    @Override
    public void broadcastSound(int par0, BlockPos par1, int par2) {
        this.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S28PacketEffect(par0, par1, par2, true));
    }

    @Override
    public void sendBlockBreakProgress(int par0, BlockPos par1, int par2) {
        for (EntityPlayerMP var5 : this.mcServer.getConfigurationManager().getPlayerList()) {
            if (var5 != null && var5.worldObj == this.theWorldServer && var5.getEntityId() != par0) {
                double var6 = par1.getX() - var5.posX;
                double var8 = par1.getY() - var5.posY;
                double var10 = par1.getZ() - var5.posZ;
                if (var6 * var6 + var8 * var8 + var10 * var10 < 1024.0) {
                    var5.playerNetServerHandler.sendPacket(new S25PacketBlockBreakAnim(par0, par1, par2));
                }
            }
        }
    }
}
