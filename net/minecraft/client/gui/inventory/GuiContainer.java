package net.minecraft.client.gui.inventory;

import dev.tenacity.module.impl.player.ChestStealer;
import dev.tenacity.module.impl.movement.InventoryMove;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjglx.input.Keyboard;

public abstract class GuiContainer extends GuiScreen {
    protected static final ResourceLocation inventoryBackground = new ResourceLocation(
        "textures/gui/container/inventory.png"
    );
    protected int xSize = 176;
    protected int ySize = 166;
    public Container inventorySlots;
    protected int guiLeft;
    protected int guiTop;
    private Slot theSlot;
    private Slot clickedSlot;
    private boolean isRightMouseClick;
    private ItemStack draggedStack;
    private int touchUpX;
    private int touchUpY;
    private Slot returningStackDestSlot;
    private long returningStackTime;
    private ItemStack returningStack;
    private Slot currentDragTargetSlot;
    private long dragItemDropDelay;
    protected final Set<Slot> dragSplittingSlots = Sets.newHashSet();
    protected boolean dragSplitting;
    private int dragSplittingLimit;
    private int dragSplittingButton;
    private boolean ignoreMouseUp;
    private int dragSplittingRemnant;
    private long lastClickTime;
    private Slot lastClickSlot;
    private int lastClickButton;
    private boolean doubleClick;
    private ItemStack shiftClickedSlot;

    public GuiContainer(Container par0) {
        this.inventorySlots = par0;
        this.ignoreMouseUp = true;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.mc2.thePlayer.openContainer = this.inventorySlots;
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        if (ChestStealer.canSteal()) {
            if (ChestStealer.silent.isEnabled()) {
                ChestStealer.stealing = true;
                InventoryMove.updateStates();
                mc.inGameHasFocus = true;
                mc.mouseHelper.grabMouseCursor();
                mc.currentScreen = null;
                return;
            }

            if (ChestStealer.freeLook.isEnabled()) {
                mc.inGameHasFocus = true;
                mc.mouseHelper.grabMouseCursor();
            }
        }

        this.drawDefaultBackground();
        int var4 = this.guiLeft;
        int var5 = this.guiTop;
        this.drawGuiContainerBackgroundLayer(par2, par0, par1);
        GlStateManager.disableRescaleNormal();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableLighting();
        GlStateManager.disableDepth();
        super.drawScreen(par0, par1, par2);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.pushMatrix();
        GlStateManager.translate(var4, var5, 0.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableRescaleNormal();
        this.theSlot = null;
        short var6 = 240;
        short var7 = 240;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var6 / 1.0F, var7 / 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

        for (int var8 = 0; var8 < this.inventorySlots.inventorySlots.size(); var8++) {
            Slot var9 = this.inventorySlots.inventorySlots.get(var8);
            this.drawSlot(var9);
            if (this.isMouseOverSlot(var9, par0, par1) && var9.canBeHovered()) {
                this.theSlot = var9;
                GlStateManager.disableLighting();
                GlStateManager.disableDepth();
                int var10 = var9.xDisplayPosition;
                int var11 = var9.yDisplayPosition;
                GlStateManager.colorMask(true, true, true, false);
                drawGradientRect(var10, var11, var10 + 16, var11 + 16, -2130706433, -2130706433);
                GlStateManager.colorMask(true, true, true, true);
                GlStateManager.enableLighting();
                GlStateManager.enableDepth();
            }
        }

        RenderHelper.disableStandardItemLighting();
        this.drawGuiContainerForegroundLayer(par0, par1);
        RenderHelper.enableGUIStandardItemLighting();
        InventoryPlayer var15 = this.mc2.thePlayer.inventory;
        ItemStack var16 = this.draggedStack == null ? var15.getItemStack() : this.draggedStack;
        if (var16 != null) {
            byte var17 = 8;
            int var20 = this.draggedStack == null ? 8 : 16;
            String var12 = null;
            if (this.draggedStack != null && this.isRightMouseClick) {
                var16 = var16.copy();
                var16.stackSize = MathHelper.ceiling_float_int(var16.stackSize / 2.0F);
            } else if (this.dragSplitting && this.dragSplittingSlots.size() > 1) {
                var16 = var16.copy();
                var16.stackSize = this.dragSplittingRemnant;
                if (var16.stackSize == 0) {
                    var12 = "" + EnumChatFormatting.YELLOW + "0";
                }
            }

            this.drawItemStack(var16, par0 - var4 - var17, par1 - var5 - var20, var12);
        }

        if (this.returningStack != null) {
            float var18 = (float)(Minecraft.getSystemTime() - this.returningStackTime) / 100.0F;
            if (var18 >= 1.0F) {
                var18 = 1.0F;
                this.returningStack = null;
            }

            int var21 = this.returningStackDestSlot.xDisplayPosition - this.touchUpX;
            int var22 = this.returningStackDestSlot.yDisplayPosition - this.touchUpY;
            int var13 = this.touchUpX + (int)(var21 * var18);
            int var14 = this.touchUpY + (int)(var22 * var18);
            this.drawItemStack(this.returningStack, var13, var14, (String)null);
        }

        GlStateManager.popMatrix();
        if (var15.getItemStack() == null && this.theSlot != null && this.theSlot.getHasStack()) {
            ItemStack var19 = this.theSlot.getStack();
            this.renderToolTip(var19, par0, par1);
        }

        GlStateManager.enableLighting();
        GlStateManager.enableDepth();
        RenderHelper.enableStandardItemLighting();
    }

    private void drawItemStack(ItemStack par0, int par1, int par2, String par3) {
        GlStateManager.translate(0.0F, 0.0F, 32.0F);
        zLevel = 200.0F;
        this.itemRender.zLevel = 200.0F;
        this.itemRender.renderItemAndEffectIntoGUI(par0, par1, par2);
        this.itemRender
            .renderItemOverlayIntoGUI(
                this.fontRendererObj, par0, par1, par2 - (this.draggedStack == null ? 0 : 8), par3
            );
        zLevel = 0.0F;
        this.itemRender.zLevel = 0.0F;
    }

    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
    }

    protected abstract void drawGuiContainerBackgroundLayer(float par0, int par1, int par2);

    private void drawSlot(Slot par0) {
        int var2 = par0.xDisplayPosition;
        int var3 = par0.yDisplayPosition;
        ItemStack var4 = par0.getStack();
        boolean var5 = false;
        boolean var6 = par0 == this.clickedSlot && this.draggedStack != null && !this.isRightMouseClick;
        ItemStack var7 = this.mc2.thePlayer.inventory.getItemStack();
        String var8 = null;
        if (par0 == this.clickedSlot && this.draggedStack != null && this.isRightMouseClick && var4 != null) {
            var4 = var4.copy();
            var4.stackSize /= 2;
        } else if (this.dragSplitting && this.dragSplittingSlots.contains(par0) && var7 != null) {
            if (this.dragSplittingSlots.size() == 1) {
                return;
            }

            if (Container.canAddItemToSlot(par0, var7, true) && this.inventorySlots.canDragIntoSlot(par0)) {
                var4 = var7.copy();
                var5 = true;
                Container.computeStackSize(
                    this.dragSplittingSlots,
                    this.dragSplittingLimit,
                    var4,
                    par0.getStack() == null ? 0 : par0.getStack().stackSize
                );
                if (var4.stackSize > var4.getMaxStackSize()) {
                    var8 = EnumChatFormatting.YELLOW + "" + var4.getMaxStackSize();
                    var4.stackSize = var4.getMaxStackSize();
                }

                if (var4.stackSize > par0.getItemStackLimit(var4)) {
                    var8 = EnumChatFormatting.YELLOW + "" + par0.getItemStackLimit(var4);
                    var4.stackSize = par0.getItemStackLimit(var4);
                }
            } else {
                this.dragSplittingSlots.remove(par0);
                this.updateDragSplitting();
            }
        }

        zLevel = 100.0F;
        this.itemRender.zLevel = 100.0F;
        if (var4 == null) {
            String var9 = par0.getSlotTexture();
            if (var9 != null) {
                TextureAtlasSprite var10 = this.mc2.getTextureMapBlocks().getAtlasSprite(var9);
                GlStateManager.disableLighting();
                this.mc2.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
                this.drawTexturedModalRect(var2, var3, var10, 16, 16);
                GlStateManager.enableLighting();
                var6 = true;
            }
        }

        if (!var6) {
            if (var5) {
                drawRect(var2, var3, var2 + 16, var3 + 16, -2130706433);
            }

            GlStateManager.enableDepth();
            this.itemRender.renderItemAndEffectIntoGUI(var4, var2, var3);
            this.itemRender.renderItemOverlayIntoGUI(this.fontRendererObj, var4, var2, var3, var8);
        }

        this.itemRender.zLevel = 0.0F;
        zLevel = 0.0F;
    }

    private void updateDragSplitting() {
        ItemStack var1 = this.mc2.thePlayer.inventory.getItemStack();
        if (var1 != null && this.dragSplitting) {
            this.dragSplittingRemnant = var1.stackSize;

            for (Slot var3 : this.dragSplittingSlots) {
                ItemStack var4 = var1.copy();
                int var5 = var3.getStack() == null ? 0 : var3.getStack().stackSize;
                Container.computeStackSize(this.dragSplittingSlots, this.dragSplittingLimit, var4, var5);
                if (var4.stackSize > var4.getMaxStackSize()) {
                    var4.stackSize = var4.getMaxStackSize();
                }

                if (var4.stackSize > var3.getItemStackLimit(var4)) {
                    var4.stackSize = var3.getItemStackLimit(var4);
                }

                this.dragSplittingRemnant = this.dragSplittingRemnant - (var4.stackSize - var5);
            }
        }
    }

    private Slot getSlotAtPosition(int par0, int par1) {
        for (int var3 = 0; var3 < this.inventorySlots.inventorySlots.size(); var3++) {
            Slot var4 = this.inventorySlots.inventorySlots.get(var3);
            if (this.isMouseOverSlot(var4, par0, par1)) {
                return var4;
            }
        }

        return null;
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (par2 - 100 == Minecraft.getMinecraft().gameSettings.keyBindInventory.getKeyCode()) {
            Minecraft.getMinecraft().thePlayer.closeScreen();
        } else {
            super.mouseClicked(par0, par1, par2);
            boolean var4 = par2 == this.mc2.gameSettings.keyBindPickBlock.getKeyCode() + 100;
            Slot var5 = this.getSlotAtPosition(par0, par1);
            long var6 = Minecraft.getSystemTime();
            this.doubleClick = this.lastClickSlot == var5
                && var6 - this.lastClickTime < 250L
                && this.lastClickButton == par2;
            this.ignoreMouseUp = false;
            if (par2 == 0 || par2 == 1 || var4) {
                int var8 = this.guiLeft;
                int var9 = this.guiTop;
                boolean var10 = par0 < var8 || par1 < var9 || par0 >= var8 + this.xSize || par1 >= var9 + this.ySize;
                int var11 = -1;
                if (var5 != null) {
                    var11 = var5.slotNumber;
                }

                if (var10) {
                    var11 = -999;
                }

                if (this.mc2.gameSettings.touchscreen && var10 && this.mc2.thePlayer.inventory.getItemStack() == null) {
                    this.mc2.displayGuiScreen((GuiScreen)null);
                    return;
                }

                if (var11 != -1) {
                    if (this.mc2.gameSettings.touchscreen) {
                        if (var5 != null && var5.getHasStack()) {
                            this.clickedSlot = var5;
                            this.draggedStack = null;
                            this.isRightMouseClick = par2 == 1;
                        } else {
                            this.clickedSlot = null;
                        }
                    } else if (!this.dragSplitting) {
                        if (this.mc2.thePlayer.inventory.getItemStack() == null) {
                            if (par2 == this.mc2.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                                this.handleMouseClick(var5, var11, par2, 3);
                            } else {
                                boolean var12 = var11 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                                byte var13 = 0;
                                if (var12) {
                                    this.shiftClickedSlot = var5 != null && var5.getHasStack() ? var5.getStack() : null;
                                    var13 = 1;
                                } else if (var11 == -999) {
                                    var13 = 4;
                                }

                                this.handleMouseClick(var5, var11, par2, var13);
                            }

                            this.ignoreMouseUp = true;
                        } else {
                            this.dragSplitting = true;
                            this.dragSplittingButton = par2;
                            this.dragSplittingSlots.clear();
                            if (par2 == 0) {
                                this.dragSplittingLimit = 0;
                            } else if (par2 == 1) {
                                this.dragSplittingLimit = 1;
                            } else if (par2 == this.mc2.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                                this.dragSplittingLimit = 2;
                            }
                        }
                    }
                }
            }

            this.lastClickSlot = var5;
            this.lastClickTime = var6;
            this.lastClickButton = par2;
        }
    }

    @Override
    protected void mouseClickMove(int par0, int par1, int par2, long par3) {
        Slot var6 = this.getSlotAtPosition(par0, par1);
        ItemStack var7 = this.mc2.thePlayer.inventory.getItemStack();
        if (this.clickedSlot != null && this.mc2.gameSettings.touchscreen) {
            if (par2 == 0 || par2 == 1) {
                if (this.draggedStack == null) {
                    if (var6 != this.clickedSlot && this.clickedSlot.getStack() != null) {
                        this.draggedStack = this.clickedSlot.getStack().copy();
                    }
                } else if (this.draggedStack.stackSize > 1
                    && var6 != null
                    && Container.canAddItemToSlot(var6, this.draggedStack, false)) {
                    long var8 = Minecraft.getSystemTime();
                    if (this.currentDragTargetSlot == var6) {
                        if (var8 - this.dragItemDropDelay > 500L) {
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, 0, 0);
                            this.handleMouseClick(var6, var6.slotNumber, 1, 0);
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, 0, 0);
                            this.dragItemDropDelay = var8 + 750L;
                            this.draggedStack.stackSize--;
                        }
                    } else {
                        this.currentDragTargetSlot = var6;
                        this.dragItemDropDelay = var8;
                    }
                }
            }
        } else if (this.dragSplitting
            && var6 != null
            && var7 != null
            && var7.stackSize > this.dragSplittingSlots.size()
            && Container.canAddItemToSlot(var6, var7, true)
            && var6.isItemValid(var7)
            && this.inventorySlots.canDragIntoSlot(var6)) {
            this.dragSplittingSlots.add(var6);
            this.updateDragSplitting();
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        Slot var4 = this.getSlotAtPosition(par0, par1);
        int var5 = this.guiLeft;
        int var6 = this.guiTop;
        boolean var7 = par0 < var5 || par1 < var6 || par0 >= var5 + this.xSize || par1 >= var6 + this.ySize;
        int var8 = -1;
        if (var4 != null) {
            var8 = var4.slotNumber;
        }

        if (var7) {
            var8 = -999;
        }

        if (this.doubleClick && var4 != null && par2 == 0 && this.inventorySlots.canMergeSlot((ItemStack)null, var4)) {
            if (isShiftKeyDown()) {
                if (var4 != null && var4.inventory != null && this.shiftClickedSlot != null) {
                    for (Slot var14 : this.inventorySlots.inventorySlots) {
                        if (var14 != null
                            && var14.canTakeStack(this.mc2.thePlayer)
                            && var14.getHasStack()
                            && var14.inventory == var4.inventory
                            && Container.canAddItemToSlot(var14, this.shiftClickedSlot, true)) {
                            this.handleMouseClick(var14, var14.slotNumber, par2, 1);
                        }
                    }
                }
            } else {
                this.handleMouseClick(var4, var8, par2, 6);
            }

            this.doubleClick = false;
            this.lastClickTime = 0L;
        } else {
            if (this.dragSplitting && this.dragSplittingButton != par2) {
                this.dragSplitting = false;
                this.dragSplittingSlots.clear();
                this.ignoreMouseUp = true;
                return;
            }

            if (this.ignoreMouseUp) {
                this.ignoreMouseUp = false;
                return;
            }

            if (this.clickedSlot != null && this.mc2.gameSettings.touchscreen) {
                if (par2 == 0 || par2 == 1) {
                    if (this.draggedStack == null && var4 != this.clickedSlot) {
                        this.draggedStack = this.clickedSlot.getStack();
                    }

                    boolean var12 = Container.canAddItemToSlot(var4, this.draggedStack, false);
                    if (var8 != -1 && this.draggedStack != null && var12) {
                        this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, par2, 0);
                        this.handleMouseClick(var4, var8, 0, 0);
                        if (this.mc2.thePlayer.inventory.getItemStack() != null) {
                            this.handleMouseClick(this.clickedSlot, this.clickedSlot.slotNumber, par2, 0);
                            this.touchUpX = par0 - var5;
                            this.touchUpY = par1 - var6;
                            this.returningStackDestSlot = this.clickedSlot;
                            this.returningStack = this.draggedStack;
                            this.returningStackTime = Minecraft.getSystemTime();
                        } else {
                            this.returningStack = null;
                        }
                    } else if (this.draggedStack != null) {
                        this.touchUpX = par0 - var5;
                        this.touchUpY = par1 - var6;
                        this.returningStackDestSlot = this.clickedSlot;
                        this.returningStack = this.draggedStack;
                        this.returningStackTime = Minecraft.getSystemTime();
                    }

                    this.draggedStack = null;
                    this.clickedSlot = null;
                }
            } else if (this.dragSplitting && !this.dragSplittingSlots.isEmpty()) {
                this.handleMouseClick((Slot)null, -999, Container.func_94534_d(0, this.dragSplittingLimit), 5);

                for (Slot var10 : this.dragSplittingSlots) {
                    this.handleMouseClick(
                        var10, var10.slotNumber, Container.func_94534_d(1, this.dragSplittingLimit), 5
                    );
                }

                this.handleMouseClick((Slot)null, -999, Container.func_94534_d(2, this.dragSplittingLimit), 5);
            } else if (this.mc2.thePlayer.inventory.getItemStack() != null) {
                if (par2 == this.mc2.gameSettings.keyBindPickBlock.getKeyCode() + 100) {
                    this.handleMouseClick(var4, var8, par2, 3);
                } else {
                    boolean var9 = var8 != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                    if (var9) {
                        this.shiftClickedSlot = var4 != null && var4.getHasStack() ? var4.getStack() : null;
                    }

                    this.handleMouseClick(var4, var8, par2, var9 ? 1 : 0);
                }
            }
        }

        if (this.mc2.thePlayer.inventory.getItemStack() == null) {
            this.lastClickTime = 0L;
        }

        this.dragSplitting = false;
    }

    private boolean isMouseOverSlot(Slot par0, int par1, int par2) {
        return this.isPointInRegion(par0.xDisplayPosition, par0.yDisplayPosition, 16, 16, par1, par2);
    }

    protected boolean isPointInRegion(int par0, int par1, int par2, int par3, int par4, int par5) {
        int var7 = this.guiLeft;
        int var8 = this.guiTop;
        par4 -= var7;
        par5 -= var8;
        return par4 >= par0 - 1 && par4 < par0 + par2 + 1 && par5 >= par1 - 1 && par5 < par1 + par3 + 1;
    }

    protected void handleMouseClick(Slot par0, int par1, int par2, int par3) {
        if (par0 != null) {
            par1 = par0.slotNumber;
        }

        this.mc2.playerController.windowClick(this.inventorySlots.windowId, par1, par2, par3, this.mc2.thePlayer);
    }

    public Slot getHoveredSlot() {
        return this.theSlot;
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (par1 == 1 || par1 == this.mc2.gameSettings.keyBindInventory.getKeyCode()) {
            this.mc2.thePlayer.closeScreen();
        }

        this.checkHotbarKeys(par1);
        if (this.theSlot != null && this.theSlot.getHasStack()) {
            if (par1 == this.mc2.gameSettings.keyBindPickBlock.getKeyCode()) {
                this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, 0, 3);
            } else if (par1 == this.mc2.gameSettings.keyBindDrop.getKeyCode()) {
                this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, isCtrlKeyDown() ? 1 : 0, 4);
            }
        }
    }

    protected boolean checkHotbarKeys(int par0) {
        if (this.mc2.thePlayer.inventory.getItemStack() == null && this.theSlot != null) {
            for (int var2 = 0; var2 < 9; var2++) {
                if (par0 == this.mc2.gameSettings.keyBindsHotbar[var2].getKeyCode()) {
                    this.handleMouseClick(this.theSlot, this.theSlot.slotNumber, var2, 2);
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    public void onGuiClosed() {
        if (this.mc2.thePlayer != null) {
            this.inventorySlots.onContainerClosed(this.mc2.thePlayer);
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        if (!this.mc2.thePlayer.isEntityAlive() || this.mc2.thePlayer.isDead) {
            this.mc2.thePlayer.closeScreen();
        }
    }
}
