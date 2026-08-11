package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerDispenser;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiDispenser extends GuiContainer {
    private static final ResourceLocation dispenserGuiTextures = new ResourceLocation(
        "textures/gui/container/dispenser.png"
    );
    private final InventoryPlayer playerInventory;
    public IInventory dispenserInventory;

    public GuiDispenser(InventoryPlayer par0, IInventory par1) {
        super(new ContainerDispenser(par0, par1));
        this.playerInventory = par0;
        this.dispenserInventory = par1;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        String var3 = this.dispenserInventory.getDisplayName().getUnformattedText();
        this.fontRendererObj
            .drawString(var3, this.xSize / 2 - this.fontRendererObj.getStringWidth(var3) / 2.0F, 6.0F, 4210752);
        this.fontRendererObj
            .drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8.0F, this.ySize - 96 + 2, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(dispenserGuiTextures);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
    }
}
