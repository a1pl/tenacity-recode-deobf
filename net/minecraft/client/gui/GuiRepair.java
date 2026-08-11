package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjglx.input.Keyboard;

public class GuiRepair extends GuiContainer implements ICrafting {
    private static final ResourceLocation anvilResource = new ResourceLocation("textures/gui/container/anvil.png");
    private ContainerRepair anvil;
    private GuiTextField nameField;
    private InventoryPlayer playerInventory;

    public GuiRepair(InventoryPlayer par0, World par1) {
        super(new ContainerRepair(par0, par1, Minecraft.getMinecraft().thePlayer));
        this.playerInventory = par0;
        this.anvil = (ContainerRepair)this.inventorySlots;
    }

    @Override
    public void initGui() {
        super.initGui();
        Keyboard.enableRepeatEvents(true);
        int var1 = (this.width - this.xSize) / 2;
        int var2 = (this.height - this.ySize) / 2;
        this.nameField = new GuiTextField(0, this.fontRendererObj, var1 + 62, var2 + 24, 103, 12);
        this.nameField.setTextColor(-1);
        this.nameField.setDisabledTextColour(-1);
        this.nameField.setEnableBackgroundDrawing(false);
        this.nameField.setMaxStringLength(30);
        this.inventorySlots.removeCraftingFromCrafters(this);
        this.inventorySlots.onCraftGuiOpened(this);
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        Keyboard.enableRepeatEvents(false);
        this.inventorySlots.removeCraftingFromCrafters(this);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        GlStateManager.disableLighting();
        GlStateManager.disableBlend();
        this.fontRendererObj.drawString(I18n.format("container.repair"), 60.0F, 6.0F, 4210752);
        if (this.anvil.maximumCost > 0) {
            int var3 = 8453920;
            boolean var4 = true;
            String var5 = I18n.format("container.repair.cost", this.anvil.maximumCost);
            if (this.anvil.maximumCost >= 40 && !this.mc2.thePlayer.capabilities.isCreativeMode) {
                var5 = I18n.format("container.repair.expensive");
                var3 = 16736352;
            } else if (!this.anvil.getSlot(2).getHasStack()) {
                var4 = false;
            } else if (!this.anvil.getSlot(2).canTakeStack(this.playerInventory.player)) {
                var3 = 16736352;
            }

            if (var4) {
                int var6 = 0xFF000000 | (var3 & 16579836) >> 2 | var3 & 0xFF000000;
                int var7 = (int)(this.xSize - 8 - this.fontRendererObj.getStringWidth(var5));
                byte var8 = 67;
                if (this.fontRendererObj.getUnicodeFlag()) {
                    drawRect(var7 - 3, var8 - 2, this.xSize - 7, var8 + 10, -16777216);
                    drawRect(var7 - 2, var8 - 1, this.xSize - 8, var8 + 9, -12895429);
                } else {
                    this.fontRendererObj.drawString(var5, var7, var8 + 1, var6);
                    this.fontRendererObj.drawString(var5, var7 + 1, var8, var6);
                    this.fontRendererObj.drawString(var5, var7 + 1, var8 + 1, var6);
                }

                this.fontRendererObj.drawString(var5, var7, var8, var3);
            }
        }

        GlStateManager.enableLighting();
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (this.nameField.textboxKeyTyped(par0, par1)) {
            this.renameItem();
        } else {
            super.keyTyped(par0, par1);
        }
    }

    private void renameItem() {
        String var1 = this.nameField.getText();
        Slot var2 = this.anvil.getSlot(0);
        if (var2 != null
            && var2.getHasStack()
            && !var2.getStack().hasDisplayName()
            && var1.equals(var2.getStack().getDisplayName())) {
            var1 = "";
        }

        this.anvil.updateItemName(var1);
        this.mc2
            .thePlayer
            .sendQueue
            .addToSendQueue(
                new C17PacketCustomPayload("MC|ItemName", new PacketBuffer(Unpooled.buffer()).writeString(var1))
            );
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.nameField.mouseClicked(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        super.drawScreen(par0, par1, par2);
        GlStateManager.disableLighting();
        GlStateManager.disableBlend();
        this.nameField.drawTextBox();
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(anvilResource);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
        this.drawTexturedModalRect(
            var4 + 59, var5 + 20, 0, this.ySize + (this.anvil.getSlot(0).getHasStack() ? 0 : 16), 110, 16
        );
        if ((this.anvil.getSlot(0).getHasStack() || this.anvil.getSlot(1).getHasStack())
            && !this.anvil.getSlot(2).getHasStack()) {
            this.drawTexturedModalRect(var4 + 99, var5 + 45, this.xSize, 0, 28, 21);
        }
    }

    @Override
    public void updateCraftingInventory(Container par0, List<ItemStack> par1) {
        this.sendSlotContents(par0, 0, par0.getSlot(0).getStack());
    }

    @Override
    public void sendSlotContents(Container par0, int par1, ItemStack par2) {
        if (par1 == 0) {
            this.nameField.setText(par2 == null ? "" : par2.getDisplayName());
            this.nameField.setEnabled(par2 != null);
            if (par2 != null) {
                this.renameItem();
            }
        }
    }

    @Override
    public void sendProgressBarUpdate(Container par0, int par1, int par2) {
    }

    @Override
    public void sendAllWindowProperties(Container par0, IInventory par1) {
    }
}
