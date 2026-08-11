package net.minecraft.tileentity;

import com.google.common.collect.Iterables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.StringUtils;

public class TileEntitySkull extends TileEntity {
    private int skullType;
    private int skullRotation;
    private GameProfile playerProfile = null;

    @Override
    public void writeToNBT(NBTTagCompound par0) {
        super.writeToNBT(par0);
        par0.setByte("SkullType", (byte)(this.skullType & 0xFF));
        par0.setByte("Rot", (byte)(this.skullRotation & 0xFF));
        if (this.playerProfile != null) {
            NBTTagCompound var2 = new NBTTagCompound();
            NBTUtil.writeGameProfile(var2, this.playerProfile);
            par0.setTag("Owner", var2);
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound par0) {
        super.readFromNBT(par0);
        this.skullType = par0.getByte("SkullType");
        this.skullRotation = par0.getByte("Rot");
        if (this.skullType == 3) {
            if (par0.hasKey("Owner", 10)) {
                this.playerProfile = NBTUtil.readGameProfileFromNBT(par0.getCompoundTag("Owner"));
            } else if (par0.hasKey("ExtraType", 8)) {
                String var2 = par0.getString("ExtraType");
                if (!StringUtils.isNullOrEmpty(var2)) {
                    this.playerProfile = new GameProfile((UUID)null, var2);
                    this.updatePlayerProfile();
                }
            }
        }
    }

    public GameProfile getPlayerProfile() {
        return this.playerProfile;
    }

    @Override
    public Packet getDescriptionPacket() {
        NBTTagCompound var1 = new NBTTagCompound();
        this.writeToNBT(var1);
        return new S35PacketUpdateTileEntity(this.pos, 4, var1);
    }

    public void setType(int par0) {
        this.skullType = par0;
        this.playerProfile = null;
    }

    public void setPlayerProfile(GameProfile par0) {
        this.skullType = 3;
        this.playerProfile = par0;
        this.updatePlayerProfile();
    }

    private void updatePlayerProfile() {
        this.playerProfile = updateGameprofile(this.playerProfile);
        this.markDirty();
    }

    public static GameProfile updateGameprofile(GameProfile par0) {
        if (par0 != null && !StringUtils.isNullOrEmpty(par0.getName())) {
            if (par0.isComplete() && par0.getProperties().containsKey("textures")) {
                return par0;
            }

            if (MinecraftServer.getServer() == null) {
                return par0;
            }

            GameProfile var1 = MinecraftServer.getServer()
                .getPlayerProfileCache()
                .getGameProfileForUsername(par0.getName());
            if (var1 == null) {
                return par0;
            }

            Property var2 = (Property)Iterables.getFirst(var1.getProperties().get("textures"), null);
            if (var2 == null) {
                var1 = MinecraftServer.getServer().getMinecraftSessionService().fillProfileProperties(var1, true);
            }

            return var1;
        } else {
            return par0;
        }
    }

    public int getSkullType() {
        return this.skullType;
    }

    public int getSkullRotation() {
        return this.skullRotation;
    }

    public void setSkullRotation(int par0) {
        this.skullRotation = par0;
    }
}
