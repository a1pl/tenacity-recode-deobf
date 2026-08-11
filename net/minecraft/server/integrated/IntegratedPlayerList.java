package net.minecraft.server.integrated;

import com.mojang.authlib.GameProfile;
import java.net.SocketAddress;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.management.ServerConfigurationManager;

public class IntegratedPlayerList extends ServerConfigurationManager {
    private NBTTagCompound hostPlayerData;

    public IntegratedPlayerList(IntegratedServer par0) {
        super(par0);
        this.setViewDistance(10);
    }

    @Override
    protected void writePlayerData(EntityPlayerMP par0) {
        if (par0.getName().equals(this.getServerInstance().getServerOwner())) {
            this.hostPlayerData = new NBTTagCompound();
            par0.writeToNBT(this.hostPlayerData);
        }

        super.writePlayerData(par0);
    }

    @Override
    public String allowUserToConnect(SocketAddress par0, GameProfile par1) {
        return par1.getName().equalsIgnoreCase(this.getServerInstance().getServerOwner())
                && this.getPlayerByUsername(par1.getName()) != null
            ? "That name is already taken."
            : super.allowUserToConnect(par0, par1);
    }

    public IntegratedServer getServerInstance() {
        return (IntegratedServer)super.getServerInstance();
    }

    @Override
    public NBTTagCompound getHostPlayerData() {
        return this.hostPlayerData;
    }
}
