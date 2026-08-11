package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiMerchant extends GuiContainer {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation MERCHANT_GUI_TEXTURE = new ResourceLocation(
        "textures/gui/container/villager.png"
    );
    private IMerchant merchant;
    private GuiMerchant.MerchantButton nextButton;
    private GuiMerchant.MerchantButton previousButton;
    private int selectedMerchantRecipe;
    private IChatComponent chatComponent;

    public GuiMerchant(InventoryPlayer par0, IMerchant par1, World par2) {
        super(new ContainerMerchant(par0, par1, par2));
        this.merchant = par1;
        this.chatComponent = par1.getDisplayName();
    }

    @Override
    public void initGui() {
        super.initGui();
        int var1 = (this.width - this.xSize) / 2;
        int var2 = (this.height - this.ySize) / 2;
        this.buttonList.add(this.nextButton = new GuiMerchant.MerchantButton(1, var1 + 120 + 27, var2 + 24 - 1, true));
        this.buttonList
            .add(this.previousButton = new GuiMerchant.MerchantButton(2, var1 + 36 - 19, var2 + 24 - 1, false));
        this.nextButton.enabled = false;
        this.previousButton.enabled = false;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        String var3 = this.chatComponent.getUnformattedText();
        this.fontRendererObj
            .drawString(var3, this.xSize / 2 - this.fontRendererObj.getStringWidth(var3) / 2.0F, 6.0F, 4210752);
        this.fontRendererObj.drawString(I18n.format("container.inventory"), 8.0F, this.ySize - 96 + 2, 4210752);
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        MerchantRecipeList var1 = this.merchant.getRecipes(this.mc2.thePlayer);
        if (var1 != null) {
            this.nextButton.enabled = this.selectedMerchantRecipe < var1.size() - 1;
            this.previousButton.enabled = this.selectedMerchantRecipe > 0;
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        boolean var2 = false;
        if (par0 == this.nextButton) {
            this.selectedMerchantRecipe++;
            MerchantRecipeList var3 = this.merchant.getRecipes(this.mc2.thePlayer);
            if (var3 != null && this.selectedMerchantRecipe >= var3.size()) {
                this.selectedMerchantRecipe = var3.size() - 1;
            }

            var2 = true;
        } else if (par0 == this.previousButton) {
            this.selectedMerchantRecipe--;
            if (this.selectedMerchantRecipe < 0) {
                this.selectedMerchantRecipe = 0;
            }

            var2 = true;
        }

        if (var2) {
            ((ContainerMerchant)this.inventorySlots).setCurrentRecipeIndex(this.selectedMerchantRecipe);
            PacketBuffer var4 = new PacketBuffer(Unpooled.buffer());
            var4.writeInt(this.selectedMerchantRecipe);
            this.mc2.getNetHandler().addToSendQueue(new C17PacketCustomPayload("MC|TrSel", var4));
        }
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(MERCHANT_GUI_TEXTURE);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
        MerchantRecipeList var6 = this.merchant.getRecipes(this.mc2.thePlayer);
        if (var6 != null && !var6.isEmpty()) {
            int var7 = this.selectedMerchantRecipe;
            if (var7 < 0 || var7 >= var6.size()) {
                return;
            }

            MerchantRecipe var8 = var6.get(var7);
            if (var8.isRecipeDisabled()) {
                this.mc2.getTextureManager().bindTexture(MERCHANT_GUI_TEXTURE);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.disableLighting();
                this.drawTexturedModalRect(this.guiLeft + 83, this.guiTop + 21, 212, 0, 28, 21);
                this.drawTexturedModalRect(this.guiLeft + 83, this.guiTop + 51, 212, 0, 28, 21);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        super.drawScreen(par0, par1, par2);
        MerchantRecipeList var4 = this.merchant.getRecipes(this.mc2.thePlayer);
        if (var4 != null && !var4.isEmpty()) {
            int var5 = (this.width - this.xSize) / 2;
            int var6 = (this.height - this.ySize) / 2;
            int var7 = this.selectedMerchantRecipe;
            MerchantRecipe var8 = var4.get(var7);
            ItemStack var9 = var8.getItemToBuy();
            ItemStack var10 = var8.getSecondItemToBuy();
            ItemStack var11 = var8.getItemToSell();
            GlStateManager.pushMatrix();
            RenderHelper.enableGUIStandardItemLighting();
            GlStateManager.disableLighting();
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableColorMaterial();
            GlStateManager.enableLighting();
            this.itemRender.zLevel = 100.0F;
            this.itemRender.renderItemAndEffectIntoGUI(var9, var5 + 36, var6 + 24);
            this.itemRender.renderItemOverlays(this.fontRendererObj, var9, var5 + 36, var6 + 24);
            if (var10 != null) {
                this.itemRender.renderItemAndEffectIntoGUI(var10, var5 + 62, var6 + 24);
                this.itemRender.renderItemOverlays(this.fontRendererObj, var10, var5 + 62, var6 + 24);
            }

            this.itemRender.renderItemAndEffectIntoGUI(var11, var5 + 120, var6 + 24);
            this.itemRender.renderItemOverlays(this.fontRendererObj, var11, var5 + 120, var6 + 24);
            this.itemRender.zLevel = 0.0F;
            GlStateManager.disableLighting();
            if (this.isPointInRegion(36, 24, 16, 16, par0, par1) && var9 != null) {
                this.renderToolTip(var9, par0, par1);
            } else if (var10 != null && this.isPointInRegion(62, 24, 16, 16, par0, par1) && var10 != null) {
                this.renderToolTip(var10, par0, par1);
            } else if (var11 != null && this.isPointInRegion(120, 24, 16, 16, par0, par1) && var11 != null) {
                this.renderToolTip(var11, par0, par1);
            } else if (var8.isRecipeDisabled()
                && (
                    this.isPointInRegion(83, 21, 28, 21, par0, par1)
                        || this.isPointInRegion(83, 51, 28, 21, par0, par1)
                )) {
                this.drawCreativeTabHoveringText(I18n.format("merchant.deprecated"), par0, par1);
            }

            GlStateManager.popMatrix();
            GlStateManager.enableLighting();
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
        }
    }

    public IMerchant getMerchant() {
        return this.merchant;
    }

    static class MerchantButton extends GuiButton {
        private final boolean field_146157_o;

        public MerchantButton(int par0, int par1, int par2, boolean par3) {
            super(par0, par1, par2, 12, 19, "");
            this.field_146157_o = par3;
        }

        @Override
        public void drawButton(Minecraft par0, int par1, int par2) {
            if (this.visible) {
                par0.getTextureManager().bindTexture(GuiMerchant.MERCHANT_GUI_TEXTURE);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                boolean var4 = par1 >= this.xPosition
                    && par2 >= this.yPosition
                    && par1 < this.xPosition + this.width
                    && par2 < this.yPosition + this.height;
                int var5 = 0;
                int var6 = 176;
                if (!this.enabled) {
                    var6 += this.width * 2;
                } else if (var4) {
                    var6 += this.width;
                }

                if (!this.field_146157_o) {
                    var5 += this.height;
                }

                this.drawTexturedModalRect(this.xPosition, this.yPosition, var6, var5, this.width, this.height);
            }
        }
    }
}
