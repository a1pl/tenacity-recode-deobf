package net.minecraft.client.gui;

import dev.tenacity.utils.misc.Fixes;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.WorldSettings;

public class GuiPlayerTabOverlay extends Gui {
    private static final Ordering<NetworkPlayerInfo> field_175252_a = Ordering.from(
        new GuiPlayerTabOverlay.PlayerComparator()
    );
    private final Minecraft mc;
    private final GuiIngame guiIngame;
    private IChatComponent footer;
    private IChatComponent header;
    private long lastTimeOpened;
    private boolean isBeingRendered;

    public GuiPlayerTabOverlay(Minecraft par0, GuiIngame par1) {
        this.mc = par0;
        this.guiIngame = par1;
    }

    public String getPlayerName(NetworkPlayerInfo par0) {
        return par0.getDisplayName() != null
            ? par0.getDisplayName().getFormattedText()
            : ScorePlayerTeam.formatPlayerName(par0.getPlayerTeam(), par0.getGameProfile().getName());
    }

    public void updatePlayerList(boolean par0) {
        if (par0 && !this.isBeingRendered) {
            this.lastTimeOpened = Minecraft.getSystemTime();
        }

        this.isBeingRendered = par0;
    }

    public void renderPlayerlist(int par0, Scoreboard par1, ScoreObjective par2) {
        NetHandlerPlayClient var4 = this.mc.thePlayer.sendQueue;
        List var5 = field_175252_dev.tenacity.sortedCopy(var4.getPlayerInfoMap());
        int var6 = 0;
        int var7 = 0;

        for (NetworkPlayerInfo var9 : var5) {
            int var10 = (int)this.mc.fontRendererObj.getStringWidth(this.getPlayerName(var9));
            var6 = Math.max(var6, var10);
            if (par2 != null && par2.getRenderType() != IScoreObjectiveCriteria.EnumRenderType.HEARTS) {
                var10 = (int)this.mc
                    .fontRendererObj
                    .getStringWidth(
                        " " + par1.getValueFromObjective(var9.getGameProfile().getName(), par2).getScorePoints()
                    );
                var7 = Math.max(var7, var10);
            }
        }

        var5 = var5.subList(0, Math.min(var5.size(), 80));
        int var34 = var5.size();
        int var35 = var34;

        int var37;
        for (var37 = 1; var35 > 20; var35 = (var34 + var37 - 1) / var37) {
            var37++;
        }

        boolean var11 = this.mc.isIntegratedServerRunning()
            || this.mc.getNetHandler().getNetworkManager().getIsencrypted();
        int var12;
        if (par2 != null) {
            if (par2.getRenderType() == IScoreObjectiveCriteria.EnumRenderType.HEARTS) {
                var12 = 90;
            } else {
                var12 = var7;
            }
        } else {
            var12 = 0;
        }

        int var13 = Math.min(var37 * ((var11 ? 9 : 0) + var6 + var12 + 13), par0 - 50) / var37;
        int var14 = par0 / 2 - (var13 * var37 + (var37 - 1) * 5) / 2;
        int var15 = 10;
        int var16 = var13 * var37 + (var37 - 1) * 5;
        List var17 = null;
        List var18 = null;
        if (this.header != null) {
            var17 = this.mc.fontRendererObj.listFormattedStringToWidth(this.header.getFormattedText(), par0 - 50);

            for (String var20 : var17) {
                var16 = (int)Math.max(var16, this.mc.fontRendererObj.getStringWidth(var20));
            }
        }

        if (this.footer != null) {
            var18 = this.mc.fontRendererObj.listFormattedStringToWidth(this.footer.getFormattedText(), par0 - 50);

            for (String var43 : var18) {
                var16 = (int)Math.max(var16, this.mc.fontRendererObj.getStringWidth(var43));
            }
        }

        if (var17 != null) {
            drawRect(
                par0 / 2 - var16 / 2 - 1,
                var15 - 1,
                par0 / 2 + var16 / 2 + 1,
                var15 + var17.size() * this.mc.fontRendererObj.FONT_HEIGHT,
                Integer.MIN_VALUE
            );

            for (String var44 : var17) {
                int var21 = (int)this.mc.fontRendererObj.getStringWidth(var44);
                this.mc.fontRendererObj.drawStringWithShadow(var44, par0 / 2 - var21 / 2, var15, -1);
                var15 += this.mc.fontRendererObj.FONT_HEIGHT;
            }

            var15++;
        }

        drawRect(par0 / 2 - var16 / 2 - 1, var15 - 1, par0 / 2 + var16 / 2 + 1, var15 + var35 * 9, Integer.MIN_VALUE);

        for (int var41 = 0; var41 < var34; var41++) {
            int var45 = var41 / var35;
            int var47 = var41 % var35;
            int var22 = var14 + var45 * var13 + var45 * 5;
            int var23 = var15 + var47 * 9;
            drawRect(var22, var23, var22 + var13, var23 + 8, 553648127);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (var41 < var5.size()) {
                NetworkPlayerInfo var24 = (NetworkPlayerInfo)var5.get(var41);
                String var25 = this.getPlayerName(var24);
                GameProfile var26 = var24.getGameProfile();
                if (var11) {
                    EntityPlayer var27 = this.mc.theWorld.getPlayerEntityByUUID(var26.getId());
                    boolean var28 = var27 != null
                        && var27.isWearing(EnumPlayerModelParts.CAPE)
                        && (var26.getName().equals("Dinnerbone") || var26.getName().equals("Grumm"));
                    this.mc.getTextureManager().bindTexture(var24.getLocationSkin());
                    int var29 = 8 + (var28 ? 8 : 0);
                    int var30 = 8 * (var28 ? -1 : 1);
                    Gui.drawScaledCustomSizeModalRect(var22, var23, 8.0F, var29, 8.0F, var30, 8.0F, 8.0F, 64.0F, 64.0F);
                    if (var27 != null && var27.isWearing(EnumPlayerModelParts.HAT) || var27 == null && Fixes.layersInTab
                        )
                     {
                        int var31 = 8 + (var28 ? 8 : 0);
                        int var32 = 8 * (var28 ? -1 : 1);
                        Gui.drawScaledCustomSizeModalRect(
                            var22, var23, 40.0F, var31, 8.0F, var32, 8.0F, 8.0F, 64.0F, 64.0F
                        );
                    }

                    var22 += 9;
                }

                if (var24.getGameType() == WorldSettings.GameType.SPECTATOR) {
                    var25 = EnumChatFormatting.ITALIC + var25;
                    this.mc.fontRendererObj.drawStringWithShadow(var25, var22, var23, -1862270977);
                } else {
                    this.mc.fontRendererObj.drawStringWithShadow(var25, var22, var23, -1);
                }

                if (par2 != null && var24.getGameType() != WorldSettings.GameType.SPECTATOR) {
                    int var50 = var22 + var6 + 1;
                    int var51 = var50 + var12;
                    if (var51 - var50 > 5) {
                        this.drawScoreboardValues(par2, var23, var26.getName(), var50, var51, var24);
                    }
                }

                this.drawPing(var13, var22 - (var11 ? 9 : 0), var23, var24);
            }
        }

        if (var18 != null) {
            var15 = var15 + var35 * 9 + 1;
            drawRect(
                par0 / 2 - var16 / 2 - 1,
                var15 - 1,
                par0 / 2 + var16 / 2 + 1,
                var15 + var18.size() * this.mc.fontRendererObj.FONT_HEIGHT,
                Integer.MIN_VALUE
            );

            for (String var46 : var18) {
                int var48 = (int)this.mc.fontRendererObj.getStringWidth(var46);
                this.mc.fontRendererObj.drawStringWithShadow(var46, par0 / 2 - var48 / 2, var15, -1);
                var15 += this.mc.fontRendererObj.FONT_HEIGHT;
            }
        }
    }

    protected void drawPing(int par0, int par1, int par2, NetworkPlayerInfo par3) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(icons);
        byte var5 = 0;
        byte var6 = 0;
        if (par3.getResponseTime() < 0) {
            var6 = 5;
        } else if (par3.getResponseTime() < 150) {
            var6 = 0;
        } else if (par3.getResponseTime() < 300) {
            var6 = 1;
        } else if (par3.getResponseTime() < 600) {
            var6 = 2;
        } else if (par3.getResponseTime() < 1000) {
            var6 = 3;
        } else {
            var6 = 4;
        }

        zLevel += 100.0F;
        this.drawTexturedModalRect(par1 + par0 - 11, par2, 0 + var5 * 10, 176 + var6 * 8, 10, 8);
        zLevel -= 100.0F;
    }

    private void drawScoreboardValues(
        ScoreObjective par0, int par1, String par2, int par3, int par4, NetworkPlayerInfo par5
    ) {
        int var7 = par0.getScoreboard().getValueFromObjective(par2, par0).getScorePoints();
        if (par0.getRenderType() == IScoreObjectiveCriteria.EnumRenderType.HEARTS) {
            this.mc.getTextureManager().bindTexture(icons);
            if (this.lastTimeOpened == par5.func_178855_p()) {
                if (var7 < par5.func_178835_l()) {
                    par5.func_178846_a(Minecraft.getSystemTime());
                    par5.func_178844_b(this.guiIngame.getUpdateCounter() + 20);
                } else if (var7 > par5.func_178835_l()) {
                    par5.func_178846_a(Minecraft.getSystemTime());
                    par5.func_178844_b(this.guiIngame.getUpdateCounter() + 10);
                }
            }

            if (Minecraft.getSystemTime() - par5.func_178847_n() > 1000L || this.lastTimeOpened != par5.func_178855_p()
                )
             {
                par5.func_178836_b(var7);
                par5.func_178857_c(var7);
                par5.func_178846_a(Minecraft.getSystemTime());
            }

            par5.func_178843_c(this.lastTimeOpened);
            par5.func_178836_b(var7);
            int var8 = MathHelper.ceiling_float_int(Math.max(var7, par5.func_178860_m()) / 2.0F);
            int var9 = Math.max(
                MathHelper.ceiling_float_int(var7 / 2),
                Math.max(MathHelper.ceiling_float_int(par5.func_178860_m() / 2), 10)
            );
            boolean var10 = par5.func_178858_o() > this.guiIngame.getUpdateCounter()
                && (par5.func_178858_o() - this.guiIngame.getUpdateCounter()) / 3L % 2L == 1L;
            if (var8 > 0) {
                float var11 = Math.min((float)(par4 - par3 - 4) / var9, 9.0F);
                if (var11 > 3.0F) {
                    for (int var12 = var8; var12 < var9; var12++) {
                        drawTexturedModalRect(par3 + var12 * var11, par1, var10 ? 25 : 16, 0, 9, 9);
                    }

                    for (int var16 = 0; var16 < var8; var16++) {
                        drawTexturedModalRect(par3 + var16 * var11, par1, var10 ? 25 : 16, 0, 9, 9);
                        if (var10) {
                            if (var16 * 2 + 1 < par5.func_178860_m()) {
                                drawTexturedModalRect(par3 + var16 * var11, par1, 70, 0, 9, 9);
                            }

                            if (var16 * 2 + 1 == par5.func_178860_m()) {
                                drawTexturedModalRect(par3 + var16 * var11, par1, 79, 0, 9, 9);
                            }
                        }

                        if (var16 * 2 + 1 < var7) {
                            drawTexturedModalRect(par3 + var16 * var11, par1, var16 >= 10 ? 160 : 52, 0, 9, 9);
                        }

                        if (var16 * 2 + 1 == var7) {
                            drawTexturedModalRect(par3 + var16 * var11, par1, var16 >= 10 ? 169 : 61, 0, 9, 9);
                        }
                    }
                } else {
                    float var17 = MathHelper.clamp_float(var7 / 20.0F, 0.0F, 1.0F);
                    int var13 = (int)((1.0F - var17) * 255.0F) << 16 | (int)(var17 * 255.0F) << 8;
                    String var14 = "" + var7 / 2.0F;
                    if (par4 - this.mc.fontRendererObj.getStringWidth(var14 + "hp") >= par3) {
                        var14 = var14 + "hp";
                    }

                    this.mc
                        .fontRendererObj
                        .drawStringWithShadow(
                            var14,
                            (par4 + par3) / 2 - this.mc.fontRendererObj.getStringWidth(var14) / 2.0F,
                            par1,
                            var13
                        );
                }
            }
        } else {
            String var15 = EnumChatFormatting.YELLOW + "" + var7;
            this.mc
                .fontRendererObj
                .drawStringWithShadow(var15, par4 - this.mc.fontRendererObj.getStringWidth(var15), par1, 16777215);
        }
    }

    public void setFooter(IChatComponent par0) {
        this.footer = par0;
    }

    public void setHeader(IChatComponent par0) {
        this.header = par0;
    }

    public void resetFooterHeader() {
        this.header = null;
        this.footer = null;
    }

    static class PlayerComparator implements Comparator<NetworkPlayerInfo> {
        private PlayerComparator() {
        }

        public int compare(NetworkPlayerInfo par0, NetworkPlayerInfo par1) {
            ScorePlayerTeam var3 = par0.getPlayerTeam();
            ScorePlayerTeam var4 = par1.getPlayerTeam();
            return ComparisonChain.start()
                .compareTrueFirst(
                    par0.getGameType() != WorldSettings.GameType.SPECTATOR,
                    par1.getGameType() != WorldSettings.GameType.SPECTATOR
                )
                .compare(var3 != null ? var3.getRegisteredName() : "", var4 != null ? var4.getRegisteredName() : "")
                .compare(par0.getGameProfile().getName(), par1.getGameProfile().getName())
                .result();
        }
    }
}
