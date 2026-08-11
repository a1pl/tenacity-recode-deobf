package net.minecraft.client.gui.inventory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiScreenHorseInventory extends GuiContainer {
    private static final ResourceLocation horseGuiTextures = new ResourceLocation("textures/gui/container/horse.png");
    private IInventory playerInventory;
    private IInventory horseInventory;
    private EntityHorse horseEntity;
    private float mousePosx;
    private float mousePosY;

    public GuiScreenHorseInventory(IInventory par0, IInventory par1, EntityHorse par2) {
        super(new ContainerHorseInventory(par0, par1, par2, Minecraft.getMinecraft().thePlayer));
        this.playerInventory = par0;
        this.horseInventory = par1;
        this.horseEntity = par2;
        this.allowUserInput = false;
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        this.fontRendererObj.drawString(this.horseInventory.getDisplayName().getUnformattedText(), 8.0F, 6.0F, 4210752);
        this.fontRendererObj
            .drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8.0F, this.ySize - 96 + 2, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(horseGuiTextures);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
        if (this.horseEntity.isChested()) {
            this.drawTexturedModalRect(var4 + 79, var5 + 17, 0, this.ySize, 90, 54);
        }

        if (this.horseEntity.canWearArmor()) {
            this.drawTexturedModalRect(var4 + 7, var5 + 35, 0, this.ySize + 54, 18, 18);
        }

        GuiInventory.drawEntityOnScreen(
            var4 + 51, var5 + 60, 17, var4 + 51 - this.mousePosx, var5 + 75 - 50 - this.mousePosY, this.horseEntity
        );
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.mousePosx = par0;
        this.mousePosY = par1;
        super.drawScreen(par0, par1, par2);
    }
}
