package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TeleportToTeam implements ISpectatorMenuView, ISpectatorMenuObject {
    private final List<ISpectatorMenuObject> field_178672_a = Lists.newArrayList();

    public TeleportToTeam() {
        Minecraft var1 = Minecraft.getMinecraft();

        for (ScorePlayerTeam var3 : var1.theWorld.getScoreboard().getTeams()) {
            this.field_178672_dev.tenacity.add(new TeleportToTeam.TeamSelectionObject(var3));
        }
    }

    @Override
    public List<ISpectatorMenuObject> func_178669_a() {
        return this.field_178672_a;
    }

    @Override
    public IChatComponent func_178670_b() {
        return new ChatComponentText("Select a team to teleport to");
    }

    @Override
    public void func_178661_a(SpectatorMenu par0) {
        par0.func_178647_a(this);
    }

    @Override
    public IChatComponent getSpectatorName() {
        return new ChatComponentText("Teleport to team member");
    }

    @Override
    public void func_178663_a(float par0, int par1) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(GuiSpectator.field_175269_a);
        Gui.drawModalRectWithCustomSizedTexture(0.0F, 0.0F, 16.0F, 0.0F, 16.0F, 16.0F, 256.0F, 256.0F);
    }

    @Override
    public boolean func_178662_A_() {
        for (ISpectatorMenuObject var2 : this.field_178672_a) {
            if (var2.func_178662_A_()) {
                return true;
            }
        }

        return false;
    }

    class TeamSelectionObject implements ISpectatorMenuObject {
        private final ScorePlayerTeam field_178676_b;
        private final ResourceLocation field_178677_c;
        private final List<NetworkPlayerInfo> field_178675_d;

        public TeamSelectionObject(ScorePlayerTeam par1) {
            this.field_178676_b = par1;
            this.field_178675_d = Lists.newArrayList();

            for (String var4 : par1.getMembershipCollection()) {
                NetworkPlayerInfo var5 = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(var4);
                if (var5 != null) {
                    this.field_178675_d.add(var5);
                }
            }

            if (!this.field_178675_d.isEmpty()) {
                String var6 = this.field_178675_d
                    .get(new Random().nextInt(this.field_178675_d.size()))
                    .getGameProfile()
                    .getName();
                this.field_178677_c = AbstractClientPlayer.getLocationSkin(var6);
                AbstractClientPlayer.getDownloadImageSkin(this.field_178677_c, var6);
            } else {
                this.field_178677_c = DefaultPlayerSkin.getDefaultSkinLegacy();
            }
        }

        @Override
        public void func_178661_a(SpectatorMenu par0) {
            par0.func_178647_a(new TeleportToPlayer(this.field_178675_d));
        }

        @Override
        public IChatComponent getSpectatorName() {
            return new ChatComponentText(this.field_178676_b.getTeamName());
        }

        @Override
        public void func_178663_a(float par0, int par1) {
            int var3 = -1;
            String var4 = IFontRenderer.getFormatFromString(this.field_178676_b.getColorPrefix());
            if (var4.length() >= 2) {
                var3 = Minecraft.getMinecraft().fontRendererObj.getColorCode(var4.charAt(1));
            }

            if (var3 >= 0) {
                float var5 = (var3 >> 16 & 0xFF) / 255.0F;
                float var6 = (var3 >> 8 & 0xFF) / 255.0F;
                float var7 = (var3 & 0xFF) / 255.0F;
                Gui.drawRect(
                    1.0, 1.0, 15.0, 15.0, MathHelper.func_180183_b(var5 * par0, var6 * par0, var7 * par0) | par1 << 24
                );
            }

            Minecraft.getMinecraft().getTextureManager().bindTexture(this.field_178677_c);
            GlStateManager.color(par0, par0, par0, par1 / 255.0F);
            Gui.drawScaledCustomSizeModalRect(2.0F, 2.0F, 8.0F, 8.0F, 8.0F, 8.0F, 12.0F, 12.0F, 64.0F, 64.0F);
            Gui.drawScaledCustomSizeModalRect(2.0F, 2.0F, 40.0F, 8.0F, 8.0F, 8.0F, 12.0F, 12.0F, 64.0F, 64.0F);
        }

        @Override
        public boolean func_178662_A_() {
            return !this.field_178675_d.isEmpty();
        }
    }
}
