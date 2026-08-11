package net.minecraft.client.gui;

import dev.tenacity.utils.Utils;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityList;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;
import org.lwjglx.input.Mouse;

public abstract class GuiScreen extends Gui implements GuiYesNoCallback, Utils {
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Set<String> PROTOCOLS = Sets.newHashSet(new String[]{"http", "https"});
    private static final Splitter NEWLINE_SPLITTER = Splitter.on('\n');
    protected Minecraft mc2;
    protected RenderItem itemRender;
    public int width;
    public int height;
    protected List<GuiButton> buttonList = Lists.newArrayList();
    protected List<GuiLabel> labelList = Lists.newArrayList();
    public boolean allowUserInput;
    protected IFontRenderer fontRendererObj;
    private GuiButton selectedButton;
    private int eventButton;
    private long lastMouseEvent;
    private int touchValue;
    private URI clickedLinkURI;

    public void onDrag(int par0, int par1) {
    }

    public void drawScreen(int par0, int par1, float par2) {
        for (int var4 = 0; var4 < this.buttonList.size(); var4++) {
            this.buttonList.get(var4).drawButton(this.mc2, par0, par1);
        }

        for (int var5 = 0; var5 < this.labelList.size(); var5++) {
            this.labelList.get(var5).drawLabel(this.mc2, par0, par1);
        }
    }

    protected void keyTyped(char par0, int par1) throws IOException {
        if (par1 == 1) {
            this.mc2.displayGuiScreen((GuiScreen)null);
            if (this.mc2.currentScreen == null) {
                this.mc2.setIngameFocus();
            }
        }
    }

    public static String getClipboardString() {
        try {
            Transferable var0 = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (var0 != null && var0.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)var0.getTransferData(DataFlavor.stringFlavor);
            }
        } catch (Exception var1) {
        }

        return "";
    }

    public static void setClipboardString(String par0) {
        if (!StringUtils.isEmpty(par0)) {
            try {
                StringSelection var1 = new StringSelection(par0);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(var1, (ClipboardOwner)null);
            } catch (Exception var2) {
            }
        }
    }

    protected void renderToolTip(ItemStack par0, int par1, int par2) {
        List var4 = par0.getTooltip(this.mc2.thePlayer, this.mc2.gameSettings.advancedItemTooltips);

        for (int var5 = 0; var5 < var4.size(); var5++) {
            if (var5 == 0) {
                var4.set(var5, par0.getRarity().rarityColor + (String)var4.get(var5));
            } else {
                var4.set(var5, EnumChatFormatting.GRAY + (String)var4.get(var5));
            }
        }

        this.drawHoveringText(var4, par1, par2);
    }

    protected void drawCreativeTabHoveringText(String par0, int par1, int par2) {
        this.drawHoveringText(Arrays.asList(par0), par1, par2);
    }

    protected void drawHoveringText(List<String> par0, int par1, int par2) {
        if (!par0.isEmpty()) {
            GlStateManager.disableRescaleNormal();
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableLighting();
            GlStateManager.disableDepth();
            int var4 = 0;

            for (String var6 : par0) {
                int var7 = (int)this.fontRendererObj.getStringWidth(var6);
                if (var7 > var4) {
                    var4 = var7;
                }
            }

            int var13 = par1 + 12;
            int var14 = par2 - 12;
            int var15 = 8;
            if (par0.size() > 1) {
                var15 += 2 + (par0.size() - 1) * 10;
            }

            if (var13 + var4 > this.width) {
                var13 -= 28 + var4;
            }

            if (var14 + var15 + 6 > this.height) {
                var14 = this.height - var15 - 6;
            }

            zLevel = 300.0F;
            this.itemRender.zLevel = 300.0F;
            int var8 = -267386864;
            drawGradientRect(var13 - 3, var14 - 4, var13 + var4 + 3, var14 - 3, var8, var8);
            drawGradientRect(var13 - 3, var14 + var15 + 3, var13 + var4 + 3, var14 + var15 + 4, var8, var8);
            drawGradientRect(var13 - 3, var14 - 3, var13 + var4 + 3, var14 + var15 + 3, var8, var8);
            drawGradientRect(var13 - 4, var14 - 3, var13 - 3, var14 + var15 + 3, var8, var8);
            drawGradientRect(var13 + var4 + 3, var14 - 3, var13 + var4 + 4, var14 + var15 + 3, var8, var8);
            int var9 = 1347420415;
            int var10 = (var9 & 16711422) >> 1 | var9 & 0xFF000000;
            drawGradientRect(var13 - 3, var14 - 3 + 1, var13 - 3 + 1, var14 + var15 + 3 - 1, var9, var10);
            drawGradientRect(var13 + var4 + 2, var14 - 3 + 1, var13 + var4 + 3, var14 + var15 + 3 - 1, var9, var10);
            drawGradientRect(var13 - 3, var14 - 3, var13 + var4 + 3, var14 - 3 + 1, var9, var9);
            drawGradientRect(var13 - 3, var14 + var15 + 2, var13 + var4 + 3, var14 + var15 + 3, var10, var10);

            for (int var11 = 0; var11 < par0.size(); var11++) {
                String var12 = (String)par0.get(var11);
                this.fontRendererObj.drawStringWithShadow(var12, var13, var14, -1);
                if (var11 == 0) {
                    var14 += 2;
                }

                var14 += 10;
            }

            zLevel = 0.0F;
            this.itemRender.zLevel = 0.0F;
            GlStateManager.enableLighting();
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
            GlStateManager.enableRescaleNormal();
        }
    }

    protected void handleComponentHover(IChatComponent par0, int par1, int par2) {
        if (par0 != null && par0.getChatStyle().getChatHoverEvent() != null) {
            HoverEvent var4 = par0.getChatStyle().getChatHoverEvent();
            if (var4.getAction() == HoverEvent.Action.SHOW_ITEM) {
                ItemStack var5 = null;

                try {
                    NBTTagCompound var6 = JsonToNBT.getTagFromJson(var4.getValue().getUnformattedText());
                    if (var6 instanceof NBTTagCompound) {
                        var5 = ItemStack.loadItemStackFromNBT(var6);
                    }
                } catch (NBTException var11) {
                }

                if (var5 != null) {
                    this.renderToolTip(var5, par1, par2);
                } else {
                    this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Item!", par1, par2);
                }
            } else if (var4.getAction() == HoverEvent.Action.SHOW_ENTITY) {
                if (this.mc2.gameSettings.advancedItemTooltips) {
                    try {
                        NBTTagCompound var12 = JsonToNBT.getTagFromJson(var4.getValue().getUnformattedText());
                        if (var12 instanceof NBTTagCompound) {
                            ArrayList var14 = Lists.newArrayList();
                            NBTTagCompound var7 = var12;
                            var14.add(var7.getString("name"));
                            if (var7.hasKey("type", 8)) {
                                String var8 = var7.getString("type");
                                var14.add("Type: " + var8 + " (" + EntityList.getIDFromString(var8) + ")");
                            }

                            var14.add(var7.getString("id"));
                            this.drawHoveringText(var14, par1, par2);
                        } else {
                            this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Entity!", par1, par2);
                        }
                    } catch (NBTException var10) {
                        this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Entity!", par1, par2);
                    }
                }
            } else if (var4.getAction() == HoverEvent.Action.SHOW_TEXT) {
                this.drawHoveringText(NEWLINE_SPLITTER.splitToList(var4.getValue().getFormattedText()), par1, par2);
            } else if (var4.getAction() == HoverEvent.Action.SHOW_ACHIEVEMENT) {
                StatBase var13 = StatList.getOneShotStat(var4.getValue().getUnformattedText());
                if (var13 != null) {
                    IChatComponent var15 = var13.getStatName();
                    ChatComponentTranslation var16 = new ChatComponentTranslation(
                        "stats.tooltip.type." + (var13.isAchievement() ? "achievement" : "statistic")
                    );
                    var16.getChatStyle().setItalic(true);
                    String var17 = var13 instanceof Achievement ? ((Achievement)var13).getDescription() : null;
                    ArrayList var9 = Lists.newArrayList(
                        new String[]{var15.getFormattedText(), var16.getFormattedText()}
                    );
                    if (var17 != null) {
                        var9.addAll(this.fontRendererObj.listFormattedStringToWidth(var17, 150));
                    }

                    this.drawHoveringText(var9, par1, par2);
                } else {
                    this.drawCreativeTabHoveringText(
                        EnumChatFormatting.RED + "Invalid statistic/achievement!", par1, par2
                    );
                }
            }

            GlStateManager.disableLighting();
        }
    }

    protected void setText(String par0, boolean par1) {
    }

    protected boolean handleComponentClick(IChatComponent par0) {
        if (par0 == null) {
            return false;
        }

        ClickEvent var2 = par0.getChatStyle().getChatClickEvent();
        if (isShiftKeyDown()) {
            if (par0.getChatStyle().getInsertion() != null) {
                this.setText(par0.getChatStyle().getInsertion(), false);
            }
        } else if (var2 != null) {
            if (var2.getAction() == ClickEvent.Action.OPEN_URL) {
                if (!this.mc2.gameSettings.chatLinks) {
                    return false;
                }

                try {
                    URI var3 = new URI(var2.getValue());
                    String var4 = var3.getScheme();
                    if (var4 == null) {
                        throw new URISyntaxException(var2.getValue(), "Missing protocol");
                    }

                    if (!PROTOCOLS.contains(var4.toLowerCase())) {
                        throw new URISyntaxException(var2.getValue(), "Unsupported protocol: " + var4.toLowerCase());
                    }

                    if (this.mc2.gameSettings.chatLinksPrompt) {
                        this.clickedLinkURI = var3;
                        this.mc2.displayGuiScreen(new GuiConfirmOpenLink(this, var2.getValue(), 31102009, false));
                    } else {
                        this.openWebLink(var3);
                    }
                } catch (URISyntaxException var5) {
                    LOGGER.error("Can't open url for " + var2, var5);
                }
            } else if (var2.getAction() == ClickEvent.Action.OPEN_FILE) {
                URI var6 = new File(var2.getValue()).toURI();
                this.openWebLink(var6);
            } else if (var2.getAction() == ClickEvent.Action.SUGGEST_COMMAND) {
                this.setText(var2.getValue(), true);
            } else if (var2.getAction() == ClickEvent.Action.RUN_COMMAND) {
                this.sendChatMessage(var2.getValue(), false);
            } else {
                LOGGER.error("Don't know how to handle " + var2);
            }

            return true;
        }

        return false;
    }

    public void sendChatMessage(String par0) {
        this.sendChatMessage(par0, true);
    }

    public void sendChatMessage(String par0, boolean par1) {
        if (par1) {
            this.mc2.ingameGUI.getChatGUI().addToSentMessages(par0);
        }

        this.mc2.thePlayer.sendChatMessage(par0);
    }

    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (par2 == 0) {
            for (int var4 = 0; var4 < this.buttonList.size(); var4++) {
                GuiButton var5 = this.buttonList.get(var4);
                if (var5.mousePressed(this.mc2, par0, par1)) {
                    this.selectedButton = var5;
                    var5.playPressSound(this.mc2.getSoundHandler());
                    this.actionPerformed(var5);
                }
            }
        }
    }

    protected void mouseReleased(int par0, int par1, int par2) {
        if (this.selectedButton != null && par2 == 0) {
            this.selectedButton.mouseReleased(par0, par1);
            this.selectedButton = null;
        }
    }

    protected void mouseClickMove(int par0, int par1, int par2, long par3) {
    }

    protected void actionPerformed(GuiButton par0) throws IOException {
    }

    public void setWorldAndResolution(Minecraft par0, int par1, int par2) {
        this.mc2 = par0;
        this.itemRender = par0.getRenderItem();
        this.fontRendererObj = par0.fontRendererObj;
        this.width = par1;
        this.height = par2;
        this.buttonList.clear();
        this.initGui();
    }

    public void a(int par0, int par1) {
        this.width = par0;
        this.height = par1;
    }

    public void initGui() {
    }

    public void handleInput() throws IOException {
        if (Mouse.isCreated()) {
            while (Mouse.next()) {
                this.handleMouseInput();
            }
        }

        if (Keyboard.isCreated()) {
            while (Keyboard.next()) {
                this.handleKeyboardInput();
            }
        }
    }

    public void handleMouseInput() throws IOException {
        int var1 = Mouse.getEventX() * this.width / this.mc2.displayWidth;
        int var2 = this.height - Mouse.getEventY() * this.height / this.mc2.displayHeight - 1;
        int var3 = Mouse.getEventButton();
        if (Mouse.getEventButtonState()) {
            if (this.mc2.gameSettings.touchscreen && this.touchValue++ > 0) {
                return;
            }

            this.eventButton = var3;
            this.lastMouseEvent = Minecraft.getSystemTime();
            this.mouseClicked(var1, var2, this.eventButton);
        } else if (var3 != -1) {
            if (this.mc2.gameSettings.touchscreen && --this.touchValue > 0) {
                return;
            }

            this.eventButton = -1;
            this.mouseReleased(var1, var2, var3);
        } else if (this.eventButton != -1 && this.lastMouseEvent > 0L) {
            long var4 = Minecraft.getSystemTime() - this.lastMouseEvent;
            this.mouseClickMove(var1, var2, this.eventButton, var4);
        }
    }

    public void handleKeyboardInput() throws IOException {
        char var1 = Keyboard.getEventCharacter();
        int var2 = Keyboard.getEventKey();
        if (Keyboard.getEventKeyState() || var2 == 0 && var1 != 0 && Character.isDefined(var1)) {
            this.keyTyped(var1, var2);
        }

        this.mc2.dispatchKeypresses();
    }

    public void updateScreen() {
    }

    public void onGuiClosed() {
    }

    public void drawDefaultBackground() {
        this.drawWorldBackground(0);
    }

    public void drawWorldBackground(int par0) {
        if (this.mc2.theWorld != null) {
            drawGradientRect(0.0, 0.0, this.width, this.height, -1072689136, -804253680);
        } else {
            this.drawBackground(par0);
        }
    }

    public void drawBackground(int par0) {
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        Tessellator var2 = Tessellator.getInstance();
        WorldRenderer var3 = var2.getWorldRenderer();
        this.mc2.getTextureManager().bindTexture(optionsBackground);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        float var4 = 32.0F;
        var3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        var3.pos(0.0, this.height, 0.0).tex(0.0, this.height / 32.0F + par0).color(64, 64, 64, 255).endVertex();
        var3.pos(this.width, this.height, 0.0)
            .tex(this.width / 32.0F, this.height / 32.0F + par0)
            .color(64, 64, 64, 255)
            .endVertex();
        var3.pos(this.width, 0.0, 0.0).tex(this.width / 32.0F, par0).color(64, 64, 64, 255).endVertex();
        var3.pos(0.0, 0.0, 0.0).tex(0.0, par0).color(64, 64, 64, 255).endVertex();
        var2.draw();
    }

    public boolean doesGuiPauseGame() {
        return true;
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        if (par1 == 31102009) {
            if (par0) {
                this.openWebLink(this.clickedLinkURI);
            }

            this.clickedLinkURI = null;
            this.mc2.displayGuiScreen(this);
        }
    }

    private void openWebLink(URI par0) {
        try {
            Class var2 = Class.forName("java.tenacity.awt.Desktop");
            Object var3 = var2.getMethod("getDesktop").invoke(null);
            var2.getMethod("browse", URI.class).invoke(var3, par0);
        } catch (Throwable var4) {
            LOGGER.error("Couldn't open link", var4);
        }
    }

    public static boolean isCtrlKeyDown() {
        return Minecraft.isRunningOnMac
            ? Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220)
            : Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }

    public static boolean isShiftKeyDown() {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }

    public static boolean isAltKeyDown() {
        return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
    }

    public static boolean isKeyComboCtrlX(int par0) {
        return par0 == 45 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlV(int par0) {
        return par0 == 47 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlC(int par0) {
        return par0 == 46 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlA(int par0) {
        return par0 == 30 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public void onResize(Minecraft par0, int par1, int par2) {
        this.setWorldAndResolution(par0, par1, par2);
    }
}
