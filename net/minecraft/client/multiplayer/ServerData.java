package net.minecraft.client.multiplayer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class ServerData {
    public String serverName;
    public String serverIP;
    public String populationInfo;
    public String serverMOTD;
    public long pingToServer;
    public int version = 47;
    public String gameVersion = "1.8.9";
    public boolean field_78841_f;
    public String playerList;
    private ServerData.ServerResourceMode resourceMode = ServerData.ServerResourceMode.PROMPT;
    private String serverIcon;
    private boolean lanServer;

    public ServerData(String par0, String par1, boolean par2) {
        this.serverName = par0;
        this.serverIP = par1;
        this.lanServer = par2;
    }

    public NBTTagCompound getNBTCompound() {
        NBTTagCompound var1 = new NBTTagCompound();
        var1.setString("name", this.serverName);
        var1.setString("ip", this.serverIP);
        if (this.serverIcon != null) {
            var1.setString("icon", this.serverIcon);
        }

        if (this.resourceMode == ServerData.ServerResourceMode.ENABLED) {
            var1.setBoolean("acceptTextures", true);
        } else if (this.resourceMode == ServerData.ServerResourceMode.DISABLED) {
            var1.setBoolean("acceptTextures", false);
        }

        return var1;
    }

    public ServerData.ServerResourceMode getResourceMode() {
        return this.resourceMode;
    }

    public void setResourceMode(ServerData.ServerResourceMode par0) {
        this.resourceMode = par0;
    }

    public static ServerData getServerDataFromNBTCompound(NBTTagCompound par0) {
        ServerData var1 = new ServerData(par0.getString("name"), par0.getString("ip"), false);
        if (par0.hasKey("icon", 8)) {
            var1.setBase64EncodedIconData(par0.getString("icon"));
        }

        if (par0.hasKey("acceptTextures", 1)) {
            if (par0.getBoolean("acceptTextures")) {
                var1.setResourceMode(ServerData.ServerResourceMode.ENABLED);
            } else {
                var1.setResourceMode(ServerData.ServerResourceMode.DISABLED);
            }
        } else {
            var1.setResourceMode(ServerData.ServerResourceMode.PROMPT);
        }

        return var1;
    }

    public String getBase64EncodedIconData() {
        return this.serverIcon;
    }

    public void setBase64EncodedIconData(String par0) {
        this.serverIcon = par0;
    }

    public boolean isOnLAN() {
        return this.lanServer;
    }

    public void copyFrom(ServerData par0) {
        this.serverIP = par0.serverIP;
        this.serverName = par0.serverName;
        this.setResourceMode(par0.getResourceMode());
        this.serverIcon = par0.serverIcon;
        this.lanServer = par0.lanServer;
    }

    public enum ServerResourceMode {
        ENABLED("enabled"),
        DISABLED("disabled"),
        PROMPT("prompt");

        private final IChatComponent motd;

        ServerResourceMode(String par2) {
            this.motd = new ChatComponentTranslation("addServer.resourcePack." + par2);
        }

        public IChatComponent getMotd() {
            return this.motd;
        }
    }
}
