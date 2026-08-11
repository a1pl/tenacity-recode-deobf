package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.init.Items;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;

public class GuiScreenBook extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    private static final ResourceLocation bookGuiTextures = new ResourceLocation("textures/gui/book.png");
    private final EntityPlayer editingPlayer;
    private final ItemStack bookObj;
    private final boolean bookIsUnsigned;
    private boolean bookIsModified;
    private boolean bookGettingSigned;
    private int updateCount;
    private int bookImageWidth = 192;
    private int bookImageHeight = 192;
    private int bookTotalPages = 1;
    private int currPage;
    private NBTTagList bookPages;
    private String bookTitle = "";
    private List<IChatComponent> field_175386_A;
    private int field_175387_B = -1;
    private GuiScreenBook.NextPageButton buttonNextPage;
    private GuiScreenBook.NextPageButton buttonPreviousPage;
    private GuiButton buttonDone;
    private GuiButton buttonSign;
    private GuiButton buttonFinalize;
    private GuiButton buttonCancel;

    public GuiScreenBook(EntityPlayer par0, ItemStack par1, boolean par2) {
        this.editingPlayer = par0;
        this.bookObj = par1;
        this.bookIsUnsigned = par2;
        if (par1.hasTagCompound()) {
            NBTTagCompound var4 = par1.getTagCompound();
            this.bookPages = var4.getTagList("pages", 8);
            if (this.bookPages != null) {
                this.bookPages = (NBTTagList)this.bookPages.copy();
                this.bookTotalPages = this.bookPages.tagCount();
                if (this.bookTotalPages < 1) {
                    this.bookTotalPages = 1;
                }
            }
        }

        if (this.bookPages == null && par2) {
            this.bookPages = new NBTTagList();
            this.bookPages.appendTag(new NBTTagString(""));
            this.bookTotalPages = 1;
        }
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.updateCount++;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        Keyboard.enableRepeatEvents(true);
        if (this.bookIsUnsigned) {
            this.buttonList
                .add(
                    this.buttonSign = new GuiButton(
                        3, this.width / 2 - 100, 4 + this.bookImageHeight, 98, 20, I18n.format("book.signButton")
                    )
                );
            this.buttonList
                .add(
                    this.buttonDone = new GuiButton(
                        0, this.width / 2 + 2, 4 + this.bookImageHeight, 98, 20, I18n.format("gui.done")
                    )
                );
            this.buttonList
                .add(
                    this.buttonFinalize = new GuiButton(
                        5, this.width / 2 - 100, 4 + this.bookImageHeight, 98, 20, I18n.format("book.finalizeButton")
                    )
                );
            this.buttonList
                .add(
                    this.buttonCancel = new GuiButton(
                        4, this.width / 2 + 2, 4 + this.bookImageHeight, 98, 20, I18n.format("gui.cancel")
                    )
                );
        } else {
            this.buttonList
                .add(
                    this.buttonDone = new GuiButton(
                        0, this.width / 2 - 100, 4 + this.bookImageHeight, 200, 20, I18n.format("gui.done")
                    )
                );
        }

        int var1 = (this.width - this.bookImageWidth) / 2;
        byte var2 = 2;
        this.buttonList.add(this.buttonNextPage = new GuiScreenBook.NextPageButton(1, var1 + 120, var2 + 154, true));
        this.buttonList
            .add(this.buttonPreviousPage = new GuiScreenBook.NextPageButton(2, var1 + 38, var2 + 154, false));
        this.updateButtons();
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    private void updateButtons() {
        this.buttonNextPage.visible = !this.bookGettingSigned
            && (this.currPage < this.bookTotalPages - 1 || this.bookIsUnsigned);
        this.buttonPreviousPage.visible = !this.bookGettingSigned && this.currPage > 0;
        this.buttonDone.visible = !this.bookIsUnsigned || !this.bookGettingSigned;
        if (this.bookIsUnsigned) {
            this.buttonSign.visible = !this.bookGettingSigned;
            this.buttonCancel.visible = this.bookGettingSigned;
            this.buttonFinalize.visible = this.bookGettingSigned;
            this.buttonFinalize.enabled = this.bookTitle.trim().length() > 0;
        }
    }

    private void sendBookToServer(boolean par0) throws IOException {
        if (this.bookIsUnsigned && this.bookIsModified && this.bookPages != null) {
            while (this.bookPages.tagCount() > 1) {
                String var2 = this.bookPages.getStringTagAt(this.bookPages.tagCount() - 1);
                if (var2.length() != 0) {
                    break;
                }

                this.bookPages.removeTag(this.bookPages.tagCount() - 1);
            }

            if (this.bookObj.hasTagCompound()) {
                NBTTagCompound var6 = this.bookObj.getTagCompound();
                var6.setTag("pages", this.bookPages);
            } else {
                this.bookObj.setTagInfo("pages", this.bookPages);
            }

            String var7 = "MC|BEdit";
            if (par0) {
                var7 = "MC|BSign";
                this.bookObj.setTagInfo("author", new NBTTagString(this.editingPlayer.getName()));
                this.bookObj.setTagInfo("title", new NBTTagString(this.bookTitle.trim()));

                for (int var3 = 0; var3 < this.bookPages.tagCount(); var3++) {
                    String var4 = this.bookPages.getStringTagAt(var3);
                    ChatComponentText var5 = new ChatComponentText(var4);
                    var4 = IChatComponent.Serializer.componentToJson(var5);
                    this.bookPages.set(var3, new NBTTagString(var4));
                }

                this.bookObj.setItem(Items.written_book);
            }

            PacketBuffer var8 = new PacketBuffer(Unpooled.buffer());
            var8.writeItemStackToBuffer(this.bookObj);
            this.mc2.getNetHandler().addToSendQueue(new C17PacketCustomPayload(var7, var8));
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 0) {
                this.mc2.displayGuiScreen((GuiScreen)null);
                this.sendBookToServer(false);
            } else if (par0.id == 3 && this.bookIsUnsigned) {
                this.bookGettingSigned = true;
            } else if (par0.id == 1) {
                if (this.currPage < this.bookTotalPages - 1) {
                    this.currPage++;
                } else if (this.bookIsUnsigned) {
                    this.addNewPage();
                    if (this.currPage < this.bookTotalPages - 1) {
                        this.currPage++;
                    }
                }
            } else if (par0.id == 2) {
                if (this.currPage > 0) {
                    this.currPage--;
                }
            } else if (par0.id == 5 && this.bookGettingSigned) {
                this.sendBookToServer(true);
                this.mc2.displayGuiScreen((GuiScreen)null);
            } else if (par0.id == 4 && this.bookGettingSigned) {
                this.bookGettingSigned = false;
            }

            this.updateButtons();
        }
    }

    private void addNewPage() {
        if (this.bookPages != null && this.bookPages.tagCount() < 50) {
            this.bookPages.appendTag(new NBTTagString(""));
            this.bookTotalPages++;
            this.bookIsModified = true;
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        super.keyTyped(par0, par1);
        if (this.bookIsUnsigned) {
            if (this.bookGettingSigned) {
                this.keyTypedInTitle(par0, par1);
            } else {
                this.keyTypedInBook(par0, par1);
            }
        }
    }

    private void keyTypedInBook(char par0, int par1) {
        if (GuiScreen.isKeyComboCtrlV(par1)) {
            this.pageInsertIntoCurrent(GuiScreen.getClipboardString());
        } else {
            switch (par1) {
                case 14:
                    String var3 = this.pageGetCurrent();
                    if (var3.length() > 0) {
                        this.pageSetCurrent(var3.substring(0, var3.length() - 1));
                    }

                    return;
                case 28:
                case 156:
                    this.pageInsertIntoCurrent("\n");
                    return;
                default:
                    if (ChatAllowedCharacters.isAllowedCharacter(par0)) {
                        this.pageInsertIntoCurrent(Character.toString(par0));
                    }
            }
        }
    }

    private void keyTypedInTitle(char par0, int par1) throws IOException {
        switch (par1) {
            case 14:
                if (!this.bookTitle.isEmpty()) {
                    this.bookTitle = this.bookTitle.substring(0, this.bookTitle.length() - 1);
                    this.updateButtons();
                }

                return;
            case 28:
            case 156:
                if (!this.bookTitle.isEmpty()) {
                    this.sendBookToServer(true);
                    this.mc2.displayGuiScreen((GuiScreen)null);
                }

                return;
            default:
                if (this.bookTitle.length() < 16 && ChatAllowedCharacters.isAllowedCharacter(par0)) {
                    this.bookTitle = this.bookTitle + Character.toString(par0);
                    this.updateButtons();
                    this.bookIsModified = true;
                }
        }
    }

    private String pageGetCurrent() {
        return this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.tagCount()
            ? this.bookPages.getStringTagAt(this.currPage)
            : "";
    }

    private void pageSetCurrent(String par0) {
        if (this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.tagCount()) {
            this.bookPages.set(this.currPage, new NBTTagString(par0));
            this.bookIsModified = true;
        }
    }

    private void pageInsertIntoCurrent(String par0) {
        String var2 = this.pageGetCurrent();
        String var3 = var2 + par0;
        int var4 = this.fontRendererObj.splitStringWidth(var3 + "" + EnumChatFormatting.BLACK + "_", 118);
        if (var4 <= 128 && var3.length() < 256) {
            this.pageSetCurrent(var3);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(bookGuiTextures);
        int var4 = (this.width - this.bookImageWidth) / 2;
        byte var5 = 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.bookImageWidth, this.bookImageHeight);
        if (this.bookGettingSigned) {
            String var6 = this.bookTitle;
            if (this.bookIsUnsigned) {
                if (this.updateCount / 6 % 2 == 0) {
                    var6 = var6 + "" + EnumChatFormatting.BLACK + "_";
                } else {
                    var6 = var6 + "" + EnumChatFormatting.GRAY + "_";
                }
            }

            String var7 = I18n.format("book.editTitle");
            int var8 = (int)this.fontRendererObj.getStringWidth(var7);
            this.fontRendererObj.drawString(var7, var4 + 36 + (116 - var8) / 2, var5 + 16 + 16, 0);
            int var9 = (int)this.fontRendererObj.getStringWidth(var6);
            this.fontRendererObj.drawString(var6, var4 + 36 + (116 - var9) / 2, var5 + 48, 0);
            Serializable var10 = I18n.format("book.byAuthor", this.editingPlayer.getName());
            int var11 = (int)this.fontRendererObj.getStringWidth(var10);
            this.fontRendererObj
                .drawString(EnumChatFormatting.DARK_GRAY + var10, var4 + 36 + (116 - var11) / 2, var5 + 48 + 10, 0);
            String var12 = I18n.format("book.finalizeWarning");
            this.fontRendererObj.drawSplitString(var12, var4 + 36, var5 + 80, 116, 0);
        } else {
            String var14 = I18n.format("book.pageIndicator", this.currPage + 1, this.bookTotalPages);
            String var15 = "";
            if (this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.tagCount()) {
                var15 = this.bookPages.getStringTagAt(this.currPage);
            }

            if (this.bookIsUnsigned) {
                if (this.fontRendererObj.getBidiFlag()) {
                    var15 = var15 + "_";
                } else if (this.updateCount / 6 % 2 == 0) {
                    var15 = var15 + "" + EnumChatFormatting.BLACK + "_";
                } else {
                    var15 = var15 + "" + EnumChatFormatting.GRAY + "_";
                }
            } else if (this.field_175387_B != this.currPage) {
                if (ItemEditableBook.validBookTagContents(this.bookObj.getTagCompound())) {
                    try {
                        IChatComponent var16 = IChatComponent.Serializer.jsonToComponent(var15);
                        this.field_175386_A = var16 != null
                            ? GuiUtilRenderComponents.splitText(var16, 116, this.fontRendererObj, true, true)
                            : null;
                    } catch (JsonParseException var13) {
                        this.field_175386_A = null;
                    }
                } else {
                    ChatComponentText var17 = new ChatComponentText(
                        EnumChatFormatting.DARK_RED.toString() + "* Invalid book tag *"
                    );
                    this.field_175386_A = Lists.newArrayList(var17);
                }

                this.field_175387_B = this.currPage;
            }

            int var18 = (int)this.fontRendererObj.getStringWidth(var14);
            this.fontRendererObj.drawString(var14, var4 - var18 + this.bookImageWidth - 44, var5 + 16, 0);
            if (this.field_175386_A == null) {
                this.fontRendererObj.drawSplitString(var15, var4 + 36, var5 + 16 + 16, 116, 0);
            } else {
                int var19 = Math.min(128 / this.fontRendererObj.FONT_HEIGHT, this.field_175386_A.size());

                for (int var20 = 0; var20 < var19; var20++) {
                    IChatComponent var22 = this.field_175386_A.get(var20);
                    this.fontRendererObj
                        .drawString(
                            var22.getUnformattedText(),
                            var4 + 36,
                            var5 + 16 + 16 + var20 * this.fontRendererObj.FONT_HEIGHT,
                            0
                        );
                }

                IChatComponent var21 = this.func_175385_b(par0, par1);
                if (var21 != null) {
                    this.handleComponentHover(var21, par0, par1);
                }
            }
        }

        super.drawScreen(par0, par1, par2);
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (par2 == 0) {
            IChatComponent var4 = this.func_175385_b(par0, par1);
            if (this.handleComponentClick(var4)) {
                return;
            }
        }

        super.mouseClicked(par0, par1, par2);
    }

    @Override
    protected boolean handleComponentClick(IChatComponent par0) {
        ClickEvent var2 = par0 == null ? null : par0.getChatStyle().getChatClickEvent();
        if (var2 == null) {
            return false;
        }

        if (var2.getAction() == ClickEvent.Action.CHANGE_PAGE) {
            String var6 = var2.getValue();

            try {
                int var4 = Integer.parseInt(var6) - 1;
                if (var4 >= 0 && var4 < this.bookTotalPages && var4 != this.currPage) {
                    this.currPage = var4;
                    this.updateButtons();
                    return true;
                }
            } catch (Throwable var5) {
            }

            return false;
        } else {
            boolean var3 = super.handleComponentClick(par0);
            if (var3 && var2.getAction() == ClickEvent.Action.RUN_COMMAND) {
                this.mc2.displayGuiScreen((GuiScreen)null);
            }

            return var3;
        }
    }

    public IChatComponent func_175385_b(int par0, int par1) {
        if (this.field_175386_A == null) {
            return null;
        }

        int var3 = par0 - (this.width - this.bookImageWidth) / 2 - 36;
        int var4 = par1 - 2 - 16 - 16;
        if (var3 >= 0 && var4 >= 0) {
            int var5 = Math.min(128 / this.fontRendererObj.FONT_HEIGHT, this.field_175386_A.size());
            if (var3 <= 116 && var4 < this.mc2.fontRendererObj.FONT_HEIGHT * var5 + var5) {
                int var6 = var4 / this.mc2.fontRendererObj.FONT_HEIGHT;
                if (var6 >= 0 && var6 < this.field_175386_A.size()) {
                    IChatComponent var7 = this.field_175386_A.get(var6);
                    int var8 = 0;

                    for (IChatComponent var10 : var7) {
                        if (var10 instanceof ChatComponentText) {
                            var8 = (int)(
                                var8
                                    + this.mc2
                                        .fontRendererObj
                                        .getStringWidth(((ChatComponentText)var10).getChatComponentText_TextValue())
                            );
                            if (var8 > var3) {
                                return var10;
                            }
                        }
                    }
                }

                return null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    static class NextPageButton extends GuiButton {
        private final boolean field_146151_o;

        public NextPageButton(int par0, int par1, int par2, boolean par3) {
            super(par0, par1, par2, 23, 13, "");
            this.field_146151_o = par3;
        }

        @Override
        public void drawButton(Minecraft par0, int par1, int par2) {
            if (this.visible) {
                boolean var4 = par1 >= this.xPosition
                    && par2 >= this.yPosition
                    && par1 < this.xPosition + this.width
                    && par2 < this.yPosition + this.height;
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                par0.getTextureManager().bindTexture(GuiScreenBook.bookGuiTextures);
                byte var5 = 0;
                short var6 = 192;
                if (var4) {
                    var5 += 23;
                }

                if (!this.field_146151_o) {
                    var6 += 13;
                }

                this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, var6, 23, 13);
            }
        }
    }
}
