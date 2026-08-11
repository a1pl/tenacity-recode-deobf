package net.minecraft.client.gui.inventory;

import dev.tenacity.utils.render.GLUtil;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjglx.input.Keyboard;
import org.lwjglx.input.Mouse;

public class GuiContainerCreative extends InventoryEffectRenderer {
    private static final ResourceLocation creativeInventoryTabs = new ResourceLocation(
        "textures/gui/container/creative_inventory/tabs.png"
    );
    private static InventoryBasic field_147060_v = new InventoryBasic("tmp", true, 45);
    private static int selectedTabIndex = CreativeTabs.tabBlock.getTabIndex();
    private float currentScroll;
    private boolean isScrolling;
    private boolean wasClicking;
    private GuiTextField searchField;
    private List<Slot> field_147063_B;
    private Slot field_147064_C;
    private boolean field_147057_D;
    private CreativeCrafting field_147059_E;

    public GuiContainerCreative(EntityPlayer par0) {
        super(new GuiContainerCreative.ContainerCreative(par0));
        par0.openContainer = this.inventorySlots;
        this.allowUserInput = true;
        this.ySize = 136;
        this.xSize = 195;
    }

    @Override
    public void updateScreen() {
        if (!this.mc2.playerController.isInCreativeMode()) {
            this.mc2.displayGuiScreen(new GuiInventory(this.mc2.thePlayer));
        }

        this.updateActivePotionEffects();
    }

    @Override
    protected void handleMouseClick(Slot par0, int par1, int par2, int par3) {
        this.field_147057_D = true;
        boolean var5 = par3 == 1;
        par3 = par1 == -999 && par3 == 0 ? 4 : par3;
        if (par0 == null && selectedTabIndex != CreativeTabs.tabInventory.getTabIndex() && par3 != 5) {
            InventoryPlayer var15 = this.mc2.thePlayer.inventory;
            if (var15.getItemStack() != null) {
                if (par2 == 0) {
                    this.mc2.thePlayer.dropPlayerItemWithRandomChoice(var15.getItemStack(), true);
                    this.mc2.playerController.sendPacketDropItem(var15.getItemStack());
                    var15.setItemStack((ItemStack)null);
                }

                if (par2 == 1) {
                    ItemStack var17 = var15.getItemStack().splitStack(1);
                    this.mc2.thePlayer.dropPlayerItemWithRandomChoice(var17, true);
                    this.mc2.playerController.sendPacketDropItem(var17);
                    if (var15.getItemStack().stackSize == 0) {
                        var15.setItemStack((ItemStack)null);
                    }
                }
            }
        } else if (par0 == this.field_147064_C && var5) {
            for (int var14 = 0; var14 < this.mc2.thePlayer.inventoryContainer.getInventory().size(); var14++) {
                this.mc2.playerController.sendSlotPacket((ItemStack)null, var14);
            }
        } else if (selectedTabIndex == CreativeTabs.tabInventory.getTabIndex()) {
            if (par0 == this.field_147064_C) {
                this.mc2.thePlayer.inventory.setItemStack((ItemStack)null);
            } else if (par3 == 4 && par0 != null && par0.getHasStack()) {
                ItemStack var6 = par0.decrStackSize(par2 == 0 ? 1 : par0.getStack().getMaxStackSize());
                this.mc2.thePlayer.dropPlayerItemWithRandomChoice(var6, true);
                this.mc2.playerController.sendPacketDropItem(var6);
            } else if (par3 == 4 && this.mc2.thePlayer.inventory.getItemStack() != null) {
                this.mc2.thePlayer.dropPlayerItemWithRandomChoice(this.mc2.thePlayer.inventory.getItemStack(), true);
                this.mc2.playerController.sendPacketDropItem(this.mc2.thePlayer.inventory.getItemStack());
                this.mc2.thePlayer.inventory.setItemStack((ItemStack)null);
            } else {
                this.mc2
                    .thePlayer
                    .inventoryContainer
                    .slotClick(
                        par0 == null ? par1 : ((GuiContainerCreative.CreativeSlot)par0).slot.slotNumber,
                        par2,
                        par3,
                        this.mc2.thePlayer
                    );
                this.mc2.thePlayer.inventoryContainer.detectAndSendChanges();
            }
        } else if (par3 != 5 && par0.inventory == field_147060_v) {
            InventoryPlayer var13 = this.mc2.thePlayer.inventory;
            ItemStack var7 = var13.getItemStack();
            ItemStack var8 = par0.getStack();
            if (par3 == 2) {
                if (var8 != null && par2 >= 0 && par2 < 9) {
                    ItemStack var19 = var8.copy();
                    var19.stackSize = var19.getMaxStackSize();
                    this.mc2.thePlayer.inventory.setInventorySlotContents(par2, var19);
                    this.mc2.thePlayer.inventoryContainer.detectAndSendChanges();
                }

                return;
            }

            if (par3 == 3) {
                if (var13.getItemStack() == null && par0.getHasStack()) {
                    ItemStack var18 = par0.getStack().copy();
                    var18.stackSize = var18.getMaxStackSize();
                    var13.setItemStack(var18);
                }

                return;
            }

            if (par3 == 4) {
                if (var8 != null) {
                    ItemStack var9 = var8.copy();
                    var9.stackSize = par2 == 0 ? 1 : var9.getMaxStackSize();
                    this.mc2.thePlayer.dropPlayerItemWithRandomChoice(var9, true);
                    this.mc2.playerController.sendPacketDropItem(var9);
                }

                return;
            }

            if (var7 != null && var7.isItemEqual(var8)) {
                if (par2 == 0) {
                    if (var5) {
                        var7.stackSize = var7.getMaxStackSize();
                    } else if (var7.stackSize < var7.getMaxStackSize()) {
                        var7.stackSize++;
                    }
                } else if (var7.stackSize <= 1) {
                    var13.setItemStack((ItemStack)null);
                } else {
                    var7.stackSize--;
                }
            } else if (var8 != null && var7 == null) {
                var13.setItemStack(ItemStack.copyItemStack(var8));
                var7 = var13.getItemStack();
                if (var5) {
                    var7.stackSize = var7.getMaxStackSize();
                }
            } else {
                var13.setItemStack((ItemStack)null);
            }
        } else {
            this.inventorySlots.slotClick(par0 == null ? par1 : par0.slotNumber, par2, par3, this.mc2.thePlayer);
            if (Container.getDragEvent(par2) == 2) {
                for (int var11 = 0; var11 < 9; var11++) {
                    this.mc2
                        .playerController
                        .sendSlotPacket(this.inventorySlots.getSlot(45 + var11).getStack(), 36 + var11);
                }
            } else if (par0 != null) {
                ItemStack var12 = this.inventorySlots.getSlot(par0.slotNumber).getStack();
                this.mc2
                    .playerController
                    .sendSlotPacket(var12, par0.slotNumber - this.inventorySlots.inventorySlots.size() + 9 + 36);
            }
        }
    }

    @Override
    protected void updateActivePotionEffects() {
        int var1 = this.guiLeft;
        super.updateActivePotionEffects();
        if (this.searchField != null && this.guiLeft != var1) {
            this.searchField.xPosition = this.guiLeft + 82;
        }
    }

    @Override
    public void initGui() {
        if (this.mc2.playerController.isInCreativeMode()) {
            super.initGui();
            this.buttonList.clear();
            Keyboard.enableRepeatEvents(true);
            this.searchField = new GuiTextField(
                0, this.fontRendererObj, this.guiLeft + 82, this.guiTop + 6, 89, this.fontRendererObj.FONT_HEIGHT
            );
            this.searchField.setMaxStringLength(15);
            this.searchField.setEnableBackgroundDrawing(false);
            this.searchField.setVisible(false);
            this.searchField.setTextColor(16777215);
            int var1 = selectedTabIndex;
            selectedTabIndex = -1;
            this.setCurrentCreativeTab(CreativeTabs.creativeTabArray[var1]);
            this.field_147059_E = new CreativeCrafting(this.mc2);
            this.mc2.thePlayer.inventoryContainer.onCraftGuiOpened(this.field_147059_E);
        } else {
            this.mc2.displayGuiScreen(new GuiInventory(this.mc2.thePlayer));
        }
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        if (this.mc2.thePlayer != null && this.mc2.thePlayer.inventory != null) {
            this.mc2.thePlayer.inventoryContainer.removeCraftingFromCrafters(this.field_147059_E);
        }

        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (selectedTabIndex != CreativeTabs.tabAllSearch.getTabIndex()) {
            if (GameSettings.isKeyDown(this.mc2.gameSettings.keyBindChat)) {
                this.setCurrentCreativeTab(CreativeTabs.tabAllSearch);
            } else {
                super.keyTyped(par0, par1);
            }
        } else {
            if (this.field_147057_D) {
                this.field_147057_D = false;
                this.searchField.setText("");
            }

            if (!this.checkHotbarKeys(par1)) {
                if (this.searchField.textboxKeyTyped(par0, par1)) {
                    this.updateCreativeSearch();
                } else {
                    super.keyTyped(par0, par1);
                }
            }
        }
    }

    private void updateCreativeSearch() {
        GuiContainerCreative.ContainerCreative var1 = (GuiContainerCreative.ContainerCreative)this.inventorySlots;
        var1.itemList.clear();

        for (Item var3 : Item.itemRegistry) {
            if (var3 != null && var3.getCreativeTab() != null) {
                var3.getSubItems(var3, (CreativeTabs)null, var1.itemList);
            }
        }

        for (Enchantment var5 : Enchantment.enchantmentsBookList) {
            if (var5 != null && var5.type != null) {
                Items.enchanted_book.getAll(var5, var1.itemList);
            }
        }

        Iterator var9 = var1.itemList.iterator();
        String var11 = this.searchField.getText().toLowerCase();

        while (var9.hasNext()) {
            ItemStack var12 = (ItemStack)var9.next();
            boolean var13 = false;

            for (String var7 : var12.getTooltip(this.mc2.thePlayer, this.mc2.gameSettings.advancedItemTooltips)) {
                if (EnumChatFormatting.getTextWithoutFormattingCodes(var7).toLowerCase().contains(var11)) {
                    var13 = true;
                    break;
                }
            }

            if (!var13) {
                var9.remove();
            }
        }

        this.currentScroll = 0.0F;
        var1.scrollTo(0.0F);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        CreativeTabs var3 = CreativeTabs.creativeTabArray[selectedTabIndex];
        if (var3.drawInForegroundOfTab()) {
            this.fontRendererObj.drawString(I18n.format(var3.getTranslatedTabLabel()), 8.0F, 6.0F, 4210752);
        }

        GlStateManager.enableBlend();
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (par2 == 0) {
            int var4 = par0 - this.guiLeft;
            int var5 = par1 - this.guiTop;

            for (CreativeTabs var9 : CreativeTabs.creativeTabArray) {
                if (this.func_147049_a(var9, var4, var5)) {
                    return;
                }
            }
        }

        super.mouseClicked(par0, par1, par2);
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        if (par2 == 0) {
            int var4 = par0 - this.guiLeft;
            int var5 = par1 - this.guiTop;

            for (CreativeTabs var9 : CreativeTabs.creativeTabArray) {
                if (this.func_147049_a(var9, var4, var5)) {
                    this.setCurrentCreativeTab(var9);
                    return;
                }
            }
        }

        super.mouseReleased(par0, par1, par2);
    }

    private boolean needsScrollBars() {
        return selectedTabIndex != CreativeTabs.tabInventory.getTabIndex()
            && CreativeTabs.creativeTabArray[selectedTabIndex].shouldHidePlayerInventory()
            && ((GuiContainerCreative.ContainerCreative)this.inventorySlots).func_148328_e();
    }

    private void setCurrentCreativeTab(CreativeTabs par0) {
        int var2 = selectedTabIndex;
        selectedTabIndex = par0.getTabIndex();
        GuiContainerCreative.ContainerCreative var3 = (GuiContainerCreative.ContainerCreative)this.inventorySlots;
        this.dragSplittingSlots.clear();
        var3.itemList.clear();
        par0.displayAllReleventItems(var3.itemList);
        if (par0 == CreativeTabs.tabInventory) {
            Container var4 = this.mc2.thePlayer.inventoryContainer;
            if (this.field_147063_B == null) {
                this.field_147063_B = var3.inventorySlots;
            }

            var3.inventorySlots = Lists.newArrayList();

            for (int var5 = 0; var5 < var4.inventorySlots.size(); var5++) {
                GuiContainerCreative.CreativeSlot var6 = new GuiContainerCreative.CreativeSlot(
                    var4.inventorySlots.get(var5), var5
                );
                var3.inventorySlots.add(var6);
                if (var5 >= 5 && var5 < 9) {
                    int var10 = var5 - 5;
                    int var11 = var10 / 2;
                    int var12 = var10 % 2;
                    var6.xDisplayPosition = 9 + var11 * 54;
                    var6.yDisplayPosition = 6 + var12 * 27;
                } else if (var5 < 5) {
                    var6.yDisplayPosition = -2000;
                    var6.xDisplayPosition = -2000;
                } else if (var5 < var4.inventorySlots.size()) {
                    int var7 = var5 - 9;
                    int var8 = var7 % 9;
                    int var9 = var7 / 9;
                    var6.xDisplayPosition = 9 + var8 * 18;
                    if (var5 >= 36) {
                        var6.yDisplayPosition = 112;
                    } else {
                        var6.yDisplayPosition = 54 + var9 * 18;
                    }
                }
            }

            this.field_147064_C = new Slot(field_147060_v, 0, 173, 112);
            var3.inventorySlots.add(this.field_147064_C);
        } else if (var2 == CreativeTabs.tabInventory.getTabIndex()) {
            var3.inventorySlots = this.field_147063_B;
            this.field_147063_B = null;
        }

        if (this.searchField != null) {
            if (par0 == CreativeTabs.tabAllSearch) {
                this.searchField.setVisible(true);
                this.searchField.setCanLoseFocus(false);
                this.searchField.setFocused(true);
                this.searchField.setText("");
                this.updateCreativeSearch();
            } else {
                this.searchField.setVisible(false);
                this.searchField.setCanLoseFocus(true);
                this.searchField.setFocused(false);
            }
        }

        this.currentScroll = 0.0F;
        var3.scrollTo(0.0F);
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int var1 = Mouse.getEventDWheel();
        if (var1 != 0 && this.needsScrollBars()) {
            int var2 = ((GuiContainerCreative.ContainerCreative)this.inventorySlots).itemList.size() / 9 - 5;
            if (var1 > 0) {
                var1 = 1;
            }

            if (var1 < 0) {
                var1 = -1;
            }

            this.currentScroll = (float)(this.currentScroll - (double)var1 / var2);
            this.currentScroll = MathHelper.clamp_float(this.currentScroll, 0.0F, 1.0F);
            ((GuiContainerCreative.ContainerCreative)this.inventorySlots).scrollTo(this.currentScroll);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        boolean var4 = Mouse.isButtonDown(0);
        int var5 = this.guiLeft;
        int var6 = this.guiTop;
        int var7 = var5 + 175;
        int var8 = var6 + 18;
        int var9 = var7 + 14;
        int var10 = var8 + 112;
        if (!this.wasClicking && var4 && par0 >= var7 && par1 >= var8 && par0 < var9 && par1 < var10) {
            this.isScrolling = this.needsScrollBars();
        }

        if (!var4) {
            this.isScrolling = false;
        }

        this.wasClicking = var4;
        if (this.isScrolling) {
            this.currentScroll = (par1 - var8 - 7.5F) / (var10 - var8 - 15.0F);
            this.currentScroll = MathHelper.clamp_float(this.currentScroll, 0.0F, 1.0F);
            ((GuiContainerCreative.ContainerCreative)this.inventorySlots).scrollTo(this.currentScroll);
        }

        super.drawScreen(par0, par1, par2);

        for (CreativeTabs var14 : CreativeTabs.creativeTabArray) {
            if (this.renderCreativeInventoryHoveringText(var14, par0, par1)) {
                break;
            }
        }

        if (this.field_147064_C != null
            && selectedTabIndex == CreativeTabs.tabInventory.getTabIndex()
            && this.isPointInRegion(
                this.field_147064_C.xDisplayPosition, this.field_147064_C.yDisplayPosition, 16, 16, par0, par1
            )) {
            this.drawCreativeTabHoveringText(I18n.format("inventory.binSlot"), par0, par1);
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableLighting();
    }

    @Override
    protected void renderToolTip(ItemStack par0, int par1, int par2) {
        if (selectedTabIndex == CreativeTabs.tabAllSearch.getTabIndex()) {
            List var4 = par0.getTooltip(this.mc2.thePlayer, this.mc2.gameSettings.advancedItemTooltips);
            CreativeTabs var5 = par0.getItem().getCreativeTab();
            if (var5 == null && par0.getItem() == Items.enchanted_book) {
                Map var6 = EnchantmentHelper.getEnchantments(par0);
                if (var6.size() == 1) {
                    Enchantment var7 = Enchantment.getEnchantmentById((Integer)var6.keySet().iterator().next());

                    for (CreativeTabs var11 : CreativeTabs.creativeTabArray) {
                        if (var11.hasRelevantEnchantmentType(var7.type)) {
                            var5 = var11;
                            break;
                        }
                    }
                }
            }

            if (var5 != null) {
                var4.add(
                    1,
                    "" + EnumChatFormatting.BOLD + EnumChatFormatting.BLUE + I18n.format(var5.getTranslatedTabLabel())
                );
            }

            for (int var12 = 0; var12 < var4.size(); var12++) {
                if (var12 == 0) {
                    var4.set(var12, par0.getRarity().rarityColor + (String)var4.get(var12));
                } else {
                    var4.set(var12, EnumChatFormatting.GRAY + (String)var4.get(var12));
                }
            }

            this.drawHoveringText(var4, par1, par2);
        } else {
            super.renderToolTip(par0, par1, par2);
        }

        GLUtil.startBlend();
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        RenderHelper.enableGUIStandardItemLighting();
        CreativeTabs var4 = CreativeTabs.creativeTabArray[selectedTabIndex];

        for (CreativeTabs var8 : CreativeTabs.creativeTabArray) {
            this.mc2.getTextureManager().bindTexture(creativeInventoryTabs);
            if (var8.getTabIndex() != selectedTabIndex) {
                this.func_147051_a(var8);
            }
        }

        this.mc2
            .getTextureManager()
            .bindTexture(
                new ResourceLocation("textures/gui/container/creative_inventory/tab_" + var4.getBackgroundImageName())
            );
        this.drawTexturedModalRect(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        this.searchField.drawTextBox();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        int var9 = this.guiLeft + 175;
        int var10 = this.guiTop + 18;
        int var11 = var10 + 112;
        this.mc2.getTextureManager().bindTexture(creativeInventoryTabs);
        if (var4.shouldHidePlayerInventory()) {
            this.drawTexturedModalRect(
                var9,
                var10 + (int)((var11 - var10 - 17) * this.currentScroll),
                232 + (this.needsScrollBars() ? 0 : 12),
                0,
                12,
                15
            );
        }

        this.func_147051_a(var4);
        if (var4 == CreativeTabs.tabInventory) {
            GuiInventory.drawEntityOnScreen(
                this.guiLeft + 43,
                this.guiTop + 45,
                20,
                this.guiLeft + 43 - par1,
                this.guiTop + 45 - 30 - par2,
                this.mc2.thePlayer
            );
        }
    }

    protected boolean func_147049_a(CreativeTabs par0, int par1, int par2) {
        int var4 = par0.getTabColumn();
        int var5 = 28 * var4;
        int var6 = 0;
        if (var4 == 5) {
            var5 = this.xSize - 28 + 2;
        } else if (var4 > 0) {
            var5 += var4;
        }

        if (par0.isTabInFirstRow()) {
            var6 -= 32;
        } else {
            var6 += this.ySize;
        }

        return par1 >= var5 && par1 <= var5 + 28 && par2 >= var6 && par2 <= var6 + 32;
    }

    protected boolean renderCreativeInventoryHoveringText(CreativeTabs par0, int par1, int par2) {
        int var4 = par0.getTabColumn();
        int var5 = 28 * var4;
        int var6 = 0;
        if (var4 == 5) {
            var5 = this.xSize - 28 + 2;
        } else if (var4 > 0) {
            var5 += var4;
        }

        if (par0.isTabInFirstRow()) {
            var6 -= 32;
        } else {
            var6 += this.ySize;
        }

        if (this.isPointInRegion(var5 + 3, var6 + 3, 23, 27, par1, par2)) {
            this.drawCreativeTabHoveringText(I18n.format(par0.getTranslatedTabLabel()), par1, par2);
            return true;
        } else {
            return false;
        }
    }

    protected void func_147051_a(CreativeTabs par0) {
        boolean var2 = par0.getTabIndex() == selectedTabIndex;
        boolean var3 = par0.isTabInFirstRow();
        int var4 = par0.getTabColumn();
        int var5 = var4 * 28;
        byte var6 = 0;
        int var7 = this.guiLeft + 28 * var4;
        int var8 = this.guiTop;
        byte var9 = 32;
        if (var2) {
            var6 += 32;
        }

        if (var4 == 5) {
            var7 = this.guiLeft + this.xSize - 28;
        } else if (var4 > 0) {
            var7 += var4;
        }

        if (var3) {
            var8 -= 28;
        } else {
            var6 += 64;
            var8 += this.ySize - 4;
        }

        GlStateManager.disableLighting();
        this.drawTexturedModalRect(var7, var8, var5, var6, 28, var9);
        zLevel = 100.0F;
        this.itemRender.zLevel = 100.0F;
        var7 += 6;
        var8 = var8 + 8 + (var3 ? 1 : -1);
        GlStateManager.enableLighting();
        GlStateManager.enableRescaleNormal();
        ItemStack var10 = par0.getIconItemStack();
        this.itemRender.renderItemAndEffectIntoGUI(var10, var7, var8);
        this.itemRender.renderItemOverlays(this.fontRendererObj, var10, var7, var8);
        GlStateManager.disableLighting();
        this.itemRender.zLevel = 0.0F;
        zLevel = 0.0F;
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 0) {
            this.mc2.displayGuiScreen(new GuiAchievements(this, this.mc2.thePlayer.getStatFileWriter()));
        }

        if (par0.id == 1) {
            this.mc2.displayGuiScreen(new GuiStats(this, this.mc2.thePlayer.getStatFileWriter()));
        }
    }

    public int getSelectedTabIndex() {
        return selectedTabIndex;
    }

    static class ContainerCreative extends Container {
        public List<ItemStack> itemList = Lists.newArrayList();

        public ContainerCreative(EntityPlayer par0) {
            InventoryPlayer var2 = par0.inventory;

            for (int var3 = 0; var3 < 5; var3++) {
                for (int var4 = 0; var4 < 9; var4++) {
                    this.addSlotToContainer(
                        new Slot(GuiContainerCreative.field_147060_v, var3 * 9 + var4, 9 + var4 * 18, 18 + var3 * 18)
                    );
                }
            }

            for (int var5 = 0; var5 < 9; var5++) {
                this.addSlotToContainer(new Slot(var2, var5, 9 + var5 * 18, 112));
            }

            this.scrollTo(0.0F);
        }

        @Override
        public boolean canInteractWith(EntityPlayer par0) {
            return true;
        }

        public void scrollTo(float par0) {
            int var2 = (this.itemList.size() + 9 - 1) / 9 - 5;
            int var3 = (int)(par0 * var2 + 0.5);
            if (var3 < 0) {
                var3 = 0;
            }

            for (int var4 = 0; var4 < 5; var4++) {
                for (int var5 = 0; var5 < 9; var5++) {
                    int var6 = var5 + (var4 + var3) * 9;
                    if (var6 >= 0 && var6 < this.itemList.size()) {
                        GuiContainerCreative.field_147060_v
                            .setInventorySlotContents(var5 + var4 * 9, this.itemList.get(var6));
                    } else {
                        GuiContainerCreative.field_147060_v.setInventorySlotContents(var5 + var4 * 9, (ItemStack)null);
                    }
                }
            }
        }

        public boolean func_148328_e() {
            return this.itemList.size() > 45;
        }

        @Override
        protected void retrySlotClick(int par0, int par1, boolean par2, EntityPlayer par3) {
        }

        @Override
        public ItemStack transferStackInSlot(EntityPlayer par0, int par1) {
            if (par1 >= this.inventorySlots.size() - 9 && par1 < this.inventorySlots.size()) {
                Slot var3 = this.inventorySlots.get(par1);
                if (var3 != null && var3.getHasStack()) {
                    var3.putStack((ItemStack)null);
                }
            }

            return null;
        }

        @Override
        public boolean canMergeSlot(ItemStack par0, Slot par1) {
            return par1.yDisplayPosition > 90;
        }

        @Override
        public boolean canDragIntoSlot(Slot par0) {
            return par0.inventory instanceof InventoryPlayer
                || par0.yDisplayPosition > 90 && par0.xDisplayPosition <= 162;
        }
    }

    class CreativeSlot extends Slot {
        private final Slot slot;

        public CreativeSlot(Slot par1, int par2) {
            super(par1.inventory, par2, 0, 0);
            this.slot = par1;
        }

        @Override
        public void onPickupFromSlot(EntityPlayer par0, ItemStack par1) {
            this.slot.onPickupFromSlot(par0, par1);
        }

        @Override
        public boolean isItemValid(ItemStack par0) {
            return this.slot.isItemValid(par0);
        }

        @Override
        public ItemStack getStack() {
            return this.slot.getStack();
        }

        @Override
        public boolean getHasStack() {
            return this.slot.getHasStack();
        }

        @Override
        public void putStack(ItemStack par0) {
            this.slot.putStack(par0);
        }

        @Override
        public void onSlotChanged() {
            this.slot.onSlotChanged();
        }

        @Override
        public int getSlotStackLimit() {
            return this.slot.getSlotStackLimit();
        }

        @Override
        public int getItemStackLimit(ItemStack par0) {
            return this.slot.getItemStackLimit(par0);
        }

        @Override
        public String getSlotTexture() {
            return this.slot.getSlotTexture();
        }

        @Override
        public ItemStack decrStackSize(int par0) {
            return this.slot.decrStackSize(par0);
        }

        @Override
        public boolean isHere(IInventory par0, int par1) {
            return this.slot.isHere(par0, par1);
        }
    }
}
