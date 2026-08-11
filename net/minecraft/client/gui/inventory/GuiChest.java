package net.minecraft.client.gui.inventory;

import dev.tenacity.module.impl.display.HUDMod;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiChest extends GuiContainer {
    private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation(
        "textures/gui/container/generic_54.png"
    );
    private IInventory upperChestInventory;
    public IInventory lowerChestInventory;
    private int inventoryRows;

    public GuiChest(IInventory par0, IInventory par1) {
        super(new ContainerChest(par0, par1, Minecraft.getMinecraft().thePlayer));
        this.upperChestInventory = par0;
        this.lowerChestInventory = par1;
        this.allowUserInput = false;
        short var3 = 222;
        int var4 = var3 - 108;
        this.inventoryRows = par1.getSizeInventory() / 9;
        this.ySize = var4 + this.inventoryRows * 18;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        super.drawScreen(par0, par1, par2);
        HUDMod.updateButtonStatus();
    }

    @Override
    public void initGui() {
        super.initGui();
        HUDMod.addButtons(this.buttonList);
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        super.actionPerformed(par0);
        HUDMod.handleActionPerformed(par0);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        this.fontRendererObj
            .drawString(this.lowerChestInventory.getDisplayName().getUnformattedText(), 8.0F, 6.0F, 4210752);
        this.fontRendererObj
            .drawString(
                this.upperChestInventory.getDisplayName().getUnformattedText(), 8.0F, this.ySize - 96 + 2, 4210752
            );
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(CHEST_GUI_TEXTURE);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.inventoryRows * 18 + 17);
        this.drawTexturedModalRect(var4, var5 + this.inventoryRows * 18 + 17, 0, 126, this.xSize, 96);
    }
}
