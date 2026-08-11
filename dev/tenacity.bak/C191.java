package dev.tenacity;

import com.google.common.base.Predicate;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class C191 extends Gui {
    private final int f1113;
    private final int f1114;
    private final C215 f1115;
    public int width;
    public int bottomBarColor = -1;
    public int textColor = -1;
    public int cursorColor = -1;
    public int xPosition;
    public int yPosition;
    public String placeholder;
    public double placeHolderTextX;
    private String f1116 = "";
    private int f1117 = 32;
    private int f1118;
    private boolean f1119 = true;
    private boolean f1120 = true;
    private boolean f1121;
    private boolean f1122 = true;
    private int f1123;
    private int f1124;
    private int f1125;
    private int f1126 = 14737632;
    private int f1127 = 7368816;
    private boolean f1128 = true;
    private GuiPageButtonList.GuiResponder f1129;
    private Predicate<String> f1130 = par0x -> true;

    public C191(String par0, int par1, int par2, int par3, int par4, int par5, C215 par6) {
        this.placeholder = par0;
        this.f1113 = par1;
        this.xPosition = par2;
        this.yPosition = par3;
        this.width = par4;
        this.f1114 = par5;
        this.f1115 = par6;
        this.placeHolderTextX = (this.xPosition + this.width) / 2.0F;
    }

    public C191(String par0, int par1, int par2, int par3, int par4, int par5, C215 par6, int par7) {
        this.placeholder = par0;
        this.f1113 = par1;
        this.xPosition = par2;
        this.yPosition = par3;
        this.width = par4;
        this.f1114 = par5;
        this.f1115 = par6;
        this.textColor = par7;
        this.placeHolderTextX = (this.xPosition + this.width) / 2.0F;
    }

    public void func_175207_a(GuiPageButtonList.GuiResponder par0) {
        this.f1129 = par0;
    }

    public void updateCursorCounter() {
        this.f1118++;
    }

    public String getText() {
        return this.f1116;
    }

    public void setText(String par0) {
        if (this.f1130.apply(par0)) {
            if (par0.length() > this.f1117) {
                this.f1116 = par0.substring(0, this.f1117);
            } else {
                this.f1116 = par0;
            }

            this.setCursorPositionEnd();
        }
    }

    public String getSelectedText() {
        int var1 = this.f1124 < this.f1125 ? this.f1124 : this.f1125;
        int var2 = this.f1124 < this.f1125 ? this.f1125 : this.f1124;
        return this.f1116.substring(var1, var2);
    }

    public void func_175205_a(Predicate<String> par0) {
        this.f1130 = par0;
    }

    public void writeText(String par0) {
        String var2 = "";
        String var3 = ChatAllowedCharacters.filterAllowedCharacters(par0);
        int var4 = Math.min(this.f1124, this.f1125);
        int var5 = Math.max(this.f1124, this.f1125);
        int var6 = this.f1117 - this.f1116.length() - (var4 - var5);
        if (this.f1116.length() > 0) {
            var2 = var2 + this.f1116.substring(0, var4);
        }

        int var7;
        if (var6 < var3.length()) {
            var2 = var2 + var3.substring(0, var6);
            var7 = var6;
        } else {
            var2 = var2 + var3;
            var7 = var3.length();
        }

        if (this.f1116.length() > 0 && var5 < this.f1116.length()) {
            var2 = var2 + this.f1116.substring(var5);
        }

        if (this.f1130.apply(var2)) {
            this.f1116 = var2;
            this.moveCursorBy(var4 - this.f1125 + var7);
            if (this.f1129 != null) {
                this.f1129.func_175319_a(this.f1113, this.f1116);
            }
        }
    }

    public void deleteWords(int par0) {
        if (this.f1116.length() != 0) {
            if (this.f1125 != this.f1124) {
                this.writeText("");
            } else {
                this.deleteFromCursor(this.getNthWordFromCursor(par0) - this.f1124);
            }
        }
    }

    public void drawTextBox() {
        this.drawTextBox(this.f1116, false);
    }

    public void drawPasswordBox() {
        this.drawTextBox(this.f1116, true);
    }

    public void deleteFromCursor(int par0) {
        if (this.f1116.length() != 0) {
            if (this.f1125 != this.f1124) {
                this.writeText("");
            } else {
                boolean var2 = par0 < 0;
                int var3 = var2 ? this.f1124 + par0 : this.f1124;
                int var4 = var2 ? this.f1124 : this.f1124 + par0;
                String var5 = "";
                if (var3 >= 0) {
                    var5 = this.f1116.substring(0, var3);
                }

                if (var4 < this.f1116.length()) {
                    var5 = var5 + this.f1116.substring(var4);
                }

                if (this.f1130.apply(var5)) {
                    this.f1116 = var5;
                    if (var2) {
                        this.moveCursorBy(par0);
                    }

                    if (this.f1129 != null) {
                        this.f1129.func_175319_a(this.f1113, this.f1116);
                    }
                }
            }
        }
    }

    public int getId() {
        return this.f1113;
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
                int var8 = this.f1116.length();
                var4 = this.f1116.indexOf(32, var4);
                if (var4 == -1) {
                    var4 = var8;
                } else {
                    while (par2 && var4 < var8 && this.f1116.charAt(var4) == ' ') {
                        var4++;
                    }
                }
            } else {
                while (par2 && var4 > 0 && this.f1116.charAt(var4 - 1) == ' ') {
                    var4--;
                }

                while (var4 > 0 && this.f1116.charAt(var4 - 1) != ' ') {
                    var4--;
                }
            }
        }

        return var4;
    }

    public void moveCursorBy(int par0) {
        this.setCursorPosition(this.f1125 + par0);
    }

    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }

    public void setCursorPositionEnd() {
        this.setCursorPosition(this.f1116.length());
    }

    public boolean textboxKeyTyped(char par0, int par1) {
        if (!this.f1121) {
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
            if (this.f1122) {
                this.writeText(GuiScreen.getClipboardString());
            }

            return true;
        } else if (GuiScreen.isKeyComboCtrlX(par1)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            if (this.f1122) {
                this.writeText("");
            }

            return true;
        } else {
            switch (par1) {
                case 14:
                    if (GuiScreen.isCtrlKeyDown()) {
                        if (this.f1122) {
                            this.deleteWords(-1);
                        }
                    } else if (this.f1122) {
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
                        this.setSelectionPos(this.f1116.length());
                    } else {
                        this.setCursorPositionEnd();
                    }

                    return true;
                case 211:
                    if (GuiScreen.isCtrlKeyDown()) {
                        if (this.f1122) {
                            this.deleteWords(1);
                        }
                    } else if (this.f1122) {
                        this.deleteFromCursor(1);
                    }

                    return true;
                default:
                    if (ChatAllowedCharacters.isAllowedCharacter(par0)) {
                        if (this.f1122) {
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
            && par1 < this.yPosition + this.f1114;
        if (this.f1120) {
            this.setFocused(var4);
        }

        if (this.f1121 && var4 && par2 == 0) {
            int var5 = par0 - this.xPosition;
            if (this.f1119) {
                var5 -= 4;
            }

            String var6 = this.f1115.trimStringToWidth(this.f1116.substring(this.f1123), this.getWidth());
            this.setCursorPosition(this.f1115.trimStringToWidth(var6, var5).length() + this.f1123);
        }
    }

    public void drawTextBox(String par0, boolean par1) {
        if (par1) {
            par0 = par0.replaceAll(".", "*");
        }

        if (this.getVisible()) {
            if (this.getEnableBackgroundDrawing()) {
                C335.resetColor();
                drawRect(
                    this.xPosition,
                    this.yPosition + this.f1114,
                    this.xPosition + this.width,
                    this.yPosition + this.f1114 + 1,
                    this.bottomBarColor
                );
            }

            C335.resetColor();
            int var3 = this.textColor;
            int var4 = this.f1124 - this.f1123;
            int var5 = this.f1125 - this.f1123;
            String var6 = this.f1115.trimStringToWidth(par0.substring(this.f1123), this.getWidth());
            boolean var7 = var4 >= 0 && var4 <= var6.length();
            boolean var8 = this.f1121 && this.f1118 / 6 % 2 == 0 && var7;
            int var9 = this.f1119 ? this.xPosition + 4 : this.xPosition;
            int var10 = this.f1119 ? this.yPosition + (this.f1114 - 8) / 4 : this.yPosition;
            int var11 = var9;
            if (!this.f1121 && this.placeholder != null && par0.isEmpty()) {
                this.f1115.drawCenteredString(this.placeholder, (float)this.placeHolderTextX, var10, this.textColor);
            }

            if (var5 > var6.length()) {
                var5 = var6.length();
            }

            if (var6.length() > 0) {
                String var12 = var7 ? var6.substring(0, var4) : var6;
                var11 = this.f1115.drawString(var12, var9, var10, var3);
            }

            boolean var16 = this.f1124 < par0.length() || par0.length() >= this.getMaxStringLength();
            int var13 = var11;
            if (!var7) {
                var13 = var4 > 0 ? var9 + this.width : var9;
            } else if (var16) {
                var13 = var11 - 1;
                var11--;
            }

            if (var6.length() > 0 && var7 && var4 < var6.length()) {
                C335.resetColor();
                var11 = this.f1115.drawString(var6.substring(var4), var11 + 6.0F, var10, var3);
            }

            if (var8) {
                C335.resetColor();
                if (var16) {
                    Gui.drawRect(var13 + 4, var10 - 1, var13 + 5, var10 + 1 + this.f1115.getHeight(), this.cursorColor);
                } else if (System.currentTimeMillis() % 1000L < 500L) {
                    this.f1115.drawString("|", var13 + 2.0F, var10 - 0.5F, this.textColor);
                }
            }

            if (var5 != var4) {
                int var14 = (int)(var9 + this.f1115.getStringWidth(var6.substring(0, var5)));
                this.m968(var13, var10 - 1, var14 - 1, var10 + 1 + this.f1115.getHeight());
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        }
    }

    private void m968(int par0, int par1, int par2, int par3) {
        if (par0 < par2) {
            int var5 = par0;
            par0 = par2;
            par2 = var5;
        }

        if (par1 < par3) {
            int var7 = par1;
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
        C261.setup2DRendering();
        GlStateManager.enableColorLogic();
        GlStateManager.colorLogicOp(5387);
        var6.begin(7, DefaultVertexFormats.POSITION_COLOR);
        var6.pos(par0, par3, 0.0).endVertex();
        var6.pos(par2, par3, 0.0).endVertex();
        var6.pos(par2, par1, 0.0).endVertex();
        var6.pos(par0, par1, 0.0).endVertex();
        var8.draw();
        GlStateManager.disableColorLogic();
        C261.end2DRendering();
    }

    public int getMaxStringLength() {
        return this.f1117;
    }

    public void setMaxStringLength(int par0) {
        this.f1117 = par0;
        if (this.f1116.length() > par0) {
            this.f1116 = this.f1116.substring(0, par0);
        }
    }

    public int getCursorPosition() {
        return this.f1124;
    }

    public void setCursorPosition(int par0) {
        this.f1124 = par0;
        int var2 = this.f1116.length();
        this.f1124 = MathHelper.clamp_int(this.f1124, 0, var2);
        this.setSelectionPos(this.f1124);
    }

    public boolean getEnableBackgroundDrawing() {
        return this.f1119;
    }

    public void setEnableBackgroundDrawing(boolean par0) {
        this.f1119 = par0;
    }

    public void setTextColor(int par0) {
        this.f1126 = par0;
    }

    public void setDisabledTextColour(int par0) {
        this.f1127 = par0;
    }

    public boolean isFocused() {
        return this.f1121;
    }

    public void setFocused(boolean par0) {
        if (par0 && !this.f1121) {
            this.f1118 = 0;
        }

        this.f1121 = par0;
        Keyboard.enableRepeatEvents(par0);
    }

    public void setEnabled(boolean par0) {
        this.f1122 = par0;
    }

    public int getSelectionEnd() {
        return this.f1125;
    }

    public int getWidth() {
        return this.getEnableBackgroundDrawing() ? this.width - 8 : this.width;
    }

    public void setSelectionPos(int par0) {
        int var2 = this.f1116.length();
        if (par0 > var2) {
            par0 = var2;
        }

        if (par0 < 0) {
            par0 = 0;
        }

        this.f1125 = par0;
        if (this.f1115 != null) {
            if (this.f1123 > var2) {
                this.f1123 = var2;
            }

            int var3 = this.getWidth();
            String var4 = this.f1115.trimStringToWidth(this.f1116.substring(this.f1123), var3);
            int var5 = var4.length() + this.f1123;
            if (par0 == this.f1123) {
                this.f1123 = this.f1123 - this.f1115.trimStringToWidth(this.f1116, var3, true).length();
            }

            if (par0 > var5) {
                this.f1123 += par0 - var5;
            } else if (par0 <= this.f1123) {
                this.f1123 = this.f1123 - (this.f1123 - par0);
            }

            this.f1123 = MathHelper.clamp_int(this.f1123, 0, var2);
        }
    }

    public void setCanLoseFocus(boolean par0) {
        this.f1120 = par0;
    }

    public boolean getVisible() {
        return this.f1128;
    }

    public void setVisible(boolean par0) {
        this.f1128 = par0;
    }
}
