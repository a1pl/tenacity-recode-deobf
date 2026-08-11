package net.optifine.player;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.minecraft.src.Config;
import net.optifine.http.IFileDownloadListener;

public class PlayerConfigurationReceiver implements IFileDownloadListener {
    private String player = null;

    public PlayerConfigurationReceiver(String par0) {
        this.player = par0;
    }

    @Override
    public void fileDownloadFinished(String par0, byte[] par1, Throwable par2) {
        if (par1 != null) {
            try {
                String var4 = new String(par1, "ASCII");
                JsonParser var5 = new JsonParser();
                JsonElement var6 = var5.parse(var4);
                PlayerConfigurationParser var7 = new PlayerConfigurationParser(this.player);
                PlayerConfiguration var8 = var7.parsePlayerConfiguration(var6);
                if (var8 != null) {
                    var8.setInitialized(true);
                    PlayerConfigurations.setPlayerConfiguration(this.player, var8);
                }
            } catch (Exception var9) {
                Config.dbg(
                    "Error parsing configuration: "
                        + par0
                        + ", "
                        + var9.getClass().getName()
                        + ": "
                        + var9.getMessage()
                );
            }
        }
    }
}
