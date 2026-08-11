package net.minecraft.client.multiplayer;

import com.google.common.collect.Lists;
import java.io.File;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ServerList {
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final List<ServerData> servers = Lists.newArrayList();

    public ServerList(Minecraft par0) {
        this.mc = par0;
        this.loadServerList();
    }

    public void loadServerList() {
        try {
            this.servers.clear();
            NBTTagCompound var1 = CompressedStreamTools.read(new File(this.mc.mcDataDir, "servers.dat"));
            if (var1 == null) {
                return;
            }

            NBTTagList var2 = var1.getTagList("servers", 10);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                this.servers.add(ServerData.getServerDataFromNBTCompound(var2.getCompoundTagAt(var3)));
            }
        } catch (Exception var4) {
            logger.error("Couldn't load server list", var4);
        }
    }

    public void saveServerList() {
        try {
            NBTTagList var1 = new NBTTagList();

            for (ServerData var3 : this.servers) {
                var1.appendTag(var3.getNBTCompound());
            }

            NBTTagCompound var5 = new NBTTagCompound();
            var5.setTag("servers", var1);
            CompressedStreamTools.safeWrite(var5, new File(this.mc.mcDataDir, "servers.dat"));
        } catch (Exception var4) {
            logger.error("Couldn't save server list", var4);
        }
    }

    public ServerData getServerData(int par0) {
        return this.servers.get(par0);
    }

    public void removeServerData(int par0) {
        this.servers.remove(par0);
    }

    public void addServerData(ServerData par0) {
        this.servers.add(par0);
    }

    public int countServers() {
        return this.servers.size();
    }

    public void swapServers(int par0, int par1) {
        ServerData var3 = this.getServerData(par0);
        this.servers.set(par0, this.getServerData(par1));
        this.servers.set(par1, var3);
        this.saveServerList();
    }

    public void func_147413_a(int par0, ServerData par1) {
        this.servers.set(par0, par1);
    }

    public static void func_147414_b(ServerData par0) {
        ServerList var1 = new ServerList(Minecraft.getMinecraft());
        var1.loadServerList();

        for (int var2 = 0; var2 < var1.countServers(); var2++) {
            ServerData var3 = var1.getServerData(var2);
            if (var3.serverName.equals(par0.serverName) && var3.serverIP.equals(par0.serverIP)) {
                var1.func_147413_a(var2, par0);
                break;
            }
        }

        var1.saveServerList();
    }
}
