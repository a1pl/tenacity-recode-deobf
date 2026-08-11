package net.minecraft.client.gui.spectator;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public class PlayerMenuObject implements ISpectatorMenuObject {
    private final GameProfile profile;
    private final ResourceLocation resourceLocation;

    public PlayerMenuObject(GameProfile par0) {
        this.profile = par0;
        this.resourceLocation = AbstractClientPlayer.getLocationSkin(par0.getName());
        AbstractClientPlayer.getDownloadImageSkin(this.resourceLocation, par0.getName());
    }

    @Override
    public void func_178661_a(SpectatorMenu par0) {
        Minecraft.getMinecraft().getNetHandler().addToSendQueue(new C18PacketSpectate(this.profile.getId()));
    }

    @Override
    public IChatComponent getSpectatorName() {
        return new ChatComponentText(this.profile.getName());
    }

    @Override
    public void func_178663_a(float par0, int par1) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(this.resourceLocation);
        GlStateManager.color(1.0F, 1.0F, 1.0F, par1 / 255.0F);
        Gui.drawScaledCustomSizeModalRect(2.0F, 2.0F, 8.0F, 8.0F, 8.0F, 8.0F, 12.0F, 12.0F, 64.0F, 64.0F);
        Gui.drawScaledCustomSizeModalRect(2.0F, 2.0F, 40.0F, 8.0F, 8.0F, 8.0F, 12.0F, 12.0F, 64.0F, 64.0F);
    }

    @Override
    public boolean func_178662_A_() {
        return true;
    }
}
