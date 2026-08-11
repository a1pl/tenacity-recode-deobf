package net.minecraft.client.gui;

import dev.tenacity.utils.font.FontUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.utils.font.AbstractFontRenderer;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;

public class GuiTextField extends Gui {
    private final int id;
    public AbstractFontRenderer font;
    public int xPosition;
    public float yPosition;
    private final int width;
    private final int height;
    private String text = "";
    private int maxStringLength = 32;
    private int cursorCounter;
    private boolean enableBackgroundDrawing = true;
    private boolean canLoseFocus = true;
    private boolean isFocused;
    private boolean isEnabled = true;
    private int lineScrollOffset;
    private int cursorPosition;
    private int selectionEnd;
    private int enabledColor = -1;
    private int disabledColor = Color.GRAY.getRGB();
    private boolean visible = true;
    private GuiPageButtonList.GuiResponder field_175210_x;
    private Predicate<String> validator = Predicates.alwaysTrue();

    public GuiTextField(int par0, AbstractFontRenderer par1, int par2, int par3, int par4, int par5) {
        this.id = par0;
        this.font = par1;
        this.xPosition = par2;
        this.yPosition = par3;
        this.width = par4;
        this.height = par5;
    }

    private AbstractFontRenderer getActiveFont() {
        if (!HUDMod.customFont.isEnabled()) {
            return Minecraft.getMinecraft().fontRendererObj;
        } else {
            return this.font == Minecraft.getMinecraft().fontRendererObj ? FontUtil.tenacityFont20 : this.font;
        }
    }

    public void func_175207_a(GuiPageButtonList.GuiResponder par0) {
        this.field_175210_x = par0;
    }

    public void updateCursorCounter() {
        this.cursorCounter++;
    }

    public void setText(String par0) {
        if (this.validator.apply(par0)) {
            if (par0.length() > this.maxStringLength) {
                this.text = par0.substring(0, this.maxStringLength);
            } else {
                this.text = par0;
            }

            this.setCursorPositionEnd();
        }
    }

    public String getText() {
        return this.text;
    }

    public String getSelectedText() {
        int var1 = Math.min(this.cursorPosition, this.selectionEnd);
        int var2 = Math.max(this.cursorPosition, this.selectionEnd);
        return this.text.substring(var1, var2);
    }

    public void setValidator(Predicate<String> par0) {
        this.validator = par0;
    }

    public void writeText(String par0) {
        String var2 = "";
        String var3 = ChatAllowedCharacters.filterAllowedCharacters(par0);
        int var4 = Math.min(this.cursorPosition, this.selectionEnd);
        int var5 = Math.max(this.cursorPosition, this.selectionEnd);
        int var6 = this.maxStringLength - this.text.length() - (var4 - var5);
        int var7 = 0;
        if (this.text.length() > 0) {
            var2 = var2 + this.text.substring(0, var4);
        }

        if (var6 < var3.length()) {
            var2 = var2 + var3.substring(0, var6);
            var7 = var6;
        } else {
            var2 = var2 + var3;
            var7 = var3.length();
        }

        if (this.text.length() > 0 && var5 < this.text.length()) {
            var2 = var2 + this.text.substring(var5);
        }

        if (this.validator.apply(var2)) {
            this.text = var2;
            this.moveCursorBy(var4 - this.selectionEnd + var7);
            if (this.field_175210_x != null) {
                this.field_175210_x.func_175319_a(this.id, this.text);
            }
        }
    }

    public void deleteWords(int par0) {
        if (this.text.length() != 0) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            } else {
                this.deleteFromCursor(this.getNthWordFromCursor(par0) - this.cursorPosition);
            }
        }
    }

    public void deleteFromCursor(int par0) {
        if (this.text.length() != 0) {
            if (this.selectionEnd != this.cursorPosition) {
                this.writeText("");
            } else {
                boolean var2 = par0 < 0;
                int var3 = var2 ? this.cursorPosition + par0 : this.cursorPosition;
                int var4 = var2 ? this.cursorPosition : this.cursorPosition + par0;
                String var5 = "";
                if (var3 >= 0) {
                    var5 = this.text.substring(0, var3);
                }

                if (var4 < this.text.length()) {
                    var5 = var5 + this.text.substring(var4);
                }

                if (this.validator.apply(var5)) {
                    this.text = var5;
                    if (var2) {
                        this.moveCursorBy(par0);
                    }

                    if (this.field_175210_x != null) {
                        this.field_175210_x.func_175319_a(this.id, this.text);
                    }
                }
            }
        }
    }

    public int getId() {
        return this.id;
    }

    public int getNthWordFromCursor(int par0) {
        return this.getNthWordFromPos(par0, this.getCursorPosition());
    }

    public int getNthWordFromPos(int par0, int par1) {
        return this.func_146197_a(par0, par1, true);
    }

    public int func_146197_a(int par0, int par1, boolean par2) {
        int var4 = par1;
        boolean var5 = par0 < 0;
        int var6 = Math.abs(par0);

        for (int var7 = 0; var7 < var6; var7++) {
            if (!var5) {
                int var8 = this.text.length();
                var4 = this.text.indexOf(32, var4);
                if (var4 == -1) {
                    var4 = var8;
                } else {
                    while (par2 && var4 < var8 && this.text.charAt(var4) == ' ') {
                        var4++;
                    }
                }
            } else {
                while (par2 && var4 > 0 && this.text.charAt(var4 - 1) == ' ') {
                    var4--;
                }

                while (var4 > 0 && this.text.charAt(var4 - 1) != ' ') {
                    var4--;
                }
            }
        }

        return var4;
    }

    public void moveCursorBy(int par0) {
        this.setCursorPosition(this.selectionEnd + par0);
    }

    public void setCursorPosition(int par0) {
        this.cursorPosition = par0;
        int var2 = this.text.length();
        this.cursorPosition = MathHelper.clamp_int(this.cursorPosition, 0, var2);
        this.setSelectionPos(this.cursorPosition);
    }

    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }

    public void setCursorPositionEnd() {
        this.setCursorPosition(this.text.length());
    }

    public boolean textboxKeyTyped(char par0, int par1) {
        if (!this.isFocused) {
            return false;
        }

        if (GuiScreen.isKeyComboCtrlA(par1)) {
            this.setCursorPositionEnd();
            this.setSelectionPos(0);
            return true;
        }

        if (GuiScreen.isKeyComboCtrlC(par1)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            return true;
        }

        if (GuiScreen.isKeyComboCtrlV(par1)) {
            if (this.isEnabled) {
                this.writeText(GuiScreen.getClipboardString());
            }

            return true;
        } else if (GuiScreen.isKeyComboCtrlX(par1)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            if (this.isEnabled) {
                this.writeText("");
            }

            return true;
        } else {
            switch (par1) {
                case 14:
                    if (GuiScreen.isCtrlKeyDown()) {
                        if (this.isEnabled) {
                            this.deleteWords(-1);
                        }
                    } else if (this.isEnabled) {
                        this.deleteFromCursor(-1);
                    }

                    return true;
                case 199:
                    if (GuiScreen.isShiftKeyDown()) {
                        this.setSelectionPos(0);
                    } else {
                        this.setCursorPositionZero();
                    }

                    return true;
                case 203:
                    if (GuiScreen.isShiftKeyDown()) {
                        if (GuiScreen.isCtrlKeyDown()) {
                            this.setSelectionPos(this.getNthWordFromPos(-1, this.getSelectionEnd()));
                        } else {
                            this.setSelectionPos(this.getSelectionEnd() - 1);
                        }
                    } else if (GuiScreen.isCtrlKeyDown()) {
                        this.setCursorPosition(this.getNthWordFromCursor(-1));
                    } else {
                        this.moveCursorBy(-1);
                    }

                    return true;
                case 205:
                    if (GuiScreen.isShiftKeyDown()) {
                        if (GuiScreen.isCtrlKeyDown()) {
                            this.setSelectionPos(this.getNthWordFromPos(1, this.getSelectionEnd()));
                        } else {
                            this.setSelectionPos(this.getSelectionEnd() + 1);
                        }
                    } else if (GuiScreen.isCtrlKeyDown()) {
                        this.setCursorPosition(this.getNthWordFromCursor(1));
                    } else {
                        this.moveCursorBy(1);
                    }

                    return true;
                case 207:
                    if (GuiScreen.isShiftKeyDown()) {
                        this.setSelectionPos(this.text.length());
                    } else {
                        this.setCursorPositionEnd();
                    }

                    return true;
                case 211:
                    if (GuiScreen.isCtrlKeyDown()) {
                        if (this.isEnabled) {
                            this.deleteWords(1);
                        }
                    } else if (this.isEnabled) {
                        this.deleteFromCursor(1);
                    }

                    return true;
                default:
                    if (ChatAllowedCharacters.isAllowedCharacter(par0)) {
                        if (this.isEnabled) {
                            this.writeText(Character.toString(par0));
                        }

                        return true;
                    } else {
                        return false;
                    }
            }
        }
    }

    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = par0 >= this.xPosition
            && par0 < this.xPosition + this.width
            && par1 >= this.yPosition
            && par1 < this.yPosition + this.height;
        if (this.canLoseFocus) {
            this.setFocused(var4);
        }

        if (this.isFocused && var4 && par2 == 0) {
            AbstractFontRenderer var5 = this.getActiveFont();
            int var6 = par0 - this.xPosition;
            if (this.enableBackgroundDrawing) {
                var6 -= 4;
            }

            String var7 = var5.trimStringToWidth(this.text.substring(this.lineScrollOffset), this.getWidth());
            this.setCursorPosition(var5.trimStringToWidth(var7, var6).length() + this.lineScrollOffset);
        }
    }

    public void drawTextBox() {
        if (this.getVisible()) {
            AbstractFontRenderer var1 = this.getActiveFont();
            if (this.getEnableBackgroundDrawing()) {
                drawRect(
                    this.xPosition - 1,
                    this.yPosition - 1.0F,
                    this.xPosition + this.width + 1,
                    this.yPosition + this.height + 1.0F,
                    -6250336
                );
                drawRect(
                    this.xPosition,
                    this.yPosition,
                    this.xPosition + this.width,
                    this.yPosition + this.height,
                    -16777216
                );
            }

            int var2 = this.isEnabled ? this.enabledColor : this.disabledColor;
            int var3 = this.cursorPosition - this.lineScrollOffset;
            int var4 = this.selectionEnd - this.lineScrollOffset;
            String var5 = var1.trimStringToWidth(this.text.substring(this.lineScrollOffset), this.getWidth());
            boolean var6 = var3 >= 0 && var3 <= var5.length();
            boolean var7 = this.isFocused && this.cursorCounter / 6 % 2 == 0 && var6;
            int var8 = this.enableBackgroundDrawing ? this.xPosition + 4 : this.xPosition;
            float var9 = this.enableBackgroundDrawing ? this.yPosition + (this.height - 8) / 2.0F : this.yPosition;
            int var10 = var8;
            if (var4 > var5.length()) {
                var4 = var5.length();
            }

            if (var5.length() > 0) {
                String var11 = var6 ? var5.substring(0, var3) : var5;
                var10 = var1.drawStringWithShadow(var11, var8, var9, var2);
            }

            boolean var15 = this.cursorPosition < this.text.length() || this.text.length() >= this.getMaxStringLength();
            int var12 = var10;
            if (!var6) {
                var12 = var3 > 0 ? var8 + this.width : var8;
            } else if (var15) {
                var12 = var10 + 2;
                if (var1 != Minecraft.getMinecraft().fontRendererObj) {
                    var10 = (int)(var10 + 3.5F);
                }
            }

            if (var5.length() > 0 && var6 && var3 < var5.length()) {
                var10 = var1.drawStringWithShadow(var5.substring(var3), var10, var9, var2);
            }

            if (var7) {
                if (var15) {
                    Gui.drawRect(var12, var9 - 1.0F, var12 + 1, var9 + 1.0F + var1.getHeight(), -3092272);
                } else {
                    var1.drawStringWithShadow("_", var12, var9, var2);
                }
            }

            if (var4 != var3) {
                int var13 = (int)(var8 + var1.getStringWidth(var5.substring(0, var4)));
                this.drawCursorVertical(var12, var9 - 1.0F, var13 - 1, var9 + 1.0F + var1.getHeight());
            }
        }
    }

    private void drawCursorVertical(float par0, float par1, float par2, float par3) {
        if (par0 < par2) {
            float var5 = par0;
            par0 = par2;
            par2 = var5;
        }

        if (par1 < par3) {
            float var7 = par1;
            par1 = par3;
            par3 = var7;
        }

        if (par2 > this.xPosition + this.width) {
            par2 = this.xPosition + this.width;
        }

        if (par0 > this.xPosition + this.width) {
            par0 = this.xPosition + this.width;
        }

        Tessellator var8 = Tessellator.getInstance();
        WorldRenderer var6 = var8.getWorldRenderer();
        GlStateManager.color(0.0F, 0.0F, 255.0F, 255.0F);
        GlStateManager.disableTexture2D();
        GlStateManager.enableColorLogic();
        GlStateManager.colorLogicOp(5387);
        var6.begin(7, DefaultVertexFormats.POSITION);
        var6.pos(par0, par3, 0.0).endVertex();
        var6.pos(par2, par3, 0.0).endVertex();
        var6.pos(par2, par1, 0.0).endVertex();
        var6.pos(par0, par1, 0.0).endVertex();
        var8.draw();
        GlStateManager.disableColorLogic();
        GlStateManager.enableTexture2D();
    }

    public void setMaxStringLength(int par0) {
        this.maxStringLength = par0;
        if (this.text.length() > par0) {
            this.text = this.text.substring(0, par0);
        }
    }

    public int getMaxStringLength() {
        return this.maxStringLength;
    }

    public int getCursorPosition() {
        return this.cursorPosition;
    }

    public boolean getEnableBackgroundDrawing() {
        return this.enableBackgroundDrawing;
    }

    public void setEnableBackgroundDrawing(boolean par0) {
        this.enableBackgroundDrawing = par0;
    }

    public void setTextColor(int par0) {
        this.enabledColor = par0;
    }

    public void setDisabledTextColour(int par0) {
        this.disabledColor = par0;
    }

    public void setFocused(boolean par0) {
        if (par0 && !this.isFocused) {
            this.cursorCounter = 0;
        }

        this.isFocused = par0;
    }

    public boolean isFocused() {
        return this.isFocused;
    }

    public void setEnabled(boolean par0) {
        this.isEnabled = par0;
    }

    public int getSelectionEnd() {
        return this.selectionEnd;
    }

    public int getWidth() {
        return this.getEnableBackgroundDrawing() ? this.width - 8 : this.width;
    }

    public void setSelectionPos(int par0) {
        int var2 = this.text.length();
        if (par0 > var2) {
            par0 = var2;
        }

        if (par0 < 0) {
            par0 = 0;
        }

        this.selectionEnd = par0;
        AbstractFontRenderer var3 = this.getActiveFont();
        if (var3 != null) {
            if (this.lineScrollOffset > var2) {
                this.lineScrollOffset = var2;
            }

            int var4 = this.getWidth();
            String var5 = var3.trimStringToWidth(this.text.substring(this.lineScrollOffset), var4);
            int var6 = var5.length() + this.lineScrollOffset;
            if (par0 == this.lineScrollOffset) {
                this.lineScrollOffset = this.lineScrollOffset - var3.trimStringToWidth(this.text, var4, true).length();
            }

            if (par0 > var6) {
                this.lineScrollOffset += par0 - var6;
            } else if (par0 <= this.lineScrollOffset) {
                this.lineScrollOffset = this.lineScrollOffset - (this.lineScrollOffset - par0);
            }

            this.lineScrollOffset = MathHelper.clamp_int(this.lineScrollOffset, 0, var2);
        }
    }

    public void setCanLoseFocus(boolean par0) {
        this.canLoseFocus = par0;
    }

    public boolean getVisible() {
        return this.visible;
    }

    public void setVisible(boolean par0) {
        this.visible = par0;
    }
}
