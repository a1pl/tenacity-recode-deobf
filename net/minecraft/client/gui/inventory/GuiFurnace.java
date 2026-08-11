package net.minecraft.client.gui.inventory;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.ResourceLocation;

public class GuiFurnace extends GuiContainer {
    private static final ResourceLocation furnaceGuiTextures = new ResourceLocation(
        "textures/gui/container/furnace.png"
    );
    private final InventoryPlayer playerInventory;
    private IInventory tileFurnace;

    public GuiFurnace(InventoryPlayer par0, IInventory par1) {
        super(new ContainerFurnace(par0, par1));
        this.playerInventory = par0;
        this.tileFurnace = par1;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        String var3 = this.tileFurnace.getDisplayName().getUnformattedText();
        this.fontRendererObj
            .drawString(var3, this.xSize / 2 - this.fontRendererObj.getStringWidth(var3) / 2.0F, 6.0F, 4210752);
        this.fontRendererObj
            .drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8.0F, this.ySize - 96 + 2, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(furnaceGuiTextures);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
        if (TileEntityFurnace.isBurning(this.tileFurnace)) {
            int var6 = this.getBurnLeftScaled(13);
            this.drawTexturedModalRect(var4 + 56, var5 + 36 + 12 - var6, 176, 12 - var6, 14, var6 + 1);
        }

        int var7 = this.getCookProgressScaled(24);
        this.drawTexturedModalRect(var4 + 79, var5 + 34, 176, 14, var7 + 1, 16);
    }

    private int getCookProgressScaled(int par0) {
        int var2 = this.tileFurnace.getField(2);
        int var3 = this.tileFurnace.getField(3);
        return var3 != 0 && var2 != 0 ? var2 * par0 / var3 : 0;
    }

    private int getBurnLeftScaled(int par0) {
        int var2 = this.tileFurnace.getField(1);
        if (var2 == 0) {
            var2 = 200;
        }

        return this.tileFurnace.getField(0) * par0 / var2;
    }
}
