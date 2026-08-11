package net.optifine.player;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;
import net.optifine.http.FileDownloadThread;
import net.optifine.http.HttpUtils;

public class PlayerConfigurations {
    private static Map mapConfigurations = null;
    private static boolean reloadPlayerItems = Boolean.getBoolean("player.models.reload");
    private static long timeReloadPlayerItemsMs = System.currentTimeMillis();

    public static void renderPlayerItems(ModelBiped par0, AbstractClientPlayer par1, float par2, float par3) {
        PlayerConfiguration var4 = getPlayerConfiguration(par1);
        if (var4 != null) {
            var4.renderPlayerItems(par0, par1, par2, par3);
        }
    }

    public static synchronized PlayerConfiguration getPlayerConfiguration(AbstractClientPlayer par0) {
        if (reloadPlayerItems && System.currentTimeMillis() > timeReloadPlayerItemsMs + 5000L) {
            EntityPlayerSP var1 = Minecraft.getMinecraft().thePlayer;
            if (var1 != null) {
                setPlayerConfiguration(var1.getNameClear(), (PlayerConfiguration)null);
                timeReloadPlayerItemsMs = System.currentTimeMillis();
            }
        }

        String var6 = par0.getNameClear();
        if (var6 == null) {
            return null;
        }

        PlayerConfiguration var2 = (PlayerConfiguration)getMapConfigurations().get(var6);
        if (var2 == null) {
            var2 = new PlayerConfiguration();
            getMapConfigurations().put(var6, var2);
            PlayerConfigurationReceiver var3 = new PlayerConfigurationReceiver(var6);
            String var4 = HttpUtils.getPlayerItemsUrl() + "/users/" + var6 + ".cfg";
            FileDownloadThread var5 = new FileDownloadThread(var4, var3);
            var5.start();
        }

        return var2;
    }

    public static synchronized void setPlayerConfiguration(String par0, PlayerConfiguration par1) {
        getMapConfigurations().put(par0, par1);
    }

    private static Map getMapConfigurations() {
        if (mapConfigurations == null) {
            mapConfigurations = new HashMap();
        }

        return mapConfigurations;
    }
}
