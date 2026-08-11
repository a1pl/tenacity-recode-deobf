package net.optifine.player;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.src.Config;

public class PlayerConfiguration {
    private PlayerItemModel[] playerItemModels = new PlayerItemModel[0];
    private boolean initialized = false;

    public void renderPlayerItems(ModelBiped par0, AbstractClientPlayer par1, float par2, float par3) {
        if (this.initialized) {
            for (int var5 = 0; var5 < this.playerItemModels.length; var5++) {
                PlayerItemModel var6 = this.playerItemModels[var5];
                var6.render(par0, par1, par2, par3);
            }
        }
    }

    public boolean isInitialized() {
        return this.initialized;
    }

    public void setInitialized(boolean par0) {
        this.initialized = par0;
    }

    public PlayerItemModel[] getPlayerItemModels() {
        return this.playerItemModels;
    }

    public void addPlayerItemModel(PlayerItemModel par0) {
        this.playerItemModels = (PlayerItemModel[])Config.addObjectToArray(this.playerItemModels, par0);
    }
}
