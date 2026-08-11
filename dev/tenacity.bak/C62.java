package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Keyboard;

public class C62 extends Gui {
    public C215 font;
    private float f337;
    private float f338;
    private float f339 = 2.0F;
    private float f340 = 1.0F;
    private float f341;
    private float f342;
    private float f343 = 1.0F;
    private Color f344 = Color.WHITE;
    private Color f345 = C132.tripleColor(32);
    private Color f346 = new Color(224, 224, 224);
    private Color f347 = new Color(130, 130, 130);
    private String f348 = "";
    private String f349;
    private int f350 = 32;
    private boolean f351 = true;
    private boolean f352 = true;
    private boolean f353 = false;
    private boolean f354 = true;
    private boolean f355;
    private int f356;
    private int f357;
    private int f358;
    private final C148 f359 = new C326(250, 1.0);
    private final C148 f360 = new C326(750, 1.0);
    private final C313 f361 = new C313();
    private boolean f362 = true;

    public C62(C215 par0) {
        this.font = par0;
    }

    public C62(C215 par0, float par1, float par2, float par3, float par4) {
        this.font = par0;
        this.f337 = par1;
        this.f338 = par2;
        this.f341 = par3;
        this.f342 = par4;
    }

    private C410 m249() {
        return C298.customFont.isEnabled() && this.font != null ? this.font : Minecraft.getMinecraft().fontRendererObj;
    }

    public void setText(String par0) {
        if (par0.length() > this.f350) {
            this.f348 = par0.substring(0, this.f350);
        } else {
            this.f348 = par0;
        }

        this.setCursorPositionZero();
    }

    public String getText() {
        return this.f348;
    }

    public String getSelectedText() {
        int var1 = Math.min(this.f357, this.f358);
        int var2 = Math.max(this.f357, this.f358);
        return this.f348.substring(var1, var2);
    }

    public void writeText(String par0) {
        String var2 = "";
        String var3 = ChatAllowedCharacters.filterAllowedCharacters(par0);
        int var4 = Math.min(this.f357, this.f358);
        int var5 = Math.max(this.f357, this.f358);
        int var6 = this.f350 - this.f348.length() - (var4 - var5);
        if (this.f348.length() > 0) {
            var2 = var2 + this.f348.substring(0, var4);
        }

        int var7;
        if (var6 < var3.length()) {
            var2 = var2 + var3.substring(0, var6);
            var7 = var6;
        } else {
            var2 = var2 + var3;
            var7 = var3.length();
        }

        if (this.f348.length() > 0 && var5 < this.f348.length()) {
            var2 = var2 + this.f348.substring(var5);
        }

        this.f348 = var2;
        this.moveCursorBy(var4 - this.f358 + var7);
    }

    public void deleteWords(int par0) {
        if (this.f348.length() != 0) {
            if (this.f358 != this.f357) {
                this.writeText("");
            } else {
                this.deleteFromCursor(this.getNthWordFromCursor(par0) - this.f357);
            }
        }
    }

    public void deleteFromCursor(int par0) {
        if (this.f348.length() != 0) {
            if (this.f358 != this.f357) {
                this.writeText("");
            } else {
                boolean var2 = par0 < 0;
                int var3 = var2 ? this.f357 + par0 : this.f357;
                int var4 = var2 ? this.f357 : this.f357 + par0;
                String var5 = "";
                if (var3 >= 0) {
                    var5 = this.f348.substring(0, var3);
                }

                if (var4 < this.f348.length()) {
                    var5 = var5 + this.f348.substring(var4);
                }

                this.f348 = var5;
                if (var2) {
                    this.moveCursorBy(par0);
                }
            }
        }
    }

    public int getNthWordFromCursor(int par0) {
        return this.getNthWordFromPos(par0, this.getCursorPosition());
    }

    public int getNthWordFromPos(int par0, int par1) {
        return this.func_146197_a(par0, par1);
    }

    public int func_146197_a(int par0, int par1) {
        int var3 = par1;
        boolean var4 = par0 < 0;
        int var5 = Math.abs(par0);

        for (int var6 = 0; var6 < var5; var6++) {
            if (!var4) {
                int var7 = this.f348.length();
                var3 = this.f348.indexOf(32, var3);
                if (var3 == -1) {
                    var3 = var7;
                } else {
                    while (var3 < var7 && this.f348.charAt(var3) == ' ') {
                        var3++;
                    }
                }
            } else {
                while (var3 > 0 && this.f348.charAt(var3 - 1) == ' ') {
                    var3--;
                }

                while (var3 > 0 && this.f348.charAt(var3 - 1) != ' ') {
                    var3--;
                }
            }
        }

        return var3;
    }

    public void moveCursorBy(int par0) {
        this.setCursorPosition(this.f358 + par0);
    }

    public void setCursorPosition(int par0) {
        this.f357 = par0;
        int var2 = this.f348.length();
        this.f357 = MathHelper.clamp_int(this.f357, 0, var2);
        this.setSelectionPos(this.f357);
    }

    public void setCursorPositionZero() {
        this.setCursorPosition(0);
    }

    public void setCursorPositionEnd() {
        this.setCursorPosition(this.f348.length());
    }

    public boolean keyTyped(char par0, int par1) {
        if (!this.f355) {
            return false;
        }

        this.f361.reset();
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
            this.writeText(GuiScreen.getClipboardString());
            return true;
        }

        if (GuiScreen.isKeyComboCtrlX(par1)) {
            GuiScreen.setClipboardString(this.getSelectedText());
            this.writeText("");
            return true;
        }

        switch (par1) {
            case 14:
                if (GuiScreen.isCtrlKeyDown()) {
                    this.deleteWords(-1);
                } else {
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
                    this.setSelectionPos(this.f348.length());
                } else {
                    this.setCursorPositionEnd();
                }

                return true;
            case 211:
                if (GuiScreen.isCtrlKeyDown()) {
                    this.deleteWords(1);
                } else {
                    this.deleteFromCursor(1);
                }

                return true;
            default:
                if (ChatAllowedCharacters.isAllowedCharacter(par0)) {
                    this.writeText(Character.toString(par0));
                    return true;
                } else {
                    return false;
                }
        }
    }

    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C427.isHovering(this.f337, this.f338, this.f341, this.f342, par0, par1);
        if (this.f354) {
            this.setFocused(var4);
        }

        if (this.f355 && var4 && par2 == 0) {
            C410 var5 = this.m249();
            float var6 = this.f337;
            if (this.f349 != null && this.f349.equals("Search")) {
                var6 += 13.0F;
            }

            float var7 = par0 - var6;
            String var8 = var5.trimStringToWidth(this.f348.substring(this.f356), (int)this.getWidth());
            this.setCursorPosition(var5.trimStringToWidth(var8, (int)var7).length() + this.f356);
        }
    }

    public void drawTextBox() {
        if (this.getVisible()) {
            C410 var1 = this.m249();
            if (this.isFocused()) {
                Keyboard.enableRepeatEvents(true);
            }

            Color var2 = this.f346;
            if (this.f343 != 1.0F) {
                var2 = C132.applyOpacity(this.f346, this.f343);
            }

            float var3 = this.f337 + 3.0F;
            float var4 = this.f338 + (this.f352 ? var1.getMiddleOfBox(this.f342) : 4.0F);
            if (this.isDrawingBackground()) {
                if (this.f344 != null) {
                    C441.drawRound(
                        this.f337 - 1.0F,
                        this.f338 - 1.0F,
                        this.f341 + 2.0F,
                        this.f342 + 2.0F,
                        this.f339 + 1.0F,
                        this.f344
                    );
                }

                C441.drawRound(
                    this.f337, this.f338, this.f341, this.f342, this.f339, C132.applyOpacity(this.f345, this.f340)
                );
            } else {
                float var5 = 1.0F;
                Gui.drawRect2(
                    this.f337,
                    this.f338 + this.f342 - var5,
                    this.f341,
                    var5,
                    C132.interpolateColor(this.f346, this.f347, this.f359.getOutput().floatValue())
                );
            }

            this.f359.setDirection(this.isFocused() ? C155.BACKWARDS : C155.FORWARDS);
            if (this.f349 != null) {
                Color var18 = C132.applyOpacity(
                    C132.applyOpacity(this.f347, this.f343), this.f359.getOutput().floatValue()
                );
                if (this.f349.equals("Search")) {
                    C150.iconFont16
                        .drawString(
                            "B",
                            var3 + 1.5F,
                            this.f338 + C150.iconFont16.getMiddleOfBox(this.getHeight()),
                            C132.applyOpacity(this.f347, this.f343)
                        );
                    var3 += 15.0F;
                }

                if (this.f348.equals("") && !this.f359.finished(C155.BACKWARDS)) {
                    var1.drawString(this.f349, var3, var4, var18);
                }
            }

            if (this.f353) {
                String var19 = this.f348;
                float var6 = var4;
                int var7 = 0;
                if (this.f348.isEmpty()) {
                    boolean var23 = this.f361.hasTimeElapsed(2000L);
                    if (this.isFocused()) {
                        if (var23) {
                            if (this.f360.isDone()) {
                                this.f360.changeDirection();
                            }
                        } else {
                            this.f360.setDirection(C155.FORWARDS);
                        }

                        Gui.drawRect2(
                            var3 + 1.0F,
                            var6 - 2.0F,
                            0.5,
                            var1.getHeight() + 3,
                            C132.applyOpacity(var2, this.f360.getOutput().floatValue()).getRGB()
                        );
                    }
                } else {
                    while (!var19.isEmpty()) {
                        String var8 = var1.trimStringToWidth(var19, (int)this.getWidth());
                        if (var8.isEmpty()) {
                            break;
                        }

                        int var9 = var8.length();
                        int var10 = var7;
                        int var11 = var7 + var9;
                        boolean var12 = this.f357 >= var10 && this.f357 <= var11;
                        if (this.f357 == var11 && var11 < this.f348.length()) {
                            var12 = false;
                        }

                        if (var12 && this.f355) {
                            int var13 = this.f357 - var10;
                            String var14 = var8.substring(0, var13);
                            float var15 = var3;
                            if (!var14.isEmpty()) {
                                var15 = var1.drawStringWithShadow(var14, var3, var6, var2.getRGB()) + 0.5F;
                            }

                            float var16 = var15;
                            if (var13 < var8.length()) {
                                var1.drawStringWithShadow(var8.substring(var13), var15 + 2.0F, var6, var2.getRGB());
                            }

                            boolean var17 = this.f361.hasTimeElapsed(2000L) || this.f357 == this.f348.length();
                            if (var17) {
                                if (this.f360.isDone()) {
                                    this.f360.changeDirection();
                                }
                            } else {
                                this.f360.setDirection(C155.FORWARDS);
                            }

                            Gui.drawRect2(
                                var16 + 1.0F,
                                var6 - 2.0F,
                                0.5,
                                var1.getHeight() + 3,
                                C132.applyOpacity(var2, this.f360.getOutput().floatValue()).getRGB()
                            );
                        } else {
                            var1.drawStringWithShadow(var8, var3, var6, var2.getRGB());
                        }

                        var19 = var19.substring(var9);
                        var7 += var9;
                        var6 += var1.getHeight() + 3;
                        if (var6 + var1.getHeight() - 4.0F > this.f338 + this.f342) {
                            break;
                        }
                    }
                }
            } else {
                int var20 = this.f357 - this.f356;
                int var21 = this.f358 - this.f356;
                String var22 = var1.trimStringToWidth(this.f348.substring(this.f356), (int)this.getWidth());
                boolean var24 = var20 >= 0 && var20 <= var22.length();
                boolean var25 = this.f355 && var24;
                float var26 = var3;
                if (var21 > var22.length()) {
                    var21 = var22.length();
                }

                if (var22.length() > 0) {
                    String var28 = var24 ? var22.substring(0, var20) : var22;
                    var26 = var1.drawStringWithShadow(var28, var3, var4, var2.getRGB()) + 0.5F;
                }

                boolean var29 = this.f357 < this.f348.length() || this.f348.length() >= this.getMaxStringLength();
                float var30 = var26;
                if (!var24) {
                    var30 = var20 > 0 ? var3 + this.f341 : var3;
                } else if (var29) {
                    var30 = var26--;
                }

                if (var22.length() > 0 && var24 && var20 < var22.length()) {
                    var26 = var1.drawStringWithShadow(var22.substring(var20), var26 + 2.0F, var4, var2.getRGB());
                }

                boolean var31 = this.f361.hasTimeElapsed(2000L) || var29;
                if (var25) {
                    if (var31) {
                        if (this.f360.isDone()) {
                            this.f360.changeDirection();
                        }
                    } else {
                        this.f360.setDirection(C155.FORWARDS);
                    }

                    Gui.drawRect2(
                        var30 + 1.0F,
                        var4 - 2.0F,
                        0.5,
                        var1.getHeight() + 3,
                        C132.applyOpacity(var2, this.f360.getOutput().floatValue()).getRGB()
                    );
                }

                if (var21 != var20) {
                    int var32 = (int)(var3 + var1.getStringWidth(var22.substring(0, var21)));
                    int var33 = var21 > var20 ? 2 : 0;
                    float var34 = var21 > var20 ? 0.5F : 0.0F;
                    this.m250(var30 + var33, var4 - 1.0F, var32 + var34, var4 + 1.0F + var1.getHeight());
                }
            }
        }
    }

    private void m250(float par0, float par1, float par2, float par3) {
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

        if (par2 > this.f337 + this.f341) {
            par2 = this.f337 + this.f341;
        }

        if (par0 > this.f337 + this.f341) {
            par0 = this.f337 + this.f341;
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
        this.f350 = par0;
        if (this.f348.length() > par0) {
            this.f348 = this.f348.substring(0, par0);
        }
    }

    public int getMaxStringLength() {
        return this.f350;
    }

    public int getCursorPosition() {
        return this.f357;
    }

    public void setTextColor(Color par0) {
        this.f346 = par0;
    }

    public void setDisabledTextColour(Color par0) {
        this.f347 = par0;
    }

    public int getSelectionEnd() {
        return this.f358;
    }

    public float getWidth() {
        boolean var1 = this.f349 != null && this.f349.equals("Search");
        return this.isDrawingBackground() ? this.f341 - (var1 ? 17 : 4) : this.f341;
    }

    public float getRealWidth() {
        return this.isDrawingBackground() ? this.f341 - 4.0F : this.f341;
    }

    public float getHeight() {
        return this.f342;
    }

    public void setSelectionPos(int par0) {
        int var2 = this.f348.length();
        if (par0 > var2) {
            par0 = var2;
        }

        if (par0 < 0) {
            par0 = 0;
        }

        this.f358 = par0;
        C410 var3 = this.m249();
        if (var3 != null) {
            if (this.f356 > var2) {
                this.f356 = var2;
            }

            float var4 = this.getWidth();
            String var5 = var3.trimStringToWidth(this.f348.substring(this.f356), (int)var4);
            int var6 = var5.length() + this.f356;
            if (par0 == this.f356) {
                this.f356 = this.f356 - var3.trimStringToWidth(this.f348, (int)var4, true).length();
            }

            if (par0 > var6) {
                this.f356 += par0 - var6;
            } else if (par0 <= this.f356) {
                this.f356 = this.f356 - (this.f356 - par0);
            }

            this.f356 = MathHelper.clamp_int(this.f356, 0, var2);
        }
    }

    public void setCanLoseFocus(boolean par0) {
        this.f354 = par0;
    }

    public boolean getVisible() {
        return this.f362;
    }

    public void setVisible(boolean par0) {
        this.f362 = par0;
    }

    public void setFont(C215 par0) {
        this.font = par0;
    }

    public float getXPosition() {
        return this.f337;
    }

    public float getYPosition() {
        return this.f338;
    }

    public float getRadius() {
        return this.f339;
    }

    public float getAlpha() {
        return this.f340;
    }

    public void setXPosition(float par0) {
        this.f337 = par0;
    }

    public void setYPosition(float par0) {
        this.f338 = par0;
    }

    public void setRadius(float par0) {
        this.f339 = par0;
    }

    public void setAlpha(float par0) {
        this.f340 = par0;
    }

    public void setWidth(float par0) {
        this.f341 = par0;
    }

    public void setHeight(float par0) {
        this.f342 = par0;
    }

    public void setTextAlpha(float par0) {
        this.f343 = par0;
    }

    public void setOutline(Color par0) {
        this.f344 = par0;
    }

    public void setFill(Color par0) {
        this.f345 = par0;
    }

    public Color getOutline() {
        return this.f344;
    }

    public Color getFill() {
        return this.f345;
    }

    public void setBackgroundText(String par0) {
        this.f349 = par0;
    }

    public void setDrawingBackground(boolean par0) {
        this.f351 = par0;
    }

    public boolean isDrawingBackground() {
        return this.f351;
    }

    public void setCenterText(boolean par0) {
        this.f352 = par0;
    }

    public boolean isCenterText() {
        return this.f352;
    }

    public void setMultiline(boolean par0) {
        this.f353 = par0;
    }

    public boolean isMultiline() {
        return this.f353;
    }

    public void setFocused(boolean par0) {
        this.f355 = par0;
    }

    public boolean isFocused() {
        return this.f355;
    }
}
